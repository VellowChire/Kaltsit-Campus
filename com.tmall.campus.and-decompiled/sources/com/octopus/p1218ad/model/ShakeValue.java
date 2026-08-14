package com.octopus.p1218ad.model;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes6.dex */
public class ShakeValue {
    private double acceleration;
    private double angle;
    private int time;

    public ShakeValue() {
    }

    public ShakeValue(double d, double d2, int i) {
        this.acceleration = d;
        this.angle = d2;
        this.time = i;
    }

    public double getAcceleration() {
        return this.acceleration;
    }

    public void setAcceleration(double d) {
        this.acceleration = d;
    }

    public double getAngle() {
        return this.angle;
    }

    public void setAngle(double d) {
        this.angle = d;
    }

    public int getTime() {
        return this.time;
    }

    public void setTime(int i) {
        this.time = i;
    }

    public String toString() {
        return "ShakeValue{acceleration=" + this.acceleration + ", angle=" + this.angle + ", time=" + this.time + DinamicTokenizer.TokenRBR;
    }
}
