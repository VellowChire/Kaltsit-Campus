package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.sdk.basead.p1406ui.BaseSplashATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.w1 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18743w1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseSplashATView f68736a;

    public ViewOnClickListenerC18743w1(BaseSplashATView baseSplashATView) {
        this.f68736a = baseSplashATView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BaseSplashATView baseSplashATView = this.f68736a;
        View view2 = baseSplashATView.f69049m;
        if (view2 == null || view2 != view) {
            baseSplashATView.mo77723a(1, 2);
        } else {
            baseSplashATView.mo77723a(1, 1);
        }
    }
}
