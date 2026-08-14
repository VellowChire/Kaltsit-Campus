package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.sdk.basead.p1406ui.EndCardView;
import com.smartdigimkt.sdk.basead.p1406ui.ScanningAnimButton;

/* JADX INFO: renamed from: com.smartdigimkt.r1.i2 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18639i2 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ EndCardView f68603a;

    public ViewOnClickListenerC18639i2(EndCardView endCardView) {
        this.f68603a = endCardView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC18597d0 interfaceC18597d0;
        EndCardView endCardView = this.f68603a;
        AbstractC18075d abstractC18075d = endCardView.f69070c;
        if (abstractC18075d != null) {
            if (abstractC18075d.f66883e == 0) {
                int i = view != endCardView.f69220i ? 7 : 6;
                InterfaceC18597d0 interfaceC18597d02 = endCardView.mListener;
                if (interfaceC18597d02 != null) {
                    interfaceC18597d02.mo77548a(i);
                    return;
                }
                return;
            }
            ScanningAnimButton scanningAnimButton = endCardView.f69220i;
            if (scanningAnimButton == null || view != scanningAnimButton || scanningAnimButton.getVisibility() != 0 || (interfaceC18597d0 = this.f68603a.mListener) == null) {
                return;
            }
            interfaceC18597d0.mo77548a(6);
        }
    }
}
