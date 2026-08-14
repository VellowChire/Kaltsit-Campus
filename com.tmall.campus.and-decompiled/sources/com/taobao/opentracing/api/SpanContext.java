package com.taobao.opentracing.api;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface SpanContext {
    Iterable<Map.Entry<String, String>> baggageItems();

    String toSpanId();

    String toTraceId();
}
