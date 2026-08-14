package com.smartdigimkt.p1396r1;

import android.util.Log;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.sdk.basead.p1406ui.SinglePictureSplashATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.c6 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18595c6 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SinglePictureSplashATView f68551a;

    public RunnableC18595c6(SinglePictureSplashATView singlePictureSplashATView) {
        this.f68551a = singlePictureSplashATView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SinglePictureSplashATView singlePictureSplashATView = this.f68551a;
        if (singlePictureSplashATView.f69156I == null) {
            return;
        }
        int width = singlePictureSplashATView.getWidth();
        int height = this.f68551a.getHeight();
        int i = (int) (((double) this.f68551a.getResources().getDisplayMetrics().widthPixels) * 0.5d);
        int i2 = (int) (((double) this.f68551a.getResources().getDisplayMetrics().heightPixels) * 0.5d);
        if (width < i) {
            this.f68551a.m77781a(new C17633f(C4691b.f13856k, "Splash display width is less than 50% of screen width!"));
            Log.e("sdm", "Splash display width is less than 50% of screen width!");
        } else if (height < i2) {
            this.f68551a.m77781a(new C17633f(C4691b.f13856k, "Splash display height is less than 50% of screen height!"));
            Log.e("sdm", "Splash display height is less than 50% of screen height!");
        } else {
            SinglePictureSplashATView singlePictureSplashATView2 = this.f68551a;
            int i3 = SinglePictureSplashATView.f69460i0;
            singlePictureSplashATView2.m77738j();
        }
    }
}
