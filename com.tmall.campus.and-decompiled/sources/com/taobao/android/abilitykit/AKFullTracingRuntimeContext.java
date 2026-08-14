package com.taobao.android.abilitykit;

import com.taobao.analysis.p1452v3.FalcoSpan;
import com.taobao.analysis.p1452v3.FalcoStage;

/* JADX INFO: loaded from: classes6.dex */
public class AKFullTracingRuntimeContext extends AKUIAbilityRuntimeContext {
    private FalcoSpan span;
    private FalcoStage spanStage;

    public void setSpanStage(FalcoStage falcoStage) {
        this.spanStage = falcoStage;
    }

    public FalcoStage getSpanStage() {
        return this.spanStage;
    }

    public FalcoSpan getSpan() {
        return this.span;
    }

    public void setSpan(FalcoSpan falcoSpan) {
        this.span = falcoSpan;
    }
}
