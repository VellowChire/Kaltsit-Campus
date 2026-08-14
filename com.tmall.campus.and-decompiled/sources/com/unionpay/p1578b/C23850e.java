package com.unionpay.p1578b;

import com.unionpay.UPSEInfoResp;
import com.unionpay.tsmservice.mini.UPTsmAddonMini;
import com.unionpay.utils.C23900j;

/* JADX INFO: renamed from: com.unionpay.b.e */
/* JADX INFO: loaded from: classes8.dex */
final class C23850e implements UPTsmAddonMini.UPTsmConnectionListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C23847b f75391a;

    public C23850e(C23847b c23847b) {
        this.f75391a = c23847b;
    }

    @Override // com.unionpay.tsmservice.mini.UPTsmAddonMini.UPTsmConnectionListener
    public final void onTsmConnected() {
        C23900j.m83306c("uppay", "TsmService connected.");
        this.f75391a.m83207b();
    }

    @Override // com.unionpay.tsmservice.mini.UPTsmAddonMini.UPTsmConnectionListener
    public final void onTsmDisconnected() {
        C23900j.m83306c("uppay", "TsmService disconnected.");
        C23847b c23847b = this.f75391a;
        c23847b.m83192a(c23847b.f75381d, this.f75391a.f75382e, UPSEInfoResp.ERROR_NONE, "Tsm service disconnect");
    }
}
