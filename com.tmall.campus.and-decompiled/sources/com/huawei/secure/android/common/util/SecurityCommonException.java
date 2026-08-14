package com.huawei.secure.android.common.util;

/* JADX INFO: loaded from: classes5.dex */
public class SecurityCommonException extends Exception {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: v */
    private String f53944v;

    /* JADX INFO: renamed from: w */
    private String f53945w;

    public SecurityCommonException() {
    }

    public SecurityCommonException(Throwable th) {
        super(th);
    }

    public SecurityCommonException(String str, Throwable th) {
        super(str, th);
    }

    public SecurityCommonException(String str) {
        super(str);
        this.f53945w = str;
    }

    public SecurityCommonException(String str, String str2) {
        this.f53944v = str;
        this.f53945w = str2;
    }

    public String getRetCd() {
        return this.f53944v;
    }

    public String getMsgDes() {
        return this.f53945w;
    }
}
