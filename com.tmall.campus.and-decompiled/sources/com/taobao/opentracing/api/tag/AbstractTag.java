package com.taobao.opentracing.api.tag;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractTag<T> implements Tag<T> {
    public final String key;

    public AbstractTag(String str) {
        this.key = str;
    }

    @Override // com.taobao.opentracing.api.tag.Tag
    public String getKey() {
        return this.key;
    }
}
