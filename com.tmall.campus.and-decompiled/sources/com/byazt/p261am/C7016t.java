package com.byazt.p261am;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.aka.C7006w;
import com.byazt.p261am.InterfaceC7017vf;
import com.byazt.p264aq.C7036t;
import com.byazt.p291bw.C7303vf;
import com.byazt.p332dr.C7547dt;
import com.byazt.p332dr.C7548t;
import com.byazt.p380fy.C7916a;
import com.byazt.p420hs.C8155a;
import com.byazt.p457je.C8512t;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p483kk.C8653i;
import com.byazt.p511lx.InterfaceC8867a;
import com.byazt.p511lx.InterfaceC8873vf;
import com.byazt.p517md.C8908t;
import com.byazt.p538nc.C9112h;
import com.byazt.p538nc.C9117t;
import com.byazt.p540nf.InterfaceC9133dt;
import com.byazt.p551nt.C9224cz;
import com.byazt.p551nt.C9244td;
import com.byazt.p551nt.C9250yz;
import com.byazt.p567om.C9313a;
import com.byazt.p567om.C9318vf;
import com.byazt.p622rc.C9711fo;
import com.byazt.p622rc.C9712g;
import com.byazt.p622rc.C9716vf;
import com.byazt.p647sb.C9885a;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p709ux.C10287a;
import com.byazt.p709ux.C10289vf;
import com.byazt.p740wg.C10442vf;
import com.byazt.p768xi.AbstractC10730vf;
import com.byazt.p791yk.C10923w;
import com.byazt.p795yr.C10954vf;
import com.byazt.vog.C10350t;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.am.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 669, 15})
public class C7016t implements InterfaceC7017vf, InterfaceC8867a {

    /* JADX INFO: renamed from: a */
    public C10127a f28492a;

    /* JADX INFO: renamed from: dt */
    public C10105a f28493dt;

    /* JADX INFO: renamed from: mj */
    public long f28495mj;

    /* JADX INFO: renamed from: t */
    public C9712g f28496t;

    /* JADX INFO: renamed from: vf */
    public C9885a f28497vf;

    /* JADX INFO: renamed from: y */
    public long f28499y;

    /* JADX INFO: renamed from: i */
    public InterfaceC8873vf f28494i = null;

    /* JADX INFO: renamed from: w */
    public volatile long f28498w = -1;

