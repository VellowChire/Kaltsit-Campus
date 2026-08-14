package com.meishu.sdk.core.bquery;

import com.meishu.sdk.core.safe.RunnableC16036l;
import java.io.File;

/* JADX INFO: renamed from: com.meishu.sdk.core.bquery.a */
/* JADX INFO: compiled from: AbstractBQuery.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15942a extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC15949h f59801a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f59802b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ File f59803c;

    public C15942a(AbstractC15946e abstractC15946e, InterfaceC15949h interfaceC15949h, String str, File file) {
        this.f59801a = interfaceC15949h;
        this.f59802b = str;
        this.f59803c = file;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        InterfaceC15949h interfaceC15949h = this.f59801a;
        if (interfaceC15949h != null) {
            interfaceC15949h.mo71665a(this.f59802b, this.f59803c, true);
        }
    }
}
