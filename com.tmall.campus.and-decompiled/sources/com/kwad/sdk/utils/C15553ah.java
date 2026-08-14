package com.kwad.sdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.C15371j;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.utils.p1170a.C15540c;
import com.kwad.sdk.utils.p1170a.C15542e;
import com.kwad.sdk.utils.p1171b.C15573a;
import com.kwad.sdk.utils.p1171b.InterfaceC15574b;
import com.taobao.accs.common.Constants;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.kwad.sdk.utils.ah */
/* JADX INFO: loaded from: classes5.dex */
public final class C15553ah {
    private static AtomicInteger bpq = new AtomicInteger(0);
    private static volatile boolean bpr = false;
    private static volatile boolean bps;

    /* JADX INFO: renamed from: UY */
    private static boolean m70844UY() {
        return true;
    }

    /* JADX INFO: renamed from: US */
    private static int m70838US() {
        InterfaceC15530h interfaceC15530h = (InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class);
        if (interfaceC15530h == null) {
            C14994c.m68256w("Ks_UnionHelper", "sdkConfigProvider == null");
            return 0;
        }
        int iMo70141FT = interfaceC15530h.mo70141FT();
        C14994c.m68247d("Ks_UnionHelper", "config mode:" + iMo70141FT);
        return iMo70141FT;
    }

    /* JADX INFO: renamed from: UT */
    private static void m70839UT() {
        if (bpr) {
            return;
        }
        bpq.set(m70842UW());
        bps = C15591bq.m71210m("kssdk_kv_mode", "downgrade", false);
        bpr = true;
    }

