package com.baidu.oauth.sdkbqt.auth;

import com.baidu.oauth.sdkbqt.callback.AbstractC5864a;
import com.baidu.oauth.sdkbqt.result.C5866a;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.l */
/* JADX INFO: loaded from: classes2.dex */
public class C5849l extends AbstractC5864a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5848k f21987a;

    public C5849l(C5848k c5848k) {
        this.f21987a = c5848k;
    }

    @Override // com.baidu.oauth.sdkbqt.callback.OauthCallback
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onSuccess(C5866a c5866a) {
        this.f21987a.f21986a.loadUrl(this.f21987a.f21986a.m18810d(c5866a.f22013a));
    }
}
