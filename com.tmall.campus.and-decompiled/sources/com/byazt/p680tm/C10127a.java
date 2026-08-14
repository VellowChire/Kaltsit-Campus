package com.byazt.p680tm;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.p291bw.C7299a;
import com.byazt.p291bw.C7303vf;
import com.byazt.p300cg.C7343vf;
import com.byazt.p416ho.C8141vf;
import com.byazt.p420hs.C8155a;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p483kk.C8653i;
import com.byazt.p511lx.InterfaceC8873vf;
import com.byazt.p517md.C8908t;
import com.byazt.p551nt.C9234l;
import com.byazt.p551nt.C9244td;
import com.byazt.p576oz.C9424dt;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p622rc.C9712g;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.AbstractC10174z;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p791yk.C10923w;
import com.byazt.p811zh.InterfaceC11068vf;
import com.byazt.p822zs.C11182dt;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.tm.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1552, 63})
public class C10127a {

    /* JADX INFO: renamed from: cp */
    public Handler f45702cp;

    /* JADX INFO: renamed from: gn */
    public long f45711gn;

    /* JADX INFO: renamed from: h */
    public C10128vf f45712h;

    /* JADX INFO: renamed from: ju */
    public C9709a f45717ju;

    /* JADX INFO: renamed from: l */
    public AbstractC10174z f45719l;

    /* JADX INFO: renamed from: lg */
    public String f45720lg;

    /* JADX INFO: renamed from: qa */
    public InterfaceC11068vf f45731qa;

    /* JADX INFO: renamed from: vf */
    public SoftReference<Context> f45738vf;

    /* JADX INFO: renamed from: w */
    public AbstractC10288t f45739w;

    /* JADX INFO: renamed from: yz */
    public C11182dt.t f45744yz;

    /* JADX INFO: renamed from: z */
    public C10105a f45745z;

    /* JADX INFO: renamed from: a */
    public CopyOnWriteArrayList<AbstractC10288t> f45698a = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: t */
    public CopyOnWriteArrayList<AbstractC10288t> f45735t = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: dt */
    public CopyOnWriteArrayList<AbstractC10288t> f45704dt = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: i */
    public CopyOnWriteArrayList<AbstractC10288t> f45713i = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: cz */
    public final AtomicBoolean f45703cz = new AtomicBoolean(false);

    /* JADX INFO: renamed from: jq */
    public final AtomicBoolean f45715jq = new AtomicBoolean(false);

    /* JADX INFO: renamed from: tn */
    public final AtomicBoolean f45737tn = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f45701c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: ot */
    public volatile boolean f45727ot = false;

    /* JADX INFO: renamed from: mj */
    public Map<String, InterfaceC8873vf> f45723mj = new ConcurrentHashMap();

    /* JADX INFO: renamed from: y */
    public long f45742y = 0;

    /* JADX INFO: renamed from: p */
    public long f45728p = 0;

    /* JADX INFO: renamed from: e */
    public AtomicBoolean f45705e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: pw */
    public boolean f45730pw = false;

    /* JADX INFO: renamed from: ww */
    public boolean f45740ww = false;

    /* JADX INFO: renamed from: td */
    public boolean f45736td = false;

    /* JADX INFO: renamed from: mg */
    public final AtomicInteger f45722mg = new AtomicInteger(0);

    /* JADX INFO: renamed from: g */
    public Map<String, Object> f45710g = new ConcurrentHashMap();

    /* JADX INFO: renamed from: fo */
    public C9712g f45709fo = new C9712g();

    /* JADX INFO: renamed from: n */
    public int f45725n = 0;

    /* JADX INFO: renamed from: r */
    public String f45732r = null;

    /* JADX INFO: renamed from: s */
    public final AtomicBoolean f45733s = new AtomicBoolean(false);

    /* JADX INFO: renamed from: xj */
    public ConcurrentHashMap<String, C7299a> f45741xj = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: fj */
    public final JSONObject f45708fj = new JSONObject();

    /* JADX INFO: renamed from: po */
    public final AtomicInteger f45729po = new AtomicInteger(0);

    /* JADX INFO: renamed from: ab */
    public final AtomicInteger f45699ab = new AtomicInteger(0);

    /* JADX INFO: renamed from: mp */
    public final AtomicInteger f45724mp = new AtomicInteger(0);

    /* JADX INFO: renamed from: f */
    public final AtomicInteger f45707f = new AtomicInteger(0);

    /* JADX INFO: renamed from: m */
    public final AtomicInteger f45721m = new AtomicInteger(0);

