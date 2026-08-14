package com.smartdigimkt.p1309d1;

/* JADX INFO: renamed from: com.smartdigimkt.d1.h */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17648h implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogC17649i f65447a;

    public RunnableC17648h(DialogC17649i dialogC17649i) {
        this.f65447a = dialogC17649i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f65447a.dismiss();
        } catch (Throwable unused) {
        }
    }
}
