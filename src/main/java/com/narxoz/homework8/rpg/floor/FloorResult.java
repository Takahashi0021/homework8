package com.narxoz.rpg.floor;

public class FloorResult {
    private boolean success;
    private boolean shouldRetreat;
    private int experienceGained;

    public FloorResult(boolean success, boolean shouldRetreat, int experienceGained) {
        this.success = success;
        this.shouldRetreat = shouldRetreat;
        this.experienceGained = experienceGained;
    }

    public boolean isSuccess() { return success; }
    public boolean shouldRetreat() { return shouldRetreat; }
    public int getExperienceGained() { return experienceGained; }
}