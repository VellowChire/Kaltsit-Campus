package com.amap.api.col.p094s;

/* JADX INFO: renamed from: com.amap.api.col.s.ep */
/* JADX INFO: compiled from: UpdateStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4239ep {

    /* JADX INFO: renamed from: c */
    public AbstractC4239ep f8943c;

    /* JADX INFO: renamed from: a */
    public abstract boolean mo6553a();

    public AbstractC4239ep() {
    }

    public AbstractC4239ep(AbstractC4239ep abstractC4239ep) {
        this.f8943c = abstractC4239ep;
    }

    /* JADX INFO: renamed from: a */
    public void mo6557a(boolean z) {
        AbstractC4239ep abstractC4239ep = this.f8943c;
        if (abstractC4239ep != null) {
            abstractC4239ep.mo6557a(z);
        }
    }

    /* JADX INFO: renamed from: b */
    public int mo6556b() {
        AbstractC4239ep abstractC4239ep = this.f8943c;
        return Math.min(Integer.MAX_VALUE, abstractC4239ep != null ? abstractC4239ep.mo6556b() : Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: a */
    public void mo6554a(int i) {
        AbstractC4239ep abstractC4239ep = this.f8943c;
        if (abstractC4239ep != null) {
            abstractC4239ep.mo6554a(i);
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m6558c() {
        AbstractC4239ep abstractC4239ep = this.f8943c;
        if (abstractC4239ep == null || abstractC4239ep.m6558c()) {
            return mo6553a();
        }
        return false;
    }
}
