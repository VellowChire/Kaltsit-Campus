package com.taobao.android.weex;

/* JADX INFO: loaded from: classes6.dex */
public class WeexRenderEnvironmentsUpdate {
    private WeexSafeAreaInset mWeexSafeAreaInset;
    private double mStatusBarHeight = -1.0d;
    private double mNavBarHeight = -1.0d;
    private double mTabBarHeight = -1.0d;

    public double getStatusBarHeight() {
        return this.mStatusBarHeight;
    }

    public void setStatusBarHeight(double d) {
        this.mStatusBarHeight = d;
    }

    public double getNavBarHeight() {
        return this.mNavBarHeight;
    }

    public void setNavBarHeight(double d) {
        this.mNavBarHeight = d;
    }

    public double getTabBarHeight() {
        return this.mTabBarHeight;
    }

    public void setTabBarHeight(double d) {
        this.mTabBarHeight = d;
    }

    public WeexSafeAreaInset getWeexSafeAreaInset() {
        return this.mWeexSafeAreaInset;
    }

    public void setWeexSafeAreaInset(WeexSafeAreaInset weexSafeAreaInset) {
        this.mWeexSafeAreaInset = weexSafeAreaInset;
    }
}
