package com.taobao.analysis.p1452v3;

import com.taobao.falco.FalcoLoadActionSpan;
import com.taobao.falco.FalcoTouchActionSpan;
import com.taobao.falco.FalcoViewNavigator;
import com.taobao.opentracing.api.Span;
import com.taobao.opentracing.api.SpanContext;
import com.taobao.opentracing.api.Tracer$SpanBuilder;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface FalcoTracer {

    public interface FalcoSpanBuilder extends Tracer$SpanBuilder {
        FalcoSpanBuilder asChildOf(Span span);

        /* JADX INFO: renamed from: asChildOf, reason: merged with bridge method [inline-methods] */
        FalcoSpanBuilder m87155asChildOf(SpanContext spanContext);

        FalcoSpan start();

        FalcoSpan start(String str);

        FalcoAbilitySpan startAbilitySpan();

        FalcoBusinessSpan startBusinessSpan();

        FalcoContainerSpan startContainerSpan();

        FalcoLoadActionSpan startLoadActionSpan();

        FalcoNetworkAbilitySpan startNetworkAbilitySpan();

        FalcoTouchActionSpan startTouchActionSpan();

        FalcoSpanBuilder withStartTimestamp(long j);
    }

    FalcoSpanBuilder buildSpan(String str, String str2);

    SpanContext extractMapToContext(Map<String, String> map);

    void getLoadActionRootSpanAsync(FalcoLoadActionSpan.SpanCallback spanCallback);

    FalcoLoadActionSpan getRecentLoadActionRootSpan();

    FalcoTouchActionSpan getRecentTouchActionSpan();

    void getTouchActionSpanAsync(FalcoTouchActionSpan.SpanCallback spanCallback);

    FalcoViewNavigator getViewNavigator();

    Map<String, String> injectContextToMap(SpanContext spanContext);

    FalcoMetrics metrics();
}
