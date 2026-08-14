package com.smartdigimkt.p1385p3;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: com.smartdigimkt.p3.g */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18472g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bitmap f68285a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC18477l f68286b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f68287c;

    public RunnableC18472g(Bitmap bitmap, InterfaceC18477l interfaceC18477l, String str) {
        this.f68285a = bitmap;
        this.f68286b = interfaceC18477l;
        this.f68287c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap = this.f68285a;
        if (bitmap != null) {
            this.f68286b.mo76465a(this.f68287c, bitmap);
        } else {
            this.f68286b.mo76464a("Bitmap load fail");
        }
    }
}
