package com.alipay.camera.util;

import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.text.TextUtils;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.alipay.mobile.bqcscanservice.MPaasLogger;
import com.alipay.mobile.bqcscanservice.behavior.WalletBury;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.tao.log.TLogConstant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class CameraConfigurationUtils {
    private static final int AREA_PER_1000 = 400;
    private static final double MAX_ASPECT_DISTORTION = 0.15d;
    private static final float MAX_EXPOSURE_COMPENSATION = 1.5f;
    private static int MAX_PREVIEW_PIXELS = 2073600;
    private static int MAX_REDUCE_PREVIEW_PIXELS = 1555200;
    private static final float MIN_EXPOSURE_COMPENSATION = 0.0f;
    private static int MIN_PREVIEW_PIXELS = 921600;
    private static int MIN_REDUCE_PREVIEW_PIXELS = 777600;
    private static final String TAG = "CameraConfiguration";
    private static final String VALUE_BIG_PV_SIZE_RULE = "big";
    private static final String VALUE_DEFAULT_PV_SIZE_RULE = "default";
    private static final String VALUE_SMALL_PV_SIZE_RULE = "small";
    private static boolean enableDynamicPreviewSize = false;
    private static boolean forceChooseLessPreviewPixels = false;
    private static boolean previewOptimize = false;
    private static String previewSizeRule = "default";
    private static boolean reduceOptimize = false;

    private CameraConfigurationUtils() {
    }

    public static void setPreviewOptimize(String str) {
        if (BQCCameraParam.VALUE_YES.equalsIgnoreCase(str)) {
            previewOptimize = true;
            MPaasLogger.m2337d(TAG, "setPreviewOptimize");
        }
    }

    public static void setPreviewSizeRule(String str) {
        previewSizeRule = str;
        MPaasLogger.m2337d(TAG, "setPreviewSizeRule:" + previewSizeRule);
    }

    public static void setForceChooseLessPreviewPixels(String str) {
        forceChooseLessPreviewPixels = BQCCameraParam.VALUE_YES.equalsIgnoreCase(str);
    }

    public static void setEnableDynamicPreviewSize(String str) {
        if (BQCCameraParam.VALUE_YES.equalsIgnoreCase(str)) {
            enableDynamicPreviewSize = true;
            MPaasLogger.m2337d(TAG, "setEnableDynamicPreviewSize");
        }
    }

    public static boolean getEnableDynamicPreviewSize() {
        return enableDynamicPreviewSize;
    }

    public static boolean getPreviewOptimize() {
        return previewOptimize;
    }

    public static void reducePreviewSize(String str) {
        if (str.equalsIgnoreCase(BQCCameraParam.VALUE_YES)) {
            reduceOptimize = true;
            MPaasLogger.m2340i(TAG, "reducePreviewSize");
        }
    }

    public static void setPreviewSize(String str, String str2) {
        String[] strArrSplit;
        String[] strArrSplit2;
        MPaasLogger.m2337d(TAG, "setPreviewSize: max=" + str + ", min=" + str2);
        if (str != null && (strArrSplit2 = str.split("\\*")) != null && strArrSplit2.length == 2) {
            try {
                int i = Integer.parseInt(strArrSplit2[0]) * Integer.parseInt(strArrSplit2[1]);
                if (i > 0) {
                    MAX_PREVIEW_PIXELS = i;
                }
            } catch (Exception e) {
                MPaasLogger.m2338e(TAG, "" + str + e.getMessage());
            }
        }
        if (str2 != null && (strArrSplit = str2.split("\\*")) != null && strArrSplit.length == 2) {
            try {
                int i2 = Integer.parseInt(strArrSplit[0]) * Integer.parseInt(strArrSplit[1]);
                if (i2 > 0) {
                    MIN_PREVIEW_PIXELS = i2;
                }
            } catch (Exception e2) {
                MPaasLogger.m2338e(TAG, "" + str + e2.getMessage());
            }
        }
        MPaasLogger.m2337d(TAG, "After: max=" + MAX_PREVIEW_PIXELS + ", min=" + MIN_PREVIEW_PIXELS);
    }

    public static void setFocus(Camera.Parameters parameters, boolean z) {
        setFocus(parameters, "continuous-picture", z);
    }

    public static void setFocus(Camera.Parameters parameters, String str, boolean z) {
        String strFindSettableValue;
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        MPaasLogger.m2340i(TAG, "setFocus(): focusMode = " + str);
        if (!z) {
            strFindSettableValue = findSettableValue("focus mode", supportedFocusModes, str, "continuous-picture", "continuous-video", "auto");
        } else {
            strFindSettableValue = findSettableValue("focus mode", supportedFocusModes, "auto");
        }
        if (strFindSettableValue == null) {
            strFindSettableValue = findSettableValue("focus mode", supportedFocusModes, BQCCameraParam.FOCUS_TYPE_MACRO, BQCCameraParam.FOCUS_TYPE_EDOF);
        }
        if (strFindSettableValue != null) {
            if (!strFindSettableValue.equals(parameters.getFocusMode())) {
                parameters.setFocusMode(strFindSettableValue);
                return;
            }
            MPaasLogger.m2340i(TAG, "Focus mode already set to " + strFindSettableValue);
            return;
        }
        MPaasLogger.m2340i(TAG, "Cannot set Focus mode: autoFocus is " + z);
    }

    public static boolean setAutoFocus(Camera.Parameters parameters) {
        if (parameters == null) {
            return false;
        }
        String strFindSettableValue = findSettableValue("focus mode", parameters.getSupportedFocusModes(), "auto");
        if (!TextUtils.equals(strFindSettableValue, "auto")) {
            return false;
        }
        parameters.setFocusMode(strFindSettableValue);
        return true;
    }

    public static void setTorch(Camera.Parameters parameters, boolean z) {
        List<String> supportedFlashModes = parameters.getSupportedFlashModes();
        String strFindSettableValue = z ? findSettableValue("flash mode", supportedFlashModes, "torch", DAttrConstant.VIEW_EVENT_FLAG) : findSettableValue("flash mode", supportedFlashModes, TLogConstant.TLOG_MODULE_OFF);
        if (strFindSettableValue != null) {
            if (!strFindSettableValue.equals(parameters.getFlashMode())) {
                MPaasLogger.m2337d(TAG, "Setting flash mode to " + strFindSettableValue);
                parameters.setFlashMode(strFindSettableValue);
                return;
            }
            MPaasLogger.m2337d(TAG, "Flash mode already set to " + strFindSettableValue);
        }
    }

    public static void setBestExposure(Camera.Parameters parameters, boolean z) {
        int minExposureCompensation = parameters.getMinExposureCompensation();
        int maxExposureCompensation = parameters.getMaxExposureCompensation();
        float exposureCompensationStep = parameters.getExposureCompensationStep();
        if (minExposureCompensation != 0 || maxExposureCompensation != 0) {
            if (exposureCompensationStep > 0.0f) {
                int iRound = Math.round((z ? 0.0f : MAX_EXPOSURE_COMPENSATION) / exposureCompensationStep);
                float f = exposureCompensationStep * iRound;
                int iMax = Math.max(Math.min(iRound, maxExposureCompensation), minExposureCompensation);
                if (parameters.getExposureCompensation() == iMax) {
                    MPaasLogger.m2340i(TAG, "Exposure compensation already set to " + iMax + " / " + f);
                    return;
                }
                MPaasLogger.m2340i(TAG, "Setting exposure compensation to " + iMax + " / " + f);
                parameters.setExposureCompensation(iMax);
                return;
            }
        }
        MPaasLogger.m2340i(TAG, "Camera does not support exposure compensation");
    }

    public static void setExposureState(Camera.Parameters parameters, int i) {
        if (parameters == null) {
            return;
        }
        int minExposureCompensation = parameters.getMinExposureCompensation();
        int maxExposureCompensation = parameters.getMaxExposureCompensation();
        MPaasLogger.m2337d(TAG, "setExposureState: min = " + minExposureCompensation + ", max = " + maxExposureCompensation);
        if (minExposureCompensation == 0 && maxExposureCompensation == 0) {
            MPaasLogger.m2337d(TAG, "The device is not support exposure state");
            return;
        }
        if (i < minExposureCompensation || i > maxExposureCompensation) {
            MPaasLogger.m2337d(TAG, "The state is invalid: " + i);
            return;
        }
        parameters.setExposureCompensation(i);
    }

    public static void setBestPreviewFPS(Camera.Parameters parameters, int i, int i2) {
        int i3;
        List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
        MPaasLogger.m2340i(TAG, "Supported FPS ranges: " + toString((Collection<int[]>) supportedPreviewFpsRange));
        if (supportedPreviewFpsRange == null || supportedPreviewFpsRange.isEmpty()) {
            return;
        }
        int[] iArr = null;
        int i4 = 0;
        for (int[] iArr2 : supportedPreviewFpsRange) {
            int i5 = iArr2[0];
            int i6 = iArr2[1];
            if (i5 >= i * 1000 && i6 <= i2 * 1000 && (i3 = (i5 / 1000) * (i6 / 1000)) > i4) {
                iArr = iArr2;
                i4 = i3;
            }
        }
        if (iArr == null) {
            MPaasLogger.m2340i(TAG, "No suitable FPS range?");
            return;
        }
        int[] iArr3 = new int[2];
        parameters.getPreviewFpsRange(iArr3);
        if (Arrays.equals(iArr3, iArr)) {
            MPaasLogger.m2340i(TAG, "FPS range already set to " + Arrays.toString(iArr));
            return;
        }
        MPaasLogger.m2340i(TAG, "Setting FPS range to " + Arrays.toString(iArr));
        parameters.setPreviewFpsRange(iArr[0], iArr[1]);
    }

    public static void setFocusArea(Camera.Parameters parameters) {
        setFocusArea(parameters, null, null, 90);
    }

    public static void setFocusArea(Camera.Parameters parameters, Rect rect) {
        setFocusArea(parameters, null, rect, 90);
    }

    public static void setFocusArea(Camera.Parameters parameters, Point point, Rect rect, int i) {
        if (parameters.getMaxNumFocusAreas() > 0 && point != null && point.x > 0 && point.y > 0 && (i == 90 || i == 270)) {
            Camera.Size previewSize = parameters.getPreviewSize();
            if (rect != null) {
                List<Camera.Area> listTranslateToCameraArea = translateToCameraArea(rect, point, previewSize, i);
                parameters.setFocusAreas(listTranslateToCameraArea);
                MPaasLogger.m2337d(TAG, "Setting focus area to : " + toString((Iterable<Camera.Area>) listTranslateToCameraArea));
                return;
            }
            parameters.setFocusAreas(null);
            MPaasLogger.m2337d(TAG, "Setting default focus area to default center");
            return;
        }
        MPaasLogger.m2337d(TAG, "Device does not support focus areas");
    }

    public static void setMetering(Camera.Parameters parameters) {
        setMetering(parameters, null, null, 90);
    }

    public static void setMetering(Camera.Parameters parameters, Point point, Rect rect, int i) {
        MPaasLogger.m2337d(TAG, "setMetering: " + rect);
        if (parameters.getMaxNumMeteringAreas() > 0 && point != null && point.x > 0 && point.y > 0 && (i == 90 || i == 270)) {
            Camera.Size previewSize = parameters.getPreviewSize();
            if (rect != null) {
                List<Camera.Area> listTranslateToCameraArea = translateToCameraArea(rect, point, previewSize, i);
                parameters.setMeteringAreas(listTranslateToCameraArea);
                MPaasLogger.m2337d(TAG, "Setting Metering area to : " + toString((Iterable<Camera.Area>) listTranslateToCameraArea));
                return;
            }
            parameters.setMeteringAreas(null);
            MPaasLogger.m2337d(TAG, "Setting default Metering area to default center");
            return;
        }
        MPaasLogger.m2337d(TAG, "Device does not support Metering areas");
    }

    public static List<Camera.Area> translateToCameraArea(Rect rect, Point point, Camera.Size size, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        MPaasLogger.m2337d(TAG, " translateToCameraArea(): previewViewSize = " + size.width + "  " + size.height + ", rotateAngle = " + i + ", " + rect);
        if (i == 90) {
            i2 = rect.left;
            i3 = rect.right;
            i5 = rect.top;
            i4 = rect.bottom;
        } else {
            i2 = size.width - rect.right;
            i3 = rect.left;
            size.width = i3;
            int i6 = size.height;
            int i7 = i6 - rect.bottom;
            i4 = i6 - rect.top;
            i5 = i7;
        }
        Rect rect2 = new Rect(((i2 * 2000) / size.width) - 1000, ((i5 * 2000) / size.height) - 1000, ((i3 * 2000) / r3) - 999, ((i4 * 2000) / r7) - 999);
        MPaasLogger.m2337d(TAG, " buildMiddleArea:" + rect2);
        return Collections.singletonList(new Camera.Area(rect2, 1000));
    }

    private static List<Camera.Area> buildMiddleArea(int i) {
        int i2 = -i;
        return Collections.singletonList(new Camera.Area(new Rect(i2, i2, i, i), 1000));
    }

    public static void setBarcodeSceneMode(Camera.Parameters parameters, String str) {
        if (BQCCameraParam.SCENE_BARCODE.equals(parameters.getSceneMode())) {
            MPaasLogger.m2340i(TAG, "Barcode scene mode already set");
            return;
        }
        String strFindSettableValue = findSettableValue("scene mode", parameters.getSupportedSceneModes(), str);
        if (strFindSettableValue != null) {
            parameters.setSceneMode(strFindSettableValue);
        }
    }

    public static Point findBestPictureSizeValue(Camera.Parameters parameters, int i) {
        ArrayList arrayList = new ArrayList(parameters.getSupportedPictureSizes());
        Collections.sort(arrayList, new Comparator<Camera.Size>() { // from class: com.alipay.camera.util.CameraConfigurationUtils.1
            @Override // java.util.Comparator
            public int compare(Camera.Size size, Camera.Size size2) {
                int i2 = size.height * size.width;
                int i3 = size2.height * size2.width;
                if (i3 < i2) {
                    return -1;
                }
                return i3 > i2 ? 1 : 0;
            }
        });
        Camera.Size size = (Camera.Size) arrayList.get(0);
        return new Point(size.width, size.height);
    }

    public static Point findBestPreviewSizeValue(Camera.Parameters parameters, Point point) {
        Camera.Size size;
        Camera.Size size2;
        int i;
        int i2;
        int i3;
        double d;
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        if (supportedPreviewSizes == null) {
            Camera.Size previewSize = parameters.getPreviewSize();
            if (previewSize == null) {
                throw new IllegalStateException("Parameters contained no preview size!");
            }
            return new Point(previewSize.width, previewSize.height);
        }
        ArrayList arrayList = new ArrayList(supportedPreviewSizes);
        Collections.sort(arrayList, new Comparator<Camera.Size>() { // from class: com.alipay.camera.util.CameraConfigurationUtils.2
            @Override // java.util.Comparator
            public int compare(Camera.Size size3, Camera.Size size4) {
                int i4 = size3.height * size3.width;
                int i5 = size4.height * size4.width;
                if (i5 < i4) {
                    return -1;
                }
                return i5 > i4 ? 1 : 0;
            }
        });
        if (previewOptimize && arrayList.size() > 0) {
            arrayList.remove(0);
        }
        double d2 = ((double) point.x) / ((double) point.y);
        if (d2 >= 1.0d) {
            d2 = 1.0d / d2;
        }
        MIN_PREVIEW_PIXELS = 921600;
        if (enableDynamicPreviewSize && d2 <= 0.55d) {
            MIN_PREVIEW_PIXELS = 819200;
        }
        Iterator it = arrayList.iterator();
        double d3 = Double.POSITIVE_INFINITY;
        Point point2 = null;
        while (it.hasNext()) {
            Camera.Size size3 = (Camera.Size) it.next();
            int i4 = size3.width;
            int i5 = size3.height;
            int i6 = i4 * i5;
            if (previewOptimize) {
                if (i6 < 2073600 && i6 > 150400) {
                    int i7 = point.x;
                    int i8 = point.y;
                    if (i7 * i8 >= i6 || Math.min(i7, i8) < 720) {
                        boolean z = i4 > i5;
                        int i9 = z ? i5 : i4;
                        int i10 = z ? i4 : i5;
                        if (!"big".equalsIgnoreCase(previewSizeRule) && !"small".equalsIgnoreCase(previewSizeRule) && i9 == point.x && i10 == point.y) {
                            return new Point(i4, i5);
                        }
                        d = d3;
                        double dAbs = Math.abs((((double) i9) / ((double) i10)) - d2);
                        boolean z2 = "small".equalsIgnoreCase(previewSizeRule) && Math.abs(dAbs - d) < 1.0E-6d;
                        if (dAbs < d || z2) {
                            point2 = new Point(i4, i5);
                            d3 = dAbs;
                        }
                    }
                    d3 = d;
                }
                d = d3;
                d3 = d;
            } else if (reduceOptimize) {
                d = d3;
                d3 = d;
            } else {
                d = d3;
                d3 = d;
            }
        }
        if (point2 == null) {
            Camera.Size previewSize2 = parameters.getPreviewSize();
            if (previewSize2 == null) {
                throw new IllegalStateException("Parameters contained no preview size!");
            }
            Point point3 = new Point(previewSize2.width, previewSize2.height);
            Class cls = Integer.TYPE;
            WalletBury.addWalletBury("recordCameraPreviewSize", new Class[]{cls, cls, Boolean.TYPE, cls, cls}, new Object[]{Integer.valueOf(point3.x), Integer.valueOf(point3.y), Boolean.FALSE, Integer.valueOf(point.x), Integer.valueOf(point.y)});
            return point3;
        }
        if (forceChooseLessPreviewPixels) {
            int i11 = point2.x;
            int i12 = point2.y;
            float f = (i11 * 1.0f) / i12;
            int i13 = i11 * i12;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext() && (i3 = (i = (size2 = (Camera.Size) it.next()).width) * (i2 = size2.height)) >= MIN_PREVIEW_PIXELS) {
                if (i3 < i13 && (i * 1.0f) / i2 == f) {
                    size = size2;
                    break;
                }
            }
            size = null;
            if (size != null) {
                point2 = new Point(size.width, size.height);
            }
        }
        Class cls2 = Integer.TYPE;
        WalletBury.addWalletBury("recordCameraPreviewSize", new Class[]{cls2, cls2, Boolean.TYPE, cls2, cls2}, new Object[]{Integer.valueOf(point2.x), Integer.valueOf(point2.y), Boolean.FALSE, Integer.valueOf(point.x), Integer.valueOf(point.y)});
        recordBestPreviewSizeWithNoLimit(parameters, point, point2);
        return point2;
    }

    private static void recordBestPreviewSizeWithNoLimit(Camera.Parameters parameters, Point point, Point point2) {
        try {
            List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
            if (supportedPreviewSizes != null) {
                ArrayList arrayList = new ArrayList(supportedPreviewSizes);
                Collections.sort(arrayList, new Comparator<Camera.Size>() { // from class: com.alipay.camera.util.CameraConfigurationUtils.3
                    @Override // java.util.Comparator
                    public int compare(Camera.Size size, Camera.Size size2) {
                        int i = size.height * size.width;
                        int i2 = size2.height * size2.width;
                        if (i2 < i) {
                            return -1;
                        }
                        return i2 > i ? 1 : 0;
                    }
                });
                double d = ((double) point.x) / ((double) point.y);
                if (d >= 1.0d) {
                    d = 1.0d / d;
                }
                Iterator it = arrayList.iterator();
                Point point3 = null;
                double d2 = Double.POSITIVE_INFINITY;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Camera.Size size = (Camera.Size) it.next();
                    int i = size.width;
                    int i2 = size.height;
                    boolean z = i > i2;
                    double dAbs = Math.abs((((double) (z ? i2 : i)) / ((double) (z ? i : i2))) - d);
                    if (dAbs < d2) {
                        point3 = new Point(i, i2);
                        d2 = dAbs;
                    }
                }
                if (point3 != null) {
                    int i3 = point3.x;
                    int i4 = point3.y;
                    if (i3 == point2.x && i4 == point2.y) {
                        return;
                    }
                    Class cls = Integer.TYPE;
                    WalletBury.addWalletBury("recordCameraPreviewSizeWithNoLimit", new Class[]{cls, cls, cls, cls}, new Object[]{Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(point2.x), Integer.valueOf(point2.y)});
                }
            }
        } catch (Throwable th) {
            MPaasLogger.m2338e(TAG, th.getMessage());
        }
    }

    private static String findSettableValue(String str, Collection<String> collection, String... strArr) {
        if (collection != null) {
            for (String str2 : strArr) {
                if (collection.contains(str2)) {
                    MPaasLogger.m2340i(TAG, "Can set " + str + " to: " + str2);
                    return str2;
                }
            }
        }
        MPaasLogger.m2340i(TAG, "No supported values match");
        return null;
    }

    private static String toString(Collection<int[]> collection) {
        if (collection == null || collection.isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        Iterator<int[]> it = collection.iterator();
        while (it.hasNext()) {
            sb.append(Arrays.toString(it.next()));
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(']');
        return sb.toString();
    }

    private static String toString(Iterable<Camera.Area> iterable) {
        if (iterable == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Camera.Area area : iterable) {
            sb.append(area.rect);
            sb.append(':');
            sb.append(area.weight);
            sb.append(' ');
        }
        return sb.toString();
    }
}
