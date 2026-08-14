package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1423v3.AbstractC19107d;

/* JADX INFO: renamed from: com.smartdigimkt.r1.l3 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18664l3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bitmap f68636a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18680n3 f68637b;

    public RunnableC18664l3(C18680n3 c18680n3, Bitmap bitmap) {
        this.f68637b = c18680n3;
        this.f68636a = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int width = this.f68637b.f68659a.getWidth();
        int height = this.f68637b.f68659a.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        int[] iArrM78053a = AbstractC19107d.m78053a(width, height, this.f68636a.getWidth() / this.f68636a.getHeight());
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f68637b.f68659a.f69286n.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = iArrM78053a[0];
            layoutParams.height = iArrM78053a[1];
            layoutParams.addRule(13);
            this.f68637b.f68659a.f69286n.setLayoutParams(layoutParams);
        }
    }
}
