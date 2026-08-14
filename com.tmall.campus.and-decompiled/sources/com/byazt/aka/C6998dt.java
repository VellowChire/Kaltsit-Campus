package com.byazt.aka;

import android.content.Context;
import android.os.SystemClock;
import android.util.SparseArray;
import com.byazt.ezw.C7730t;
import com.byazt.hpr.C8149vf;
import com.byazt.hpr.InterfaceC8148a;
import com.byazt.p380fy.C7917dt;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8653i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p515mb.C8894a;
import com.byazt.p548no.C9197w;
import com.byazt.p562oh.C9289dt;
import com.byazt.p562oh.C9290i;
import com.byazt.p575oy.C9413t;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p688tw.C10161fo;
import com.byazt.p688tw.C10166l;
import com.byazt.p688tw.C10171vf;
import com.byazt.p688tw.C10173y;
import com.byazt.p750wq.C10501i;
import com.byazt.p796yt.C10956vf;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.aka.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 524, 71})
public class C6998dt {

    /* JADX INFO: renamed from: dt */
    public static volatile boolean f28412dt;

    /* JADX INFO: renamed from: t */
    public static volatile SparseArray<Object> f28413t;

    /* JADX INFO: renamed from: vf */
    public static volatile boolean f28414vf;

    /* JADX INFO: renamed from: i */
    public C7730t f28416i;

    /* JADX INFO: renamed from: mj */
    public long f28417mj;

    /* JADX INFO: renamed from: w */
    public C9413t f28418w;

    /* JADX INFO: renamed from: a */
    public static volatile AtomicBoolean f28411a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: y */
    public static volatile boolean f28415y = false;

