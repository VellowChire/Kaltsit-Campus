package com.smartdigimkt.p1305c4;

import android.content.Context;
import com.smartdigimkt.p1318e3.C17795b;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;

/* JADX INFO: renamed from: com.smartdigimkt.c4.a */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17614a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f65299a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17619f f65300b;

    public RunnableC17614a(C17619f c17619f, Context context) {
        this.f65300b = c17619f;
        this.f65299a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C17795b c17795bM78226e = C19229g.m78213f().m78226e();
            if (c17795bM78226e != null) {
                this.f65300b.f65317e.set(c17795bM78226e.initPlugin(this.f65299a));
                C17619f c17619f = this.f65300b;
                Context context = this.f65299a;
                c17619f.getClass();
                C19202e.m78157a().m78165c(new RunnableC17615b(c17619f, context));
            }
        } catch (Throwable unused) {
        }
    }
}
