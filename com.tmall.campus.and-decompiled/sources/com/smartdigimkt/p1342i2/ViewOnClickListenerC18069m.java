package com.smartdigimkt.p1342i2;

import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.TextView;
import com.smartdigimkt.p1330g2.C17963m;
import com.smartdigimkt.p1411t3.C18966d;
import com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask.QAIncentiveTaskView;

/* JADX INFO: renamed from: com.smartdigimkt.i2.m */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18069m implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ QAIncentiveTaskView f66727a;

    public ViewOnClickListenerC18069m(QAIncentiveTaskView qAIncentiveTaskView) {
        this.f66727a = qAIncentiveTaskView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        QAIncentiveTaskView qAIncentiveTaskView = this.f66727a;
        ((C17963m) qAIncentiveTaskView.f69809b).f66483a.f66490o = 1;
        if (qAIncentiveTaskView.f69824i != null) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.5f, 1.0f);
            alphaAnimation.setDuration(1000L);
            alphaAnimation.setAnimationListener(new AnimationAnimationListenerC18068l(this));
            TextView textView = this.f66727a.f69820e;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = this.f66727a.f69821f;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            TextView textView3 = this.f66727a.f69822g;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            this.f66727a.f69824i.setVisibility(0);
            this.f66727a.f69824i.startAnimation(alphaAnimation);
            C18966d c18966d = this.f66727a.f69808a;
            if (c18966d != null) {
                c18966d.m77885c();
            }
        }
    }
}
