package com.alipay.camera;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.hardware.camera2.CameraCharacteristics;
import android.os.AsyncTask;
import android.os.Message;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import com.alipay.camera.open.OpenCameraInterface;
import com.alipay.camera.util.CameraConfigurationUtils;
import com.alipay.camera.util.CameraFocusParamConfig;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.alipay.mobile.bqcscanservice.CameraHandler;
import com.alipay.mobile.bqcscanservice.MPaasLogger;
import com.alipay.mobile.bqcscanservice.behavior.WalletBury;
import com.alipay.mobile.bqcscanservice.impl.BQCScanController;
import com.alipay.mobile.bqcscanservice.monitor.ScanExceptionHandler;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class CameraManager implements CameraHandler.OnMessageHandleCallback {
    public static final float MAX_ZOOM_RATE = 0.6f;
    public static final float MIN_ZOOM_RATE = 0.0f;
    private static final String TAG = "CameraManager";
    public static boolean sStatisticsCameraInfo;
    private final int DELAY_TIME_5_SECONDS_BY_MS;
    private NewAutoFocusManager autoFocusManager;
    private Camera camera;
    private int cameraDisplayOrientation;
    private boolean canInvokeManual;
    private final CameraConfigurationManager configManager;
    private boolean inDebugMode;
    private Camera.AutoFocusCallback mAutoCallback;
    private BQCScanController mBqcScanController;
    private CameraHandler mCameraHandler;
    private Camera.Parameters mCurCameraParameters;
    private boolean mNeedCancelAutoFocus;
    private boolean mStopCancelFocus;
    private Point previewResolution;
    private Point previewViewResolution;
    private boolean previewing;
    private Point screenResolution;

    public void setBqcScanController(BQCScanController bQCScanController) {
        this.mBqcScanController = bQCScanController;
    }

    public void setStopCancelFocus(boolean z) {
        this.mStopCancelFocus = z;
    }

    public boolean getCanInvokeManualFocus() {
        return this.canInvokeManual;
    }

    public CameraManager(Context context, Camera.Parameters parameters, Point point, Point point2, CameraHandler cameraHandler) {
        this(context, parameters, point, point2, cameraHandler, null);
    }

    public CameraManager(Context context, Camera.Parameters parameters, Point point, Point point2, CameraHandler cameraHandler, Point point3) {
        this.previewViewResolution = null;
        this.DELAY_TIME_5_SECONDS_BY_MS = 5000;
        this.canInvokeManual = true;
        this.mStopCancelFocus = false;
        this.screenResolution = point;
        this.previewResolution = point2;
        this.configManager = new CameraConfigurationManager(context, point, point2);
        this.mCurCameraParameters = parameters;
        this.mCameraHandler = cameraHandler;
        this.previewViewResolution = point3;
        if (sStatisticsCameraInfo) {
            buryCameraInfo(context);
        }
    }

    private void buryCameraInfo(final Context context) {
        new AsyncTask<Object, Object, Object>() { // from class: com.alipay.camera.CameraManager.1
            @Override // android.os.AsyncTask
            public Object doInBackground(Object... objArr) {
                String[] cameraIdList;
                Context context2 = context;
                if (context2 != null) {
                    try {
                        android.hardware.camera2.CameraManager cameraManager = (android.hardware.camera2.CameraManager) context2.getSystemService("camera");
                        if (cameraManager != null && (cameraIdList = cameraManager.getCameraIdList()) != null && cameraIdList.length > 0) {
                            Integer num = (Integer) cameraManager.getCameraCharacteristics(cameraIdList[0]).get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
                            num.intValue();
                            WalletBury.addWalletBury("recordCamera2Support", new Class[]{Integer.TYPE}, new Object[]{num});
                        }
                        return null;
                    } catch (Exception e) {
                        MPaasLogger.m2338e(CameraManager.TAG, "buryCameraInfo: " + e.getMessage());
                    }
                }
                return null;
            }
        }.execute(new Object[0]);
    }

    public void resetCurCameraParameters() {
        this.mCurCameraParameters = null;
    }

    public void setInDebugMode(boolean z) {
        this.inDebugMode = z;
        CameraConfigurationManager cameraConfigurationManager = this.configManager;
        if (cameraConfigurationManager != null) {
            cameraConfigurationManager.setDebugMode(z);
        }
    }

    public void setSupportFocusArea(boolean z) {
        CameraConfigurationManager cameraConfigurationManager = this.configManager;
        if (cameraConfigurationManager != null) {
            cameraConfigurationManager.setSupportFocusArea(z);
        }
    }

    public void setConfigSupportExposure(boolean z) {
        CameraConfigurationManager cameraConfigurationManager = this.configManager;
        if (cameraConfigurationManager != null) {
            cameraConfigurationManager.setSupportExposureState(z);
        }
    }

    public void setConfigSupportMeteringArea(boolean z) {
        CameraConfigurationManager cameraConfigurationManager = this.configManager;
        if (cameraConfigurationManager != null) {
            cameraConfigurationManager.setSupportMeteringArea(z);
        }
    }

    public void setConfigFocusMode(String str) {
        CameraConfigurationManager cameraConfigurationManager = this.configManager;
        if (cameraConfigurationManager != null) {
            cameraConfigurationManager.setConfigFocusMode(str);
        }
    }

    public void setFocusRegion(Rect rect) {
        CameraConfigurationManager cameraConfigurationManager = this.configManager;
        if (cameraConfigurationManager != null) {
            cameraConfigurationManager.setFocusRegion(rect);
        }
        CameraHandler cameraHandler = this.mCameraHandler;
        if (cameraHandler != null) {
            cameraHandler.sendMessage(CameraHandler.SET_FOCUS_AREA.intValue());
        }
    }

    public void setMeteringRegion(Rect rect) {
        CameraConfigurationManager cameraConfigurationManager = this.configManager;
        if (cameraConfigurationManager != null) {
            cameraConfigurationManager.setMeteringRegion(rect);
        }
        CameraHandler cameraHandler = this.mCameraHandler;
        if (cameraHandler != null) {
            cameraHandler.sendMessage(CameraHandler.SET_METERING_AREA.intValue());
        }
    }

    public void setConfigFocusRadius(String str) {
        MPaasLogger.m2337d(TAG, "setConfigFocusRadius: " + str);
        try {
            int i = Integer.parseInt(str);
            CameraConfigurationManager cameraConfigurationManager = this.configManager;
            if (cameraConfigurationManager == null || i <= 0) {
                return;
            }
            cameraConfigurationManager.setFocusRadius(i);
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "setConfigFocusRadius: " + e.getMessage());
        }
    }

    public void setSupportPictureSize(boolean z) {
        CameraConfigurationManager cameraConfigurationManager = this.configManager;
        if (cameraConfigurationManager != null) {
            cameraConfigurationManager.setSupportPictureSize(z);
        }
    }

    public void setFocusPosition(int i, int i2) {
        CameraConfigurationManager cameraConfigurationManager = this.configManager;
        if (cameraConfigurationManager != null) {
            cameraConfigurationManager.setFocusPosition(i, i2);
        }
        CameraHandler cameraHandler = this.mCameraHandler;
        if (cameraHandler != null) {
            cameraHandler.sendMessage(CameraHandler.CLICK_FOCUS_AREA.intValue());
        }
    }

    public void setCameraOpened(Camera camera) {
        this.camera = camera;
    }

    public void adjustExposureState(int i) {
        if (this.mCameraHandler != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = CameraHandler.ADJUST_EXPOSURE_STATE.intValue();
            messageObtain.arg1 = i;
            this.mCameraHandler.sendMessage(messageObtain);
        }
    }

    public int getCameraDisplayOrientation() {
        return this.cameraDisplayOrientation;
    }

    public int getPreviewWidth() {
        Point point = this.previewResolution;
        if (point == null) {
            return -1;
        }
        return point.x;
    }

    public Integer getMaxExposureIndex() {
        Camera.Parameters parameters = this.mCurCameraParameters;
        if (parameters != null) {
            return Integer.valueOf(parameters.getMaxExposureCompensation());
        }
        return null;
    }

    public Integer getMinExposureIndex() {
        Camera.Parameters parameters = this.mCurCameraParameters;
        if (parameters != null) {
            return Integer.valueOf(parameters.getMinExposureCompensation());
        }
        return null;
    }

    public void setExposureState(int i) {
        if (this.mCameraHandler != null) {
            Message messageObtain = Message.obtain();
            messageObtain.arg1 = i;
            messageObtain.what = CameraHandler.SET_EXPOSURE_STATE.intValue();
            this.mCameraHandler.sendMessage(messageObtain);
        }
    }

    public int getPreviewHeight() {
        Point point = this.previewResolution;
        if (point == null) {
            return -1;
        }
        return point.y;
    }

    public int getPictureFormat() {
        CameraConfigurationManager cameraConfigurationManager = this.configManager;
        if (cameraConfigurationManager != null) {
            return cameraConfigurationManager.getPreviewFmt();
        }
        return -1;
    }

    public Point getPreviewResolution() {
        return this.previewResolution;
    }

    public Point getScreenResolution() {
        return this.screenResolution;
    }

    public void setPreviewTexture(SurfaceTexture surfaceTexture) throws Exception {
        Camera camera = this.camera;
        if (camera == null) {
            return;
        }
        camera.setPreviewTexture(surfaceTexture);
    }

    public void setPreviewTextureNull() throws Exception {
        Camera camera = this.camera;
        if (camera == null) {
            return;
        }
        camera.setPreviewTexture(null);
    }

    public void setPreviewDisplayNull() throws Exception {
        Camera camera = this.camera;
        if (camera == null) {
            return;
        }
        camera.setPreviewDisplay(null);
    }

    public void setPreviewTexture(SurfaceHolder surfaceHolder) throws Exception {
        Camera camera = this.camera;
        if (camera == null) {
            return;
        }
        camera.setPreviewDisplay(surfaceHolder);
    }

    public void setNeedCancelAutoFocus(boolean z) {
        this.mNeedCancelAutoFocus = z;
    }

    public void openDriver() throws RuntimeException {
        openDriver(0);
    }

    public void openDriver(int i) {
        if (this.camera == null) {
            this.camera = OpenCameraInterface.open(i, false);
        }
    }

    public void setPreviewParameters() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Camera camera = this.camera;
        boolean z = this.mCurCameraParameters == null;
        MPaasLogger.m2337d(TAG, "setPreviewParameters: " + this.mCurCameraParameters);
        if (this.mCurCameraParameters == null || this.screenResolution == null || this.previewResolution == null) {
            this.mCurCameraParameters = this.configManager.initFromCameraParameters(camera, this.previewViewResolution);
            this.screenResolution = this.configManager.getScreenResolution();
            this.previewResolution = this.configManager.getPreviewSize();
        }
        try {
            MPaasLogger.m2337d(TAG, "supportFocusArea: " + this.configManager.getSupportFocusArea() + ", supportMeteringArea: " + this.configManager.getSupportMeteringArea());
            Camera.Parameters parameters = this.mCurCameraParameters;
            if (parameters != null) {
                if (!z && parameters.getMaxNumFocusAreas() > 0) {
                    this.mCurCameraParameters.setFocusAreas(null);
                }
                if (!z && this.mCurCameraParameters.getMaxNumMeteringAreas() > 0) {
                    this.mCurCameraParameters.setMeteringAreas(null);
                }
                CameraConfigurationManager cameraConfigurationManager = this.configManager;
                if (cameraConfigurationManager != null && cameraConfigurationManager.getSupportExposure()) {
                    int minExposureCompensation = this.mCurCameraParameters.getMinExposureCompensation();
                    int maxExposureCompensation = this.mCurCameraParameters.getMaxExposureCompensation();
                    if (minExposureCompensation != 0 && maxExposureCompensation != 0) {
                        this.mCurCameraParameters.setExposureCompensation(0);
                    }
                }
            }
            Camera.Parameters desiredCameraParameters = this.configManager.setDesiredCameraParameters(camera, this.mCurCameraParameters, OpenCameraInterface.sCameraId);
            this.mCurCameraParameters = desiredCameraParameters;
            if (desiredCameraParameters != null) {
                WalletBury.addWalletBury("recordCameraParamsDetail", new Class[]{Camera.Parameters.class}, new Object[]{desiredCameraParameters});
            }
            if (this.mNeedCancelAutoFocus) {
                MPaasLogger.m2337d(TAG, "Need Cancel AutoFocus First");
                this.camera.cancelAutoFocus();
            }
        } catch (RuntimeException e) {
            WalletBury.addWalletBury("recordCameraParameterSetFail", new Class[]{Integer.TYPE, String.class}, new Object[]{1, e.getMessage()});
            MPaasLogger.m2342w(TAG, "Camera rejected parameters. Setting only minimal safe-mode parameters, errormsg: " + e.getMessage());
            MPaasLogger.m2340i(TAG, "Resetting to saved camera params");
            try {
                BQCScanController bQCScanController = this.mBqcScanController;
                if (bQCScanController != null) {
                    bQCScanController.reportCameraParametersSetFailed();
                }
            } catch (Exception e2) {
                MPaasLogger.m2339e(TAG, "SetPreviewParametersFailed", e2);
            }
            Camera.Parameters parameters2 = this.mCurCameraParameters;
            if (parameters2 != null) {
                try {
                    this.mCurCameraParameters = this.configManager.setDesiredCameraParameters(camera, parameters2, OpenCameraInterface.sCameraId);
                } catch (RuntimeException e3) {
                    MPaasLogger.m2342w(TAG, "Camera rejected even safe-mode parameters! No configuration, errormsg: " + e3.getMessage());
                    WalletBury.addWalletBury("recordCameraParameterSetFail", new Class[]{Integer.TYPE, String.class}, new Object[]{2, e3.getMessage()});
                }
            }
        }
        MPaasLogger.m2337d(TAG, "End of Setting Preview Parameters");
        this.cameraDisplayOrientation = this.configManager.getCameraDisplayOrientation();
        this.previewResolution = this.configManager.getPreviewSize();
        MPaasLogger.m2337d(TAG, "End previewSize: " + this.previewResolution.x + TextNode.PADDING_TEXT + this.previewResolution.y);
        WalletBury.addWalletBury("recordSetCameraParamDuringTime", new Class[]{Long.TYPE}, new Object[]{Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)});
    }

    public boolean isOpen() {
        return this.camera != null;
    }

    public void closeDriver() {
        Camera camera = this.camera;
        if (camera != null) {
            camera.release();
            this.camera = null;
        }
    }

    public void startPreview() {
        CameraFocusParamConfig focusParamConfig;
        CameraHandler cameraHandler = this.mCameraHandler;
        if (cameraHandler != null) {
            cameraHandler.addCallback(CameraHandler.SECOND_FOCUS_DELAY_MESSAGE, this);
            this.mCameraHandler.addCallback(CameraHandler.SET_FOCUS_AREA, this);
            this.mCameraHandler.addCallback(CameraHandler.SET_METERING_AREA, this);
            this.mCameraHandler.addCallback(CameraHandler.CLICK_FOCUS_AREA, this);
            this.mCameraHandler.addCallback(CameraHandler.SET_EXPOSURE_STATE, this);
            this.mCameraHandler.addCallback(CameraHandler.ADJUST_EXPOSURE_STATE, this);
            this.mCameraHandler.addCallback(CameraHandler.AUTO_MANUAL_FOCUS, this);
        }
        Camera camera = this.camera;
        if (camera == null || this.previewing) {
            return;
        }
        MPaasLogger.m2337d(TAG, "start native startPreview()");
        camera.startPreview();
        MPaasLogger.m2337d(TAG, "end native startPreview()");
        this.previewing = true;
        if (this.inDebugMode) {
            return;
        }
        MPaasLogger.m2337d(TAG, "startPreview(): focusMode: " + this.configManager.getFocusMode());
        CameraConfigurationManager cameraConfigurationManager = this.configManager;
        if (cameraConfigurationManager == null || (focusParamConfig = cameraConfigurationManager.getFocusParamConfig()) == null) {
            return;
        }
        if (TextUtils.equals(focusParamConfig.getInitFocusMode(), "auto")) {
            NewAutoFocusManager newAutoFocusManager = new NewAutoFocusManager(this.camera, this.mCameraHandler);
            this.autoFocusManager = newAutoFocusManager;
            newAutoFocusManager.startAutoFocus();
        }
        if (focusParamConfig.getSecondDuration() > 0) {
            sendMessageDelayed(CameraHandler.SECOND_FOCUS_DELAY_MESSAGE.intValue(), focusParamConfig.getSecondDuration());
        }
    }

    public void delayStartAutoFocus() {
        Camera camera = this.camera;
        if (camera == null) {
            return;
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            if (!CameraConfigurationUtils.setAutoFocus(parameters)) {
                MPaasLogger.m2337d(TAG, "delayStartAutoFocus(): startAutoFocus error1");
                return;
            }
            this.camera.setParameters(parameters);
            CameraConfigurationManager cameraConfigurationManager = this.configManager;
            if (cameraConfigurationManager != null) {
                cameraConfigurationManager.updateFocusMode("auto");
            }
            NewAutoFocusManager newAutoFocusManager = this.autoFocusManager;
            if (newAutoFocusManager != null) {
                newAutoFocusManager.stopAutoFocus();
                this.autoFocusManager.destroy();
            }
            NewAutoFocusManager newAutoFocusManager2 = new NewAutoFocusManager(this.camera, this.mCameraHandler);
            this.autoFocusManager = newAutoFocusManager2;
            newAutoFocusManager2.startAutoFocus();
        } catch (Exception e) {
            MPaasLogger.m2338e(TAG, "startAutoFocus error2, " + e.getMessage());
        }
    }

    public void refocus() {
        NewAutoFocusManager newAutoFocusManager = this.autoFocusManager;
        if (newAutoFocusManager != null) {
            newAutoFocusManager.stopAutoFocus();
            this.autoFocusManager.startAutoFocus();
        }
    }

    public void stopAutoFocus() {
        NewAutoFocusManager newAutoFocusManager = this.autoFocusManager;
        if (newAutoFocusManager != null) {
            newAutoFocusManager.stopAutoFocus();
        }
    }

    public void stopPreview() {
        NewAutoFocusManager newAutoFocusManager = this.autoFocusManager;
        if (newAutoFocusManager != null) {
            newAutoFocusManager.stopAutoFocus();
            this.autoFocusManager = null;
        }
        CameraHandler cameraHandler = this.mCameraHandler;
        if (cameraHandler != null) {
            Integer num = CameraHandler.SECOND_FOCUS_DELAY_MESSAGE;
            cameraHandler.clearMessages(num.intValue());
            this.mCameraHandler.removeCallback(num);
            CameraHandler cameraHandler2 = this.mCameraHandler;
            Integer num2 = CameraHandler.SET_FOCUS_AREA;
            cameraHandler2.clearMessages(num2.intValue());
            this.mCameraHandler.removeCallback(num2);
            CameraHandler cameraHandler3 = this.mCameraHandler;
            Integer num3 = CameraHandler.CLICK_FOCUS_AREA;
            cameraHandler3.clearMessages(num3.intValue());
            this.mCameraHandler.removeCallback(num3);
            CameraHandler cameraHandler4 = this.mCameraHandler;
            Integer num4 = CameraHandler.SET_EXPOSURE_STATE;
            cameraHandler4.clearMessages(num4.intValue());
            this.mCameraHandler.removeCallback(num4);
            CameraHandler cameraHandler5 = this.mCameraHandler;
            Integer num5 = CameraHandler.ADJUST_EXPOSURE_STATE;
            cameraHandler5.clearMessages(num5.intValue());
            this.mCameraHandler.removeCallback(num5);
            CameraHandler cameraHandler6 = this.mCameraHandler;
            Integer num6 = CameraHandler.AUTO_MANUAL_FOCUS;
            cameraHandler6.clearMessages(num6.intValue());
            this.mCameraHandler.removeCallback(num6);
            CameraHandler cameraHandler7 = this.mCameraHandler;
            Integer num7 = CameraHandler.SET_METERING_AREA;
            cameraHandler7.clearMessages(num7.intValue());
            this.mCameraHandler.removeCallback(num7);
        }
        Camera camera = this.camera;
        if (camera != null && this.previewing) {
            if (this.mStopCancelFocus) {
                camera.cancelAutoFocus();
            }
            this.camera.stopPreview();
            this.previewing = false;
        }
        this.mBqcScanController = null;
    }

    public void setTorch(final boolean z) {
        CameraHandler cameraHandler = this.mCameraHandler;
        if (cameraHandler != null) {
            cameraHandler.post(new Runnable() { // from class: com.alipay.camera.CameraManager.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (z == CameraManager.this.configManager.getTorchState(CameraManager.this.camera) || CameraManager.this.camera == null) {
                            return;
                        }
                        if (CameraManager.this.autoFocusManager != null) {
                            CameraManager.this.autoFocusManager.stopAutoFocus();
                        }
                        CameraManager.this.configManager.setTorch(CameraManager.this.camera, z);
                        if (CameraManager.this.autoFocusManager != null) {
                            CameraManager.this.autoFocusManager.startAutoFocus();
                        }
                    } catch (ScanExceptionHandler.TorchException e) {
                        MPaasLogger.m2338e(CameraManager.TAG, "setTorch: " + e.getMessage());
                    }
                }
            });
        }
    }

    public void requestPreviewFrameWithBuffer(Camera.PreviewCallback previewCallback) {
        Camera camera = this.camera;
        if (camera != null) {
            try {
                camera.setPreviewCallbackWithBuffer(previewCallback);
            } catch (Exception e) {
                MPaasLogger.m2339e(TAG, e.getMessage(), e);
            }
        }
    }

    public int getZoomParameter() {
        Camera camera = this.camera;
        if (camera != null) {
            return camera.getParameters().getZoom();
        }
        return -1;
    }

    public float getZoomFactor() {
        Camera camera = this.camera;
        if (camera != null) {
            List<Integer> zoomRatios = camera.getParameters().getZoomRatios();
            int zoomParameter = getZoomParameter();
            if (zoomRatios != null && zoomParameter >= 0 && zoomParameter < zoomRatios.size()) {
                return zoomRatios.get(zoomParameter).intValue() / 100.0f;
            }
        }
        return -1.0f;
    }

    public int getMaxZoom() {
        return this.camera.getParameters().getMaxZoom();
    }

    public void setZoomParameter(final int i) {
        CameraHandler cameraHandler = this.mCameraHandler;
        if (cameraHandler != null) {
            cameraHandler.post(new Runnable() { // from class: com.alipay.camera.CameraManager.3
                /* JADX WARN: Removed duplicated region for block: B:22:0x0070 A[Catch: Exception -> 0x003a, TRY_LEAVE, TryCatch #0 {Exception -> 0x003a, blocks: (B:3:0x0002, B:6:0x000b, B:8:0x0033, B:20:0x0056, B:22:0x0070, B:13:0x003c), top: B:26:0x0002 }] */
                /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() {
                    try {
                        if (CameraManager.this.camera == null) {
                            return;
                        }
                        Camera.Parameters parameters = CameraManager.this.camera.getParameters();
                        int maxZoom = (int) (((double) (parameters.getMaxZoom() * 0.6f)) + 0.5d);
                        int maxZoom2 = (int) (((double) (parameters.getMaxZoom() * 0.0f)) + 0.5d);
                        if (i == Integer.MIN_VALUE) {
                            if (parameters.getZoom() <= maxZoom2) {
                            }
                            MPaasLogger.m2337d(CameraManager.TAG, "The object Zoom is " + maxZoom);
                            if (parameters.isZoomSupported()) {
                                return;
                            }
                            parameters.setZoom(maxZoom);
                            CameraManager.this.camera.setParameters(parameters);
                            return;
                        }
                        int zoom = (int) (((double) parameters.getZoom()) + (((double) i) * 0.01d * ((double) maxZoom)));
                        if (zoom < maxZoom) {
                            maxZoom = zoom;
                        }
                        if (maxZoom >= maxZoom2) {
                            maxZoom2 = maxZoom;
                        }
                        maxZoom = maxZoom2;
                        MPaasLogger.m2337d(CameraManager.TAG, "The object Zoom is " + maxZoom);
                        if (parameters.isZoomSupported()) {
                        }
                    } catch (Exception e) {
                        WalletBury.addWalletBury("recordSetZoomException", new Class[]{Integer.TYPE}, new Object[]{Integer.valueOf(i)});
                        MPaasLogger.m2339e(CameraManager.TAG, "SetZoomParameters : " + i, e);
                    }
                }
            });
        }
    }

    public Camera getCamera() {
        return this.camera;
    }

    public int getBackCameraIndex() {
        return OpenCameraInterface.sCameraId;
    }

    public boolean getMaxPictureSizeValid() {
        Point pictureSize;
        CameraConfigurationManager cameraConfigurationManager = this.configManager;
        return cameraConfigurationManager != null && (pictureSize = cameraConfigurationManager.getPictureSize()) != null && pictureSize.x > 1000 && pictureSize.y > 1000;
    }

    public void setAutoFocusDelayTime(String str) {
        long j;
        try {
            j = Integer.parseInt(str);
            MPaasLogger.m2337d(TAG, "setAutoFocusDelayTime is " + j);
        } catch (Exception unused) {
            MPaasLogger.m2338e(TAG, "setAutoFocusDelayTime is error");
            j = 5000;
        }
        CameraConfigurationManager cameraConfigurationManager = this.configManager;
        if (cameraConfigurationManager != null) {
            cameraConfigurationManager.setConfigSecondAutoDelayDuration(j);
        }
    }

    public Camera.Parameters getCameraParameters() {
        return this.mCurCameraParameters;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFocusMode(String str) {
        CameraConfigurationManager cameraConfigurationManager;
        NewAutoFocusManager newAutoFocusManager = this.autoFocusManager;
        if (newAutoFocusManager != null) {
            newAutoFocusManager.destroy();
        }
        if (this.camera != null && (cameraConfigurationManager = this.configManager) != null) {
            cameraConfigurationManager.setConfigFocusMode(str);
            this.mCurCameraParameters = this.configManager.invokeFocusParameters(this.camera, this.mCurCameraParameters);
        }
        CameraFocusParamConfig focusParamConfig = this.configManager.getFocusParamConfig();
        if (focusParamConfig != null) {
            if (TextUtils.equals(focusParamConfig.getInitFocusMode(), "auto")) {
                NewAutoFocusManager newAutoFocusManager2 = new NewAutoFocusManager(this.camera, this.mCameraHandler);
                this.autoFocusManager = newAutoFocusManager2;
                newAutoFocusManager2.startAutoFocus();
            }
            if (focusParamConfig.getSecondDuration() > 0) {
                sendMessageDelayed(CameraHandler.SECOND_FOCUS_DELAY_MESSAGE.intValue(), focusParamConfig.getSecondDuration());
            }
        }
    }

    public void sendOperationCameraInstructions(final BQCCameraParam.CameraOperationInstruction cameraOperationInstruction, final String str, final String str2) {
        MPaasLogger.m2337d(TAG, "sendOperationCameraInstructions: " + cameraOperationInstruction + ", " + str + ", " + str2);
        if (str == null) {
            return;
        }
        this.mCameraHandler.post(new Runnable() { // from class: com.alipay.camera.CameraManager.4
            @Override // java.lang.Runnable
            public void run() {
                BQCCameraParam.CameraOperationInstruction cameraOperationInstruction2 = cameraOperationInstruction;
                if (cameraOperationInstruction2 == BQCCameraParam.CameraOperationInstruction.FOCUS_MODE) {
                    if (CameraManager.this.configManager == null) {
                        return;
                    }
                    CameraManager.this.setFocusMode(str);
                    return;
                }
                if (cameraOperationInstruction2 == BQCCameraParam.CameraOperationInstruction.SCENE_MODE) {
                    if (CameraManager.this.configManager == null) {
                        return;
                    }
                    CameraManager cameraManager = CameraManager.this;
                    cameraManager.mCurCameraParameters = cameraManager.configManager.setCameraScene(CameraManager.this.mCurCameraParameters, str);
                    if (CameraManager.this.camera != null) {
                        CameraManager.this.camera.setParameters(CameraManager.this.mCurCameraParameters);
                        return;
                    }
                    return;
                }
                if (cameraOperationInstruction2 == BQCCameraParam.CameraOperationInstruction.FOCUS_AREA) {
                    if (CameraManager.this.configManager == null) {
                        return;
                    }
                    if (TextUtils.equals(BQCCameraParam.FOCUS_AREA_RADIUS, str) && str2 != null) {
                        try {
                            CameraManager.this.configManager.setFocusRadius(Integer.parseInt(str2));
                            return;
                        } catch (Exception e) {
                            MPaasLogger.m2338e(CameraManager.TAG, e.getMessage());
                            return;
                        }
                    }
                    CameraManager.this.configManager.setSupportFocusArea(TextUtils.equals("open", str));
                    return;
                }
                if (cameraOperationInstruction2 == BQCCameraParam.CameraOperationInstruction.EXPOSURE_STATE) {
                    if (CameraManager.this.configManager == null) {
                        return;
                    }
                    if (TextUtils.equals("index", str) && str2 != null) {
                        try {
                            CameraManager.this.configManager.invokeExposure(CameraManager.this.camera, CameraManager.this.mCurCameraParameters, Integer.parseInt(str2));
                            return;
                        } catch (Exception e2) {
                            MPaasLogger.m2338e(CameraManager.TAG, e2.getMessage());
                            return;
                        }
                    }
                    CameraManager.this.configManager.setSupportExposureState(TextUtils.equals("open", str));
                    return;
                }
                if (cameraOperationInstruction2 == BQCCameraParam.CameraOperationInstruction.FOCUS_MANUAL && TextUtils.equals(str, BQCCameraParam.FOCUS_ONCE) && CameraManager.this.configManager != null) {
                    try {
                        if (TextUtils.equals(CameraManager.this.configManager.getFocusMode(), "auto") && CameraManager.this.autoFocusManager != null) {
                            MPaasLogger.m2337d(CameraManager.TAG, "Now is autoFocus mode");
                            return;
                        }
                        MPaasLogger.m2337d(CameraManager.TAG, "canInvokeManual: " + CameraManager.this.canInvokeManual);
                        if (!CameraManager.this.canInvokeManual || CameraManager.this.camera == null) {
                            return;
                        }
                        CameraManager.this.canInvokeManual = false;
                        if (CameraManager.this.mAutoCallback == null) {
                            CameraManager.this.mAutoCallback = new Camera.AutoFocusCallback() { // from class: com.alipay.camera.CameraManager.4.1
                                @Override // android.hardware.Camera.AutoFocusCallback
                                public void onAutoFocus(boolean z, Camera camera) {
                                    MPaasLogger.m2337d(CameraManager.TAG, "callback: invokeManualFocusResult=" + z);
                                    try {
                                        if (CameraManager.this.mBqcScanController != null) {
                                            CameraManager.this.mBqcScanController.reportOnManualFocusResult(z);
                                        }
                                    } catch (Exception unused) {
                                        MPaasLogger.m2338e(CameraManager.TAG, "onManualFocus: controller's callback exception");
                                    }
                                    if (camera != null) {
                                        try {
                                            camera.cancelAutoFocus();
                                        } catch (Exception e3) {
                                            MPaasLogger.m2339e(CameraManager.TAG, "callback: canInvokeManual", e3);
                                            return;
                                        }
                                    }
                                    CameraManager.this.sendMessageDelayed(CameraHandler.AUTO_MANUAL_FOCUS.intValue(), 1000L);
                                }
                            };
                        }
                        CameraManager.this.camera.autoFocus(CameraManager.this.mAutoCallback);
                    } catch (Exception e3) {
                        MPaasLogger.m2338e(CameraManager.TAG, e3.getMessage());
                    }
                }
            }
        });
    }

    private void sendMessage(int i) {
        this.mCameraHandler.sendMessage(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendMessageDelayed(int i, long j) {
        this.mCameraHandler.sendMessageDelayed(i, j);
    }

    @Override // com.alipay.mobile.bqcscanservice.CameraHandler.OnMessageHandleCallback
    public void onHandleMessage(Message message) {
        CameraFocusParamConfig focusParamConfig;
        CameraConfigurationManager cameraConfigurationManager;
        Camera.Parameters parameters;
        CameraConfigurationManager cameraConfigurationManager2;
        Camera.Parameters parameters2;
        CameraConfigurationManager cameraConfigurationManager3;
        Camera.Parameters parameters3;
        CameraConfigurationManager cameraConfigurationManager4;
        Camera.Parameters parameters4;
        CameraConfigurationManager cameraConfigurationManager5;
        if (message != null) {
            int i = message.what;
            if (i == CameraHandler.SECOND_FOCUS_DELAY_MESSAGE.intValue()) {
                try {
                    CameraConfigurationManager cameraConfigurationManager6 = this.configManager;
                    if (cameraConfigurationManager6 == null || (focusParamConfig = cameraConfigurationManager6.getFocusParamConfig()) == null || !TextUtils.equals(focusParamConfig.getSecondFocusMode(), "auto")) {
                        return;
                    }
                    delayStartAutoFocus();
                    return;
                } catch (Exception e) {
                    MPaasLogger.m2337d(TAG, "onHandleMessage: " + i + ", " + e.getMessage());
                    return;
                }
            }
            if (i == CameraHandler.SET_FOCUS_AREA.intValue()) {
                try {
                    Camera camera = this.camera;
                    if (camera == null || (cameraConfigurationManager = this.configManager) == null || (parameters = this.mCurCameraParameters) == null) {
                        return;
                    }
                    this.mCurCameraParameters = cameraConfigurationManager.invokeFocusRegion(camera, parameters);
                    return;
                } catch (Exception e2) {
                    MPaasLogger.m2337d(TAG, "onHandleMessage: " + i + ", " + e2.getMessage());
                    return;
                }
            }
            if (i == CameraHandler.SET_METERING_AREA.intValue()) {
                try {
                    Camera camera2 = this.camera;
                    if (camera2 == null || (cameraConfigurationManager2 = this.configManager) == null || (parameters2 = this.mCurCameraParameters) == null) {
                        return;
                    }
                    this.mCurCameraParameters = cameraConfigurationManager2.invokeMeteringRegion(camera2, parameters2);
                    return;
                } catch (Exception e3) {
                    MPaasLogger.m2337d(TAG, "onHandleMessage: " + i + ", " + e3.getMessage());
                    return;
                }
            }
            if (i == CameraHandler.CLICK_FOCUS_AREA.intValue()) {
                if (this.camera == null || this.mCurCameraParameters == null || (cameraConfigurationManager5 = this.configManager) == null || !cameraConfigurationManager5.getSupportFocusArea()) {
                    return;
                }
                this.mCurCameraParameters = this.configManager.invokeFocusRegion(this.camera, this.mCurCameraParameters);
                setFocusMode("auto");
                return;
            }
            if (i == CameraHandler.SET_EXPOSURE_STATE.intValue()) {
                Camera camera3 = this.camera;
                if (camera3 == null || (cameraConfigurationManager4 = this.configManager) == null || (parameters4 = this.mCurCameraParameters) == null) {
                    return;
                }
                this.mCurCameraParameters = cameraConfigurationManager4.invokeExposure(camera3, parameters4, message.arg1);
                return;
            }
            if (i == CameraHandler.ADJUST_EXPOSURE_STATE.intValue()) {
                Camera camera4 = this.camera;
                if (camera4 == null || (cameraConfigurationManager3 = this.configManager) == null || (parameters3 = this.mCurCameraParameters) == null) {
                    return;
                }
                this.mCurCameraParameters = cameraConfigurationManager3.adjustExposure(camera4, parameters3, message.arg1);
                return;
            }
            if (i != CameraHandler.AUTO_MANUAL_FOCUS.intValue() || this.camera == null) {
                return;
            }
            MPaasLogger.m2337d(TAG, "Set: canInvokeManual = true");
            this.canInvokeManual = true;
        }
    }
}
