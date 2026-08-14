package com.byazt.p581pe;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.byazt.aze.C7142vf;
import com.byazt.dmn.C7538w;
import com.byazt.ndv.C9130t;
import com.byazt.ndv.C9131vf;
import com.byazt.ohi.RunnableC9294dt;
import com.byazt.p258ah.C6978i;
import com.byazt.p348ek.C7640mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p780xx.C10856vf;
import com.byazt.xaa.C10642vf;
import com.byazt.xaa.InterfaceC10641a;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.pe.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TypedValues.PositionType.TYPE_PERCENT_Y, 120})
public final class C9450mj {

    /* JADX INFO: renamed from: a */
    public static boolean f42124a = false;

    /* JADX INFO: renamed from: dt */
    public static boolean f42125dt = false;

    /* JADX INFO: renamed from: t */
    public static boolean f42126t = false;

    /* JADX INFO: renamed from: vf */
    public static boolean f42127vf;

    /* JADX INFO: renamed from: vf */
    public static synchronized void m45109vf(@NonNull Context context, @NonNull InterfaceC9449i interfaceC9449i, boolean z, boolean z2) {
        m45110vf(context, interfaceC9449i, z, false, z2);
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized void m45110vf(@NonNull Context context, @NonNull InterfaceC9449i interfaceC9449i, boolean z, boolean z2, boolean z3) {
        m45111vf(context, interfaceC9449i, z, z, z2, z3);
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized void m45111vf(@NonNull final Context context, @NonNull InterfaceC9449i interfaceC9449i, boolean z, boolean z2, boolean z3, final boolean z4) {
        try {
            if (f42127vf) {
                return;
            }
            if (context == null) {
                throw new IllegalArgumentException("context must be not null.");
            }
            if (interfaceC9449i == null) {
                throw new IllegalArgumentException("params must be not null.");
            }
            if (!(context instanceof Application)) {
                context = context.getApplicationContext();
            }
            if (C7142vf.m29208t(context)) {
                return;
            }
            C9454y.m45126vf(context, interfaceC9449i);
            C6978i.m26733vf(context);
            if (z || z2) {
                C9131vf c9131vfM42893vf = C9131vf.m42893vf();
                if (z) {
                    c9131vfM42893vf.m42896vf(new C9130t(context));
                }
                f42124a = true;
            }
            f42125dt = z3;
            f42127vf = true;
            f42126t = z4;
            C7640mj.m33107a().post(new Runnable() { // from class: com.byazt.pe.mj.1
                @Override // java.lang.Runnable
                public void run() {
                    C10856vf.m53007vf().m53008vf(context);
                    RunnableC9294dt.m43914vf(context);
                    if (z4) {
                        C7538w.m32217vf(context).m32218vf();
                    }
                }
            });
        } catch (Throwable th) {
            throw th;
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: vf */
    public static void m45114vf(String str) {
        if (C9454y.m45122i().m33092vf()) {
            C9131vf.m42894vf(str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m45112vf(InterfaceC9453w interfaceC9453w) {
        C9454y.m45118a().m45105vf(interfaceC9453w);
    }

    /* JADX INFO: renamed from: vf */
    public static void m45115vf(Map<? extends String, ? extends String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        C9454y.m45118a().m45106vf(map);
    }

    /* JADX INFO: renamed from: vf */
    public static void m45113vf(final InterfaceC10641a interfaceC10641a) {
        C7640mj.m33107a().post(new Runnable() { // from class: com.byazt.pe.mj.2
            @Override // java.lang.Runnable
            public void run() {
                C10642vf.m51900vf(interfaceC10641a);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m45108vf() {
        C9131vf.m42889a();
    }
}
