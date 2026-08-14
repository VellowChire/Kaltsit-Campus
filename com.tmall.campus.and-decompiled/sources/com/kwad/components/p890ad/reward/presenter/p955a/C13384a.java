package com.kwad.components.p890ad.reward.presenter.p955a;

import androidx.annotation.Nullable;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.tachikoma.C14177i;
import com.kwad.components.core.webview.tachikoma.InterfaceC14178j;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.p1043b.C14119o;
import com.kwad.components.core.webview.tachikoma.p1043b.C14120p;
import com.kwad.components.core.webview.tachikoma.p1044c.C14144n;
import com.kwad.components.core.webview.tachikoma.p1044c.C14151u;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p941d.C13270a;
import com.kwad.components.p890ad.reward.p948k.C13325q;
import com.kwad.components.p890ad.reward.presenter.p962f.AbstractC13410g;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15564as;
import com.kwad.sdk.utils.C15594bt;
import com.kwad.sdk.utils.C15609cb;
import com.kwad.sdk.widget.InterfaceC15648g;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13384a extends AbstractC13410g implements InterfaceC14178j {

    /* JADX INFO: renamed from: go */
    private C14177i f57133go;
    private AdInfo mAdInfo;

    /* JADX INFO: renamed from: ya */
    private long f57135ya;

    /* JADX INFO: renamed from: yb */
    private long f57136yb;

    /* JADX INFO: renamed from: yc */
    private boolean f57137yc;

    /* JADX INFO: renamed from: yd */
    private boolean f57138yd;

    /* JADX INFO: renamed from: ye */
    private C13290g.b f57139ye = new C13290g.b() { // from class: com.kwad.components.ad.reward.presenter.a.a.1
        @Override // com.kwad.components.p890ad.reward.C13290g.b
        public final boolean interceptPlayCardResume() {
            return C13384a.this.f57308Ba != null && C13384a.this.f57308Ba.getVisibility() == 0;
        }
    };

    /* JADX INFO: renamed from: kf */
    private final C14012m f57134kf = new C14012m() { // from class: com.kwad.components.ad.reward.presenter.a.a.2
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            super.onMediaPlayProgress(j, j2);
            long jM61037h = C13290g.m61037h(C13384a.this.mAdInfo);
            if (j2 <= C13384a.this.f57135ya || jM61037h - j2 <= C13384a.this.f57136yb || C13384a.this.f57137yc) {
                return;
            }
            C13384a.m61524a(C13384a.this, true);
            C13384a.this.f57133go.mo61195a(C13384a.this.f57143uj.getActivity(), C13384a.this.f57143uj.mAdResultData, C13384a.this);
        }
    };

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59188a(C14059az c14059az) {
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59190a(C14119o c14119o) {
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59198a(C14120p c14120p) {
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59199a(C14144n c14144n) {
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59200a(C14151u c14151u) {
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59201a(@Nullable C15252a c15252a) {
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aF */
    public final void mo59202aF() {
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: g */
    public final void mo59204g(AdTemplate adTemplate) {
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m61524a(C13384a c13384a, boolean z) {
        c13384a.f57137yc = true;
        return true;
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        if (this.f57133go == null) {
            this.f57133go = m61534jk();
        }
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.f57143uj.mAdTemplate);
        this.mAdInfo = adInfoM69168eO;
        this.f57135ya = ((long) C15132a.m68806aP(adInfoM69168eO)) * 1000;
        this.f57136yb = ((long) C15132a.m68807aQ(this.mAdInfo)) * 1000;
        this.f57143uj.f56633sz.m61281a(this.f57134kf);
        this.f57143uj.m61054a(this.f57139ye);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57143uj.f56633sz.m61283b(this.f57134kf);
        this.f57143uj.m61070b(this.f57139ye);
        this.f57133go.mo61203kV();
        this.f57133go = null;
        this.f57308Ba.setVisibility(8);
        this.f57137yc = false;
        this.f57138yd = false;
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTkTemplateId() {
        return C15133b.m69125et(this.f57143uj.mAdTemplate);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTKReaderScene() {
        return "tk_reward_interact_card";
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final InterfaceC15648g getTouchCoordsView() {
        return this.f57143uj.mRootContainer;
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractC13410g
    /* JADX INFO: renamed from: jj */
    public final int mo61536jj() {
        return C14385R.id.ksad_js_interact;
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59189a(TKRenderFailReason tKRenderFailReason) {
        C14994c.m68247d("TkRewardInteractPresenter", "onTkLoadFailed: ");
        this.f57308Ba.setVisibility(8);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aE */
    public final void mo59193aE() {
        C14994c.m68247d("TkRewardInteractPresenter", "onTkLoadSuccess: ");
        getContext();
        if (C15564as.m71004VM()) {
            this.f57308Ba.setVisibility(0);
            C13270a.m60972S(this.f57143uj.mContext);
            this.f57143uj.f56633sz.pause();
            this.f57138yd = true;
        }
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
        C13290g c13290g = this.f57143uj;
        interfaceC14529t.mo65540c(new C13325q(c15229b, c13290g.mApkDownloadHelper, c13290g, -1L, new InterfaceC15249a() { // from class: com.kwad.components.ad.reward.presenter.a.a.3
            @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a
            /* JADX INFO: renamed from: a */
            public final void mo59194a(@Nullable C15252a c15252a) {
                if (C13384a.this.f57143uj.f56632sy != null) {
                    C13384a.this.f57143uj.f56632sy.mo60066dc();
                }
            }
        }, null));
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
    public final void mo59191a(WebCloseStatus webCloseStatus) {
        C13290g c13290g = this.f57143uj;
        boolean z = webCloseStatus != null && webCloseStatus.interactSuccess;
        c13290g.f56622sR = z;
        if (z) {
            c13290g.f56633sz.m61286lp();
        }
        if (this.f57138yd && C15609cb.m71322r(this.f57308Ba, 30)) {
            this.f57143uj.f56633sz.resume();
        }
        this.f57308Ba.setVisibility(8);
    }

    /* JADX INFO: renamed from: jk */
    private C14177i m61534jk() {
        return new C14177i(-1L, getContext());
    }
}
