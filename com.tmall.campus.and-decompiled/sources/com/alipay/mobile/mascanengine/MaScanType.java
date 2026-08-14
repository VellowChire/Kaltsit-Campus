package com.alipay.mobile.mascanengine;

import com.alipay.p046ma.common.result.ResultMaType;

/* JADX INFO: loaded from: classes2.dex */
public enum MaScanType {
    PRODUCT,
    MEDICINE,
    EXPRESS,
    QR,
    TB_ANTI_FAKE,
    ARCODE,
    DM,
    PDF417;

    public static MaScanType getType(ResultMaType resultMaType) {
        return valueOf(resultMaType.toString());
    }
}
