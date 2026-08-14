package com.smartdigimkt.p1320e5;

import com.smartdigimkt.p1411t3.InterfaceRunnableC18964b;

/* JADX INFO: renamed from: com.smartdigimkt.e5.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C17805g implements InterfaceRunnableC18964b {

    /* JADX INFO: renamed from: a */
    public final Runnable f65920a;

    public C17805g(RunnableC17801c runnableC17801c) {
        this.f65920a = runnableC17801c;
    }

    @Override // com.smartdigimkt.p1411t3.InterfaceRunnableC18964b
    /* JADX INFO: renamed from: a */
    public final boolean mo76481a() {
        return false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.f65920a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
