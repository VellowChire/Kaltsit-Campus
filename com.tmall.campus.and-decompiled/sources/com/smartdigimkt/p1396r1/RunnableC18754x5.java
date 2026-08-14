package com.smartdigimkt.p1396r1;

import android.util.Log;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.sdk.basead.p1406ui.SinglePictureBottomSlideSplashATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.x5 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18754x5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SinglePictureBottomSlideSplashATView f68748a;

    public RunnableC18754x5(SinglePictureBottomSlideSplashATView singlePictureBottomSlideSplashATView) {
        this.f68748a = singlePictureBottomSlideSplashATView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SinglePictureBottomSlideSplashATView singlePictureBottomSlideSplashATView = this.f68748a;
        if (singlePictureBottomSlideSplashATView.f69156I == null) {
            return;
        }
        int width = singlePictureBottomSlideSplashATView.getWidth();
        int height = this.f68748a.getHeight();
        int i = (int) (((double) this.f68748a.getResources().getDisplayMetrics().widthPixels) * 0.5d);
        int i2 = (int) (((double) this.f68748a.getResources().getDisplayMetrics().heightPixels) * 0.5d);
        if (width < i) {
            this.f68748a.m77781a(new C17633f(C4691b.f13856k, "Splash display width is less than 50% of screen width!"));
            Log.e("sdm", "Splash display width is less than 50% of screen width!");
        } else if (height >= i2) {
            this.f68748a.m77738j();
        } else {
            this.f68748a.m77781a(new C17633f(C4691b.f13856k, "Splash display height is less than 50% of screen height!"));
            Log.e("sdm", "Splash display height is less than 50% of screen height!");
        }
    }
}
