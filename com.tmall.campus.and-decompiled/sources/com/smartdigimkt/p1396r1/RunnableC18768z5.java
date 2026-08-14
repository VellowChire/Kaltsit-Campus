package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import com.smartdigimkt.sdk.basead.p1406ui.WrapRoundImageView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.z5 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18768z5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WrapRoundImageView f68763a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Bitmap f68764b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18587b6 f68765c;

    public RunnableC18768z5(C18587b6 c18587b6, WrapRoundImageView wrapRoundImageView, Bitmap bitmap) {
        this.f68765c = c18587b6;
        this.f68763a = wrapRoundImageView;
        this.f68764b = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f68763a.setBitmapAndResize(this.f68764b, this.f68765c.f68543a.getWidth(), this.f68765c.f68543a.getHeight());
    }
}
