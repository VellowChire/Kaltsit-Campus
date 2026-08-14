package com.p1274qq.p1275e.comm.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum LoginType {
    Unknow(0),
    WeiXin(1),
    QQ(2);


    /* JADX INFO: renamed from: a */
    private int f64797a;

    LoginType(int i) {
        this.f64797a = i;
        ordinal();
    }

    public int getValue() {
        return this.f64797a;
    }
}
