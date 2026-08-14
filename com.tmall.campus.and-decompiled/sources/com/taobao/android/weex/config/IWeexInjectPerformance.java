package com.taobao.android.weex.config;

/* JADX INFO: loaded from: classes6.dex */
public interface IWeexInjectPerformance {

    public interface SpanAsyncCallback {
        void getInjectSpan(Object obj, Object obj2);
    }

    void getWeexInjectPerformanceAsync(SpanAsyncCallback spanAsyncCallback);

    void onEnd();
}
