package com.amap.api.services.help;

import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes2.dex */
public class InputtipsQuery implements Cloneable {

    /* JADX INFO: renamed from: a */
    private String f9580a;

    /* JADX INFO: renamed from: b */
    private String f9581b;

    /* JADX INFO: renamed from: c */
    private boolean f9582c = false;

    /* JADX INFO: renamed from: d */
    private String f9583d = null;

    /* JADX INFO: renamed from: e */
    private LatLonPoint f9584e;

    public InputtipsQuery(String str, String str2) {
        this.f9580a = str;
        this.f9581b = str2;
    }

    public String getKeyword() {
        return this.f9580a;
    }

    public String getCity() {
        return this.f9581b;
    }

    public void setType(String str) {
        this.f9583d = str;
    }

    public String getType() {
        return this.f9583d;
    }

    public void setCityLimit(boolean z) {
        this.f9582c = z;
    }

    public boolean getCityLimit() {
        return this.f9582c;
    }

    public void setLocation(LatLonPoint latLonPoint) {
        this.f9584e = latLonPoint;
    }

    public LatLonPoint getLocation() {
        return this.f9584e;
    }
}
