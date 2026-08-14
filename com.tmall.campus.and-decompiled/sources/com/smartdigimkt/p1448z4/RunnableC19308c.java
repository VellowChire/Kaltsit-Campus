package com.smartdigimkt.p1448z4;

import android.content.Context;
import android.graphics.Bitmap;
import com.smartdigimkt.p1435x3.C19202e;

/* JADX INFO: renamed from: com.smartdigimkt.z4.c */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19308c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f71132a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Bitmap f71133b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC19309d f71134c;

    public RunnableC19308c(Context context, Bitmap bitmap, InterfaceC19309d interfaceC19309d) {
        this.f71132a = context;
        this.f71133b = bitmap;
        this.f71134c = interfaceC19309d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C19202e.m78157a().m78162a(new RunnableC19307b(this, AbstractC19310e.m78411a(this.f71132a, this.f71133b)));
    }
}
