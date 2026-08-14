package com.smartdigimkt.p1441y3;

import android.content.Context;
import com.smartdigimkt.p1305c4.C17619f;
import com.smartdigimkt.p1305c4.RunnableC17618e;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;

/* JADX INFO: renamed from: com.smartdigimkt.y3.a */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19231a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f70900a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19232b f70901b;

    public RunnableC19231a(C19232b c19232b, Context context) {
        this.f70901b = c19232b;
        this.f70900a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C19233c c19233c = this.f70901b.f70902a;
        if (c19233c.f70908e != 0 || c19233c.f70910g) {
            return;
        }
        c19233c.f70909f = true;
        C17619f c17619fM76584a = C17619f.m76584a();
        Context context = this.f70900a;
        c17619fM76584a.getClass();
        C19202e.m78157a().m78165c(new RunnableC17618e(c17619fM76584a, context, false));
        C19229g.m78213f().f70877l = false;
    }
}
