package com.byazt.p557nz;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.fal.AbstractC7748vf;
import com.byazt.kmn.C8661a;
import com.byazt.lra.C8857vf;
import com.byazt.oqi.FullRewardExpressView;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7086jr;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p278bf.C7178y;
import com.byazt.p309cr.C7415t;
import com.byazt.p364fe.C7762a;
import com.byazt.p370fm.AbstractC7841vf;
import com.byazt.p370fm.C7828i;
import com.byazt.p370fm.C7842w;
import com.byazt.p370fm.C7843ww;
import com.byazt.p370fm.NativeExpressView;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p419hr.C8153t;
import com.byazt.p419hr.C8154vf;
import com.byazt.p427hz.C8196w;
import com.byazt.p443ip.C8391vf;
import com.byazt.p468js.C8567dt;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p521mh.InterfaceC8942vf;
import com.byazt.p611qp.InterfaceC9635fo;
import com.byazt.p611qp.InterfaceC9639ju;
import com.byazt.p658so.C9957vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p698uh.C10214a;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11147xj;
import com.byazt.p817zn.C11149yz;
import com.byazt.sto.C10012vf;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.nz.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_ATLAS_ENC_UNKNOWN_ERROR, 63})
public class C9262a {

    /* JADX INFO: renamed from: a */
    public final C7088k f41089a;

    /* JADX INFO: renamed from: cz */
    public FullRewardExpressView f41090cz;

    /* JADX INFO: renamed from: dt */
    public boolean f41091dt;

    /* JADX INFO: renamed from: fo */
    public InterfaceC8941t f41092fo;

    /* JADX INFO: renamed from: g */
    public C10012vf f41093g;

    /* JADX INFO: renamed from: h */
    public final AtomicBoolean f41094h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i */
    public boolean f41095i = false;

    /* JADX INFO: renamed from: ju */
    public long f41096ju;

    /* JADX INFO: renamed from: l */
    public boolean f41097l;

    /* JADX INFO: renamed from: lg */
    public final boolean f41098lg;

    /* JADX INFO: renamed from: mj */
    public C7842w f41099mj;

    /* JADX INFO: renamed from: qa */
    public boolean f41100qa;

    /* JADX INFO: renamed from: t */
    public final String f41101t;

    /* JADX INFO: renamed from: vf */
    public final TTBaseVideoActivity f41102vf;

    /* JADX INFO: renamed from: w */
    public int f41103w;

    /* JADX INFO: renamed from: y */
    public C7828i f41104y;

    /* JADX INFO: renamed from: z */
    public ViewGroup f41105z;

