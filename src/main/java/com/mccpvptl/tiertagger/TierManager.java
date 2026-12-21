package com.mccpvptl.tiertagger;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Downloads the tier list from your Discord bot's web API and keeps it cached
 * in memory. The nametag mixin reads from {@link #getEntry(String)}.
 *
 * The bot endpoint returns JSON like:
 *   { "steve": { "n": "Steve", "g": "crystal", "t": "HT1" } }
 * where n = name, g = gamemode key, t = tier.
 */
public final class TierManager {

    public static final TierManager INSTANCE = new TierManager();

    private static final Logger LOGGER = LoggerFactory.getLogger("mccpvptiertagger");

    // ↓↓↓ Your bot's public API (the same host your website uses) ↓↓↓
    private static final String API_URL = "https://ryzentiers-api.wispbyte.app/api/tiertagger";

    private static final Duration REFRESH_INTERVAL = Duration.ofMinutes(5);

    private final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    private final Gson gson = new Gson();

    /** Shape of one entry in the bot's JSON. */
    private static final class RawEntry {
        String n;
        String g;
        String t;
    }

    // Usernames are stored lowercase so lookups are case-insensitive.
    private volatile Map<String, TierEntry> entriesByUsername = Collections.emptyMap();

    private Timer refreshTimer;

    private TierManager() {
    }

    /** Looks up a player's tag by Minecraft username. Returns null if they have no tier. */
    public TierEntry getEntry(String username) {
        if (username == null) return null;
        return entriesByUsername.get(username.toLowerCase(Locale.ROOT));
    }

    public void startAutoRefresh() {
        if (refreshTimer != null) return;
        refreshTimer = new Timer("mccpvptiertagger-refresh", true);
        refreshTimer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                fetchAsync();
            }
        }, REFRESH_INTERVAL.toMillis(), REFRESH_INTERVAL.toMillis());
    }

    public void fetchAsync() {
        Thread thread = new Thread(this::fetchNow, "mccpvptiertagger-fetch");
        thread.setDaemon(true);
        thread.start();
    }

    private void fetchNow() {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL))
                    .timeout(Duration.ofSeconds(15))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                LOGGER.warn("Tier list fetch failed with status {}", response.statusCode());
                return;
            }

            Type mapType = new TypeToken<Map<String, RawEntry>>() {}.getType();
            Map<String, RawEntry> parsed = gson.fromJson(response.body(), mapType);

            if (parsed == null) {
                LOGGER.warn("Tier list JSON parsed to null, ignoring");
                return;
            }

            ConcurrentHashMap<String, TierEntry> normalized = new ConcurrentHashMap<>();
            parsed.forEach((name, raw) -> {
                if (name == null || raw == null || raw.t == null || raw.t.isBlank()) return;
                normalized.put(name.toLowerCase(Locale.ROOT), new TierEntry(raw.g, raw.t.trim()));
            });

            // Only replace the cache after a fully successful parse, so a bad
            // response never wipes the tags that are already loaded.
            entriesByUsername = normalized;
            LOGGER.info("Loaded {} tiered players", normalized.size());
        } catch (IOException | InterruptedException e) {
            LOGGER.warn("Could not fetch tier list: {}", e.getMessage());
        } catch (Exception e) {
            LOGGER.warn("Could not parse tier list JSON: {}", e.getMessage());
        }
    }
}
