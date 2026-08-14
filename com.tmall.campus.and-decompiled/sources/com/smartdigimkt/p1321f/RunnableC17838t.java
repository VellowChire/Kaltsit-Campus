package com.smartdigimkt.p1321f;

import android.widget.Toast;

/* JADX INFO: renamed from: com.smartdigimkt.f.t */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17838t implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f65981a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17839u f65982b;

    public RunnableC17838t(C17839u c17839u, String str) {
        this.f65982b = c17839u;
        this.f65981a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Toast.makeText(this.f65982b.f65984a, this.f65981a, 0).show();
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
