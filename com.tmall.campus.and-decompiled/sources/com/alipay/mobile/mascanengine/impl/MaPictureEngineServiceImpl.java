package com.alipay.mobile.mascanengine.impl;

import android.graphics.Bitmap;
import com.alipay.mobile.mascanengine.MaPictureEngineService;
import com.alipay.mobile.mascanengine.MaScanResult;
import com.alipay.p046ma.analyze.api.MaAnalyzeAPI;
import com.alipay.p046ma.analyze.helper.MaResultTypeHelper;
import com.alipay.p046ma.decode.DecodeResult;
import com.alipay.p046ma.decode.DecodeType;
import com.alipay.p046ma.decode.MaDecode;

/* JADX INFO: loaded from: classes2.dex */
public class MaPictureEngineServiceImpl extends MaPictureEngineService {
    public static final int PICTURE_RECOG_TYPE = DecodeType.ONECODE.getCodeType() | DecodeType.ALLQRCODE.getCodeType();

    @Override // com.alipay.mobile.mascanengine.MaPictureEngineService
    public void destroy() {
    }

    @Override // com.alipay.mobile.mascanengine.MaPictureEngineService
    public MaScanResult process(String str) {
        DecodeResult decodeResultDecode;
        if (str == null || (decodeResultDecode = MaAnalyzeAPI.decode(str, PICTURE_RECOG_TYPE)) == null) {
            return null;
        }
        decodeResultDecode.resultMaType = MaResultTypeHelper.getMaType(decodeResultDecode);
        return MaScanResultUtils.fromMaResult(decodeResultDecode);
    }

    @Override // com.alipay.mobile.mascanengine.MaPictureEngineService
    public MaScanResult process(Bitmap bitmap) {
        DecodeResult decodeResultCodeDecodePictureWithQr;
        if (bitmap == null || bitmap.isRecycled() || (decodeResultCodeDecodePictureWithQr = MaDecode.codeDecodePictureWithQr(bitmap, PICTURE_RECOG_TYPE)) == null) {
            return null;
        }
        decodeResultCodeDecodePictureWithQr.resultMaType = MaResultTypeHelper.getMaType(decodeResultCodeDecodePictureWithQr);
        return MaScanResultUtils.fromMaResult(decodeResultCodeDecodePictureWithQr);
    }

    @Override // com.alipay.mobile.mascanengine.MaPictureEngineService
    public MaScanResult processARCode(byte[] bArr, int i, int i2, int i3) {
        DecodeResult[] decodeResultArrDecode;
        DecodeResult decodeResult;
        if (bArr == null || i2 <= 0 || i3 <= 0 || (decodeResultArrDecode = MaAnalyzeAPI.decode(bArr, i2, i3, null, DecodeType.ARCODE)) == null || decodeResultArrDecode.length <= 0 || (decodeResult = decodeResultArrDecode[0]) == null) {
            return null;
        }
        decodeResult.resultMaType = MaResultTypeHelper.getMaType(decodeResult);
        return MaScanResultUtils.fromMaResult(decodeResultArrDecode[0]);
    }
}