    @WorkerThread
    /* JADX INFO: renamed from: aw */
    public static void m70855aw(final String str, final String str2) {
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.utils.ah.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                try {
                    int iM71203b = C15591bq.m71203b("ksadsdk_kv_perf", str, 0);
                    if (TextUtils.isEmpty(str2)) {
                        C15591bq.m71202az("ksadsdk_kv_perf", str);
                    } else {
                        C15591bq.m71198a("ksadsdk_kv_perf", str, iM71203b + 1);
                    }
                } catch (Exception e) {
                    C15591bq.m71202az("ksadsdk_kv_perf", str);
                    ServiceProvider.reportSdkCaughtException(e);
                }
            }
        });
    }

    /* JADX INFO: renamed from: ax */
    public static void m70856ax(final String str, final String str2) {
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.utils.ah.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                SharedPreferences sharedPreferencesM71207if = C15591bq.m71207if("ksadsdk_kv_perf");
                if (sharedPreferencesM71207if != null && sharedPreferencesM71207if.contains(str)) {
                    if (TextUtils.isEmpty(str2)) {
                        C15591bq.m71198a("ksadsdk_kv_perf_failed", str, C15591bq.m71203b("ksadsdk_kv_perf_failed", str, 0) + 1);
                    } else {
                        C15591bq.m71198a("ksadsdk_kv_perf_success", str, C15591bq.m71203b("ksadsdk_kv_perf_success", str, 0) + 1);
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: UU */
    public static void m70840UU() {
        if (m70843UX() || m70838US() == 0) {
            return;
        }
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.utils.ah.3
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C15573a c15573aM70841UV = C15553ah.m70841UV();
                if (c15573aM70841UV == null) {
                    return;
                }
                C15553ah.m70857c(c15573aM70841UV);
                InterfaceC15574b interfaceC15574b = (InterfaceC15574b) ServiceProvider.get(InterfaceC15574b.class);
                if (interfaceC15574b != null) {
                    interfaceC15574b.mo70106a(c15573aM70841UV);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static void m70857c(@NonNull C15573a c15573a) {
        int i = c15573a.bsI;
        if (((double) i) / ((double) (i + c15573a.bsJ)) > 0.10000000149011612d) {
            bps = true;
            C14994c.m68247d("Ks_UnionHelper", "need downgrade");
            C15591bq.m71209l("kssdk_kv_mode", "downgrade", true);
        }
        if (bps) {
            m70846Va();
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: UV */
    public static C15573a m70841UV() {
        C15573a c15573a = new C15573a();
        SharedPreferences sharedPreferencesM71207if = C15591bq.m71207if("ksadsdk_kv_perf");
        if (sharedPreferencesM71207if == null) {
            return null;
        }
        try {
            Map<String, ?> all = sharedPreferencesM71207if.getAll();
            if (all == null) {
                return null;
            }
            Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
            int iIntValue = 0;
            while (it.hasNext()) {
                iIntValue += ((Integer) it.next().getValue()).intValue();
            }
            c15573a.bsH = iIntValue;
            SharedPreferences.Editor editorEdit = sharedPreferencesM71207if.edit();
            Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
            while (it2.hasNext()) {
                editorEdit.putInt(it2.next().getKey(), 0);
            }
            editorEdit.apply();
            m70858d(c15573a);
            m70859e(c15573a);
        } catch (Throwable unused) {
        }
        return c15573a;
    }

    /* JADX INFO: renamed from: d */
    private static void m70858d(C15573a c15573a) {
        SharedPreferences sharedPreferencesM71207if = C15591bq.m71207if("ksadsdk_kv_perf_failed");
        int iIntValue = 0;
        if (sharedPreferencesM71207if != null) {
            Map<String, ?> all = sharedPreferencesM71207if.getAll();
            if (all != null) {
                Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
                while (it.hasNext()) {
                    iIntValue += ((Integer) it.next().getValue()).intValue();
                }
            }
            c15573a.bsI = iIntValue;
            SharedPreferences.Editor editorEdit = sharedPreferencesM71207if.edit();
            editorEdit.clear();
            editorEdit.apply();
            return;
        }
        c15573a.bsI = 0;
    }

    /* JADX INFO: renamed from: e */
    private static void m70859e(C15573a c15573a) {
        SharedPreferences sharedPreferencesM71207if = C15591bq.m71207if("ksadsdk_kv_perf_success");
        int iIntValue = 0;
        if (sharedPreferencesM71207if != null) {
            Map<String, ?> all = sharedPreferencesM71207if.getAll();
            if (all != null) {
                Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
                while (it.hasNext()) {
                    iIntValue += ((Integer) it.next().getValue()).intValue();
                }
            }
            c15573a.bsJ = iIntValue;
            SharedPreferences.Editor editorEdit = sharedPreferencesM71207if.edit();
            editorEdit.clear();
            editorEdit.apply();
            return;
        }
        c15573a.bsJ = 0;
    }

    /* JADX INFO: renamed from: UW */
    private static int m70842UW() {
        int iM71203b = C15591bq.m71203b("kssdk_kv_mode", Constants.KEY_MODE, 0);
        C14994c.m68247d("Ks_UnionHelper", "local mode:" + iM71203b);
        return iM71203b;
    }

    /* JADX INFO: renamed from: fV */
    public static void m70861fV(int i) {
        C15591bq.m71198a("kssdk_kv_mode", Constants.KEY_MODE, i);
    }

    /* JADX INFO: renamed from: UX */
    private static boolean m70843UX() {
        m70839UT();
        return bpq.get() == 0;
    }

    /* JADX INFO: renamed from: hM */
    private static boolean m70862hM(String str) {
        return C15371j.a.aGc.contains(str);
    }

    /* JADX INFO: renamed from: hN */
    public static boolean m70863hN(String str) {
        boolean z = m70843UX() || !m70862hM(str);
        C14994c.m68247d("Ks_UnionHelper", "shouldUseModeSp:" + z);
        return z;
    }

    /* JADX INFO: renamed from: UZ */
    private static int m70845UZ() {
        m70839UT();
        int iM70838US = (bps || !m70844UY()) ? 0 : m70838US();
        C14994c.m68247d("Ks_UnionHelper", "targetMode:" + iM70838US);
        return iM70838US;
    }

    /* JADX INFO: renamed from: Va */
    public static void m70846Va() {
        m70839UT();
        int i = bpq.get();
        int iM70845UZ = m70845UZ();
        boolean z = i != iM70845UZ;
        C14994c.m68247d("Ks_UnionHelper", "needTransfer:" + z);
        if (z) {
            transfer(iM70845UZ);
        }
    }

    private static void transfer(int i) {
        if (i == 0) {
            m70847Vb();
        } else if (i == 1) {
            m70848Vc();
        }
    }

    /* JADX INFO: renamed from: Vb */
    private static void m70847Vb() {
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.utils.ah.4
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                try {
                    Context context = C15554ai.getContext();
                    if (context == null) {
                        return;
                    }
                    Iterator<String> it = C15371j.a.aGc.iterator();
                    while (it.hasNext()) {
                        C15553ah.m70851Y(context, it.next());
                    }
                } catch (Exception e) {
                    C14994c.m68249e("Ks_UnionHelper", Log.getStackTraceString(e));
                }
                C15553ah.m70861fV(0);
                C15553ah.bpq.set(0);
            }
        });
    }

    /* JADX INFO: renamed from: Vc */
    private static void m70848Vc() {
        C14994c.m68247d("Ks_UnionHelper", "transferToKv");
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.utils.ah.5
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                try {
                    Context context = C15554ai.getContext();
                    if (context != null) {
                        Iterator<String> it = C15371j.a.aGc.iterator();
                        while (it.hasNext()) {
                            C15553ah.m70850X(context, it.next());
                        }
                        C15553ah.m70861fV(1);
                        C15553ah.bpq.set(1);
                    }
                } catch (Exception e) {
                    C14994c.m68249e("Ks_UnionHelper", Log.getStackTraceString(e));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static void m70850X(Context context, String str) {
        SharedPreferences sharedPreferencesM71207if;
        C15540c c15540cM70774aF = C15542e.m70774aF(context, str);
        if ("ksadsdk_splash_preload_id_list".equals(str) && (sharedPreferencesM71207if = C15591bq.m71207if(str)) == null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesM71207if.edit();
            if (editorEdit != null) {
                editorEdit.remove("kv_to_sp_transfer_flag").remove("sp_to_kv_transfer_flag").apply();
                return;
            }
            return;
        }
        if (c15540cM70774aF.contains("sp_to_kv_transfer_flag")) {
            return;
        }
        SharedPreferences sharedPreferencesM71207if2 = C15591bq.m71207if(str);
        if (sharedPreferencesM71207if2 == null) {
            c15540cM70774aF.putBoolean("sp_to_kv_transfer_flag", true);
            return;
        }
        c15540cM70774aF.putAll(sharedPreferencesM71207if2.getAll());
        c15540cM70774aF.putBoolean("sp_to_kv_transfer_flag", true);
        C15591bq.m71202az(str, "kv_to_sp_transfer_flag");
        m70853a(str, c15540cM70774aF);
    }

    /* JADX INFO: renamed from: a */
    private static void m70853a(String str, C15540c c15540c) {
        if (C15371j.a.aGd.contains(str)) {
            return;
        }
        c15540c.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public static void m70851Y(Context context, String str) {
        SharedPreferences sharedPreferencesM71207if = C15591bq.m71207if(str);
        if (sharedPreferencesM71207if == null) {
            return;
        }
        if ("ksadsdk_splash_preload_id_list".equals(str)) {
            SharedPreferences.Editor editorEdit = sharedPreferencesM71207if.edit();
            if (editorEdit != null) {
                editorEdit.remove("kv_to_sp_transfer_flag").remove("sp_to_kv_transfer_flag").apply();
                return;
            }
            return;
        }
        if (sharedPreferencesM71207if.contains("kv_to_sp_transfer_flag")) {
            return;
        }
        C15540c c15540cM70774aF = C15542e.m70774aF(context, str);
        Map<String, Object> all = c15540cM70774aF.getAll();
        if (all.isEmpty()) {
            C15591bq.m71209l(str, "kv_to_sp_transfer_flag", true);
            return;
        }
        C15591bq.m71201a(str, all);
        C15591bq.m71209l(str, "kv_to_sp_transfer_flag", true);
        c15540cM70774aF.remove("sp_to_kv_transfer_flag");
        c15540cM70774aF.release();
    }
}
