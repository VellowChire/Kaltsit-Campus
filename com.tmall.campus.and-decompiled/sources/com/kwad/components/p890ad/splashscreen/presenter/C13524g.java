package com.kwad.components.p890ad.splashscreen.presenter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.kwad.components.p890ad.splashscreen.p970e.C13497c;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C13524g extends C13514e {
    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        m62515mE();
    }

    /* JADX INFO: renamed from: mE */
    private void m62515mE() {
        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.splashscreen.presenter.g.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (C13524g.this.getActivity() != null) {
                    try {
                        ViewGroup viewGroup = (ViewGroup) C13524g.this.getActivity().getWindow().getDecorView();
                        if (C14445a.m66630J(viewGroup) && C14445a.m66643bA(C13524g.this.getActivity()) == viewGroup.getHeight()) {
                            C13524g.this.m62516mF();
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mF */
    public void m62516mF() {
        int i;
        if (getContext() == null) {
            return;
        }
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.f57954HC.mAdTemplate);
        if (C13497c.m62315A(adInfoM69168eO)) {
            i = C14385R.id.ksad_preload_right_container;
        } else {
            i = C14385R.id.ksad_preload_left_container;
        }
        m62514j(findViewById(i), m62517y(adInfoM69168eO));
        if (C13497c.m62315A(adInfoM69168eO)) {
            m62514j(findViewById(C14385R.id.ksad_splash_logo_container), C14445a.getStatusBarHeight(getActivity()) + C14445a.m66635a(getContext(), 12.0f));
            m62514j(findViewById(C14385R.id.ksad_splash_sound), C14445a.getStatusBarHeight(getActivity()) + C14445a.m66635a(getContext(), 32.0f));
            m62514j(findViewById(C14385R.id.ksad_skip_view_area), C14445a.getStatusBarHeight(getActivity()));
        }
    }

    /* JADX INFO: renamed from: y */
    private int m62517y(AdInfo adInfo) {
        int iM66635a;
        int statusBarHeight;
        if (C13497c.m62315A(adInfo)) {
            iM66635a = C14445a.m66635a(getActivity(), 32.0f);
            statusBarHeight = C14445a.getStatusBarHeight(getActivity());
        } else {
            iM66635a = C14445a.m66635a(getActivity(), 16.0f);
            statusBarHeight = C14445a.getStatusBarHeight(getActivity());
        }
        return iM66635a + statusBarHeight;
    }

    /* JADX INFO: renamed from: j */
    private static void m62514j(View view, int i) {
        if (view.getLayoutParams() instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            layoutParams.topMargin = i;
            view.setLayoutParams(layoutParams);
        } else if (view.getLayoutParams() instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view.getLayoutParams();
            layoutParams2.topMargin = i;
            view.setLayoutParams(layoutParams2);
        }
    }
}
