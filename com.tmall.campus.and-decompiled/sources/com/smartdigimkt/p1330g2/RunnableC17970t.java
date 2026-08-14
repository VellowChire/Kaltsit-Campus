package com.smartdigimkt.p1330g2;

import android.animation.ValueAnimator;
import com.smartdigimkt.sdk.basead.p1406ui.ShakeBorderThumbView;

/* JADX INFO: renamed from: com.smartdigimkt.g2.t */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17970t implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17973w f66510a;

    public RunnableC17970t(C17973w c17973w) {
        this.f66510a = c17973w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f66510a.m76947a()) {
            try {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.2f);
                valueAnimatorOfFloat.setDuration(500L);
                valueAnimatorOfFloat.setRepeatCount(1);
                valueAnimatorOfFloat.setRepeatMode(2);
                valueAnimatorOfFloat.addUpdateListener(new C17968r(this));
                valueAnimatorOfFloat.addListener(new C17969s(this));
                valueAnimatorOfFloat.start();
            } catch (Throwable unused) {
                if (this.f66510a.m76947a()) {
                    ShakeBorderThumbView shakeBorderThumbView = this.f66510a.f66514j;
                    if (shakeBorderThumbView == null || shakeBorderThumbView.getParent() == null) {
                        this.f66510a.f66513i.setVisibility(0);
                    } else {
                        this.f66510a.f66513i.setVisibility(8);
                        this.f66510a.f66514j.setVisibility(0);
                    }
                }
            }
        }
    }
}
