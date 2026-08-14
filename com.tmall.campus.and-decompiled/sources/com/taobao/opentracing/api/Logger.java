package com.taobao.opentracing.api;

/* JADX INFO: loaded from: classes6.dex */
public interface Logger {
    void finishSpan(Span span);

    void releaseLog(Span span, String str);

    void startSpan(Span span);
}
