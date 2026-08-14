package com.octopus.p1218ad.model;

/* JADX INFO: loaded from: classes6.dex */
public class OctLocation {
    private double latitude;
    private double longitude;
    private long time;
    private int type;

    public OctLocation() {
    }

    public OctLocation(double d, double d2, int i, long j) {
        this.longitude = d;
        this.latitude = d2;
        this.type = i;
        this.time = j;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public void setLongitude(double d) {
        this.longitude = d;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public void setLatitude(double d) {
        this.latitude = d;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public long getTime() {
        return this.time;
    }

    public void setTime(long j) {
        this.time = j;
    }
}
