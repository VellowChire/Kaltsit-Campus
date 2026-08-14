package com.smartdigimkt.p1310d2;

import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.SwipeG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.c1 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC17658c1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SwipeG2CV2View f65482a;

    public ViewTreeObserverOnGlobalLayoutListenerC17658c1(SwipeG2CV2View swipeG2CV2View) {
        this.f65482a = swipeG2CV2View;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m76612a() {
        SwipeG2CV2View swipeG2CV2View = this.f65482a;
        int i = SwipeG2CV2View.SWIPE_TYPE_HORIZONTAL;
        swipeG2CV2View.m77832b();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        this.f65482a.f69750h.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        SwipeG2CV2View swipeG2CV2View = this.f65482a;
        int i = swipeG2CV2View.f69762t;
        if (i == 1 ? (imageView = swipeG2CV2View.f69758p) == null || imageView.getWidth() <= 0 : i == 2 ? (imageView2 = swipeG2CV2View.f69759q) == null || imageView2.getHeight() <= 0 : (imageView3 = swipeG2CV2View.f69760r) == null || imageView3.getWidth() <= 0 || (imageView4 = swipeG2CV2View.f69761s) == null || imageView4.getHeight() <= 0) {
            this.f65482a.f69750h.post(new Runnable() { // from class: com.smartdigimkt.d2.c1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m76612a();
                }
            });
        } else {
            this.f65482a.m77832b();
        }
    }
}
