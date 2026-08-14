package com.meishu.sdk.core.bquery;

import java.io.File;

/* JADX INFO: renamed from: com.meishu.sdk.core.bquery.d */
/* JADX INFO: compiled from: AbstractBQuery.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15945d implements InterfaceC15949h<File> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC15951j f59806a;

    public C15945d(AbstractC15946e abstractC15946e, InterfaceC15951j interfaceC15951j) {
        this.f59806a = interfaceC15951j;
    }

    @Override // com.meishu.sdk.core.bquery.InterfaceC15949h
    /* JADX INFO: renamed from: a */
    public void mo71665a(String str, File file, boolean z) {
        File file2 = file;
        InterfaceC15951j interfaceC15951j = this.f59806a;
        if (interfaceC15951j != null) {
            interfaceC15951j.onSuccess(str, file2);
        }
    }

    @Override // com.meishu.sdk.core.bquery.InterfaceC15949h
    public void onFail(int i, String str) {
        InterfaceC15951j interfaceC15951j = this.f59806a;
        if (interfaceC15951j != null) {
            interfaceC15951j.onFail(i, str);
        }
    }
}
