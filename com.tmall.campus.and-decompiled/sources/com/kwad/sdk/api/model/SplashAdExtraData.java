package com.kwad.sdk.api.model;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class SplashAdExtraData {
    private boolean isDisableRotate;
    private boolean isDisableShake;
    private boolean isDisableSlide;

    public boolean getDisableShakeStatus() {
        return this.isDisableShake;
    }

    public void setDisableShakeStatus(boolean z) {
        this.isDisableShake = z;
    }

    public boolean getDisableRotateStatus() {
        return this.isDisableRotate;
    }

    public void setDisableRotateStatus(boolean z) {
        this.isDisableRotate = z;
    }

    public boolean getDisableSlideStatus() {
        return this.isDisableSlide;
    }

    public void setDisableSlideStatus(boolean z) {
        this.isDisableSlide = z;
    }
}
