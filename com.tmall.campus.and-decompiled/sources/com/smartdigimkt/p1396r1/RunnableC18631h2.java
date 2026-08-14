package com.smartdigimkt.p1396r1;

import android.graphics.Rect;
import com.smartdigimkt.sdk.basead.p1406ui.CloseImageView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.h2 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18631h2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CloseImageView f68593a;

    public RunnableC18631h2(CloseImageView closeImageView) {
        this.f68593a = closeImageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f68593a.f69186b = new Rect();
        CloseImageView closeImageView = this.f68593a;
        closeImageView.getHitRect(closeImageView.f69186b);
        float fWidth = this.f68593a.f69186b.width();
        CloseImageView closeImageView2 = this.f68593a;
        int i = ((int) ((closeImageView2.f69185a - 1.0f) * fWidth)) / 2;
        float fHeight = closeImageView2.f69186b.height();
        CloseImageView closeImageView3 = this.f68593a;
        int i2 = ((int) ((closeImageView3.f69185a - 1.0f) * fHeight)) / 2;
        Rect rect = closeImageView3.f69186b;
        rect.top -= i2;
        rect.bottom += i2;
        rect.left -= i;
        rect.right += i;
    }
}
