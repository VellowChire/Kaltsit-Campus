package com.hihonor.push.sdk;

import com.hihonor.push.framework.aidl.IMessageEntity;
import com.hihonor.push.framework.aidl.entity.RequestHeader;
import com.hihonor.push.sdk.common.data.ApiException;

/* JADX INFO: renamed from: com.hihonor.push.sdk.f1 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC12391f1<TResult> {

    /* JADX INFO: renamed from: a */
    public C12409n0<TResult> f52673a;

    /* JADX INFO: renamed from: b */
    public final String f52674b;

    /* JADX INFO: renamed from: c */
    public final IMessageEntity f52675c;

    /* JADX INFO: renamed from: d */
    public final C12426w f52676d;

    /* JADX INFO: renamed from: e */
    public RequestHeader f52677e;

    public AbstractC12391f1(String str, IMessageEntity iMessageEntity) {
        this.f52674b = str;
        this.f52675c = iMessageEntity;
        this.f52676d = C12426w.m56072a(str);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo56048a(ApiException apiException, Object obj);

    /* JADX INFO: renamed from: b */
    public final void m56057b(ApiException apiException, Object obj) {
        if (this.f52673a != null) {
            mo56048a(apiException, obj);
        }
    }
}
