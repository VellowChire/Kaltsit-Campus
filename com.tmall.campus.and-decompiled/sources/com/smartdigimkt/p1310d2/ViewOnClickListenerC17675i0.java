package com.smartdigimkt.p1310d2;

import android.view.View;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.JumpConfirmG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.i0 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC17675i0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ JumpConfirmG2CV2View f65519a;

    public ViewOnClickListenerC17675i0(JumpConfirmG2CV2View jumpConfirmG2CV2View) {
        this.f65519a = jumpConfirmG2CV2View;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC17953e interfaceC17953e = this.f65519a.f69657e;
        if (interfaceC17953e != null) {
            interfaceC17953e.mo76567a(11, 19);
        }
    }
}
