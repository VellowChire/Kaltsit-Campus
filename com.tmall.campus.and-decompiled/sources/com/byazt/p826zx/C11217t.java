package com.byazt.p826zx;

import android.text.TextUtils;
import com.byazt.cxp.C7462i;
import com.byazt.mgv.InterfaceC8934dt;
import com.byazt.ogx.C9285a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7092ls;
import com.byazt.p271az.C7118vf;
import com.byazt.p271az.C7125y;
import com.byazt.p364fe.C7762a;
import com.byazt.p399gv.C8075y;
import com.byazt.p505ln.C8831vf;
import com.byazt.p575oy.C9394e;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p704uq.C10256g;
import com.byazt.p704uq.C10258mj;
import com.byazt.p704uq.C10261w;
import com.byazt.p814zk.C11080mj;
import com.byazt.p817zn.C11136po;
import com.byazt.p826zx.AbstractC11218vf;
import com.byazt.xft.C10710vf;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zx.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 895, 15})
public class C11217t extends AbstractC11218vf {

    /* JADX INFO: renamed from: z */
    public volatile C11080mj f51425z;

    /* JADX INFO: renamed from: mj */
    public static ConcurrentHashMap<String, C11214a> f51423mj = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: y */
    public static ConcurrentHashMap<String, List<String>> f51424y = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: g */
    public static ReferenceQueue<Object> f51422g = new ReferenceQueue<>();

    /* JADX INFO: renamed from: fo */
    public static Map<Object, C11214a> f51421fo = new ConcurrentHashMap();

