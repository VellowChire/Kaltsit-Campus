package com.taobao.rxm.request;

import com.taobao.rxm.request.RequestContext;

/* JADX INFO: loaded from: classes6.dex */
public interface RequestCancelListener<CONTEXT extends RequestContext> {
    void onCancel(CONTEXT context);
}
