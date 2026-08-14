package com.byazt.bvr;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.p271az.C7086jr;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7094mg;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p468js.C8567dt;
import com.byazt.p487kp.C8673a;
import com.byazt.p487kp.C8675fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9416vf;
import com.byazt.p630rl.C9779vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11136po;
import com.byazt.pny.C9503dt;
import com.byazt.tpb.AbstractC10133a;
import com.byazt.tpb.AbstractC10135fo;
import com.byazt.tpb.C10137i;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bvr.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 188, 88})
public class C7289fo extends AbstractC7295vf {

    /* JADX INFO: renamed from: gn */
    public final List<C9779vf> f30614gn;

    /* JADX INFO: renamed from: n */
    public int f30615n;

    /* JADX INFO: renamed from: a */
    public static int m30332a(C7088k c7088k) {
        return 11;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: au */
    public boolean mo30316au() {
        return false;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: dd */
    public boolean mo30319dd() {
        return true;
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: w */
    public boolean mo30356w() {
        return false;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: xp */
    public boolean mo30327xp() {
        return true;
    }

    public C7289fo(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k) {
        super(tTBaseVideoActivity, c7088k);
        this.f30614gn = new ArrayList();
        this.f30615n = 0;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m30335vf(C7088k c7088k) {
        if (c7088k == null || !C7094mg.m28579vf(c7088k)) {
            return false;
        }
        if (!C9503dt.m45455vf(String.valueOf(C11136po.m54514l(c7088k)))) {
            return true;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(InnoMain.INNO_KEY_CID, c7088k.mo28335p());
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        C10944h.m53426vf().m53475vf(c7088k, "refresh_max", jSONObject);
        C8567dt.m39465mj(c7088k, C11136po.m54473a(c7088k), "refresh_max", null);
        return false;
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: vf */
    public C8673a mo30351vf(boolean z) {
        C8675fo c8675fo = new C8675fo(this.f30678vf, this.f30654a, z);
        c8675fo.m40161vf(new float[]{this.f30664i, this.f30679w});
        this.f30661g = c8675fo;
        return c8675fo;
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: g */
    public View mo30339g() {
        FrameLayout frameLayout = new FrameLayout(this.f30678vf);
        frameLayout.setId(2114387959);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setBackgroundColor(0);
        return frameLayout;
    }

    /* JADX INFO: renamed from: gt */
    private C8675fo m30334gt() {
        C8673a c8673a = this.f30661g;
        if (c8673a instanceof C8675fo) {
            return (C8675fo) c8673a;
        }
        return null;
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: p */
    public void mo30348p() {
        ((C8675fo) this.f30661g).m40159t();
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: d */
    public void mo30318d() {
        this.f30665jq.m32555vf(false);
        this.f30665jq.m32538a(false);
        this.f30665jq.m32541i(false);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: h */
    public void mo30340h() {
        super.mo30340h();
        ((C8675fo) this.f30661g).m40156a();
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: a */
    public void mo30337a(boolean z) {
        super.mo30337a(z);
        ((C8675fo) this.f30661g).m40159t();
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: y */
    public void mo30358y() {
        super.mo30358y();
        C9779vf c9779vf = new C9779vf(this.f30678vf, this.f30654a, this.f30667l, mo30319dd(), true);
        c9779vf.m43709vf(this.f30666ju);
        this.f30614gn.add(c9779vf);
        if (C7094mg.m28577t(this.f30654a)) {
            try {
                JSONArray jSONArray = new JSONArray(this.f30654a.m28501xc());
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(C9416vf.m44827vf(jSONArray.getJSONObject(i)));
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(this.f30654a);
                arrayList2.addAll(arrayList);
                if (C7094mg.m28580vf(arrayList2)) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        C9779vf c9779vf2 = new C9779vf(this.f30678vf, (C7088k) arrayList.get(i2), this.f30667l, mo30319dd(), false);
                        c9779vf2.m43709vf(this.f30666ju);
                        this.f30614gn.add(c9779vf2);
                    }
                }
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf, com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: t */
    public void mo30324t() {
        this.f30661g.m40137t(true);
        if (m30334gt() != null) {
            m30334gt().m40160vf(this.f30614gn);
        }
        this.f30678vf.m35867a(false, true);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: pw */
    public void mo30349pw() {
        super.mo30349pw();
        C8673a c8673a = this.f30661g;
        if (c8673a instanceof C8675fo) {
            ((C8675fo) c8673a).mo40129fo();
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: mp */
    public int mo30346mp() {
        return C7086jr.m28090t(this.f30654a) - this.f30615n;
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: xj */
    public void mo30357xj() {
        super.mo30357xj();
        C8673a c8673a = this.f30661g;
        if (c8673a instanceof C8675fo) {
            ((C8675fo) c8673a).m40157dt();
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: mj */
    public int mo30345mj(boolean z) {
        if (z) {
            return mo30346mp();
        }
        return C7086jr.m28088mj(this.f30654a) - this.f30615n;
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: m */
    public int mo30344m() {
        return this.f30615n;
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: i */
    public void mo30342i(boolean z) {
        super.mo30342i(z);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: vf */
    public AbstractC10133a.vf mo30352vf(C7088k c7088k, final AbstractC10135fo abstractC10135fo) {
        this.f30678vf.m35884f();
        C10137i c10137i = new C10137i(this.f30678vf, c7088k);
        c10137i.m49486vf(m30442f());
        return c10137i.mo49466a(new AbstractC10135fo() { // from class: com.byazt.bvr.fo.1
            @Override // com.byazt.tpb.AbstractC10135fo
            /* JADX INFO: renamed from: vf */
            public void mo30361vf() {
                super.mo30361vf();
                AbstractC10135fo abstractC10135fo2 = abstractC10135fo;
                if (abstractC10135fo2 != null) {
                    abstractC10135fo2.mo30361vf();
                }
                C7289fo.this.f30678vf.m35907m();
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
            /* JADX INFO: renamed from: t */
            public void mo30360t() {
                super.mo30360t();
                AbstractC10135fo abstractC10135fo2 = abstractC10135fo;
                if (abstractC10135fo2 != null) {
                    abstractC10135fo2.mo30360t();
                }
                C7289fo.this.f30678vf.m35907m();
                C7289fo.this.f30678vf.m35898jr().m32572vf("reward_retain_dialog_next", 0, "");
            }
        });
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: qa */
    public void mo30350qa() {
        super.mo30350qa();
        this.f30661g.mo40129fo();
        List<C9779vf> list = this.f30614gn;
        if (list != null) {
            Iterator<C9779vf> it = list.iterator();
            while (it.hasNext()) {
                it.next().m43711y();
            }
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: n */
    public int mo30347n() {
        return m30332a(this.f30654a);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: vf */
    public void mo30354vf(Map<String, Object> map) {
        super.mo30354vf(map);
        map.put("refresh_num", Integer.valueOf(m30333gq()));
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: vf */
    public void mo30355vf(JSONObject jSONObject) {
        super.mo30355vf(jSONObject);
        try {
            jSONObject.put("refresh_num", m30333gq());
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: a */
    public void mo30336a(Map<String, Object> map) {
        super.mo30336a(map);
        map.put("refresh_num", Integer.valueOf(m30333gq()));
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: vf */
    public void mo30353vf(View view) {
        super.mo30353vf(view);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: cp */
    public void mo30338cp() {
        ((C8675fo) this.f30661g).m40156a();
    }

    /* JADX INFO: renamed from: gq */
    private int m30333gq() {
        int iM40158i;
        C9779vf c9779vf;
        C7088k c7088kM43705vf;
        C7094mg c7094mgM28276kw;
        C8675fo c8675fo = (C8675fo) this.f30661g;
        if (c8675fo == null || (iM40158i = c8675fo.m40158i()) < 0 || iM40158i >= this.f30614gn.size() || (c9779vf = this.f30614gn.get(iM40158i)) == null || (c7088kM43705vf = c9779vf.m43705vf()) == null || (c7094mgM28276kw = c7088kM43705vf.m28276kw()) == null) {
            return 0;
        }
        return c7094mgM28276kw.m28583t();
    }

    /* JADX INFO: renamed from: kn */
    public void m30343kn() {
        ((C8675fo) this.f30661g).m40157dt();
    }

    /* JADX INFO: renamed from: hz */
    public void m30341hz() {
        ((C8675fo) this.f30661g).m40162w();
    }
}
