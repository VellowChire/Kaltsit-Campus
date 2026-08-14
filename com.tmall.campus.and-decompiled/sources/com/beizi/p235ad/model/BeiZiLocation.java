package com.beizi.p235ad.model;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes.dex */
public class BeiZiLocation {

    /* JADX INFO: renamed from: a */
    private String f22214a;

    /* JADX INFO: renamed from: b */
    private String f22215b;

    /* JADX INFO: renamed from: c */
    private String f22216c;

    /* JADX INFO: renamed from: d */
    private long f22217d;

    public BeiZiLocation() {
    }

    public String getLatitude() {
        return this.f22215b;
    }

    public String getLongitude() {
        return this.f22214a;
    }

    public long getTime() {
        return this.f22217d;
    }

    public String getType() {
        return this.f22216c;
    }

    public void setLatitude(String str) {
        this.f22215b = str;
    }

    public void setLongitude(String str) {
        this.f22214a = str;
    }

    public void setTime(long j) {
        this.f22217d = j;
    }

    public void setType(String str) {
        this.f22216c = str;
    }

    public BeiZiLocation(String str, String str2, String str3, long j) {
        this.f22214a = str;
        this.f22215b = str2;
        this.f22216c = str3;
        this.f22217d = j;
    }
}
