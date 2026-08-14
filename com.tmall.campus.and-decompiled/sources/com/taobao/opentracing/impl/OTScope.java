package com.taobao.opentracing.impl;

import com.taobao.opentracing.api.Span;
import java.io.Closeable;

/* JADX INFO: loaded from: classes6.dex */
public class OTScope implements Closeable {
    public final OTScopeManager scopeManager;
    public final OTScope toRestore;
    public final Span wrapped;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.scopeManager.tlsScope.get() != this) {
            return;
        }
        this.scopeManager.tlsScope.set(this.toRestore);
    }

    public Span span() {
        return this.wrapped;
    }
}
