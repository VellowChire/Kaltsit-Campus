package com.didi.drouter.proxy;

import android.content.Context;
import com.didi.drouter.store.IRouterProxy;
import com.tmall.campus.user.intercepter.StudentAuthInterceptor;

/* JADX INFO: loaded from: classes4.dex */
public class com_tmall_campus_user_intercepter_StudentAuthInterceptor implements IRouterProxy {
    @Override // com.didi.drouter.store.IRouterProxy
    public Object newInstance(Context context) {
        return new StudentAuthInterceptor();
    }
}