    /* JADX INFO: renamed from: dt */
    private void m55064dt() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f51425z = new C11080mj(3);
        C10710vf.m52546vf("lqmt", "NewCache 初始化耗时: " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // com.byazt.p826zx.AbstractC11218vf
    /* JADX INFO: renamed from: a */
    public void mo55053a() {
        if (this.f51425z == null) {
            synchronized (this) {
                try {
                    if (this.f51425z == null) {
                        m55064dt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.byazt.p826zx.AbstractC11218vf
    /* JADX INFO: renamed from: vf */
    public void mo55055vf(final C7092ls c7092ls, C7762a c7762a, boolean z) {
        if (c7762a == null || c7092ls == null || c7092ls.m28564vf() == null) {
            return;
        }
        if (this.f51425z == null) {
            mo55053a();
        }
        try {
            final String strMo28810dt = c7762a.mo28810dt();
            C10710vf.m52546vf("lqmt", "saveCache start >>  rit: " + strMo28810dt + "  isUsing: " + z);
            final C7088k c7088kM28564vf = c7092ls.m28564vf();
            String strMo28151cp = c7088kM28564vf.mo28151cp();
            String strM55063a = m55063a(strMo28810dt, strMo28151cp);
            if (f51423mj.contains(strM55063a)) {
                return;
            }
            C10710vf.m52546vf("lqmt", "save-updateMemoryRecord start >>  rit: " + strMo28810dt + "  reqId: " + strMo28151cp);
            m55071vf(strM55063a, strMo28810dt, strMo28151cp, z ? 2 : 1);
            m55069vf(new Runnable() { // from class: com.byazt.zx.t.1
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C11217t.this.f51425z.m54067vf(strMo28810dt, new C11080mj.a(C8831vf.m41160a(c7092ls.m28563a().m28916t().toString()), c7088kM28564vf.m28181ed(), 1000 * c7088kM28564vf.m28411ty(), c7088kM28564vf.mo28151cp()), false, C11136po.m54508jq(c7088kM28564vf), c7088kM28564vf.m28149cj());
                    C10710vf.m52546vf("lqmt", "saveMeta >>  rit: " + strMo28810dt + " saveDb cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
            });
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.p826zx.AbstractC11218vf
    /* JADX INFO: renamed from: vf */
    public void mo55057vf(C10258mj c10258mj, final String str, AbstractC11218vf.vf vfVar, C11216i c11216i) {
        final C11080mj.a aVarM54061vf;
        if (str == null || vfVar == null) {
            return;
        }
        if (this.f51425z == null) {
            mo55053a();
        }
        this.f51443w = c11216i;
        C11080mj.a aVar = null;
        C10261w c10261w = null;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            m55065i();
            List<String> listM55067vf = m55067vf(str);
            StringBuilder sb = new StringBuilder("readcache start >>  rit: ");
            sb.append(str);
            sb.append("  usedReqIdList: ");
            sb.append(listM55067vf == null ? 0 : listM55067vf.size());
            C10710vf.m52546vf("lqmt", sb.toString());
            C11216i c11216i2 = this.f51443w;
            aVarM54061vf = this.f51425z.m54061vf(str, c11216i2 == null ? 0L : c11216i2.f51420vf, listM55067vf);
            try {
                C10710vf.m52546vf("lqmt", "readcache-getCacheMeta cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Throwable unused) {
                aVar = aVarM54061vf;
                aVarM54061vf = aVar;
            }
        } catch (Throwable unused2) {
        }
        if (aVarM54061vf == null) {
            C10710vf.m52546vf("lqmt", "readcache-cacheMeta: null ");
            if (c10258mj != null) {
                c10258mj.m50191dt(0);
                c10258mj.m50188a(1);
                c10258mj.m50199vf("no cache");
            }
            vfVar.mo40319vf();
            return;
        }
        String str2 = aVarM54061vf.f50812i;
        String strM55063a = m55063a(str, str2);
        C10710vf.m52546vf("lqmt", "readcache-mapkey: " + strM55063a);
        C11214a c11214a = f51423mj.get(strM55063a);
        if (c11214a != null && c11214a.f51406a > 1) {
            C10710vf.m52546vf("lqmt", "readcache-cacheRecord != null && cacheRecord.status > CACHE_STATUS_NOUSE");
            if (c10258mj != null) {
                c10258mj.m50191dt(0);
                c10258mj.m50188a(1);
                c10258mj.m50199vf("no cache");
            }
            vfVar.mo40319vf();
            return;
        }
        m55071vf(strM55063a, str, str2, 2);
        C7118vf c7118vf = C9394e.vf.m44471vf(new JSONObject(C8831vf.m41161t(aVarM54061vf.f50813t))).f41742y;
        C10261w c10261w2 = new C10261w(c7118vf, true);
        C7088k c7088k = (c7118vf == null || c7118vf.m28914a() == null || c7118vf.m28914a().isEmpty()) ? null : c7118vf.m28914a().get(0);
        if (c7088k != null) {
            c10261w2.mo50213vf(c7088k);
        }
        C10710vf.m52546vf("lqmt", "readcache-updateMemoryRecord start >>  rit: " + str + "  reqId: " + str2);
        if (C9285a.m43852vf().m43862t(c7088k) != 3) {
            c10261w = c10261w2;
        } else {
            c10261w2.mo50213vf((C7088k) null);
        }
        vfVar.mo40320vf(c10261w);
        boolean zM31762fo = C7462i.m31753vf().m31762fo();
        C10710vf.m52546vf("lqmt", "isSplashCacheRemoveChange: " + zM31762fo);
        if (zM31762fo) {
            return;
        }
        m55069vf(new Runnable() { // from class: com.byazt.zx.t.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    C11217t.this.f51425z.m54068vf(str, aVarM54061vf.f50812i);
                    C10710vf.m52546vf("lqmt", "readcache-deleteCacheMeta start >>  rit: " + str + "  reqId: " + aVarM54061vf.f50812i + "  cost: " + (System.currentTimeMillis() - jCurrentTimeMillis2));
                } catch (Exception unused3) {
                }
            }
        });
    }

    @Override // com.byazt.p826zx.AbstractC11218vf
    /* JADX INFO: renamed from: vf */
    public void mo55056vf(InterfaceC8934dt<C10256g, C10258mj> interfaceC8934dt, final C7088k c7088k, C7762a c7762a, boolean z) {
        final String strMo28810dt;
        String strMo28151cp;
        String strM55063a;
        if (c7088k == null || c7762a == null) {
            return;
        }
        if (this.f51425z == null) {
            mo55053a();
        }
        try {
            C10710vf.m52546vf("lqmt", "removeCache>> start ");
            strMo28810dt = c7762a.mo28810dt();
            strMo28151cp = c7088k.mo28151cp();
            strM55063a = m55063a(strMo28810dt, strMo28151cp);
        } catch (Throwable unused) {
        }
        if (this.f51440i.get()) {
            C10710vf.m52546vf("lqmt", "removeCache-mIsRemoveCacheAd: true");
            return;
        }
        this.f51440i.set(true);
        m55071vf(strM55063a, strMo28810dt, strMo28151cp, 3);
        C10710vf.m52546vf("lqmt", "removeCache-updateMemoryRecord: 完成");
        m55069vf(new Runnable() { // from class: com.byazt.zx.t.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C11217t.this.f51425z.m54068vf(strMo28810dt, c7088k.mo28151cp());
                    C10710vf.m52546vf("lqmt", "removeCache-deleteCacheMeta  rit: " + strMo28810dt + "  cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                } catch (Throwable unused2) {
                }
            }
        });
        if (interfaceC8934dt != null) {
            interfaceC8934dt.mo29813vf();
        }
    }

    @Override // com.byazt.p826zx.AbstractC11218vf
    /* JADX INFO: renamed from: vf */
    public void mo55058vf(String str, C7088k c7088k) {
        if (this.f51425z == null) {
            mo55053a();
        }
        if (this.f51425z != null) {
            this.f51425z.m54068vf(str, c7088k.mo28151cp());
        }
    }

    @Override // com.byazt.p826zx.AbstractC11218vf
    /* JADX INFO: renamed from: t */
    public void mo55054t() {
        if (this.f51425z == null) {
            mo55053a();
        }
        if (this.f51425z != null) {
            this.f51425z.m54064vf();
        }
    }

    @Override // com.byazt.p826zx.AbstractC11218vf
    /* JADX INFO: renamed from: vf */
    public void mo55059vf(String str, String str2, boolean z, boolean z2, Object obj) {
        if (m55072w() != 3 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return;
        }
        if (z2 || !z) {
            m55070vf(str, str2);
        } else {
            m55068vf(obj, str, str2);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m55069vf(final Runnable runnable) {
        if (C8075y.m36208vf()) {
            C10182i.m49719a(new AbstractRunnableC10183mj("") { // from class: com.byazt.zx.t.4
                @Override // java.lang.Runnable
                public void run() {
                    runnable.run();
                }
            });
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: vf */
    private List<String> m55067vf(String str) {
        List<String> list = f51424y.get(str);
        StringBuilder sb = new StringBuilder("getUsedReqIdList: list : ");
        sb.append(list == null ? 0 : list.size());
        C10710vf.m52546vf("lqmt", sb.toString());
        return list;
    }

    /* JADX INFO: renamed from: vf */
    private void m55071vf(String str, String str2, String str3, int i) {
        int iM55072w = m55072w();
        C10710vf.m52546vf("lqmt", "updateMemoryRecord>> start rit: " + str2 + ", status: " + i + ", cacheStrategyType: " + iM55072w);
        if (iM55072w != 3) {
            return;
        }
        f51423mj.put(str, new C11214a(str3, i, str2));
        if (i <= 1) {
            C10710vf.m52546vf("lqmt", "updateMemoryRecord>> :status <= CACHE_STATUS_NOUSE");
            return;
        }
        List<String> copyOnWriteArrayList = f51424y.get(str2);
        StringBuilder sb = new StringBuilder("updateMemoryRecord>>: list1 : ");
        sb.append(copyOnWriteArrayList == null ? 0 : copyOnWriteArrayList.size());
        C10710vf.m52546vf("lqmt", sb.toString());
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            copyOnWriteArrayList.add(str3);
        } else if (copyOnWriteArrayList.contains(str3)) {
            return;
        } else {
            copyOnWriteArrayList.add(str3);
        }
        C10710vf.m52546vf("lqmt", "updateMemoryRecord>>: list2 : " + copyOnWriteArrayList.size());
        f51424y.put(str2, copyOnWriteArrayList);
    }

    /* JADX INFO: renamed from: vf */
    private void m55068vf(Object obj, String str, String str2) {
        try {
            C11214a c11214a = f51423mj.get(m55063a(str, str2));
            if (c11214a != null && obj != null) {
                PhantomReference phantomReference = new PhantomReference(obj, f51422g);
                C10710vf.m52546vf("lqmt", c11214a.f51407t + "，uuid：" + c11214a.f51408vf + " watching");
                f51421fo.put(phantomReference, c11214a);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    private void m55065i() {
        if (m55072w() != 3) {
            return;
        }
        try {
            for (Reference<? extends Object> referencePoll = f51422g.poll(); referencePoll != null; referencePoll = f51422g.poll()) {
                C11214a c11214a = f51421fo.get(referencePoll);
                if (c11214a != null) {
                    m55070vf(c11214a.f51407t, c11214a.f51408vf);
                }
                f51421fo.remove(referencePoll);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m55070vf(String str, String str2) {
        f51423mj.remove(m55063a(str, str2));
        List<String> list = f51424y.get(str);
        StringBuilder sb = new StringBuilder("checkCaches>>: list1 : ");
        sb.append(list == null ? 0 : list.size());
        C10710vf.m52546vf("lqmt", sb.toString());
        if (list == null) {
            return;
        }
        C10710vf.m52546vf("lqmt", "checkCaches>>: rmCache : " + str2);
        list.remove(str2);
        f51424y.put(str, list);
    }

    /* JADX INFO: renamed from: w */
    private static int m55072w() {
        if (C7125y.m29027vf() == null) {
            return 1;
        }
        return C7125y.m29027vf().m29080dt();
    }

    /* JADX INFO: renamed from: a */
    private String m55063a(String str, String str2) {
        return str + str2;
    }
}
