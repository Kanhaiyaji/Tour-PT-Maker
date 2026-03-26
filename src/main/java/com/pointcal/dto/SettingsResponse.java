package com.pointcal.dto;

public class SettingsResponse {
    private int perKillPoint;
    private int pos1;
    private int pos2;
    private int pos3;
    private int pos4;
    private int pos5;
    private int pos6;
    private int pos7;

    public SettingsResponse(int perKillPoint, int pos1, int pos2, int pos3, int pos4, int pos5, int pos6, int pos7) {
        this.perKillPoint = perKillPoint;
        this.pos1 = pos1;
        this.pos2 = pos2;
        this.pos3 = pos3;
        this.pos4 = pos4;
        this.pos5 = pos5;
        this.pos6 = pos6;
        this.pos7 = pos7;
    }

    public int getPerKillPoint() {
        return perKillPoint;
    }

    public int getPos1() {
        return pos1;
    }

    public int getPos2() {
        return pos2;
    }

    public int getPos3() {
        return pos3;
    }

    public int getPos4() {
        return pos4;
    }

    public int getPos5() {
        return pos5;
    }

    public int getPos6() {
        return pos6;
    }

    public int getPos7() {
        return pos7;
    }
}