    public C9262a(final TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k, String str, boolean z, boolean z2) {
        this.f41092fo = null;
        this.f41102vf = tTBaseVideoActivity;
        this.f41089a = c7088k;
        this.f41101t = str;
        this.f41098lg = z;
        this.f41100qa = z2;
        C7842w c7842w = new C7842w(tTBaseVideoActivity, c7088k, str, C11136po.m54487dt(str)) { // from class: com.byazt.nz.a.1
            @Override // com.byazt.p370fm.C7842w, com.byazt.sto.C10008a, com.byazt.sto.AbstractViewOnClickListenerC10009dt
            /* JADX INFO: renamed from: vf */
            public void mo30494vf(View view, C7076fo c7076fo) {
                super.mo30494vf(view, c7076fo);
                tTBaseVideoActivity.mo31124vf(2);
            }
        };
        this.f41099mj = c7842w;
        ((C8154vf) c7842w.m48344vf(C8154vf.class)).m36853vf(tTBaseVideoActivity.m35933vf(c7088k));
        C7828i c7828i = new C7828i(tTBaseVideoActivity, c7088k, str, C11136po.m54487dt(str)) { // from class: com.byazt.nz.a.2
            @Override // com.byazt.p370fm.C7828i, com.byazt.sto.C10008a, com.byazt.sto.AbstractViewOnClickListenerC10009dt
            /* JADX INFO: renamed from: vf */
            public void mo30494vf(View view, C7076fo c7076fo) {
                super.mo30494vf(view, c7076fo);
                C10214a c10214a = (C10214a) this.f45088y.m49867vf(C10214a.class);
                if (c10214a == null || !c10214a.m49861a(view)) {
                    return;
                }
                tTBaseVideoActivity.mo31124vf(2);
            }
        };
        this.f41104y = c7828i;
        ((C8154vf) c7828i.m48344vf(C8154vf.class)).m36853vf(tTBaseVideoActivity.m35933vf(c7088k));
        C10012vf c10012vf = new C10012vf(tTBaseVideoActivity, c7088k, str, 7);
        this.f41093g = c10012vf;
        tTBaseVideoActivity.m35942vf((C8153t) c10012vf.m48344vf(C8153t.class));
        ((C8154vf) this.f41093g.m48344vf(C8154vf.class)).m36853vf(tTBaseVideoActivity.m35933vf(c7088k));
        if (c7088k.mo28209g() == 4) {
            this.f41092fo = C7178y.m29416vf(tTBaseVideoActivity, c7088k, str);
            final String strMo28171dt = m43705vf().mo28171dt();
            this.f41092fo.mo41819vf(new InterfaceC8942vf() { // from class: com.byazt.nz.a.3
                @Override // com.byazt.p521mh.InterfaceC8942vf
                /* JADX INFO: renamed from: vf */
                public void mo29633vf() {
                    C8857vf.m41245vf(strMo28171dt);
                }

                @Override // com.byazt.p521mh.InterfaceC8942vf
                /* JADX INFO: renamed from: vf */
                public void mo29634vf(long j, long j2, String str2, String str3) {
                    C8857vf.m41246vf(strMo28171dt, j, j2);
                }

                @Override // com.byazt.p521mh.InterfaceC8942vf
                /* JADX INFO: renamed from: a */
                public void mo29631a(long j, long j2, String str2, String str3) {
                    C8857vf.m41242a(strMo28171dt, j, j2);
                }

                @Override // com.byazt.p521mh.InterfaceC8942vf
                /* JADX INFO: renamed from: t */
                public void mo29632t(long j, long j2, String str2, String str3) {
                    C8857vf.m41244t(strMo28171dt, j, j2);
                }

                @Override // com.byazt.p521mh.InterfaceC8942vf
                /* JADX INFO: renamed from: vf */
                public void mo29635vf(long j, String str2, String str3) {
                    C8857vf.m41241a(strMo28171dt);
                }

                @Override // com.byazt.p521mh.InterfaceC8942vf
                /* JADX INFO: renamed from: vf */
                public void mo29636vf(String str2, String str3) {
                    C8857vf.m41243t(strMo28171dt);
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public C7088k m43705vf() {
        return this.f41089a;
    }

    /* JADX INFO: renamed from: a */
    public String m43696a() {
        return this.f41101t;
    }

    /* JADX INFO: renamed from: t */
    public C10012vf m43704t() {
        return this.f41093g;
    }

    /* JADX INFO: renamed from: dt */
    public int m43698dt() {
        if (!C7086jr.m28081fo(this.f41089a)) {
            return 1;
        }
        if (this.f41097l) {
            int iM28078a = C7086jr.m28078a(this.f41089a) - this.f41103w;
            this.f41103w = C7086jr.m28078a(this.f41089a);
            return iM28078a;
        }
        if (this.f41103w >= C7086jr.m28078a(this.f41089a)) {
            return 0;
        }
        this.f41103w++;
        return 1;
    }

    /* JADX INFO: renamed from: vf */
    public void m43707vf(ViewGroup viewGroup, ViewGroup viewGroup2, FullRewardExpressView fullRewardExpressView) {
        this.f41105z = viewGroup2;
        if (viewGroup == null || fullRewardExpressView == null || m43705vf() == null) {
            return;
        }
        InterfaceC8941t interfaceC8941t = this.f41092fo;
        if (interfaceC8941t != null) {
            interfaceC8941t.mo41805a();
            if (fullRewardExpressView.getContext() != null && (fullRewardExpressView.getContext() instanceof Activity)) {
                this.f41092fo.mo41816vf((Activity) fullRewardExpressView.getContext(), false);
            }
        }
        this.f41099mj.m48341vf(fullRewardExpressView);
        ((C9957vf) this.f41099mj.m48344vf(C9957vf.class)).m48087vf(this.f41092fo);
        fullRewardExpressView.setClickListener(this.f41099mj);
        this.f41104y.m48341vf(fullRewardExpressView);
        ((C9957vf) this.f41104y.m48344vf(C9957vf.class)).m48087vf(this.f41092fo);
        fullRewardExpressView.setClickCreativeListener(this.f41104y);
        this.f41093g.m48341vf(viewGroup);
        ((C9957vf) this.f41093g.m48344vf(C9957vf.class)).m48087vf(this.f41092fo);
        ImageView imageView = new ImageView(this.f41102vf);
        C8661a.m40082vf(this.f41089a.m28346pv().get(0)).mo35633to(imageView);
        this.f41105z.addView(imageView);
    }

    /* JADX INFO: renamed from: i */
    public AbstractC7748vf.vf m43701i() {
        return new AbstractC7748vf.vf() { // from class: com.byazt.nz.a.4
            @Override // com.byazt.fal.AbstractC7748vf.vf
            /* JADX INFO: renamed from: t */
            public void mo34050t() {
            }

            @Override // com.byazt.fal.AbstractC7748vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo34051vf() {
                C9262a.this.f41097l = true;
            }

            @Override // com.byazt.fal.AbstractC7748vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo34052vf(int i, String str) {
                C9262a.this.m43703mj();
            }

            @Override // com.byazt.fal.AbstractC7748vf.vf
            /* JADX INFO: renamed from: a */
            public void mo34049a() {
                C9262a.this.m43703mj();
            }

            @Override // com.byazt.fal.AbstractC7748vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo34053vf(long j, long j2) {
                C11112ab.m54270vf((View) C9262a.this.f41105z, 8);
                C9262a.this.f41096ju = j;
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public void m43709vf(boolean z) {
        this.f41091dt = z;
    }

    /* JADX INFO: renamed from: w */
    public boolean m43710w() {
        return this.f41091dt;
    }

    /* JADX INFO: renamed from: mj */
    public void m43703mj() {
        C11112ab.m54270vf((View) this.f41105z, 0);
        this.f41102vf.m35899ju();
    }

    /* JADX INFO: renamed from: y */
    public void m43711y() {
        InterfaceC8941t interfaceC8941t = this.f41092fo;
        if (interfaceC8941t != null) {
            interfaceC8941t.mo41811t();
        }
        FullRewardExpressView fullRewardExpressView = this.f41090cz;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.mo34384l();
        }
        C7088k c7088k = this.f41089a;
        C11147xj.m54689a(c7088k != null ? c7088k.m28315n() : 0);
    }

    /* JADX INFO: renamed from: vf */
    public void mo43708vf(NativeExpressView nativeExpressView) {
        if (this.f41094h.getAndSet(true)) {
            return;
        }
        Map<String, Object> mapM35933vf = this.f41102vf.m35933vf(this.f41089a);
        C7843ww.m34633vf(mapM35933vf, this.f41089a, nativeExpressView);
        C8567dt.m39500vf(this.f41089a, this.f41101t, mapM35933vf, this.f41102vf.m35872bp());
        C8391vf.m38418vf().m38421dt();
        C7088k c7088k = this.f41089a;
        C11147xj.m54692vf(c7088k != null ? c7088k.m28315n() : 0);
    }

    /* JADX INFO: renamed from: g */
    public void m43700g() {
        if (this.f41098lg) {
            this.f41102vf.m35941vf(this.f41089a, this.f41093g);
        }
    }

    /* JADX INFO: renamed from: fo */
    public C8196w mo43699fo() {
        C8196w c8196wM28724vf = C7104ox.m28724vf(1, this.f41089a);
        c8196wM28724vf.setCid(this.f41089a.mo28171dt());
        c8196wM28724vf.setWidth(100);
        c8196wM28724vf.setHeight(100);
        c8196wM28724vf.setLogExtra(this.f41089a.mo28488w_());
        c8196wM28724vf.setQuiet(this.f41091dt);
        return c8196wM28724vf;
    }

    /* JADX INFO: renamed from: z */
    public long m43712z() {
        return this.f41096ju;
    }

    /* JADX INFO: renamed from: a */
    public void m43697a(boolean z) {
        this.f41089a.m28355qa(z);
    }

    /* JADX INFO: renamed from: l */
    public void m43702l() {
        if (this.f41100qa) {
            return;
        }
        this.f41100qa = true;
        C7088k c7088k = this.f41089a;
        C7762a c7762aM54699vf = C11149yz.m54699vf(7, c7088k == null ? null : c7088k.m28184el());
        if (C7104ox.m28719lg(this.f41089a) != null) {
            C8196w c8196wM28724vf = C7104ox.m28724vf(1, this.f41089a);
            c8196wM28724vf.putExtra("material_meta", this.f41089a);
            c8196wM28724vf.putExtra("ad_slot", Integer.valueOf(c7762aM54699vf != null ? c7762aM54699vf.mo28807c() : 0));
            C7415t.m31222vf(c8196wM28724vf, new InterfaceC9635fo.vf() { // from class: com.byazt.nz.a.5
                @Override // com.byazt.p611qp.InterfaceC9635fo.vf
                public void cancel(InterfaceC9639ju interfaceC9639ju, int i) {
                }

                @Override // com.byazt.p611qp.InterfaceC9635fo.vf
                public void onVideoPreloadSuccess(InterfaceC9639ju interfaceC9639ju, int i) {
                    interfaceC9639ju.getUrl();
                    interfaceC9639ju.getPreloadSize();
                }

                @Override // com.byazt.p611qp.InterfaceC9635fo.vf
                public void onVideoPreloadFail(InterfaceC9639ju interfaceC9639ju, int i, String str) {
                    interfaceC9639ju.getUrl();
                    interfaceC9639ju.getPreloadSize();
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m43706vf(float f, float f2) {
        FullRewardExpressView fullRewardExpressView = new FullRewardExpressView(this.f41102vf, m43705vf(), C11149yz.m54700vf(7, String.valueOf(C11136po.m54514l(m43705vf())), f, f2, m43705vf()), m43696a(), false, null);
        this.f41090cz = fullRewardExpressView;
        fullRewardExpressView.getAdShowTime().m39586vf(true);
        this.f41090cz.setExpressInteractionListener(new AbstractC7841vf() { // from class: com.byazt.nz.a.6
            @Override // com.byazt.p370fm.AbstractC7841vf
            /* JADX INFO: renamed from: vf */
            public void mo30496vf(View view, float f3, float f4) {
                C9262a.this.f41095i = true;
            }
        });
        this.f41090cz.m34439qa();
    }

    /* JADX INFO: renamed from: a */
    public FullRewardExpressView m43695a(float f, float f2) {
        if (this.f41090cz == null) {
            m43706vf(f, f2);
        }
        return this.f41090cz;
    }
}
