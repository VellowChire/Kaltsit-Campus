package com.smartdigimkt.p1396r1;

import android.view.View;
import android.view.animation.Animation;
import com.smartdigimkt.sdk.basead.p1406ui.FullScreenATView;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.p2 */
/* JADX INFO: loaded from: classes6.dex */
public final class AnimationAnimationListenerC18695p2 implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f68675a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FullScreenATView f68676b;

    public AnimationAnimationListenerC18695p2(FullScreenATView fullScreenATView, BasePlayerView basePlayerView) {
        this.f68676b = fullScreenATView;
        this.f68675a = basePlayerView;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        View view = this.f68675a;
        if (view != null) {
            view.post(new RunnableC18687o2(this));
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
