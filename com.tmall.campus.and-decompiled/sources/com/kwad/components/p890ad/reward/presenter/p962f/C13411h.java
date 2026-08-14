package com.kwad.components.p890ad.reward.presenter.p962f;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.p1043b.C14109e;
import com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14168a;
import com.kwad.components.p890ad.reward.C13254a;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p942e.AbstractC13273a;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13279g;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13282j;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13286n;
import com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.InterfaceC13437a;
import com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.p1084c.p1085a.C14445a;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.f.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C13411h extends AbstractC13410g implements InterfaceC13282j, InterfaceC13437a {

    /* JADX INFO: renamed from: AX */
    private boolean f57309AX;

    /* JADX INFO: renamed from: AY */
    private boolean f57310AY;

    /* JADX INFO: renamed from: Bb */
    @Nullable
    private View f57311Bb;

    /* JADX INFO: renamed from: do */
    private C14059az f57314do;

    /* JADX INFO: renamed from: Bc */
    private boolean f57312Bc = false;
    private InterfaceC13279g mPlayEndPageListener = new AbstractC13273a() { // from class: com.kwad.components.ad.reward.presenter.f.h.1
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
        /* JADX INFO: renamed from: dd */
        public final void mo59968dd() {
            C13411h.this.f57308Ba.setVisibility(8);
        }
    };

    /* JADX INFO: renamed from: Bd */
    private C13290g.a f57313Bd = new C13290g.a() { // from class: com.kwad.components.ad.reward.presenter.f.h.2
        @Override // com.kwad.components.p890ad.reward.C13290g.a
        /* JADX INFO: renamed from: hp */
        public final void mo61108hp() {
            C13411h.this.f57310AY = true;
        }

        @Override // com.kwad.components.p890ad.reward.C13290g.a
        /* JADX INFO: renamed from: hq */
        public final void mo61109hq() {
            C13411h.this.f57310AY = true;
            C13411h.this.m61835ku();
        }

        @Override // com.kwad.components.p890ad.reward.C13290g.a
        /* JADX INFO: renamed from: hr */
        public final void mo61110hr() {
            C13411h.this.f57310AY = false;
            if (C13411h.this.f57314do != null) {
                C13411h.this.f57314do.m65091yC();
            }
        }

        @Override // com.kwad.components.p890ad.reward.C13290g.a
        /* JADX INFO: renamed from: hs */
        public final void mo61111hs() {
            C13411h.this.f57310AY = false;
        }
    };

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13282j
    /* JADX INFO: renamed from: a */
    public final void mo60059a(PlayableSource playableSource, @Nullable InterfaceC13286n interfaceC13286n) {
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: g */
    public final void mo59204g(AdTemplate adTemplate) {
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f57143uj.m61053a(this.f57313Bd);
        this.f57143uj.f56606sB.m61952a(this);
        this.f57143uj.m61068b(this.mPlayEndPageListener);
        C13254a.m60886gs().m60888a(this);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        C14059az c14059az = this.f57314do;
        if (c14059az != null) {
            c14059az.m65094yz();
            this.f57314do.m65089yA();
        }
        super.onUnbind();
        this.f57143uj.m61069b(this.f57313Bd);
        this.f57143uj.f56606sB.m61953b(this);
        this.f57143uj.m61077c(this.mPlayEndPageListener);
        C13254a.m60886gs().m60890b(this);
        this.f57143uj.m61061a((InterfaceC14168a) null);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTkTemplateId() {
        return C15133b.m69097ef(this.f57143uj.mAdTemplate);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTKReaderScene() {
        return "tk_top_floor_bar";
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aE */
    public final void mo59193aE() {
        super.mo59193aE();
        m61835ku();
        this.f57312Bc = true;
        this.f57308Ba.setVisibility(0);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59189a(TKRenderFailReason tKRenderFailReason) {
        C14059az c14059az = this.f57314do;
        if (c14059az != null) {
            c14059az.m65094yz();
            this.f57314do.m65089yA();
        }
        this.f57312Bc = false;
        this.f57308Ba.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ku */
    public void m61835ku() {
        C14059az c14059az = this.f57314do;
        if (c14059az == null || !this.f57310AY) {
            return;
        }
        if (!this.f57309AX) {
            c14059az.m65092yx();
            this.f57314do.m65093yy();
            this.f57309AX = true;
            return;
        }
        c14059az.m65090yB();
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59187a(C14038ae.a aVar) {
        float fM66644bB = C14445a.m66644bB(getContext());
        float screenHeight = C14445a.getScreenHeight(getContext());
        aVar.width = (int) ((C14445a.getScreenWidth(getContext()) / fM66644bB) + 0.5f);
        aVar.height = (int) ((screenHeight / fM66644bB) + 0.5f);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractC13410g
    /* JADX INFO: renamed from: jj */
    public final int mo61536jj() {
        return C14385R.id.ksad_js_topfloor;
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
        super.mo59192a(interfaceC14529t, c15229b);
        interfaceC14529t.mo65540c(new C14109e(m61836kx()));
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59188a(C14059az c14059az) {
        super.mo59188a(c14059az);
        this.f57314do = c14059az;
    }

    /* JADX INFO: renamed from: kx */
    private C14109e.b m61836kx() {
        return new C14109e.b() { // from class: com.kwad.components.ad.reward.presenter.f.h.3
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14109e.b
            /* JADX INFO: renamed from: ky */
            public final int mo61837ky() {
                if (C13411h.this.f57143uj.f56640tg != null) {
                    return C14445a.px2dip(C13411h.this.getContext(), r0.mo60030dx());
                }
                if (C13411h.this.f57311Bb == null) {
                    return 0;
                }
                if (!(C13411h.this.f57311Bb.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    return C14445a.px2dip(C13411h.this.getContext(), C13411h.this.f57311Bb.getHeight());
                }
                return C14445a.px2dip(C13411h.this.getContext(), C13411h.this.f57311Bb.getHeight() + ((ViewGroup.MarginLayoutParams) r0).bottomMargin);
            }
        };
    }

    @Override // com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.InterfaceC13437a
    /* JADX INFO: renamed from: a */
    public final void mo61576a(RewardActionBarControl.ShowActionBarResult showActionBarResult, View view) {
        this.f57311Bb = view;
    }

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13282j
    /* JADX INFO: renamed from: dq */
    public final void mo60060dq() {
        if (this.f57312Bc) {
            this.f57308Ba.setVisibility(0);
        }
    }

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13282j
    /* JADX INFO: renamed from: dr */
    public final void mo60061dr() {
        if (this.f57312Bc) {
            this.f57308Ba.setVisibility(8);
        }
    }
}
