package com.pointcal.dto;

import jakarta.validation.constraints.Min;

public class SettingsUpdateRequest {
    @Min(0)
    private int perKillPoint;

    @Min(0)
    private int pos1;

    @Min(0)
    private int pos2;

    @Min(0)
    private int pos3;

    @Min(0)
    private int pos4;

    @Min(0)
    private int pos5;

    @Min(0)
    private int pos6;

    @Min(0)
    private int pos7;

    public int getPerKillPoint() {
        return perKillPoint;
    }

    public void setPerKillPoint(int perKillPoint) {
        this.perKillPoint = perKillPoint;
    }

    public int getPos1() {
        return pos1;
    }

    public void setPos1(int pos1) {
        this.pos1 = pos1;
    }

    public int getPos2() {
        return pos2;
    }

    public void setPos2(int pos2) {
        this.pos2 = pos2;
    }

    public int getPos3() {
        return pos3;
    }

    public void setPos3(int pos3) {
        this.pos3 = pos3;
    }

    public int getPos4() {
        return pos4;
    }

    public void setPos4(int pos4) {
        this.pos4 = pos4;
    }

    public int getPos5() {
        return pos5;
    }

    public void setPos5(int pos5) {
        this.pos5 = pos5;
    }

    public int getPos6() {
        return pos6;
    }

    public void setPos6(int pos6) {
        this.pos6 = pos6;
    }

    public int getPos7() {
        return pos7;
    }

    public void setPos7(int pos7) {
        this.pos7 = pos7;
    }
}
