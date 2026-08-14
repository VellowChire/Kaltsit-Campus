package com.meishu.sdk.core.oaid.impl;

import com.meishu.sdk.core.oaid.InterfaceC15995a;
import com.meishu.sdk.core.oaid.InterfaceC15996b;
import com.meishu.sdk.core.oaid.OAIDException;
import com.meishu.sdk.core.utils.C16096l;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.d */
/* JADX INFO: compiled from: DefaultImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16003d implements InterfaceC15996b {
    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public void mo71758a(InterfaceC15995a interfaceC15995a) {
        if (interfaceC15995a == null) {
            return;
        }
        ((C16096l) interfaceC15995a).m71925a(new OAIDException("Unsupported"));
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public boolean mo71759a() {
        return false;
    }
}
