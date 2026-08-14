package com.kwad.sdk.p1162m;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.p1162m.p1163a.C15439a;
import com.kwad.sdk.p1162m.p1164b.p1165a.C15443a;
import com.kwad.sdk.utils.C15554ai;
import com.kwad.sdk.utils.C15629q;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.m.b */
/* JADX INFO: loaded from: classes5.dex */
public class C15441b {
    public static final String TAG = "Ranger_" + C15441b.class.getSimpleName();
    private List<C15439a> bmI;

    /* JADX INFO: renamed from: com.kwad.sdk.m.b$a */
    public static class a {
        private static final C15441b bmM = new C15441b();
    }

    /* JADX INFO: renamed from: TD */
    public static C15441b m70245TD() {
        return a.bmM;
    }

    /* JADX INFO: renamed from: b */
    public final void m70267b(C15449d c15449d) {
        List<C15439a> list = c15449d.bmI;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.bmI = list;
    }

    public final void start() {
        m70246TE();
        List<C15439a> list = this.bmI;
        if (list == null) {
            C14994c.m68256w(TAG, "aggregationCheckConfigList is null");
            return;
        }
        for (C15439a c15439a : list) {
            try {
                if (m70244T(c15439a.bna)) {
                    m70255fD(c15439a.bmZ);
                }
            } catch (Exception e) {
                C14994c.m68256w(TAG, Log.getStackTraceString(e));
            }
            try {
                if (c15439a.bnb != null) {
                    m70249a(c15439a);
                }
            } catch (Exception e2) {
                C14994c.m68256w(TAG, Log.getStackTraceString(e2));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m70249a(C15439a c15439a) {
        String strM70287a = C15448c.m70278TI().m70287a(c15439a.bnb);
        if (TextUtils.isEmpty(strM70287a)) {
            return;
        }
        m70243E(c15439a.bmZ, strM70287a);
    }

    /* JADX INFO: renamed from: T */
    private boolean m70244T(List<String> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator<String> it = list.iterator();
        boolean z = true;
        while (it.hasNext()) {
            boolean zM70264hv = false;
            for (String str : m70265hw(it.next())) {
                zM70264hv = m70264hv(str);
                int i = zM70264hv ? 0 : i + 1;
            }
            z &= zM70264hv;
        }
        return z;
    }

    /* JADX INFO: renamed from: hv */
    private static boolean m70264hv(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: hw */
    private static String[] m70265hw(String str) {
        if (str.contains("_")) {
            return str.split("_");
        }
        return new String[]{str};
    }

    /* JADX INFO: renamed from: hx */
    public final void m70269hx(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        GlobalThreadPools.m69215NX().execute(new Runnable() { // from class: com.kwad.sdk.m.b.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (C15441b.this.bmI != null && !C15441b.this.bmI.isEmpty()) {
                        for (C15439a c15439a : C15441b.this.bmI) {
                            if (C15441b.m70251b(str, c15439a.bnc)) {
                                C15441b.m70259fH(c15439a.bmZ);
                            }
                        }
                    }
                } catch (Exception e) {
                    C14994c.m68256w(C15441b.TAG, Log.getStackTraceString(e));
                }
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final void m70268c(final StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null || stackTraceElementArr.length == 0) {
            return;
        }
        GlobalThreadPools.m69215NX().execute(new Runnable() { // from class: com.kwad.sdk.m.b.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (C15441b.this.bmI != null && !C15441b.this.bmI.isEmpty()) {
                        for (C15439a c15439a : C15441b.this.bmI) {
                            if (C15441b.m70250a(stackTraceElementArr, c15439a.bnd)) {
                                C15441b.m70261fJ(c15439a.bmZ);
                            }
                        }
                    }
                } catch (Exception e) {
                    C14994c.m68256w(C15441b.TAG, Log.getStackTraceString(e));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    /* JADX INFO: renamed from: a */
    public static boolean m70250a(StackTraceElement[] stackTraceElementArr, List<String> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        for (String str : list) {
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                if (C15629q.m71412a(stackTraceElement).contains(str)) {
                    break;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static boolean m70251b(String str, List<String> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (!str.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: TE */
    private void m70246TE() {
        long jM71411UD = C15629q.m71411UD();
        if (jM71411UD <= 0) {
            return;
        }
        m70253ba(jM71411UD);
    }

    /* JADX INFO: renamed from: TF */
    public final void m70266TF() {
        boolean z = false;
        for (int i = 0; i < this.bmI.size(); i++) {
            C15439a c15439a = this.bmI.get(i);
            if (m70256fE(c15439a.bmZ)) {
                C14471c.m66826v(m70257fF(c15439a.bmZ));
                z = true;
            }
        }
        if (z) {
            return;
        }
        C14471c.m66826v(m70257fF(-1));
    }

    public final void clearAll() {
        for (int i = 0; i < this.bmI.size(); i++) {
            m70258fG(i);
            m70260fI(i);
            m70262fK(i);
            m70247TG();
            m70263fL(i);
        }
    }

    /* JADX INFO: renamed from: fD */
    private static void m70255fD(int i) {
        C15554ai.m70894a("ksadsdk_perf_ranger_v2", "aggregation_sdk" + ("_" + i), 1);
    }

    /* JADX INFO: renamed from: fE */
    private static boolean m70256fE(int i) {
        StringBuilder sb = new StringBuilder("aggregation_sdk");
        sb.append("_" + i);
        return C15554ai.m70920b("ksadsdk_perf_ranger_v2", sb.toString(), -1) == 1;
    }

    /* JADX INFO: renamed from: fF */
    private static C15443a m70257fF(int i) {
        C15443a c15443a = new C15443a();
        String str = "_" + i;
        c15443a.m70274fN(i);
        c15443a.m70277hz(C15554ai.m70953i("ksadsdk_perf_ranger_v2", "aggregation_version" + str, ""));
        c15443a.m70275fO(C15554ai.m70920b("ksadsdk_perf_ranger_v2", "crash_times" + str, 0));
        c15443a.m70276fP(C15554ai.m70920b("ksadsdk_perf_ranger_v2", "call_ks_union_times" + str, 0));
        c15443a.m70272bb(C15554ai.m70922b("ksadsdk_perf_ranger_v2", "ks_launch_delay", -1L));
        c15443a.m70273bc(C15554ai.m70922b("ksadsdk_perf_ranger_v2", "aggregation_launch_delay" + str, -1L));
        return c15443a;
    }

    /* JADX INFO: renamed from: E */
    private static void m70243E(int i, String str) {
        C15554ai.m70951h("ksadsdk_perf_ranger_v2", "aggregation_version" + ("_" + i), str);
    }

    /* JADX INFO: renamed from: fG */
    private static void m70258fG(int i) {
        C15554ai.m70951h("ksadsdk_perf_ranger_v2", "aggregation_version" + ("_" + i), "");
    }

    /* JADX INFO: renamed from: fH */
    public static void m70259fH(int i) {
        String str = "_" + i;
        C15554ai.m70894a("ksadsdk_perf_ranger_v2", "crash_times" + str, C15554ai.m70920b("ksadsdk_perf_ranger_v2", "crash_times" + str, -1) + 1);
    }

    /* JADX INFO: renamed from: fI */
    private static void m70260fI(int i) {
        C15554ai.m70894a("ksadsdk_perf_ranger_v2", "crash_times" + ("_" + i), 0);
    }

    /* JADX INFO: renamed from: fJ */
    public static void m70261fJ(int i) {
        String str = "_" + i;
        C15554ai.m70894a("ksadsdk_perf_ranger_v2", "call_ks_union_times" + str, C15554ai.m70920b("ksadsdk_perf_ranger_v2", "call_ks_union_times" + str, -1) + 1);
    }

    /* JADX INFO: renamed from: fK */
    private static void m70262fK(int i) {
        C15554ai.m70894a("ksadsdk_perf_ranger_v2", "call_ks_union_times" + ("_" + i), 0);
    }

    /* JADX INFO: renamed from: ba */
    private static void m70253ba(long j) {
        C15554ai.m70895a("ksadsdk_perf_ranger_v2", "ks_launch_delay", j);
    }

    /* JADX INFO: renamed from: TG */
    private static void m70247TG() {
        C15554ai.m70895a("ksadsdk_perf_ranger_v2", "ks_launch_delay", 0L);
    }

    /* JADX INFO: renamed from: fL */
    private static void m70263fL(int i) {
        C15554ai.m70895a("ksadsdk_perf_ranger_v2", "aggregation_launch_delay" + ("_" + i), 0L);
    }
}
