package com.taobao.analysis.p1452v3;

import com.taobao.opentracing.impl.Reference;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class BusinessSpanImpl extends FalcoSpanImpl implements FalcoBusinessSpan {
    public static String PRE_PROCESS = "preProcess";

    public BusinessSpanImpl(Tracer tracer, String str, String str2, long j, Map<String, Object> map, List<Reference> list) {
        super(tracer, str, str2, j, map, list, "Business");
    }

    @Override // com.taobao.analysis.p1452v3.FalcoBusinessSpan
    public void preProcessStart(Long l) {
        standardStage(PRE_PROCESS).start(l);
    }
}
