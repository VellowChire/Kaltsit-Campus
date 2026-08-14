package com.unionpay;

/* JADX INFO: renamed from: com.unionpay.x */
/* JADX INFO: loaded from: classes8.dex */
final class C23906x implements InterfaceC23843ae {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ UPPayWapActivity f75498a;

    public C23906x(UPPayWapActivity uPPayWapActivity) {
        this.f75498a = uPPayWapActivity;
    }

    @Override // com.unionpay.InterfaceC23843ae
    /* JADX INFO: renamed from: a */
    public final void mo83186a(String str, InterfaceC23844af interfaceC23844af) {
        UPPayWapActivity.m83168a(this.f75498a, Boolean.parseBoolean(str));
        if (interfaceC23844af != null) {
            interfaceC23844af.mo83185a(UPPayWapActivity.m83171b("0", "success", (String) null));
        }
    }
}
