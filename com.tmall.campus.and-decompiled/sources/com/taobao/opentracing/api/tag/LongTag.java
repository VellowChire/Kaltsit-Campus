package com.taobao.opentracing.api.tag;

import com.taobao.opentracing.api.Span;

/* JADX INFO: loaded from: classes6.dex */
public class LongTag extends AbstractTag<Long> {
    public LongTag(String str) {
        super(str);
    }

    public void set(Span span, Long l) {
        span.setTag(this.key, l);
    }
}
