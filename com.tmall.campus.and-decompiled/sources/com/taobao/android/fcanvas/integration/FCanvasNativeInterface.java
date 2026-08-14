package com.taobao.android.fcanvas.integration;

import android.graphics.Bitmap;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.taobao.android.fcanvas.integration.bridge.FCanvasJNIBridge;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class FCanvasNativeInterface {
    private final FCanvasJNIBridge mJNIBridge;

    @Keep
    public interface ImageLoadCallback {
        void onLoadComplete(String str, Bitmap bitmap, boolean z);
    }

    public FCanvasNativeInterface(@NonNull FCanvasJNIBridge fCanvasJNIBridge) {
        this.mJNIBridge = fCanvasJNIBridge;
    }

    public void createOnScreenCanvas(@NonNull String str, int i, int i2, int i3) {
        FCanvasJNIBridge.nCreateNativeFCanvas(str, i, i2, i3, false);
    }

    public void createOffScreenCanvas(@NonNull String str, int i, int i2, int i3) {
        FCanvasJNIBridge.nCreateNativeFCanvas(str, i, i2, i3, true);
    }

    public void resizeCanvas(String str, int i, int i2, int i3, int i4) {
        FCanvasJNIBridge.nResizeFCanvas(str, i, i2, i3, i4);
    }

    public void pause() {
        FCanvasJNIBridge fCanvasJNIBridge = this.mJNIBridge;
        if (fCanvasJNIBridge != null) {
            fCanvasJNIBridge.pause();
        }
    }

    public void resume() {
        FCanvasJNIBridge fCanvasJNIBridge = this.mJNIBridge;
        if (fCanvasJNIBridge != null) {
            fCanvasJNIBridge.resume();
        }
    }
}
