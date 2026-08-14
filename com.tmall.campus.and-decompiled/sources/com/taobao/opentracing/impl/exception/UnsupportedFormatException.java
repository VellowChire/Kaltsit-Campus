package com.taobao.opentracing.impl.exception;

import com.taobao.opentracing.api.propagation.Format;

/* JADX INFO: loaded from: classes6.dex */
public class UnsupportedFormatException extends RuntimeException {
    public UnsupportedFormatException(Format<?> format) {
        super(format.toString());
    }
}
