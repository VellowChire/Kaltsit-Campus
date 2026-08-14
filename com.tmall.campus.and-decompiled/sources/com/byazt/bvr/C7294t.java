package com.byazt.bvr;

import android.text.TextUtils;
import android.view.View;
import com.byazt.ivl.C8460w;
import com.byazt.p271az.C7086jr;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p277be.C7169vf;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p395gq.InterfaceC8047t;
import com.byazt.p427hz.C8196w;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p487kp.C8673a;
import com.byazt.p487kp.C8674dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p557nz.C9262a;
import com.byazt.p557nz.C9264i;
import com.byazt.p557nz.C9265t;
import com.byazt.p575oy.C9416vf;
import com.byazt.p584ph.C9476t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p762xc.C10651h;
import com.byazt.p762xc.InterfaceC10656mj;
import com.byazt.p762xc.InterfaceC10661y;
import com.byazt.tpb.AbstractC10133a;
import com.byazt.tpb.AbstractC10135fo;
import com.byazt.tpb.AbstractC10142vf;
import com.byazt.tpb.C10137i;
import com.byazt.tpb.C10141t;
import com.byazt.vaf.InterfaceC10303a;
import com.byazt.yzq.C11039vf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bvr.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 188, 15})
public class C7294t extends AbstractC7295vf {

    /* JADX INFO: renamed from: ab */
    public final AtomicBoolean f30628ab;

    /* JADX INFO: renamed from: bp */
    public C9264i f30629bp;

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f30630f;

    /* JADX INFO: renamed from: fj */
    public int f30631fj;

    /* JADX INFO: renamed from: gn */
    public final List<C9262a> f30632gn;

    /* JADX INFO: renamed from: k */
    public final AtomicBoolean f30633k;

    /* JADX INFO: renamed from: m */
    public final AtomicBoolean f30634m;

    /* JADX INFO: renamed from: mp */
    public final AtomicBoolean f30635mp;

    /* JADX INFO: renamed from: n */
    public int f30636n;

    /* JADX INFO: renamed from: oi */
    public C11039vf f30637oi;

    /* JADX INFO: renamed from: po */
    public int f30638po;

    /* JADX INFO: renamed from: r */
    public int f30639r;

    /* JADX INFO: renamed from: s */
    public int f30640s;

    /* JADX INFO: renamed from: sh */
    public C7169vf f30641sh;

    /* JADX INFO: renamed from: xj */
    public int f30642xj;

    /* JADX INFO: renamed from: com.byazt.bvr.t$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        void mo30422a();

        /* JADX INFO: renamed from: dt */
        void mo30423dt();

        /* JADX INFO: renamed from: t */
        Map<String, Object> mo30424t();

        /* JADX INFO: renamed from: vf */
        void mo30425vf();

        /* JADX INFO: renamed from: vf */
        void mo30426vf(int i);

