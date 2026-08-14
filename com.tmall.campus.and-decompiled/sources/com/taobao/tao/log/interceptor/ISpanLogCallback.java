package com.taobao.tao.log.interceptor;

import com.taobao.opentracing.api.Span;

/* JADX INFO: loaded from: classes6.dex */
public interface ISpanLogCallback {
    void onSpanFinish(Span span);
}
