package com.beizi.fusion;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class UnifiedSplashActionData {
    private int downX;
    private int downY;
    private double maxAccX;
    private double maxAccY;
    private double maxAccZ;
    private int turnX;
    private int turnY;
    private int turnZ;
    private int type;
    private int upX;
    private int upY;

    public int getDownX() {
        return this.downX;
    }

    public int getDownY() {
        return this.downY;
    }

    public double getMaxAccX() {
        return this.maxAccX;
    }

    public double getMaxAccY() {
        return this.maxAccY;
    }

    public double getMaxAccZ() {
        return this.maxAccZ;
    }

    public int getTurnX() {
        return this.turnX;
    }

    public int getTurnY() {
        return this.turnY;
    }

    public int getTurnZ() {
        return this.turnZ;
    }

    public int getType() {
        return this.type;
    }

    public int getUpX() {
        return this.upX;
    }

    public int getUpY() {
        return this.upY;
    }

    public void setDownX(int i) {
        this.downX = i;
    }

    public void setDownY(int i) {
        this.downY = i;
    }

    public void setMaxAccX(double d) {
        this.maxAccX = d;
    }

    public void setMaxAccY(double d) {
        this.maxAccY = d;
    }

    public void setMaxAccZ(double d) {
        this.maxAccZ = d;
    }

    public void setTurnX(int i) {
        this.turnX = i;
    }

    public void setTurnY(int i) {
        this.turnY = i;
    }

    public void setTurnZ(int i) {
        this.turnZ = i;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUpX(int i) {
        this.upX = i;
    }

    public void setUpY(int i) {
        this.upY = i;
    }

    public String toString() {
        return "UnifiedSplashActionData{type=" + this.type + ", downX=" + this.downX + ", downY=" + this.downY + ", upX=" + this.upX + ", upY=" + this.upY + DinamicTokenizer.TokenRBR;
    }
}
