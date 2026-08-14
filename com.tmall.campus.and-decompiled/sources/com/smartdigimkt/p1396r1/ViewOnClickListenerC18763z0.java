package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.z0 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18763z0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseSdkSplashATView f68759a;

    public ViewOnClickListenerC18763z0(BaseSdkSplashATView baseSdkSplashATView) {
        this.f68759a = baseSdkSplashATView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BaseSdkSplashATView baseSdkSplashATView = this.f68759a;
        AbstractC18075d abstractC18075d = baseSdkSplashATView.f69038b.f66605r;
        if (abstractC18075d == null || abstractC18075d.f66883e != 0) {
            return;
        }
        baseSdkSplashATView.mo77723a(1, 3);
    }
}
