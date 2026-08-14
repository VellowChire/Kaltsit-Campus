package com.kwad.components.core.p1033r;

/* JADX INFO: renamed from: com.kwad.components.core.r.a */
/* JADX INFO: loaded from: classes5.dex */
public class C13935a {
    private static volatile C13935a akF;
    private int aev;
    private int akG;
    private boolean akH;
    private boolean akI;
    private int akJ;
    private boolean akK;

    private C13935a() {
    }

    /* JADX INFO: renamed from: wm */
    public static C13935a m64598wm() {
        if (akF == null) {
            synchronized (C13935a.class) {
                try {
                    if (akF == null) {
                        akF = new C13935a();
                    }
                } finally {
                }
            }
        }
        return akF;
    }

    /* JADX INFO: renamed from: wn */
    public final int m64605wn() {
        return this.akG;
    }

    /* JADX INFO: renamed from: bU */
    public final void m64599bU(int i) {
        this.akG = i;
    }

    /* JADX INFO: renamed from: wo */
    public final boolean m64606wo() {
        return this.akH;
    }

    /* JADX INFO: renamed from: ba */
    public final void m64602ba(boolean z) {
        this.akH = true;
    }

    /* JADX INFO: renamed from: wp */
    public final boolean m64607wp() {
        return this.akI;
    }

    /* JADX INFO: renamed from: bb */
    public final void m64603bb(boolean z) {
        this.akI = z;
    }

    /* JADX INFO: renamed from: wq */
    public final boolean m64608wq() {
        int i = this.akJ;
        return i == 1 || i == 3;
    }

    /* JADX INFO: renamed from: bV */
    public final void m64600bV(int i) {
        this.akJ = i;
    }

    /* JADX INFO: renamed from: wr */
    public final int m64609wr() {
        return this.akJ;
    }

    /* JADX INFO: renamed from: ws */
    public final boolean m64610ws() {
        return this.akK;
    }

    /* JADX INFO: renamed from: bc */
    public final void m64604bc(boolean z) {
        this.akK = z;
    }

    /* JADX INFO: renamed from: wt */
    public final int m64611wt() {
        return this.aev;
    }

    /* JADX INFO: renamed from: bW */
    public final void m64601bW(int i) {
        this.aev = i;
    }

    public final void clear() {
        this.akI = false;
        this.akH = false;
        this.akJ = 0;
        this.akK = false;
        this.akG = -1;
        this.aev = 0;
    }
}
