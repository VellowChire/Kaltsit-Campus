package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.internal.C5770cp;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.ce */
/* JADX INFO: loaded from: classes2.dex */
class C5753ce implements C5770cp.a {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C5750cb f21412a;

    public C5753ce(C5750cb c5750cb) {
        this.f21412a = c5750cb;
    }

    @Override // com.baidu.mobads.sdk.internal.C5770cp.a
    /* JADX INFO: renamed from: a */
    public void mo18383a(String str) {
        try {
            this.f21412a.m18376b();
            this.f21412a.m18375a(str);
        } catch (Throwable th) {
            C5743bv.m18291a().m18296a(th);
        }
    }
}
