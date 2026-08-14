package com.p1274qq.p1275e.ads.hybrid;

/* JADX INFO: loaded from: classes6.dex */
public class HybridADSetting {
    public static final int TYPE_REWARD_VIDEO = 1;

    /* JADX INFO: renamed from: f */
    private String f64668f;

    /* JADX INFO: renamed from: g */
    private String f64669g;

    /* JADX INFO: renamed from: h */
    private String f64670h;

    /* JADX INFO: renamed from: a */
    private int f64663a = 1;

    /* JADX INFO: renamed from: b */
    private int f64664b = 44;

    /* JADX INFO: renamed from: c */
    private int f64665c = -1;

    /* JADX INFO: renamed from: d */
    private int f64666d = -14013133;

    /* JADX INFO: renamed from: e */
    private int f64667e = 16;

    /* JADX INFO: renamed from: i */
    private int f64671i = -1776153;

    /* JADX INFO: renamed from: j */
    private int f64672j = 16;

    public HybridADSetting backButtonImage(String str) {
        this.f64669g = str;
        return this;
    }

    public HybridADSetting backSeparatorLength(int i) {
        this.f64672j = i;
        return this;
    }

    public HybridADSetting closeButtonImage(String str) {
        this.f64670h = str;
        return this;
    }

    public String getBackButtonImage() {
        return this.f64669g;
    }

    public int getBackSeparatorLength() {
        return this.f64672j;
    }

    public String getCloseButtonImage() {
        return this.f64670h;
    }

    public int getSeparatorColor() {
        return this.f64671i;
    }

    public String getTitle() {
        return this.f64668f;
    }

    public int getTitleBarColor() {
        return this.f64665c;
    }

    public int getTitleBarHeight() {
        return this.f64664b;
    }

    public int getTitleColor() {
        return this.f64666d;
    }

    public int getTitleSize() {
        return this.f64667e;
    }

    public int getType() {
        return this.f64663a;
    }

    public HybridADSetting separatorColor(int i) {
        this.f64671i = i;
        return this;
    }

    public HybridADSetting title(String str) {
        this.f64668f = str;
        return this;
    }

    public HybridADSetting titleBarColor(int i) {
        this.f64665c = i;
        return this;
    }

    public HybridADSetting titleBarHeight(int i) {
        this.f64664b = i;
        return this;
    }

    public HybridADSetting titleColor(int i) {
        this.f64666d = i;
        return this;
    }

    public HybridADSetting titleSize(int i) {
        this.f64667e = i;
        return this;
    }

    public HybridADSetting type(int i) {
        this.f64663a = i;
        return this;
    }
}
