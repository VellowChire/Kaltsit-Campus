package com.kwad.components.core.video;

/* JADX INFO: renamed from: com.kwad.components.core.video.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C14003d {
    private boolean anq = false;
    private boolean anr = false;
    private boolean ans = false;
    private boolean ant = false;
    private boolean anu = false;
    private int anv = -1;

    /* JADX INFO: renamed from: xw */
    public final boolean m64875xw() {
        return this.anv > 0;
    }

    /* JADX INFO: renamed from: cb */
    public final void m64871cb(int i) {
        this.anv = i;
    }

    /* JADX INFO: renamed from: xx */
    public final int m64876xx() {
        return this.anv;
    }

    /* JADX INFO: renamed from: xy */
    public final boolean m64877xy() {
        return this.anq;
    }

    public final void setForce(boolean z) {
        this.anq = z;
    }

    /* JADX INFO: renamed from: xz */
    public final boolean m64878xz() {
        return this.anr;
    }

    public final void setAd(boolean z) {
        this.anr = z;
    }

    /* JADX INFO: renamed from: xA */
    public final boolean m64872xA() {
        return this.ans;
    }

    /* JADX INFO: renamed from: bh */
    public final void m64870bh(boolean z) {
        this.ans = z;
    }

    /* JADX INFO: renamed from: xB */
    public final boolean m64873xB() {
        return this.ant;
    }

    public final void setHorizontalVideo(boolean z) {
        this.ant = z;
    }

    /* JADX INFO: renamed from: xC */
    public final boolean m64874xC() {
        return this.anu;
    }

    public final void setFillXY(boolean z) {
        this.anu = z;
    }
}
