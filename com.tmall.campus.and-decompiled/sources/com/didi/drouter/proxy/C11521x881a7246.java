package com.didi.drouter.proxy;

import android.content.Context;
import com.didi.drouter.store.IRouterProxy;
import com.tmall.campus.assistant.session.interceptor.AISessionInterceptor;

/* JADX INFO: renamed from: com.didi.drouter.proxy.com_tmall_campus_assistant_session_interceptor_AISessionInterceptor */
/* JADX INFO: loaded from: classes4.dex */
public class C11521x881a7246 implements IRouterProxy {
    @Override // com.didi.drouter.store.IRouterProxy
    public Object newInstance(Context context) {
        return new AISessionInterceptor();
    }
}
