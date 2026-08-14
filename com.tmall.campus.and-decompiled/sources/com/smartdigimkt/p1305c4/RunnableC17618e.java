package com.smartdigimkt.p1305c4;

import android.content.Context;
import android.content.Intent;
import com.smartdigimkt.p1318e3.C17794a;

/* JADX INFO: renamed from: com.smartdigimkt.c4.e */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17618e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f65309a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f65310b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17619f f65311c;

    public RunnableC17618e(C17619f c17619f, Context context, boolean z) {
        this.f65311c = c17619f;
        this.f65309a = context;
        this.f65310b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f65311c.f65317e.get()) {
            try {
                Intent intentM76583a = C17619f.m76583a(this.f65311c, this.f65309a);
                intentM76583a.putExtra("a", 4);
                intentM76583a.putExtra("d", this.f65310b ? "1" : "2");
                C17794a.m76777a(this.f65309a).m76779a(intentM76583a);
            } catch (Throwable unused) {
            }
        }
    }
}
