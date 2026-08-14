package com.beizi.fusion;

import android.content.Context;

/* JADX INFO: renamed from: com.beizi.fusion.qq */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6533qq implements InterfaceC6816zd {

    /* JADX INFO: renamed from: a */
    private final Context f25964a;

    /* JADX INFO: renamed from: b */
    private Class f25965b;

    /* JADX INFO: renamed from: c */
    private Object f25966c;

    public C6533qq(Context context) {
        this.f25964a = context;
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            this.f25965b = cls;
            this.f25966c = cls.newInstance();
        } catch (Exception e) {
            AbstractC6007ak.m19535a(e);
        }
    }

    /* JADX INFO: renamed from: b */
    private String m24053b() {
        return (String) this.f25965b.getMethod("getOAID", Context.class).invoke(this.f25966c, this.f25964a);
    }

    @Override // com.beizi.fusion.InterfaceC6816zd
    /* JADX INFO: renamed from: a */
    public boolean mo19443a() {
        return this.f25966c != null;
    }

    @Override // com.beizi.fusion.InterfaceC6816zd
    /* JADX INFO: renamed from: a */
    public void mo19442a(InterfaceC6363lc interfaceC6363lc) {
        if (this.f25964a == null || interfaceC6363lc == null) {
            return;
        }
        if (this.f25965b == null || this.f25966c == null) {
            interfaceC6363lc.mo22725a(new C6665vj("Xiaomi IdProvider not exists"));
            return;
        }
        try {
            String strM24053b = m24053b();
            if (strM24053b == null || strM24053b.length() == 0) {
                throw new C6665vj("OAID query failed");
            }
            AbstractC6007ak.m19535a("OAID query success: " + strM24053b);
            interfaceC6363lc.mo22726a(strM24053b);
        } catch (Exception e) {
            AbstractC6007ak.m19535a(e);
            interfaceC6363lc.mo22725a(e);
        }
    }
}
