package android.taobao.windvane.util;

import android.taobao.windvane.fullspan.SpanWrapper;
import com.taobao.analysis.p1452v3.FalcoGlobalTracer;
import com.taobao.analysis.p1452v3.FalcoSpan;
import com.taobao.analysis.p1452v3.FalcoTracer;
import com.taobao.opentracing.api.SpanContext;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class FullTraceUtils {
    public static FalcoSpan makeSpanChildOf(String str, String str2, SpanWrapper spanWrapper) {
        if (spanWrapper != null) {
            return makeSpanChildOf(str, str2, spanWrapper.context());
        }
        TaoLog.m22i("FullTraceUtils", "falcoSpan=null " + CommonUtils.getStackTrace(new Exception().fillInStackTrace()));
        return null;
    }

    public static FalcoSpan makeSpanChildOf(String str, String str2, SpanContext spanContext) {
        try {
            FalcoTracer falcoTracer = FalcoGlobalTracer.get();
            if (falcoTracer == null) {
                return null;
            }
            FalcoTracer.FalcoSpanBuilder falcoSpanBuilderBuildSpan = falcoTracer.buildSpan(str, str2);
            if (spanContext != null) {
                falcoSpanBuilderBuildSpan.m87155asChildOf(spanContext);
            } else {
                TaoLog.m22i("FullTraceUtils", "spanContext=null " + CommonUtils.getStackTrace(new Exception().fillInStackTrace()));
            }
            return falcoSpanBuilderBuildSpan.startContainerSpan();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static FalcoSpan makeSpanChildOf(String str, String str2, Map<String, String> map) {
        try {
            FalcoTracer falcoTracer = FalcoGlobalTracer.get();
            if (falcoTracer == null) {
                return null;
            }
            FalcoTracer.FalcoSpanBuilder falcoSpanBuilderBuildSpan = falcoTracer.buildSpan(str, str2);
            if (map == null) {
                TaoLog.m22i("FullTraceUtils", "openTracingContextMap==null ");
            } else {
                SpanContext spanContextExtractMapToContext = falcoTracer.extractMapToContext(map);
                if (spanContextExtractMapToContext != null) {
                    falcoSpanBuilderBuildSpan.m87155asChildOf(spanContextExtractMapToContext);
                } else {
                    TaoLog.m22i("FullTraceUtils", "openTracingContextMap=" + map);
                }
            }
            return falcoSpanBuilderBuildSpan.startContainerSpan();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
