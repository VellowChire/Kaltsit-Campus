package com.taobao.monitor.fulltrace;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.analysis.p1452v3.FalcoContainerSpan;
import com.taobao.analysis.p1452v3.FalcoGlobalTracer;
import com.taobao.analysis.p1452v3.FalcoSpan;
import com.taobao.analysis.p1452v3.FalcoTracer;
import com.taobao.opentracing.api.tag.StringTag;

/* JADX INFO: loaded from: classes6.dex */
public class SpanWrapper {
    public static final SpanWrapper DEFAULT = new SpanWrapper();
    public static boolean sNeedFullTrace;
    public FalcoSpan mFalcoSpan;
    public long startTime;

    static {
        try {
            StringTag stringTag = FalcoSpan.ERROR_CODE;
            sNeedFullTrace = true;
        } catch (Throwable unused) {
            sNeedFullTrace = false;
        }
    }

    @NonNull
    public static SpanWrapper makeRootSpan(String str, long j) {
        if (!sNeedFullTrace || TextUtils.isEmpty(str)) {
            return DEFAULT;
        }
        FalcoTracer falcoTracer = FalcoGlobalTracer.get();
        if (falcoTracer == null) {
            return DEFAULT;
        }
        FalcoTracer.FalcoSpanBuilder falcoSpanBuilderBuildSpan = falcoTracer.buildSpan(str, "Apm");
        falcoSpanBuilderBuildSpan.withStartTimestamp(j);
        FalcoContainerSpan falcoContainerSpanStartContainerSpan = falcoSpanBuilderBuildSpan.startContainerSpan();
        SpanWrapper spanWrapper = new SpanWrapper();
        spanWrapper.setFalcoSpan(falcoContainerSpanStartContainerSpan);
        return spanWrapper;
    }

    @NonNull
    public SpanWrapper makeChild(String str) {
        return makeChild(str, System.currentTimeMillis());
    }

    @NonNull
    public SpanWrapper makeChild(String str, long j) {
        if (!sNeedFullTrace || this.mFalcoSpan == null || TextUtils.isEmpty(str)) {
            return DEFAULT;
        }
        FalcoTracer falcoTracer = FalcoGlobalTracer.get();
        if (falcoTracer == null) {
            return DEFAULT;
        }
        FalcoTracer.FalcoSpanBuilder falcoSpanBuilderBuildSpan = falcoTracer.buildSpan(str, "Apm");
        falcoSpanBuilderBuildSpan.withStartTimestamp(j);
        falcoSpanBuilderBuildSpan.asChildOf(this.mFalcoSpan);
        FalcoContainerSpan falcoContainerSpanStartContainerSpan = falcoSpanBuilderBuildSpan.startContainerSpan();
        SpanWrapper spanWrapper = new SpanWrapper();
        spanWrapper.setFalcoSpan(falcoContainerSpanStartContainerSpan);
        spanWrapper.startTime = j;
        return spanWrapper;
    }

    public final void setFalcoSpan(FalcoSpan falcoSpan) {
        this.mFalcoSpan = falcoSpan;
    }

    public SpanWrapper finish(long j) {
        FalcoSpan falcoSpan;
        if (sNeedFullTrace && (falcoSpan = this.mFalcoSpan) != null) {
            falcoSpan.finish(j);
        }
        return this;
    }

    public long getStartTime() {
        return this.startTime;
    }
}
