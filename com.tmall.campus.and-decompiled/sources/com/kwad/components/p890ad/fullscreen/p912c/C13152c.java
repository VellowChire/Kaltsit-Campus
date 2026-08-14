package com.kwad.components.p890ad.fullscreen.p912c;

import android.view.View;
import androidx.annotation.Nullable;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.p890ad.fullscreen.p912c.p913a.C13148e;
import com.kwad.components.p890ad.fullscreen.p912c.p914b.C13151a;
import com.kwad.components.p890ad.reward.C13254a;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p942e.AbstractC13273a;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13279g;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13282j;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13286n;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.sdk.C14385R;

/* JADX INFO: renamed from: com.kwad.components.ad.fullscreen.c.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13152c extends C13385b implements InterfaceC13282j {

    /* JADX INFO: renamed from: ks */
    private View f55758ks;

    /* JADX INFO: renamed from: kt */
    private View f55759kt;
    private InterfaceC13279g mPlayEndPageListener = new AbstractC13273a() { // from class: com.kwad.components.ad.fullscreen.c.c.1
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
        /* JADX INFO: renamed from: dd */
        public final void mo59968dd() {
            C13152c.this.m60058j(false);
        }
    };

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13282j
    /* JADX INFO: renamed from: a */
    public final void mo60059a(PlayableSource playableSource, @Nullable InterfaceC13286n interfaceC13286n) {
    }

    public C13152c() {
        m70401a(new C13148e());
        m70401a(new C13151a());
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f55758ks = findViewById(C14385R.id.ksad_play_detail_top_toolbar);
        this.f55759kt = findViewById(C14385R.id.ksad_play_end_top_toolbar);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f57143uj.m61068b(this.mPlayEndPageListener);
        C13254a.m60886gs().m60888a(this);
        this.f55758ks.setVisibility(0);
        this.f55759kt.setVisibility(8);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57143uj.m61077c(this.mPlayEndPageListener);
        C13254a.m60886gs().m60890b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m60058j(boolean z) {
        C13290g c13290g = this.f57143uj;
        if ((c13290g.f56621sQ || c13290g.f56620sP) && !z) {
            this.f55758ks.setVisibility(8);
            this.f55759kt.setVisibility(8);
        } else {
            this.f55758ks.setVisibility(8);
            this.f55759kt.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: dp */
    private void m60057dp() {
        C13290g c13290g = this.f57143uj;
        if (c13290g.f56621sQ || c13290g.f56620sP) {
            return;
        }
        this.f55758ks.setVisibility(0);
        this.f55759kt.setVisibility(8);
    }

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13282j
    /* JADX INFO: renamed from: dq */
    public final void mo60060dq() {
        m60057dp();
        if (this.f57143uj.f56620sP && this.f55759kt.getVisibility() == 0) {
            this.f55759kt.setVisibility(8);
        }
    }

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13282j
    /* JADX INFO: renamed from: dr */
    public final void mo60061dr() {
        m60058j(true);
    }
}
