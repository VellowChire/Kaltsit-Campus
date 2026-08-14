package com.kwad.sdk;

import com.taobao.android.tbabilitykit.TAKAbilityErrorCode;

/* JADX INFO: renamed from: com.kwad.sdk.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C15331e {
    public static final C15331e aFN = new C15331e(10000, "其他异常");
    public static final C15331e aFO = new C15331e(10001, "初始化参数异常");
    public static final C15331e aFP = new C15331e(TAKAbilityErrorCode.ABILITY_ERROR_CODE_MTOP_ERROR, "SDK未调用init方法");
    public int code;
    public String msg;

    public C15331e(int i, String str) {
        this.code = i;
        this.msg = str;
    }
}
