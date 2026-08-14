package com.alipay.camera;

import android.hardware.Camera;
import com.alipay.camera.open.OpenCameraInterface;
import com.alipay.mobile.bqcscanservice.MPaasLogger;
import com.alipay.mobile.bqcscanservice.behavior.WalletBury;

/* JADX INFO: loaded from: classes2.dex */
public class CameraPreControl {
    public static final String TAG = "CameraPreControl";
    private Camera theCamera;

    public void openCamera() {
        MPaasLogger.m2337d(TAG, "start to preOpenCamera()");
        boolean z = true;
        try {
            this.theCamera = OpenCameraInterface.open(0, true);
            MPaasLogger.m2337d(TAG, "end of preOpenCamera()");
            Class[] clsArr = {Boolean.TYPE};
            Object[] objArr = new Object[1];
            if (this.theCamera == null) {
                z = false;
            }
            objArr[0] = Boolean.valueOf(z);
            WalletBury.addWalletBury("recordPreCameraOpenResult", clsArr, objArr);
        } catch (RuntimeException e) {
            MPaasLogger.m2337d(TAG, "open Camera error: " + e.getMessage());
            this.theCamera = null;
        }
    }

    public Camera getTheCamera() {
        return this.theCamera;
    }

    public void closeCamera() {
        Camera camera = this.theCamera;
        if (camera != null) {
            camera.release();
            this.theCamera = null;
        }
    }
}
