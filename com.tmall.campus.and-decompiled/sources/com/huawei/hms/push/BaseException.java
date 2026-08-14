package com.huawei.hms.push;

import com.huawei.hms.aaid.constant.ErrorEnum;

/* JADX INFO: loaded from: classes5.dex */
public class BaseException extends Exception {

    /* JADX INFO: renamed from: a */
    public final int f53496a;

    /* JADX INFO: renamed from: b */
    public final ErrorEnum f53497b;

    public BaseException(int i) {
        ErrorEnum errorEnumFromCode = ErrorEnum.fromCode(i);
        this.f53497b = errorEnumFromCode;
        this.f53496a = errorEnumFromCode.getExternalCode();
    }

    public int getErrorCode() {
        return this.f53496a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f53497b.getMessage();
    }
}
