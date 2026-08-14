package com.taobao.android.weex;

/* JADX INFO: loaded from: classes6.dex */
public class WeexSafeAreaInset {
    private double mSafeAreaInsetBottom;
    private double mSafeAreaInsetLeft;
    private double mSafeAreaInsetRight;
    private double mSafeAreaInsetTop;

    public WeexSafeAreaInset(double d, double d2, double d3, double d4) {
        this.mSafeAreaInsetTop = d;
        this.mSafeAreaInsetBottom = d2;
        this.mSafeAreaInsetLeft = d3;
        this.mSafeAreaInsetRight = d4;
    }

    public double getSafeAreaInsetTop() {
        return this.mSafeAreaInsetTop;
    }

    public void setSafeAreaInsetTop(double d) {
        this.mSafeAreaInsetTop = d;
    }

    public double getSafeAreaInsetBottom() {
        return this.mSafeAreaInsetBottom;
    }

    public void setSafeAreaInsetBottom(double d) {
        this.mSafeAreaInsetBottom = d;
    }

    public double getSafeAreaInsetLeft() {
        return this.mSafeAreaInsetLeft;
    }

    public void setSafeAreaInsetLeft(double d) {
        this.mSafeAreaInsetLeft = d;
    }

    public double getSafeAreaInsetRight() {
        return this.mSafeAreaInsetRight;
    }

    public void setSafeAreaInsetRight(double d) {
        this.mSafeAreaInsetRight = d;
    }
}
