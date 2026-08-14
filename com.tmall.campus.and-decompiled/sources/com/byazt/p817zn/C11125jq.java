package com.byazt.p817zn;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p575oy.C9389a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p763xd.C10670t;
import com.byazt.p763xd.C10673y;
import com.byazt.p794yq.C10940a;
import com.byazt.xlh.InterfaceC10751t;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.taobao.android.weex_framework.MUSAppMonitor;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zn.jq */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 181})
public class C11125jq {

    /* JADX INFO: renamed from: a */
    public static long f51016a = -1;

    /* JADX INFO: renamed from: vf */
    public static final String f51017vf = null;

    /* JADX INFO: renamed from: vf */
    public static JSONArray m54396vf(final Context context) {
        if (System.currentTimeMillis() - f51016a <= 1000) {
            return null;
        }
        f51016a = System.currentTimeMillis();
        if (!C10673y.m52175i() || !m54390a() || !C9390c.m44357a().m52274gg() || !C9420y.m44864qa().m44880cz().alist()) {
            return null;
        }
        C10182i.m49728vf(new AbstractRunnableC10183mj("getIncrementalInstallApps") { // from class: com.byazt.zn.jq.1
            @Override // java.lang.Runnable
            public void run() {
                C11125jq.m54392t(context);
            }
        }, 1);
        return m54395vf();
    }

    /* JADX INFO: renamed from: vf */
    private static JSONArray m54395vf() {
        try {
            String str = C9389a.m44356vf().get("install_app_incremental_string", f51017vf);
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return new JSONArray((Collection<?>) m54391dt(str));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static void m54392t(Context context) {
        try {
            List<String> listM52137vf = C10670t.m52128a().m52137vf(context);
            if (listM52137vf != null && !listM52137vf.isEmpty()) {
                List<String> listM54391dt = m54391dt(C9389a.m44356vf().get("install_app_string", f51017vf));
                m54389a(m54394vf(listM52137vf));
                if (listM54391dt != null && !listM54391dt.isEmpty()) {
                    listM52137vf.removeAll(listM54391dt);
                }
                m54393t(m54394vf(listM52137vf));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m54389a(String str) {
        C9389a.m44356vf().put("install_app_string", str);
    }

    /* JADX INFO: renamed from: t */
    private static void m54393t(String str) {
        InterfaceC10751t interfaceC10751tM44356vf = C9389a.m44356vf();
        interfaceC10751tM44356vf.put("install_app_incremental_string", str);
        interfaceC10751tM44356vf.put("apptime", System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: a */
    private static boolean m54390a() {
        long j = C9389a.m44356vf().get("apptime", -1L);
        return j == -1 || System.currentTimeMillis() - j > 43200000;
    }

    /* JADX INFO: renamed from: dt */
    private static List<String> m54391dt(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Arrays.asList(str.split(SymbolExpUtil.SYMBOL_COMMA));
    }

    /* JADX INFO: renamed from: vf */
    private static String m54394vf(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (i != list.size() - 1) {
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
        }
        return sb.toString().trim();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m54398vf(String str) {
        if (TextUtils.isEmpty(str)) {
            m54397vf(0, 0, null);
            return false;
        }
        if (C11136po.m54579ww() && !C11136po.m54478a(str)) {
            m54397vf(0, 0, null);
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private static void m54397vf(final int i, final int i2, final String str) {
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.zn.jq.2
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("call_api_status", i);
                    jSONObject.put("has_actived", i2);
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject.put(MUSAppMonitor.ERROR_MSG, str);
                    }
                } catch (Throwable unused) {
                }
                return C10935a.m53374a().m53397vf("call_active_api").m53378a(jSONObject.toString());
            }
        }, "call_active_api", true);
    }
}
