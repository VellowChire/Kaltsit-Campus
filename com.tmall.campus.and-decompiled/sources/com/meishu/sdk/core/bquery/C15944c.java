package com.meishu.sdk.core.bquery;

import java.io.File;

/* JADX INFO: renamed from: com.meishu.sdk.core.bquery.c */
/* JADX INFO: compiled from: AbstractBQuery.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15944c implements InterfaceC15949h<File> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC15949h f59805a;

    public C15944c(AbstractC15946e abstractC15946e, InterfaceC15949h interfaceC15949h) {
        this.f59805a = interfaceC15949h;
    }

    @Override // com.meishu.sdk.core.bquery.InterfaceC15949h
    /* JADX INFO: renamed from: a */
    public void mo71665a(String str, File file, boolean z) {
        File file2 = file;
        InterfaceC15949h interfaceC15949h = this.f59805a;
        if (interfaceC15949h != null) {
            interfaceC15949h.mo71665a(str, file2, z);
        }
    }

    @Override // com.meishu.sdk.core.bquery.InterfaceC15949h
    public void onFail(int i, String str) {
        InterfaceC15949h interfaceC15949h = this.f59805a;
        if (interfaceC15949h != null) {
            interfaceC15949h.onFail(i, str);
        }
    }
}
