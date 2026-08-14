package com.taobao.opentracing.api.tag;

import com.taobao.opentracing.api.Span;

/* JADX INFO: loaded from: classes6.dex */
public class StringTag extends AbstractTag<String> {
    public StringTag(String str) {
        super(str);
    }

    public void set(Span span, String str) {
        span.setTag(this.key, str);
    }
}
