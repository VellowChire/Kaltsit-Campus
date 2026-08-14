package com.alipay.mobile.mascanengine;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.mobile.binarize.RSMaEngineAPI;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.alipay.mobile.bqcscanservice.BQCScanEngine;
import com.alipay.mobile.bqcscanservice.BQCScanResult;
import com.alipay.mobile.bqcscanservice.Constants;
import com.alipay.mobile.bqcscanservice.MPaasLogger;
import com.alipay.mobile.mascanengine.MultiMaScanResult;
import com.alipay.mobile.mascanengine.impl.MaPictureEngineServiceImpl;
import com.alipay.mobile.mascanengine.impl.MaScanResultUtils;
import com.alipay.p046ma.EngineType;
import com.alipay.p046ma.MaLogger;
import com.alipay.p046ma.analyze.api.MaEngineAPI;
import com.alipay.p046ma.analyze.helper.MaResultTypeHelper;
import com.alipay.p046ma.decode.DecodeResult;
import com.alipay.p046ma.decode.MaDecode;
import com.alipay.p046ma.statistics.classification.BlurSVC;
import com.autonavi.base.amap.mapcore.tools.GLMapStaticValue;
import com.taobao.accs.net.JobHeartBeatMgt;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public class MaEngineService extends BQCScanEngine {
    private static long CALLBACK_PACE = 300;
    protected static long CALLBACK_PACE_SECOND = 0;
    private static long CALLBACK_THRESHOLD = 200;
    public static final String KEY_CALLBACK_PACE_SECOND = "callback_pace_second";
    public static final String KEY_ENGINE_PERF = "key_engine_perf";
    public static Map<Integer, Integer> SDK_STEP_NUMBER = null;
    public static final String TAG = "MaEngineService";
    public static boolean statisticsPerfData;
    protected float codeSize;
    private long engineProcessStartTimestamp;
    protected String extraRecognizeTypes;
    protected float globalStdDev;
    protected boolean inDebugMode;
    protected long lastCallbackTimestamp;
    protected long lastCallbackTimestamp2;
    protected float localStdDev;
    protected long mBlurCheckInterval;
    protected MaEngineAPI mEngineApi;
    protected BQCCameraParam.MaEngineType recognizeType;
    protected boolean whetherBlur;
    protected MaScanCallback maCallback = null;
    Map<String, Object> extInfos = new HashMap();
    private float[] qrAreaProps = {-1.0f, -1.0f, -1.0f};
    private int viewFrameCount = 0;

    @Override // com.alipay.mobile.bqcscanservice.BQCScanEngine
    public boolean isQrCodeEngine() {
        return true;
    }

    static {
        HashMap map = new HashMap();
        SDK_STEP_NUMBER = map;
        map.put(1000, 1);
        SDK_STEP_NUMBER.put(1002, 2);
        SDK_STEP_NUMBER.put(2001, 3);
        SDK_STEP_NUMBER.put(2002, 4);
        SDK_STEP_NUMBER.put(2020, 5);
        SDK_STEP_NUMBER.put(2030, 6);
        SDK_STEP_NUMBER.put(2040, 7);
        SDK_STEP_NUMBER.put(Integer.valueOf(JobHeartBeatMgt.HB_JOB_ID), 8);
        SDK_STEP_NUMBER.put(Integer.valueOf(GLMapStaticValue.MAP_PARAMETERNAME_POLYGON_FILL_CONTROL), 9);
        SDK_STEP_NUMBER.put(Integer.valueOf(GLMapStaticValue.AM_PARAMETERNAME_TEXT_GL_UNIT), 10);
        SDK_STEP_NUMBER.put(2060, 11);
        SDK_STEP_NUMBER.put(3001, 12);
        SDK_STEP_NUMBER.put(3101, 13);
        SDK_STEP_NUMBER.put(3102, 14);
        SDK_STEP_NUMBER.put(3200, 15);
        SDK_STEP_NUMBER.put(3404, 16);
    }

    public void adjustCallbackPaceSecond(String str) {
        try {
            CALLBACK_PACE_SECOND = Integer.parseInt(str);
        } catch (Exception unused) {
            MaLogger.m2325e(TAG, "adjustCallbackPaceSecond: value=" + str);
        }
    }

    public boolean isExitForAlbumDecode() {
        Map<String, Object> map = this.extInfos;
        return map != null && map.containsKey(Constants.EXT_INFO_KEY_STOP_REASON) && TextUtils.equals((String) this.extInfos.get(Constants.EXT_INFO_KEY_STOP_REASON), Constants.EXT_INFO_VALUE_STOP_REASON_ALBUM);
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanEngine
    public boolean init(Context context, Map<String, Object> map) {
        if (this.mEngineApi == null) {
            this.mEngineApi = new RSMaEngineAPI();
        }
        MaEngineAPI maEngineAPI = this.mEngineApi;
        if (maEngineAPI == null) {
            return true;
        }
        maEngineAPI.init(context, map);
        return true;
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanEngine
    public void destroy() {
        this.maCallback = null;
        MaEngineAPI maEngineAPI = this.mEngineApi;
        if (maEngineAPI != null) {
            maEngineAPI.destroy();
        }
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanEngine
    public void start() {
        this.lastCallbackTimestamp = 0L;
        this.lastCallbackTimestamp2 = 0L;
        this.engineProcessStartTimestamp = 0L;
        this.viewFrameCount = 0;
        this.extInfos.clear();
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanEngine
    public void setSubScanType(BQCCameraParam.MaEngineType maEngineType) {
        setSubScanType(maEngineType, null);
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanEngine
    public void setSubScanType(BQCCameraParam.MaEngineType maEngineType, String str) {
        MaEngineAPI maEngineAPI = this.mEngineApi;
        if (maEngineAPI != null) {
            if (maEngineType != null && str != null) {
                maEngineAPI.setSubScanType(EngineType.getType(maEngineType.getType()), str);
            } else if (maEngineType == null && str != null) {
                maEngineAPI.setSubScanType(null, str);
            } else {
                maEngineAPI.setSubScanType(EngineType.getType(BQCCameraParam.MaEngineType.DEFAULT.getType()), null);
            }
        }
        this.recognizeType = maEngineType;
        this.extraRecognizeTypes = str;
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanEngine
    public void setExtInfo(String str, Object obj) {
        this.extInfos.put(str, obj);
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanEngine
    public BQCScanResult process(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        this.viewFrameCount++;
        MaDecode.enableFastBitmapDecodeJ();
        DecodeResult decodeResultCodeDecodePictureWithQr = MaDecode.codeDecodePictureWithQr(bitmap, MaPictureEngineServiceImpl.PICTURE_RECOG_TYPE);
        if (decodeResultCodeDecodePictureWithQr == null) {
            return null;
        }
        decodeResultCodeDecodePictureWithQr.resultMaType = MaResultTypeHelper.getMaType(decodeResultCodeDecodePictureWithQr);
        MultiMaScanResult multiMaScanResultFromMaResults = MaScanResultUtils.fromMaResults(new DecodeResult[]{decodeResultCodeDecodePictureWithQr});
        multiMaScanResultFromMaResults.frameType = MultiMaScanResult.ScanFrameType.FRAME_TYPE_VIEW;
        multiMaScanResultFromMaResults.frameCount = this.viewFrameCount;
        return multiMaScanResultFromMaResults;
    }

    public Class<? extends BQCScanEngine> getEngineClazz() {
        return MaEngineService.class;
    }

    public MultiMaScanResult doProcess(byte[] bArr, Camera camera, Rect rect, Camera.Size size, int i) {
        DecodeResult[] decodeResultArr;
        float maProportion;
        int maProportionSource;
        MaScanCallback maScanCallback;
        Map frameReadInfoJ;
        int recognizeStage;
        MaLogger.m2324d(TAG, "doProcess");
        this.whetherBlur = false;
        if (this.engineProcessStartTimestamp <= 0) {
            this.engineProcessStartTimestamp = SystemClock.elapsedRealtime();
        }
        float fFloatValue = (this.extInfos.containsKey(Constants.EXT_INFO_KEY_ZOOM) && (this.extInfos.get(Constants.EXT_INFO_KEY_ZOOM) instanceof Float)) ? ((Float) this.extInfos.get(Constants.EXT_INFO_KEY_ZOOM)).floatValue() : 1.0f;
        MaEngineAPI maEngineAPI = this.mEngineApi;
        DecodeResult[] decodeResultArrDoProcess = maEngineAPI != null ? maEngineAPI.doProcess(bArr, camera, rect, size, i, false, -1, fFloatValue) : null;
        if (this.inDebugMode && (maScanCallback = this.maCallback) != null && (maScanCallback instanceof IOnMaSDKDecodeInfo) && (frameReadInfoJ = MaDecode.getFrameReadInfoJ()) != null) {
            Object obj = frameReadInfoJ.get(MaDecode.FRAME_READ_INFO_READ_STEPS);
            if (obj instanceof byte[]) {
                String str = new String((byte[]) obj);
                MPaasLogger.m2337d(TAG, str);
                recognizeStage = getRecognizeStage(str);
            } else {
                recognizeStage = 0;
            }
            MPaasLogger.m2337d(TAG, "stage is " + recognizeStage);
            ((IOnMaSDKDecodeInfo) this.maCallback).onGetRecognizeStage(recognizeStage);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        MaScanCallback maScanCallback2 = this.maCallback;
        if (maScanCallback2 != null && decodeResultArrDoProcess == null && jElapsedRealtime - this.engineProcessStartTimestamp >= CALLBACK_THRESHOLD) {
            if (maScanCallback2 != null && (maScanCallback2 instanceof IOnMaSDKDecodeInfo)) {
                if (jElapsedRealtime - this.lastCallbackTimestamp2 > CALLBACK_PACE_SECOND) {
                    this.lastCallbackTimestamp2 = jElapsedRealtime;
                    MaEngineAPI maEngineAPI2 = this.mEngineApi;
                    if (maEngineAPI2 != null) {
                        maProportion = maEngineAPI2.getMaProportion();
                        maProportionSource = this.mEngineApi.getMaProportionSource();
                    } else {
                        maProportion = -1.0f;
                        maProportionSource = -1;
                    }
                    MaLogger.m2324d(TAG, " qrAreaProportion: " + maProportion);
                    if (maProportion >= 0.0f) {
                        try {
                            ((IOnMaSDKDecodeInfo) this.maCallback).onGetMaProportionAndSource(maProportion, maProportionSource);
                        } catch (Throwable th) {
                            MaLogger.m2325e(TAG, "onGetQRAreaProportion: " + th.getMessage());
                        }
                    }
                }
                long j = this.lastCallbackTimestamp;
                long j2 = jElapsedRealtime - j;
                decodeResultArr = decodeResultArrDoProcess;
                long j3 = CALLBACK_PACE;
                if (j2 > j3) {
                    if (j == 0) {
                        this.mBlurCheckInterval = j3;
                    } else {
                        this.mBlurCheckInterval = jElapsedRealtime - j;
                    }
                    this.lastCallbackTimestamp = jElapsedRealtime;
                    MaEngineAPI maEngineAPI3 = this.mEngineApi;
                    int avgGray = maEngineAPI3 != null ? maEngineAPI3.getAvgGray() : -1;
                    MaLogger.m2324d(TAG, "avgGray: " + avgGray);
                    if (avgGray >= 0) {
                        try {
                            ((IOnMaSDKDecodeInfo) this.maCallback).onGetAvgGray(avgGray);
                        } catch (Throwable th2) {
                            MaLogger.m2325e(TAG, "onGetAvgGray: " + th2.getMessage());
                        }
                    }
                    if (BlurSVC.getEnableBlur()) {
                        Map imageInfoJ = MaDecode.getImageInfoJ(new byte[0], 0, 0, 0, 0, 0, 0, 0);
                        if (imageInfoJ != null) {
                            try {
                                Object obj2 = imageInfoJ.get(MaDecode.IMAGE_INFO_BLOCK_MAX_STDDEV);
                                Object obj3 = imageInfoJ.get(MaDecode.IMAGE_INFO_GLOBAL_STDDEV);
                                this.localStdDev = Float.parseFloat(new String((byte[]) obj2));
                                float f = Float.parseFloat(new String((byte[]) obj3));
                                this.globalStdDev = f;
                                boolean zCheckWhetherBlur = BlurSVC.checkWhetherBlur(new float[]{f, this.localStdDev});
                                this.whetherBlur = zCheckWhetherBlur;
                                ((IOnMaSDKDecodeInfo) this.maCallback).onGetWhetherFrameBlur(this.globalStdDev, this.localStdDev, zCheckWhetherBlur);
                            } catch (Exception e) {
                                MaLogger.m2326e(TAG, "getImageInfoException", e);
                            }
                        }
                        MaLogger.m2324d(TAG, "BlurCheck: whetherBlur=" + this.whetherBlur + ", localStd=" + this.localStdDev + ", globalStd=" + this.globalStdDev);
                    }
                }
            } else {
                decodeResultArr = decodeResultArrDoProcess;
                StringBuilder sb = new StringBuilder();
                sb.append("maCallback is null ? ");
                sb.append(this.maCallback == null);
                sb.append(", (curTimestamp - lastTimestamp) = ");
                sb.append(jElapsedRealtime - this.lastCallbackTimestamp);
                MaLogger.m2324d(TAG, sb.toString());
            }
        } else {
            decodeResultArr = decodeResultArrDoProcess;
            MaLogger.m2324d(TAG, "Not Reach The Threshold");
        }
        MultiMaScanResult multiMaScanResultFromMaResults = MaScanResultUtils.fromMaResults(decodeResultArr);
        if (multiMaScanResultFromMaResults != null) {
            fillMultiMaScanResult(multiMaScanResultFromMaResults, this.mEngineApi);
            String readerParamsJ = MaDecode.getReaderParamsJ();
            multiMaScanResultFromMaResults.readerParams = readerParamsJ;
            MaLogger.m2324d(TAG, "decode success " + readerParamsJ);
        }
        return multiMaScanResultFromMaResults;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0203  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MultiMaScanResult doProcessBinary(byte[] bArr, Camera camera, Rect rect, int i, Camera.Size size, int i2, int i3, float f) {
        Map imageInfoJ;
        MaScanCallback maScanCallback;
        Map frameReadInfoJ;
        int recognizeStage;
        if (this.engineProcessStartTimestamp <= 0) {
            this.engineProcessStartTimestamp = SystemClock.elapsedRealtime();
        }
        this.whetherBlur = false;
        MaEngineAPI maEngineAPI = this.mEngineApi;
        DecodeResult[] decodeResultArrDoProcess = maEngineAPI != null ? maEngineAPI.doProcess(bArr, camera, rect, size, i2, true, i, f) : null;
        if (this.inDebugMode && (maScanCallback = this.maCallback) != null && (maScanCallback instanceof IOnMaSDKDecodeInfo) && (frameReadInfoJ = MaDecode.getFrameReadInfoJ()) != null) {
            Object obj = frameReadInfoJ.get(MaDecode.FRAME_READ_INFO_READ_STEPS);
            if (obj instanceof byte[]) {
                String str = new String((byte[]) obj);
                MPaasLogger.m2337d(TAG, str);
                recognizeStage = getRecognizeStage(str);
            } else {
                recognizeStage = 0;
            }
            MPaasLogger.m2337d(TAG, "stage is " + recognizeStage);
            ((IOnMaSDKDecodeInfo) this.maCallback).onGetRecognizeStage(recognizeStage);
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        MaScanCallback maScanCallback2 = this.maCallback;
        if (maScanCallback2 != null && decodeResultArrDoProcess == null && jElapsedRealtime - this.engineProcessStartTimestamp >= CALLBACK_THRESHOLD) {
            if (maScanCallback2 == null || !(maScanCallback2 instanceof IOnMaSDKDecodeInfo)) {
                StringBuilder sb = new StringBuilder();
                sb.append("maCallback is null ? ");
                sb.append(this.maCallback == null);
                sb.append(", (curTimestamp - lastTimestamp) = ");
                sb.append(jElapsedRealtime - this.lastCallbackTimestamp);
                MaLogger.m2324d(TAG, sb.toString());
            } else {
                long j = this.lastCallbackTimestamp;
                long j2 = jElapsedRealtime - j;
                long j3 = CALLBACK_PACE;
                if (j2 > j3) {
                    if (j == 0) {
                        this.mBlurCheckInterval = j3;
                    } else {
                        this.mBlurCheckInterval = jElapsedRealtime - j;
                    }
                    this.lastCallbackTimestamp = jElapsedRealtime;
                    if (i3 >= 0) {
                        try {
                            ((IOnMaSDKDecodeInfo) maScanCallback2).onGetAvgGray(i3);
                        } catch (Throwable th) {
                            MaLogger.m2325e(TAG, "onGetAvgGray: " + th.getMessage());
                        }
                    }
                    float[] fArr = this.qrAreaProps;
                    fArr[0] = -1.0f;
                    fArr[1] = -1.0f;
                    fArr[2] = -1.0f;
                    int qrSizeAndCenterJ = MaDecode.getQrSizeAndCenterJ(fArr);
                    if (rect != null) {
                        float[] fArr2 = this.qrAreaProps;
                        float f2 = fArr2[0];
                        if (f2 > 0.0f) {
                            float f3 = fArr2[1];
                            if (f3 > 0.0f) {
                                float f4 = fArr2[2];
                                if (f4 <= 0.0f) {
                                    this.codeSize = -1.0f;
                                } else if (qrSizeAndCenterJ == 2) {
                                    this.codeSize = ((int) (f2 * 2.0f)) * f2 * 2.0f;
                                } else if (qrSizeAndCenterJ == 3) {
                                    int i4 = (int) (f2 * 2.0f * 2.0f * f2);
                                    int i5 = rect.right;
                                    int i6 = (int) ((i5 - f4) - f2);
                                    int i7 = (int) (f3 - f2);
                                    int i8 = (int) ((i5 - f4) + f2);
                                    int i9 = (int) (f3 + f2);
                                    if (i6 < 0) {
                                        i6 = 0;
                                    }
                                    if (i7 < 0) {
                                        i7 = 0;
                                    }
                                    if (i8 > i5) {
                                        i8 = i5;
                                    }
                                    int i10 = i5 - i8;
                                    if (i9 > i5) {
                                        i9 = i5;
                                    }
                                    int iMin = i5 - Math.min(Math.min(Math.min(i6, i7), i10), i5 - i9);
                                    this.codeSize = iMin * iMin;
                                    float f5 = i4;
                                    if ((f5 * 1.0f) / r5 < 0.5d) {
                                        this.codeSize = f5;
                                    }
                                } else {
                                    this.codeSize = -1.0f;
                                }
                            }
                        }
                    }
                    float f6 = this.codeSize;
                    float f7 = f6 > 0.0f ? (f6 * 1.0f) / (rect.right * rect.bottom) : -1.0f;
                    MaLogger.m2324d(TAG, "avgGray: " + i3 + " ,qrAreaProportion: " + f7);
                    if (f7 >= 0.0f) {
                        try {
                            ((IOnMaSDKDecodeInfo) this.maCallback).onGetMaProportion(f7);
                        } catch (Throwable th2) {
                            MaLogger.m2325e(TAG, "onGetQRAreaProportion: " + th2.getMessage());
                        }
                    }
                    if (BlurSVC.getEnableBlur() && (imageInfoJ = MaDecode.getImageInfoJ(new byte[0], 0, 0, 0, 0, 0, 0, 0)) != null) {
                        try {
                            Object obj2 = imageInfoJ.get(MaDecode.IMAGE_INFO_BLOCK_MAX_STDDEV);
                            Object obj3 = imageInfoJ.get(MaDecode.IMAGE_INFO_GLOBAL_STDDEV);
                            this.localStdDev = Float.parseFloat(new String((byte[]) obj2));
                            float f8 = Float.parseFloat(new String((byte[]) obj3));
                            this.globalStdDev = f8;
                            boolean zCheckWhetherBlur = BlurSVC.checkWhetherBlur(new float[]{f8, this.localStdDev});
                            this.whetherBlur = zCheckWhetherBlur;
                            ((IOnMaSDKDecodeInfo) this.maCallback).onGetWhetherFrameBlur(this.globalStdDev, this.localStdDev, zCheckWhetherBlur);
                        } catch (Exception e) {
                            MaLogger.m2326e(TAG, "getImageInfoException", e);
                        }
                    }
                }
            }
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(" maCallback not ready ");
            sb2.append(this.maCallback != null);
            MaLogger.m2324d(TAG, sb2.toString());
        }
        MultiMaScanResult multiMaScanResultFromMaResults = MaScanResultUtils.fromMaResults(decodeResultArrDoProcess);
        if (multiMaScanResultFromMaResults != null) {
            fillMultiMaScanResult(multiMaScanResultFromMaResults, this.mEngineApi);
            String readerParamsJ = MaDecode.getReaderParamsJ();
            multiMaScanResultFromMaResults.readerParams = readerParamsJ;
            MaLogger.m2324d(TAG, "decode success " + readerParamsJ);
        }
        return multiMaScanResultFromMaResults;
    }

    private void fillMultiMaScanResult(MultiMaScanResult multiMaScanResult, MaEngineAPI maEngineAPI) {
        if (multiMaScanResult == null || maEngineAPI == null || !(maEngineAPI instanceof RSMaEngineAPI)) {
            return;
        }
        RSMaEngineAPI rSMaEngineAPI = (RSMaEngineAPI) maEngineAPI;
        multiMaScanResult.rsInitTime = rSMaEngineAPI.rsInitCost;
        multiMaScanResult.rsBinarized = rSMaEngineAPI.rsBinarized;
        multiMaScanResult.rsBinarizedCount = rSMaEngineAPI.rsBinarizedCount;
        int i = rSMaEngineAPI.classicFrameCount;
        multiMaScanResult.classicFrameCount = i;
        multiMaScanResult.frameCount = rSMaEngineAPI.rsFrameCount + i;
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanEngine
    public BQCScanResult process(byte[] bArr, Camera camera, Rect rect, Camera.Size size, int i) {
        return doProcess(bArr, camera, rect, size, i);
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanEngine
    public boolean onProcessFinish(BQCScanResult bQCScanResult) {
        if (bQCScanResult == null || this.maCallback == null || !(bQCScanResult instanceof MultiMaScanResult)) {
            return false;
        }
        MaLogger.m2324d(TAG, "The macallback is " + this.maCallback);
        MaScanCallback maScanCallback = this.maCallback;
        if (maScanCallback == null) {
            return true;
        }
        maScanCallback.onResultMa((MultiMaScanResult) bQCScanResult);
        return true;
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanEngine
    public void setResultCallback(BQCScanEngine.EngineCallback engineCallback) {
        if (engineCallback == null || !(engineCallback instanceof MaScanCallback)) {
            return;
        }
        MaLogger.m2324d(TAG, "setResultCallback(): " + engineCallback);
        this.maCallback = (MaScanCallback) engineCallback;
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanEngine
    public float getCodeSize() {
        return this.codeSize;
    }

    private int getRecognizeStage(String str) {
        int i;
        int i2;
        if (str == null) {
            return 0;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            i = 0;
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                try {
                    JSONArray jSONArray2 = jSONArray.getJSONArray(i3);
                    if (jSONArray2.length() >= 2 && (i2 = Integer.parseInt(jSONArray2.getString(1))) > i) {
                        i = i2;
                    }
                } catch (Exception e) {
                    e = e;
                    MaLogger.m2326e(TAG, "getRecognizeStage: " + str, e);
                }
            }
        } catch (Exception e2) {
            e = e2;
            i = 0;
        }
        Integer num = SDK_STEP_NUMBER.get(Integer.valueOf(i));
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // com.alipay.mobile.bqcscanservice.BQCScanEngine
    public void setEngineMemoryDownGrade() {
        MaDecode.needDownGradeSdkMemoryAllocateJ();
    }
}
