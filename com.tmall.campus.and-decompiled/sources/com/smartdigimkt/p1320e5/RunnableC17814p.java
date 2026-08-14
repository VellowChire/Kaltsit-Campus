package com.smartdigimkt.p1320e5;

import com.smartdigimkt.p1306c5.C17620a;
import com.smartdigimkt.p1440y2.C19229g;

/* JADX INFO: renamed from: com.smartdigimkt.e5.p */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17814p implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19229g f65930a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17620a f65931b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17815q f65932c;

    public RunnableC17814p(C17815q c17815q, C19229g c19229g, C17620a c17620a) {
        this.f65932c = c17815q;
        this.f65930a = c19229g;
        this.f65931b = c17620a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f65930a.m78219a(new C17813o(this));
    }
}
