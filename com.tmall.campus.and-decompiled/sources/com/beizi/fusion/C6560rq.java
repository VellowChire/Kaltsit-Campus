package com.beizi.fusion;

import android.content.Context;

/* JADX INFO: renamed from: com.beizi.fusion.rq */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6560rq implements InterfaceC6001ae {

    /* JADX INFO: renamed from: a */
    private final Context f26232a;

    /* JADX INFO: renamed from: b */
    private Class f26233b;

    /* JADX INFO: renamed from: c */
    private Object f26234c;

    public C6560rq(Context context) {
        this.f26232a = context;
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            this.f26233b = cls;
            this.f26234c = cls.newInstance();
        } catch (Exception e) {
            AbstractC6092bk.m20226a(e);
        }
    }

    /* JADX INFO: renamed from: b */
    private String m24337b() {
        return (String) this.f26233b.getMethod("getOAID", Context.class).invoke(this.f26234c, this.f26232a);
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public boolean mo19516a() {
        return this.f26234c != null;
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public void mo19515a(InterfaceC6391mc interfaceC6391mc) {
        if (this.f26232a == null || interfaceC6391mc == null) {
            return;
        }
        if (this.f26233b == null || this.f26234c == null) {
            interfaceC6391mc.mo23004a(new C6738wj("Xiaomi IdProvider not exists"));
            return;
        }
        try {
            String strM24337b = m24337b();
            if (strM24337b == null || strM24337b.length() == 0) {
                throw new C6738wj("OAID query failed");
            }
            AbstractC6092bk.m20226a("OAID query success: " + strM24337b);
            interfaceC6391mc.mo23005a(strM24337b);
        } catch (Exception e) {
            AbstractC6092bk.m20226a(e);
            interfaceC6391mc.mo23004a(e);
        }
    }
}