    /* JADX INFO: renamed from: k */
    public final AtomicInteger f45718k = new AtomicInteger(0);

    /* JADX INFO: renamed from: bp */
    public final AtomicInteger f45700bp = new AtomicInteger(0);

    /* JADX INFO: renamed from: oi */
    public final AtomicInteger f45726oi = new AtomicInteger(0);

    /* JADX INFO: renamed from: sh */
    public final AtomicInteger f45734sh = new AtomicInteger(0);

    /* JADX INFO: renamed from: yq */
    public final AtomicInteger f45743yq = new AtomicInteger(0);

    /* JADX INFO: renamed from: em */
    public final AtomicInteger f45706em = new AtomicInteger(0);

    /* JADX INFO: renamed from: if */
    public final AtomicInteger f45714if = new AtomicInteger(0);

    /* JADX INFO: renamed from: jr */
    public final AtomicInteger f45716jr = new AtomicInteger(0);

    private C10127a() {
    }

    /* JADX INFO: renamed from: vf */
    public static C10127a m49337vf(SoftReference<Context> softReference, C10105a c10105a, InterfaceC11068vf interfaceC11068vf) {
        C10127a c10127a = new C10127a();
        C9709a c9709aM41518vf = C8155a.m36855a().m41518vf(c10105a.mo49178c(), c10105a.mo49221tn(), 100);
        c10105a.m49225vf(c9709aM41518vf);
        c10127a.f45745z = c10105a;
        c10127a.f45717ju = c9709aM41518vf;
        if (c9709aM41518vf != null) {
            c10127a.f45710g.put("render_control", Integer.valueOf(c9709aM41518vf.m46586dt()));
        }
        c10127a.f45745z.mo49182dt(C8155a.m36855a().m41499o());
        c10127a.f45745z.mo49174a(C8155a.m36855a().m41488ju());
        c10127a.f45745z.mo49224vf(C8908t.m41605w());
        c10127a.f45745z.mo49227vf(C8908t.m41593i());
        c10127a.f45745z.mo49218t(C11182dt.m54866vf().m54876a(c10127a.f45745z.mo49178c(), C8155a.m36855a().m41499o()));
        c10127a.f45709fo.f43695t = C8155a.m36855a().m41488ju();
        c10127a.f45738vf = softReference;
        c10127a.f45731qa = interfaceC11068vf;
        c10127a.f45712h = new C10128vf();
        return c10127a;
    }

    /* JADX INFO: renamed from: vf */
    public String m49392vf(AbstractC10288t abstractC10288t) {
        if (abstractC10288t == null) {
            return "r_" + this.f45707f.incrementAndGet();
        }
        if (abstractC10288t.isNormalAd()) {
            return "r_" + this.f45707f.incrementAndGet();
        }
        if (abstractC10288t.isPAd()) {
            return "p_r_" + this.f45729po.incrementAndGet();
        }
        if (abstractC10288t.isServerBiddingAd()) {
            return "sb_r_" + this.f45743yq.incrementAndGet();
        }
        if (abstractC10288t.isClientBiddingAd()) {
            return "cb_r_" + this.f45700bp.incrementAndGet();
        }
        return "r_" + this.f45707f.incrementAndGet();
    }

    /* JADX INFO: renamed from: a */
    public String m49347a(AbstractC10288t abstractC10288t) {
        if (abstractC10288t == null) {
            return "f_" + this.f45721m.incrementAndGet();
        }
        if (abstractC10288t.isNormalAd()) {
            return "f_" + this.f45721m.incrementAndGet();
        }
        if (abstractC10288t.isPAd()) {
            return "p_f_" + this.f45699ab.incrementAndGet();
        }
        if (abstractC10288t.isServerBiddingAd()) {
            return "sb_f_" + this.f45706em.incrementAndGet();
        }
        if (abstractC10288t.isClientBiddingAd()) {
            return "cb_f_" + this.f45726oi.incrementAndGet();
        }
        return "f_" + this.f45721m.incrementAndGet();
    }

    /* JADX INFO: renamed from: t */
    public String m49385t(AbstractC10288t abstractC10288t) {
        if (abstractC10288t == null) {
            return "fa_" + this.f45718k.incrementAndGet();
        }
        if (abstractC10288t.isNormalAd()) {
            return "fa_" + this.f45718k.incrementAndGet();
        }
        if (abstractC10288t.isPAd()) {
            return "p_fa_" + this.f45724mp.incrementAndGet();
        }
        if (abstractC10288t.isServerBiddingAd()) {
            return "sb_fa_" + this.f45714if.incrementAndGet();
        }
        if (abstractC10288t.isClientBiddingAd()) {
            return "cb_fa_" + this.f45734sh.incrementAndGet();
        }
        return "fa_" + this.f45718k.incrementAndGet();
    }

