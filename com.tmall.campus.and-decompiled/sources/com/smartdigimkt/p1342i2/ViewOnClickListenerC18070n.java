package com.smartdigimkt.p1342i2;

import android.view.View;
import android.widget.Toast;
import com.smartdigimkt.p1330g2.C17963m;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask.QAIncentiveTaskView;

/* JADX INFO: renamed from: com.smartdigimkt.i2.n */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18070n implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ QAIncentiveTaskView f66728a;

    public ViewOnClickListenerC18070n(QAIncentiveTaskView qAIncentiveTaskView) {
        this.f66728a = qAIncentiveTaskView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Toast.makeText(this.f66728a.getContext().getApplicationContext(), AbstractC19247k.m78322a(this.f66728a.getContext(), "myoffer_inctask_qa_toast_wrong", "string"), 1).show();
        InterfaceC18059c interfaceC18059c = this.f66728a.f69809b;
        if (interfaceC18059c != null) {
            C17963m c17963m = (C17963m) interfaceC18059c;
            c17963m.f66483a.f66490o = 2;
            c17963m.m76941a();
        }
    }
}
