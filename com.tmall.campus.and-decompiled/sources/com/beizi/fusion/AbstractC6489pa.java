package com.beizi.fusion;

import android.content.Context;

/* JADX INFO: renamed from: com.beizi.fusion.pa */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6489pa extends C6223gb {

    /* JADX INFO: renamed from: c */
    private String f25778c;

    public AbstractC6489pa(Context context, boolean z) {
        super(context, z);
        this.f25778c = "101,1001";
    }

    /* JADX INFO: renamed from: a */
    public void m23766a(String str) {
        this.f25778c = str;
    }

    @Override // com.beizi.fusion.C6223gb
    /* JADX INFO: renamed from: a */
    public C6567s5 mo21479a(EnumC6206fm enumC6206fm, String str, InterfaceC6628ua interfaceC6628ua) {
        C6567s5 c6567s5Mo21479a = super.mo21479a(enumC6206fm, str, interfaceC6628ua);
        if (c6567s5Mo21479a == null) {
            return super.mo21479a(enumC6206fm, str, interfaceC6628ua);
        }
        c6567s5Mo21479a.m24428a("Accept-Encrypt", this.f25778c);
        return c6567s5Mo21479a;
    }
}
