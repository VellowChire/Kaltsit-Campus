package com.kwad.components.p890ad.reward.presenter.p961e;

import android.widget.FrameLayout;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.p890ad.reward.p942e.AbstractC13273a;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13279g;
import com.kwad.components.p890ad.reward.p948k.InterfaceC13304a;
import com.kwad.components.p890ad.reward.page.BackPressHandleResult;
import com.kwad.components.p890ad.reward.presenter.p962f.AbstractC13410g;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15594bt;
import com.kwad.sdk.widget.KSFrameLayout;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.e.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13402a extends AbstractC13410g implements InterfaceC13304a {

    /* JADX INFO: renamed from: Au */
    private AdMatrixInfo.PreLandingPageTKInfo f57223Au;

    /* JADX INFO: renamed from: Av */
    private C14059az f57224Av;

    /* JADX INFO: renamed from: rL */
    private boolean f57226rL = false;

    /* JADX INFO: renamed from: Aw */
    private InterfaceC13279g f57225Aw = new AbstractC13273a() { // from class: com.kwad.components.ad.reward.presenter.e.a.1
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
        /* JADX INFO: renamed from: dd */
        public final void mo59968dd() {
            C14994c.m68247d("TKPreFormPresenter", "handleToSkip PlayEndPageListener onPlayEndPageShow: " + C13402a.this.f57143uj.f56624sT);
            if (C13402a.this.f57143uj.f56624sT) {
                return;
            }
            C13402a.this.m61673ke();
        }
    };

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: g */
    public final void mo59204g(AdTemplate adTemplate) {
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f57223Au = C15133b.m69090ec(this.f57143uj.mAdTemplate);
        this.f57143uj.m61068b(this.f57225Aw);
        this.f57143uj.m61055a((InterfaceC13304a) this);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57143uj.m61077c(this.f57225Aw);
        this.f57143uj.m61071b((InterfaceC13304a) this);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTkTemplateId() {
        return C15133b.m69128ev(this.f57143uj.mAdTemplate);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTKReaderScene() {
        return "tk_pre_landing_page";
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractC13410g
    /* JADX INFO: renamed from: jj */
    public final int mo61536jj() {
        return C14385R.id.ksad_pre_form_card;
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractC13410g
    /* JADX INFO: renamed from: a */
    public final void mo61675a(FrameLayout frameLayout) {
        frameLayout.setVisibility(4);
        frameLayout.setClickable(false);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59187a(C14038ae.a aVar) {
        float fM66644bB = C14445a.m66644bB(getContext());
        aVar.width = (int) ((C15594bt.getScreenWidth(getContext()) / fM66644bB) + 0.5f);
        aVar.height = (int) ((C15594bt.getScreenHeight(getContext()) / fM66644bB) + 0.5f);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59188a(C14059az c14059az) {
        super.mo59188a(c14059az);
        this.f57224Av = c14059az;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ke */
    public void m61673ke() {
        if (!this.f57226rL || this.f57223Au == null) {
            return;
        }
        C14994c.m68247d("TKPreFormPresenter", "handleToSkip handleToPlayEnd isPlayEndShow: " + this.f57223Au.isPlayEndShow());
        if (this.f57223Au.isPlayEndShow()) {
            m61666U(true);
        }
    }

    /* JADX INFO: renamed from: kf */
    private void m61674kf() {
        if (!this.f57226rL || this.f57223Au == null) {
            return;
        }
        C14994c.m68247d("TKPreFormPresenter", "handleToSkip mPreLandingPageData isSkipShow: " + this.f57223Au.isSkipShow());
        if (this.f57223Au.isSkipShow()) {
            m61666U(true);
        }
    }

    /* JADX INFO: renamed from: hJ */
    public final BackPressHandleResult m61676hJ() {
        KSFrameLayout kSFrameLayout;
        if (this.f57258AI == null || (kSFrameLayout = this.f57308Ba) == null) {
            return BackPressHandleResult.NOT_HANDLED;
        }
        if (kSFrameLayout.getVisibility() == 0) {
            return this.f57258AI.m61200hJ();
        }
        return BackPressHandleResult.NOT_HANDLED;
    }

    /* JADX INFO: renamed from: U */
    private void m61666U(final boolean z) {
        C14994c.m68247d("TKPreFormPresenter", "switchPreForm: " + z);
        this.f57308Ba.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.presenter.e.a.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13402a.this.f57308Ba.setVisibility(z ? 0 : 4);
                C13402a.this.f57308Ba.setClickable(z);
                if (C13402a.this.f57224Av != null) {
                    if (z) {
                        C13402a.this.f57224Av.m65092yx();
                        C13402a.this.f57224Av.m65093yy();
                    } else {
                        C13402a.this.f57224Av.m65094yz();
                        C13402a.this.f57224Av.m65089yA();
                    }
                }
            }
        });
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aE */
    public final void mo59193aE() {
        super.mo59193aE();
        C14994c.m68247d("TKPreFormPresenter", "onTkLoadSuccess");
        this.f57226rL = true;
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59189a(TKRenderFailReason tKRenderFailReason) {
        super.mo59189a(tKRenderFailReason);
        this.f57226rL = false;
        C14994c.m68247d("TKPreFormPresenter", "onTkLoadFailed");
        m61666U(false);
    }

    @Override // com.kwad.components.p890ad.reward.p948k.InterfaceC13304a
    /* JADX INFO: renamed from: kg */
    public final void mo61181kg() {
        C14994c.m68247d("TKPreFormPresenter", "onPlayComplete: ");
        m61673ke();
    }

    @Override // com.kwad.components.p890ad.reward.p948k.InterfaceC13304a
    /* JADX INFO: renamed from: kh */
    public final void mo61182kh() {
        C14994c.m68247d("TKPreFormPresenter", "onSkipClick: ");
        m61674kf();
    }
}
