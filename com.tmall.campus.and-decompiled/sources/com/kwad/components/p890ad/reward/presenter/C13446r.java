package com.kwad.components.p890ad.reward.presenter;

import androidx.annotation.Nullable;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.components.core.playable.C13907a;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.webview.jshandler.C14052as;
import com.kwad.components.core.webview.tachikoma.p1046e.C14166c;
import com.kwad.components.core.webview.tachikoma.p1047f.AbstractC14174g;
import com.kwad.components.p890ad.reward.C13254a;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13279g;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13282j;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13286n;
import com.kwad.components.p890ad.reward.p953m.C13342e;
import com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C13446r extends C13385b implements InterfaceC13279g, InterfaceC13282j, C14052as.b {

    /* JADX INFO: renamed from: kn */
    private AbstractC14174g f57568kn;

    /* JADX INFO: renamed from: wW */
    private float f57569wW;

    /* JADX INFO: renamed from: xl */
    private boolean f57570xl;

    /* JADX INFO: renamed from: xm */
    @Nullable
    private a f57571xm;

    /* JADX INFO: renamed from: xn */
    @Nullable
    private C13445q f57572xn;

    /* JADX INFO: renamed from: xo */
    @Nullable
    private ViewOnClickListenerC13423o f57573xo;

    /* JADX INFO: renamed from: xp */
    private C13424p f57574xp;

    /* JADX INFO: renamed from: xq */
    private int f57575xq;

    /* JADX INFO: renamed from: xr */
    private boolean f57576xr;

    /* JADX INFO: renamed from: xs */
    private boolean f57577xs;

    /* JADX INFO: renamed from: xt */
    private boolean f57578xt;

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13282j
    /* JADX INFO: renamed from: dr */
    public final void mo60061dr() {
    }

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
    public final int getPriority() {
        return 0;
    }

    public C13446r(AdTemplate adTemplate, boolean z, boolean z2) {
        this.f57575xq = 0;
        this.f57576xr = false;
        this.f57577xs = z;
        this.f57578xt = z2;
        if (C15132a.m68861bQ(C15136e.m69168eO(adTemplate))) {
            C13424p c13424p = new C13424p();
            this.f57574xp = c13424p;
            m70401a(c13424p);
        }
    }

    public C13446r(AdTemplate adTemplate) {
        this(adTemplate, true, true);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.f57143uj.mAdTemplate);
        if (C15132a.m68861bQ(adInfoM69168eO)) {
            if (!this.f57143uj.f56620sP) {
                C15599by.runOnUiThreadDelay(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.presenter.r.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        C13446r.this.m62086jb();
                    }
                }, 100L);
            } else {
                C14166c.m65255zG().m65256a(m62085dn());
            }
        } else if (!C15132a.m68865bU(adInfoM69168eO)) {
            C13823a.m64115vL().m64128be(this.f57143uj.mAdTemplate);
        }
        this.f57143uj.m61068b(this);
        C13907a c13907a = this.f57143uj.f56605sA;
        if (c13907a != null) {
            c13907a.m64505a(this);
        }
        boolean zM60902hS = C13256b.m60902hS();
        this.f57569wW = C13256b.m60901hR();
        if (zM60902hS) {
            a aVar = new a(this, (byte) 0);
            this.f57571xm = aVar;
            C13342e c13342e = this.f57143uj.f56633sz;
            if (c13342e != null) {
                c13342e.m61281a(aVar);
            }
        }
        C13254a.m60886gs().m60888a(this);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        C13342e c13342e;
        super.onUnbind();
        this.f57143uj.m61077c(this);
        C13907a c13907a = this.f57143uj.f56605sA;
        if (c13907a != null) {
            c13907a.m64508b(this);
        }
        a aVar = this.f57571xm;
        if (aVar != null && (c13342e = this.f57143uj.f56633sz) != null) {
            c13342e.m61283b(aVar);
        }
        C13254a.m60886gs().m60890b(this);
        C14166c.m65255zG().m65257b(this.f57568kn);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: jb */
    public void m62086jb() {
        if (this.f57578xt) {
            C13445q c13445q = new C13445q(this);
            this.f57572xn = c13445q;
            m70402a((Presenter) c13445q, true);
        }
        if (this.f57577xs) {
            ViewOnClickListenerC13423o viewOnClickListenerC13423o = new ViewOnClickListenerC13423o(this);
            this.f57573xo = viewOnClickListenerC13423o;
            m70402a((Presenter) viewOnClickListenerC13423o, true);
        }
    }

    public final boolean onBackPressed() {
        boolean zM61095hg = this.f57143uj.m61095hg();
        if (!this.f57143uj.m61083gS() || zM61095hg) {
            return false;
        }
        C13254a.m60886gs().m60893gt();
        this.f57143uj.m61038A(false);
        return true;
    }

    @Override // com.kwad.components.core.webview.jshandler.C14052as.b
    /* JADX INFO: renamed from: a */
    public final void mo59366a(C14052as.a aVar) {
        a aVar2;
        boolean zIsSuccess = aVar.isSuccess();
        this.f57570xl = zIsSuccess;
        if (!zIsSuccess || (aVar2 = this.f57571xm) == null) {
            return;
        }
        m62084b(aVar2.videoDuration, this.f57571xm.f57582xv, false);
    }

    /* JADX INFO: renamed from: dn */
    private AbstractC14174g m62085dn() {
        if (this.f57568kn == null) {
            this.f57568kn = new AbstractC14174g() { // from class: com.kwad.components.ad.reward.presenter.r.2
                @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14169b
                /* JADX INFO: renamed from: x */
                public final void mo60054x(String str) {
                    C13446r.this.m62086jb();
                }
            };
        }
        return this.f57568kn;
    }

    /* JADX INFO: renamed from: jc */
    private boolean m62087jc() {
        return this.f57570xl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m62084b(long j, long j2, boolean z) {
        C13445q c13445q;
        if (!m62087jc() || j2 < 10000 || j2 < j * this.f57569wW) {
            return;
        }
        if (C13256b.m60903hT()) {
            if (this.f57576xr || (c13445q = this.f57572xn) == null) {
                return;
            }
            c13445q.m62079iX();
            this.f57575xq = 1;
            this.f57576xr = true;
            return;
        }
        ViewOnClickListenerC13423o viewOnClickListenerC13423o = this.f57573xo;
        if (viewOnClickListenerC13423o != null) {
            viewOnClickListenerC13423o.m61891J(true ^ z);
            this.f57575xq = 2;
        }
    }

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
    /* JADX INFO: renamed from: dd */
    public final void mo59968dd() {
        RewardActionBarControl.ShowActionBarResult showActionBarResultM61955jD = this.f57143uj.f56606sB.m61955jD();
        if (showActionBarResultM61955jD != null) {
            showActionBarResultM61955jD.equals(RewardActionBarControl.ShowActionBarResult.SHOW_NATIVE_PLAYABLE_PORTRAIT);
        }
        if (this.f57574xp == null || this.f57143uj.m61091hc()) {
            return;
        }
        if (m62087jc()) {
            this.f57574xp.m61894e(PlayableSource.PLAY_FINISHED_NORMAL);
        } else {
            this.f57574xp.m61895iW();
        }
    }

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13282j
    /* JADX INFO: renamed from: a */
    public final void mo60059a(PlayableSource playableSource, @Nullable InterfaceC13286n interfaceC13286n) {
        ViewOnClickListenerC13423o viewOnClickListenerC13423o;
        C13445q c13445q;
        this.f57143uj.m61038A(true);
        int i = this.f57575xq;
        if (i == 1 && (c13445q = this.f57572xn) != null) {
            c13445q.m62080iY();
        } else {
            if (i != 2 || (viewOnClickListenerC13423o = this.f57573xo) == null) {
                return;
            }
            viewOnClickListenerC13423o.hide();
        }
    }

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13282j
    /* JADX INFO: renamed from: dq */
    public final void mo60060dq() {
        this.f57143uj.m61038A(false);
        a aVar = this.f57571xm;
        if (aVar == null || this.f57575xq != 2) {
            return;
        }
        m62084b(aVar.videoDuration, this.f57571xm.f57582xv, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC13279g interfaceC13279g) {
        return getPriority() - interfaceC13279g.getPriority();
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.r$a */
    public class a extends C14012m {
        private long videoDuration;

        /* JADX INFO: renamed from: xv */
        private long f57582xv;

        private a() {
        }

        public /* synthetic */ a(C13446r c13446r, byte b) {
            this();
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            super.onMediaPlayProgress(j, j2);
            this.f57582xv = j2;
            this.videoDuration = j;
            if (C13446r.this.f57143uj.m61083gS()) {
                return;
            }
            C13446r.this.m62084b(j, j2, false);
        }
    }
}
