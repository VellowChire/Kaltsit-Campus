package com.smartdigimkt.p1342i2;

import android.view.View;
import com.smartdigimkt.p1330g2.C17963m;
import com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask.QAIncentiveTaskView;

/* JADX INFO: renamed from: com.smartdigimkt.i2.o */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18071o implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ QAIncentiveTaskView f66729a;

    public ViewOnClickListenerC18071o(QAIncentiveTaskView qAIncentiveTaskView) {
        this.f66729a = qAIncentiveTaskView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC18059c interfaceC18059c = this.f66729a.f69809b;
        if (interfaceC18059c != null) {
            ((C17963m) interfaceC18059c).m76941a();
        }
    }
}
