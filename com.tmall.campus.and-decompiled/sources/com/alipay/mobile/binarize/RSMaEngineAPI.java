package com.alipay.mobile.binarize;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Handler;
import android.os.HandlerThread;
import com.alipay.p046ma.MaBuryRecord;
import com.alipay.p046ma.MaLogger;
import com.alipay.p046ma.analyze.api.MaEngineAPI;
import com.alipay.p046ma.decode.DecodeResult;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(24)
public class RSMaEngineAPI extends MaEngineAPI {
    private static final String PREF_RS_EXCEPTION_KEY = "pref_rs_exception";
    private static final String TAG = "RSMaEngineAPI";
    private BinarizeHandler binarizeHandler;
    private volatile boolean binarizerInited;
    private Context context;
    private byte[] cropData;
    private int cropHeight;
    private int cropWidth;
    private boolean enableRsBinarize;
    private boolean engineDestroyed;
    private volatile boolean isInRecognize;
    private DecodeResult[] maResults;
    private Handler recognizeHandler;
    private HandlerThread recognizeHandlerThread;
    public boolean rsBinarized;
    private SharedPreferences rsPreference;
    public int rsBinarizedCount = 0;
    public long rsInitCost = 0;
    public long rsInitStartTime = 0;
    public int classicFrameCount = 0;
    public int rsFrameCount = 0;

    @Override // com.alipay.p046ma.analyze.api.MaEngineAPI
    public boolean init(Context context, Map<String, Object> map) {
        this.context = context;
        if (map != null && map.containsKey(BinarizeUtils.KEY_ENABLE_RS_BINARIZE)) {
            boolean z = ((Boolean) map.get(BinarizeUtils.KEY_ENABLE_RS_BINARIZE)).booleanValue() && BinarizeUtils.supportRsBinarize();
            this.enableRsBinarize = z;
            if (z && getPreviousExceptionCount() >= 2) {
                MaBuryRecord.recordRsExceptionLimitation();
                this.enableRsBinarize = false;
            }
        } else {
            this.enableRsBinarize = false;
        }
        this.engineDestroyed = false;
        this.binarizerInited = false;
        this.classicFrameCount = 0;
        this.rsFrameCount = 0;
        if (this.enableRsBinarize) {
            MaLogger.m2324d(TAG, "before init");
            this.context = context;
            this.rsBinarizedCount = 0;
            this.rsInitStartTime = System.currentTimeMillis();
            HandlerThread handlerThread = new HandlerThread("Scan-Recognize", 10);
            this.recognizeHandlerThread = handlerThread;
            handlerThread.start();
            Handler handler = new Handler(this.recognizeHandlerThread.getLooper());
            this.recognizeHandler = handler;
            handler.post(new Runnable() { // from class: com.alipay.mobile.binarize.RSMaEngineAPI.1
                @Override // java.lang.Runnable
                public void run() {
                    int previousExceptionCount = RSMaEngineAPI.this.getPreviousExceptionCount();
                    RSMaEngineAPI.this.setPreviousExceptionCount(previousExceptionCount + 1);
                    try {
                        RSMaEngineAPI.this.binarizeHandler = new BinarizeHandler(RSMaEngineAPI.this.context);
                        RSMaEngineAPI.this.binarizerInited = true;
                        RSMaEngineAPI.this.rsInitCost = System.currentTimeMillis() - RSMaEngineAPI.this.rsInitStartTime;
                    } catch (Exception e) {
                        MaLogger.m2324d(RSMaEngineAPI.TAG, "init binarizer exception " + e);
                        MaBuryRecord.recordRsBinarizeException("init");
                    }
                    if (RSMaEngineAPI.this.engineDestroyed && RSMaEngineAPI.this.binarizeHandler != null) {
                        try {
                            RSMaEngineAPI.this.binarizeHandler.destroy();
                            RSMaEngineAPI.this.binarizerInited = false;
                        } catch (Exception e2) {
                            MaLogger.m2324d(RSMaEngineAPI.TAG, "release binarizer exception1 " + e2);
                            MaBuryRecord.recordRsBinarizeException("release");
                        }
                    }
                    RSMaEngineAPI.this.setPreviousExceptionCount(previousExceptionCount);
                }
            });
            this.isInRecognize = false;
        }
        return super.init(context, map);
    }

