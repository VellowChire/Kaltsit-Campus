package com.byazt.p487kp;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.lra.C8857vf;
import com.byazt.oqi.FullRewardExpressView;
import com.byazt.p271az.C7088k;
import com.byazt.p278bf.C7178y;
import com.byazt.p364fe.C7762a;
import com.byazt.p370fm.AbstractC7841vf;
import com.byazt.p370fm.C7828i;
import com.byazt.p370fm.C7842w;
import com.byazt.p370fm.InterfaceC7845z;
import com.byazt.p370fm.NativeExpressView;
import com.byazt.p386gf.C7966vf;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p435ih.C8324t;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p468js.C8567dt;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p521mh.InterfaceC8942vf;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.EmptyView;
import com.byazt.p658so.C9957vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p759wz.AbstractC10633vf;
import com.byazt.p762xc.C10651h;
import com.byazt.yej.InterfaceC10903vf;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kp.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 375, 73})
public class C8677i {

    /* JADX INFO: renamed from: g */
    public FullRewardExpressView f38384g;

    /* JADX INFO: renamed from: i */
    public final TTBaseVideoActivity f38385i;

    /* JADX INFO: renamed from: mj */
    public String f38386mj;

    /* JADX INFO: renamed from: vf */
    public InterfaceC8941t f38388vf;

    /* JADX INFO: renamed from: w */
    public C7088k f38389w;

    /* JADX INFO: renamed from: y */
    public ViewGroup f38390y;

    /* JADX INFO: renamed from: a */
    public boolean f38382a = false;

    /* JADX INFO: renamed from: t */
    public boolean f38387t = false;

    /* JADX INFO: renamed from: dt */
    public boolean f38383dt = false;

    public C8677i(TTBaseVideoActivity tTBaseVideoActivity) {
        this.f38385i = tTBaseVideoActivity;
    }

    /* JADX INFO: renamed from: vf */
    public void m40184vf(C7088k c7088k, C7762a c7762a, String str, boolean z, String str2) {
        if (this.f38383dt) {
            return;
        }
        this.f38383dt = true;
        this.f38389w = c7088k;
        this.f38386mj = str;
        this.f38384g = new FullRewardExpressView(this.f38385i, c7088k, c7762a, str, z, str2);
        FrameLayout expressFrameContainer = this.f38385i.m35922s().getExpressFrameContainer();
        this.f38390y = expressFrameContainer;
        expressFrameContainer.addView(this.f38384g, new FrameLayout.LayoutParams(-2, -1));
        this.f38384g.setEasyPlayableContainer(this.f38385i.m35922s().getEasyPlayableContainer());
    }

    /* JADX INFO: renamed from: vf */
    public void m40191vf(CharSequence charSequence, int i, int i2, boolean z) {
        if (this.f38384g == null || !m40194w()) {
            return;
        }
        this.f38384g.mo34448vf(charSequence, i, i2, z);
    }