    /* JADX INFO: renamed from: vf */
    public String m49391vf(C9711fo c9711fo) {
        if (c9711fo == null) {
            return "r_" + this.f45707f.incrementAndGet();
        }
        if (c9711fo.m46677ab()) {
            return "r_" + this.f45707f.incrementAndGet();
        }
        if (c9711fo.m46733xj()) {
            return "p_r_" + this.f45729po.incrementAndGet();
        }
        if (c9711fo.m46714r()) {
            return "sb_r_" + this.f45743yq.incrementAndGet();
        }
        if (c9711fo.m46715s()) {
            return "cb_r_" + this.f45700bp.incrementAndGet();
        }
        return "r_" + this.f45707f.incrementAndGet();
    }

    /* JADX INFO: renamed from: a */
    public String m49346a(C9711fo c9711fo) {
        if (c9711fo == null) {
            return "f_" + this.f45721m.incrementAndGet();
        }
        if (c9711fo.m46677ab()) {
            return "f_" + this.f45721m.incrementAndGet();
        }
        if (c9711fo.m46733xj()) {
            return "p_f_" + this.f45699ab.incrementAndGet();
        }
        if (c9711fo.m46714r()) {
            return "sb_f_" + this.f45706em.incrementAndGet();
        }
        if (c9711fo.m46715s()) {
            return "cb_f_" + this.f45726oi.incrementAndGet();
        }
        return "f_" + this.f45721m.incrementAndGet();
    }

    /* JADX INFO: renamed from: t */
    public String m49384t(C9711fo c9711fo) {
        if (c9711fo == null) {
            return "fa_" + this.f45718k.incrementAndGet();
        }
        if (c9711fo.m46677ab()) {
            return "fa_" + this.f45718k.incrementAndGet();
        }
        if (c9711fo.m46733xj()) {
            return "p_fa_" + this.f45724mp.incrementAndGet();
        }
        if (c9711fo.m46714r()) {
            return "sb_fa_" + this.f45714if.incrementAndGet();
        }
        if (c9711fo.m46715s()) {
            return "cb_fa_" + this.f45734sh.incrementAndGet();
        }
        return "fa_" + this.f45718k.incrementAndGet();
    }

    /* JADX INFO: renamed from: vf */
    public AtomicInteger m49394vf() {
        return this.f45716jr;
    }

    /* JADX INFO: renamed from: vf */
    public void m49395vf(int i) {
        this.f45725n = i;
    }

    /* JADX INFO: renamed from: a */
    public String m49345a() {
        return this.f45732r;
    }

