package com.taobao.analysis.p1452v3;

import com.taobao.opentracing.impl.Reference;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class AbilitySpanImpl extends FalcoSpanImpl implements FalcoAbilitySpan {
    public AbilitySpanImpl(Tracer tracer, String str, String str2, long j, Map<String, Object> map, List<Reference> list) {
        this(tracer, str, str2, j, map, list, "Ability");
    }

    public AbilitySpanImpl(Tracer tracer, String str, String str2, long j, Map<String, Object> map, List<Reference> list, String str3) {
        super(tracer, str, str2, j, map, list, str3);
    }

    @Override // com.taobao.analysis.p1452v3.FalcoAbilitySpan
    public void preProcessStart(Long l) {
        standardStage("preProcess").start(l);
    }
}