        /* JADX INFO: renamed from: vf */
        void mo30427vf(long j, long j2);
    }

    /* JADX INFO: renamed from: a */
    public static int m30380a(C7088k c7088k) {
        return 8;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: au */
    public boolean mo30316au() {
        return false;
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

    public C7294t(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k) {
        super(tTBaseVideoActivity, c7088k);
        this.f30632gn = new ArrayList();
        this.f30636n = 0;
        this.f30639r = 0;
        this.f30640s = 0;
        this.f30642xj = 0;
        this.f30631fj = 0;
        this.f30638po = 0;
        this.f30628ab = new AtomicBoolean(false);
        this.f30635mp = new AtomicBoolean(false);
        this.f30630f = new AtomicBoolean(true);
        this.f30634m = new AtomicBoolean(false);
        this.f30633k = new AtomicBoolean(true);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m30405vf(C7088k c7088k) {
        return (c7088k == null || !C7086jr.m28091vf(c7088k) || TextUtils.isEmpty(c7088k.m28501xc())) ? false : true;
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: vf */
    public C8673a mo30351vf(boolean z) {
        C8674dt c8674dt = new C8674dt(this.f30678vf, this.f30654a, z);
        float[] fArrM30437c = {this.f30664i, this.f30679w};
        if (fArrM30437c[0] < 10.0f || fArrM30437c[1] < 10.0f) {
            fArrM30437c = m30437c();
        }
        c8674dt.m40154vf(fArrM30437c);
        this.f30661g = c8674dt;
        return c8674dt;
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: g */
    public View mo30339g() {
        return C8460w.m38699fo(this.f30678vf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: gt */
    public C8674dt m30389gt() {
        C8673a c8673a = this.f30661g;
        if (c8673a instanceof C8674dt) {
            return (C8674dt) c8673a;
        }
        return null;
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: p */
    public void mo30348p() {
        if (this.f30655c.m32513xj()) {
            return;
        }
        try {
            C9264i c9264i = (C9264i) m30389gt().m40149a().m48444t(this.f30631fj);
            if (c9264i != null) {
                c9264i.m43745yz();
            }
        } catch (Exception e) {
            C8826qa.m41126t("cubic  resume exception:" + e.getMessage());
        }
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: dd */
    public boolean mo30319dd() {
        return this.f30654a.m28169dl() == 2 || this.f30654a.m28169dl() == 3 || this.f30654a.m28169dl() == 7;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: d */
    public void mo30318d() {
        this.f30665jq.m32555vf(true);
        this.f30665jq.m32538a(this.f30654a.m28492wj());
        this.f30665jq.m32546t(true);
        this.f30665jq.m32541i(true);
        if (!TextUtils.isEmpty(C7086jr.m28094z(this.f30654a))) {
            this.f30665jq.m32555vf(false);
            C11039vf c11039vf = new C11039vf(this.f30654a);
            this.f30637oi = c11039vf;
            c11039vf.m53865vf(new InterfaceC10656mj() { // from class: com.byazt.bvr.t.1

                /* JADX INFO: renamed from: vf */
                public boolean f30644vf = false;

                @Override // com.byazt.p762xc.InterfaceC10656mj
                /* JADX INFO: renamed from: vf */
                public void mo30414vf(final View view, final C10651h c10651h) {
                    if (this.f30644vf) {
                        return;
                    }
                    C7294t.this.f30678vf.m35922s().post(new Runnable() { // from class: com.byazt.bvr.t.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C7294t.this.f30678vf.m35922s().getTopFrameContainer().removeAllViews();
                            C7294t.this.f30678vf.m35922s().getTopFrameContainer().addView(view);
                            C7294t.this.f30665jq.m32555vf(true);
                            C10651h c10651h2 = c10651h;
                            if (c10651h2 instanceof C9476t) {
                                C7294t.this.f30641sh = ((C9476t) c10651h2).m45314jq();
                                C7294t.this.f30641sh.m29359vf((int) (C7294t.this.f30669mg.m38206vf() / 1000), C7294t.this.f30669mg.m38202i(), C7294t.this.f30669mg.m38198a(), C7294t.this.m30469w(false));
                                C7294t.this.mo30329yf();
                            }
                        }
                    });
                }

                @Override // com.byazt.p762xc.InterfaceC10656mj
                /* JADX INFO: renamed from: vf */
                public void mo30413vf(int i, String str) {
                    this.f30644vf = true;
                    C7294t.this.f30665jq.m32555vf(true);
                }
            });
            this.f30637oi.m53866vf(new InterfaceC10661y() { // from class: com.byazt.bvr.t.2
                @Override // com.byazt.p762xc.InterfaceC10661y
                /* JADX INFO: renamed from: a */
                public void mo30415a(View view, int i, InterfaceC8047t interfaceC8047t, int i2) {
                }

                @Override // com.byazt.p762xc.InterfaceC10661y
                /* JADX INFO: renamed from: vf */
                public void mo30416vf(View view, int i, InterfaceC8047t interfaceC8047t, int i2) {
                    if (i == 3) {
                        C7294t.this.m30458sh().mo30479g();
                    } else if (i == 5) {
                        C7294t.this.m30458sh().mo30491vf(!C7294t.this.f30666ju);
                    } else {
                        if (i != 6) {
                            return;
                        }
                        C7294t.this.m30458sh().mo30492w();
                    }
                }
            });
            this.f30637oi.m53864vf(new InterfaceC10303a() { // from class: com.byazt.bvr.t.3
                @Override // com.byazt.vaf.InterfaceC10303a
                /* JADX INFO: renamed from: vf */
                public void mo30417vf() {
                    C7294t.this.mo30411jr();
                }
            });
            this.f30637oi.m53867vf(C7086jr.m28094z(this.f30654a), C7086jr.m28086l(this.f30654a), this.f30664i, 0, C7086jr.m28085ju(this.f30654a));
        }
        mo30329yf();
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: y */
    public void mo30358y() {
        super.mo30358y();
        this.f30632gn.add(new C9262a(this.f30678vf, this.f30654a, this.f30667l, mo30319dd(), true));
        try {
            JSONArray jSONArray = new JSONArray(this.f30654a.m28501xc());
            for (int i = 0; i < jSONArray.length(); i++) {
                this.f30632gn.add(new C9262a(this.f30678vf, C9416vf.m44827vf(jSONArray.getJSONObject(i)), this.f30667l, mo30319dd(), false));
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        Iterator<C9262a> it = this.f30632gn.iterator();
        while (it.hasNext()) {
            it.next().m43709vf(this.f30666ju);
        }
        this.f30634m.set(C7086jr.m28083h(this.f30654a));
    }

    @Override // com.byazt.bvr.AbstractC7295vf, com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: t */
    public void mo30324t() {
        this.f30661g.m40137t(true);
        if (m30389gt() != null) {
            m30389gt().m40152t().m43771vf(this.f30632gn);
            m30389gt().m40150dt().m43757vf(new C9265t.vf() { // from class: com.byazt.bvr.t.4
                @Override // com.byazt.p557nz.C9265t.vf
                /* JADX INFO: renamed from: vf */
                public void mo30419vf() {
                    C7294t c7294t = C7294t.this;
                    c7294t.f30674qa = true;
                    c7294t.f30642xj = 0;
                    m30418vf((C9264i) C7294t.this.m30389gt().m40149a().m48444t(0));
                    C7294t.this.m30400vc();
                    C7294t.this.m30383da();
                    C7294t.this.f30678vf.m35867a(false, true);
                }

                @Override // com.byazt.p557nz.C9265t.vf
                /* JADX INFO: renamed from: vf */
                public void mo30421vf(boolean z, int i, boolean z2) {
                    int i2 = C7294t.this.f30631fj;
                    if (C7294t.this.f30629bp != null) {
                        C7294t.this.f30678vf.m35898jr().m32575vf(z, i2 + 1, C7294t.this.f30629bp.m43733n());
                    }
                    C7294t.this.f30631fj = i;
                    C7294t c7294t = C7294t.this;
                    c7294t.f30638po = Math.max(c7294t.f30638po, i + 1);
                    C7294t c7294t2 = C7294t.this;
                    c7294t2.f30642xj = i % c7294t2.f30632gn.size();
                    m30418vf((C9264i) C7294t.this.m30389gt().m40149a().m48444t(i));
                    C7294t.this.m30389gt().m40155w();
                    C7294t.this.f30635mp.set(true);
                    C7294t.this.f30634m.set(C7086jr.m28083h(C7294t.this.f30654a) && C7294t.this.f30642xj + 1 < C7294t.this.f30632gn.size());
                    C7294t.this.mo30329yf();
                    C7294t.this.m30383da();
                    C7294t c7294t3 = C7294t.this;
                    c7294t3.f30665jq.m32549vf(((C9262a) c7294t3.f30632gn.get(C7294t.this.f30642xj)).m43705vf());
                }

                @Override // com.byazt.p557nz.C9265t.vf
                /* JADX INFO: renamed from: vf */
                public void mo30420vf(boolean z, int i) {
                    C9264i c9264i = (C9264i) C7294t.this.m30389gt().m40149a().m48444t(i);
                    if (c9264i != null) {
                        c9264i.m43728a(false);
                    }
                }

                /* JADX INFO: renamed from: vf */
                private void m30418vf(C9264i c9264i) {
                    if (c9264i != null) {
                        C7294t.this.f30629bp = c9264i;
                        C7294t.this.f30629bp.m43728a(true);
                        C7294t.this.f30629bp.m43742vf(new vf() { // from class: com.byazt.bvr.t.4.1
                            @Override // com.byazt.bvr.C7294t.vf
                            /* JADX INFO: renamed from: vf */
                            public void mo30425vf() {
                                C7294t c7294t = C7294t.this;
                                c7294t.f30674qa = true;
                                c7294t.m30389gt().m40153vf(false);
                            }

                            @Override // com.byazt.bvr.C7294t.vf
                            /* JADX INFO: renamed from: a */
                            public void mo30422a() {
                                C7294t c7294t = C7294t.this;
                                c7294t.f30674qa = false;
                                c7294t.m30389gt().m40153vf(true);
                            }

                            @Override // com.byazt.bvr.C7294t.vf
                            /* JADX INFO: renamed from: vf */
                            public void mo30426vf(int i) {
                                C7294t.this.f30636n += i;
                                C7294t.this.f30639r += i;
                                C7294t.this.f30678vf.m35903l(i);
                            }

                            @Override // com.byazt.bvr.C7294t.vf
                            /* JADX INFO: renamed from: t */
                            public Map<String, Object> mo30424t() {
                                return C7294t.this.f30678vf.m35955y();
                            }

                            @Override // com.byazt.bvr.C7294t.vf
                            /* JADX INFO: renamed from: dt */
                            public void mo30423dt() {
                                if (C7294t.this.f30642xj + 1 >= C7294t.this.f30632gn.size() || !C7294t.this.f30630f.get()) {
                                    C7294t.this.f30678vf.m35950w(1);
                                } else if (C7294t.this.m30410hz()) {
                                    C7294t.this.m30409g(false);
                                }
                            }

                            @Override // com.byazt.bvr.C7294t.vf
                            /* JADX INFO: renamed from: vf */
                            public void mo30427vf(long j, long j2) {
                                C7294t.this.f30674qa = false;
                            }
                        });
                        C7294t.this.f30674qa = c9264i.m43734po();
                        C7294t.this.m30389gt().m40153vf(!c9264i.m43729ab());
                    } else {
                        C7294t.this.f30674qa = false;
                    }
                    C7294t.this.m30400vc();
                }
            });
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: pw */
    public void mo30349pw() {
        super.mo30349pw();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("visible", false);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        this.f30655c.m32507vf(jSONObject);
        if (!mo30317b()) {
            mo30338cp();
        }
        this.f30630f.set(false);
        this.f30665jq.m32554vf((String) null, (String) null, false);
        C7169vf c7169vf = this.f30641sh;
        if (c7169vf != null) {
            c7169vf.m29360vf(0, true, 0, 0, false, false, false);
            this.f30641sh.m29359vf((int) (this.f30669mg.m38206vf() / 1000), this.f30669mg.m38202i(), this.f30669mg.m38198a(), m30469w(false));
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: mp */
    public int mo30346mp() {
        return C7086jr.m28090t(this.f30654a) - this.f30639r;
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: mj */
    public int mo30345mj(boolean z) {
        if (z) {
            return mo30346mp();
        }
        return C7086jr.m28088mj(this.f30654a) - this.f30639r;
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: m */
    public int mo30344m() {
        return this.f30639r;
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: yf */
    public void mo30329yf() {
        m30397my();
        m30388gq();
        m30396mq();
    }

    /* JADX INFO: renamed from: gq */
    private void m30388gq() {
        C9264i c9264i = this.f30629bp;
        if (c9264i == null || !c9264i.m43734po()) {
            int iM43698dt = this.f30632gn.get(this.f30642xj).m43698dt();
            if (iM43698dt > 0) {
                this.f30636n += iM43698dt;
            }
            if (C7086jr.m28090t(this.f30654a) <= this.f30639r && !this.f30628ab.get()) {
                this.f30678vf.mo35880dt(0);
                this.f30678vf.m35902l();
                this.f30628ab.set(true);
            }
            int i = this.f30639r;
            if (i < this.f30636n) {
                this.f30639r = i + 1;
            }
        }
    }

    /* JADX INFO: renamed from: my */
    private void m30397my() {
        String str;
        boolean z;
        String str2;
        boolean z2 = Math.max(0, this.f30669mg.m38204t() - m30470ww()) == 0;
        int iM28080dt = C7086jr.m28080dt(this.f30654a);
        int iM28084i = C7086jr.m28084i(this.f30654a);
        int iM30469w = m30469w(false);
        if (C7086jr.m28093y(this.f30654a)) {
            if (iM30469w > 0) {
                str2 = iM30469w + "s";
            } else {
                str2 = "奖励已领取";
            }
            z = false;
            str = str2;
        } else {
            str = "领取成功";
            if (iM28080dt == 0) {
                if (iM30469w > 0) {
                    str = iM30469w + "s后可领取奖励";
                }
                z = true;
            } else {
                if (iM30469w > 0) {
                    str = iM30469w + "s";
                }
                z = false;
            }
        }
        m30434a(m30469w(true));
        this.f30665jq.m32556vf(z, str, (z2 && iM28084i == 1) ? "跳过" : null, z2 && iM28084i == 0, z2);
        C7169vf c7169vf = this.f30641sh;
        if (c7169vf != null) {
            c7169vf.m29359vf((int) (this.f30669mg.m38206vf() / 1000), this.f30669mg.m38202i(), this.f30669mg.m38198a(), m30469w(false));
        }
    }

    /* JADX INFO: renamed from: mq */
    private void m30396mq() {
        int i;
        String str;
        String string;
        String str2;
        if (C7086jr.m28093y(this.f30654a)) {
            int i2 = this.f30642xj;
            int iMin = i2 + 1;
            int size = this.f30632gn.size();
            boolean z = this.f30642xj + 1 >= this.f30632gn.size();
            boolean z2 = this.f30642xj == 0;
            int iM30412kn = m30412kn();
            boolean z3 = this.f30669mg.m38202i() - this.f30640s < C7086jr.m28087lg(this.f30654a);
            if (this.f30630f.get()) {
                if (!z3) {
                    iMin = Math.min(i2 + 2, size);
                }
                int i3 = iMin;
                String str3 = i3 + "/" + size;
                if (z3) {
                    StringBuilder sb = new StringBuilder();
                    if (z2) {
                        str2 = "可看" + size + "个视频,当前 ";
                    } else {
                        str2 = "正在播放 ";
                    }
                    sb.append(str2);
                    sb.append(str3);
                    string = sb.toString();
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    if (z) {
                        str = "";
                    } else {
                        str = iM30412kn + "秒后播放 ";
                    }
                    sb2.append(str);
                    sb2.append(str3);
                    string = sb2.toString();
                }
                this.f30665jq.m32554vf(string, this.f30634m.get() ? "取消" : null, this.f30634m.get());
                C7169vf c7169vf = this.f30641sh;
                if (c7169vf != null) {
                    c7169vf.m29360vf(iM30412kn, z, i3, size, true, z3, this.f30634m.get());
                }
            } else {
                this.f30665jq.m32554vf((String) null, (String) null, false);
                C7169vf c7169vf2 = this.f30641sh;
                if (c7169vf2 != null) {
                    i = iM30412kn;
                    c7169vf2.m29360vf(0, z, 0, 0, false, false, false);
                }
                if (i == 0 && !m30410hz()) {
                    m30409g(false);
                }
            }
            i = iM30412kn;
            if (i == 0) {
                m30409g(false);
            }
        }
        if (this.f30669mg.m38202i() <= C7086jr.m28082g(this.f30654a) || this.f30635mp.get() || m30389gt() == null) {
            return;
        }
        m30389gt().m40151i();
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: i */
    public void mo30342i(boolean z) {
        super.mo30342i(z);
        C9264i c9264i = this.f30629bp;
        if (c9264i != null) {
            c9264i.m43737t(z);
        }
        Iterator<C9262a> it = this.f30632gn.iterator();
        while (it.hasNext()) {
            it.next().m43709vf(z);
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: vf */
    public AbstractC10133a.vf mo30352vf(C7088k c7088k, final AbstractC10135fo abstractC10135fo) {
        this.f30678vf.m35884f();
        AbstractC10142vf c10141t = C7086jr.m28093y(c7088k) ? new C10141t(this.f30678vf, c7088k) : new C10137i(this.f30678vf, c7088k);
        c10141t.m49486vf(m30442f());
        return c10141t.mo49466a(new AbstractC10135fo() { // from class: com.byazt.bvr.t.5
            @Override // com.byazt.tpb.AbstractC10135fo
            /* JADX INFO: renamed from: vf */
            public void mo30361vf() {
                super.mo30361vf();
                AbstractC10135fo abstractC10135fo2 = abstractC10135fo;
                if (abstractC10135fo2 != null) {
                    abstractC10135fo2.mo30361vf();
                }
                C7294t.this.f30678vf.m35907m();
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
                C7294t.this.f30678vf.m35907m();
                C7294t.this.m30409g(true);
                C7294t.this.f30678vf.m35898jr().m32572vf("reward_retain_dialog_next", 0, "");
            }
        });
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: qa */
    public void mo30350qa() {
        super.mo30350qa();
        List<C9262a> list = this.f30632gn;
        if (list != null) {
            Iterator<C9262a> it = list.iterator();
            while (it.hasNext()) {
                it.next().m43711y();
            }
        }
        if (m30389gt() != null) {
            m30389gt().m40152t().m43763dt();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vc */
    public void m30400vc() {
        C8196w c8196wMo43699fo;
        C9264i c9264i = this.f30629bp;
        C7088k c7088kM43705vf = null;
        InterfaceC8551t interfaceC8551tM43730fj = c9264i != null ? c9264i.m43730fj() : null;
        C9262a c9262a = this.f30632gn.get(this.f30642xj);
        if (c9262a != null) {
            c7088kM43705vf = c9262a.m43705vf();
            c8196wMo43699fo = c9262a.mo43699fo();
        } else {
            c8196wMo43699fo = null;
        }
        this.f30677tn.m32658vf(c7088kM43705vf, interfaceC8551tM43730fj, c8196wMo43699fo);
        this.f30677tn.m32618a(this.f30678vf.m35955y());
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: n */
    public int mo30347n() {
        return m30380a(this.f30654a);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: vf */
    public void mo30354vf(Map<String, Object> map) {
        super.mo30354vf(map);
        map.put("group_pos", Integer.valueOf(this.f30631fj + 1));
        C9264i c9264i = this.f30629bp;
        if (c9264i != null) {
            map.put("duration", Long.valueOf(c9264i.m43733n()));
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: vf */
    public void mo30355vf(JSONObject jSONObject) {
        super.mo30355vf(jSONObject);
        try {
            jSONObject.put("group_pos", this.f30642xj + 1);
            jSONObject.put("duration", this.f30629bp.m43733n());
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: vf */
    public void mo30353vf(View view) {
        super.mo30353vf(view);
        this.f30629bp.m43741vf(view);
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: cp */
    public void mo30338cp() {
        try {
            C9264i c9264i = (C9264i) m30389gt().m40149a().m48444t(this.f30631fj);
            if (c9264i != null) {
                c9264i.m43738td();
            }
        } catch (Exception e) {
            C8826qa.m41126t("cubic pause exception:" + e.getMessage());
        }
    }

    @Override // com.byazt.bvr.AbstractC7295vf
    /* JADX INFO: renamed from: jr */
    public void mo30411jr() {
        this.f30630f.set(false);
        this.f30633k.set(false);
        mo30329yf();
    }

    /* JADX INFO: renamed from: kn */
    public int m30412kn() {
        return Math.max(0, ((((int) Math.min(Math.round(C7104ox.m28720mj(this.f30632gn.get(this.f30642xj).m43705vf())), C7086jr.m28078a(r0))) + (m30410hz() ? 1 : 0)) + this.f30640s) - this.f30669mg.m38202i());
    }

    /* JADX INFO: renamed from: hz */
    public boolean m30410hz() {
        C7088k c7088kM43705vf = this.f30632gn.get(this.f30642xj).m43705vf();
        return Math.round(C7104ox.m28720mj(c7088kM43705vf)) <= ((long) C7086jr.m28078a(c7088kM43705vf));
    }

    /* JADX INFO: renamed from: g */
    public void m30409g(boolean z) {
        if (!this.f30655c.m32513xj() && this.f30642xj + 1 < this.f30632gn.size()) {
            this.f30640s = this.f30669mg.m38202i();
            if ((z || this.f30633k.get() || C7086jr.m28092w(this.f30654a)) && m30389gt() != null) {
                m30389gt().m40149a().m48408a(this.f30631fj + 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: da */
    public void m30383da() {
        if (this.f30642xj < this.f30632gn.size() - 1) {
            this.f30632gn.get(this.f30642xj + 1).m43702l();
            this.f30632gn.get(this.f30642xj + 1).m43706vf(this.f30664i, this.f30679w);
        }
    }

    @Override // com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: dh */
    public boolean mo30321dh() {
        if (C7086jr.m28089qa(this.f30654a)) {
            return this.f30674qa;
        }
        return false;
    }

    @Override // com.byazt.bvr.AbstractC7295vf, com.byazt.bvr.AbstractC7287a
    /* JADX INFO: renamed from: b */
    public boolean mo30317b() {
        return C7086jr.m28093y(this.f30654a);
    }
}
