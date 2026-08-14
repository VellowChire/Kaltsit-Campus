package com.beizi.fusion;

import android.content.Context;

/* JADX INFO: renamed from: com.beizi.fusion.bg */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6088bg extends AbstractC6326k3 {
    public C6088bg(Context context, boolean z) {
        this.f24826a = new C6006aj(context);
    }

    /* JADX INFO: renamed from: a */
    public void m20141a(AbstractC6480p1 abstractC6480p1) {
        AbstractC6354l3 abstractC6354l3 = this.f24826a;
        if (abstractC6354l3 != null && (abstractC6354l3 instanceof C6006aj)) {
            ((C6006aj) abstractC6354l3).m19531a(abstractC6480p1);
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
    public void m20140a(Context context) {
        AbstractC6354l3 abstractC6354l3 = this.f24826a;
        if (abstractC6354l3 != null && (abstractC6354l3 instanceof C6006aj)) {
            ((C6006aj) abstractC6354l3).m19530a(context);
        }
    }
}
