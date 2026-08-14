package com.taobao.zcache;

import androidx.annotation.Keep;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
@Keep
public class Error implements Serializable {
    private final int code;
    private final String message;

    public Error(int i, String str) {
        this.code = i;
        this.message = str;
    }

    public int getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }
}
