package com.alipay.p046ma.analyze.api;

import android.graphics.Rect;
import android.graphics.YuvImage;
import android.text.TextUtils;
import com.alipay.p046ma.analyze.helper.MaResultTypeHelper;
import com.alipay.p046ma.decode.DecodeResult;
import com.alipay.p046ma.decode.DecodeType;
import com.alipay.p046ma.decode.MaDecode;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class MaAnalyzeAPI {
    public static DecodeResult[] decodeBinarizedData(byte[] bArr, int i, int i2, Rect rect, int i3, DecodeType... decodeTypeArr) {
        int codeType = 0;
        for (DecodeType decodeType : decodeTypeArr) {
            codeType |= decodeType.getCodeType();
        }
        DecodeResult[] decodeResultArrCodeDecodeBinarizedData = MaDecode.codeDecodeBinarizedData(bArr, i, i2, i, rect, codeType, i3, "", null);
        if (decodeResultArrCodeDecodeBinarizedData == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DecodeResult decodeResult : decodeResultArrCodeDecodeBinarizedData) {
            if (decodeResult != null && !TextUtils.isEmpty(decodeResult.strCode) && (decodeResult.type | codeType) > 0) {
                decodeResult.resultMaType = MaResultTypeHelper.getMaType(decodeResult);
                arrayList.add(decodeResult);
            }
        }
        return (DecodeResult[]) arrayList.toArray(new DecodeResult[arrayList.size()]);
    }

    public static DecodeResult[] decode(YuvImage yuvImage, Rect rect, DecodeType... decodeTypeArr) {
        if (yuvImage == null) {
            return null;
        }
        return decode(yuvImage.getYuvData(), yuvImage.getWidth(), yuvImage.getHeight(), rect, decodeTypeArr);
    }

    public static DecodeResult[] decodeScanMode(byte[] bArr, int i, int i2, Rect rect, int i3) {
        return decodeScanMode(bArr, i, i2, rect, i3, 1.0f);
    }

    public static DecodeResult[] decodeScanMode(byte[] bArr, int i, int i2, Rect rect, int i3, float f) {
        if (rect == null) {
            rect = buildDefaultDecodeRegion(i, i2);
        }
        DecodeResult[] decodeResultArrCodeDecode = MaDecode.codeDecode(bArr, i, i2, i, rect, i3, "", null, f);
        if (decodeResultArrCodeDecode == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DecodeResult decodeResult : decodeResultArrCodeDecode) {
            if (decodeResult != null && !TextUtils.isEmpty(decodeResult.strCode) && (decodeResult.type | i3) > 0) {
                decodeResult.resultMaType = MaResultTypeHelper.getMaType(decodeResult);
                arrayList.add(decodeResult);
            }
        }
        return (DecodeResult[]) arrayList.toArray(new DecodeResult[arrayList.size()]);
    }

    public static DecodeResult[] decode(byte[] bArr, int i, int i2, Rect rect, DecodeType... decodeTypeArr) {
        int codeType = 0;
        for (DecodeType decodeType : decodeTypeArr) {
            codeType |= decodeType.getCodeType();
        }
        return decodeScanMode(bArr, i, i2, rect, codeType);
    }

    public static DecodeResult decode(String str, int i) {
        DecodeResult decodeResultCodeDecodePictureWithQr;
        if (TextUtils.isEmpty(str) || (decodeResultCodeDecodePictureWithQr = MaDecode.codeDecodePictureWithQr(str, i)) == null || TextUtils.isEmpty(decodeResultCodeDecodePictureWithQr.strCode)) {
            return null;
        }
        decodeResultCodeDecodePictureWithQr.resultMaType = MaResultTypeHelper.getMaType(decodeResultCodeDecodePictureWithQr);
        return decodeResultCodeDecodePictureWithQr;
    }

    private static Rect buildDefaultDecodeRegion(int i, int i2) {
        int iAbs = Math.abs((i - i2) / 2) & (-4);
        int iMin = Math.min(i, i2) & (-8);
        return new Rect(iAbs, 0, iMin, iMin);
    }
}
