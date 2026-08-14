package com.alipay.p046ma.analyze.helper;

import android.net.Uri;
import android.text.TextUtils;
import com.alipay.p046ma.common.result.ResultMaType;
import com.alipay.p046ma.decode.DecodeResult;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes2.dex */
public class MaResultTypeHelper {
    private static final String ANTI_FAKE_URI_HOST = "s.tb.cn";

    private static boolean isMedicineCode(String str) {
        return !TextUtils.isEmpty(str) && ((str.startsWith("8") && str.length() == 20) || ((str.startsWith("10") || str.startsWith(AgooConstants.ACK_BODY_NULL)) && str.length() == 16));
    }

    private static boolean isTBAntiFakeCode(String str) {
        Uri uri;
        return (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null || TextUtils.isEmpty(uri.getHost()) || !TextUtils.equals(ANTI_FAKE_URI_HOST, uri.getHost().toLowerCase())) ? false : true;
    }

    public static ResultMaType getMaType(DecodeResult decodeResult) {
        int i = decodeResult.type;
        if (i == 0) {
            return ResultMaType.PRODUCT;
        }
        if (i == 1) {
            if (isTBAntiFakeCode(decodeResult.strCode)) {
                return ResultMaType.TB_ANTI_FAKE;
            }
            return ResultMaType.f4829QR;
        }
        if (i == 2) {
            if (isMedicineCode(decodeResult.strCode)) {
                return ResultMaType.MEDICINE;
            }
            return ResultMaType.EXPRESS;
        }
        if (i == 1024) {
            return ResultMaType.f4828DM;
        }
        if (i == 2048) {
            return ResultMaType.PDF417;
        }
        if (i == 65536 && isARCode(i, decodeResult.subType)) {
            return ResultMaType.ARCODE;
        }
        return null;
    }

    public static boolean isARCode(int i, int i2) {
        ResultMaType resultMaType = ResultMaType.ARCODE;
        return i == resultMaType.getType() && i2 == resultMaType.getDiscernType();
    }
}
