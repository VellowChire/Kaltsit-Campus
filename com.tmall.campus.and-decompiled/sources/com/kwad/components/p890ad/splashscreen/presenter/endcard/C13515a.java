package com.kwad.components.p890ad.splashscreen.presenter.endcard;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.ViewGroup;
import android.widget.TextView;
import com.kwad.components.p890ad.splashscreen.presenter.C13514e;
import com.kwad.sdk.C14385R;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.endcard.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13515a extends C13514e {

    /* JADX INFO: renamed from: JH */
    private AnimatorSet f57967JH;

    /* JADX INFO: renamed from: JI */
    private TextView f57968JI;

    /* JADX INFO: renamed from: JJ */
    private ViewGroup f57969JJ;

    /* JADX INFO: renamed from: JK */
    private ViewGroup f57970JK;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        initView();
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        m62468nk();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        AnimatorSet animatorSet = this.f57967JH;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    /* JADX INFO: renamed from: nk */
    private void m62468nk() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f57970JK, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f57968JI, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f57969JJ, "scaleX", 0.8f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f57969JJ, "scaleY", 0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f57967JH = animatorSet;
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        this.f57967JH.setDuration(300L);
        this.f57967JH.start();
    }

    private void initView() {
        this.f57968JI = (TextView) findViewById(C14385R.id.ksad_ad_developer_text);
        this.f57969JJ = (ViewGroup) findViewById(C14385R.id.ksad_splash_end_card_native_view);
        this.f57970JK = (ViewGroup) findViewById(C14385R.id.ksad_splash_end_card_native_dialog_root);
    }
}
