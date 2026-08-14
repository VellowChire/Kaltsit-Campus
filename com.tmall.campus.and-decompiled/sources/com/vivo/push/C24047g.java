package com.vivo.push;

import com.vivo.push.C24045e;
import com.vivo.push.util.C24077o;

/* JADX INFO: renamed from: com.vivo.push.g */
/* JADX INFO: compiled from: PushClientManager.java */
/* JADX INFO: loaded from: classes8.dex */
final class C24047g implements IPushActionListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C24045e.a f75748a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C24045e f75749b;

    public C24047g(C24045e c24045e, C24045e.a aVar) {
        this.f75749b = c24045e;
        this.f75748a = aVar;
    }

    @Override // com.vivo.push.IPushActionListener
    public final void onStateChanged(int i) {
        if (i != 0) {
            this.f75749b.f75732k = null;
            this.f75749b.f75731j.m83598b("APP_TOKEN");
            return;
        }
        Object[] objArrM83544b = this.f75748a.m83544b();
        if (objArrM83544b == null || objArrM83544b.length == 0) {
            C24077o.m83632a("PushClientManager", "bind app result is null");
        } else {
            this.f75749b.m83516a((String) this.f75748a.m83544b()[0]);
        }
    }
}
