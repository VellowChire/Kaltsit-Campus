package com.byazt.p592pr;

import com.taobao.accs.utl.UtilityImpl;

/* JADX INFO: renamed from: com.byazt.pr.dt */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC9510dt {
    TYPE_2G(UtilityImpl.NET_TYPE_2G),
    TYPE_3G(UtilityImpl.NET_TYPE_3G),
    TYPE_4G(UtilityImpl.NET_TYPE_4G),
    TYPE_5G("5g"),
    TYPE_WIFI(UtilityImpl.NET_TYPE_WIFI),
    TYPE_MOBILE("mobile"),
    TYPE_UNKNOWN("unknown");


    /* JADX INFO: renamed from: y */
    public String f42535y;

    EnumC9510dt(String str) {
        this.f42535y = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f42535y;
    }
}
