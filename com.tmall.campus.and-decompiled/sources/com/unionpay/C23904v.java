package com.unionpay;

import com.unionpay.utils.UPUtils;

/* JADX INFO: renamed from: com.unionpay.v */
/* JADX INFO: loaded from: classes8.dex */
final class C23904v implements InterfaceC23843ae {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ UPPayWapActivity f75496a;

    public C23904v(UPPayWapActivity uPPayWapActivity) {
        this.f75496a = uPPayWapActivity;
    }

    @Override // com.unionpay.InterfaceC23843ae
    /* JADX INFO: renamed from: a */
    public final void mo83186a(String str, InterfaceC23844af interfaceC23844af) {
        String strM83253a = UPUtils.m83253a(this.f75496a, str);
        if (interfaceC23844af != null) {
            interfaceC23844af.mo83185a(UPPayWapActivity.m83171b("0", "success", strM83253a));
        }
    }
}
