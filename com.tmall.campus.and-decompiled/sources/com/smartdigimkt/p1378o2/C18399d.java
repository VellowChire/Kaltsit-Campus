package com.smartdigimkt.p1378o2;

import android.animation.ValueAnimator;
import com.smartdigimkt.sdk.basead.p1406ui.web.WebLandPageActivity;

/* JADX INFO: renamed from: com.smartdigimkt.o2.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18399d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WebLandPageActivity f68096a;

    public C18399d(WebLandPageActivity webLandPageActivity) {
        this.f68096a = webLandPageActivity;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        WebLandPageActivity webLandPageActivity = this.f68096a;
        if (webLandPageActivity.f69860a == null || iIntValue % webLandPageActivity.f69868i != 0) {
            return;
        }
        webLandPageActivity.f69868i = webLandPageActivity.f69867h.nextInt(12) + 3;
        this.f68096a.f69860a.setProgress(iIntValue);
    }
}
