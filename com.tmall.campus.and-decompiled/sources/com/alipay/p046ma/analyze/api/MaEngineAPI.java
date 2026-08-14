package com.alipay.p046ma.analyze.api;

import android.content.Context;
import android.graphics.Rect;
import android.hardware.Camera;
import com.alipay.p046ma.EngineType;
import com.alipay.p046ma.MaBuryRecord;
import com.alipay.p046ma.MaLogger;
import com.alipay.p046ma.decode.DecodeResult;
import com.alipay.p046ma.decode.DecodeType;
import com.alipay.p046ma.decode.MaDecode;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MaEngineAPI {
    public static final String TAG = "MaEngineAPI";
    public static boolean sEngineSoLoaded;
    protected String extraRecognizeType;
    protected int mAvgGray;
    protected float mCodeSize;
    private float[] qrAreaProps = {-1.0f, -1.0f, -1.0f};
    protected EngineType recognizeType;

    public void resetRecognizeResults() {
    }

    public boolean useRsBinary() {
        return false;
    }

    public boolean init(Context context, Map<String, Object> map) {
        MaDecode.decodeInit();
        if (map == null) {
            return true;
        }
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj != null) {
                MaDecode.setReaderParamsJ(str, obj.toString().toUpperCase());
            }
        }
        return true;
    }

    public void destroy() {
        MaDecode.decodeUnInit();
    }

    public void setSubScanType(EngineType engineType) {
        this.recognizeType = engineType;
        this.extraRecognizeType = null;
    }

    public void setSubScanType(EngineType engineType, String str) {
        this.recognizeType = engineType;
        this.extraRecognizeType = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x01a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DecodeResult[] doProcess(byte[] bArr, Camera camera, Rect rect, Camera.Size size, int i, boolean z, int i2, float f) {
        Rect rect2;
        DecodeType decodeType;
        DecodeResult[] decodeResultArrDecodeScanMode;
        DecodeResult[] decodeResultArr = null;
        if (bArr == null) {
            MaLogger.m2324d(TAG, "doProcess mData == null");
            MaBuryRecord.reportUnusualScanCase(1, "mData is null");
            return null;
        }
        if (camera == null) {
            MaLogger.m2324d(TAG, "doProcess mCamera == null");
            MaBuryRecord.reportUnusualScanCase(2, "mCamera is null");
            return null;
        }
        Camera.Size previewSize = (size == null || i < 0) ? camera.getParameters().getPreviewSize() : size;
        if (rect != null) {
            if (rect.left < 0) {
                rect.left = 0;
            }
            if (rect.top < 0) {
                rect.top = 0;
            }
            int i3 = rect.right;
            int i4 = previewSize.width;
            if (i3 > i4) {
                rect.right = i4;
            }
            int i5 = rect.bottom;
            int i6 = previewSize.height;
            if (i5 > i6) {
                rect.bottom = i6;
            }
            rect2 = rect;
        } else {
            rect2 = null;
        }
        if (rect2 != null) {
            MaLogger.m2324d(TAG, "ScanType: " + this.recognizeType + ", extraRecognizeType: " + this.extraRecognizeType);
            EngineType engineType = this.recognizeType;
            if (engineType == EngineType.DEFAULT) {
                decodeType = DecodeType.DEFAULTCODE;
            } else if (engineType == EngineType.ALL) {
                decodeType = DecodeType.ALLBARCODE;
            } else if (engineType == EngineType.QRCODE) {
                decodeType = DecodeType.ALLQRCODE;
            } else if (engineType == EngineType.BAR) {
                decodeType = DecodeType.ALLBARCODE;
            } else if (engineType == EngineType.LOTTERY) {
                decodeType = DecodeType.ALLLOTTERYCODE;
            } else {
                decodeType = this.extraRecognizeType == null ? DecodeType.DEFAULTCODE : null;
            }
            if (z) {
                decodeResultArrDecodeScanMode = MaAnalyzeAPI.decodeBinarizedData(bArr, previewSize.width, previewSize.height, rect2, i2, DecodeType.getCodeTypes(decodeType, this.extraRecognizeType));
            } else {
                decodeResultArrDecodeScanMode = MaAnalyzeAPI.decodeScanMode(bArr, previewSize.width, previewSize.height, rect2, DecodeType.getCode(decodeType, this.extraRecognizeType), f);
            }
            if (decodeResultArrDecodeScanMode == null) {
                decodeResultArr = decodeResultArrDecodeScanMode;
            } else if (decodeResultArrDecodeScanMode.length != 0) {
                MaLogger.m2324d(TAG, "total get " + decodeResultArrDecodeScanMode.length + " codes");
                int length = decodeResultArrDecodeScanMode.length;
                for (int i7 = 0; i7 < length; i7++) {
                    MaLogger.m2324d(TAG, decodeResultArrDecodeScanMode[i7].toString());
                }
                decodeResultArr = decodeResultArrDecodeScanMode;
            } else {
                MaBuryRecord.reportUnusualScanCase(4, "maResults.length is 0");
                MaLogger.m2324d(TAG, "doProcess maResults.length == 0");
            }
        } else {
            MaBuryRecord.reportUnusualScanCase(3, "scanRect is null");
            MaLogger.m2324d(TAG, "doProcess maResults = null");
        }
        if (decodeResultArr == null) {
            this.mAvgGray = calAverageGrey();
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
                            this.mCodeSize = -1.0f;
                        } else if (qrSizeAndCenterJ == 2) {
                            this.mCodeSize = ((int) (f2 * 2.0f)) * f2 * 2.0f;
                        } else if (qrSizeAndCenterJ == 3 || qrSizeAndCenterJ == 4) {
                            int i8 = (int) (f2 * 2.0f * 2.0f * f2);
                            int i9 = rect.right;
                            int i10 = (int) ((i9 - f4) - f2);
                            int i11 = (int) (f3 - f2);
                            int i12 = (int) ((i9 - f4) + f2);
                            int i13 = (int) (f3 + f2);
                            if (i10 < 0) {
                                i10 = 0;
                            }
                            int i14 = i11 >= 0 ? i11 : 0;
                            if (i12 > i9) {
                                i12 = i9;
                            }
                            int i15 = i9 - i12;
                            if (i13 > i9) {
                                i13 = i9;
                            }
                            int iMin = i9 - Math.min(Math.min(Math.min(i10, i14), i15), i9 - i13);
                            this.mCodeSize = iMin * iMin;
                            float f5 = i8;
                            if ((1.0f * f5) / r1 < 0.5d) {
                                this.mCodeSize = f5;
                            }
                        } else {
                            this.mCodeSize = -1.0f;
                        }
                    }
                }
            }
        } else {
            this.mAvgGray = -1;
            this.mCodeSize = -1.0f;
        }
        return decodeResultArr;
    }

    public float getCodeSize() {
        return this.mCodeSize;
    }

    public float getMaProportion() {
        return MaDecode.getMaProportion();
    }

    public int getMaProportionSource() {
        return MaDecode.getMaProportionSource();
    }

    public int getAvgGray() {
        return this.mAvgGray;
    }

    public int calAverageGrey() {
        return MaDecode.getLastFrameAverageGray();
    }
}
