package com.taobao.opentracing.impl;

import android.util.Log;
import com.taobao.opentracing.api.Logger;
import com.taobao.opentracing.api.Span;

/* JADX INFO: loaded from: classes6.dex */
public class OTLogger implements Logger {
    @Override // com.taobao.opentracing.api.Logger
    public void startSpan(Span span) {
        Log.i("falco.OpenTracing", "startSpan=" + span.toString());
    }

    @Override // com.taobao.opentracing.api.Logger
    public void releaseLog(Span span, String str) {
        Log.i("falco.OpenTracing", "span=" + span.toString() + ", log=" + str);
    }

    @Override // com.taobao.opentracing.api.Logger
    public void finishSpan(Span span) {
        Log.i("falco.OpenTracing", "finishSpan=" + span.toString());
    }
}
