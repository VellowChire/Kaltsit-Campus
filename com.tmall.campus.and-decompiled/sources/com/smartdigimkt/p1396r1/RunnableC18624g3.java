package com.smartdigimkt.p1396r1;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.smartdigimkt.r1.g3 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18624g3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18648j3 f68584a;

    public RunnableC18624g3(C18648j3 c18648j3) {
        this.f68584a = c18648j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ViewGroup viewGroup = this.f68584a.f68612a;
            if (viewGroup instanceof RelativeLayout) {
                int i = this.f68584a.f68614c;
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i);
                layoutParams.addRule(13);
                C18648j3 c18648j3 = this.f68584a;
                c18648j3.f68612a.addView(c18648j3.f68613b, layoutParams);
            } else if (viewGroup instanceof FrameLayout) {
                int i2 = this.f68584a.f68614c;
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i2, i2);
                layoutParams2.gravity = 17;
                C18648j3 c18648j32 = this.f68584a;
                c18648j32.f68612a.addView(c18648j32.f68613b, layoutParams2);
            }
        } catch (Throwable unused) {
        }
    }
}
