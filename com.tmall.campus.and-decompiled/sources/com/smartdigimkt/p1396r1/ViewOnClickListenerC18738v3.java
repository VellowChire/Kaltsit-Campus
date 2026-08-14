package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView;
import com.smartdigimkt.sdk.basead.p1406ui.MraidEndCardView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.v3 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18738v3 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MraidEndCardView f68731a;

    public ViewOnClickListenerC18738v3(MraidEndCardView mraidEndCardView) {
        this.f68731a = mraidEndCardView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MraidEndCardView mraidEndCardView = this.f68731a;
        InterfaceC18752x3 interfaceC18752x3 = mraidEndCardView.f69313f;
        if (interfaceC18752x3 != null) {
            String str = mraidEndCardView.f69068a.f66780l;
            String str2 = BaseScreenATView.TAG;
            BaseScreenATView baseScreenATView = ((C18742w0) interfaceC18752x3).f68735a;
            baseScreenATView.f69039c.f66780l = str;
            baseScreenATView.mo77723a(1, 13);
        }
    }
}
