package com.smartdigimkt.p1440y2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.smartdigimkt.p1318e3.C17795b;
import com.smartdigimkt.p1435x3.C19202e;

/* JADX INFO: renamed from: com.smartdigimkt.y2.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C19228f extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19229g f70851a;

    public C19228f(C19229g c19229g) {
        this.f70851a = c19229g;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C19229g c19229g = this.f70851a;
        RunnableC19227e runnableC19227e = new RunnableC19227e(context);
        c19229g.getClass();
        C19202e.m78157a().m78163a(runnableC19227e, 0L, 7);
        try {
            C17795b c17795bM78226e = this.f70851a.m78226e();
            if (c17795bM78226e != null) {
                c17795bM78226e.resetSSID();
            }
        } catch (Throwable unused) {
        }
    }
}
