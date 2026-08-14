package com.byazt.bvr;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.byazt.fal.InterfaceC7747a;
import com.byazt.ivl.C8460w;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7115tn;
import com.byazt.p271az.C7116u;
import com.byazt.p339dz.C7587a;
import com.byazt.p339dz.C7588dt;
import com.byazt.p339dz.C7589i;
import com.byazt.p339dz.C7591vf;
import com.byazt.p339dz.C7592w;
import com.byazt.p370fm.AbstractC7841vf;
import com.byazt.p370fm.C7828i;
import com.byazt.p370fm.C7842w;
import com.byazt.p370fm.InterfaceC7845z;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p419hr.C8153t;
import com.byazt.p419hr.C8154vf;
import com.byazt.p435ih.C8324t;
import com.byazt.p480kh.C8615w;
import com.byazt.p487kp.C8673a;
import com.byazt.p487kp.C8677i;
import com.byazt.p487kp.C8678mj;
import com.byazt.p487kp.C8679t;
import com.byazt.p505ln.C8811fo;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p698uh.C10214a;
import com.byazt.p741wh.AbstractEndCardFrameLayout;
import com.byazt.p741wh.CommonEndCardFrameLayout;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11134ot;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11149yz;
import com.byazt.sto.AbstractC10010i;
import com.byazt.sto.C10012vf;
import com.byazt.tpb.AbstractC10133a;
import com.byazt.tpb.AbstractC10135fo;
import com.byazt.tpb.C10141t;
import com.byazt.wuj.C10554vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bvr.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 188, 16})
public abstract class AbstractC7295vf extends AbstractC7287a {

    /* JADX INFO: renamed from: a */
    public C7088k f30654a;

    /* JADX INFO: renamed from: c */
    public C7587a f30655c;

    /* JADX INFO: renamed from: cp */
    public C7842w f30656cp;

    /* JADX INFO: renamed from: cz */
    public boolean f30657cz;

    /* JADX INFO: renamed from: dt */
    public float f30658dt;

    /* JADX INFO: renamed from: e */
    public C7591vf f30659e;

    /* JADX INFO: renamed from: fo */
    public C8677i f30660fo;

    /* JADX INFO: renamed from: g */
    public C8673a f30661g;

    /* JADX INFO: renamed from: h */
    public boolean f30663h;

    /* JADX INFO: renamed from: i */
    public int f30664i;

    /* JADX INFO: renamed from: jq */
    public C7589i f30665jq;

    /* JADX INFO: renamed from: ju */
    public boolean f30666ju;

    /* JADX INFO: renamed from: l */
    public String f30667l;

    /* JADX INFO: renamed from: lg */
    public boolean f30668lg;

    /* JADX INFO: renamed from: mg */
    public C8324t f30669mg;

    /* JADX INFO: renamed from: ot */
    public C7588dt f30671ot;

    /* JADX INFO: renamed from: p */
    public C7828i f30672p;

    /* JADX INFO: renamed from: qa */
    public boolean f30674qa;

    /* JADX INFO: renamed from: t */
    public int f30675t;

    /* JADX INFO: renamed from: tn */
    public C7592w f30677tn;

    /* JADX INFO: renamed from: vf */
    public final TTBaseVideoActivity f30678vf;

    /* JADX INFO: renamed from: w */
    public int f30679w;

    /* JADX INFO: renamed from: y */
    public AbstractC10010i f30681y;

    /* JADX INFO: renamed from: z */
    public AbstractEndCardFrameLayout f30683z;

    /* JADX INFO: renamed from: mj */
    public int f30670mj = -1;

    /* JADX INFO: renamed from: pw */
    public int f30673pw = -5;

    /* JADX INFO: renamed from: ww */
    public boolean f30680ww = false;

    /* JADX INFO: renamed from: td */
    public boolean f30676td = false;

