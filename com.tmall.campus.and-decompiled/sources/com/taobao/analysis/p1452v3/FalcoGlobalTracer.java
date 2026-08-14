package com.taobao.analysis.p1452v3;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public final class FalcoGlobalTracer {
    private static FalcoTracer sTracer;

    private FalcoGlobalTracer() {
    }

    public static void setTracerDelegate(FalcoTracer falcoTracer) {
        sTracer = falcoTracer;
    }

    public static FalcoTracer get() {
        return sTracer;
    }
}