    @Override // com.alipay.p046ma.analyze.api.MaEngineAPI
    public void destroy() {
        super.destroy();
        if (this.enableRsBinarize) {
            this.recognizeHandlerThread.quit();
            StringBuilder sb = new StringBuilder();
            sb.append("destroy, binarizeHandler == null:");
            sb.append(this.binarizeHandler == null);
            MaLogger.m2324d(TAG, sb.toString());
            if (this.binarizeHandler != null) {
                try {
                    int previousExceptionCount = getPreviousExceptionCount();
                    setPreviousExceptionCount(previousExceptionCount + 1);
                    this.binarizeHandler.destroy();
                    setPreviousExceptionCount(previousExceptionCount);
                } catch (Exception e) {
                    MaLogger.m2324d(TAG, "release binarizer exception2 " + e);
                    MaBuryRecord.recordRsBinarizeException("release");
                }
            }
            this.isInRecognize = false;
            this.binarizerInited = false;
        }
        this.engineDestroyed = true;
    }

    private DecodeResult[] processRsBinarize(byte[] bArr, final Camera camera, final Rect rect, final Camera.Size size, final int i, final float f) {
        DecodeResult[] decodeResultArr = this.maResults;
        if (decodeResultArr != null) {
            return decodeResultArr;
        }
        MaLogger.m2324d(TAG, "rs before binarize");
        if (rect != null) {
            if (rect.left < 0) {
                rect.left = 0;
            }
            if (rect.top < 0) {
                rect.top = 0;
            }
            int i2 = rect.right;
            int i3 = size.width;
            if (i2 > i3) {
                rect.right = i3;
            }
            int i4 = rect.bottom;
            int i5 = size.height;
            if (i4 > i5) {
                rect.bottom = i5;
            }
            cropFrame(bArr, i3, i5, rect);
            int i6 = this.cropWidth;
            rect.right = i6;
            int i7 = this.cropHeight;
            rect.bottom = i7;
            this.binarizeHandler.doBinarize(this.cropData, i6, i7);
            this.rsBinarizedCount++;
            MaLogger.m2324d(TAG, "rs after binarize");
            DecodeResult[] decodeResultArr2 = this.maResults;
            if (decodeResultArr2 != null) {
                return decodeResultArr2;
            }
            if (this.isInRecognize) {
                return null;
            }
            this.recognizeHandler.post(new Runnable() { // from class: com.alipay.mobile.binarize.RSMaEngineAPI.2
                @Override // java.lang.Runnable
                public void run() {
                    RSMaEngineAPI.this.isInRecognize = true;
                    while (!RSMaEngineAPI.this.binarizeHandler.isBinarizePoolEmpty()) {
                        MaLogger.m2324d(RSMaEngineAPI.TAG, "rs start recognize");
                        BinarizeResult binarizeResultPopFirstBinarizeResult = RSMaEngineAPI.this.binarizeHandler.popFirstBinarizeResult();
                        if (binarizeResultPopFirstBinarizeResult == null) {
                            break;
                        }
                        RSMaEngineAPI rSMaEngineAPI = RSMaEngineAPI.this;
                        rSMaEngineAPI.rsFrameCount++;
                        try {
                            DecodeResult[] decodeResultArrCallSuperDoProcess = rSMaEngineAPI.callSuperDoProcess(binarizeResultPopFirstBinarizeResult.bitMatrixData, camera, rect, size, i, true, binarizeResultPopFirstBinarizeResult.methodId, f);
                            if (decodeResultArrCallSuperDoProcess != null) {
                                RSMaEngineAPI.this.maResults = decodeResultArrCallSuperDoProcess;
                                RSMaEngineAPI rSMaEngineAPI2 = RSMaEngineAPI.this;
                                rSMaEngineAPI2.rsBinarized = true;
                                rSMaEngineAPI2.isInRecognize = false;
                                MaLogger.m2324d(RSMaEngineAPI.TAG, "recognize rs binarize code");
                                break;
                            }
                            continue;
                        } catch (Exception e) {
                            MaLogger.m2330w(RSMaEngineAPI.TAG, "doProcessBinary exception:" + e);
                        }
                    }
                    RSMaEngineAPI.this.isInRecognize = false;
                }
            });
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DecodeResult[] callSuperDoProcess(byte[] bArr, Camera camera, Rect rect, Camera.Size size, int i, boolean z, int i2, float f) {
        return super.doProcess(bArr, camera, rect, size, i, z, i2, f);
    }

    @Override // com.alipay.p046ma.analyze.api.MaEngineAPI
    public DecodeResult[] doProcess(byte[] bArr, Camera camera, Rect rect, Camera.Size size, int i, boolean z, int i2, float f) {
        if (this.enableRsBinarize && this.binarizerInited) {
            MaLogger.m2324d(TAG, "process binary");
            try {
                return processRsBinarize(bArr, camera, rect, size, i, f);
            } catch (Exception e) {
                MaLogger.m2324d(TAG, "process binarize exception " + e);
                this.enableRsBinarize = false;
                this.recognizeHandlerThread.quit();
                if (this.binarizeHandler != null) {
                    this.binarizeHandler.destroy();
                }
                this.binarizerInited = false;
                MaBuryRecord.recordRsBinarizeException("binarize");
                return null;
            }
        }
        this.classicFrameCount++;
        return super.doProcess(bArr, camera, rect, size, i, false, 0, f);
    }

    private byte[] cropFrame(byte[] bArr, int i, int i2, Rect rect) {
        int iMin;
        int i3 = rect.left;
        int i4 = rect.top;
        int i5 = rect.right;
        this.cropWidth = i5;
        int i6 = rect.bottom;
        this.cropHeight = i6;
        if (i5 % 8 != 0) {
            this.cropWidth = (i5 / 8) * 8;
        }
        if (i6 % 8 != 0) {
            this.cropHeight = (i6 / 8) * 8;
        }
        int iMin2 = Math.min((i - i3) - 1, this.cropWidth);
        if (iMin2 <= 0 || (iMin = Math.min((i2 - i4) - 1, this.cropHeight)) <= 0) {
            return null;
        }
        byte[] bArr2 = this.cropData;
        if (bArr2 == null) {
            this.cropData = new byte[this.cropWidth * this.cropHeight];
        } else {
            int length = bArr2.length;
            int i7 = this.cropWidth;
            int i8 = this.cropHeight;
            if (length != i7 * i8) {
                this.cropData = new byte[i7 * i8];
            }
        }
        for (int i9 = i4; i9 < iMin + i4; i9++) {
            System.arraycopy(bArr, (i9 * i) + i3, this.cropData, (i9 - i4) * this.cropWidth, iMin2);
        }
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < this.cropHeight; i12 += 32) {
            int i13 = 0;
            while (true) {
                int i14 = this.cropWidth;
                if (i13 < i14) {
                    i11++;
                    i10 += this.cropData[(i14 * i12) + i13] & 255;
                    i13 += 32;
                }
            }
        }
        this.mAvgGray = i10 / i11;
        return this.cropData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getPreviousExceptionCount() {
        Context context;
        if (this.rsPreference == null && (context = this.context) != null) {
            this.rsPreference = context.getSharedPreferences("scan_rs_pref", 0);
        }
        SharedPreferences sharedPreferences = this.rsPreference;
        if (sharedPreferences != null) {
            return sharedPreferences.getInt(PREF_RS_EXCEPTION_KEY, 0);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPreviousExceptionCount(int i) {
        Context context;
        if (this.rsPreference == null && (context = this.context) != null) {
            this.rsPreference = context.getSharedPreferences("scan_rs_pref", 0);
        }
        SharedPreferences sharedPreferences = this.rsPreference;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putInt(PREF_RS_EXCEPTION_KEY, i).apply();
        }
    }

    @Override // com.alipay.p046ma.analyze.api.MaEngineAPI
    public void resetRecognizeResults() {
        this.maResults = null;
    }

    @Override // com.alipay.p046ma.analyze.api.MaEngineAPI
    public int calAverageGrey() {
        if (this.enableRsBinarize) {
            return this.mAvgGray;
        }
        return super.calAverageGrey();
    }

    @Override // com.alipay.p046ma.analyze.api.MaEngineAPI
    public boolean useRsBinary() {
        return this.enableRsBinarize;
    }
}