    /* JADX INFO: renamed from: vf */
    public FrameLayout m40183vf() {
        FullRewardExpressView fullRewardExpressView = this.f38384g;
        if (fullRewardExpressView != null) {
            return fullRewardExpressView.getVideoFrameLayout();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m40170a() {
        return this.f38382a;
    }

    /* JADX INFO: renamed from: vf */
    public void m40193vf(boolean z) {
        this.f38382a = z;
    }

    /* JADX INFO: renamed from: t */
    public boolean m40182t() {
        return this.f38387t;
    }

    /* JADX INFO: renamed from: a */
    public void m40169a(boolean z) {
        this.f38387t = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m40186vf(C7842w c7842w, C7828i c7828i) {
        C7088k c7088k;
        if (this.f38384g == null || (c7088k = this.f38389w) == null) {
            return;
        }
        InterfaceC8941t interfaceC8941tM40166vf = m40166vf(c7088k);
        this.f38388vf = interfaceC8941tM40166vf;
        if (interfaceC8941tM40166vf instanceof AbstractC10633vf) {
            ((AbstractC10633vf) interfaceC8941tM40166vf).m51827y().m39928vf(new InterfaceC10903vf() { // from class: com.byazt.kp.i.1
                @Override // com.byazt.yej.InterfaceC10903vf
                /* JADX INFO: renamed from: t */
                public void mo29638t() {
                }

                @Override // com.byazt.yej.InterfaceC10903vf
                /* JADX INFO: renamed from: vf */
                public void mo29639vf() {
                    C8677i.this.f38385i.m35881dt(true);
                }

                @Override // com.byazt.yej.InterfaceC10903vf
                /* JADX INFO: renamed from: a */
                public void mo29637a() {
                    C8677i.this.f38385i.m35881dt(false);
                }
            });
        }
        InterfaceC8941t interfaceC8941t = this.f38388vf;
        if (interfaceC8941t != null) {
            interfaceC8941t.mo41805a();
            if (this.f38384g.getContext() != null && (this.f38384g.getContext() instanceof Activity)) {
                this.f38388vf.mo41816vf((Activity) this.f38384g.getContext(), false);
            }
        }
        C8567dt.m39479vf(this.f38389w);
        EmptyView emptyViewM40167vf = m40167vf((ViewGroup) this.f38384g);
        if (emptyViewM40167vf == null) {
            C7088k c7088k2 = this.f38389w;
            EmptyView emptyView = new EmptyView(this.f38385i, this.f38384g, c7088k2 != null ? c7088k2.m28481vz() : 1000);
            emptyView.m44346vf(this.f38389w, this.f38386mj);
            this.f38384g.addView(emptyView);
            emptyViewM40167vf = emptyView;
        }
        emptyViewM40167vf.setNeedCheckingShow(false);
        emptyViewM40167vf.setCallback(new EmptyView.InterfaceC9386vf() { // from class: com.byazt.kp.i.2
            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: vf */
            public void mo29629vf(View view, Map<String, Object> map) {
            }

            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: vf */
            public void mo29630vf(boolean z) {
                InterfaceC8941t interfaceC8941t2 = C8677i.this.f38388vf;
                if (interfaceC8941t2 == null || !z) {
                    return;
                }
                interfaceC8941t2.mo41805a();
            }

            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: vf */
            public void mo29628vf() {
                InterfaceC8941t interfaceC8941t2 = C8677i.this.f38388vf;
                if (interfaceC8941t2 != null) {
                    interfaceC8941t2.mo41813vf();
                }
            }

            @Override // com.byazt.p575oy.EmptyView.InterfaceC9386vf
            /* JADX INFO: renamed from: a */
            public void mo29627a() {
                InterfaceC8941t interfaceC8941t2 = C8677i.this.f38388vf;
                if (interfaceC8941t2 != null) {
                    interfaceC8941t2.mo41811t();
                }
            }
        });
        c7842w.m48341vf(this.f38384g);
        ((C9957vf) c7842w.m48344vf(C9957vf.class)).m48087vf(this.f38388vf);
        this.f38384g.setClickListener(c7842w);
        c7828i.m48341vf(this.f38384g);
        ((C9957vf) c7828i.m48344vf(C9957vf.class)).m48087vf(this.f38388vf);
        this.f38384g.setClickCreativeListener(c7828i);
        emptyViewM40167vf.setNeedCheckingShow(false);
        m40168vf(this.f38388vf, this.f38384g);
    }

    /* JADX INFO: renamed from: vf */
    private void m40168vf(InterfaceC8941t interfaceC8941t, NativeExpressView nativeExpressView) {
        final String strMo28171dt;
        if (interfaceC8941t == null || nativeExpressView == null) {
            return;
        }
        C7088k c7088k = this.f38389w;
        if (c7088k == null) {
            strMo28171dt = "";
        } else {
            strMo28171dt = c7088k.mo28171dt();
        }
        interfaceC8941t.mo41819vf(new InterfaceC8942vf() { // from class: com.byazt.kp.i.3
            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29633vf() {
                C8677i.this.f38385i.m35943vf("点击开始下载");
                C8857vf.m41245vf(strMo28171dt);
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29634vf(long j, long j2, String str, String str2) {
                if (j > 0) {
                    C8677i.this.f38385i.m35943vf("已下载" + ((int) ((100 * j2) / j)) + "%");
                }
                C8857vf.m41246vf(strMo28171dt, j, j2);
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: a */
            public void mo29631a(long j, long j2, String str, String str2) {
                C8677i.this.f38385i.m35943vf("下载暂停");
                C8857vf.m41242a(strMo28171dt, j, j2);
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: t */
            public void mo29632t(long j, long j2, String str, String str2) {
                C8677i.this.f38385i.m35943vf("下载失败");
                C8857vf.m41244t(strMo28171dt, j, j2);
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29635vf(long j, String str, String str2) {
                C8677i.this.f38385i.m35943vf("点击安装");
                C8857vf.m41241a(strMo28171dt);
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29636vf(String str, String str2) {
                C8677i.this.f38385i.m35943vf("点击打开");
                C8857vf.m41243t(strMo28171dt);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private InterfaceC8941t m40166vf(C7088k c7088k) {
        if (c7088k.mo28209g() == 4) {
            return C7178y.m29416vf(this.f38385i, c7088k, this.f38386mj);
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private EmptyView m40167vf(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof EmptyView) {
                return (EmptyView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m40187vf(InterfaceC7845z interfaceC7845z) {
        FullRewardExpressView fullRewardExpressView = this.f38384g;
        if (fullRewardExpressView == null) {
            return;
        }
        fullRewardExpressView.setExpressVideoListenerProxy(interfaceC7845z);
    }

    /* JADX INFO: renamed from: vf */
    public void m40185vf(AbstractC7841vf abstractC7841vf) {
        FullRewardExpressView fullRewardExpressView = this.f38384g;
        if (fullRewardExpressView == null) {
            return;
        }
        fullRewardExpressView.setExpressInteractionListener(abstractC7841vf);
    }

    /* JADX INFO: renamed from: dt */
    public void m40171dt() {
        FullRewardExpressView fullRewardExpressView = this.f38384g;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.mo34384l();
        }
    }

    /* JADX INFO: renamed from: i */
    public void m40176i() {
        FullRewardExpressView fullRewardExpressView = this.f38384g;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.m34434cz();
        }
    }

    /* JADX INFO: renamed from: w */
    public boolean m40194w() {
        FullRewardExpressView fullRewardExpressView = this.f38384g;
        return (fullRewardExpressView == null || fullRewardExpressView.m34438ot()) ? false : true;
    }

    /* JADX INFO: renamed from: mj */
    public void m40180mj() {
        FullRewardExpressView fullRewardExpressView = this.f38384g;
        if (fullRewardExpressView == null) {
            return;
        }
        fullRewardExpressView.m34436lg();
    }

    /* JADX INFO: renamed from: y */
    public void m40195y() {
        FullRewardExpressView fullRewardExpressView = this.f38384g;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.m34439qa();
            this.f38384g.m34434cz();
        }
    }

    /* JADX INFO: renamed from: g */
    public int m40174g() {
        FullRewardExpressView fullRewardExpressView = this.f38384g;
        if (fullRewardExpressView != null) {
            return fullRewardExpressView.getDynamicShowType();
        }
        return 0;
    }

    /* JADX INFO: renamed from: fo */
    public byte m40173fo() {
        FullRewardExpressView fullRewardExpressView = this.f38384g;
        if (fullRewardExpressView != null) {
            return fullRewardExpressView.getShowDLFactorsEventParams();
        }
        return (byte) -1;
    }

    /* JADX INFO: renamed from: vf */
    public void m40190vf(InterfaceC8551t interfaceC8551t) {
        FullRewardExpressView fullRewardExpressView = this.f38384g;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.setVideoController(interfaceC8551t);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m40181t(boolean z) {
        ViewGroup viewGroup = this.f38390y;
        if (viewGroup != null) {
            viewGroup.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m40192vf(String str, JSONObject jSONObject) {
        C9397gn jsObject;
        FullRewardExpressView fullRewardExpressView = this.f38384g;
        if (fullRewardExpressView == null || (jsObject = fullRewardExpressView.getJsObject()) == null || this.f38385i.isFinishing()) {
            return;
        }
        jsObject.mo41240a(str, jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public void m40188vf(C7966vf.vf vfVar) {
        InterfaceC8941t interfaceC8941t = this.f38388vf;
        if (interfaceC8941t != null) {
            interfaceC8941t.mo41818vf(vfVar);
        }
    }

    /* JADX INFO: renamed from: z */
    public boolean m40196z() {
        FullRewardExpressView fullRewardExpressView = this.f38384g;
        if (fullRewardExpressView == null) {
            return true;
        }
        return fullRewardExpressView.m44208ju();
    }

    /* JADX INFO: renamed from: l */
    public C10651h m40178l() {
        FullRewardExpressView fullRewardExpressView = this.f38384g;
        if (fullRewardExpressView == null) {
            return null;
        }
        return fullRewardExpressView.getRenderResult();
    }

    /* JADX INFO: renamed from: ju */
    public FullRewardExpressView m40177ju() {
        return this.f38384g;
    }

    /* JADX INFO: renamed from: vf */
    public void m40189vf(C8324t c8324t) {
        if (this.f38384g != null) {
            this.f38384g.m44209vf((int) (c8324t.m38206vf() / 1000), c8324t.m38202i(), c8324t.m38198a(), c8324t.m38200dt());
        }
    }

    /* JADX INFO: renamed from: h */
    public void m40175h() {
        FullRewardExpressView fullRewardExpressView = this.f38384g;
        if (fullRewardExpressView != null && fullRewardExpressView.getJsObject() != null) {
            this.f38384g.getJsObject().m44559mj(true);
        }
        m40192vf("isVerifyReward", (JSONObject) null);
    }

    /* JADX INFO: renamed from: lg */
    public void m40179lg() {
        FullRewardExpressView fullRewardExpressView = this.f38384g;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.m34435jq();
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m40172dt(boolean z) {
        FullRewardExpressView fullRewardExpressView = this.f38384g;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.m34440t(z);
        }
    }
}
