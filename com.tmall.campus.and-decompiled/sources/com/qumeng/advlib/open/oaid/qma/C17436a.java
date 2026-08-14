package com.qumeng.advlib.open.oaid.qma;

import com.qumeng.advlib.open.oaid.InterfaceC17429a;
import com.qumeng.advlib.open.oaid.InterfaceC17430b;
import com.qumeng.advlib.open.oaid.OAIDException;

/* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qma.a */
/* JADX INFO: loaded from: classes6.dex */
class C17436a implements InterfaceC17430b {
    @Override // com.qumeng.advlib.open.oaid.InterfaceC17430b
    /* JADX INFO: renamed from: a */
    public void mo76411a(InterfaceC17429a interfaceC17429a) {
        if (interfaceC17429a == null) {
            return;
        }
        interfaceC17429a.mo76407a(new OAIDException("Unsupported"));
    }

    @Override // com.qumeng.advlib.open.oaid.InterfaceC17430b
    /* JADX INFO: renamed from: a */
    public boolean mo76412a() {
        return false;
    }
}
