package com.ubix.ssp.p1504ad.p1569i.p1570e;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.taobao.android.dinamicx.DXError;
import com.ubix.ssp.p1504ad.p1509e.p1515o.p1516a.C23200e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;

/* JADX INFO: renamed from: com.ubix.ssp.ad.i.e.i */
/* JADX INFO: loaded from: classes7.dex */
public class C23442i extends AbstractViewOnClickListenerC23434a {
    public C23442i(Context context) {
        super(context);
    }

    @Override // com.ubix.ssp.p1504ad.p1569i.p1570e.AbstractViewOnClickListenerC23434a
    /* JADX INFO: renamed from: a */
    public void mo80756a(String[] strArr, String[] strArr2) {
        super.m80755a(strArr);
    }

    @Override // com.ubix.ssp.p1504ad.p1569i.p1570e.AbstractViewOnClickListenerC23434a
    /* JADX INFO: renamed from: c */
    public void mo80763c(Bundle bundle) {
        this.f73519i = new RelativeLayout.LayoutParams(-1, -2);
        C23200e c23200e = new C23200e(getContext());
        c23200e.setId(DXError.DX_ERROR_CODE_SLIDER_LAYOUT_RENDER_SCROLL_TO_FAILED);
        C23200e c23200e2 = new C23200e(getContext());
        c23200e2.setId(DXError.DX_ERROR_CODE_SLIDER_LAYOUT_IDLE_SCROLL_TO_FAILED);
        C23200e c23200e3 = new C23200e(getContext());
        c23200e3.setId(DXError.DX_ERROR_CODE_SLIDER_LAYOUT_APPEAR_SCROLL_TO_FAILED);
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        c23200e.setScaleType(scaleType);
        c23200e2.setScaleType(scaleType);
        c23200e3.setScaleType(scaleType);
        c23200e.setSupportRound(true);
        c23200e2.setSupportRound(true);
        c23200e3.setSupportRound(true);
        c23200e.setBackgroundColor(-13421773);
        c23200e2.setBackgroundColor(-13421773);
        c23200e3.setBackgroundColor(-13421773);
        C23200e[] c23200eArr = this.f73525m;
        c23200eArr[0] = c23200e;
        c23200eArr[1] = c23200e2;
        c23200eArr[2] = c23200e3;
        this.f73507c.addRule(10);
        double d = ((double) this.f73484E) / 3.3d;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) d, (int) (d * 0.5625d));
        this.f73511e = layoutParams;
        layoutParams.addRule(9);
        double d2 = ((double) this.f73484E) / 3.3d;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) d2, (int) (d2 * 0.5625d));
        this.f73513f = layoutParams2;
        layoutParams2.addRule(14);
        double d3 = ((double) this.f73484E) / 3.3d;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) d3, (int) (d3 * 0.5625d));
        this.f73515g = layoutParams3;
        layoutParams3.addRule(11);
        addView(this.f73526n, this.f73507c);
        this.f73523k.addView(c23200e, this.f73511e);
        this.f73523k.addView(c23200e2, this.f73513f);
        this.f73523k.addView(c23200e3, this.f73515g);
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setId(2050001);
        this.f73523k.addView(relativeLayout, this.f73513f);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        this.f73517h = layoutParams4;
        layoutParams4.addRule(3, DXError.DX_ERROR_CODE_SLIDER_LAYOUT_RECYCLER_VIEW_NULL);
        this.f73517h.setMargins(0, C23326q.m80163b(4.0f), 0, C23326q.m80163b(4.0f));
        addView(this.f73523k, this.f73517h);
        if (m80771j()) {
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
            this.f73521j = layoutParams5;
            layoutParams5.addRule(3, 2010003);
            this.f73519i.addRule(3, 2010002);
            addView(m80764d(), this.f73521j);
        } else {
            this.f73519i.addRule(3, 2010003);
        }
        this.f73519i.setMargins(0, C23326q.m80163b(2.0f), 0, 0);
        addView(m80767f(), this.f73519i);
    }

    @Override // com.ubix.ssp.p1504ad.p1569i.p1570e.AbstractViewOnClickListenerC23434a
    /* JADX INFO: renamed from: m */
    public void mo80774m() {
        TextView textView;
        double dM80168a = C23326q.m80161a().m80168a(getContext());
        this.f73525m[0].getLayoutParams().width = this.f73480A;
        this.f73525m[0].getLayoutParams().height = this.f73481B;
        this.f73525m[1].getLayoutParams().width = this.f73480A;
        this.f73525m[1].getLayoutParams().height = this.f73481B;
        this.f73525m[2].getLayoutParams().width = this.f73480A;
        this.f73525m[2].getLayoutParams().height = this.f73481B;
        this.f73523k.getLayoutParams().width = this.f73484E;
        this.f73523k.getLayoutParams().height = this.f73481B;
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(2010001);
        if (relativeLayout != null && relativeLayout.getLayoutParams() != null) {
            relativeLayout.getLayoutParams().width = this.f73484E;
        }
        this.f73526n.getLayoutParams().width = this.f73484E;
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(2010002);
        if (relativeLayout2 != null && (textView = (TextView) findViewById(920101)) != null) {
            relativeLayout2.getLayoutParams().height = (textView.getLineCount() + 1) * textView.getLineHeight();
        }
        ImageView imageView = (ImageView) findViewById(910101);
        if (imageView != null && imageView.getLayoutParams() != null) {
            int iMin = (int) Math.min(34.0d * dM80168a, ((double) this.f73481B) * 0.85d);
            imageView.getLayoutParams().width = iMin;
            imageView.getLayoutParams().height = iMin;
            ViewGroup viewGroup = (ViewGroup) imageView.getParent();
            if (viewGroup != null) {
                viewGroup.getLayoutParams().width = iMin;
                viewGroup.getLayoutParams().height = iMin;
            }
        }
        RelativeLayout relativeLayout3 = (RelativeLayout) findViewById(2030001);
        if (relativeLayout3 == null || relativeLayout3.getLayoutParams() == null) {
            return;
        }
        findViewById(2030001).setBackgroundColor(0);
        relativeLayout3.getLayoutParams().height = (int) Math.min(dM80168a * 36.0d, ((double) this.f73481B) * 0.95d);
    }
}
