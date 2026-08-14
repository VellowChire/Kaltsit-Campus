package com.smartdigimkt.p1396r1;

import android.widget.ImageView;
import com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.j1 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18646j1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseShakeView f68610a;

    public RunnableC18646j1(BaseShakeView baseShakeView) {
        this.f68610a = baseShakeView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImageView imageView = this.f68610a.f69138a;
        if (imageView == null || imageView.getWidth() <= 0 || this.f68610a.f69138a.getHeight() <= 0) {
            return;
        }
        int width = (int) (((double) this.f68610a.f69138a.getWidth()) * 0.8d);
        int height = (int) (((double) this.f68610a.f69138a.getHeight()) * 0.8d);
        this.f68610a.f69138a.setPivotX(width);
        this.f68610a.f69138a.setPivotY(height);
    }
}