    /* JADX INFO: renamed from: vf */
    public void m26901vf(Context context, C10956vf c10956vf, C7730t c7730t, long j, C9413t c9413t, long j2, JSONObject jSONObject) {
        this.f28416i = c7730t;
        this.f28417mj = j;
        this.f28418w = c9413t;
        if (c10956vf == null) {
            C8651a.m40000a("TMe", "init csjm configValueSet is null");
            return;
        }
        C8157vf.m36867l().m36907t(c10956vf.m53544i());
        if (C9420y.m44864qa().m44931sh()) {
            C9197w.m43281vf(c10956vf);
        }
        C8651a.m40000a("TMe", "init csjm " + f28414vf);
        if (f28414vf) {
            C8651a.m40000a("TMe", "init csjm already");
            if (c7730t != null && f28415y) {
                f28415y = false;
                f28411a.set(false);
                C8149vf.m36815vf().m36826vf(new InterfaceC8148a() { // from class: com.byazt.aka.dt.2
                    @Override // com.byazt.hpr.InterfaceC8148a
                    /* JADX INFO: renamed from: vf */
                    public void mo26903vf() {
                        C8149vf.m36815vf().m36826vf((InterfaceC8148a) null);
                        C6998dt.this.m26892a();
                    }

                    @Override // com.byazt.hpr.InterfaceC8148a
                    /* JADX INFO: renamed from: vf */
                    public void mo26904vf(int i, String str) {
                        C8149vf.m36815vf().m36826vf((InterfaceC8148a) null);
                        C6998dt.this.m26898vf(i, str);
                    }
                });
                C8894a.m41370vf(C8155a.m36855a()).m41393vf(1);
                return;
            }
            if (c7730t == null || f28413t == null || !f28412dt) {
                C8651a.m40000a("TMe", "sdk正在初始化....");
                return;
            } else {
                c7730t.m33759vf(0, f28413t);
                return;
            }
        }
        C8651a.m40000a("TMe", "init csjm ");
        f28414vf = true;
        f28411a.set(false);
        C8149vf.m36815vf().m36819a();
        C8149vf.m36815vf().m36826vf(new InterfaceC8148a() { // from class: com.byazt.aka.dt.1
            @Override // com.byazt.hpr.InterfaceC8148a
            /* JADX INFO: renamed from: vf */
            public void mo26903vf() {
                C8149vf.m36815vf().m36826vf((InterfaceC8148a) null);
                C6998dt.this.m26892a();
            }

            @Override // com.byazt.hpr.InterfaceC8148a
            /* JADX INFO: renamed from: vf */
            public void mo26904vf(int i, String str) {
                C8149vf.m36815vf().m36826vf((InterfaceC8148a) null);
                C6998dt.this.m26898vf(i, str);
            }
        });
        C10161fo.m49537vf(context, m26897vf(c10956vf));
        try {
            jSONObject.put("0-init", C7006w.f28478w - C7006w.f28474i);
            jSONObject.put("0-start", C7006w.f28475mj - C7006w.f28474i);
            jSONObject.put("s-csj", j2 - C7006w.f28475mj);
            jSONObject.put("s-m_init_end", SystemClock.elapsedRealtime() - C7006w.f28475mj);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        C10161fo.m49545vf(jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m26902vf() {
        return f28412dt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m26898vf(int i, String str) {
        f28415y = true;
        if (!f28411a.get()) {
            f28411a.set(true);
            m26893a(i, str);
        } else {
            C8651a.m40000a("TMe", "通知成功或失败了不在通知");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m26892a() {
        if (!f28411a.get()) {
            f28411a.set(true);
            C8651a.m40000a("TMe", "通知成功=----notifySdkSuccess");
            C8653i.m40019dt(new Runnable() { // from class: com.byazt.aka.dt.3
                @Override // java.lang.Runnable
                public void run() {
                    C6998dt.this.m26896t();
                }
            });
            return;
        }
        C8651a.m40000a("TMe", "通知成功或失败了不在通知");
    }

    /* JADX INFO: renamed from: a */
    private void m26893a(int i, String str) {
        if (i == 40004) {
            C8651a.m40000a("TMe", "sdk init call code is 40004 callback success");
            m26896t();
        } else if (this.f28416i != null) {
            C8651a.m40000a("TMe", "sdk init call callback fail");
            f28413t = C9290i.m43891vf().m43896vf(false).m43893vf(i).m43895vf(str).m43892a();
            this.f28416i.m33759vf(0, f28413t);
            C7917dt.m35067t();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m26896t() {
        if (this.f28416i != null) {
            f28412dt = true;
            if (this.f28417mj != 0) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C7006w.f28471a = jElapsedRealtime - this.f28417mj;
                C7006w.f28472dt = jElapsedRealtime - C7006w.f28479y;
            }
            C8651a.m40000a("TMe", "sdk init call callback success");
            C9290i c9290iM43896vf = C9290i.m43891vf().m43896vf(true);
            if (this.f28418w != null && C9414td.f41929dt < 7500) {
                C9289dt c9289dtM43885vf = C9289dt.m43885vf();
                c9289dtM43885vf.m43889vf(23, this.f28418w.getReuseServiceMap());
                c9290iM43896vf.m43894vf(c9289dtM43885vf.m43887a());
            }
            f28413t = c9290iM43896vf.m43892a();
            this.f28416i.m33759vf(0, f28413t);
            C7917dt.m35067t();
            m26895dt();
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m26895dt() {
        C10501i.m51420vf();
    }

    /* JADX INFO: renamed from: vf */
    private C10171vf m26897vf(C10956vf c10956vf) {
        return new C10171vf.vf().m49628vf(c10956vf.m53544i()).m49619a(c10956vf.m53559w()).m49631vf(c10956vf.m53539dt()).m49622t(c10956vf.m53548lg()).m49620a(c10956vf.m53554qa()).m49625vf(C7004t.m26928vf(c10956vf.m53538cz())).m49629vf(c10956vf.m53545jq()).m49629vf(c10956vf.m53543h()).m49623t(c10956vf.m53557tn()).m49630vf(c10956vf.m53536c()).m49621dt(c10956vf.m53547l()).m49624vf(new C10166l.vf().m49583vf(c10956vf.m53550mj()).m49578a(c10956vf.m53561y()).m49581vf(c10956vf.m53542g()).m49580vf(c10956vf.m53541fo()).m49579a(c10956vf.m53563z()).m49584vf(c10956vf.m53546ju()).m49582vf(C7004t.m26929vf(c10956vf.m53545jq())).m49585vf()).m49626vf(new C10173y.vf().m49659vf(c10956vf.m53537cp()).m49658vf(c10956vf.m53551ot()).m49656a(c10956vf.m53552p()).m49657t(c10956vf.m53540e()).m49660vf()).m49627vf(c10956vf.m53535a()).m49632vf();
    }
}
