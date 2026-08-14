package com.kwad.components.p890ad.splashscreen.presenter;

import android.view.View;
import com.kwad.components.p890ad.splashscreen.C13501h;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15135d;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.SlideConvertHelper;
import com.kwad.sdk.widget.GestureDetectorOnGestureListenerC15649h;
import com.kwad.sdk.widget.InterfaceC15645d;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13507a extends C13514e implements InterfaceC15645d {

    /* JADX INFO: renamed from: Hr */
    private View f57920Hr;

    /* JADX INFO: renamed from: Hs */
    private boolean f57921Hs;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57920Hr = findViewById(C14385R.id.ksad_splash_actionbar_full_screen);
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13501h c13501h = this.f57954HC;
        if (c13501h == null) {
            return;
        }
        this.f57921Hs = C15135d.m69152eD(c13501h.mAdTemplate);
        boolean zM62326o = C13501h.m62326o(C15136e.m69168eO(this.f57954HC.mAdTemplate));
        this.f57920Hr.setVisibility(zM62326o ? 0 : 8);
        if (zM62326o) {
            new GestureDetectorOnGestureListenerC15649h(this.f57920Hr.getContext(), this.f57920Hr, this);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59076a(View view) {
        this.f57954HC.m62338c(1, view.getContext(), 53, 3);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59077a(View view, float f, float f2, float f3, float f4) {
        C14994c.m68247d("FullScreenTouchConvertPresenter", "onSlide: enableSlickClick: " + this.f57921Hs);
        if (SlideConvertHelper.m68772a(this.f57954HC.mAdTemplate, f, f2, f3, f4)) {
            this.f57954HC.m62338c(1, view.getContext(), 153, 1);
        }
    }
}
