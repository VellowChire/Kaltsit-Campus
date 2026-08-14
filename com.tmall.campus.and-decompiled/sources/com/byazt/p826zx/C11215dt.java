package com.byazt.p826zx;

import android.text.TextUtils;
import com.byazt.bhf.C7232y;
import com.byazt.cxp.C7462i;
import com.byazt.mgv.InterfaceC8934dt;
import com.byazt.ogx.C9285a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7092ls;
import com.byazt.p271az.C7118vf;
import com.byazt.p271az.C7125y;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9394e;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p704uq.C10256g;
import com.byazt.p704uq.C10258mj;
import com.byazt.p704uq.C10261w;
import com.byazt.p767xh.C10726dt;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11136po;
import com.byazt.p826zx.AbstractC11218vf;
import com.byazt.xft.C10710vf;
import com.byazt.xjb.C10735vf;
import com.byazt.xlh.InterfaceC10751t;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import org.json.JSONException;
import org.json.JSONObject;
import p1609qm.p1610qm.p1611qm.C25842a;

/* JADX INFO: renamed from: com.byazt.zx.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 895, 71})
public class C11215dt extends AbstractC11218vf {

    /* JADX INFO: renamed from: mj */
    public a f51409mj;

    /* JADX INFO: renamed from: y */
    public volatile InterfaceSharedPreferencesC9951i f51410y = null;

    /* JADX INFO: renamed from: com.byazt.zx.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 895, 111})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public boolean f51419vf = true;

        /* JADX INFO: renamed from: a */
        public long f51416a = 0;

        /* JADX INFO: renamed from: t */
        public long f51418t = 0;

        /* JADX INFO: renamed from: dt */
        public long f51417dt = 0;
    }

    @Override // com.byazt.p826zx.AbstractC11218vf
    /* JADX INFO: renamed from: a */
    public void mo55053a() {
    }

    @Override // com.byazt.p826zx.AbstractC11218vf
    /* JADX INFO: renamed from: vf */
    public void mo55059vf(String str, String str2, boolean z, boolean z2, Object obj) {
    }

    @Override // com.byazt.p826zx.AbstractC11218vf
    /* JADX INFO: renamed from: vf */
    public void mo55055vf(C7092ls c7092ls, C7762a c7762a, boolean z) {
        int iM29834vf;
        if (c7092ls != null && (iM29834vf = C7232y.m29834vf(c7092ls)) > 0) {
            m55047vf(iM29834vf, c7092ls.m28564vf().m28411ty());
            m55048vf(c7092ls);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m55048vf(C7092ls c7092ls) {
        a aVar = this.f51409mj;
        if (aVar == null) {
            this.f51409mj = new a(c7092ls);
        } else {
            aVar.m55062vf(c7092ls);
        }
        C10182i.m49728vf(this.f51409mj, 10);
    }

    /* JADX INFO: renamed from: i */
    private InterfaceC10751t m55042i() {
        return C10726dt.m52709vf(C10735vf.m52726dt(), m55045t("tt_splash"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public InterfaceC10751t m55050w() {
        return C10726dt.m52709vf(C10735vf.m52726dt(), m55045t("tt_materialMeta"));
    }

    /* JADX INFO: renamed from: t */
    private String m55045t(String str) {
        C7125y.t tVarM29028vf = C7125y.m29028vf(3);
        return (tVarM29028vf == null || tVarM29028vf.m29094y()) ? str + "_7611" : str;
    }

    /* JADX INFO: renamed from: vf */
    private void m55047vf(int i, long j) {
        InterfaceC10751t interfaceC10751tM55042i = m55042i();
        interfaceC10751tM55042i.put("expiration" + i, j);
        interfaceC10751tM55042i.put(C25842a.f78984d + i, System.currentTimeMillis() / 1000);
        interfaceC10751tM55042i.put("has_ad_cache" + i, true);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m55049vf(C10258mj c10258mj, String str) {
        if (m55060vf(str)) {
            return true;
        }
        if (c10258mj != null) {
            c10258mj.m50191dt(0);
            c10258mj.m50188a(1);
            c10258mj.m50199vf("no cache");
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    @Override // com.byazt.p826zx.AbstractC11218vf
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo55057vf(C10258mj c10258mj, String str, AbstractC11218vf.vf vfVar, C11216i c11216i) {
        C7088k c7088k;
        if (TextUtils.isEmpty(str) || vfVar == null) {
            return;
        }
        this.f51443w = c11216i;
        if (!m55049vf(c10258mj, str)) {
            vfVar.mo40319vf();
            return;
        }
        C10261w c10261w = null;
        try {
            C7118vf c7118vfM55044mj = m55044mj(str);
            C10261w c10261w2 = new C10261w(c7118vfM55044mj, true);
            if (c7118vfM55044mj != null) {
                try {
                    c7088k = (c7118vfM55044mj.m28914a() == null || c7118vfM55044mj.m28914a().isEmpty()) ? null : c7118vfM55044mj.m28914a().get(0);
                    if (c7088k != null) {
                        c10261w2.mo50213vf(c7088k);
                    }
                } catch (Throwable unused) {
                }
                if (C9285a.m43852vf().m43862t(c7088k) != 3) {
                    c10261w = c10261w2;
                } else {
                    c10261w2.mo50213vf((C7088k) null);
                }
            }
        } catch (Throwable unused2) {
        }
        vfVar.mo40320vf(c10261w);
        if (C7462i.m31753vf().m31762fo()) {
            return;
        }
        m55051w(str);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m55060vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        InterfaceC10751t interfaceC10751tM55042i = m55042i();
        StringBuilder sb = new StringBuilder("has_ad_cache");
        sb.append(str);
        return interfaceC10751tM55042i.get(sb.toString(), false) && !m55043i(str);
    }

    /* JADX INFO: renamed from: a */
    public long m55052a(String str) {
        vf vfVarM55040dt = m55040dt(str);
        if (vfVarM55040dt == null || vfVarM55040dt.f51419vf) {
            return 0L;
        }
        return Math.max(0L, vfVarM55040dt.f51418t - vfVarM55040dt.f51417dt);
    }

    @Override // com.byazt.p826zx.AbstractC11218vf
    /* JADX INFO: renamed from: vf */
    public void mo55056vf(InterfaceC8934dt<C10256g, C10258mj> interfaceC8934dt, C7088k c7088k, C7762a c7762a, boolean z) {
        if (c7088k == null) {
            return;
        }
        InterfaceC10751t interfaceC10751tM55050w = m55050w();
        if (z) {
            interfaceC10751tM55050w.put("net_ad_already_shown", c7088k.mo28151cp());
        }
        if (this.f51440i.get()) {
            return;
        }
        String str = interfaceC10751tM55050w.get("net_ad_save_success" + C11136po.m54514l(c7088k), "");
        if (TextUtils.isEmpty(str) || !str.equals(c7088k.mo28151cp())) {
            return;
        }
        this.f51440i.set(true);
        C10710vf.m52546vf("lqmt", "计划清除缓存 reqId:  " + str);
        m55051w(c7762a != null ? c7762a.mo28810dt() : null);
        if (interfaceC8934dt != null) {
            interfaceC8934dt.mo29813vf();
        }
    }

    /* JADX INFO: renamed from: dt */
    private vf m55040dt(String str) {
        vf vfVar = new vf();
        if (TextUtils.isEmpty(str)) {
            return vfVar;
        }
        InterfaceC10751t interfaceC10751tM55042i = m55042i();
        long j = interfaceC10751tM55042i.get("expiration" + str, 0L);
        long j2 = interfaceC10751tM55042i.get(C25842a.f78984d + str, 0L);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        vfVar.f51419vf = jCurrentTimeMillis < j2 || jCurrentTimeMillis >= j;
        vfVar.f51416a = j2;
        vfVar.f51418t = j;
        vfVar.f51417dt = jCurrentTimeMillis;
        return vfVar;
    }

    /* JADX INFO: renamed from: i */
    private boolean m55043i(final String str) {
        final vf vfVarM55040dt = m55040dt(str);
        if (vfVarM55040dt.f51419vf) {
            C10944h.m53426vf().m53453mj(new InterfaceC7545vf() { // from class: com.byazt.zx.dt.1
                @Override // com.byazt.p331dq.InterfaceC7545vf
                /* JADX INFO: renamed from: vf */
                public InterfaceC10936vf mo27576vf() throws Exception {
                    vf vfVar = vfVarM55040dt;
                    long j = vfVar.f51417dt - vfVar.f51416a;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("available_type", 0);
                    jSONObject.putOpt("creative_timeout_duration", Long.valueOf(j / 3600));
                    return C10935a.m53374a().m53395vf(4).m53393t(str).m53378a(jSONObject.toString());
                }
            });
        }
        C11216i c11216i = this.f51443w;
        long j = c11216i == null ? 0L : c11216i.f51420vf;
        if (j <= 0 || vfVarM55040dt.f51416a * 1000 >= j) {
            return vfVarM55040dt.f51419vf;
        }
        return true;
    }

    @Override // com.byazt.p826zx.AbstractC11218vf
    /* JADX INFO: renamed from: vf */
    public void mo55058vf(String str, C7088k c7088k) {
        m55051w(str);
    }

    /* JADX INFO: renamed from: w */
    private void m55051w(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        InterfaceC10751t interfaceC10751tM55042i = m55042i();
        m55050w().remove("materialMeta" + str);
        if (interfaceC10751tM55042i != null) {
            interfaceC10751tM55042i.remove("has_ad_cache" + str);
            interfaceC10751tM55042i.remove("expiration" + str);
        }
        C10710vf.m52546vf("lqmt", "清除成功： rit: " + str);
    }

    /* JADX INFO: renamed from: com.byazt.zx.dt$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 895, 494})
    public class a extends AbstractRunnableC10183mj {

        /* JADX INFO: renamed from: a */
        public C7092ls f51414a;

        public a(C7092ls c7092ls) {
            super("WriteCacheTask");
            this.f51414a = c7092ls;
        }

        /* JADX INFO: renamed from: vf */
        public void m55062vf(C7092ls c7092ls) {
            this.f51414a = c7092ls;
        }

        @Override // java.lang.Runnable
        public void run() {
            m55061a();
        }

        /* JADX INFO: renamed from: a */
        private void m55061a() {
            try {
                int iM29834vf = C7232y.m29834vf(this.f51414a);
                if (iM29834vf <= 0) {
                    return;
                }
                InterfaceC10751t interfaceC10751tM55050w = C11215dt.this.m55050w();
                String str = interfaceC10751tM55050w.get("net_ad_already_shown", "");
                if (!TextUtils.isEmpty(str) && str.equals(this.f51414a.m28564vf().mo28151cp())) {
                    C10710vf.m52546vf("lqmt", "该缓存已show-则不再save： rit: " + iM29834vf + "   reqId: " + this.f51414a.m28564vf().mo28151cp());
                    return;
                }
                JSONObject jSONObjectM28916t = this.f51414a.m28563a().m28916t();
                if (jSONObjectM28916t != null) {
                    interfaceC10751tM55050w.put("materialMeta".concat(String.valueOf(iM29834vf)), jSONObjectM28916t.toString());
                }
                interfaceC10751tM55050w.put("net_ad_save_success".concat(String.valueOf(iM29834vf)), this.f51414a.m28564vf().mo28151cp());
                C10710vf.m52546vf("lqmt", "缓存成功： rit: " + iM29834vf + "   reqId: " + this.f51414a.m28564vf().mo28151cp());
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: mj */
    private C7118vf m55044mj(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String str2 = m55050w().get("materialMeta" + str, (String) null);
        if (!TextUtils.isEmpty(str2)) {
            try {
                C9394e.vf vfVarM44471vf = C9394e.vf.m44471vf(new JSONObject(str2));
                if (vfVarM44471vf != null) {
                    C7118vf c7118vf = vfVarM44471vf.f41742y;
                    if (c7118vf != null) {
                        return c7118vf;
                    }
                }
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: dt */
    public static void m55041dt() {
        C9390c.m44357a().m52380sv();
    }

    @Override // com.byazt.p826zx.AbstractC11218vf
    /* JADX INFO: renamed from: t */
    public void mo55054t() {
        try {
            m55050w().clear();
            m55042i().clear();
        } catch (Throwable unused) {
        }
    }
}
