package com.byazt.ohi;

import android.content.Context;
import com.byazt.aze.C7133g;
import com.byazt.p348ek.C7640mj;
import com.byazt.p348ek.C7641t;
import com.byazt.p581pe.C9454y;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ohi.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 906, 71})
public final class RunnableC9294dt implements Runnable {

    /* JADX INFO: renamed from: vf */
    public Context f41232vf;

    private RunnableC9294dt(Context context) {
        this.f41232vf = context;
    }

    /* JADX INFO: renamed from: vf */
    public static void m43915vf(Context context, int i) {
        try {
            if (!C9454y.m45125vf().m33116dt().equals(context.getPackageName())) {
                return;
            }
        } catch (Exception unused) {
        }
        C7640mj.m33107a().postDelayed(new RunnableC9294dt(context), i);
    }

    /* JADX INFO: renamed from: vf */
    public static void m43914vf(Context context) {
        m43915vf(context, 0);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            new C7641t(this.f41232vf).m33113vf(C7133g.m29147a(this.f41232vf));
        } finally {
            try {
            } finally {
            }
        }
    }
}
