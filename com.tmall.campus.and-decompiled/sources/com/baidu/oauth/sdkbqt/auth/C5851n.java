package com.baidu.oauth.sdkbqt.auth;

import com.baidu.oauth.sdkbqt.callback.AbstractC5864a;
import com.baidu.oauth.sdkbqt.p233a.C5832d;
import com.baidu.oauth.sdkbqt.result.C5866a;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.n */
/* JADX INFO: loaded from: classes2.dex */
public class C5851n extends AbstractC5864a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Map f21989a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f21990b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5846i f21991c;

    public C5851n(C5846i c5846i, Map map, String str) {
        this.f21991c = c5846i;
        this.f21989a = map;
        this.f21990b = str;
    }

    @Override // com.baidu.oauth.sdkbqt.callback.OauthCallback
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onSuccess(C5866a c5866a) {
        C5832d.m18729a(C5846i.f21954b, "generate sso_hash success, which is " + c5866a.f22013a);
        this.f21989a.put("oauth_sso_hash", c5866a.f22013a);
        this.f21991c.loadUrl(this.f21990b + C5846i.m18774a((Map<String, String>) this.f21989a, true));
    }
}
