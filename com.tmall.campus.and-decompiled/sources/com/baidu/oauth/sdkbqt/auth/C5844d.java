package com.baidu.oauth.sdkbqt.auth;

import com.baidu.oauth.sdkbqt.auth.AsyncTaskC5842b;
import com.baidu.oauth.sdkbqt.callback.AbstractC5864a;
import com.baidu.oauth.sdkbqt.result.C5866a;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5844d implements AsyncTaskC5842b.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC5864a f21952a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5843c f21953b;

    public C5844d(C5843c c5843c, AbstractC5864a abstractC5864a) {
        this.f21953b = c5843c;
        this.f21952a = abstractC5864a;
    }

    @Override // com.baidu.oauth.sdkbqt.auth.AsyncTaskC5842b.a
    /* JADX INFO: renamed from: a */
    public void mo18767a(long j) {
        C5866a c5866a = new C5866a();
        c5866a.f22013a = new C5845h().m18770a(Long.valueOf(j));
        c5866a.setResultCode(0);
        this.f21952a.onSuccess(c5866a);
    }
}
