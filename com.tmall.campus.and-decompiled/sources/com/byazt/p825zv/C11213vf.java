package com.byazt.p825zv;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import com.byazt.p479kg.InterfaceC8608w;
import com.byazt.p536na.C9080dt;
import com.byazt.p600qa.C9549fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p742wi.C10451g;
import java.util.HashSet;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.zv.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1139, 16})
public class C11213vf implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public static C10451g f51397a = null;

    /* JADX INFO: renamed from: dt */
    public static String f51398dt = null;

    /* JADX INFO: renamed from: g */
    public static final HashSet<Integer> f51399g = new HashSet<>(8);

    /* JADX INFO: renamed from: i */
    public static long f51400i = 0;

    /* JADX INFO: renamed from: mj */
    public static int f51401mj = -1;

    /* JADX INFO: renamed from: t */
    public static long f51402t;

    /* JADX INFO: renamed from: vf */
    public static int f51403vf;

    /* JADX INFO: renamed from: w */
    public static String f51404w;

    /* JADX INFO: renamed from: y */
    public final InterfaceC8608w f51405y;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public C11213vf(InterfaceC8608w interfaceC8608w) {
        this.f51405y = interfaceC8608w;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        C10451g c10451gM55039vf = m55039vf(activity.getClass().getName(), "", System.currentTimeMillis(), f51398dt);
        f51397a = c10451gM55039vf;
        c10451gM55039vf.f47546tn = !f51399g.remove(Integer.valueOf(activity.hashCode())) ? 1 : 0;
        if (activity.isChild()) {
            return;
        }
        try {
            f51401mj = activity.getWindow().getDecorView().hashCode();
        } catch (Exception e) {
            C9549fo.m45783a(e);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        C10451g c10451g = f51397a;
        if (c10451g != null) {
            f51398dt = c10451g.f47540h;
            long jCurrentTimeMillis = System.currentTimeMillis();
            f51402t = jCurrentTimeMillis;
            m55038vf(f51397a, jCurrentTimeMillis);
            f51397a = null;
            if (activity.isChild()) {
                return;
            }
            f51401mj = -1;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C10451g m55039vf(String str, String str2, long j, String str3) {
        C10451g c10451g = new C10451g();
        if (!TextUtils.isEmpty(str2)) {
            c10451g.f47540h = str + SymbolExpUtil.SYMBOL_COLON + str2;
        } else {
            c10451g.f47540h = str;
        }
        c10451g.f47563a = j;
        c10451g.f47543l = -1L;
        if (str3 == null) {
            str3 = "";
        }
        c10451g.f47542ju = str3;
        C9080dt.m42573vf(c10451g);
        return c10451g;
    }

    /* JADX INFO: renamed from: vf */
    public static C10451g m55038vf(C10451g c10451g, long j) {
        C10451g c10451g2 = (C10451g) c10451g.clone();
        c10451g2.f47563a = j;
        long j2 = j - c10451g.f47563a;
        if (j2 >= 0) {
            c10451g2.f47543l = j2;
        } else {
            C9549fo.m45783a((Throwable) null);
        }
        C9080dt.m42573vf(c10451g2);
        return c10451g2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        f51403vf++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (f51398dt != null) {
            int i = f51403vf - 1;
            f51403vf = i;
            if (i <= 0) {
                f51398dt = null;
                f51404w = null;
                f51400i = 0L;
                f51402t = 0L;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        f51399g.remove(Integer.valueOf(activity.hashCode()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        f51399g.add(Integer.valueOf(activity.hashCode()));
    }
}
