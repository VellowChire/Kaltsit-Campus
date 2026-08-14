package com.kwad.components.p890ad.draw.presenter.livecard;

import android.view.View;
import android.widget.TextView;
import com.kwad.components.offline.api.core.adlive.IAdLivePlayModule;
import com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener;
import com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter;
import com.kwad.components.p890ad.draw.p902b.C13069a;
import com.kwad.components.p890ad.draw.p902b.C13070b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.KSFrameLayout;

/* JADX INFO: renamed from: com.kwad.components.ad.draw.presenter.livecard.b */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13088b extends C13069a implements View.OnClickListener {

    /* JADX INFO: renamed from: dT */
    private IAdLivePlayModule f55232dT;

    /* JADX INFO: renamed from: et */
    private KSFrameLayout f55233et;

    /* JADX INFO: renamed from: eu */
    private KsLiveAuthorView f55234eu;

    /* JADX INFO: renamed from: ev */
    private TextView f55235ev;

    /* JADX INFO: renamed from: ew */
    private TextView f55236ew;

    /* JADX INFO: renamed from: ex */
    private TextView f55237ex;

    /* JADX INFO: renamed from: ey */
    private final AdLivePlayStateListener f55238ey = new AdLivePlayStateListenerAdapter() { // from class: com.kwad.components.ad.draw.presenter.livecard.b.1
        @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
        public final void onLivePlayEnd() {
            super.onLivePlayEnd();
            if (ViewOnClickListenerC13088b.this.f55233et != null) {
                ViewOnClickListenerC13088b.this.f55233et.setVisibility(0);
            }
        }
    };
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;

    @Override // com.kwad.components.p890ad.draw.p902b.C13069a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13070b c13070b = this.f55094dQ;
        this.f55232dT = c13070b.f55098dT;
        AdTemplate adTemplate = c13070b.mAdTemplate;
        this.mAdTemplate = adTemplate;
        this.mAdInfo = C15136e.m69168eO(adTemplate);
        if (this.f55232dT == null) {
            return;
        }
        initView();
        m59405aY();
    }

    /* JADX INFO: renamed from: aY */
    private void m59405aY() {
        this.f55232dT.registerAdLivePlayStateListener(this.f55238ey);
        this.f55233et.setOnClickListener(this);
        this.f55234eu.setOnClickListener(this);
        this.f55236ew.setOnClickListener(this);
        this.f55237ex.setOnClickListener(this);
        this.f55235ev.setOnClickListener(this);
    }

    private void initView() {
        KSFrameLayout kSFrameLayout = (KSFrameLayout) findViewById(C14385R.id.ksad_draw_live_end);
        this.f55233et = kSFrameLayout;
        this.f55234eu = (KsLiveAuthorView) kSFrameLayout.findViewById(C14385R.id.ksad_draw_author_icon);
        this.f55235ev = (TextView) this.f55233et.findViewById(C14385R.id.ksad_draw_live_end_app_name);
        this.f55237ex = (TextView) this.f55233et.findViewById(C14385R.id.ksad_live_actionbar_btn);
        this.f55236ew = (TextView) this.f55233et.findViewById(C14385R.id.ksad_draw_live_end_text);
        this.f55234eu.mo59399n(this.f55094dQ.mAdTemplate);
        this.f55235ev.setText(C15132a.m68945cs(this.mAdInfo));
        this.f55236ew.setText(C15132a.m68791aA(this.mAdInfo));
        this.f55237ex.setText(C15132a.m68801aK(this.mAdInfo));
        this.f55233et.setVisibility(8);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        IAdLivePlayModule iAdLivePlayModule = this.f55232dT;
        if (iAdLivePlayModule == null) {
            return;
        }
        iAdLivePlayModule.unRegisterAdLivePlayStateListener(this.f55238ey);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.equals(this.f55233et)) {
            this.f55094dQ.m59268a(2, view.getContext(), 53, 2);
            return;
        }
        if (view.equals(this.f55234eu)) {
            this.f55094dQ.m59268a(2, view.getContext(), 15, 2);
            return;
        }
        if (view.equals(this.f55236ew)) {
            this.f55094dQ.m59268a(2, view.getContext(), 17, 2);
        } else if (view.equals(this.f55235ev)) {
            this.f55094dQ.m59268a(2, view.getContext(), 16, 2);
        } else if (view.equals(this.f55237ex)) {
            this.f55094dQ.m59268a(2, view.getContext(), 26, 1);
        }
    }
}
