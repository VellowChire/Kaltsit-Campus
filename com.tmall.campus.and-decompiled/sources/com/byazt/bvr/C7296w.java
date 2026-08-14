package com.byazt.bvr;

import android.app.Dialog;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.byazt.ivl.C8460w;
import com.byazt.ogx.C9285a;
import com.byazt.oqi.AlertDialogC9354a;
import com.byazt.p271az.C7059ab;
import com.byazt.p271az.C7061b;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7100o;
import com.byazt.p271az.C7116u;
import com.byazt.p339dz.C7592w;
import com.byazt.p370fm.C7828i;
import com.byazt.p370fm.C7842w;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p419hr.C8153t;
import com.byazt.p419hr.C8154vf;
import com.byazt.p487kp.C8673a;
import com.byazt.p487kp.C8677i;
import com.byazt.p487kp.C8678mj;
import com.byazt.p487kp.C8682y;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9389a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9394e;
import com.byazt.p575oy.InterfaceC9408p;
import com.byazt.p658so.C9957vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.sto.AbstractC10010i;
import com.byazt.sto.C10012vf;
import com.byazt.wuj.C10554vf;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bvr.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 188, 80})
public class C7296w extends AbstractC7295vf {

    /* JADX INFO: renamed from: gn */
    public boolean f30693gn;

    /* JADX INFO: renamed from: n */
    public final AtomicBoolean f30694n;

    /* JADX INFO: renamed from: r */
    public boolean f30695r;

    /* JADX INFO: renamed from: s */
    public AlertDialogC9354a f30696s;

    /* JADX INFO: renamed from: xj */
    public C10012vf f30697xj;

