package com.vivo.push;

/* JADX INFO: renamed from: com.vivo.push.i */
/* JADX INFO: compiled from: PushClientManager.java */
/* JADX INFO: loaded from: classes8.dex */
final class C24049i implements IPushActionListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C24045e f75753a;

    public C24049i(C24045e c24045e) {
        this.f75753a = c24045e;
    }

    @Override // com.vivo.push.IPushActionListener
    public final void onStateChanged(int i) {
        if (i == 0) {
            this.f75753a.f75732k = "";
            this.f75753a.f75731j.m83595a("APP_TOKEN", "");
            this.f75753a.m83510m();
            this.f75753a.f75731j.m83598b("APP_TAGS");
            return;
        }
        this.f75753a.f75732k = null;
        this.f75753a.f75731j.m83598b("APP_TOKEN");
    }
}
