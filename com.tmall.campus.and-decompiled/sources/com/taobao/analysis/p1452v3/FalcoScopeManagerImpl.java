package com.taobao.analysis.p1452v3;

import com.taobao.opentracing.impl.OTScopeManager;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoScopeManagerImpl extends OTScopeManager implements FalcoScopeManager {
    @Override // com.taobao.opentracing.impl.OTScopeManager, com.taobao.analysis.p1452v3.FalcoScopeManager
    public FalcoSpan activeSpan() {
        return (FalcoSpan) super.activeSpan();
    }
}
