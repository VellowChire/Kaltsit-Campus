package com.alipay.sdk.p048m.p083r;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.alipay.sdk.m.r.a */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC3766a {
    None("none"),
    WapPay("js://wappay"),
    Update("js://update"),
    OpenWeb("loc:openweb"),
    SetResult("loc:setResult"),
    Exit("loc:exit");


    /* JADX INFO: renamed from: a */
    public String f5491a;

    EnumC3766a(String str) {
        this.f5491a = str;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC3766a m2853a(String str) {
        if (TextUtils.isEmpty(str)) {
            return None;
        }
        EnumC3766a enumC3766a = None;
        for (EnumC3766a enumC3766a2 : values()) {
            if (str.startsWith(enumC3766a2.f5491a)) {
                return enumC3766a2;
            }
        }
        return enumC3766a;
    }
}
