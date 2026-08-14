package com.anythink.core.common.inner.p136ui.p137a.p138a;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.anythink.core.common.inner.p136ui.SimpleGuideToClickView;
import com.anythink.core.common.p202v.C5202p;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: renamed from: com.anythink.core.common.inner.ui.a.a.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4777b extends AbstractC4776a {

    /* JADX INFO: renamed from: e */
    SimpleGuideToClickView f14347e;

    @Override // com.anythink.core.common.inner.p136ui.p137a.p138a.AbstractC4776a
    /* JADX INFO: renamed from: e */
    public final ValueAnimator mo11190e() {
        return null;
    }

    public C4777b(View view) {
        super(view);
    }

    @Override // com.anythink.core.common.inner.p136ui.p137a.p138a.AbstractC4776a, com.anythink.core.common.inner.p136ui.p137a.InterfaceC4782b
    /* JADX INFO: renamed from: a */
    public final synchronized void mo11184a() {
        View view = this.f14342a;
        if (view != null && view.getParent() != null && (this.f14342a.getParent() instanceof RelativeLayout)) {
            Context context = this.f14342a.getContext();
            if (this.f14347e == null) {
                try {
                    RelativeLayout relativeLayout = (RelativeLayout) this.f14342a.getParent();
                    relativeLayout.setClipChildren(false);
                    SimpleGuideToClickView simpleGuideToClickView = new SimpleGuideToClickView(context);
                    this.f14347e = simpleGuideToClickView;
                    simpleGuideToClickView.init(C5202p.m14641a(context, "myoffer_simple_guide_to_click_cta", DinamicConstant.DEFAULT_TEMPLATE_TYPE), C5202p.m14640a(context, 1.0f), C5202p.m14640a(context, 3.0f), C5202p.m14640a(context, 6.0f), C5202p.m14640a(context, 6.0f));
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams.addRule(7, this.f14342a.getId());
                    layoutParams.addRule(15);
                    relativeLayout.addView(this.f14347e, layoutParams);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }
}
