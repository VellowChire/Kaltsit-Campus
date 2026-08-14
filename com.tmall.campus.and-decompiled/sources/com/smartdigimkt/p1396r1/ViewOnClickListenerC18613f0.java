package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.p1341i1.AbstractC18053r;
import com.smartdigimkt.p1341i1.C18051p;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.sdk.basead.p1406ui.BaseMediaATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.f0 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC18613f0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseMediaATView f68571a;

    public ViewOnClickListenerC18613f0(BaseMediaATView baseMediaATView) {
        this.f68571a = baseMediaATView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC18164a interfaceC18164a;
        AbstractC18053r abstractC18053r = this.f68571a.f69075d;
        if (abstractC18053r == null || (interfaceC18164a = ((C18051p) abstractC18053r).f66697b.f66705e) == null) {
            return;
        }
        interfaceC18164a.onAdClosed();
    }
}
