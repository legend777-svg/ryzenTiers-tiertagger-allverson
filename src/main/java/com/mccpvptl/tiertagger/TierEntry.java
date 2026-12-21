package com.mccpvptl.tiertagger;

/** One player's displayed tag: the gamemode key (e.g. "crystal") and tier (e.g. "HT1"). */
public record TierEntry(String gamemode, String tier) {
}