    /* JADX INFO: renamed from: yz */
    public int f30682yz = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: gn */
    public final InterfaceC7845z f30662gn = new InterfaceC7845z() { // from class: com.byazt.bvr.vf.1
        @Override // com.byazt.p370fm.InterfaceC7845z
        /* JADX INFO: renamed from: vf */
        public void mo30489vf(int i, String str) {
        }

        @Override // com.byazt.p370fm.InterfaceC7845z
        /* JADX INFO: renamed from: vf */
        public void mo30491vf(boolean z) {
            AbstractC7295vf abstractC7295vf = AbstractC7295vf.this;
            if (abstractC7295vf.f30666ju != z) {
                abstractC7295vf.f30666ju = z;
                abstractC7295vf.f30665jq.m32536a();
            }
        }

        @Override // com.byazt.p370fm.InterfaceC7845z
        /* JADX INFO: renamed from: w */
        public void mo30492w() {
            C10944h.m53426vf().m53445dt(AbstractC7295vf.this.f30654a, "stats_reward_full_click_express_close");
            AbstractC7295vf.this.f30665jq.m32547vf();
        }

        @Override // com.byazt.p370fm.InterfaceC7845z
        /* JADX INFO: renamed from: mj */
        public void mo30482mj() {
            C10944h.m53426vf().m53445dt(AbstractC7295vf.this.f30654a, "stats_reward_full_click_express_close");
            AbstractC7295vf.this.f30678vf.finish();
        }

        @Override // com.byazt.p370fm.InterfaceC7845z
        /* JADX INFO: renamed from: vf */
        public void mo30488vf(int i) {
            if (i != 1) {
                if (i == 2) {
                    AbstractC7295vf.this.f30677tn.m32644pw();
                    return;
                }
                if (i == 3) {
                    AbstractC7295vf.this.f30677tn.m32668ww();
                    return;
                } else if (i == 4) {
                    AbstractC7295vf.this.f30677tn.m32638mj();
                    return;
                } else if (i != 5) {
                    return;
                }
            }
            if (AbstractC7295vf.this.f30677tn.m32620a() || AbstractC7295vf.this.f30677tn.m32649t() || AbstractC7295vf.this.f30677tn.m32643po()) {
                return;
            }
            AbstractC7295vf.this.f30678vf.m35868a(0L, false);
        }

        @Override // com.byazt.p370fm.InterfaceC7845z
        /* JADX INFO: renamed from: vf */
        public long mo30485vf() {
            if (AbstractC7295vf.this.mo30328y(true)) {
                hashCode();
                return ((long) AbstractC7295vf.this.m30470ww()) * 1000;
            }
            AbstractC7295vf abstractC7295vf = AbstractC7295vf.this;
            abstractC7295vf.m30434a(abstractC7295vf.m30469w(true));
            return AbstractC7295vf.this.f30669mg.m38206vf();
        }

        @Override // com.byazt.p370fm.InterfaceC7845z
        public void setPauseFromExpressView(boolean z) {
            AbstractC7295vf.this.f30678vf.m35920qa(1);
        }

        @Override // com.byazt.p370fm.InterfaceC7845z
        /* JADX INFO: renamed from: a */
        public int mo30474a() {
            if (AbstractC7295vf.this.mo30328y(true)) {
                int i = AbstractC7295vf.this.f30678vf.m35931u() ? 3 : 2;
                if (AbstractC7295vf.this.f30678vf.m35952x()) {
                    return 5;
                }
                return i;
            }
            if (AbstractC7295vf.this.f30660fo.m40170a()) {
                return 4;
            }
            if (AbstractC7295vf.this.f30660fo.m40182t()) {
                return 5;
            }
            if (AbstractC7295vf.this.f30677tn.m32625dt()) {
                return 1;
            }
            if (AbstractC7295vf.this.f30677tn.m32620a()) {
                return 2;
            }
            AbstractC7295vf.this.f30677tn.m32649t();
            return 3;
        }

        @Override // com.byazt.p370fm.InterfaceC7845z
        /* JADX INFO: renamed from: t */
        public int mo30483t() {
            return AbstractC7295vf.this.m30470ww();
        }

        @Override // com.byazt.p370fm.InterfaceC7845z
        /* JADX INFO: renamed from: g */
        public void mo30479g() {
            AbstractC7295vf.this.f30665jq.m32545t();
        }

        @Override // com.byazt.p370fm.InterfaceC7845z
        /* JADX INFO: renamed from: fo */
        public void mo30478fo() {
            AbstractC7295vf.this.f30678vf.mo35956y(3);
        }

        @Override // com.byazt.p370fm.InterfaceC7845z
        /* JADX INFO: renamed from: i */
        public void mo30481i(int i) {
            AbstractC7295vf.this.f30678vf.m35889g(i);
        }

        @Override // com.byazt.p370fm.InterfaceC7845z
        /* JADX INFO: renamed from: vf */
        public void mo30487vf(float f, float f2, float f3, float f4, int i) {
            AbstractC7295vf.this.f30678vf.m35934vf(f, f2, f3, f4, i);
        }

        @Override // com.byazt.p370fm.InterfaceC7845z
        /* JADX INFO: renamed from: dt */
        public void mo30476dt() {
            AbstractC7295vf.this.f30680ww = true;
        }

        @Override // com.byazt.p370fm.InterfaceC7845z
        /* JADX INFO: renamed from: a */
        public void mo30475a(int i) {
            if (C7116u.m28879i(AbstractC7295vf.this.f30654a)) {
                AbstractC7295vf.this.f30678vf.mo35880dt(1);
            } else {
                AbstractC7295vf.this.f30678vf.m35938vf(i, false);
            }
        }

        @Override // com.byazt.p370fm.InterfaceC7845z
        /* JADX INFO: renamed from: i */
        public void mo30480i() {
            AbstractC7295vf.this.f30680ww = false;
        }

        @Override // com.byazt.p370fm.InterfaceC7845z
        /* JADX INFO: renamed from: vf */
        public void mo30486vf(float f) {
            C8324t c8324t = AbstractC7295vf.this.f30669mg;
            if (c8324t != null) {
                c8324t.m38205t((int) (1000.0f / f));
            }
            AbstractC7295vf.this.f30678vf.m35895if().m32652vf(f);
        }

        @Override // com.byazt.p370fm.InterfaceC7845z
        /* JADX INFO: renamed from: t */
        public void mo30484t(int i) {
            AbstractC7295vf abstractC7295vf = AbstractC7295vf.this;
            abstractC7295vf.f30676td = true;
            abstractC7295vf.f30678vf.m35897jq(i);
        }

        @Override // com.byazt.p370fm.InterfaceC7845z
        /* JADX INFO: renamed from: dt */
        public void mo30477dt(int i) {
            AbstractC7295vf.this.f30678vf.mo35925t(i);
        }

        @Override // com.byazt.p370fm.InterfaceC7845z
        /* JADX INFO: renamed from: vf */
        public void mo30490vf(C7088k c7088k) {
            AbstractC7295vf abstractC7295vf = AbstractC7295vf.this;
            if (abstractC7295vf.f30655c == null || abstractC7295vf.f30678vf == null) {
                return;
            }
            AbstractC7295vf abstractC7295vf2 = AbstractC7295vf.this;
            C10012vf c10012vf = new C10012vf(abstractC7295vf2.f30678vf, c7088k, abstractC7295vf2.f30667l, 7);
            AbstractC7295vf.this.f30655c.m32500vf(c7088k, c10012vf);
            ((C8154vf) c10012vf.m48344vf(C8154vf.class)).m36853vf(AbstractC7295vf.this.f30678vf.m35933vf(c7088k));
        }

        @Override // com.byazt.p370fm.InterfaceC7845z
        /* JADX INFO: renamed from: y */
        public void mo30493y() {
            AbstractC7295vf.this.f30678vf.m35877dd();
        }
    };

