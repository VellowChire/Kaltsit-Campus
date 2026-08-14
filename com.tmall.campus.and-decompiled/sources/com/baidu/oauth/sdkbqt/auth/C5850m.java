package com.baidu.oauth.sdkbqt.auth;

import com.baidu.oauth.sdkbqt.auth.C5846i;
import com.baidu.oauth.sdkbqt.p233a.C5832d;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.m */
/* JADX INFO: loaded from: classes2.dex */
public class C5850m extends C5846i.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5846i f21988a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5850m(C5846i c5846i) {
        super();
        this.f21988a = c5846i;
    }

    @Override // com.baidu.oauth.sdkbqt.auth.C5846i.a
    /* JADX INFO: renamed from: a */
    public String mo18763a(C5846i.e eVar) {
        C5832d.m18729a(C5846i.f21954b, "user has clicked Authorized login");
        if (this.f21988a.f21969t == null) {
            return null;
        }
        this.f21988a.f21969t.f21976a.mo18821a(eVar.m18824b().get(0));
        return null;
    }
}
