package com.smartdigimkt.p1415u1;

import android.view.animation.Animation;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.WebLandpagePlayerView;
import com.smartdigimkt.sdk.basead.p1406ui.web.BaseWebView;

/* JADX INFO: renamed from: com.smartdigimkt.u1.q */
/* JADX INFO: loaded from: classes6.dex */
public final class AnimationAnimationListenerC19017q implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WebLandpagePlayerView f70165a;

    public AnimationAnimationListenerC19017q(WebLandpagePlayerView webLandpagePlayerView) {
        this.f70165a = webLandpagePlayerView;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        BaseWebView baseWebView = this.f70165a.f69538F;
        if (baseWebView != null) {
            baseWebView.setVisibility(0);
        }
    }
}