    /* JADX INFO: renamed from: t */
    public JSONObject m49386t() {
        return this.f45708fj;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m49359dt() {
        return this.f45703cz.get();
    }

    /* JADX INFO: renamed from: i */
    public boolean m49368i() {
        return this.f45715jq.get();
    }

    /* JADX INFO: renamed from: w */
    public boolean m49407w() {
        return this.f45737tn.get();
    }

    /* JADX INFO: renamed from: mj */
    public boolean m49374mj() {
        C9709a c9709a = this.f45717ju;
        return c9709a != null && c9709a.m46644vf() == 1;
    }

    /* JADX INFO: renamed from: vf */
    public void m49403vf(final String str) {
        C8653i.m40019dt(new Runnable() { // from class: com.byazt.tm.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (C10127a.this.f45731qa != null) {
                    C10127a.this.f45731qa.mo31411vf(str);
                }
            }
        });
    }

    /* JADX INFO: renamed from: dt */
    public void m49356dt(C9711fo c9711fo) {
        Map<String, Object> mapM46660y;
        if (this.f45701c.get()) {
            return;
        }
        List<AbstractC10288t> listM49393vf = m49393vf(true);
        if (listM49393vf.size() < this.f45745z.mo49184e()) {
            return;
        }
        this.f45701c.set(true);
        if (c9711fo != null) {
            this.f45732r = c9711fo.m46698jq();
        }
        int iMo49184e = listM49393vf.size() > this.f45745z.mo49184e() ? this.f45745z.mo49184e() : listM49393vf.size();
        C9709a c9709a = this.f45717ju;
        if (c9709a != null) {
            mapM46660y = c9709a.m46660y();
            mapM46660y.put("has_serverBidding", Boolean.valueOf(this.f45717ju.m46633r()));
        } else {
            mapM46660y = null;
        }
        C10105a c10105a = this.f45745z;
        AbstractC10288t abstractC10288t = this.f45739w;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f45742y;
        int iM49331k = m49331k();
        int iM49344a = m49344a(this.f45712h.m49437z());
        C9709a c9709a2 = this.f45717ju;
        C10923w.m53339vf(mapM46660y, c10105a, abstractC10288t, jElapsedRealtime, iM49331k, iM49344a, 0, c9709a2 != null ? c9709a2.m46592em() : null, iMo49184e, this.f45725n, this.f45717ju, this.f45708fj);
        C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(this.f45717ju) + "广告加载成功！给外部回调：invokeAdQuickLoadSuccessOnMainUI........P.size:" + m49412z().size() + "   bidding.size:" + m49366h().size() + "   normal.size:" + m49371l().size());
        C8653i.m40024t(new Runnable() { // from class: com.byazt.tm.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (C10127a.this.f45731qa != null) {
                    C10127a.this.f45731qa.mo31402mj();
                }
            }
        });
        m49328bp();
    }

    /* JADX INFO: renamed from: y */
    public void m49410y() {
        Map<String, Object> map;
        C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(this.f45717ju) + " v2 load done..........s:" + m49359dt() + "  f:" + m49368i() + "     p.size" + m49412z().size() + "   bidding.size:" + m49366h().size() + "   normal.size:" + m49371l().size() + "   underNormal.size:" + m49370ju().size());
        if (m49359dt() || m49368i()) {
            return;
        }
        this.f45703cz.set(true);
        Handler handler = this.f45702cp;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        List<AbstractC10288t> listM49393vf = m49393vf(false);
        m49336t(listM49393vf);
        if (!this.f45745z.m49207o() && !this.f45740ww) {
            C9424dt.m44997vf(this.f45717ju, !C9244td.m43602a(listM49393vf) ? listM49393vf.get(0).getCpm() : 0.0d, this.f45745z.mo49178c(), this.f45745z.mo49221tn());
        }
        if (m49408ww()) {
            m49342w(true);
            return;
        }
        if (this.f45701c.get()) {
            return;
        }
        int iMo49184e = listM49393vf.size() > this.f45745z.mo49184e() ? this.f45745z.mo49184e() : listM49393vf.size();
        C9709a c9709a = this.f45717ju;
        if (c9709a != null) {
            Map<String, Object> mapM46660y = c9709a.m46660y();
            mapM46660y.put("has_serverBidding", Boolean.valueOf(this.f45717ju.m46633r()));
            map = mapM46660y;
        } else {
            map = null;
        }
        if (!m49380pw()) {
            C10105a c10105a = this.f45745z;
            AbstractC10288t abstractC10288t = this.f45739w;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f45742y;
            int iM49331k = m49331k();
            int iM49344a = m49344a(this.f45712h.m49437z());
            C9709a c9709a2 = this.f45717ju;
            C10923w.m53339vf(map, c10105a, abstractC10288t, jElapsedRealtime, iM49331k, iM49344a, 0, c9709a2 != null ? c9709a2.m46592em() : null, iMo49184e, this.f45725n, this.f45717ju, this.f45708fj);
        }
        C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(this.f45717ju) + "广告加载成功！给外部回调：invokeAdLoadSuccessOnMainUI........P.size:" + m49412z().size() + "   bidding.size:" + m49366h().size() + "   normal.size:" + m49371l().size());
        C8653i.m40024t(new Runnable() { // from class: com.byazt.tm.a.3
            @Override // java.lang.Runnable
            public void run() {
                if (C10127a.this.f45731qa != null) {
                    C10127a.this.f45731qa.mo31402mj();
                }
            }
        });
        m49328bp();
    }

    /* JADX INFO: renamed from: vf */
    public void m49404vf(List<AbstractC10288t> list) {
        if (m49374mj() && this.f45701c.get()) {
            m49336t(list);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m49336t(List<AbstractC10288t> list) {
        ArrayList arrayList;
        if (this.f45733s.get()) {
            return;
        }
        this.f45733s.set(true);
        if ((!m49408ww() && (m49408ww() || this.f45740ww)) || this.f45717ju == null || this.f45745z.m49207o()) {
            return;
        }
        if (this.f45717ju.m46633r() || this.f45717ju.m46634s()) {
            ArrayList arrayList2 = null;
            AbstractC10288t abstractC10288t = list.size() > 0 ? list.get(0) : null;
            int iMo49184e = this.f45745z.mo49184e();
            if (iMo49184e > 1) {
                ArrayList arrayList3 = new ArrayList();
                for (int i = 1; i < iMo49184e; i++) {
                    if (i < list.size()) {
                        arrayList3.add(list.get(i));
                    }
                }
                if (list.size() > iMo49184e) {
                    arrayList2 = new ArrayList();
                    while (iMo49184e < list.size()) {
                        AbstractC10288t abstractC10288t2 = list.get(iMo49184e);
                        if (abstractC10288t2 != null && abstractC10288t2.isServerBiddingAd()) {
                            arrayList2.add(abstractC10288t2);
                        }
                        iMo49184e++;
                    }
                }
                arrayList = arrayList2;
                arrayList2 = arrayList3;
            } else {
                arrayList = null;
            }
            C10923w.m53329vf(abstractC10288t, this.f45745z, arrayList2, arrayList);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m49398vf(C7303vf c7303vf) {
        Handler handler;
        if (c7303vf == null) {
            c7303vf = new C7303vf(DXError.DXERROR_ROUTER_CREATE_VIEW_EXCEPTION, C7303vf.m30599vf(DXError.DXERROR_ROUTER_CREATE_VIEW_EXCEPTION));
        }
        if ((!C8141vf.m36749vf(this.f45717ju) || c7303vf.f30746vf != 10003) && (handler = this.f45702cp) != null) {
            handler.removeCallbacksAndMessages(null);
        }
        if (m49359dt() || m49368i() || this.f45701c.get()) {
            return;
        }
        this.f45715jq.set(true);
        m49352ab().f43694i = true;
        if (!m49380pw()) {
            C10923w.m53307vf(this.f45745z, c7303vf, this.f45709fo.f43696vf);
        }
        if (m49408ww()) {
            m49342w(false);
            return;
        }
        C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(this.f45717ju) + "广告加载失败！给外部回调：invokeAdLoadFailCallbackOnMainUI...... error Code = " + c7303vf.f30746vf + " error Message = " + c7303vf.f30742a);
        final C7303vf c7303vfM43533vf = C9234l.m43533vf(this.f45745z, c7303vf, m49411yz());
        C8653i.m40024t(new Runnable() { // from class: com.byazt.tm.a.4
            @Override // java.lang.Runnable
            public void run() {
                if (C10127a.this.f45731qa != null) {
                    C10127a.this.f45731qa.mo31390a(c7303vfM43533vf);
                }
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public void m49364g() {
        if (m49408ww() || m49368i() || m49407w()) {
            return;
        }
        if (m49359dt() || this.f45701c.get()) {
            C10105a c10105a = this.f45745z;
            if (c10105a != null && (c10105a.mo49221tn() == 7 || this.f45745z.mo49221tn() == 8 || this.f45745z.mo49221tn() == 10)) {
                C8651a.m40005t(MediationConstant.TAG, C8652dt.m40013vf(this.f45717ju) + "广告缓存成功！给外部回调：invokeAdVideoCacheOnMainUI........");
                C10923w.m53309vf(this.f45745z, m49372lg(), SystemClock.elapsedRealtime() - m49362fj());
            }
            this.f45737tn.set(true);
            C8653i.m40024t(new Runnable() { // from class: com.byazt.tm.a.5
                @Override // java.lang.Runnable
                public void run() {
                    if (C10127a.this.f45731qa != null) {
                        C10127a.this.f45731qa.mo31414y();
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m49405vf(final List<AbstractC10288t> list, final C7303vf c7303vf) {
        C9709a c9709a = this.f45717ju;
        if (c9709a == null || !c9709a.m46617lg()) {
            return;
        }
        if (m49363fo()) {
            c7303vf = new C7303vf(41044, C7303vf.m30599vf(41044));
            list = null;
        }
        if (m49408ww()) {
            return;
        }
        if (!C9244td.m43603vf(list)) {
            C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(this.f45717ju) + "单个广告加载完成！给外部回调：invokeSingleAdLoadCallbackUI......");
            for (AbstractC10288t abstractC10288t : list) {
                C8651a.m40000a(MediationConstant.TAG, C8652dt.m40015vf(this.f45745z.mo49178c(), AtomString.ATOM_EXT_fill) + "AdNetWorkName[" + abstractC10288t.getAdNetWorkName() + "] AdUnitId[" + abstractC10288t.getAdNetworkSlotId() + "]  请求成功 (loadSort=" + abstractC10288t.getLoadSort() + ",showSort=" + abstractC10288t.getShowSort() + ")");
            }
        }
        if (c7303vf != null) {
            C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(this.f45717ju) + "单个广告加载失败！给外部回调：invokeSingleAdLoadCallbackUI...... errorCode:" + c7303vf.f30746vf + "  errorMsg:" + c7303vf.f30742a);
        }
        C8653i.m40024t(new Runnable() { // from class: com.byazt.tm.a.6
            @Override // java.lang.Runnable
            public void run() {
                if (C10127a.this.f45731qa != null) {
                    C10127a.this.f45731qa.mo31413vf(list, c7303vf);
                }
            }
        });
    }

    /* JADX INFO: renamed from: fo */
    public boolean m49363fo() {
        return this.f45727ot;
    }

    /* JADX INFO: renamed from: z */
    public CopyOnWriteArrayList<AbstractC10288t> m49412z() {
        return this.f45713i;
    }

    /* JADX INFO: renamed from: l */
    public CopyOnWriteArrayList<AbstractC10288t> m49371l() {
        return this.f45698a;
    }

    /* JADX INFO: renamed from: ju */
    public CopyOnWriteArrayList<AbstractC10288t> m49370ju() {
        return this.f45735t;
    }

    /* JADX INFO: renamed from: h */
    public CopyOnWriteArrayList<AbstractC10288t> m49366h() {
        return this.f45704dt;
    }

    /* JADX INFO: renamed from: lg */
    public AbstractC10288t m49372lg() {
        return this.f45739w;
    }

    /* JADX INFO: renamed from: dt */
    public void m49357dt(AbstractC10288t abstractC10288t) {
        this.f45739w = abstractC10288t;
    }

    /* JADX INFO: renamed from: qa */
    public C9709a m49381qa() {
        return this.f45717ju;
    }

    /* JADX INFO: renamed from: vf */
    public void m49399vf(C9709a c9709a) {
        this.f45717ju = c9709a;
    }

    /* JADX INFO: renamed from: cz */
    public C10128vf m49355cz() {
        return this.f45712h;
    }

    /* JADX INFO: renamed from: a */
    public void m49350a(List<AbstractC10288t> list) {
        AbstractC10288t abstractC10288t;
        if (C9244td.m43603vf(list) || (abstractC10288t = list.get(0)) == null) {
            return;
        }
        if (abstractC10288t.isPAd()) {
            this.f45713i.addAll(list);
            return;
        }
        if (abstractC10288t.isNormalAd()) {
            this.f45698a.addAll(list);
        } else if (abstractC10288t.isServerBiddingAd() || abstractC10288t.isClientBiddingAd() || abstractC10288t.isMultiBiddingAd()) {
            this.f45704dt.addAll(list);
        }
    }

    /* JADX INFO: renamed from: jq */
    public boolean m49369jq() {
        int size = this.f45713i.size();
        C10105a c10105a = this.f45745z;
        return size >= (c10105a != null ? c10105a.mo49184e() : 1);
    }

    /* JADX INFO: renamed from: tn */
    public boolean m49390tn() {
        int size = this.f45713i.size() + this.f45698a.size();
        C10105a c10105a = this.f45745z;
        return size >= (c10105a != null ? c10105a.mo49184e() : 1);
    }

    /* JADX INFO: renamed from: c */
    public boolean m49353c() {
        int size = this.f45713i.size() + this.f45698a.size() + this.f45704dt.size();
        C10105a c10105a = this.f45745z;
        return size >= (c10105a != null ? c10105a.mo49184e() : 1);
    }

    /* JADX INFO: renamed from: ot */
    public boolean m49377ot() {
        return !this.f45717ju.m46634s() || this.f45712h.m49421i(-100) || this.f45712h.m49434w();
    }

    /* JADX INFO: renamed from: m */
    private boolean m49332m() {
        return !this.f45717ju.m46633r() || this.f45712h.m49421i(0) || this.f45712h.m49424mj();
    }

    /* JADX INFO: renamed from: cp */
    public boolean m49354cp() {
        return m49377ot() && m49332m();
    }

    /* JADX INFO: renamed from: p */
    public C10105a m49378p() {
        return this.f45745z;
    }

    public Context getContext() {
        return this.f45738vf.get();
    }

    /* JADX INFO: renamed from: vf */
    public List<AbstractC10288t> m49393vf(boolean z) {
        ArrayList arrayList = new ArrayList();
        if (!C9244td.m43603vf(this.f45698a)) {
            arrayList.addAll(this.f45698a);
        }
        if (!C9244td.m43603vf(this.f45704dt)) {
            arrayList.addAll(this.f45704dt);
        }
        C8908t.m41602vf(arrayList, z ? C8908t.m41589a() : C8908t.m41598vf());
        if (!C9244td.m43603vf(this.f45713i)) {
            C8908t.m41602vf(this.f45713i, (Comparator<AbstractC10288t>) null);
            arrayList.addAll(0, this.f45713i);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            AbstractC10288t abstractC10288t = (AbstractC10288t) arrayList.get(i);
            abstractC10288t.getCpm();
            abstractC10288t.getStrategyCpm();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public Map<String, InterfaceC8873vf> m49360e() {
        return this.f45723mj;
    }

    /* JADX INFO: renamed from: pw */
    public boolean m49380pw() {
        return this.f45736td;
    }

    /* JADX INFO: renamed from: a */
    public void m49351a(boolean z) {
        this.f45736td = z;
    }

    /* JADX INFO: renamed from: ww */
    public boolean m49408ww() {
        return this.f45730pw;
    }

    /* JADX INFO: renamed from: t */
    public void m49388t(boolean z) {
        this.f45730pw = z;
    }

    /* JADX INFO: renamed from: dt */
    public void m49358dt(boolean z) {
        this.f45740ww = z;
    }

    /* JADX INFO: renamed from: td */
    public ConcurrentHashMap<String, C7299a> m49389td() {
        return this.f45741xj;
    }

    /* JADX INFO: renamed from: vf */
    public void m49406vf(ConcurrentHashMap<String, C7299a> concurrentHashMap) {
        this.f45741xj = concurrentHashMap;
    }

    /* JADX INFO: renamed from: yz */
    public List<C7299a> m49411yz() {
        C7299a value;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, C7299a> entry : m49389td().entrySet()) {
            if (entry != null && (value = entry.getValue()) != null && !TextUtils.equals("广告加载成功", value.m30555w()) && !TextUtils.equals("广告请求中", value.m30555w())) {
                arrayList.add(value);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public void m49402vf(C11182dt.t tVar) {
        this.f45744yz = tVar;
    }

    /* JADX INFO: renamed from: mg */
    public int m49373mg() {
        return this.f45722mg.get();
    }

    /* JADX INFO: renamed from: gn */
    public void m49365gn() {
        this.f45722mg.incrementAndGet();
    }

    /* JADX INFO: renamed from: vf */
    public void m49396vf(long j) {
        this.f45711gn = j;
    }

    /* JADX INFO: renamed from: n */
    public long m49376n() {
        return this.f45711gn;
    }

    /* JADX INFO: renamed from: r */
    public Map<String, Object> m49382r() {
        return this.f45710g;
    }

    /* JADX INFO: renamed from: s */
    public AbstractC10174z m49383s() {
        return this.f45719l;
    }

    /* JADX INFO: renamed from: vf */
    public void m49401vf(AbstractC10174z abstractC10174z) {
        this.f45719l = abstractC10174z;
    }

    /* JADX INFO: renamed from: vf */
    public void m49397vf(Handler handler) {
        this.f45702cp = handler;
    }

    /* JADX INFO: renamed from: xj */
    public long m49409xj() {
        return this.f45742y;
    }

    /* JADX INFO: renamed from: a */
    public void m49348a(long j) {
        this.f45742y = j;
    }

    /* JADX INFO: renamed from: fj */
    public long m49362fj() {
        return this.f45728p;
    }

    /* JADX INFO: renamed from: t */
    public void m49387t(long j) {
        this.f45728p = j;
    }

    /* JADX INFO: renamed from: po */
    public boolean m49379po() {
        return this.f45705e.get();
    }

    /* JADX INFO: renamed from: i */
    public void m49367i(boolean z) {
        this.f45705e.set(z);
    }

    /* JADX INFO: renamed from: ab */
    public C9712g m49352ab() {
        return this.f45709fo;
    }

    /* JADX INFO: renamed from: vf */
    public void m49400vf(C9712g c9712g) {
        this.f45709fo = c9712g;
    }

    /* JADX INFO: renamed from: mp */
    public String m49375mp() {
        return this.f45720lg;
    }

    /* JADX INFO: renamed from: a */
    public void m49349a(String str) {
        this.f45720lg = str;
    }

    /* JADX INFO: renamed from: f */
    public void m49361f() {
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.tm.a.7
            @Override // java.lang.Runnable
            public void run() {
                C10127a.this.f45727ot = true;
                CopyOnWriteArrayList<AbstractC10288t> copyOnWriteArrayList = C10127a.this.f45698a;
                if (copyOnWriteArrayList != null) {
                    copyOnWriteArrayList.clear();
                }
                CopyOnWriteArrayList<AbstractC10288t> copyOnWriteArrayList2 = C10127a.this.f45735t;
                if (copyOnWriteArrayList2 != null) {
                    copyOnWriteArrayList2.clear();
                }
                CopyOnWriteArrayList<AbstractC10288t> copyOnWriteArrayList3 = C10127a.this.f45704dt;
                if (copyOnWriteArrayList3 != null) {
                    copyOnWriteArrayList3.clear();
                }
                CopyOnWriteArrayList<AbstractC10288t> copyOnWriteArrayList4 = C10127a.this.f45713i;
                if (copyOnWriteArrayList4 != null) {
                    copyOnWriteArrayList4.clear();
                }
                if (C10127a.this.f45702cp != null) {
                    C10127a.this.f45702cp.removeCallbacksAndMessages(null);
                }
                C10127a.this.f45712h.m49422l();
                C10127a.this.f45719l = null;
                if (C10127a.this.f45715jq.get() || C10127a.this.f45703cz.get()) {
                    return;
                }
                C10127a.this.m49398vf(new C7343vf(41044, C7303vf.m30599vf(41044)));
            }
        });
    }

    /* JADX INFO: renamed from: k */
    private int m49331k() {
        List<C9711fo> list;
        C9709a c9709a = this.f45717ju;
        int size = 0;
        if (c9709a == null) {
            return 0;
        }
        Map<Integer, List<C9711fo>> mapM46664yz = c9709a.m46664yz();
        if (mapM46664yz != null && mapM46664yz.size() != 0) {
            ArrayList<Integer> arrayList = new ArrayList();
            arrayList.addAll(mapM46664yz.keySet());
            for (Integer num : arrayList) {
                if (this.f45712h.m49426t(num.intValue()) && (list = mapM46664yz.get(num)) != null) {
                    size += list.size();
                }
            }
        }
        return size;
    }

    /* JADX INFO: renamed from: a */
    public int m49344a(int i) {
        if (this.f45712h.m49427vf() == null) {
            return -1;
        }
        return this.f45712h.m49427vf().indexOf(Integer.valueOf(i)) + 1;
    }

    /* JADX INFO: renamed from: bp */
    private void m49328bp() {
        if (m49408ww() || m49368i() || m49407w()) {
            return;
        }
        if (m49359dt() || this.f45701c.get()) {
            if (m49334oi()) {
                m49364g();
            } else {
                final long jM41517vf = C8155a.m36855a().m41517vf(this.f45745z.mo49221tn(), this.f45745z.mo49178c());
                C8653i.m40031vf(new Runnable() { // from class: com.byazt.tm.a.8
                    @Override // java.lang.Runnable
                    public void run() {
                        C8651a.m40005t(MediationConstant.TAG, C8652dt.m40013vf(C10127a.this.f45717ju) + "m-sdk----设置 cacheTimeout 已到时间【" + jM41517vf + "】，给外部invokeAdVideoCache ...");
                        C10127a.this.m49364g();
                    }
                }, jM41517vf);
            }
        }
    }

    /* JADX INFO: renamed from: oi */
    private boolean m49334oi() {
        if (m49412z() != null) {
            Iterator<AbstractC10288t> it = m49412z().iterator();
            while (it.hasNext()) {
                if (it.next().isCacheSuccess()) {
                    return true;
                }
            }
        }
        if (m49366h() != null) {
            Iterator<AbstractC10288t> it2 = m49366h().iterator();
            while (it2.hasNext()) {
                if (it2.next().isCacheSuccess()) {
                    return true;
                }
            }
        }
        if (m49371l() == null) {
            return false;
        }
        Iterator<AbstractC10288t> it3 = m49371l().iterator();
        while (it3.hasNext()) {
            if (it3.next().isCacheSuccess()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    private void m49342w(final boolean z) {
        C8653i.m40030vf(new Runnable() { // from class: com.byazt.tm.a.9
            @Override // java.lang.Runnable
            public void run() {
                if (C10127a.this.f45744yz != null) {
                    C10127a.this.f45744yz.mo50943vf(C10127a.this.f45745z.mo49178c(), z, 0, null);
                }
            }
        });
    }
}
