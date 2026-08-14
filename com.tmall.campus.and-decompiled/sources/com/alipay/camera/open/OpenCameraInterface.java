package com.alipay.camera.open;

import android.hardware.Camera;
import com.alipay.mobile.bqcscanservice.MPaasLogger;
import com.alipay.mobile.bqcscanservice.behavior.WalletBury;

/* JADX INFO: loaded from: classes2.dex */
public final class OpenCameraInterface {
    public static final int NO_REQUESTED_CAMERA = -1;
    private static final String TAG = "OpenCameraInterface";
    private static boolean enableCameraDefaultTolerant = false;
    public static int sCameraId = -1;
    public static int sCameraIdBackup = -1;

    private OpenCameraInterface() {
    }

    public static void setEnableCameraDefaultTolerant(boolean z) {
        enableCameraDefaultTolerant = z;
        MPaasLogger.m2337d(TAG, "setEnableCameraDefaultTolerant enable= " + z);
    }

    public static void setCameraIdBackup(String str) {
        MPaasLogger.m2337d(TAG, "setCameraIdBackup: " + str);
        try {
            if (str == null) {
                sCameraIdBackup = -1;
            } else {
                sCameraIdBackup = Integer.parseInt(str);
            }
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "setCameraIdBackup: " + e.getMessage());
            sCameraIdBackup = -1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.StringBuilder] */
    public static Camera open(final int i, final boolean z) throws RuntimeException {
        int numberOfCameras = Camera.getNumberOfCameras();
        if (numberOfCameras > 0) {
            int i2 = 0;
            ?? r4 = 0;
            while (true) {
                if (i2 >= numberOfCameras) {
                    break;
                }
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i2, cameraInfo);
                int i3 = cameraInfo.facing;
                r4 = r4;
                if (i3 == 1) {
                    r4 = 1;
                }
                if (i3 == i) {
                    MPaasLogger.m2337d(TAG, "The original orientation of camera is " + cameraInfo.orientation);
                    break;
                }
                i2++;
                r4 = r4;
            }
            MPaasLogger.m2337d(TAG, "numCameras=" + numberOfCameras + "^indexOfBack=" + i2 + "^advancedOpen=" + z + "^sCameraIdBackup=" + sCameraIdBackup + "^hasFrontCamera=" + r4 + "cameraFacing=" + i + "^enableCameraDefaultTolerant=" + enableCameraDefaultTolerant);
            if (i2 >= numberOfCameras) {
                MPaasLogger.m2337d(TAG, "Requested camera does not exist,indexOfBack= " + i2);
                sCameraId = -1;
                if (i == 0 && r4 != 0) {
                    throw new RuntimeException("Requested camera does not exist");
                }
                Class cls = Integer.TYPE;
                WalletBury.addWalletBury("recordOpenCameraFaultTolerant", new Class[]{cls, cls}, new Object[]{1, Integer.valueOf((int) r4)});
                throw new RuntimeException("Requested Front Camera not exit");
            }
            sCameraId = i2;
            MPaasLogger.m2337d(TAG, "#2 Opening camera #" + i2 + " sCameraId=" + sCameraId + " cameraFacing=" + i);
            Camera cameraOpen = Camera.open(i2);
            if (cameraOpen == null) {
                sCameraId = -1;
                sCameraIdBackup = -1;
                if (enableCameraDefaultTolerant) {
                    MPaasLogger.m2337d(TAG, "#3 Opening camera");
                    cameraOpen = Camera.open();
                    int i4 = cameraOpen != null ? 1 : 0;
                    Class cls2 = Integer.TYPE;
                    WalletBury.addWalletBury("recordOpenCameraFaultTolerant", new Class[]{cls2, cls2}, new Object[]{3, Integer.valueOf(i4)});
                }
                if (cameraOpen == null) {
                    throw new RuntimeException("openCamera is failed and camera is null");
                }
            }
            MPaasLogger.m2337d(TAG, "The object camera Id is " + sCameraId);
            cameraOpen.setErrorCallback(new Camera.ErrorCallback() { // from class: com.alipay.camera.open.OpenCameraInterface.1
                @Override // android.hardware.Camera.ErrorCallback
                public void onError(int i5, Camera camera) {
                    MPaasLogger.m2337d(OpenCameraInterface.TAG, "ErrorCallback error: " + i5);
                    Class cls3 = Integer.TYPE;
                    WalletBury.addWalletBury("recordCameraErrorCallback", new Class[]{cls3, cls3, Boolean.TYPE}, new Object[]{Integer.valueOf(i5), Integer.valueOf(i), Boolean.valueOf(z)});
                }
            });
            return cameraOpen;
        }
        sCameraId = -1;
        throw new RuntimeException("No Cameras");
    }
}
