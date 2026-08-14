package com.smartdigimkt.p1372n2;

import android.view.View;

/* JADX INFO: renamed from: com.smartdigimkt.n2.s */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18337s implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18338t f67963a;

    public RunnableC18337s(C18338t c18338t) {
        this.f67963a = c18338t;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f67963a.f67972i;
        if (view != null) {
            view.setVisibility(0);
        }
    }
}
