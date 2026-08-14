package com.smartdigimkt.p1396r1;

import android.graphics.Rect;
import com.smartdigimkt.sdk.basead.p1406ui.CloseFrameLayout;

/* JADX INFO: renamed from: com.smartdigimkt.r1.g2 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18623g2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CloseFrameLayout f68583a;

    public RunnableC18623g2(CloseFrameLayout closeFrameLayout) {
        this.f68583a = closeFrameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f68583a.f69177b = new Rect();
        CloseFrameLayout closeFrameLayout = this.f68583a;
        closeFrameLayout.getHitRect(closeFrameLayout.f69177b);
        float fWidth = this.f68583a.f69177b.width();
        CloseFrameLayout closeFrameLayout2 = this.f68583a;
        int i = ((int) ((closeFrameLayout2.f69176a - 1.0f) * fWidth)) / 2;
        float fHeight = closeFrameLayout2.f69177b.height();
        CloseFrameLayout closeFrameLayout3 = this.f68583a;
        int i2 = ((int) ((closeFrameLayout3.f69176a - 1.0f) * fHeight)) / 2;
        Rect rect = closeFrameLayout3.f69177b;
        rect.top -= i2;
        rect.bottom += i2;
        rect.left -= i;
        rect.right += i;
    }
}
