package com.ubix.ssp.p1504ad.p1569i.p1570e;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;

/* JADX INFO: renamed from: com.ubix.ssp.ad.i.e.h */
/* JADX INFO: loaded from: classes7.dex */
public class C23441h extends AbstractViewOnClickListenerC23434a {
    public C23441h(Context context) {
        super(context);
    }

    @Override // com.ubix.ssp.p1504ad.p1569i.p1570e.AbstractViewOnClickListenerC23434a
    /* JADX INFO: renamed from: a */
    public void mo80756a(String[] strArr, String[] strArr2) {
        super.m80752a(strArr[0]);
    }

    @Override // com.ubix.ssp.p1504ad.p1569i.p1570e.AbstractViewOnClickListenerC23434a
    /* JADX INFO: renamed from: c */
    public void mo80763c(Bundle bundle) {
        int i = this.f73484E - this.f73537y;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, this.f73538z);
        this.f73509d = layoutParams;
        layoutParams.addRule(11);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i, -2);
        this.f73507c = layoutParams2;
        layoutParams2.addRule(9);
        this.f73507c.setMargins(0, 0, C23326q.m80164c(6.0f), 0);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(i, -2);
        this.f73519i = layoutParams3;
        layoutParams3.addRule(9);
        this.f73519i.addRule(12);
        this.f73523k.addView(this.f73526n, this.f73507c);
        this.f73523k.addView(this.f73524l, this.f73509d);
        this.f73523k.addView(m80767f(), this.f73519i);
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setId(2050001);
        this.f73523k.addView(relativeLayout, this.f73509d);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, this.f73538z);
        this.f73517h = layoutParams4;
        addView(this.f73523k, layoutParams4);
        if (m80771j()) {
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
            this.f73521j = layoutParams5;
            layoutParams5.addRule(3, 2010003);
            this.f73521j.addRule(9);
            this.f73521j.setMargins(0, C23326q.m80163b(2.0f), 0, 0);
            addView(m80764d(), this.f73521j);
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1569i.p1570e.AbstractViewOnClickListenerC23434a
    /* JADX INFO: renamed from: m */
    public void mo80774m() {
        TextView textView;
        double dM80168a = C23326q.m80161a().m80168a(getContext());
        this.f73526n.setMaxLines(2);
        if (this.f73526n.getLayoutParams() != null) {
            this.f73526n.getLayoutParams().width = this.f73484E - (this.f73537y + C23326q.m80163b(6.0f));
        }
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(2010001);
        if (relativeLayout != null && relativeLayout.getLayoutParams() != null) {
            relativeLayout.getLayoutParams().width = this.f73484E - (this.f73537y + C23326q.m80163b(6.0f));
        }
        this.f73524l.getLayoutParams().width = this.f73537y;
        this.f73524l.getLayoutParams().height = this.f73538z;
        this.f73523k.getLayoutParams().width = this.f73484E;
        this.f73523k.getLayoutParams().height = this.f73538z;
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(2010002);
        if (relativeLayout2 != null && (textView = (TextView) findViewById(920101)) != null) {
            relativeLayout2.getLayoutParams().height = (textView.getLineCount() + 1) * textView.getLineHeight();
        }
        ImageView imageView = (ImageView) findViewById(910101);
        if (imageView != null && imageView.getLayoutParams() != null) {
            int iMin = (int) Math.min(34.0d * dM80168a, ((double) this.f73524l.getMeasuredHeight()) * 0.85d);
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
        relativeLayout3.getLayoutParams().height = (int) Math.min(dM80168a * 36.0d, ((double) this.f73524l.getMeasuredHeight()) * 0.95d);
    }
}
