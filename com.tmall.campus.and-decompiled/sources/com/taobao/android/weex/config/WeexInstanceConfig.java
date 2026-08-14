package com.taobao.android.weex.config;

import com.taobao.android.weex.WeexAPMCallback;

/* JADX INFO: loaded from: classes6.dex */
public class WeexInstanceConfig {
    private String mBusinessID;
    private IWeexComputeScreenAdapter mComputeScreenAdapter;
    private boolean mFinishApmOnStop;
    private IWeexInjectPerformance mInjectPerformance;
    private boolean mIsLongLiveInstance;
    private IWeexRequireModuleAdapter mRequireModuleAdapter;
    private WeexUIKitConfig mUIKitConfig;
    private WeexUnicornConfig mUnicornConfig;
    private boolean mUseGlobalSingleJSThread;
    private WeexAPMCallback mWeexAPMCallback;
    private WeexEmbedPresentMode weexEmbedPresentMode;

    public enum WeexEmbedPresentMode {
        WeexEmbedPresentModeCard,
        WeexEmbedPresentModePopup,
        WeexEmbedPresentModePage
    }

    public IWeexInjectPerformance getInjectPerformance() {
        return this.mInjectPerformance;
    }

    public void setInjectPerformance(IWeexInjectPerformance iWeexInjectPerformance) {
        this.mInjectPerformance = iWeexInjectPerformance;
    }

    public WeexUnicornConfig getUnicornConfig() {
        return this.mUnicornConfig;
    }

    public void setUnicornConfig(WeexUnicornConfig weexUnicornConfig) {
        this.mUnicornConfig = weexUnicornConfig;
    }

    public WeexUIKitConfig getUIKitConfig() {
        return this.mUIKitConfig;
    }

    public void setUIKitConfig(WeexUIKitConfig weexUIKitConfig) {
        this.mUIKitConfig = weexUIKitConfig;
    }

    public IWeexComputeScreenAdapter getComputeScreenAdapter() {
        return this.mComputeScreenAdapter;
    }

    public void setComputeScreenAdapter(IWeexComputeScreenAdapter iWeexComputeScreenAdapter) {
        this.mComputeScreenAdapter = iWeexComputeScreenAdapter;
    }

    public IWeexRequireModuleAdapter getRequireModuleAdapter() {
        return this.mRequireModuleAdapter;
    }

    public void setRequireModuleAdapter(IWeexRequireModuleAdapter iWeexRequireModuleAdapter) {
        this.mRequireModuleAdapter = iWeexRequireModuleAdapter;
    }

    public boolean isUseGlobalSingleJSThread() {
        return this.mUseGlobalSingleJSThread;
    }

    public void setUseGlobalSingleJSThread(boolean z) {
        this.mUseGlobalSingleJSThread = z;
    }

    public String getBusinessID() {
        return this.mBusinessID;
    }

    public void setBusinessID(String str) {
        this.mBusinessID = str;
    }

    public boolean isLongLiveInstance() {
        return this.mIsLongLiveInstance;
    }

    public void setLongLiveInstance(boolean z) {
        this.mIsLongLiveInstance = z;
    }

    public WeexEmbedPresentMode getWeexEmbedPresentMode() {
        return this.weexEmbedPresentMode;
    }

    public void setWeexEmbedPresentMode(WeexEmbedPresentMode weexEmbedPresentMode) {
        this.weexEmbedPresentMode = weexEmbedPresentMode;
    }

    public boolean isFinishApmOnStop() {
        return this.mFinishApmOnStop;
    }

    public void setFinishApmOnStop(boolean z) {
        this.mFinishApmOnStop = z;
    }

    public WeexAPMCallback getWeexAPMCallback() {
        return this.mWeexAPMCallback;
    }

    public void setWeexAPMCallback(WeexAPMCallback weexAPMCallback) {
        this.mWeexAPMCallback = weexAPMCallback;
    }
}
