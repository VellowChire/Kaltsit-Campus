package com.amap.api.services.nearby;

import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes2.dex */
public class UploadInfo {

    /* JADX INFO: renamed from: a */
    private int f9609a = 1;

    /* JADX INFO: renamed from: b */
    private String f9610b;

    /* JADX INFO: renamed from: c */
    private LatLonPoint f9611c;

    public void setPoint(LatLonPoint latLonPoint) {
        this.f9611c = latLonPoint;
    }

    public LatLonPoint getPoint() {
        return this.f9611c;
    }

    public void setUserID(String str) {
        this.f9610b = str;
    }

    public String getUserID() {
        return this.f9610b;
    }

    public int getCoordType() {
        return this.f9609a;
    }

    public void setCoordType(int i) {
        if (i != 0 && i != 1) {
            this.f9609a = 1;
        } else {
            this.f9609a = i;
        }
    }
}
