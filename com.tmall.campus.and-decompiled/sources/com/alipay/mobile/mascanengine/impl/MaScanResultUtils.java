package com.alipay.mobile.mascanengine.impl;

import android.graphics.Rect;
import com.alipay.mobile.mascanengine.MaScanResult;
import com.alipay.mobile.mascanengine.MaScanType;
import com.alipay.mobile.mascanengine.MultiMaScanResult;
import com.alipay.p046ma.MaLogger;
import com.alipay.p046ma.decode.DecodeResult;
import com.alipay.p046ma.decode.MaDecode;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MaScanResultUtils {
    public static final String TAG = "MaScanResultUtils";

    public static MultiMaScanResult fromMaResults(DecodeResult[] decodeResultArr) {
        if (decodeResultArr == null) {
            return null;
        }
        MultiMaScanResult multiMaScanResult = new MultiMaScanResult();
        try {
            Map decodeInfoJ = MaDecode.getDecodeInfoJ();
            if (decodeInfoJ != null) {
                Object obj = decodeInfoJ.get("wholeRealTimeCost");
                if (obj != null) {
                    multiMaScanResult.totalEngineTime = new String((byte[]) obj);
                }
                Object obj2 = decodeInfoJ.get("lastHasCodeDuration");
                if (obj2 != null) {
                    multiMaScanResult.totalScanTime = new String((byte[]) obj2);
                }
                Object obj3 = decodeInfoJ.get("wholeThreadTime");
                if (obj3 != null) {
                    multiMaScanResult.totalEngineCpuTime = new String((byte[]) obj3);
                }
            }
        } catch (Exception unused) {
            MaLogger.m2325e(TAG, "composeResultFail");
        }
        ArrayList arrayList = new ArrayList();
        for (DecodeResult decodeResult : decodeResultArr) {
            MaScanResult maScanResultFromMaResult = fromMaResult(decodeResult);
            maScanResultFromMaResult.totalEngineTime = multiMaScanResult.totalEngineTime;
            maScanResultFromMaResult.totalScanTime = multiMaScanResult.totalScanTime;
            maScanResultFromMaResult.totalEngineCpuTime = multiMaScanResult.totalEngineCpuTime;
            if (maScanResultFromMaResult.rect != null) {
                arrayList.add(maScanResultFromMaResult);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(fromMaResult(decodeResultArr[0]));
        }
        try {
            multiMaScanResult.maScanResults = (MaScanResult[]) arrayList.toArray(new MaScanResult[arrayList.size()]);
            return multiMaScanResult;
        } catch (ClassCastException e) {
            MaLogger.m2325e(TAG, e.getMessage());
            return null;
        }
    }

    public static MaScanResult fromMaResult(DecodeResult decodeResult) {
        MaLogger.m2324d(TAG, "fromMaResult(" + decodeResult + ")");
        if (decodeResult == null) {
            return null;
        }
        MaScanResult maScanResult = new MaScanResult();
        maScanResult.rawData = decodeResult.bytes;
        maScanResult.text = decodeResult.strCode;
        MaScanType type = MaScanType.getType(decodeResult.resultMaType);
        maScanResult.type = type;
        maScanResult.ecLevel = decodeResult.ecLevel;
        maScanResult.bitErrors = decodeResult.bitErrors;
        maScanResult.version = decodeResult.version;
        maScanResult.strategy = decodeResult.strategy;
        maScanResult.charset = decodeResult.encodeCharset;
        maScanResult.errPercent = decodeResult.errPercent;
        maScanResult.codeProportion = decodeResult.codeProportion;
        maScanResult.qrSize = decodeResult.qrSize;
        if (type == MaScanType.QR) {
            int i = decodeResult.f4830x;
            int i2 = decodeResult.f4831y;
            maScanResult.rect = new Rect(i, i2, decodeResult.width + i, decodeResult.height + i2);
        }
        return maScanResult;
    }
}
