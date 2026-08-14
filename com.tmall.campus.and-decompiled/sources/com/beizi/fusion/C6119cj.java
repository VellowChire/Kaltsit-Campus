package com.beizi.fusion;

import android.content.Context;

/* JADX INFO: renamed from: com.beizi.fusion.cj */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6119cj extends AbstractC6326k3 {
    public C6119cj(Context context) {
        this.f24826a = new C6147dj(context);
    }

    /* JADX INFO: renamed from: a */
    public void m20457a(InterfaceC6174ej interfaceC6174ej) {
        AbstractC6354l3 abstractC6354l3 = this.f24826a;
        if (abstractC6354l3 != null && (abstractC6354l3 instanceof C6147dj)) {
            ((C6147dj) abstractC6354l3).m20744a(interfaceC6174ej);
        }
    }

    @Override // com.beizi.fusion.AbstractC6326k3
    /* JADX INFO: renamed from: w */
    public void mo20142w() {
        AbstractC6354l3 abstractC6354l3 = this.f24826a;
        if (abstractC6354l3 == null) {
            return;
        }
        abstractC6354l3.m22653G();
    }

    /* JADX INFO: renamed from: a */
    public void m20456a(Context context) {
        AbstractC6354l3 abstractC6354l3 = this.f24826a;
        if (abstractC6354l3 != null && (abstractC6354l3 instanceof C6147dj)) {
            ((C6147dj) abstractC6354l3).m20743a(context);
        }
    }
}
