package com.unionpay;

import com.unionpay.utils.UPUtils;

/* JADX INFO: renamed from: com.unionpay.w */
/* JADX INFO: loaded from: classes8.dex */
final class C23905w implements InterfaceC23843ae {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ UPPayWapActivity f75497a;

    public C23905w(UPPayWapActivity uPPayWapActivity) {
        this.f75497a = uPPayWapActivity;
    }

    @Override // com.unionpay.InterfaceC23843ae
    /* JADX INFO: renamed from: a */
    public final void mo83186a(String str, InterfaceC23844af interfaceC23844af) {
        UPUtils.m83261b(this.f75497a, str);
        if (interfaceC23844af != null) {
            interfaceC23844af.mo83185a(UPPayWapActivity.m83171b("0", "success", (String) null));
        }
    }
}
