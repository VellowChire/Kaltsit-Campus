package com.alibaba.android.ultron.vfw.instance;

/* JADX INFO: loaded from: classes2.dex */
public class UltronInstanceConfig {
    public int containerRefreshType;
    public String mModuleName;
    public boolean mGzip = false;
    public boolean mUseRenderErrorAlert = true;
    public int componentDebugMark = 1001;

    public UltronInstanceConfig moduleName(String str) {
        this.mModuleName = str;
        return this;
    }

    public String getModuleName() {
        return this.mModuleName;
    }

    public boolean getGzip() {
        return this.mGzip;
    }

    public boolean isUseRenderErrorAlert() {
        return this.mUseRenderErrorAlert;
    }

    @Deprecated
    public UltronInstanceConfig setContainerRefreshType(int i) {
        this.containerRefreshType = i;
        return this;
    }

    public int getComponentDebugMark() {
        return this.componentDebugMark;
    }
}
