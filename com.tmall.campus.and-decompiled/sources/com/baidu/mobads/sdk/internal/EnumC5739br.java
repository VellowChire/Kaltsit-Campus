package com.baidu.mobads.sdk.internal;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.br */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC5739br {
    INTERFACE_USE_PROBLEM(1010001, "接口使用问题"),
    SHOW_STANDARD_UNFIT(3040001, "容器大小不达标");


    /* JADX INFO: renamed from: c */
    public static final String f21320c = "msg";

    /* JADX INFO: renamed from: d */
    private int f21322d;

    /* JADX INFO: renamed from: e */
    private String f21323e;

    EnumC5739br(int i, String str) {
        this.f21322d = i;
        this.f21323e = str;
    }

    /* JADX INFO: renamed from: b */
    public int m18258b() {
        return this.f21322d;
    }

    /* JADX INFO: renamed from: c */
    public String m18259c() {
        return this.f21323e;
    }
}
