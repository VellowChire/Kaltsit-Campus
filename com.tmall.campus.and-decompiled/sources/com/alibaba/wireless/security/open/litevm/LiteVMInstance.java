package com.alibaba.wireless.security.open.litevm;

/* JADX INFO: loaded from: classes2.dex */
public class LiteVMInstance {

    /* JADX INFO: renamed from: a */
    private Object f4581a;

    /* JADX INFO: renamed from: b */
    private String f4582b;

    /* JADX INFO: renamed from: c */
    private String f4583c;

    public LiteVMInstance(Object obj, String str, String str2) {
        this.f4582b = str;
        this.f4583c = str2;
        this.f4581a = obj;
    }

    public String getAuthCode() {
        return this.f4582b;
    }

    public String getBizId() {
        return this.f4583c;
    }

    public Object getImpl() {
        return this.f4581a;
    }
}
