package com.ubix.ssp.p1504ad.p1509e.p1520r;

import com.anythink.china.p097a.C4422c;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.r.i */
/* JADX INFO: loaded from: classes7.dex */
public final class C23218i extends C23210a implements Cloneable {

    /* JADX INFO: renamed from: j */
    boolean f72455j;

    public C23218i(String str) {
        this.f72397a = str;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C23218i clone() {
        try {
            return (C23218i) super.clone();
        } catch (CloneNotSupportedException e) {
            C23217h.m79522a(e);
            return this;
        }
    }

    /* JADX INFO: renamed from: a */
    public C23218i m79531a(int i) {
        this.f72400d = Math.max(1, i);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C23218i m79532a(long j) {
        this.f72401e = Math.max(C4422c.f10209y, j);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C23218i m79533a(boolean z) {
        this.f72403g = z;
        this.f72455j = true;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C23218i m79534b() {
        this.f72398b = true;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C23218i m79535b(int i) {
        this.f72399c = Math.max(5, i);
        return this;
    }
}
