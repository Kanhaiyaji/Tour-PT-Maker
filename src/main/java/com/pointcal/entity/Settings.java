package com.pointcal.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "settings")
public class Settings {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "per_kill_point", nullable = false)
    private int perKillPoint;

    @Column(nullable = false)
    private int pos1;

    @Column(nullable = false)
    private int pos2;

    @Column(nullable = false)
    private int pos3;

    @Column(nullable = false)
    private int pos4;

    @Column(nullable = false)
    private int pos5;

    @Column(nullable = false)
    private int pos6;

    @Column(nullable = false)
    private int pos7;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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
