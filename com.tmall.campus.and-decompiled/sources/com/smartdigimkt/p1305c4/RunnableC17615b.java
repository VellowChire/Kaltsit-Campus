package com.smartdigimkt.p1305c4;

import android.content.Context;
import android.content.Intent;
import com.smartdigimkt.p1318e3.C17794a;

/* JADX INFO: renamed from: com.smartdigimkt.c4.b */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17615b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f65301a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17619f f65302b;

    public RunnableC17615b(C17619f c17619f, Context context) {
        this.f65302b = c17619f;
        this.f65301a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C17619f c17619f = this.f65302b;
            String str = c17619f.f65313a;
            c17619f.f65317e.get();
            this.f65302b.f65318f.get();
            this.f65302b.f65319g.get();
            if (this.f65302b.f65317e.get() && this.f65302b.f65319g.get() && this.f65302b.f65318f.get()) {
                Intent intentM76583a = C17619f.m76583a(this.f65302b, this.f65301a);
                intentM76583a.putExtra("a", 1);
                C17794a.m76777a(this.f65301a).m76779a(intentM76583a);
            }
        } catch (Throwable unused) {
        }
    }
}
