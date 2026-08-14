package com.byazt.p530mv;

import android.text.TextUtils;
import com.byazt.p376ft.C7880vf;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p376ft.InterfaceC7878mj;
import com.byazt.p376ft.InterfaceC7879t;
import com.byazt.p376ft.InterfaceC7881w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.mv.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1986, 16})
public class C8998vf {

    /* JADX INFO: renamed from: vf */
    public static final ConcurrentHashMap<String, C8996a> f40005vf = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    public static volatile List<InterfaceC7879t> f40003a = new ArrayList();

    /* JADX INFO: renamed from: t */
    public static ConcurrentHashMap<String, InterfaceC7877i> f40004t = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: vf */
    public static InterfaceC7878mj m42107vf(C7880vf c7880vf) {
        if (c7880vf == null || TextUtils.isEmpty(c7880vf.mo34788i()) || c7880vf.getContext() == null) {
            C8826qa.m41125dt("csj_log_error", "config or adLogFrom or context is null");
            return null;
        }
        ConcurrentHashMap<String, C8996a> concurrentHashMap = f40005vf;
        C8996a c8996a = concurrentHashMap.get(c7880vf.mo34788i());
        if (c8996a == null) {
            c8996a = new C8996a(c7880vf);
        } else {
            c8996a.m42102a(c7880vf);
        }
        concurrentHashMap.put(c7880vf.mo34788i(), c8996a);
        return c8996a;
    }

    /* JADX INFO: renamed from: vf */
    public static void m42111vf(InterfaceC7881w interfaceC7881w, String str) {
        m42104a(str).mo34805vf(interfaceC7881w);
    }

    /* JADX INFO: renamed from: vf */
    public static void m42115vf(boolean z, String str) {
        m42104a(str).mo34800a(z);
    }

    /* JADX INFO: renamed from: vf */
    public static List<InterfaceC7879t> m42108vf() {
        return f40003a;
    }

    /* JADX INFO: renamed from: vf */
    public static void m42110vf(InterfaceC7879t interfaceC7879t) {
        if (interfaceC7879t != null) {
            f40003a.add(interfaceC7879t);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m42116vf(String str) {
        C8996a c8996a = f40005vf.get(str);
        return c8996a == null || c8996a.mo34799a() == null || c8996a.mo34802t() == null || c8996a.mo34801dt() == null;
    }

    /* JADX INFO: renamed from: vf */
    public static void m42114vf(String str, boolean z) {
        m42115vf(false, str);
        m42104a(str).mo34808vf(z);
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC7878mj m42104a(String str) {
        ConcurrentHashMap<String, C8996a> concurrentHashMap = f40005vf;
        C8996a c8996a = concurrentHashMap.get(str);
        if (c8996a != null) {
            return c8996a;
        }
        C8996a c8996a2 = new C8996a();
        concurrentHashMap.put(str, c8996a2);
        return c8996a2;
    }

    /* JADX INFO: renamed from: vf */
    public static void m42112vf(String str, String str2) {
        m42104a(str).mo34806vf(str2);
    }

    /* JADX INFO: renamed from: vf */
    public static void m42113vf(String str, String str2, List<String> list, boolean z, Map<String, String> map, JSONObject jSONObject) {
        m42104a(str).mo34807vf(str2, list, z, map, jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public static void m42109vf(InterfaceC7873a interfaceC7873a, String str) {
        m42104a(str).mo34804vf(interfaceC7873a);
    }

    /* JADX INFO: renamed from: t */
    public static void m42106t(String str) {
        m42104a(str).mo34803vf();
    }

    /* JADX INFO: renamed from: dt */
    public static InterfaceC7877i m42105dt(String str) {
        InterfaceC7877i interfaceC7877iMo34799a = f40004t.get(str);
        if (interfaceC7877iMo34799a == null && (interfaceC7877iMo34799a = m42104a(str).mo34799a()) != null) {
            f40004t.put(str, interfaceC7877iMo34799a);
        }
        return interfaceC7877iMo34799a;
    }
}
