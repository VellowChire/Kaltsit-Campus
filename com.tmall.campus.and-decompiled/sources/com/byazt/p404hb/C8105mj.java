package com.byazt.p404hb;

import android.text.TextUtils;
import com.byazt.p397gs.C8054a;
import com.byazt.p397gs.C8055dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p650sf.C9914vf;
import com.byazt.p650sf.InterfaceC9913t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p720vi.C10339t;
import com.byazt.p809zf.C11065a;
import com.byazt.p823zt.C11196i;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hb.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 92, 120})
public class C8105mj {

    /* JADX INFO: renamed from: vf */
    public static volatile C8105mj f35050vf;

    /* JADX INFO: renamed from: a */
    public AtomicBoolean f35051a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.byazt.hb.mj$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        void mo36432a();

        /* JADX INFO: renamed from: vf */
        void mo36433vf();
    }

    /* JADX INFO: renamed from: vf */
    public static C8105mj m36419vf() {
        if (f35050vf == null) {
            synchronized (C8105mj.class) {
                try {
                    if (f35050vf == null) {
                        f35050vf = new C8105mj();
                    }
                } finally {
                }
            }
        }
        return f35050vf;
    }

    private C8105mj() {
    }

    /* JADX INFO: renamed from: vf */
    public C8054a m36426vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return C8108w.m36455vf().m36459vf(str);
    }

    /* JADX INFO: renamed from: a */
    public Set<C8054a> m36425a(String str) {
        return C8108w.m36455vf().m36457a(str);
    }

    /* JADX INFO: renamed from: a */
    private void m36416a() {
        if (C9914vf.m47892vf().m47896t() == null) {
            return;
        }
        int iMo44670vf = C9914vf.m47892vf().m47896t().mo44670vf();
        if (iMo44670vf <= 0) {
            iMo44670vf = 100;
        }
        List<C8054a> listM36456a = C8108w.m36455vf().m36456a();
        if (listM36456a == null || listM36456a.isEmpty() || iMo44670vf >= listM36456a.size()) {
            if (listM36456a != null) {
                listM36456a.size();
                return;
            }
            return;
        }
        TreeMap treeMap = new TreeMap();
        for (C8054a c8054a : listM36456a) {
            treeMap.put(c8054a.m36058mj(), c8054a);
        }
        HashSet hashSet = new HashSet();
        int size = (int) (listM36456a.size() - (iMo44670vf * 0.75f));
        int i = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            if (entry != null && i < size) {
                i++;
                ((Long) entry.getKey()).longValue();
                C8054a c8054a2 = (C8054a) entry.getValue();
                if (c8054a2 != null) {
                    hashSet.add(c8054a2.m36053a());
                }
            }
        }
        m36431vf(hashSet);
        this.f35051a.set(false);
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m36420vf(String str, vf vfVar) {
        if (C9914vf.m47892vf().m47896t() == null) {
            vfVar.mo36432a();
            return null;
        }
        C10339t c10339tMo44664i = C9914vf.m47892vf().m47896t().mo44664i();
        c10339tMo44664i.m50510vf(str);
        C11065a c11065aMo50499vf = c10339tMo44664i.mo50499vf();
        if (c11065aMo50499vf != null) {
            try {
                if (c11065aMo50499vf.m53977g() && c11065aMo50499vf.m53978i() != null) {
                    return new JSONObject(c11065aMo50499vf.m53978i());
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        vfVar.mo36432a();
        return null;
    }

    /* JADX INFO: renamed from: t */
    private JSONObject m36418t(String str) {
        InterfaceC9913t interfaceC9913tM47896t = C9914vf.m47892vf().m47896t();
        if (interfaceC9913tM47896t == null) {
            return null;
        }
        C10339t c10339tMo44664i = interfaceC9913tM47896t.mo44664i();
        c10339tMo44664i.m50510vf(str);
        C11065a c11065aMo50499vf = c10339tMo44664i.mo50499vf();
        if (c11065aMo50499vf != null) {
            try {
                if (c11065aMo50499vf.m53977g() && c11065aMo50499vf.m53978i() != null) {
                    return new JSONObject(c11065aMo50499vf.m53978i());
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m36428vf(C8055dt c8055dt, String str) {
        String strMo44671w;
        if (c8055dt == null) {
            C8826qa.m41125dt("TmplDiffManager", "saveTemplate error: tplInfo == null");
            return;
        }
        final String str2 = c8055dt.f34783vf;
        final String str3 = c8055dt.f34782t;
        final String str4 = c8055dt.f34779a;
        final String str5 = c8055dt.f34780dt;
        final String str6 = c8055dt.f34781i;
        if (C9914vf.m47892vf().m47896t() == null) {
            strMo44671w = "";
        } else {
            strMo44671w = C9914vf.m47892vf().m47896t().mo44671w();
        }
        final String str7 = TextUtils.isEmpty(str) ? strMo44671w : str;
        if (TextUtils.isEmpty(str2)) {
            C8826qa.m41125dt("TmplDiffManager", "saveTemplate error:tmpId is empty");
        } else {
            C11196i.m54935vf(new AbstractRunnableC10183mj("saveTemplate") { // from class: com.byazt.hb.mj.1
                @Override // java.lang.Runnable
                public void run() {
                    C8105mj.this.m36424vf(str2, str3, str4, str5, str6, str7);
                }
            }, 10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public synchronized void m36424vf(String str, String str2, String str3, String str4, String str5, String str6) {
        if (m36426vf(str) != null) {
            if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3)) {
                m36417a(str6, str, str3, str2, str4, str5);
            }
            return;
        } else if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str3)) {
            m36422vf(str2, str6, str);
        } else {
            m36417a(str6, str, str3, str2, str4, str5);
        }
        boolean zM36469vf = C8109y.m36469vf(str5);
        if (!C8102a.m36388i() || zM36469vf) {
            C8104i.m36404a().m36413vf(true);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m36422vf(String str, String str2, String str3) {
        JSONObject jSONObjectM36418t;
        if (TextUtils.isEmpty(str) || (jSONObjectM36418t = m36418t(str)) == null) {
            return;
        }
        String strOptString = jSONObjectM36418t.optString("md5");
        String strOptString2 = jSONObjectM36418t.optString("version");
        String strOptString3 = jSONObjectM36418t.optString("data");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) {
            return;
        }
        C8054a c8054aM36061vf = new C8054a().m36062vf(str2).m36052a(str3).m36059t(strOptString).m36054dt(str).m36056i(strOptString3).m36064w(strOptString2).m36061vf(Long.valueOf(System.currentTimeMillis()));
        C8108w.m36455vf().m36460vf(c8054aM36061vf, false);
        m36416a();
        if (C8109y.m36469vf(strOptString2)) {
            c8054aM36061vf.m36064w(strOptString2);
            C8104i.m36404a().m36413vf(true);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m36427vf(C8055dt c8055dt, vf vfVar) {
        m36429vf(c8055dt, c8055dt.m36068a(), vfVar);
    }

    /* JADX INFO: renamed from: vf */
    public void m36429vf(C8055dt c8055dt, String str, final vf vfVar) {
        String strMo44671w;
        if (vfVar == null) {
            return;
        }
        if (c8055dt == null) {
            C8826qa.m41125dt("TmplDiffManager", "saveTemplate error: tplInfo == null");
            vfVar.mo36432a();
            return;
        }
        final String str2 = c8055dt.f34783vf;
        final String str3 = c8055dt.f34782t;
        final String str4 = c8055dt.f34779a;
        final String str5 = c8055dt.f34780dt;
        final String str6 = c8055dt.f34781i;
        if (C9914vf.m47892vf().m47896t() == null) {
            strMo44671w = "";
        } else {
            strMo44671w = C9914vf.m47892vf().m47896t().mo44671w();
        }
        final String str7 = TextUtils.isEmpty(str) ? strMo44671w : str;
        if (TextUtils.isEmpty(str2)) {
            C8826qa.m41125dt("TmplDiffManager", "saveTemplate error:tmpId is empty");
            vfVar.mo36432a();
        } else {
            C11196i.m54935vf(new AbstractRunnableC10183mj("saveTemplate") { // from class: com.byazt.hb.mj.2
                @Override // java.lang.Runnable
                public void run() {
                    C8105mj.this.m36430vf(str2, str3, str4, str5, str6, str7, vfVar);
                }
            }, 10);
        }
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m36430vf(String str, String str2, String str3, String str4, String str5, String str6, vf vfVar) {
        try {
            if (m36426vf(str) != null) {
                if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3)) {
                    m36417a(str6, str, str3, str2, str4, str5);
                    vfVar.mo36433vf();
                }
                vfVar.mo36433vf();
                return;
            }
            if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str3)) {
                m36423vf(str2, str6, str, vfVar);
            } else {
                m36417a(str6, str, str3, str2, str4, str5);
                vfVar.mo36433vf();
            }
            boolean zM36469vf = C8109y.m36469vf(str5);
            if (!C8102a.m36388i() || zM36469vf) {
                C8104i.m36404a().m36413vf(true);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m36417a(String str, String str2, String str3, String str4, String str5, String str6) {
        C8108w.m36455vf().m36460vf(new C8054a().m36062vf(str).m36052a(str2).m36059t(str3).m36054dt(str4).m36056i(str5).m36064w(str6).m36061vf(Long.valueOf(System.currentTimeMillis())), false);
        m36416a();
    }

    /* JADX INFO: renamed from: vf */
    private void m36423vf(String str, String str2, String str3, vf vfVar) {
        if (TextUtils.isEmpty(str)) {
            vfVar.mo36432a();
            return;
        }
        JSONObject jSONObjectM36420vf = m36420vf(str, vfVar);
        if (jSONObjectM36420vf != null) {
            String strOptString = jSONObjectM36420vf.optString("md5");
            String strOptString2 = jSONObjectM36420vf.optString("version");
            String strOptString3 = jSONObjectM36420vf.optString("data");
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) {
                vfVar.mo36432a();
                return;
            }
            C8054a c8054aM36061vf = new C8054a().m36062vf(str2).m36052a(str3).m36059t(strOptString).m36054dt(str).m36056i(strOptString3).m36064w(strOptString2).m36061vf(Long.valueOf(System.currentTimeMillis()));
            if (c8054aM36061vf == null || C9914vf.m47892vf().m47893a() == null) {
                vfVar.mo36432a();
                return;
            }
            if (TextUtils.isEmpty(c8054aM36061vf.m36053a())) {
                vfVar.mo36432a();
                return;
            }
            C8108w.m36455vf().m36460vf(c8054aM36061vf, false);
            m36416a();
            if (C8109y.m36469vf(strOptString2)) {
                c8054aM36061vf.m36064w(strOptString2);
                C8104i.m36404a().m36413vf(true);
            }
            vfVar.mo36433vf();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m36431vf(Set<String> set) {
        try {
            C8108w.m36455vf().m36461vf(set);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
