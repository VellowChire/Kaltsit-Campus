package com.alipay.camera;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.ali.user.mobile.login.model.LoginConstant;
import com.alipay.camera.compatible.CompatibleManager;
import com.alipay.camera.util.CameraConfigurationUtils;
import com.alipay.camera.util.CameraFocusParamConfig;
import com.alipay.camera.util.CameraSceneParamConfig;
import com.alipay.camera.util.FocusWhiteList;
import com.alipay.camera.util.FpsWhiteList;
import com.alipay.mobile.bqcscanservice.MPaasLogger;
import com.alipay.mobile.bqcscanservice.behavior.WalletBury;
import com.alipay.mobile.bqcscanservice.monitor.ScanExceptionHandler;
import com.p1574uc.crashsdk.export.LogType;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class CameraConfigurationManager {
    private static final String TAG = "CameraConfiguration";
    private final Context context;
    private String focusMode;
    private int focusRadius;
    private boolean inDebugMode;
    private int mCameraDisplayOrientation;
    private CameraFocusParamConfig mCameraFocusParamConfig;
    private CameraSceneParamConfig mCameraSceneParamConfig;
    private Rect mFocusRegion;
    private Rect mMeteringRegion;
    private Point mPictureSize;
    private int mPreviewFormat;
    private boolean mSupportExposureState;
    private boolean mSupportFocusArea;
    private boolean mSupportMeteringArea;
    private boolean mSupportPictureSize;
    private Point previewResolution;
    private Point screenResolution;

    public void setSupportPictureSize(boolean z) {
        this.mSupportPictureSize = z;
    }

    public CameraConfigurationManager(Context context, Point point, Point point2) {
        this.mCameraDisplayOrientation = 90;
        this.focusRadius = 50;
        this.context = context;
        this.screenResolution = point;
        this.previewResolution = point2;
        this.mCameraFocusParamConfig = new CameraFocusParamConfig();
        this.mCameraSceneParamConfig = new CameraSceneParamConfig();
    }

    public void setDebugMode(boolean z) {
        this.inDebugMode = z;
        if (z) {
            this.mCameraFocusParamConfig.updateFocusMode("debug");
        }
    }

    public void setSupportFocusArea(boolean z) {
        this.mSupportFocusArea = z;
    }

    public void setSupportMeteringArea(boolean z) {
        this.mSupportMeteringArea = z;
    }

    public boolean getSupportFocusArea() {
        return this.mSupportFocusArea;
    }

    public boolean getSupportMeteringArea() {
        return this.mSupportMeteringArea;
    }

    public boolean getSupportExposure() {
        return this.mSupportExposureState;
    }

    public void setSupportExposureState(boolean z) {
        this.mSupportExposureState = z;
    }

    public void setConfigFocusMode(String str) {
        CameraFocusParamConfig cameraFocusParamConfig = this.mCameraFocusParamConfig;
        if (cameraFocusParamConfig != null) {
            cameraFocusParamConfig.updateFocusMode(str);
        }
    }

    public void setConfigSecondAutoDelayDuration(long j) {
        CameraFocusParamConfig cameraFocusParamConfig = this.mCameraFocusParamConfig;
        if (cameraFocusParamConfig != null) {
            cameraFocusParamConfig.setSecondDelayDuration(j);
        }
    }

    public void setFocusRegion(Rect rect) {
        this.mFocusRegion = rect;
    }

    public void setMeteringRegion(Rect rect) {
        this.mMeteringRegion = rect;
    }

    public void setFocusRadius(int i) {
        this.focusRadius = i;
    }

    public void setFocusPosition(int i, int i2) {
        if (this.screenResolution == null || this.previewResolution == null) {
            return;
        }
        int i3 = this.focusRadius;
        int i4 = i - i3 < 0 ? 0 : i - i3;
        int i5 = i2 - i3 >= 0 ? i2 - i3 : 0;
        int i6 = i + i3;
        Point point = this.screenResolution;
        int i7 = point.x;
        if (i6 <= i7) {
            i7 = i + i3;
        }
        int i8 = i2 + i3;
        int i9 = point.y;
        if (i8 <= i9) {
            i9 = i2 + i3;
        }
        Rect rect = new Rect(i4, i5, i7, i9);
        Rect rect2 = new Rect();
        int i10 = this.mCameraDisplayOrientation;
        if (i10 == 90) {
            Point point2 = this.previewResolution;
            int i11 = point2.x;
            int i12 = rect.top * i11;
            Point point3 = this.screenResolution;
            int i13 = point3.y;
            rect2.left = i12 / i13;
            int i14 = point2.y;
            int i15 = point3.x;
            rect2.top = ((i15 - rect.right) * i14) / i15;
            rect2.right = (i11 * rect.bottom) / i13;
            rect2.bottom = (i14 * (i15 - rect.left)) / i15;
        } else {
            if (i10 != 270) {
                return;
            }
            Point point4 = this.previewResolution;
            int i16 = point4.x;
            Point point5 = this.screenResolution;
            int i17 = point5.y;
            rect2.left = ((i17 - rect.bottom) * i16) / i17;
            int i18 = point4.y;
            int i19 = rect.left * i18;
            int i20 = point5.x;
            rect2.top = i19 / i20;
            rect2.right = (i16 * (i17 - rect.top)) / i17;
            rect2.bottom = (i18 * rect.right) / i20;
        }
        int i21 = rect2.right;
        int i22 = rect2.left;
        int i23 = i21 - i22;
        int i24 = rect2.bottom;
        int i25 = rect2.top;
        int i26 = i24 - i25;
        if (i23 < i26) {
            rect2.right = i22 + i26;
        } else {
            rect2.bottom = i25 + i23;
        }
        this.mFocusRegion = rect2;
    }

    public Camera.Parameters invokeFocusRegion(Camera camera, Camera.Parameters parameters) {
        MPaasLogger.m2337d(TAG, "invokeFocusRegion: " + this.mFocusRegion);
        Rect rect = this.mFocusRegion;
        if (rect == null || !this.mSupportFocusArea || camera == null || parameters == null) {
            return parameters;
        }
        try {
            CameraConfigurationUtils.setFocusArea(parameters, this.screenResolution, rect, this.mCameraDisplayOrientation);
            camera.setParameters(parameters);
            MPaasLogger.m2337d(TAG, "invokeFocusRegion succeed");
            WalletBury.addWalletBury("recordCameraParametersSet", new Class[]{String.class, String.class}, new String[]{"focus-area", "true"});
        } catch (Exception e) {
            MPaasLogger.m2339e(TAG, "invokeFocusRegion failed", e);
            WalletBury.addWalletBury("recordCameraParametersSet", new Class[]{String.class, String.class}, new String[]{"focus-area", "false"});
        }
        return camera.getParameters();
    }

    public Camera.Parameters invokeMeteringRegion(Camera camera, Camera.Parameters parameters) {
        MPaasLogger.m2337d(TAG, "invokeMeteringRegion: " + this.mMeteringRegion);
        if (this.mMeteringRegion == null || !this.mSupportMeteringArea || camera == null || parameters == null) {
            return parameters;
        }
        try {
            CameraConfigurationUtils.setMetering(parameters, this.screenResolution, this.mFocusRegion, this.mCameraDisplayOrientation);
            camera.setParameters(parameters);
            MPaasLogger.m2337d(TAG, "invokeMeteringRegion succeed");
            WalletBury.addWalletBury("recordCameraParametersSet", new Class[]{String.class, String.class}, new String[]{"metering-area", "true"});
        } catch (Exception e) {
            MPaasLogger.m2339e(TAG, "invokeMeteringRegion failed", e);
            WalletBury.addWalletBury("recordCameraParametersSet", new Class[]{String.class, String.class}, new String[]{"metering-area", "false"});
        }
        return camera.getParameters();
    }

    public Camera.Parameters invokeExposure(Camera camera, Camera.Parameters parameters, int i) {
        if (!this.mSupportExposureState || camera == null || parameters == null) {
            return parameters;
        }
        try {
            CameraConfigurationUtils.setExposureState(parameters, i);
            camera.setParameters(parameters);
        } catch (Exception e) {
            MPaasLogger.m2339e(TAG, "invokeExposure failed", e);
        }
        return camera.getParameters();
    }

    public Camera.Parameters adjustExposure(Camera camera, Camera.Parameters parameters, int i) {
        int minExposureCompensation;
        int maxExposureCompensation;
        if (!this.mSupportExposureState || camera == null || parameters == null) {
            return parameters;
        }
        try {
            minExposureCompensation = parameters.getMinExposureCompensation();
            maxExposureCompensation = parameters.getMaxExposureCompensation();
        } catch (Exception e) {
            MPaasLogger.m2339e(TAG, "invokeExposure failed", e);
        }
        if (minExposureCompensation != 0 && maxExposureCompensation != 0) {
            int exposureCompensation = parameters.getExposureCompensation();
            MPaasLogger.m2337d(TAG, "Old Exposure State: " + exposureCompensation + ", difference: " + i);
            int i2 = exposureCompensation + i;
            if (i2 >= minExposureCompensation) {
                minExposureCompensation = i2;
            }
            if (minExposureCompensation <= maxExposureCompensation) {
                maxExposureCompensation = minExposureCompensation;
            }
            CameraConfigurationUtils.setExposureState(parameters, maxExposureCompensation);
            camera.setParameters(parameters);
            return camera.getParameters();
        }
        MPaasLogger.m2337d(TAG, "did not support exposure");
        return parameters;
    }

    public CameraConfigurationManager(Context context, Point point, Point point2, Point point3) {
        this(context, point, point2);
        MPaasLogger.m2337d(TAG, "pictureResolution: " + point3);
    }

    public Camera.Parameters setCameraScene(Camera.Parameters parameters, String str) {
        CameraSceneParamConfig cameraSceneParamConfig = this.mCameraSceneParamConfig;
        if (cameraSceneParamConfig != null) {
            cameraSceneParamConfig.updateScene(str);
            if (this.mCameraSceneParamConfig.getCurCameraScene() != null) {
                CameraConfigurationUtils.setBarcodeSceneMode(parameters, str);
            }
        }
        return parameters;
    }

    public CameraFocusParamConfig getFocusParamConfig() {
        return this.mCameraFocusParamConfig;
    }

    public int getCameraDisplayOrientation() {
        return this.mCameraDisplayOrientation;
    }

    public Camera.Parameters initFromCameraParameters(Camera camera) {
        return initFromCameraParameters(camera, null);
    }

    public Camera.Parameters initFromCameraParameters(Camera camera, Point point) {
        Camera.Parameters parameters = camera.getParameters();
        MPaasLogger.m2337d(TAG, "The first time to get parameters");
        Display defaultDisplay = ((WindowManager) this.context.getSystemService(AtomString.ATOM_EXT_window)).getDefaultDisplay();
        if (CameraConfigurationUtils.getPreviewOptimize()) {
            Point point2 = new Point();
            defaultDisplay.getRealSize(point2);
            this.screenResolution = point2;
        } else if (isNeedFetchRealSize() && CameraConfigurationUtils.getEnableDynamicPreviewSize()) {
            MPaasLogger.m2337d(TAG, "needFetchRealSize");
            Point point3 = new Point();
            defaultDisplay.getRealSize(point3);
            this.screenResolution = point3;
        } else {
            Point point4 = new Point();
            defaultDisplay.getSize(point4);
            this.screenResolution = point4;
        }
        if (point == null || point.x < 480 || point.y < 800) {
            point = this.screenResolution;
        }
        this.previewResolution = CameraConfigurationUtils.findBestPreviewSizeValue(parameters, point);
        String str = Build.MODEL;
        if ((str.contains("HTC") && str.contains("One")) || str.contains("GT-N7100") || str.contains("GT-I9300")) {
            this.previewResolution = new Point(LogType.UNEXP_ANR, LoginConstant.RESULT_WINDWANE_CLOSEW);
        } else if (str.equals("u8800")) {
            this.previewResolution = new Point(LoginConstant.RESULT_WINDWANE_CLOSEW, 480);
        } else if (str.equals("MI PAD")) {
            this.previewResolution = new Point(2048, 1536);
        }
        return parameters;
    }

    private boolean isNeedFetchRealSize() {
        return "xiaomi".equalsIgnoreCase(Build.BRAND) && Settings.Global.getInt(this.context.getContentResolver(), "force_fsg_nav_bar", 0) != 0;
    }

    public Camera.Parameters setDesiredCameraParameters(Camera camera, Camera.Parameters parameters, int i) {
        Point point;
        int i2;
        if (parameters == null) {
            parameters = camera.getParameters();
        }
        if (FpsWhiteList.inWhiteList(Build.BRAND, Build.MODEL)) {
            CameraConfigurationUtils.setBestPreviewFPS(parameters, 20, 30);
        }
        initializeTorch(parameters);
        try {
            try {
                calculateCameraOrientation(i);
                camera.setDisplayOrientation(this.mCameraDisplayOrientation);
                MPaasLogger.m2337d(TAG, "setDisplayOrientation: " + this.mCameraDisplayOrientation);
            } catch (Exception e) {
                MPaasLogger.m2342w(TAG, "method error again " + e.getLocalizedMessage());
                parameters.setRotation(90);
            }
        } catch (Exception unused) {
            camera.setDisplayOrientation(this.mCameraDisplayOrientation);
            MPaasLogger.m2337d(TAG, "setDisplayOrientation again: " + this.mCameraDisplayOrientation);
        } catch (NoSuchMethodError e2) {
            parameters.setRotation(this.mCameraDisplayOrientation);
            MPaasLogger.m2342w(TAG, "method error" + e2.getLocalizedMessage());
        }
        int bestSupportPreviewImageFormat = getBestSupportPreviewImageFormat(parameters);
        this.mPreviewFormat = bestSupportPreviewImageFormat;
        if (bestSupportPreviewImageFormat >= 0) {
            parameters.setPreviewFormat(bestSupportPreviewImageFormat);
        }
        Point point2 = this.previewResolution;
        parameters.setPreviewSize(point2.x, point2.y);
        Point pointFindBestPictureSizeValue = CameraConfigurationUtils.findBestPictureSizeValue(parameters, this.mCameraDisplayOrientation);
        this.mPictureSize = pointFindBestPictureSizeValue;
        if (this.mSupportPictureSize && pointFindBestPictureSizeValue != null) {
            parameters.setPictureSize(pointFindBestPictureSizeValue.x, pointFindBestPictureSizeValue.y);
        }
        if (parameters.isZoomSupported()) {
            parameters.setZoom((int) (((double) (parameters.getMaxZoom() * 0.0f)) + 0.5d));
        }
        if (pointFindBestPictureSizeValue != null) {
            String strPostValidFocusMode = FocusWhiteList.postValidFocusMode("" + pointFindBestPictureSizeValue.x + AtomString.ATOM__star_ + pointFindBestPictureSizeValue.y);
            StringBuilder sb = new StringBuilder();
            sb.append("setDesiredParameters: postFocusType=");
            sb.append(strPostValidFocusMode);
            MPaasLogger.m2337d(TAG, sb.toString());
            if (this.mCameraFocusParamConfig != null && !TextUtils.isEmpty(strPostValidFocusMode)) {
                this.mCameraFocusParamConfig.postValidFocusMode(strPostValidFocusMode);
            }
        }
        if (!this.inDebugMode) {
            CameraFocusParamConfig cameraFocusParamConfig = this.mCameraFocusParamConfig;
            boolean initFocusAuto = cameraFocusParamConfig != null ? cameraFocusParamConfig.getInitFocusAuto() : true;
            CameraFocusParamConfig cameraFocusParamConfig2 = this.mCameraFocusParamConfig;
            CameraConfigurationUtils.setFocus(parameters, cameraFocusParamConfig2 != null ? cameraFocusParamConfig2.getInitFocusMode() : null, initFocusAuto);
            String focusMode = parameters.getFocusMode();
            this.focusMode = focusMode;
            this.mCameraFocusParamConfig.confirmInitFocusMode(focusMode);
        } else {
            CameraConfigurationUtils.setBarcodeSceneMode(parameters, "auto");
            CameraConfigurationUtils.setFocus(parameters, null, true);
            String focusMode2 = parameters.getFocusMode();
            this.focusMode = focusMode2;
            this.mCameraFocusParamConfig.confirmInitFocusMode(focusMode2);
        }
        CompatibleManager.composeCompatibleParameters(parameters);
        MPaasLogger.m2337d(TAG, "The Object focusMode is " + this.focusMode);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        camera.setParameters(parameters);
        Camera.Parameters parameters2 = camera.getParameters();
        MPaasLogger.m2340i(TAG, "duringSetParam2 =" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        Camera.Size previewSize = parameters2.getPreviewSize();
        if (previewSize != null && ((i2 = (point = this.previewResolution).x) != previewSize.width || point.y != previewSize.height)) {
            Class cls = Integer.TYPE;
            WalletBury.addWalletBury("recordCameraPreviewParametersNotEqual", new Class[]{cls, cls, cls, cls}, new Object[]{Integer.valueOf(i2), Integer.valueOf(this.previewResolution.y), Integer.valueOf(previewSize.width), Integer.valueOf(previewSize.height)});
            Point point3 = this.previewResolution;
            point3.x = previewSize.width;
            point3.y = previewSize.height;
        }
        return parameters2;
    }

    private int getBestSupportPreviewImageFormat(Camera.Parameters parameters) {
        List<Integer> supportedPreviewFormats = parameters.getSupportedPreviewFormats();
        if (supportedPreviewFormats.contains(17)) {
            return 17;
        }
        return supportedPreviewFormats.contains(842094169) ? 842094169 : -1;
    }

    public Point getPreviewResolution() {
        return this.previewResolution;
    }

    public Point getScreenResolution() {
        return this.screenResolution;
    }

    public boolean getTorchState(Camera camera) {
        Camera.Parameters parameters;
        String flashMode;
        if (camera == null || (parameters = camera.getParameters()) == null || (flashMode = parameters.getFlashMode()) == null) {
            return false;
        }
        return DAttrConstant.VIEW_EVENT_FLAG.equals(flashMode) || "torch".equals(flashMode);
    }

    public void setTorch(Camera camera, boolean z) throws ScanExceptionHandler.TorchException {
        Camera.Parameters parameters = camera.getParameters();
        doSetTorch(parameters, z);
        try {
            camera.setParameters(parameters);
        } catch (Exception e) {
            Log.d(TAG, "Toggle Torch Error");
            throw new ScanExceptionHandler.TorchException(z, 4001, e.getMessage());
        }
    }

    public Camera.Parameters invokeFocusParameters(Camera camera, Camera.Parameters parameters) {
        CameraFocusParamConfig cameraFocusParamConfig = this.mCameraFocusParamConfig;
        if (cameraFocusParamConfig == null) {
            return parameters;
        }
        CameraConfigurationUtils.setFocus(parameters, cameraFocusParamConfig.getInitFocusMode(), this.mCameraFocusParamConfig.getInitFocusAuto());
        camera.setParameters(parameters);
        Camera.Parameters parameters2 = camera.getParameters();
        String focusMode = parameters2.getFocusMode();
        this.focusMode = focusMode;
        this.mCameraFocusParamConfig.confirmInitFocusMode(focusMode);
        return parameters2;
    }

    private void initializeTorch(Camera.Parameters parameters) {
        doSetTorch(parameters, false);
    }

    private void doSetTorch(Camera.Parameters parameters, boolean z) {
        CameraConfigurationUtils.setTorch(parameters, z);
    }

    private void calculateCameraOrientation(int i) {
        StringBuilder sb = new StringBuilder();
        String str = Build.BRAND;
        sb.append(str);
        sb.append("|");
        String str2 = Build.MODEL;
        sb.append(str2);
        sb.append("|");
        sb.append(Build.DISPLAY);
        String string = sb.toString();
        int iCalOrientationNew = calOrientationNew(i);
        this.mCameraDisplayOrientation = iCalOrientationNew;
        if (iCalOrientationNew == 90 || iCalOrientationNew == 270) {
            WalletBury.addWalletBury("recordPreviewOrientationNewCal", new Class[]{String.class, Integer.TYPE}, new Object[]{string, Integer.valueOf(iCalOrientationNew)});
            return;
        }
        WalletBury.addWalletBury("recordPreviewOrientationOld", new Class[]{String.class, Integer.TYPE}, new Object[]{string, Integer.valueOf(iCalOrientationNew)});
        if (str2 != null) {
            MPaasLogger.m2337d(TAG, "The device is " + str + ", " + str2);
            if (str2.contains("M9") && str.contains("Meizu")) {
                this.mCameraDisplayOrientation = 180;
            } else {
                this.mCameraDisplayOrientation = 90;
            }
        }
    }

    private int calOrientationNew(int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i, cameraInfo);
        MPaasLogger.m2337d(TAG, "getCameraPreviewOrientation(orientation : " + cameraInfo.orientation + ")");
        if (cameraInfo.facing == 1) {
            return (360 - (cameraInfo.orientation % 360)) % 360;
        }
        return (cameraInfo.orientation + 360) % 360;
    }

    public String getFocusMode() {
        MPaasLogger.m2337d(TAG, "The focus mode is " + this.focusMode);
        return this.focusMode;
    }

    public void updateFocusMode(String str) {
        MPaasLogger.m2337d(TAG, "The origin focus mode is " + this.focusMode + ", the input focus mode is " + str);
        this.focusMode = str;
    }

    public Point getPreviewSize() {
        return this.previewResolution;
    }

    public Point getPictureSize() {
        return this.mPictureSize;
    }

    public int getPreviewFmt() {
        return this.mPreviewFormat;
    }
}
