package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import com.smartdigimkt.sdk.basead.p1406ui.WrapRoundImageView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.u5 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18733u5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WrapRoundImageView f68726a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Bitmap f68727b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18747w5 f68728c;

    public RunnableC18733u5(C18747w5 c18747w5, WrapRoundImageView wrapRoundImageView, Bitmap bitmap) {
        this.f68728c = c18747w5;
        this.f68726a = wrapRoundImageView;
        this.f68727b = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f68726a.setBitmapAndResize(this.f68727b, this.f68728c.f68742a.getWidth(), this.f68728c.f68742a.getHeight());
    }
}
