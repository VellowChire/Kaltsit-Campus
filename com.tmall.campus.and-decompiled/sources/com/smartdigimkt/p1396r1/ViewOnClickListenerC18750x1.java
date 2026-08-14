package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.sdk.basead.p1406ui.BaseSplashATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.x1 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18750x1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseSplashATView f68745a;

    public ViewOnClickListenerC18750x1(BaseSplashATView baseSplashATView) {
        this.f68745a = baseSplashATView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BaseSplashATView baseSplashATView = this.f68745a;
        if (baseSplashATView.f69038b.f66605r.f66901k == 0 || baseSplashATView.f69170W) {
            baseSplashATView.mo77742a(1, true);
        }
    }
}
