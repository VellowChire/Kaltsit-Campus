package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.sdk.basead.p1406ui.FullScreenHeaderPanelView;
import com.smartdigimkt.sdk.basead.p1406ui.ScanningAnimButton;

/* JADX INFO: renamed from: com.smartdigimkt.r1.t2 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18723t2 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FullScreenHeaderPanelView f68716a;

    public ViewOnClickListenerC18723t2(FullScreenHeaderPanelView fullScreenHeaderPanelView) {
        this.f68716a = fullScreenHeaderPanelView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC18737v2 interfaceC18737v2;
        FullScreenHeaderPanelView fullScreenHeaderPanelView = this.f68716a;
        AbstractC18075d abstractC18075d = fullScreenHeaderPanelView.f69240h;
        if (abstractC18075d != null) {
            if (abstractC18075d.f66883e != 1) {
                InterfaceC18737v2 interfaceC18737v22 = fullScreenHeaderPanelView.f69241i;
                if (interfaceC18737v22 != null) {
                    ((C18716s2) interfaceC18737v22).f68705a.mo77723a(1, 23);
                    return;
                }
                return;
            }
            ScanningAnimButton scanningAnimButton = fullScreenHeaderPanelView.f69236d;
            if (scanningAnimButton == null || view != scanningAnimButton || (interfaceC18737v2 = fullScreenHeaderPanelView.f69241i) == null) {
                return;
            }
            ((C18716s2) interfaceC18737v2).f68705a.mo77723a(1, 23);
        }
    }
}
