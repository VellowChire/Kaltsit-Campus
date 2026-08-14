package com.kwad.components.p890ad.reward.presenter.platdetail.p965a;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.p890ad.reward.C13254a;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p942e.AbstractC13273a;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13279g;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13282j;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13286n;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.components.p890ad.reward.presenter.p958d.C13392a;
import com.kwad.components.p890ad.reward.presenter.platdetail.C13425a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.utils.C15564as;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.platdetail.a.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13430e extends C13385b implements InterfaceC13282j {
    private InterfaceC13279g mPlayEndPageListener = new AbstractC13273a() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.e.1
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
        /* JADX INFO: renamed from: dd */
        public final void mo59968dd() {
            C13430e.this.m61936jP();
        }
    };

    /* JADX INFO: renamed from: zR */
    private View f57447zR;

    /* JADX INFO: renamed from: zS */
    private View f57448zS;

    /* JADX INFO: renamed from: zT */
    private ImageView f57449zT;

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13282j
    /* JADX INFO: renamed from: a */
    public final void mo60059a(PlayableSource playableSource, @Nullable InterfaceC13286n interfaceC13286n) {
    }

    public C13430e() {
        m70401a(new C13425a());
        m70401a(new C13392a());
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57447zR = findViewById(C14385R.id.ksad_play_detail_top_toolbar);
        this.f57448zS = findViewById(C14385R.id.ksad_play_end_top_toolbar);
        this.f57449zT = (ImageView) findViewById(C14385R.id.ksad_blur_end_cover);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f57447zR.setVisibility(0);
        this.f57448zS.setVisibility(8);
        this.f57143uj.m61068b(this.mPlayEndPageListener);
        C13254a.m60886gs().m60888a(this);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        m61935jO();
        this.f57143uj.m61077c(this.mPlayEndPageListener);
        C13254a.m60886gs().m60890b(this);
        this.f57448zS.setVisibility(8);
    }

    /* JADX INFO: renamed from: jO */
    private void m61935jO() {
        if (!this.f57143uj.f56621sQ) {
            this.f57448zS.setVisibility(8);
        }
        this.f57447zR.setVisibility(0);
        getContext();
        if (C13290g.m61015S(this.f57143uj.mAdTemplate) && C15564as.m71004VM()) {
            this.f57449zT.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: jP */
    public final void m61936jP() {
        if (this.f57143uj.f56621sQ) {
            this.f57447zR.setVisibility(8);
        } else {
            this.f57447zR.setVisibility(8);
            this.f57448zS.setVisibility(0);
        }
        getContext();
        if (C13290g.m61015S(this.f57143uj.mAdTemplate) && C15564as.m71004VM()) {
            this.f57449zT.setVisibility(0);
        }
    }

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13282j
    /* JADX INFO: renamed from: dq */
    public final void mo60060dq() {
        m61935jO();
    }

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13282j
    /* JADX INFO: renamed from: dr */
    public final void mo60061dr() {
        m61936jP();
    }
}
