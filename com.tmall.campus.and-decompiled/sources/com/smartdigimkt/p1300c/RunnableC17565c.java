package com.smartdigimkt.p1300c;

import android.content.Context;

/* JADX INFO: renamed from: com.smartdigimkt.c.c */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17565c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f65180a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17570h f65181b;

    public RunnableC17565c(C17570h c17570h, Context context) {
        this.f65181b = c17570h;
        this.f65180a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C17583u.m76551a().m76557a(new C17564b(this));
            C17583u.m76551a().m76556a(this.f65180a);
        } catch (Throwable unused) {
        }
    }
}
