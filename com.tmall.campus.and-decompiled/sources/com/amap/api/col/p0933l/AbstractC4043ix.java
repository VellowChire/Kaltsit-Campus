package com.amap.api.col.p0933l;

/* JADX INFO: renamed from: com.amap.api.col.3l.ix */
/* JADX INFO: compiled from: UpdateStrategy.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4043ix {

    /* JADX INFO: renamed from: c */
    public AbstractC4043ix f7454c;

    /* JADX INFO: renamed from: c */
    public abstract boolean mo4682c();

    public AbstractC4043ix() {
    }

    public AbstractC4043ix(AbstractC4043ix abstractC4043ix) {
        this.f7454c = abstractC4043ix;
    }

    /* JADX INFO: renamed from: a_ */
    public void mo5114a_(boolean z) {
        AbstractC4043ix abstractC4043ix = this.f7454c;
        if (abstractC4043ix != null) {
            abstractC4043ix.mo5114a_(z);
        }
    }

    /* JADX INFO: renamed from: a */
    public int mo4678a() {
        AbstractC4043ix abstractC4043ix = this.f7454c;
        return Math.min(Integer.MAX_VALUE, abstractC4043ix != null ? abstractC4043ix.mo4678a() : Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: a_ */
    public void mo5113a_(int i) {
        AbstractC4043ix abstractC4043ix = this.f7454c;
        if (abstractC4043ix != null) {
            abstractC4043ix.mo5113a_(i);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m5115d() {
        AbstractC4043ix abstractC4043ix = this.f7454c;
        if (abstractC4043ix == null || abstractC4043ix.m5115d()) {
            return mo4682c();
        }
        return false;
    }
}
