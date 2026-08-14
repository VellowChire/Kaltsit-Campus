package com.smartdigimkt.p1426w0;

import android.hardware.display.DisplayManager;

/* JADX INFO: renamed from: com.smartdigimkt.w0.h */
/* JADX INFO: loaded from: classes6.dex */
public final class C19154h implements DisplayManager.DisplayListener {

    /* JADX INFO: renamed from: a */
    public final DisplayManager f70558a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19156j f70559b;

    public C19154h(C19156j c19156j, DisplayManager displayManager) {
        this.f70559b = c19156j;
        this.f70558a = displayManager;
    }

    /* JADX INFO: renamed from: a */
    public final void m78096a() {
        this.f70558a.registerDisplayListener(this, null);
    }

    /* JADX INFO: renamed from: b */
    public final void m78097b() {
        this.f70558a.unregisterDisplayListener(this);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        if (i == 0) {
            this.f70559b.m78098a();
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
