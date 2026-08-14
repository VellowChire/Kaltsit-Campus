package com.taobao.opentracing.impl.propagation;

import com.taobao.opentracing.impl.OTSpanContext;

/* JADX INFO: loaded from: classes6.dex */
public interface Codec<T> {
    OTSpanContext extract(T t);

    void inject(OTSpanContext oTSpanContext, T t);
}
