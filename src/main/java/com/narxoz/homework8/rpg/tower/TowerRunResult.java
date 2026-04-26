package com.narxoz.rpg.tower;

public class TowerRunResult {
    private boolean success;
    private int floorsCleared;
    private int totalExperience;

    public TowerRunResult(boolean success, int floorsCleared, int totalExperience) {
        this.success = success;
        this.floorsCleared = floorsCleared;
        this.totalExperience = totalExperience;
    }

    public boolean isSuccess() { return success; }
    public int getFloorsCleared() { return floorsCleared; }
    public int getTotalExperience() { return totalExperience; }
}