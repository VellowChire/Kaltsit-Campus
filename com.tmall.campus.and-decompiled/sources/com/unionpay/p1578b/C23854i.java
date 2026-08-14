package com.unionpay.p1578b;

import com.unionpay.UPSEInfoResp;
import com.unionpay.tsmservice.p1579mi.mini.UPTsmAddonMini;
import com.unionpay.utils.C23900j;

/* JADX INFO: renamed from: com.unionpay.b.i */
/* JADX INFO: loaded from: classes8.dex */
final class C23854i implements UPTsmAddonMini.UPTsmConnectionListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C23852g f75404a;

    public C23854i(C23852g c23852g) {
        this.f75404a = c23852g;
    }

    @Override // com.unionpay.tsmservice.mi.mini.UPTsmAddonMini.UPTsmConnectionListener
    public final void onTsmConnected() {
        C23900j.m83306c("uppay", "mi TsmService connected.");
        this.f75404a.m83219b();
    }

    @Override // com.unionpay.tsmservice.mi.mini.UPTsmAddonMini.UPTsmConnectionListener
    public final void onTsmDisconnected() {
        C23900j.m83306c("uppay", "mi TsmService disconnected.");
        C23852g c23852g = this.f75404a;
        c23852g.m83212a(c23852g.f75396d, this.f75404a.f75397e, UPSEInfoResp.ERROR_NONE, "Tsm service disconnect");
    }
}
