package com.baidu.oauth.sdkbqt.auth;

import com.baidu.oauth.sdkbqt.callback.AbstractC5864a;
import com.baidu.oauth.sdkbqt.result.C5866a;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.o */
/* JADX INFO: loaded from: classes2.dex */
public class C5852o extends AbstractC5864a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5846i f21992a;

    public C5852o(C5846i c5846i) {
        this.f21992a = c5846i;
    }

    @Override // com.baidu.oauth.sdkbqt.callback.OauthCallback
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onSuccess(C5866a c5866a) {
        C5846i c5846i = this.f21992a;
        c5846i.loadUrl(c5846i.m18810d(c5866a.f22013a));
    }
}
