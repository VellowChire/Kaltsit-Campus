package com.alipay.mobile.bqcscanservice;

/* JADX INFO: loaded from: classes2.dex */
public interface BQCScanCallback {
    void onCameraAutoFocus(boolean z);

    void onCameraClose();

    void onCameraFrameRecognized(boolean z, long j);

    void onCameraManualFocusResult(boolean z);

    void onCameraOpened();

    void onCameraParametersSetFailed();

    void onCameraReady();

    void onEngineLoadSuccess();

    void onError(BQCScanError bQCScanError);

    void onOuterEnvDetected(boolean z);

    void onParametersSetted(long j);

    void onPreOpenCamera();

    void onPreviewFrameShow();

    void onSetEnable();

    void onStartingPreview();

    void onSurfaceAvaliable();

    void onSurfaceUpdated();
}
