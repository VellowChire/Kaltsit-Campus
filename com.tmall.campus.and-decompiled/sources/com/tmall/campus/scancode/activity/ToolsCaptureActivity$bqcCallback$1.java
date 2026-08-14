package com.tmall.campus.scancode.activity;

import com.alipay.mobile.bqcscanservice.BQCScanCallback;
import com.alipay.mobile.bqcscanservice.BQCScanError;
import com.alipay.mobile.bqcscanservice.CameraHandler;
import com.p1574uc.webview.export.media.MessageID;
import com.tmall.campus.scancode.R$string;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ToolsCaptureActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0005H\u0016J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\nH\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016J\b\u0010\u0019\u001a\u00020\u0003H\u0016J\b\u0010\u001a\u001a\u00020\u0003H\u0016J\b\u0010\u001b\u001a\u00020\u0003H\u0016J\b\u0010\u001c\u001a\u00020\u0003H\u0016J\b\u0010\u001d\u001a\u00020\u0003H\u0016¨\u0006\u001e"}, m86443d2 = {"com/tmall/campus/scancode/activity/ToolsCaptureActivity$bqcCallback$1", "Lcom/alipay/mobile/bqcscanservice/BQCScanCallback;", "onCameraAutoFocus", "", "success", "", "onCameraClose", "onCameraFrameRecognized", "recognized", "duration", "", "onCameraManualFocusResult", "b", "onCameraOpened", "onCameraParametersSetFailed", "onCameraReady", "onEngineLoadSuccess", MessageID.onError, "bqcError", "Lcom/alipay/mobile/bqcscanservice/BQCScanError;", "onOuterEnvDetected", "shouldShow", "onParametersSetted", "pcode", "onPreOpenCamera", "onPreviewFrameShow", "onSetEnable", "onStartingPreview", "onSurfaceAvaliable", "onSurfaceUpdated", "campus_scancode_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ToolsCaptureActivity$bqcCallback$1 implements BQCScanCallback {
    public final /* synthetic */ ToolsCaptureActivity this$0;

    @Override // com.alipay.mobile.bqcscanservice.BQCScanCallback
    public void onCameraAutoFocus(boolean success) {
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanCallback
    public void onCameraClose() {
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanCallback
    public void onCameraFrameRecognized(boolean recognized, long duration) {
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanCallback
    public void onCameraManualFocusResult(boolean b) {
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanCallback
    public void onCameraParametersSetFailed() {
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanCallback
    public void onCameraReady() {
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanCallback
    public void onEngineLoadSuccess() {
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanCallback
    public void onOuterEnvDetected(boolean shouldShow) {
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanCallback
    public void onPreOpenCamera() {
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanCallback
    public void onSetEnable() {
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanCallback
    public void onStartingPreview() {
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanCallback
    public void onSurfaceUpdated() {
    }

    public ToolsCaptureActivity$bqcCallback$1(ToolsCaptureActivity toolsCaptureActivity) {
        this.this$0 = toolsCaptureActivity;
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanCallback
    public void onParametersSetted(final long pcode) {
        if (this.this$0.isFinishing()) {
            return;
        }
        final ToolsCaptureActivity toolsCaptureActivity = this.this$0;
        toolsCaptureActivity.runOnUiThread(new Runnable() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$bqcCallback$1$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ToolsCaptureActivity$bqcCallback$1.onParametersSetted$lambda$0(toolsCaptureActivity, pcode);
            }
        });
    }

    public static final void onParametersSetted$lambda$0(ToolsCaptureActivity this$0, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.postcode = j;
        this$0.bqcServiceSetup = true;
        this$0.configPreviewAndRecognitionEngine();
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanCallback
    public void onSurfaceAvaliable() {
        CameraHandler cameraHandler;
        if (this.this$0.pauseOrResume == -1 || (cameraHandler = this.this$0.cameraScanHandler) == null) {
            return;
        }
        cameraHandler.onSurfaceViewAvailable();
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanCallback
    public void onCameraOpened() {
        int unused = this.this$0.pauseOrResume;
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanCallback
    public void onPreviewFrameShow() {
        if (this.this$0.pauseOrResume == -1 || this.this$0.isFinishing()) {
            return;
        }
        final ToolsCaptureActivity toolsCaptureActivity = this.this$0;
        toolsCaptureActivity.runOnUiThread(new Runnable() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$bqcCallback$1$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                ToolsCaptureActivity$bqcCallback$1.onPreviewFrameShow$lambda$1(toolsCaptureActivity);
            }
        });
    }

    public static final void onPreviewFrameShow$lambda$1(ToolsCaptureActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.initScanRect();
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanCallback
    public void onError(@NotNull BQCScanError bqcError) {
        Intrinsics.checkNotNullParameter(bqcError, "bqcError");
        if (this.this$0.pauseOrResume == -1 || this.this$0.isFinishing()) {
            return;
        }
        final ToolsCaptureActivity toolsCaptureActivity = this.this$0;
        toolsCaptureActivity.runOnUiThread(new Runnable() { // from class: com.tmall.campus.scancode.activity.ToolsCaptureActivity$bqcCallback$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ToolsCaptureActivity$bqcCallback$1.onError$lambda$2(toolsCaptureActivity);
            }
        });
    }

    public static final void onError$lambda$2(ToolsCaptureActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R$string.camera_open_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this$0.showAlertDialog(string);
    }
}
