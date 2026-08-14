package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.sdk.basead.p1406ui.SplashEndCardView;
import com.smartdigimkt.sdk.basead.p1406ui.component.CTAButtonLayout;

/* JADX INFO: renamed from: com.smartdigimkt.r1.d6 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18603d6 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SplashEndCardView f68558a;

    public ViewOnClickListenerC18603d6(SplashEndCardView splashEndCardView) {
        this.f68558a = splashEndCardView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC18597d0 interfaceC18597d0;
        SplashEndCardView splashEndCardView = this.f68558a;
        AbstractC18075d abstractC18075d = splashEndCardView.f69070c;
        if (abstractC18075d != null) {
            if (abstractC18075d.f66883e == 0) {
                InterfaceC18597d0 interfaceC18597d02 = splashEndCardView.mListener;
                if (interfaceC18597d02 != null) {
                    interfaceC18597d02.mo77548a(22);
                    return;
                }
                return;
            }
            CTAButtonLayout cTAButtonLayout = splashEndCardView.f69465i;
            if (cTAButtonLayout == null || view != cTAButtonLayout || (interfaceC18597d0 = splashEndCardView.mListener) == null) {
                return;
            }
            interfaceC18597d0.mo77548a(22);
        }
    }
}
