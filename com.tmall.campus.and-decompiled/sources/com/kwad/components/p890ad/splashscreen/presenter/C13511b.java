package com.kwad.components.p890ad.splashscreen.presenter;

import android.util.DisplayMetrics;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.p890ad.splashscreen.p970e.C13497c;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13511b extends C13514e {
    private KsLogoView mLogoView;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m62439k(ViewGroup viewGroup) {
        if (!C13497c.m62315A(C15136e.m69168eO(this.f57954HC.mAdTemplate))) {
            if (C13497c.m62317a(getContext(), this.f57954HC.mRootContainer.getWidth(), this.f57954HC.mRootContainer.getHeight())) {
                C13497c.m62316a(findViewById(C14385R.id.ksad_splash_logo_container), -1, 16, 16, -1);
            }
            if (C15132a.m68982dv(C15136e.m69168eO(this.f57954HC.mAdTemplate))) {
                C13497c.m62316a(findViewById(C14385R.id.ksad_splash_logo_container), -1, 34, 16, -1);
                return;
            }
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        layoutParams.gravity = 51;
        viewGroup.setLayoutParams(layoutParams);
        DisplayMetrics displayMetrics = viewGroup.getContext().getResources().getDisplayMetrics();
        if (((double) displayMetrics.heightPixels) / ((double) displayMetrics.widthPixels) > 1.7777777910232544d) {
            ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams.leftMargin = C14445a.m66635a(viewGroup.getContext(), 12.0f);
                marginLayoutParams.topMargin = C14445a.m66635a(viewGroup.getContext(), 12.0f);
            }
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        AdInfo.AdSplashInfo adSplashInfo;
        super.mo59127ay();
        KsLogoView ksLogoView = (KsLogoView) findViewById(C14385R.id.ksad_splash_logo_container);
        this.mLogoView = ksLogoView;
        ksLogoView.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.b.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13511b c13511b = C13511b.this;
                c13511b.m62439k(c13511b.mLogoView);
            }
        });
        if (this.f57954HC.mAdTemplate.adInfoList.isEmpty() || (adSplashInfo = this.f57954HC.mAdTemplate.adInfoList.get(0).adSplashInfo) == null) {
            return;
        }
        if (adSplashInfo.logoPosition != 0) {
            this.mLogoView.setVisibility(0);
            this.mLogoView.m65454bl(this.f57954HC.mAdTemplate);
        } else {
            this.mLogoView.setVisibility(8);
        }
    }
}
