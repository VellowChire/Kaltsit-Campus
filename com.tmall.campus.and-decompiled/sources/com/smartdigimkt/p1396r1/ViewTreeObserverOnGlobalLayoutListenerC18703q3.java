package com.smartdigimkt.p1396r1;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.MraidContainerView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.q3 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC18703q3 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewTreeObserver f68685a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MraidContainerView f68686b;

    public ViewTreeObserverOnGlobalLayoutListenerC18703q3(MraidContainerView mraidContainerView, ViewTreeObserver viewTreeObserver) {
        this.f68686b = mraidContainerView;
        this.f68685a = viewTreeObserver;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        try {
            MraidContainerView mraidContainerView = this.f68686b;
            if (!mraidContainerView.f69311q) {
                mraidContainerView.f69311q = true;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mraidContainerView.f69300f.getLayoutParams();
                layoutParams.width = AbstractC19247k.m78321a(C19229g.m78213f().m78225d(), this.f68686b.f69295a.f66743E);
                layoutParams.height = AbstractC19247k.m78321a(C19229g.m78213f().m78225d(), this.f68686b.f69295a.f66744F);
                int width = (this.f68686b.getWidth() - this.f68686b.getPaddingLeft()) - this.f68686b.getPaddingRight();
                int height = (this.f68686b.getHeight() - this.f68686b.getPaddingBottom()) - this.f68686b.getPaddingTop();
                AbstractC18074c abstractC18074c = this.f68686b.f69295a;
                float f = abstractC18074c.f66743E / (abstractC18074c.f66744F * 1.0f);
                layoutParams.width = Math.min(width, layoutParams.width);
                int iMin = Math.min(height, layoutParams.height);
                layoutParams.height = iMin;
                float f2 = layoutParams.width;
                float f3 = iMin;
                float f4 = f2 / (1.0f * f3);
                if (f4 > f) {
                    layoutParams.width = (int) (f3 * f);
                } else if (f4 < f) {
                    layoutParams.height = (int) (f2 / f);
                }
                layoutParams.gravity = 17;
                this.f68686b.f69300f.setLayoutParams(layoutParams);
            }
            this.f68685a.removeGlobalOnLayoutListener(this);
        } catch (Throwable unused) {
        }
    }
}
