package com.taobao.orange.sync;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseRequest<T> {
    public int code = -1;
    public int httpCode = 200;
    public String message;

    public abstract T syncRequest();

    public void setCode(int i) {
        this.code = i;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public String getCode() {
        return String.valueOf(this.code);
    }

    public String getMessage() {
        return this.message;
    }

    public int getHttpCode() {
        return this.httpCode;
    }
}
