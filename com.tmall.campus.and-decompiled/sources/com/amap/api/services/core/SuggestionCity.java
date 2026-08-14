package com.amap.api.services.core;

/* JADX INFO: loaded from: classes2.dex */
public class SuggestionCity {

    /* JADX INFO: renamed from: a */
    private String f9493a;

    /* JADX INFO: renamed from: b */
    private String f9494b;

    /* JADX INFO: renamed from: c */
    private String f9495c;

    /* JADX INFO: renamed from: d */
    private int f9496d;

    public SuggestionCity() {
    }

    public SuggestionCity(String str, String str2, String str3, int i) {
        this.f9493a = str;
        this.f9494b = str2;
        this.f9495c = str3;
        this.f9496d = i;
    }

    public String getCityName() {
        return this.f9493a;
    }

    public void setCityName(String str) {
        this.f9493a = str;
    }

    public String getCityCode() {
        return this.f9494b;
    }

    public void setCityCode(String str) {
        this.f9494b = str;
    }

    public String getAdCode() {
        return this.f9495c;
    }

    public void setAdCode(String str) {
        this.f9495c = str;
    }

    public int getSuggestionNum() {
        return this.f9496d;
    }

    public void setSuggestionNum(int i) {
        this.f9496d = i;
    }
}
