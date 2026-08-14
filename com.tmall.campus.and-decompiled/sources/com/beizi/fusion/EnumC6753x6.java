package com.beizi.fusion;

import com.taobao.accs.utl.UtilityImpl;

/* JADX INFO: renamed from: com.beizi.fusion.x6 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC6753x6 {
    CONNECT_TYPE_UNKNOWN(0, "unknown"),
    CONNECT_TYPE_WIFI(1, UtilityImpl.NET_TYPE_WIFI),
    CONNECT_TYPE_2G(2, "2G"),
    CONNECT_TYPE_3G(3, "3G"),
    CONNECT_TYPE_4G(4, "4G"),
    CONNECT_TYPE_5G(5, "5G");


    /* JADX INFO: renamed from: a */
    private final int f27562a;

    /* JADX INFO: renamed from: b */
    private final String f27563b;

    EnumC6753x6(int i, String str) {
        this.f27562a = i;
        this.f27563b = str;
    }

    /* JADX INFO: renamed from: b */
    public int m25698b() {
        return this.f27562a;
    }
}
