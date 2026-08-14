package com.baidu.oauth.sdkbqt.auth;

import com.baidu.oauth.sdkbqt.auth.C5846i;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.x */
/* JADX INFO: loaded from: classes2.dex */
public class C5861x extends C5846i.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5846i f22006a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5861x(C5846i c5846i) {
        super();
        this.f22006a = c5846i;
    }

    @Override // com.baidu.oauth.sdkbqt.auth.C5846i.a
    /* JADX INFO: renamed from: a */
    public String mo18763a(C5846i.e eVar) {
        return this.f22006a.f21955d.containsKey(eVar.m18824b().get(0)) ? "1" : "0";
    }
}
