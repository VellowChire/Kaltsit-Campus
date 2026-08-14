package com.taobao.zcache;

/* JADX INFO: loaded from: classes7.dex */
public enum RequestType {
    Normal(0),
    UniApp(1),
    Weex(2),
    Web(3);

    public final int value;

    RequestType(int i) {
        this.value = i;
    }
}
