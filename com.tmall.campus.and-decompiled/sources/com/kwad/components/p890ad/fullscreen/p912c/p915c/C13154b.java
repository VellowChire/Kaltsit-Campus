package com.kwad.components.p890ad.fullscreen.p912c.p915c;

import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.p890ad.reward.C13254a;
import com.kwad.components.p890ad.reward.monitor.C13349c;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13282j;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13286n;
import com.kwad.components.p890ad.reward.presenter.p962f.AbstractC13404a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.p1084c.p1085a.C14445a;

/* JADX INFO: renamed from: com.kwad.components.ad.fullscreen.c.c.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13154b extends AbstractC13404a {

    /* JADX INFO: renamed from: dG */
    private FrameLayout f55761dG;

    /* JADX INFO: renamed from: lg */
    private InterfaceC13282j f55762lg = new InterfaceC13282j() { // from class: com.kwad.components.ad.fullscreen.c.c.b.1
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13282j
        /* JADX INFO: renamed from: a */
        public final void mo60059a(PlayableSource playableSource, @Nullable InterfaceC13286n interfaceC13286n) {
        }

        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13282j
        /* JADX INFO: renamed from: dq */
        public final void mo60060dq() {
            C13154b.this.f55761dG.setVisibility(0);
        }

        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13282j
        /* JADX INFO: renamed from: dr */
        public final void mo60061dr() {
            C13154b.this.f55761dG.setVisibility(4);
        }
    };

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f55761dG = (FrameLayout) findViewById(C14385R.id.ksad_js_full_card);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f57143uj.f56620sP = true;
        C13254a.m60886gs().m60888a(this.f55762lg);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C13254a.m60886gs().m60890b(this.f55762lg);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59189a(TKRenderFailReason tKRenderFailReason) {
        super.mo59189a(tKRenderFailReason);
        C13349c.m61326a(this.mAdTemplate, tKRenderFailReason);
        this.f55761dG.setVisibility(8);
        this.f57143uj.f56620sP = false;
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTkTemplateId() {
        return C15133b.m69106ek(this.f57143uj.mAdTemplate);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTKReaderScene() {
        return "tk_fullscreen";
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final FrameLayout getTKContainer() {
        return this.f55761dG;
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractC13404a, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59187a(C14038ae.a aVar) {
        float height;
        float width;
        float fM66644bB = C14445a.m66644bB(getContext());
        FrameLayout frameLayout = this.f55761dG;
        if (frameLayout != null) {
            height = frameLayout.getHeight();
            width = this.f55761dG.getWidth();
        } else {
            height = 0.0f;
            width = 0.0f;
        }
        if (height == 0.0f || width == 0.0f) {
            super.mo59187a(aVar);
        } else {
            aVar.width = (int) ((width / fM66644bB) + 0.5f);
            aVar.height = (int) ((height / fM66644bB) + 0.5f);
        }
    }
}
