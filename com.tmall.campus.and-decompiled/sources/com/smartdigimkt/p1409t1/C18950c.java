package com.smartdigimkt.p1409t1;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.SimpleGuideToClickView;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: renamed from: com.smartdigimkt.t1.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C18950c extends AbstractC18949b {

    /* JADX INFO: renamed from: e */
    public SimpleGuideToClickView f70005e;

    public C18950c(View view) {
        super(view);
    }

    @Override // com.smartdigimkt.p1409t1.AbstractC18949b
    /* JADX INFO: renamed from: b */
    public final ValueAnimator mo77878b() {
        return null;
    }

    @Override // com.smartdigimkt.p1409t1.AbstractC18949b, com.smartdigimkt.p1402s1.InterfaceC18838a
    public final synchronized void start() {
        View view = this.f70001a;
        if (view != null && view.getParent() != null && (this.f70001a.getParent() instanceof RelativeLayout)) {
            Context context = this.f70001a.getContext();
            if (this.f70005e == null) {
                try {
                    RelativeLayout relativeLayout = (RelativeLayout) this.f70001a.getParent();
                    relativeLayout.setClipChildren(false);
                    SimpleGuideToClickView simpleGuideToClickView = new SimpleGuideToClickView(context);
                    this.f70005e = simpleGuideToClickView;
                    simpleGuideToClickView.init(AbstractC19247k.m78322a(context, "myoffer_simple_guide_to_click_cta", DinamicConstant.DEFAULT_TEMPLATE_TYPE), AbstractC19247k.m78321a(context, 1.0f), (int) ((context.getResources().getDisplayMetrics().density * 3.0f) + 0.5f), (int) ((context.getResources().getDisplayMetrics().density * 6.0f) + 0.5f), (int) ((context.getResources().getDisplayMetrics().density * 6.0f) + 0.5f));
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams.addRule(7, this.f70001a.getId());
                    layoutParams.addRule(15);
                    relativeLayout.addView(this.f70005e, layoutParams);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }
}
