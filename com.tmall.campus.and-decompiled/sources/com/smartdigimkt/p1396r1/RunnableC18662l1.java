package com.smartdigimkt.p1396r1;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.l1 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18662l1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseShakeView f68632a;

    public RunnableC18662l1(BaseShakeView baseShakeView) {
        this.f68632a = baseShakeView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseShakeView baseShakeView = this.f68632a;
        ImageView imageView = baseShakeView.f69138a;
        if (imageView != null) {
            Bitmap bitmap = baseShakeView.f69147j;
            if (bitmap != null) {
                imageView.setImageBitmap(bitmap);
            } else {
                imageView.setImageResource(AbstractC19247k.m78322a(baseShakeView.getContext(), "myoffer_shake_icon", "drawable"));
            }
        }
        BaseShakeView baseShakeView2 = this.f68632a;
        ImageView imageView2 = baseShakeView2.f69139b;
        if (imageView2 != null) {
            Bitmap bitmap2 = baseShakeView2.f69147j;
            if (bitmap2 != null) {
                imageView2.setImageBitmap(bitmap2);
            } else {
                imageView2.setImageResource(AbstractC19247k.m78322a(baseShakeView2.getContext(), "myoffer_shake_icon", "drawable"));
            }
        }
    }
}
