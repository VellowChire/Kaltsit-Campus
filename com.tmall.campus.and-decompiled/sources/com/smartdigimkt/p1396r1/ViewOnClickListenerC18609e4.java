package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView;
import com.smartdigimkt.sdk.basead.p1406ui.PanelView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.e4 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18609e4 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PanelView f68566a;

    public ViewOnClickListenerC18609e4(PanelView panelView) {
        this.f68566a = panelView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC18657k4 interfaceC18657k4;
        PanelView panelView = this.f68566a;
        AbstractC18075d abstractC18075d = panelView.f69335j;
        if (abstractC18075d != null) {
            if (abstractC18075d.f66883e == 1) {
                if (view != panelView.f69331f || (interfaceC18657k4 = panelView.f69333h) == null) {
                    return;
                }
                interfaceC18657k4.mo77567a(1, 1);
                return;
            }
            InterfaceC18657k4 interfaceC18657k42 = panelView.f69333h;
            if (interfaceC18657k42 != null) {
                if (view == panelView.f69331f) {
                    interfaceC18657k42.mo77567a(1, 1);
                    return;
                }
                BaseShakeView baseShakeView = panelView.f69332g;
                if (baseShakeView == null || view != baseShakeView) {
                    interfaceC18657k42.mo77567a(1, 2);
                } else {
                    interfaceC18657k42.mo77567a(1, 11);
                }
            }
        }
    }
}
