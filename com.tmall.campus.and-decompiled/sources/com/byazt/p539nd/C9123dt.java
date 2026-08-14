package com.byazt.p539nd;

import android.os.Bundle;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4556f;
import com.byazt.kow.C8666dt;
import com.byazt.p271az.C7058a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7101oi;
import com.byazt.p271az.C7118vf;
import com.byazt.p271az.C7125y;
import com.byazt.p364fe.C7762a;
import com.byazt.p399gv.C8075y;
import com.byazt.p417hp.C8147w;
import com.byazt.p481ki.C8625vf;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9405mj;
import com.byazt.p575oy.InterfaceC9408p;
import com.byazt.p585pi.AbstractC9479a;
import com.byazt.p585pi.AbstractC9482vf;
import com.byazt.p585pi.C9481t;
import com.byazt.p585pi.RunnableC9480dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p722vm.AbstractC10343vf;
import com.byazt.zmq.C11105vf;
import com.byazt.zmq.InterfaceC11106w;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.nd.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 24, 71})
public class C9123dt<T> extends C9122a {

    /* JADX INFO: renamed from: a */
    public final long f40452a;

    /* JADX INFO: renamed from: com.byazt.nd.dt$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo42880vf(boolean z);
    }

    public C9123dt(int i) {
        super(i);
        this.f40452a = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: vf */
    public void m42879vf(final C7762a c7762a, final C7101oi c7101oi, final InterfaceC9124i<T> interfaceC9124i) {
        C8075y.m36202i(new Runnable() { // from class: com.byazt.nd.dt.1
            @Override // java.lang.Runnable
            public void run() {
                C9123dt.this.m42856a(c7762a, c7101oi, new C9128w(interfaceC9124i));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m42856a(C7762a c7762a, C7101oi c7101oi, InterfaceC9124i<T> interfaceC9124i) {
        if (c7762a == null) {
            return;
        }
        int iM42861t = m42861t();
        if (c7101oi.f29427c) {
            iM42861t = 0;
        }
        int i = C7125y.m29028vf(this.f40451vf).m29092vf("load_only_online", new C7125y.a.vf().m29043vf(c7762a).m29046vf()) ? 0 : iM42861t;
        c7762a.mo28810dt();
        if (i == 0) {
            m42858dt(c7762a, interfaceC9124i, c7101oi);
            return;
        }
        if (i == 1) {
            m42866vf(c7762a, interfaceC9124i, c7101oi);
            return;
        }
        if (i == 2) {
            m42857a(c7762a, interfaceC9124i, c7101oi);
            return;
        }
        if (i == 3) {
            m42862t(c7762a, interfaceC9124i, c7101oi);
            return;
        }
        if (i == 4) {
            m42859i(c7762a, interfaceC9124i, c7101oi);
        } else if (i == 5) {
            m42860mj(c7762a, interfaceC9124i, c7101oi);
        } else {
            C8826qa.m41125dt("cache_tag", "仅实时：走到了兜底逻辑，预期不会走到！！！");
            m42858dt(c7762a, interfaceC9124i, c7101oi);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m42866vf(final C7762a c7762a, final InterfaceC9124i<T> interfaceC9124i, final C7101oi c7101oi) {
        final AbstractC9482vf abstractC9482vf = new AbstractC9482vf(interfaceC9124i, m42853vf()) { // from class: com.byazt.nd.dt.6
            @Override // com.byazt.p585pi.AbstractC9482vf
            /* JADX INFO: renamed from: vf */
            public void mo42881vf() {
                C9123dt.this.m42867vf(c7762a, interfaceC9124i, c7101oi, this);
            }
        };
        m42869vf(c7762a, interfaceC9124i, c7101oi.f29439mj == 2, abstractC9482vf, 0L, new vf() { // from class: com.byazt.nd.dt.7
            @Override // com.byazt.p539nd.C9123dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo42880vf(boolean z) {
                if (z) {
                    return;
                }
                abstractC9482vf.mo45331vf(false);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m42857a(C7762a c7762a, InterfaceC9124i<T> interfaceC9124i, C7101oi c7101oi) {
        final RunnableC9480dt runnableC9480dt = new RunnableC9480dt(interfaceC9124i, m42853vf(), this.f40451vf, c7762a.mo28810dt());
        runnableC9480dt.m45335vf();
        m42867vf(c7762a, interfaceC9124i, c7101oi, runnableC9480dt);
        m42869vf(c7762a, interfaceC9124i, c7101oi.f29439mj == 2, runnableC9480dt, 0L, new vf() { // from class: com.byazt.nd.dt.8
            @Override // com.byazt.p539nd.C9123dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo42880vf(boolean z) {
                runnableC9480dt.mo45331vf(true);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    private void m42862t(C7762a c7762a, InterfaceC9124i<T> interfaceC9124i, C7101oi c7101oi) {
        final C9481t c9481t = new C9481t(interfaceC9124i, m42853vf());
        m42867vf(c7762a, interfaceC9124i, c7101oi, c9481t);
        m42869vf(c7762a, interfaceC9124i, c7101oi.f29439mj == 2, c9481t, 0L, new vf() { // from class: com.byazt.nd.dt.9
            @Override // com.byazt.p539nd.C9123dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo42880vf(boolean z) {
                if (z) {
                    return;
                }
                c9481t.mo45331vf(false);
            }
        });
    }

    /* JADX INFO: renamed from: dt */
    private void m42858dt(C7762a c7762a, InterfaceC9124i<T> interfaceC9124i, C7101oi c7101oi) {
        m42867vf(c7762a, interfaceC9124i, c7101oi, (AbstractC9479a) null);
    }

    /* JADX INFO: renamed from: i */
    private void m42859i(C7762a c7762a, final InterfaceC9124i<T> interfaceC9124i, C7101oi c7101oi) {
        m42869vf(c7762a, interfaceC9124i, c7101oi.f29439mj == 2, (AbstractC9479a) null, 0L, new vf() { // from class: com.byazt.nd.dt.10
            @Override // com.byazt.p539nd.C9123dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo42880vf(boolean z) {
                if (z) {
                    return;
                }
                interfaceC9124i.mo36808vf(-3, "no cache");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m42877w(final C7762a c7762a, InterfaceC9124i<T> interfaceC9124i, C7101oi c7101oi) {
        long jCurrentTimeMillis;
        final C7125y.dt dtVarM29095z = m42853vf().m29095z();
        final C8147w.vf vfVarM36811vf = C8147w.m36811vf(c7762a.mo28810dt(), dtVarM29095z);
        final RunnableC9480dt runnableC9480dt = new RunnableC9480dt(interfaceC9124i, m42853vf(), this.f40451vf, c7762a.mo28810dt());
        runnableC9480dt.m45335vf();
        m42867vf(c7762a, interfaceC9124i, c7101oi, runnableC9480dt);
        c7762a.mo28810dt();
        final int iM36813vf = vfVarM36811vf.m36813vf(dtVarM29095z.m29049i(), dtVarM29095z);
        if (iM36813vf < 0) {
            c7762a.mo28810dt();
            runnableC9480dt.mo45331vf(false);
            return;
        }
        if (iM36813vf > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - (((long) iM36813vf) * 60000);
            c7762a.mo28810dt();
        } else {
            jCurrentTimeMillis = 0;
        }
        m42869vf(c7762a, interfaceC9124i, c7101oi.f29439mj == 2, runnableC9480dt, jCurrentTimeMillis, new vf() { // from class: com.byazt.nd.dt.11
            @Override // com.byazt.p539nd.C9123dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo42880vf(boolean z) {
                c7762a.mo28810dt();
                runnableC9480dt.mo45331vf(z);
                if (z) {
                    C8147w.vf vfVar = vfVarM36811vf;
                    int i = C9123dt.this.f40451vf;
                    C7762a c7762a2 = c7762a;
                    C7125y.dt dtVar = dtVarM29095z;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iM36813vf);
                    vfVar.m36814vf(i, c7762a2, dtVar, "backup_cache", sb.toString());
                }
            }
        });
    }

    /* JADX INFO: renamed from: mj */
    private void m42860mj(C7762a c7762a, InterfaceC9124i<T> interfaceC9124i, C7101oi c7101oi) {
        double d;
        C7125y.dt dtVarM29095z = m42853vf().m29095z();
        C8147w.vf vfVarM36811vf = C8147w.m36811vf(c7762a.mo28810dt(), dtVarM29095z);
        if (dtVarM29095z.m29047a() > 0) {
            c7762a.mo28810dt();
            try {
                d = Double.parseDouble(C8625vf.m39967vf().m39969vf("DeviceRate", "bytebench_value", c7762a.m34116s()));
            } catch (Exception unused) {
                d = 0.0d;
            }
            if (d > 0.0d && d < dtVarM29095z.m29047a()) {
                c7762a.mo28810dt();
                m42868vf(c7762a, (InterfaceC9124i) interfaceC9124i, c7101oi, true, 0L, "device_score", String.valueOf(d));
                return;
            }
        }
        if (dtVarM29095z.m29051t() > 0) {
            c7762a.mo28810dt();
            int iM41020t = C8816jq.m41020t(C9390c.getContext());
            if (iM41020t == 2 ? (dtVarM29095z.m29051t() & 1) != 0 : !(iM41020t == 3 ? (2 & dtVarM29095z.m29051t()) == 0 : iM41020t == 4 ? (dtVarM29095z.m29051t() & 16) == 0 : iM41020t == 5 ? (4 & dtVarM29095z.m29051t()) == 0 : iM41020t != 6 || (dtVarM29095z.m29051t() & 8) == 0)) {
                c7762a.mo28810dt();
                m42868vf(c7762a, (InterfaceC9124i) interfaceC9124i, c7101oi, true, 0L, HiAnalyticsConstant.BI_KEY_NET_TYPE, String.valueOf(iM41020t));
                return;
            }
        }
        if (dtVarM29095z.m29048dt() > 0) {
            c7762a.mo28810dt();
            int iM36813vf = vfVarM36811vf.m36813vf(dtVarM29095z.m29048dt(), dtVarM29095z);
            if (iM36813vf > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - (((long) iM36813vf) * 60000);
                c7762a.mo28810dt();
                m42868vf(c7762a, (InterfaceC9124i) interfaceC9124i, c7101oi, true, jCurrentTimeMillis, "good_cache", String.valueOf(iM36813vf));
                return;
            } else if (iM36813vf == 0) {
                c7762a.mo28810dt();
                m42868vf(c7762a, (InterfaceC9124i) interfaceC9124i, c7101oi, true, 0L, "behavior_score", String.valueOf(iM36813vf));
                return;
            }
        }
        c7762a.mo28810dt();
        m42868vf(c7762a, (InterfaceC9124i) interfaceC9124i, c7101oi, false, 0L, "", "");
    }

    /* JADX INFO: renamed from: vf */
    private void m42868vf(final C7762a c7762a, final InterfaceC9124i<T> interfaceC9124i, final C7101oi c7101oi, boolean z, long j, final String str, final String str2) {
        final C7125y.dt dtVarM29095z = m42853vf().m29095z();
        final C8147w.vf vfVarM36811vf = C8147w.m36811vf(c7762a.mo28810dt(), dtVarM29095z);
        if (z) {
            c7762a.mo28810dt();
            final AbstractC9482vf abstractC9482vf = new AbstractC9482vf(interfaceC9124i, m42853vf()) { // from class: com.byazt.nd.dt.12
                @Override // com.byazt.p585pi.AbstractC9482vf
                /* JADX INFO: renamed from: vf */
                public void mo42881vf() {
                    c7762a.mo28810dt();
                    C9123dt.this.m42877w(c7762a, interfaceC9124i, c7101oi);
                }
            };
            m42869vf(c7762a, interfaceC9124i, c7101oi.f29439mj == 2, abstractC9482vf, j, new vf() { // from class: com.byazt.nd.dt.13
                @Override // com.byazt.p539nd.C9123dt.vf
                /* JADX INFO: renamed from: vf */
                public void mo42880vf(boolean z2) {
                    c7762a.mo28810dt();
                    if (!z2) {
                        abstractC9482vf.mo45331vf(false);
                    } else {
                        vfVarM36811vf.m36814vf(C9123dt.this.f40451vf, c7762a, dtVarM29095z, str, str2);
                    }
                }
            });
        } else {
            c7762a.mo28810dt();
            m42877w(c7762a, interfaceC9124i, c7101oi);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m42869vf(final C7762a c7762a, final InterfaceC9124i<T> interfaceC9124i, final boolean z, final AbstractC9479a abstractC9479a, long j, final vf vfVar) {
        List<C7088k> listMo46220vf;
        c7762a.mo28810dt();
        if (!TextUtils.isEmpty(c7762a.mo28821ot())) {
            vfVar.mo42880vf(false);
            c7762a.mo28810dt();
            return;
        }
        if (m42854vf(z) == null) {
            C8826qa.m41125dt("cache_tag", "广告类型 " + this.f40451vf + " ---缓存请求结束--- rit: " + c7762a.mo28810dt() + " 无配置");
            vfVar.mo42880vf(false);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iMin = Math.min(C7125y.m29028vf(this.f40451vf).m29086l(), c7762a.mo28818l());
        double dM29089qa = C7125y.m29028vf(this.f40451vf).m29089qa();
        if (m42852a() != null) {
            m42852a().mo46218a(c7762a.mo28810dt());
            listMo46220vf = m42852a().mo46220vf(c7762a.mo28810dt(), j, iMin, dM29089qa);
        } else {
            listMo46220vf = null;
        }
        if (listMo46220vf == null || listMo46220vf.isEmpty()) {
            vfVar.mo42880vf(false);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (C7088k c7088k : listMo46220vf) {
            if (m42855vf(c7088k)) {
                arrayList.add(c7088k);
            }
        }
        if (arrayList.isEmpty()) {
            vfVar.mo42880vf(false);
            return;
        }
        if (!m42854vf(z).mo36758vf(c7762a, arrayList)) {
            vfVar.mo42880vf(false);
            return;
        }
        c7762a.mo28810dt();
        arrayList.size();
        C11105vf c11105vf = new C11105vf(this.f40451vf);
        c11105vf.m54168vf(jCurrentTimeMillis);
        c11105vf.m54166a(System.currentTimeMillis());
        c11105vf.m54169vf(arrayList, new InterfaceC11106w() { // from class: com.byazt.nd.dt.2
            @Override // com.byazt.zmq.InterfaceC11106w
            /* JADX INFO: renamed from: vf */
            public void mo40323vf(List<C7088k> list) {
                C9123dt.this.m42874vf(list, c7762a, z, abstractC9479a, interfaceC9124i, vfVar);
            }

            @Override // com.byazt.zmq.InterfaceC11106w
            /* JADX INFO: renamed from: a */
            public void mo40321a(List<C7088k> list) {
                c7762a.mo28810dt();
                list.size();
                if (!list.isEmpty()) {
                    C9123dt.this.m42874vf(list, c7762a, z, abstractC9479a, interfaceC9124i, vfVar);
                } else {
                    vfVar.mo42880vf(false);
                }
            }

            @Override // com.byazt.zmq.InterfaceC11106w
            /* JADX INFO: renamed from: t */
            public void mo40322t(List<C7088k> list) {
                Iterator<C7088k> it = list.iterator();
                while (it.hasNext()) {
                    C9123dt.this.m42852a().mo46225vf(c7762a.mo28810dt(), it.next());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m42867vf(final C7762a c7762a, final InterfaceC9124i<T> interfaceC9124i, final C7101oi c7101oi, final AbstractC9479a abstractC9479a) {
        c7762a.mo28810dt();
        C9390c.m44358vf().mo44458vf(c7762a, c7101oi, this.f40451vf, new InterfaceC9408p.a() { // from class: com.byazt.nd.dt.3
            @Override // com.byazt.p575oy.InterfaceC9408p.a
            /* JADX INFO: renamed from: vf */
            public void mo38803vf(int i, String str, C7058a c7058a) {
                c7762a.mo28810dt();
                if (C9123dt.this.m42854vf(c7101oi.f29439mj == 2) != null) {
                    C9123dt.this.m42854vf(c7101oi.f29439mj == 2).mo36756vf(c7762a, i, str, c7058a);
                }
                AbstractC9479a abstractC9479a2 = abstractC9479a;
                if (abstractC9479a2 != null) {
                    abstractC9479a2.mo45329vf(i, str);
                    return;
                }
                InterfaceC9124i interfaceC9124i2 = interfaceC9124i;
                if (interfaceC9124i2 != null) {
                    interfaceC9124i2.mo36808vf(i, str);
                }
            }

            @Override // com.byazt.p575oy.InterfaceC9408p.a
            /* JADX INFO: renamed from: vf */
            public void mo38804vf(final C7118vf c7118vf, final C7058a c7058a) {
                c7762a.mo28810dt();
                AbstractC10343vf abstractC10343vfM42854vf = C9123dt.this.m42854vf(c7101oi.f29439mj == 2);
                if (abstractC10343vfM42854vf == null) {
                    return;
                }
                abstractC10343vfM42854vf.mo36753vf(C9123dt.this.f40451vf, c7118vf, c7058a, c7101oi, c7762a, interfaceC9124i, new InterfaceC9125mj() { // from class: com.byazt.nd.dt.3.1
                    @Override // com.byazt.p539nd.InterfaceC9125mj
                    /* JADX INFO: renamed from: vf */
                    public void mo42883vf(InterfaceC9126t interfaceC9126t) {
                        c7762a.mo28810dt();
                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                        if (C9123dt.this.m42875vf(C9123dt.this.m42864vf(c7762a, c7118vf, abstractC9479a))) {
                            c7762a.mo28810dt();
                            if (interfaceC9126t != null) {
                                interfaceC9126t.mo36761t();
                            }
                            AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                            AbstractC9479a abstractC9479a2 = abstractC9479a;
                            if (abstractC9479a2 == null) {
                                InterfaceC9124i interfaceC9124i2 = interfaceC9124i;
                                if (interfaceC9124i2 != null) {
                                    interfaceC9124i2.mo36808vf(-3, C9405mj.m44681vf(-3));
                                    return;
                                }
                                return;
                            }
                            abstractC9479a2.m45325a(-3, C9405mj.m44681vf(-3));
                            abstractC9479a.mo45328t();
                            return;
                        }
                        if (interfaceC9126t != null) {
                            AbstractC9479a abstractC9479a3 = abstractC9479a;
                            if (abstractC9479a3 == null) {
                                interfaceC9126t.mo36762vf();
                            } else {
                                abstractC9479a3.m45330vf(interfaceC9126t);
                            }
                        }
                        AbstractC9479a abstractC9479a4 = abstractC9479a;
                        if (abstractC9479a4 != null) {
                            abstractC9479a4.mo45328t();
                        }
                    }

                    @Override // com.byazt.p539nd.InterfaceC9125mj
                    /* JADX INFO: renamed from: vf */
                    public void mo42882vf(int i) {
                        InterfaceC9124i interfaceC9124i2 = interfaceC9124i;
                        if (interfaceC9124i2 != null) {
                            interfaceC9124i2.mo36808vf(i, C9405mj.m44681vf(i));
                        }
                        c7058a.m27567vf(i);
                        C7058a.m27551vf(c7058a);
                        AbstractC9479a abstractC9479a2 = abstractC9479a;
                        if (abstractC9479a2 != null) {
                            abstractC9479a2.mo45328t();
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m42878vf(final C7762a c7762a, final C7101oi c7101oi) {
        if (c7762a == null) {
            return;
        }
        c7762a.mo28807c();
        if (!C8666dt.m40106vf(c7762a.mo28808cp())) {
            c7762a.mo28807c();
            return;
        }
        if (C7125y.m29028vf(this.f40451vf).m29092vf("forbid_preload", new C7125y.a.vf().m29043vf(c7762a).m29046vf())) {
            c7762a.mo28807c();
            c7762a.mo28810dt();
            return;
        }
        if (m42861t() == 0) {
            c7762a.mo28807c();
            return;
        }
        if (!m42852a().mo46226vf(c7762a.mo28810dt())) {
            c7762a.mo28807c();
            return;
        }
        if (!TextUtils.isEmpty(c7762a.mo28821ot())) {
            c7762a.mo28807c();
            if (m42854vf(c7101oi.f29439mj == 2) != null) {
                m42854vf(c7101oi.f29439mj == 2).mo40267vf(c7762a);
                return;
            }
            return;
        }
        C8075y.m36202i(new Runnable() { // from class: com.byazt.nd.dt.4
            @Override // java.lang.Runnable
            public void run() {
                c7762a.mo28807c();
                C9123dt.this.m42867vf(c7762a, (InterfaceC9124i) null, c7101oi, (AbstractC9479a) null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m42874vf(final List<C7088k> list, final C7762a c7762a, boolean z, final AbstractC9479a abstractC9479a, InterfaceC9124i<T> interfaceC9124i, final vf vfVar) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_playAgain", false);
        bundle.putBoolean("is_cache", true);
        bundle.putLong(C4556f.f11233a, this.f40452a);
        m42854vf(z).mo36755vf(this.f40451vf, list, c7762a, interfaceC9124i, bundle, new InterfaceC9125mj() { // from class: com.byazt.nd.dt.5
            @Override // com.byazt.p539nd.InterfaceC9125mj
            /* JADX INFO: renamed from: vf */
            public void mo42882vf(int i) {
            }

            @Override // com.byazt.p539nd.InterfaceC9125mj
            /* JADX INFO: renamed from: vf */
            public void mo42883vf(InterfaceC9126t interfaceC9126t) {
                AbstractC9479a abstractC9479a2 = abstractC9479a;
                if (abstractC9479a2 != null) {
                    abstractC9479a2.m45326a(interfaceC9126t);
                    abstractC9479a.mo45331vf(true);
                    list.size();
                    c7762a.mo28810dt();
                } else {
                    interfaceC9126t.mo36762vf();
                    list.size();
                    c7762a.mo28810dt();
                }
                vfVar.mo42880vf(true);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    private int m42861t() {
        if (m42853vf() == null) {
            return C9127vf.m42885vf(this.f40451vf);
        }
        if (m42853vf().m29082g() < 0 || m42853vf().m29082g() > 5) {
            return C9127vf.m42885vf(this.f40451vf);
        }
        return m42853vf().m29082g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public C7125y.a m42864vf(C7762a c7762a, C7118vf c7118vf, AbstractC9479a abstractC9479a) {
        C7125y.a.vf vfVarM29045vf = new C7125y.a.vf().m29043vf(c7762a).m29045vf(abstractC9479a != null && abstractC9479a.m45327dt());
        C7088k c7088kM42863vf = m42863vf(c7118vf);
        if (c7088kM42863vf != null) {
            vfVarM29045vf.m29042vf(c7088kM42863vf);
        }
        return vfVarM29045vf.m29046vf();
    }

    /* JADX INFO: renamed from: vf */
    private C7088k m42863vf(C7118vf c7118vf) {
        if (c7118vf == null || c7118vf.m28914a() == null || c7118vf.m28914a().isEmpty()) {
            return null;
        }
        return c7118vf.m28914a().get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public boolean m42875vf(C7125y.a aVar) {
        return C7125y.m29028vf(this.f40451vf).m29092vf("forbid_realtime", aVar);
    }
}
