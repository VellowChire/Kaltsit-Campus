package com.unionpay;

/* JADX INFO: renamed from: com.unionpay.t */
/* JADX INFO: loaded from: classes8.dex */
final class C23873t implements InterfaceC23843ae {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ UPPayWapActivity f75433a;

    public C23873t(UPPayWapActivity uPPayWapActivity) {
        this.f75433a = uPPayWapActivity;
    }

    @Override // com.unionpay.InterfaceC23843ae
    /* JADX INFO: renamed from: a */
    public final void mo83186a(String str, InterfaceC23844af interfaceC23844af) {
        String strM83128a = UPPayAssistEx.m83128a(this.f75433a);
        if (interfaceC23844af != null) {
            interfaceC23844af.mo83185a(UPPayWapActivity.m83171b("0", "success", strM83128a));
        }
    }
}
