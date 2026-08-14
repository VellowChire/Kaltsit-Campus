package com.taobao.opentracing.impl;

import com.taobao.opentracing.api.ScopeManager;
import com.taobao.opentracing.api.Span;

/* JADX INFO: loaded from: classes6.dex */
public class OTScopeManager implements ScopeManager {
    public final ThreadLocal<OTScope> tlsScope = new ThreadLocal<>();

    public Span activeSpan() {
        OTScope oTScope = this.tlsScope.get();
        if (oTScope == null) {
            return null;
        }
        return oTScope.span();
    }
}
