package com.amap.api.services.nearby;

import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes2.dex */
public class NearbyInfo {

    /* JADX INFO: renamed from: a */
    private String f9593a;

    /* JADX INFO: renamed from: b */
    private LatLonPoint f9594b;

    /* JADX INFO: renamed from: c */
    private long f9595c;

    /* JADX INFO: renamed from: d */
    private int f9596d;

    /* JADX INFO: renamed from: e */
    private int f9597e;

    public void setUserID(String str) {
        this.f9593a = str;
    }

    public String getUserID() {
        return this.f9593a;
    }

    public LatLonPoint getPoint() {
        return this.f9594b;
    }

    public void setPoint(LatLonPoint latLonPoint) {
        this.f9594b = latLonPoint;
    }

    public void setTimeStamp(long j) {
        this.f9595c = j;
    }

    public long getTimeStamp() {
        return this.f9595c;
    }

    public void setDistance(int i) {
        this.f9596d = i;
    }

    public int getDistance() {
        return this.f9596d;
    }

    public void setDrivingDistance(int i) {
        this.f9597e = i;
    }

    public int getDrivingDistance() {
        return this.f9597e;
    }
}