    /* JADX INFO: renamed from: vf */
    private List<AbstractC10288t> m26968vf(List<AbstractC10288t> list) {
        String strM43492a;
        long jCurrentTimeMillis;
        ArrayList arrayList = new ArrayList();
        if (!C9244td.m43603vf(list)) {
            arrayList.addAll(list);
        }
        if (this.f28497vf != null && !C9244td.m43602a(list) && (this.f28497vf.mo47786vf() || this.f28497vf.m47755e())) {
            for (AbstractC10288t abstractC10288t : list) {
                C9250yz.m43640vf(abstractC10288t, this.f28497vf.m47790y(), this.f28493dt, true);
                double dM49177bp = this.f28493dt.m49177bp();
                if (dM49177bp > 0.0d && dM49177bp > abstractC10288t.getCpm()) {
                    arrayList.remove(abstractC10288t);
                    String strValueOf = String.valueOf(abstractC10288t.getCpm());
                    String levelTag = abstractC10288t.getLevelTag();
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (C9224cz.m43498vf(this.f28497vf.m47790y())) {
                        strM43492a = C9224cz.m43492a();
                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                    } else {
                        strM43492a = null;
                        jCurrentTimeMillis = -1;
                    }
                    C7303vf c7303vf = new C7303vf(50100, C7303vf.m30599vf(50100));
                    c7303vf.m30601vf("is_dex_adapter", Integer.valueOf(this.f28497vf.m47750ab() ? 1 : 0));
                    C10923w.m53299vf(c7303vf, this.f28493dt, this.f28497vf.m47790y(), this.f28497vf.m47776t(), this.f28497vf.m47767mj(), this.f28497vf.m47787w(), m26967vf(this.f28497vf.m47763ju()), this.f28495mj, strValueOf, levelTag, strM43492a, jCurrentTimeMillis);
                    C10127a c10127a = this.f28492a;
                    if (c10127a != null) {
                        C7006w.m26946vf(c10127a.m49386t(), this.f28492a.m49385t(abstractC10288t), this.f28492a.m49409xj());
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.byazt.p511lx.InterfaceC8867a
    public void notifyLoadSuccess(List<AbstractC10288t> list) {
        long jCurrentTimeMillis;
        String strM43492a;
        if (list == null) {
            return;
        }
        if (this.f28498w == -1) {
            this.f28498w = SystemClock.elapsedRealtime();
        }
        this.f28495mj = System.currentTimeMillis() - this.f28499y;
        for (AbstractC10288t abstractC10288t : list) {
            C10105a c10105a = this.f28493dt;
            C9885a c9885a = this.f28497vf;
            C8512t.m39014vf(abstractC10288t, c10105a, c9885a, this.f28496t, c9885a != null ? m26967vf(c9885a.m47763ju()) : "");
        }
        List<AbstractC10288t> listM26968vf = m26968vf(list);
        if (listM26968vf.size() != 0) {
            if (this.f28497vf != null) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (C9224cz.m43498vf(this.f28497vf.m47790y())) {
                    strM43492a = C9224cz.m43492a();
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                } else {
                    jCurrentTimeMillis = -1;
                    strM43492a = null;
                }
                int i = list.size() > 0 ? 20000 : 820001;
                if (this.f28497vf.mo47786vf() || this.f28497vf.m47755e()) {
                    for (AbstractC10288t abstractC10288t2 : list) {
                        if (abstractC10288t2 != null) {
                            m26970vf(i, abstractC10288t2, 1, strM43492a, jCurrentTimeMillis);
                        }
                    }
                } else {
                    m26970vf(i, listM26968vf.get(0), listM26968vf.size(), strM43492a, jCurrentTimeMillis);
                }
                if (this.f28497vf.m47770p() && !C9244td.m43602a(list)) {
                    C10923w.m53326vf(list.get(0), this.f28493dt, this.f28497vf.m47790y(), this.f28495mj);
                    C10127a c10127a = this.f28492a;
                    if (c10127a != null) {
                        C7006w.m26946vf(c10127a.m49386t(), this.f28492a.m49346a(this.f28497vf.m47790y()), this.f28492a.m49409xj());
                    }
                }
            }
            this.f28492a = null;
            m26964a(listM26968vf);
            if (this.f28497vf.m47790y() != null) {
                if ((this.f28497vf.m47790y().m46699ju() == 10 && this.f28497vf.m47790y().m46729w() == 1) || (this.f28497vf.m47790y().m46699ju() == 7 && this.f28497vf.m47790y().m46729w() == 8)) {
                    notifyVideoCache(listM26968vf, null);
                    return;
                }
                return;
            }
            return;
        }
        m26972vf(new C7303vf(50100, C7303vf.m30599vf(50100)), false);
    }

    @Override // com.byazt.p511lx.InterfaceC8867a
    public void notifyLoadFail(C7303vf c7303vf) {
        m26972vf(c7303vf, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    private void m26972vf(C7303vf c7303vf, boolean z) {
        long jCurrentTimeMillis;
        String strM43492a;
        C10127a c10127a;
        this.f28495mj = System.currentTimeMillis() - this.f28499y;
        C9885a c9885a = this.f28497vf;
        if (c9885a != null && c9885a.m47790y() != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (C9224cz.m43498vf(this.f28497vf.m47790y())) {
                strM43492a = C9224cz.m43492a();
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            } else {
                jCurrentTimeMillis = -1;
                strM43492a = null;
            }
            if (!this.f28497vf.m47770p() && z) {
                c7303vf.m30601vf("is_dex_adapter", Integer.valueOf(this.f28497vf.m47750ab() ? 1 : 0));
                c10127a = null;
                C10923w.m53299vf(c7303vf, this.f28493dt, this.f28497vf.m47790y(), this.f28497vf.m47776t(), this.f28497vf.m47767mj(), this.f28497vf.m47787w(), m26967vf(this.f28497vf.m47763ju()), this.f28495mj, (String) null, (String) null, strM43492a, jCurrentTimeMillis);
            } else {
                c10127a = null;
                C10923w.m53298vf(c7303vf, this.f28493dt, this.f28497vf.m47790y(), this.f28497vf.m47776t(), this.f28497vf.m47767mj(), this.f28497vf.m47787w(), m26967vf(this.f28497vf.m47763ju()), this.f28495mj);
            }
            C9711fo c9711foM47790y = this.f28497vf.m47790y();
            C10127a c10127a2 = this.f28492a;
            if (c10127a2 != null) {
                C7006w.m26946vf(c10127a2.m49386t(), this.f28492a.m49384t(c9711foM47790y), this.f28492a.m49409xj());
            }
            this.f28492a = c10127a;
            C10127a c10127a3 = c10127a;
            if (c7303vf != null) {
                if (this.f28493dt != null) {
                    if (C10287a.f46705a) {
                        StringBuilder sb = new StringBuilder();
                        C10105a c10105a = this.f28493dt;
                        sb.append(C8652dt.m40015vf(c10105a != null ? c10105a.mo49178c() : "", "fill_fail"));
                        sb.append("AdNetWorkName[");
                        sb.append(c9711foM47790y.m46702lg());
                        sb.append("] AdUnitId[");
                        sb.append(c9711foM47790y.m46698jq());
                        sb.append("] AdType[");
                        sb.append(C10289vf.m50332vf(this.f28493dt.mo49221tn(), c9711foM47790y.m46729w(), c9711foM47790y));
                        sb.append("] 请求失败 (loadSort=");
                        sb.append(c9711foM47790y.m46732ww());
                        sb.append(",showSort=");
                        sb.append(c9711foM47790y.m46719td());
                        sb.append("),error=");
                        sb.append(c7303vf.f30745t);
                        sb.append(",msg=");
                        sb.append(c7303vf.f30743dt);
                        C8651a.m40003dt(MediationConstant.TAG, sb.toString());
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        C10105a c10105a2 = this.f28493dt;
                        sb2.append(C8652dt.m40015vf(c10105a2 != null ? c10105a2.mo49178c() : "", "fill_fail"));
                        sb2.append("AdNetWorkName[");
                        sb2.append(c9711foM47790y.m46702lg());
                        sb2.append("] AdType[");
                        sb2.append(C10289vf.m50332vf(this.f28493dt.mo49221tn(), c9711foM47790y.m46729w(), c9711foM47790y));
                        sb2.append("] 请求失败 error=");
                        sb2.append(c7303vf.f30745t);
                        sb2.append(",msg=");
                        sb2.append(c7303vf.f30743dt);
                        C8651a.m40003dt(MediationConstant.TAG, sb2.toString());
                    }
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append(c7303vf.f30745t);
                String string = sb3.toString();
                String strM52716vf = AbstractC10730vf.m52716vf(this.f28497vf.m47790y().m46702lg(), c7303vf.f30743dt);
                C9112h c9112hM42763vf = C9112h.m42763vf();
                C10105a c10105a3 = this.f28493dt;
                if (c9112hM42763vf.m42767vf(c10105a3 == null ? c10127a3 : c10105a3.mo49178c(), this.f28497vf.m47790y().m46680cz())) {
                    C9112h c9112hM42763vf2 = C9112h.m42763vf();
                    C10105a c10105a4 = this.f28493dt;
                    c9112hM42763vf2.m42765vf(c10105a4 == null ? c10127a3 : c10105a4.mo49178c(), this.f28497vf.m47790y().m46702lg(), this.f28497vf.m47790y().m46698jq(), AbstractC10730vf.m52717vf(this.f28497vf.m47790y().m46702lg(), string, strM52716vf));
                } else {
                    C9117t.m42817vf().m42819vf(this.f28497vf.m47790y().m46702lg(), this.f28497vf.m47790y().m46698jq(), AbstractC10730vf.m52717vf(this.f28497vf.m47790y().m46702lg(), string, strM52716vf));
                }
            }
        }
        m26971vf(c7303vf);
    }

    @Override // com.byazt.p511lx.InterfaceC8867a
    public void notifyVideoCache(final List<AbstractC10288t> list, C7303vf c7303vf) {
        if (list != null) {
            for (AbstractC10288t abstractC10288t : list) {
                if (abstractC10288t != null) {
                    abstractC10288t.setCacheSuccess(true);
                    C10105a c10105a = this.f28493dt;
                    C9885a c9885a = this.f28497vf;
                    C8512t.m39014vf(abstractC10288t, c10105a, c9885a, this.f28496t, c9885a != null ? m26967vf(c9885a.m47763ju()) : "");
                    m26975vf(abstractC10288t);
                }
            }
        }
        if (c7303vf != null && c7303vf.f30746vf == 30010 && AbstractC10730vf.m52718vf()) {
            C8653i.m40031vf(new Runnable() { // from class: com.byazt.am.t.1
                @Override // java.lang.Runnable
                public void run() {
                    if (C7016t.this.f28497vf != null && C7016t.this.f28497vf.m47770p()) {
                        C10923w.m53325vf(!C9244td.m43602a(list) ? (AbstractC10288t) list.get(0) : null, C7016t.this.f28493dt, C7016t.this.f28497vf.m47790y());
                    }
                    C7016t.this.m26969vf();
                }
            }, 1000L);
            return;
        }
        C9885a c9885a2 = this.f28497vf;
        if (c9885a2 != null && c9885a2.m47770p()) {
            C10923w.m53325vf(!C9244td.m43602a(list) ? list.get(0) : null, this.f28493dt, this.f28497vf.m47790y());
        }
        m26969vf();
    }

    /* JADX INFO: renamed from: a */
    private void m26964a(List<AbstractC10288t> list) {
        C9885a c9885a = this.f28497vf;
        if (c9885a != null) {
            c9885a.m47784vf(list, c9885a.m47790y());
        }
        m26976vf(new Runnable() { // from class: com.byazt.am.t.2
            @Override // java.lang.Runnable
            public void run() {
                if (C7016t.this.f28497vf != null) {
                    C7036t.m27068t(C7016t.this.f28497vf.m47763ju(), C7016t.this.f28497vf.mo47746a(), C7016t.this.f28497vf.m47764l());
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private void m26971vf(C7303vf c7303vf) {
        C9885a c9885a = this.f28497vf;
        if (c9885a != null) {
            c9885a.m47782vf(c7303vf, c9885a.m47790y());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m26969vf() {
        C9885a c9885a = this.f28497vf;
        if (c9885a != null) {
            c9885a.m47758g();
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m26976vf(Runnable runnable) {
        C8653i.m40030vf(runnable);
    }

    @Override // com.byazt.p511lx.InterfaceC8867a
    public void nativeDislikeClick(AbstractC10288t abstractC10288t, String str) {
        if (abstractC10288t == null || abstractC10288t.getAdType() != 5) {
            return;
        }
        C10923w.m53327vf(abstractC10288t, this.f28493dt, str);
    }

    @Override // com.byazt.p261am.InterfaceC7017vf
    /* JADX INFO: renamed from: vf */
    public void mo26957vf(InterfaceC7017vf.vf vfVar) {
        if (vfVar == null) {
            return;
        }
        this.f28499y = System.currentTimeMillis();
        this.f28497vf = vfVar.mo26960vf();
        C10127a c10127aMo26959a = vfVar.mo26959a();
        this.f28493dt = c10127aMo26959a.m49378p();
        this.f28496t = c10127aMo26959a.m49352ab();
        this.f28492a = c10127aMo26959a;
        if (c10127aMo26959a.getContext() == null) {
            C7303vf c7303vf = new C7303vf("request adn context is null");
            m26973vf(this.f28497vf, c10127aMo26959a, c7303vf, "");
            notifyLoadFail(c7303vf);
        } else {
            if (this.f28497vf != null) {
                m26974vf(c10127aMo26959a);
                return;
            }
            C7303vf c7303vf2 = new C7303vf("request adn waterfall request is null");
            m26973vf(this.f28497vf, c10127aMo26959a, c7303vf2, "");
            notifyLoadFail(c7303vf2);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m26973vf(C9885a c9885a, C10127a c10127a, C7303vf c7303vf, String str) {
        if (c9885a == null || c10127a == null || c9885a.m47790y() == null) {
            return;
        }
        C9711fo c9711foM47790y = c9885a.m47790y();
        String strM53525vf = TextUtils.isEmpty(str) ? C10954vf.m53508vf().m53525vf(c9711foM47790y.m46698jq()) : str;
        if (!c9711foM47790y.m46714r()) {
            C10923w.m53303vf(c9711foM47790y, this.f28493dt, strM53525vf, c9885a.m47761i(), c9885a.m47767mj() == 4 ? 3 : 0, c9885a.m47776t(), c9885a.m47767mj(), c9885a.m47787w(), c7303vf, c9885a.m47754dt(), c10127a.m49352ab().f43694i, false, SystemClock.elapsedRealtime() - c10127a.m49409xj());
            C7006w.m26946vf(c10127a.m49386t(), c10127a.m49391vf(c9711foM47790y), c10127a.m49409xj());
        } else if (c9711foM47790y.m46693gn() != null) {
            C10923w.m53302vf(c9711foM47790y, this.f28493dt, strM53525vf);
            C7006w.m26946vf(c10127a.m49386t(), c10127a.m49391vf(c9711foM47790y), c10127a.m49409xj());
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m26975vf(AbstractC10288t abstractC10288t) {
        C9885a c9885a;
        if (this.f28493dt == null || (c9885a = this.f28497vf) == null || c9885a.m47790y() == null) {
            return;
        }
        C9711fo c9711foM47790y = this.f28497vf.m47790y();
        if (!this.f28497vf.m47770p() && abstractC10288t != null) {
            C10923w.m53310vf(this.f28493dt, abstractC10288t, this.f28497vf.m47790y());
        }
        if (C10287a.f46705a) {
            C8651a.m40000a(MediationConstant.TAG, C8652dt.m40015vf(this.f28493dt.mo49178c(), AtomString.ATOM_EXT_fill) + "AdNetWorkName[" + c9711foM47790y.m46702lg() + "] AdUnitId[" + c9711foM47790y.m46698jq() + "] AdType[" + C10289vf.m50332vf(this.f28493dt.mo49221tn(), c9711foM47790y.m46729w(), c9711foM47790y) + "] 视频缓存成功 (loadSort=" + c9711foM47790y.m46732ww() + ",showSort=" + c9711foM47790y.m46719td() + ")");
            return;
        }
        C8651a.m40000a(MediationConstant.TAG, C8652dt.m40015vf(this.f28493dt.mo49178c(), AtomString.ATOM_EXT_fill) + "AdNetWorkName[" + c9711foM47790y.m46702lg() + "] AdType[" + C10289vf.m50332vf(this.f28493dt.mo49221tn(), c9711foM47790y.m46729w(), c9711foM47790y) + "] 视频缓存成功 ");
    }

    /* JADX INFO: renamed from: vf */
    private void m26970vf(int i, AbstractC10288t abstractC10288t, int i2, String str, long j) {
        C9885a c9885a;
        C9711fo c9711fo;
        if (this.f28493dt == null || (c9885a = this.f28497vf) == null || c9885a.m47790y() == null) {
            return;
        }
        C9711fo c9711foM47790y = this.f28497vf.m47790y();
        String str2 = i == 20000 ? "load success" : "请求成功，但无广告可用";
        C9712g c9712g = this.f28496t;
        int i3 = (c9712g == null || !c9712g.f43697w) ? 0 : 1;
        if (this.f28497vf.m47770p() || abstractC10288t == null) {
            c9711fo = c9711foM47790y;
        } else {
            c9711fo = c9711foM47790y;
            C10923w.m53315vf(abstractC10288t, i, str2, this.f28495mj, this.f28493dt, this.f28497vf.m47776t(), i2, i3, str, j, this.f28498w != -1 ? SystemClock.elapsedRealtime() - this.f28498w : -1L);
            C10127a c10127a = this.f28492a;
            if (c10127a != null) {
                C7006w.m26946vf(c10127a.m49386t(), this.f28492a.m49347a(abstractC10288t), this.f28492a.m49409xj());
            }
        }
        if (C10287a.f46705a) {
            StringBuilder sb = new StringBuilder();
            sb.append(C8652dt.m40015vf(this.f28493dt.mo49178c(), AtomString.ATOM_EXT_fill));
            sb.append("AdNetWorkName[");
            sb.append(c9711fo.m46702lg());
            sb.append("] AdUnitId[");
            sb.append(c9711fo.m46698jq());
            sb.append("] AdType[");
            C9711fo c9711fo2 = c9711fo;
            sb.append(C10289vf.m50332vf(this.f28493dt.mo49221tn(), c9711fo.m46729w(), c9711fo2));
            sb.append("] 请求成功 (loadSort=");
            sb.append(c9711fo2.m46732ww());
            sb.append(",showSort=");
            sb.append(c9711fo2.m46719td());
            sb.append(")");
            C8651a.m40000a(MediationConstant.TAG, sb.toString());
            return;
        }
        C9711fo c9711fo3 = c9711fo;
        C8651a.m40000a(MediationConstant.TAG, C8652dt.m40015vf(this.f28493dt.mo49178c(), AtomString.ATOM_EXT_fill) + "AdNetWorkName[" + c9711fo3.m46702lg() + "] AdType[" + C10289vf.m50332vf(this.f28493dt.mo49221tn(), c9711fo3.m46729w(), c9711fo3) + "] 请求成功");
    }

    /* JADX INFO: renamed from: vf */
    private void m26974vf(C10127a c10127a) {
        C9885a c9885a;
        C9885a c9885a2 = this.f28497vf;
        c9885a2.m47783vf(C8512t.m39012vf(this.f28493dt, c9885a2));
        this.f28497vf.m47748a(c10127a.m49381qa().m46629po());
        if (!this.f28497vf.m47757fo()) {
            if (this.f28497vf.m47792z()) {
                this.f28494i = C7547dt.m32227vf(this.f28497vf, this);
            } else if (C8908t.m41603vf(this.f28497vf.m47790y())) {
                this.f28494i = new C7548t(this);
            }
        } else {
            Context context = C8155a.getContext();
            C9885a c9885a3 = this.f28497vf;
            C7916a.m35058vf(context, c9885a3 != null ? c9885a3.m47763ju() : "");
            if (C9318vf.m44026vf(this.f28497vf.m47763ju()) == null) {
                C10923w.m53336vf("", c10127a.m49372lg(), this.f28493dt, this.f28497vf.m47790y(), new C7303vf(49014, "创建自定义广告对象 configuration is null"));
            } else {
                C9716vf c9716vfM50569vf = C10350t.m50560vf().m50569vf(this.f28497vf.m47763ju());
                if (c9716vfM50569vf == null) {
                    C10923w.m53336vf("", (AbstractC10288t) null, (C10105a) null, (C9711fo) null, new C7303vf(49013, "创建自定义广告对象 adNetworkConfValue is null"));
                } else if (c9716vfM50569vf.m46778dt() == null) {
                    C10923w.m53336vf("", (AbstractC10288t) null, (C10105a) null, (C9711fo) null, new C7303vf(49013, "创建自定义广告对象 getGMCustomConfig is null"));
                } else {
                    C10442vf c10442vfM50974vf = c9716vfM50569vf.m46778dt().m50974vf(this.f28497vf.m47788ww(), this.f28497vf.m47765lg());
                    if (c10442vfM50974vf == null) {
                        C10923w.m53336vf("", (AbstractC10288t) null, (C10105a) null, (C9711fo) null, new C7303vf(49013, "创建自定义广告对象 adConfig is null"));
                    } else if (C8512t.m39015vf(c10442vfM50974vf)) {
                        this.f28494i = C7547dt.m32228vf(c10442vfM50974vf.m50977vf(), this.f28497vf, this);
                    } else {
                        C10923w.m53336vf("", (AbstractC10288t) null, (C10105a) null, (C9711fo) null, new C7303vf(49013, "创建自定义广告对象 check className false className is " + c10442vfM50974vf.m50977vf()));
                    }
                }
            }
        }
        InterfaceC8873vf interfaceC8873vf = this.f28494i;
        if (interfaceC8873vf != null) {
            String sdkVersion = interfaceC8873vf.getSdkVersion(this.f28497vf.m47763ju());
            if (!TextUtils.isEmpty(sdkVersion) && (c9885a = this.f28497vf) != null && !TextUtils.isEmpty(c9885a.m47764l()) && !this.f28497vf.m47757fo()) {
                C10954vf.m53508vf().m53517dt(this.f28497vf.m47764l(), sdkVersion);
            }
            m26973vf(this.f28497vf, c10127a, null, sdkVersion);
            InterfaceC8873vf interfaceC8873vf2 = this.f28494i;
            Context context2 = c10127a.getContext();
            C9885a c9885a4 = this.f28497vf;
            C10105a c10105a = this.f28493dt;
            interfaceC8873vf2.adnStartLoad(context2, c9885a4, c10105a, C8512t.m39013vf(c9885a4, c10105a, c10127a.m49382r()));
            if (this.f28497vf.m47757fo()) {
                return;
            }
            C10954vf.m53508vf().m53528vf(this.f28497vf.mo47746a(), this.f28497vf.m47764l(), this.f28497vf.m47790y(), this.f28497vf.m47776t());
            return;
        }
        C8651a.m40003dt(MediationConstant.TAG, "**********【重要】" + this.f28497vf.m47763ju() + "创建失败，请检查adapter是否接入 **********");
        C10923w.m53300vf(this.f28497vf.m47790y(), this.f28493dt, this.f28497vf.m47767mj(), this.f28497vf.m47787w());
        m26973vf(this.f28497vf, c10127a, new C7303vf("create adn loader fail"), "");
        notifyLoadFail(new C7303vf("create adn loader fail"));
    }

    /* JADX INFO: renamed from: vf */
    private String m26967vf(String str) {
        InterfaceC9133dt interfaceC9133dtM44000vf = C9313a.m43996vf().m44000vf(str);
        if (interfaceC9133dtM44000vf != null) {
            return interfaceC9133dtM44000vf.getNetworkSdkVersion();
        }
        return null;
    }
}
