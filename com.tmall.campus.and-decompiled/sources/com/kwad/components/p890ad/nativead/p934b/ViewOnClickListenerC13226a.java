package com.kwad.components.p890ad.nativead.p934b;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.video.InterfaceC14011l;
import com.kwad.components.p890ad.nativead.p933a.C13223a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15597bw;

/* JADX INFO: renamed from: com.kwad.components.ad.nativead.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13226a extends C13223a implements View.OnClickListener {

    /* JADX INFO: renamed from: ce */
    private KsAdVideoPlayConfig f56249ce;
    private AdInfo mAdInfo;

    /* JADX INFO: renamed from: qe */
    private ViewGroup f56250qe;

    /* JADX INFO: renamed from: qf */
    private ImageView f56251qf;

    /* JADX INFO: renamed from: qg */
    private TextView f56252qg;

    public ViewOnClickListenerC13226a(KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        this.f56249ce = ksAdVideoPlayConfig;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f56250qe = (ViewGroup) findViewById(C14385R.id.ksad_data_flow_container);
        this.f56251qf = (ImageView) findViewById(C14385R.id.ksad_data_flow_play_btn);
        this.f56252qg = (TextView) findViewById(C14385R.id.ksad_data_flow_play_tip);
    }

    @Override // com.kwad.components.p890ad.nativead.p933a.C13223a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.f56229pW.mAdTemplate);
        this.mAdInfo = adInfoM69168eO;
        if (!m60637e(adInfoM69168eO)) {
            this.f56252qg.setText(C15597bw.m71271aw(C15132a.m68776N(this.mAdInfo) * 1000));
            this.f56251qf.setOnClickListener(this);
            this.f56229pW.mAdTemplate.mVideoPlayerStatus.mVideoPlayerBehavior = 2;
            this.f56250qe.setVisibility(0);
        } else {
            this.f56250qe.setVisibility(8);
        }
        C14012m c14012m = new C14012m() { // from class: com.kwad.components.ad.nativead.b.a.1
            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlayStart() {
                super.onMediaPlayStart();
                ViewOnClickListenerC13226a.this.m60638fG();
            }

            @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
            public final void onMediaPlaying() {
                super.onMediaPlaying();
                ViewOnClickListenerC13226a.this.m60638fG();
            }
        };
        this.mVideoPlayStateListener = c14012m;
        this.f56229pW.f56232pX.mo60550b((InterfaceC14011l) c14012m);
    }

    /* JADX INFO: renamed from: e */
    private boolean m60637e(AdInfo adInfo) {
        if (adInfo.isAllowVideoAutoPlay) {
            return true;
        }
        if (!C15562aq.isNetworkConnected(getContext())) {
            return false;
        }
        KsAdVideoPlayConfig ksAdVideoPlayConfig = this.f56249ce;
        if (ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) {
            KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl = (KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig;
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() == 1) {
                return true;
            }
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() == 2) {
                return C15562aq.isWifiConnected(getContext());
            }
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() == 3) {
                return false;
            }
            if (kSAdVideoPlayConfigImpl.getDataFlowAutoStartValue() != 0) {
                return C15562aq.isWifiConnected(getContext()) || (kSAdVideoPlayConfigImpl.isDataFlowAutoStart() && C15562aq.isMobileConnected(getContext()));
            }
        }
        if (C15132a.m68936cj(adInfo)) {
            return true;
        }
        return C15132a.m68937ck(adInfo) && C15562aq.isWifiConnected(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fG */
    public void m60638fG() {
        if (this.f56250qe.getVisibility() != 0) {
            return;
        }
        this.f56250qe.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.f56251qf) {
            this.f56229pW.f56232pX.m60802fX();
            this.mAdInfo.isAllowVideoAutoPlay = true;
        }
    }
}