    /* JADX INFO: renamed from: a */
    public static int m30500a(C7088k c7088k) {
        return 2;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: dd */
    public boolean mo30319dd() {
        return true;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: dg */
    public boolean mo30320dg() {
        return true;
    }

    public C7296w(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k) {
        super(tTBaseVideoActivity, c7088k);
        this.f30693gn = false;
        this.f30694n = new AtomicBoolean(false);
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: au */
    public boolean mo30316au() {
        return mo30319dd() && C7084if.m28061vf(this.f30654a) == 1;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m30511vf(C7088k c7088k) {
        return C10554vf.m51549vf(c7088k);
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: xp */
    public boolean mo30327xp() {
        return C7116u.m28892t(this.f30654a, m30452mj());
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: d */
    public void mo30318d() {
        if (mo30356w()) {
            this.f30665jq.m32538a(false);
            this.f30665jq.m32541i(false);
            this.f30661g.m40142w(8);
            this.f30661g.m40131i(8);
            this.f30661g.mo40136t(8);
        } else {
            this.f30665jq.m32538a(this.f30654a.m28492wj());
            this.f30665jq.m32541i(true);
            this.f30661g.m40142w(0);
            this.f30661g.m40131i(0);
            this.f30661g.mo40136t(0);
        }
        this.f30678vf.mo35914oi();
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: g */
    public View mo30339g() {
        if (this.f30658dt != 100.0f) {
            return C8460w.m38719p(this.f30678vf);
        }
        if (this.f30675t == 2) {
            return C8460w.m38710lg(this.f30678vf);
        }
        return C8460w.m38722qa(this.f30678vf);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: vf */
    public C8673a mo30351vf(boolean z) {
        if (this.f30658dt != 100.0f) {
            this.f30661g = new C8678mj(this.f30678vf, this.f30654a, z);
        } else {
            this.f30661g = new C8682y(this.f30678vf, this.f30654a, z);
        }
        return this.f30661g;
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: cz */
    public void mo30374cz() {
        super.mo30374cz();
        this.f30661g.mo40136t(0);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: jq */
    public boolean mo30447jq() {
        if (this.f30695r) {
            return true;
        }
        return (C9285a.m43852vf().m43854a(this.f30654a) || C7061b.m27603t(this.f30654a)) ? false : true;
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: vf */
    public void mo30368vf(int i, int i2, Intent intent) {
        super.mo30368vf(i, i2, intent);
        if (C7061b.m27603t(this.f30654a) || i != 1 || intent == null || intent.getExtras() == null || this.f30695r) {
            return;
        }
        long j = intent.getExtras().getLong("csj.reward_countdown_duration_ms");
        int iM30435ab = (int) (((long) m30435ab()) - j);
        this.f30678vf.m35938vf(iM30435ab, false);
        if (j <= 0) {
            m30504g(true);
            m30503dt(0);
            this.f30695r = true;
            return;
        }
        m30509vf(iM30435ab);
    }

    /* JADX INFO: renamed from: vf */
    private void m30509vf(long j) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("showTime", j);
            C8677i c8677i = this.f30660fo;
            if (c8677i == null || !c8677i.m40194w()) {
                return;
            }
            this.f30660fo.m40192vf("rewardInnerLiveShowTime", jSONObject);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: a */
    public void mo30337a(boolean z) {
        super.mo30337a(z);
        if (!C9389a.m44356vf().get("is_reward_deep_link_to_live", false) || C7061b.m27603t(this.f30654a) || z) {
            return;
        }
        C9390c.m44358vf().mo44464vf(m30507hz(), new InterfaceC9408p.dt() { // from class: com.byazt.bvr.w.1
            @Override // com.byazt.p575oy.InterfaceC9408p.dt
            /* JADX INFO: renamed from: vf */
            public void mo30513vf(int i, String str) {
                C7296w.this.m30504g(false);
            }

            @Override // com.byazt.p575oy.InterfaceC9408p.dt
            /* JADX INFO: renamed from: vf */
            public void mo30514vf(C9394e.t tVar) {
                C7100o c7100o = tVar.f41731t;
                if (c7100o == null) {
                    return;
                }
                boolean zM28627vf = c7100o.m28627vf();
                C7296w.this.m30504g(zM28627vf);
                if (zM28627vf) {
                    C7296w.this.f30678vf.mo35880dt(0);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m30504g(boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("showSkip", z);
            C8677i c8677i = this.f30660fo;
            if (c8677i != null) {
                c8677i.m40192vf("showSkipInLiveScene", jSONObject);
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: hz */
    private JSONObject m30507hz() {
        JSONObject jSONObject = new JSONObject();
        C7059ab c7059abMo28143c = this.f30654a.mo28143c();
        if (c7059abMo28143c == null) {
            return jSONObject;
        }
        String strM27579dt = c7059abMo28143c.m27579dt();
        if (TextUtils.isEmpty(strM27579dt)) {
            return jSONObject;
        }
        try {
            String strOptString = new JSONObject(strM27579dt).optString("token");
            jSONObject.put("req_id", c7059abMo28143c.m27588w());
            jSONObject.put("token", strOptString);
            jSONObject.put("action", "query_box");
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: ot */
    public void mo30455ot() {
        super.mo30455ot();
        m30512kn();
        if (this.f30660fo.m40194w()) {
            return;
        }
        if (C9285a.m43852vf().m43854a(this.f30654a)) {
            m30506gt();
            return;
        }
        if (C7061b.m27605vf(this.f30654a) && this.f30696s == null && !C9389a.m44356vf().get("is_reward_deep_link_to_live", false) && C7061b.m27600i(this.f30654a) != 1 && this.f30677tn.m32637mg() >= ((long) C7061b.m27601mj(this.f30654a)) * 1000) {
            this.f30694n.set(true);
            C7592w c7592w = this.f30677tn;
            if (c7592w != null && c7592w.m32620a()) {
                this.f30678vf.m35884f();
            }
            this.f30696s = new AlertDialogC9354a(this.f30678vf, this.f30654a, new AlertDialogC9354a.vf() { // from class: com.byazt.bvr.w.2
                @Override // com.byazt.oqi.AlertDialogC9354a.vf
                /* JADX INFO: renamed from: vf */
                public void mo30516vf(Dialog dialog) {
                    C7296w.this.f30696s.dismiss();
                    C7296w.this.f30678vf.m35907m();
                    C7296w.this.f30694n.set(false);
                }

                @Override // com.byazt.oqi.AlertDialogC9354a.vf
                /* JADX INFO: renamed from: a */
                public void mo30515a(Dialog dialog) {
                    if (C7296w.this.f30697xj != null) {
                        HashMap map = new HashMap();
                        map.put("is_auto_click", Boolean.TRUE);
                        ((C8154vf) C7296w.this.f30697xj.m48344vf(C8154vf.class)).m36853vf(map);
                        C7296w.this.f30697xj.mo30494vf(null, new C7076fo());
                    }
                }
            });
            C10012vf c10012vf = new C10012vf(this.f30678vf, this.f30654a, this.f30667l, 7) { // from class: com.byazt.bvr.w.3
                @Override // com.byazt.sto.C10008a, com.byazt.sto.AbstractViewOnClickListenerC10009dt
                /* JADX INFO: renamed from: vf */
                public void mo30494vf(View view, C7076fo c7076fo) {
                    super.mo30494vf(view, c7076fo);
                    C7296w.this.f30696s.dismiss();
                }
            };
            this.f30697xj = c10012vf;
            this.f30678vf.m35942vf((C8153t) c10012vf.m48344vf(C8153t.class));
            this.f30696s.m44221vf(this.f30697xj);
            if (this.f30678vf.isFinishing()) {
                return;
            }
            this.f30696s.show();
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: r */
    public boolean mo30457r() {
        return this.f30694n.get();
    }

    /* JADX INFO: renamed from: gt */
    private void m30506gt() {
        AbstractC10010i abstractC10010i;
        if (this.f30693gn || (abstractC10010i = this.f30681y) == null) {
            return;
        }
        if (((C9957vf) abstractC10010i.m48344vf(C9957vf.class)).m48074a().m48064z()) {
            this.f30693gn = true;
            m30502a(8, 0);
            return;
        }
        if (C7061b.m27605vf(this.f30654a)) {
            int iM27600i = C7061b.m27600i(this.f30654a);
            if (this.f30654a.m28362qw() == 2) {
                m30502a(0, -1);
            }
            if (iM27600i != 3) {
                return;
            }
            long jM27601mj = ((long) C7061b.m27601mj(this.f30654a)) * 1000;
            if (this.f30677tn.m32637mg() >= jM27601mj) {
                m30502a(8, 0);
                m30505gq();
                this.f30693gn = true;
                return;
            }
            m30502a(0, (int) ((jM27601mj - this.f30677tn.m32637mg()) / 1000));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m30502a(int i, int i2) {
        C8673a c8673a = this.f30661g;
        if (c8673a != null && (c8673a instanceof C8682y)) {
            ((C8682y) c8673a).m40250vf(i, i2);
        }
    }

    /* JADX INFO: renamed from: gq */
    private void m30505gq() {
        if (this.f30681y == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("is_auto_click", Boolean.TRUE);
        ((C8154vf) this.f30681y.m48344vf(C8154vf.class)).m36853vf(map);
        this.f30681y.mo30494vf(null, new C7076fo());
    }

    /* JADX INFO: renamed from: kn */
    public void m30512kn() {
        if (C7061b.m27605vf(this.f30654a)) {
            C7059ab c7059abMo28143c = this.f30654a.mo28143c();
            if (c7059abMo28143c != null || C9285a.m43852vf().m43854a(this.f30654a)) {
                int iM30435ab = m30435ab();
                if (c7059abMo28143c != null) {
                    c7059abMo28143c.m27586vf(iM30435ab);
                }
                m30503dt(iM30435ab);
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m30503dt(int i) {
        AbstractC10010i abstractC10010i = this.f30681y;
        if (abstractC10010i != null) {
            ((C9957vf) abstractC10010i.m48344vf(C9957vf.class)).m48083vf(i);
        }
        C7828i c7828i = this.f30672p;
        if (c7828i != null) {
            ((C9957vf) c7828i.m48344vf(C9957vf.class)).m48083vf(i);
        }
        C7842w c7842w = this.f30656cp;
        if (c7842w != null) {
            ((C9957vf) c7842w.m48344vf(C9957vf.class)).m48083vf(i);
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: n */
    public int mo30347n() {
        return m30500a(this.f30654a);
    }
}
