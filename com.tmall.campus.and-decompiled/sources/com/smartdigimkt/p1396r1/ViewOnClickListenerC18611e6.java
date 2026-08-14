package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.sdk.basead.p1406ui.SplashEndCardView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.e6 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18611e6 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SplashEndCardView f68569a;

    public ViewOnClickListenerC18611e6(SplashEndCardView splashEndCardView) {
        this.f68569a = splashEndCardView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC18597d0 interfaceC18597d0 = this.f68569a.mListener;
        if (interfaceC18597d0 instanceof C18574a1) {
            ((C18574a1) interfaceC18597d0).f68528a.mo77742a(1, true);
        }
    }
}