    /* JADX INFO: renamed from: a */
    public void mo30336a(Map<String, Object> map) {
    }

    /* JADX INFO: renamed from: cp */
    public void mo30338cp() {
    }

    /* JADX INFO: renamed from: fj */
    public InterfaceC7747a mo30443fj() {
        return null;
    }

    /* JADX INFO: renamed from: h */
    public void mo30340h() {
    }

    /* JADX INFO: renamed from: jq */
    public boolean mo30447jq() {
        return false;
    }

    /* JADX INFO: renamed from: jr */
    public void mo30411jr() {
    }

    /* JADX INFO: renamed from: n */
    public int mo30347n() {
        return 0;
    }

    /* JADX INFO: renamed from: p */
    public void mo30348p() {
    }

    /* JADX INFO: renamed from: r */
    public boolean mo30457r() {
        return false;
    }

    /* JADX INFO: renamed from: s */
    public boolean mo30379s() {
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public void mo30367vf(int i) {
    }

    /* JADX INFO: renamed from: vf */
    public void mo30368vf(int i, int i2, Intent intent) {
    }

    /* JADX INFO: renamed from: vf */
    public void mo30353vf(View view) {
    }

    /* JADX INFO: renamed from: vf */
    public void mo30354vf(Map<String, Object> map) {
    }

    /* JADX INFO: renamed from: vf */
    public void mo30355vf(JSONObject jSONObject) {
    }

    /* JADX INFO: renamed from: xj */
    public void mo30357xj() {
    }

    public AbstractC7295vf(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k) {
        this.f30678vf = tTBaseVideoActivity;
        this.f30654a = c7088k;
        this.f30675t = c7088k.m28362qw();
        this.f30658dt = c7088k.m28183ej();
    }

    /* JADX INFO: renamed from: vf */
    public void m30466vf(C7589i c7589i, C7592w c7592w, C7587a c7587a, C7588dt c7588dt, C7591vf c7591vf) {
        this.f30665jq = c7589i;
        this.f30677tn = c7592w;
        this.f30655c = c7587a;
        this.f30671ot = c7588dt;
        this.f30659e = c7591vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m30468vf(String str, boolean z, boolean z2, C8324t c8324t) {
        this.f30667l = str;
        this.f30666ju = z;
        this.f30663h = z2;
        this.f30669mg = c8324t;
    }

    /* JADX INFO: renamed from: vf */
    public C7589i m30464vf() {
        return this.f30665jq;
    }

    /* JADX INFO: renamed from: vf */
    public final void m30467vf(AbstractC10010i abstractC10010i) {
        this.f30681y = abstractC10010i;
        TTBaseVideoActivity tTBaseVideoActivity = this.f30678vf;
        C7088k c7088k = this.f30654a;
        String str = this.f30667l;
        this.f30656cp = new C7842w(tTBaseVideoActivity, c7088k, str, C11136po.m54487dt(str)) { // from class: com.byazt.bvr.vf.2
            @Override // com.byazt.p370fm.C7842w, com.byazt.sto.C10008a, com.byazt.sto.AbstractViewOnClickListenerC10009dt
            /* JADX INFO: renamed from: vf */
            public void mo30494vf(View view, C7076fo c7076fo) {
                if (C7088k.m28110w(this.f45079vf)) {
                    return;
                }
                super.mo30494vf(view, c7076fo);
                AbstractC7295vf.this.f30678vf.mo31124vf(2);
            }
        };
        TTBaseVideoActivity tTBaseVideoActivity2 = this.f30678vf;
        C7088k c7088k2 = this.f30654a;
        String str2 = this.f30667l;
        this.f30672p = new C7828i(tTBaseVideoActivity2, c7088k2, str2, C11136po.m54487dt(str2)) { // from class: com.byazt.bvr.vf.3
            @Override // com.byazt.p370fm.C7828i, com.byazt.sto.C10008a, com.byazt.sto.AbstractViewOnClickListenerC10009dt
            /* JADX INFO: renamed from: vf */
            public void mo30494vf(View view, C7076fo c7076fo) {
                if (C7088k.m28110w(this.f45079vf)) {
                    return;
                }
                super.mo30494vf(view, c7076fo);
                C10214a c10214a = (C10214a) this.f45088y.m49867vf(C10214a.class);
                if (c10214a == null || !c10214a.m49861a(view)) {
                    return;
                }
                AbstractC7295vf.this.f30678vf.mo31124vf(2);
            }
        };
        this.f30683z.setClickListener(this.f30681y);
    }

    /* JADX INFO: renamed from: kn */
    private void m30431kn() {
        this.f30665jq.m32555vf(false);
        this.f30661g.m40142w(8);
        this.f30661g.m40131i(8);
        this.f30661g.mo40136t(8);
        mo30318d();
    }

    /* JADX INFO: renamed from: a */
    public void m30433a() {
        mo30323or();
        if (mo30322ls()) {
            C7116u.m28898vf(this.f30654a, true);
        }
        m30431kn();
        if (mo30316au()) {
            this.f30655c.m32460a();
        }
        if (mo30356w()) {
            m30445i();
        } else {
            this.f30678vf.mo35873c();
            mo30324t();
        }
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: t */
    public void mo30324t() {
        m30438dt();
    }

    /* JADX INFO: renamed from: dt */
    public void m30438dt() {
        boolean zM40194w = this.f30660fo.m40194w();
        if (!this.f30655c.m32513xj() && !zM40194w) {
            mo30374cz();
        }
        this.f30655c.m32504vf(this.f30660fo.m40178l());
        if (zM40194w) {
            this.f30660fo.m40183vf().setBackgroundColor(-16777216);
        }
        this.f30661g.m40137t(!zM40194w);
        this.f30660fo.m40181t(zM40194w);
        this.f30665jq.m32555vf(mo30325tc() || !zM40194w);
        this.f30678vf.m35949w();
    }

    /* JADX INFO: renamed from: i */
    public void m30445i() {
        this.f30678vf.m35910mj(0);
        this.f30665jq.m32555vf(mo30325tc());
        float[] fArrM30437c = {this.f30664i, this.f30679w};
        if (fArrM30437c[0] < 10.0f || fArrM30437c[1] < 10.0f) {
            fArrM30437c = m30437c();
        }
        this.f30660fo.m40184vf(this.f30654a, C11149yz.m54700vf(this.f30678vf.mo35951ww() ? 7 : 8, String.valueOf(C11136po.m54514l(this.f30654a)), fArrM30437c[0], fArrM30437c[1], this.f30654a), this.f30667l, this.f30666ju, this.f30678vf.mo35932vf());
        this.f30661g.m40137t(false);
        this.f30660fo.m40181t(true);
        this.f30660fo.m40187vf(this.f30662gn);
        this.f30660fo.m40185vf(new AbstractC7841vf() { // from class: com.byazt.bvr.vf.4
            @Override // com.byazt.p370fm.AbstractC7841vf
            /* JADX INFO: renamed from: a */
            public void mo30495a(View view, int i) {
            }

            @Override // com.byazt.p370fm.AbstractC7841vf
            /* JADX INFO: renamed from: vf */
            public void mo30497vf(View view, int i) {
            }

            @Override // com.byazt.p370fm.AbstractC7841vf
            /* JADX INFO: renamed from: vf */
            public void mo30498vf(View view, String str, int i) {
                if (AbstractC7295vf.this.f30655c.m32513xj()) {
                    return;
                }
                AbstractC7295vf.this.f30655c.m32460a();
                AbstractC7295vf.this.f30678vf.mo35873c();
                AbstractC7295vf.this.f30678vf.m35910mj(8);
                AbstractC7295vf.this.f30665jq.m32555vf(true);
                C8811fo.m40998a().post(new Runnable() { // from class: com.byazt.bvr.vf.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AbstractC7295vf.this.f30678vf.m35896jq();
                    }
                });
            }

            @Override // com.byazt.p370fm.AbstractC7841vf
            /* JADX INFO: renamed from: vf */
            public void mo30496vf(View view, float f, float f2) {
                if (AbstractC7295vf.this.f30655c.m32513xj()) {
                    return;
                }
                AbstractC7295vf.this.f30655c.m32460a();
                AbstractC7295vf.this.f30678vf.mo35873c();
                AbstractC7295vf.this.f30678vf.m35910mj(8);
                AbstractC7295vf abstractC7295vf = AbstractC7295vf.this;
                abstractC7295vf.f30670mj = abstractC7295vf.f30660fo.m40174g();
                AbstractC7295vf abstractC7295vf2 = AbstractC7295vf.this;
                if (abstractC7295vf2.f30670mj == 0) {
                    C7116u.m28869a(abstractC7295vf2.f30654a, true);
                }
                AbstractC7295vf.this.mo30324t();
            }
        });
        ((C8154vf) this.f30656cp.m48344vf(C8154vf.class)).m36853vf(this.f30678vf.m35901k());
        ((C8154vf) this.f30672p.m48344vf(C8154vf.class)).m36853vf(this.f30678vf.m35901k());
        this.f30678vf.m35942vf((C8153t) this.f30656cp.m48344vf(C8153t.class));
        this.f30678vf.m35942vf((C8153t) this.f30672p.m48344vf(C8153t.class));
        this.f30660fo.m40186vf(this.f30656cp, this.f30672p);
        this.f30660fo.m40195y();
    }

    /* JADX INFO: renamed from: w */
    public boolean mo30356w() {
        return C7084if.m28061vf(this.f30654a) == 2;
    }

    /* JADX INFO: renamed from: mj */
    public boolean m30452mj() {
        C8677i c8677i;
        return mo30356w() && (c8677i = this.f30660fo) != null && c8677i.m40194w();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /* JADX INFO: renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo30358y() {
        if (!this.f30663h) {
            boolean z = this instanceof C7289fo;
            if (C7116u.m28887p(this.f30654a)) {
                z = true;
            }
            if (this.f30658dt != 100.0f || z) {
                m30436bp();
            } else {
                this.f30678vf.m35922s().setBackgroundColor(-16777216);
            }
        }
        if ((this instanceof C7289fo) || this.f30658dt == 100.0f) {
            return;
        }
        try {
            final View decorView = this.f30678vf.getWindow().getDecorView();
            decorView.post(new Runnable() { // from class: com.byazt.bvr.vf.5
                @Override // java.lang.Runnable
                public void run() {
                    int iM54239fo = (int) (C11112ab.m54239fo((Context) AbstractC7295vf.this.f30678vf) / 2.0f);
                    int paddingLeft = decorView.getPaddingLeft();
                    int paddingRight = decorView.getPaddingRight();
                    int paddingTop = decorView.getPaddingTop();
                    int paddingBottom = decorView.getPaddingBottom();
                    if (AbstractC7295vf.this.f30675t == 1 && !C11112ab.m54230a()) {
                        paddingTop += iM54239fo;
                        paddingBottom += iM54239fo;
                    }
                    if (AbstractC7295vf.this.f30675t == 2 && !C11112ab.m54230a()) {
                        paddingLeft += iM54239fo;
                        paddingRight += iM54239fo;
                    }
                    decorView.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    public View mo30339g() {
        if (this.f30658dt != 100.0f) {
            return m30463u();
        }
        int iM28219gm = this.f30654a.m28219gm();
        if (iM28219gm == 1) {
            return C8460w.m38726t(this.f30678vf);
        }
        if (iM28219gm == 3) {
            return C8460w.m38694dt(this.f30678vf);
        }
        return C8460w.m38732vf(this.f30678vf);
    }

    /* JADX INFO: renamed from: fo */
    public View mo30377fo() {
        if (this.f30683z == null) {
            this.f30683z = new CommonEndCardFrameLayout(this.f30678vf, this.f30654a);
        }
        return this.f30683z;
    }

    /* JADX INFO: renamed from: z */
    public View m30473z() {
        return C8460w.m38703i(this.f30678vf);
    }

    /* JADX INFO: renamed from: vf */
    public C8673a mo30351vf(boolean z) {
        if (this.f30658dt != 100.0f) {
            this.f30661g = new C8678mj(this.f30678vf, this.f30654a, z);
        } else {
            this.f30661g = new C8679t(this.f30678vf, this.f30654a, z);
        }
        return this.f30661g;
    }

    /* JADX INFO: renamed from: l */
    public C8677i m30449l() {
        C8677i c8677i = new C8677i(this.f30678vf);
        this.f30660fo = c8677i;
        return c8677i;
    }

    /* JADX INFO: renamed from: ju */
    public AbstractEndCardFrameLayout m30448ju() {
        return this.f30683z;
    }

    /* JADX INFO: renamed from: vf */
    public void m30465vf(int i, int i2) {
        this.f30664i = i;
        this.f30679w = i2;
    }

    /* JADX INFO: renamed from: a */
    public void mo30337a(boolean z) {
        C8677i c8677i = this.f30660fo;
        if (c8677i != null) {
            c8677i.m40176i();
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m30432vf(C7088k c7088k) {
        return (c7088k.mo28209g() == 4) && !TextUtils.isEmpty(c7088k.mo28178e());
    }

    /* JADX INFO: renamed from: t */
    public void mo30460t(boolean z) {
        if (this.f30654a.m28183ej() != 100.0f) {
            if (C9390c.m44357a().m52264fo(C11136po.m54514l(this.f30654a)) || this.f30663h) {
                if (C8615w.f38229t && C8615w.f38227a && m30432vf(this.f30654a)) {
                    C8615w.f38227a = false;
                    C8615w.f38229t = false;
                    this.f30678vf.finish();
                } else if (z && !C8615w.f38229t) {
                    this.f30678vf.finish();
                } else {
                    if (!this.f30655c.m32485n() || C8615w.f38229t) {
                        return;
                    }
                    this.f30678vf.finish();
                }
            }
        }
    }

    /* JADX INFO: renamed from: lg */
    public void m30450lg() {
        C8677i c8677i = this.f30660fo;
        if (c8677i != null) {
            c8677i.m40179lg();
        }
    }

    /* JADX INFO: renamed from: qa */
    public void mo30350qa() {
        AbstractEndCardFrameLayout abstractEndCardFrameLayout = this.f30683z;
        if (abstractEndCardFrameLayout != null) {
            abstractEndCardFrameLayout.mo50978a();
        }
        C8677i c8677i = this.f30660fo;
        if (c8677i != null) {
            c8677i.m40171dt();
        }
        if (mo30319dd() || this.f30655c.m32513xj()) {
            return;
        }
        this.f30655c.m32487p();
    }

    /* JADX INFO: renamed from: cz */
    public void mo30374cz() {
        this.f30661g.m40135qa();
        this.f30665jq.m32538a(this.f30654a.m28492wj());
        this.f30665jq.m32541i(mo30327xp());
        this.f30661g.m40142w(0);
        this.f30661g.m40131i(0);
    }

    /* JADX INFO: renamed from: tn */
    public FrameLayout m30462tn() {
        C8677i c8677i;
        if (C7115tn.m28849dt(this.f30654a)) {
            return this.f30683z.getVideoArea();
        }
        if (mo30356w() && (c8677i = this.f30660fo) != null && c8677i.m40194w()) {
            return this.f30660fo.m40183vf();
        }
        return this.f30661g.m40133l();
    }

    /* JADX INFO: renamed from: dt */
    public void m30439dt(boolean z) {
        float f = this.f30658dt;
        if (f != 100.0f) {
            int i = (int) (f * 1000.0f);
            if (this.f30675t == 1) {
                if (i == 666 || i == 1000 || i == 1500 || i == 1777) {
                    this.f30661g.mo40128dt(8);
                    return;
                } else {
                    this.f30661g.mo40128dt(z ? 0 : 8);
                    return;
                }
            }
        } else {
            if (z) {
                if (this.f30675t == 1) {
                    this.f30661g.mo40128dt(0);
                }
                if (C10554vf.m51549vf(this.f30654a)) {
                    this.f30661g.m40142w(0);
                    return;
                }
                return;
            }
            if (this.f30675t != 1) {
                return;
            }
        }
        this.f30661g.mo40128dt(8);
    }

    /* JADX INFO: renamed from: c */
    public float[] m30437c() {
        TTBaseVideoActivity tTBaseVideoActivity = this.f30678vf;
        int iM54235dt = C11112ab.m54235dt(tTBaseVideoActivity, C11112ab.m54239fo((Context) tTBaseVideoActivity));
        float f = this.f30679w;
        float f2 = this.f30664i;
        int i = this.f30675t;
        if ((i == 1) != (f > f2)) {
            float f3 = f + f2;
            f2 = f3 - f2;
            f = f3 - f2;
        }
        if (i == 1) {
            f -= iM54235dt;
        } else {
            f2 -= iM54235dt;
        }
        return new float[]{f2, f};
    }

    /* JADX INFO: renamed from: ot */
    public void mo30455ot() {
        C8677i c8677i = this.f30660fo;
        if (c8677i != null) {
            c8677i.m40189vf(this.f30669mg);
        }
        if (this.f30663h) {
            this.f30661g.mo40127a((int) (this.f30677tn.m32637mg() / 1000));
        }
    }

    /* JADX INFO: renamed from: i */
    public void mo30342i(boolean z) {
        this.f30666ju = z;
        this.f30677tn.m32648t(z);
    }

    /* JADX INFO: renamed from: e */
    public final int m30440e() {
        return this.f30670mj;
    }

    /* JADX INFO: renamed from: vf */
    public AbstractC10133a.vf mo30352vf(C7088k c7088k, final AbstractC10135fo abstractC10135fo) {
        C10141t c10141t = new C10141t(this.f30678vf, c7088k);
        c10141t.m49486vf(m30442f());
        c10141t.m49482a(m30456po());
        c10141t.m49470t(this.f30678vf.mo35912n());
        c10141t.m49468dt(this.f30678vf.mo35921r());
        c10141t.m49485t(this.f30680ww);
        c10141t.m49484dt(C7116u.m28893td(c7088k) && !this.f30678vf.f34692w.get());
        this.f30678vf.m35884f();
        return c10141t.mo49466a(new AbstractC10135fo() { // from class: com.byazt.bvr.vf.6
            @Override // com.byazt.tpb.AbstractC10135fo
            /* JADX INFO: renamed from: vf */
            public void mo30361vf() {
                AbstractC10135fo abstractC10135fo2 = abstractC10135fo;
                if (abstractC10135fo2 != null) {
                    abstractC10135fo2.mo30361vf();
                }
                AbstractC7295vf.this.f30678vf.m35907m();
            }

            @Override // com.byazt.tpb.AbstractC10135fo
            /* JADX INFO: renamed from: a */
            public void mo30359a() {
                AbstractC10135fo abstractC10135fo2 = abstractC10135fo;
                if (abstractC10135fo2 != null) {
                    abstractC10135fo2.mo30359a();
                }
            }

            @Override // com.byazt.tpb.AbstractC10135fo
            /* JADX INFO: renamed from: vf */
            public void mo30499vf(int i) {
                AbstractC10135fo abstractC10135fo2 = abstractC10135fo;
                if (abstractC10135fo2 != null) {
                    abstractC10135fo2.mo30499vf(i);
                }
            }

            @Override // com.byazt.tpb.AbstractC10135fo
            /* JADX INFO: renamed from: t */
            public void mo30360t() {
                AbstractC10135fo abstractC10135fo2 = abstractC10135fo;
                if (abstractC10135fo2 != null) {
                    abstractC10135fo2.mo30360t();
                }
            }
        });
    }

    /* JADX INFO: renamed from: pw */
    public void mo30349pw() {
        mo30317b();
    }

    /* JADX INFO: renamed from: ww */
    public int m30470ww() {
        return this.f30669mg.m38202i() + this.f30669mg.m38198a();
    }

    /* JADX INFO: renamed from: td */
    public int m30461td() {
        return this.f30669mg.m38202i();
    }

    /* JADX INFO: renamed from: yz */
    public int m30472yz() {
        return this.f30669mg.m38208w();
    }

    /* JADX INFO: renamed from: mg */
    public void m30451mg() {
        if (this.f30673pw < 0) {
            this.f30673pw = this.f30655c.m32470f();
        }
        int i = this.f30673pw;
        if (i <= 0) {
            if (i == 0) {
                this.f30678vf.mo35880dt(0);
                this.f30665jq.m32556vf(false, "奖励已领取", null, true, true);
                return;
            }
            return;
        }
        this.f30673pw = i - 1;
        this.f30665jq.m32556vf(false, this.f30673pw + "s", null, true, true);
    }

    /* JADX INFO: renamed from: gn */
    public void m30444gn() {
        this.f30668lg = true;
    }

    /* JADX INFO: renamed from: po */
    public int m30456po() {
        if (mo30326x()) {
            return m30470ww();
        }
        return mo30344m() + m30471yq();
    }

    /* JADX INFO: renamed from: w */
    public int m30469w(boolean z) {
        if (mo30320dg() && this.f30655c.m32484mp()) {
            return this.f30673pw;
        }
        if (mo30326x()) {
            if (mo30328y(false)) {
                return m30429g(z);
            }
            return Math.max(mo30371k() - m30470ww(), 0);
        }
        return mo30345mj(z);
    }

    /* JADX INFO: renamed from: g */
    private int m30429g(boolean z) {
        double dMax;
        float fM28170dq = this.f30654a.m28170dq() / 100.0f;
        if (z) {
            dMax = Math.max(Math.min(C7104ox.m28720mj(this.f30654a) * ((double) fM28170dq), C7116u.m28896vf() / 1000) - ((double) m30470ww()), 0.0d);
        } else {
            dMax = Math.max(C7104ox.m28720mj(this.f30654a) - ((double) m30470ww()), 0.0d);
        }
        return (int) dMax;
    }

    /* JADX INFO: renamed from: ab */
    public int m30435ab() {
        int i;
        if (mo30320dg() && this.f30655c.m32484mp() && (i = this.f30673pw) >= 0) {
            return i;
        }
        if (mo30326x()) {
            float fM28170dq = this.f30654a.m28170dq() / 100.0f;
            if (mo30328y(false)) {
                return m30429g(true);
            }
            return (int) Math.max((mo30371k() * fM28170dq) - m30470ww(), 0.0f);
        }
        return mo30346mp();
    }

    /* JADX INFO: renamed from: mj */
    public int mo30345mj(boolean z) {
        if (z) {
            return m30428fo(false);
        }
        return m30430hz();
    }

    /* JADX INFO: renamed from: mp */
    public int mo30346mp() {
        return m30428fo(true);
    }

    /* JADX INFO: renamed from: fo */
    private int m30428fo(boolean z) {
        long jM32637mg = this.f30677tn.m32637mg();
        if (z) {
            long jMax = Math.max(Math.min(C7116u.m28896vf(), (long) ((this.f30677tn.m32650td() * 1000.0d) * ((double) (this.f30654a.m28170dq() / 100.0f)))) - (jM32637mg + (((long) m30471yq()) * 1000)), 0L);
            return (int) Math.max(((long) ((int) (jMax / 1000))) + (((int) (jMax % 1000)) > 500 ? 1L : 0L), 0L);
        }
        long jMin = Math.min(C7116u.m28896vf(), (long) (this.f30677tn.m32650td() * 1000.0d));
        long jM30471yq = ((long) m30471yq()) * 1000;
        long jM32650td = (long) ((this.f30677tn.m32650td() % 1.0d) * 1000.0d);
        if (jM32650td > 0) {
            jM32637mg -= 1000 - jM32650td;
        }
        return Math.round((jMin - (jM32637mg + jM30471yq)) / 1000.0f);
    }

    /* JADX INFO: renamed from: hz */
    private int m30430hz() {
        long jMax = Math.max(((long) (this.f30677tn.m32650td() * 1000.0d)) - this.f30677tn.m32637mg(), 0L);
        return Math.max((((int) (jMax / 1000)) + (((int) (jMax % 1000)) > 500 ? 1 : 0)) - m30471yq(), 0);
    }

    /* JADX INFO: renamed from: a */
    public void m30434a(int i) {
        this.f30682yz = i;
    }

    /* JADX INFO: renamed from: f */
    public int m30442f() {
        int i = this.f30682yz;
        return i == Integer.MIN_VALUE ? m30469w(true) : i;
    }

    /* JADX INFO: renamed from: m */
    public int mo30344m() {
        return (int) (this.f30677tn.m32637mg() / 1000);
    }

    /* JADX INFO: renamed from: k */
    public int mo30371k() {
        if (C11134ot.m54451t(this.f30654a)) {
            return C11134ot.m54449i(this.f30654a);
        }
        return C7116u.m28883lg(this.f30654a);
    }

    /* JADX INFO: renamed from: bp */
    public void m30436bp() {
        if (this.f30657cz || Build.VERSION.SDK_INT == 26) {
            return;
        }
        Window window = this.f30678vf.getWindow();
        if (window != null) {
            this.f30678vf.requestWindowFeature(1);
            window.setBackgroundDrawable(new ColorDrawable(-2013265920));
            window.setStatusBarColor(-16777216);
            window.clearFlags(TTAdConstant.KEY_CLICK_AREA);
        }
        C11112ab.m54253mj((Activity) this.f30678vf);
        this.f30657cz = true;
    }

    /* JADX INFO: renamed from: oi */
    public boolean m30454oi() {
        return !this.f30663h && this.f30675t == 1 && C7116u.m28887p(this.f30654a) && this.f30654a.m28183ej() != 100.0f;
    }

    /* JADX INFO: renamed from: sh */
    public InterfaceC7845z m30458sh() {
        return this.f30662gn;
    }

    /* JADX INFO: renamed from: t */
    public void m30459t(int i) {
        this.f30669mg.m38207vf(i);
    }

    /* JADX INFO: renamed from: yq */
    public int m30471yq() {
        return this.f30669mg.m38198a();
    }

    /* JADX INFO: renamed from: em */
    public int m30441em() {
        return this.f30669mg.m38204t();
    }

    /* JADX INFO: renamed from: if */
    public boolean m30446if() {
        return this.f30676td;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: b */
    public boolean mo30317b() {
        return C7116u.m28873cz(this.f30654a) || this.f30655c.m32484mp();
    }

    /* JADX INFO: renamed from: o */
    public void m30453o() {
        C8677i c8677i = this.f30660fo;
        if (c8677i != null) {
            c8677i.m40189vf(this.f30669mg);
        }
        if (mo30320dg() && this.f30655c.m32484mp()) {
            m30451mg();
        } else {
            mo30329yf();
        }
    }

    /* JADX INFO: renamed from: u */
    public View m30463u() {
        int i = (int) (this.f30658dt * 1000.0f);
        if (this.f30675t == 1) {
            if (i == 666) {
                return C8460w.m38695e(this.f30678vf);
            }
            if (i == 1000) {
                return C8460w.m38735ww(this.f30678vf);
            }
            if (i == 1500) {
                return C8460w.m38721pw(this.f30678vf);
            }
            if (i == 1777) {
                return C8460w.m38728td(this.f30678vf);
            }
            return C8460w.m38740yz(this.f30678vf);
        }
        if (i == 562) {
            return C8460w.m38715n(this.f30678vf);
        }
        if (i == 666) {
            return C8460w.m38712mg(this.f30678vf);
        }
        if (i == 1000) {
            return C8460w.m38735ww(this.f30678vf);
        }
        if (i == 1500) {
            return C8460w.m38701gn(this.f30678vf);
        }
        return C8460w.m38723r(this.f30678vf);
    }
}
