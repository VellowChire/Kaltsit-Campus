package com.kwad.sdk.api.model;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class NativeAdExtraData {
    private boolean enableRotate = true;
    private boolean enableShake;
    private int showLiveStatus;
    private int showLiveStyle;

    public NativeAdExtraData setEnableShake(boolean z) {
        this.enableShake = z;
        return this;
    }

    public NativeAdExtraData setEnableRotate(boolean z) {
        this.enableRotate = z;
        return this;
    }

    public boolean isEnableShake() {
        return this.enableShake;
    }

    public boolean isEnableRotate() {
        return this.enableRotate;
    }

    public NativeAdExtraData setShowLiveStatus(int i) {
        this.showLiveStatus = i;
        return this;
    }

    public int getShowLiveStatus() {
        return this.showLiveStatus;
    }

    public NativeAdExtraData setShowLiveStyle(int i) {
        this.showLiveStyle = i;
        return this;
    }

    public int getShowLiveStyle() {
        return this.showLiveStyle;
    }
}
