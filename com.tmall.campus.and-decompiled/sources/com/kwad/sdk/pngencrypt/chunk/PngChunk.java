package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.C15512k;

/* JADX INFO: loaded from: classes5.dex */
public abstract class PngChunk {
    protected final C15512k bkK;
    public final boolean blK;
    public final boolean blL;
    public final boolean blM;
    protected C15485d blN;
    private boolean blO = false;
    protected int blP = -1;

    /* JADX INFO: renamed from: id */
    public final String f59701id;

    /* JADX INFO: renamed from: a */
    public abstract void mo70511a(C15485d c15485d);

    public enum ChunkOrderingConstraint {
        NONE,
        BEFORE_PLTE_AND_IDAT,
        AFTER_PLTE_BEFORE_IDAT,
        AFTER_PLTE_BEFORE_IDAT_PLTE_REQUIRED,
        BEFORE_IDAT,
        AFTER_IDAT,
        NA;

        public final boolean mustGoBeforePLTE() {
            return this == BEFORE_PLTE_AND_IDAT;
        }

        public final boolean mustGoBeforeIDAT() {
            return this == BEFORE_IDAT || this == BEFORE_PLTE_AND_IDAT || this == AFTER_PLTE_BEFORE_IDAT;
        }

        public final boolean mustGoAfterPLTE() {
            return this == AFTER_PLTE_BEFORE_IDAT || this == AFTER_PLTE_BEFORE_IDAT_PLTE_REQUIRED;
        }

        public final boolean mustGoAfterIDAT() {
            return this == AFTER_IDAT;
        }

        public final boolean isOk(int i, boolean z) {
            if (this == NONE) {
                return true;
            }
            return this == BEFORE_IDAT ? i < 4 : this == BEFORE_PLTE_AND_IDAT ? i < 2 : this == AFTER_PLTE_BEFORE_IDAT ? z ? i < 4 : i < 4 && i > 2 : this == AFTER_IDAT && i > 4;
        }
    }

    public PngChunk(String str, C15512k c15512k) {
        this.f59701id = str;
        this.bkK = c15512k;
        this.blK = C15483b.m70524hq(str);
        this.blL = C15483b.m70525hr(str);
        this.blM = C15483b.m70526hs(str);
    }

    /* JADX INFO: renamed from: fu */
    public final void m70513fu(int i) {
        this.blP = i;
    }

    /* JADX INFO: renamed from: b */
    public final void m70512b(C15485d c15485d) {
        this.blN = c15485d;
    }

    /* JADX INFO: renamed from: Tr */
    private int m70510Tr() {
        C15485d c15485d = this.blN;
        if (c15485d != null) {
            return c15485d.len;
        }
        return -1;
    }

    /* JADX INFO: renamed from: Tp */
    private long m70509Tp() {
        C15485d c15485d = this.blN;
        if (c15485d != null) {
            return c15485d.m70533Tp();
        }
        return -1L;
    }

    public String toString() {
        return "chunk id= " + this.f59701id + " (len=" + m70510Tr() + " offset=" + m70509Tp() + ")";
    }
}
