package com.smartdigimkt.p1342i2;

import android.view.animation.Animation;
import com.smartdigimkt.p1330g2.C17963m;
import com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask.QAIncentiveTaskView;

/* JADX INFO: renamed from: com.smartdigimkt.i2.l */
/* JADX INFO: loaded from: classes6.dex */
public final class AnimationAnimationListenerC18068l implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewOnClickListenerC18069m f66726a;

    public AnimationAnimationListenerC18068l(ViewOnClickListenerC18069m viewOnClickListenerC18069m) {
        this.f66726a = viewOnClickListenerC18069m;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        QAIncentiveTaskView qAIncentiveTaskView = this.f66726a.f66727a;
        ((C17963m) qAIncentiveTaskView.f69809b).m76942a(qAIncentiveTaskView.f69825j);
        ((C17963m) this.f66726a.f66727a.f69809b).m76941a();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
