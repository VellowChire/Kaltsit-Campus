package com.taobao.opentracing.api;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface Span {
    SpanContext context();

    void finish();

    void finish(long j);

    Span log(String str);

    Span setOperationName(String str);

    Span setTag(String str, Number number);

    Span setTag(String str, String str2);

    long startTime();

    Map<String, ?> tags();
}
