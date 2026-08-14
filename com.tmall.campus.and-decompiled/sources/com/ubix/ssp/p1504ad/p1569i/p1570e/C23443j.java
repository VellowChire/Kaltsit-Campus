package com.ubix.ssp.p1504ad.p1569i.p1570e;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.taobao.android.dinamicx.DXError;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;

/* JADX INFO: renamed from: com.ubix.ssp.ad.i.e.j */
/* JADX INFO: loaded from: classes7.dex */
public class C23443j extends AbstractViewOnClickListenerC23434a {

    /* JADX INFO: renamed from: k0 */
    float f73548k0;

    public C23443j(Context context) {
        super(context);
        this.f73548k0 = 0.0f;
    }

    @Override // com.ubix.ssp.p1504ad.p1569i.p1570e.AbstractViewOnClickListenerC23434a
    /* JADX INFO: renamed from: a */
    public void mo80756a(String[] strArr, String[] strArr2) {
        super.m80752a(strArr[0]);
    }

    @Override // com.ubix.ssp.p1504ad.p1569i.p1570e.AbstractViewOnClickListenerC23434a
    /* JADX INFO: renamed from: c */
    public void mo80763c(Bundle bundle) {
        this.f73507c = new RelativeLayout.LayoutParams(-1, -2);
        this.f73509d = new RelativeLayout.LayoutParams(-1, -2);
        this.f73519i = new RelativeLayout.LayoutParams(-1, -2);
        this.f73509d.addRule(10);
        this.f73507c.addRule(3, 2010003);
        this.f73507c.setMargins(0, C23326q.m80163b(2.0f), 0, 0);
        this.f73523k.addView(this.f73524l, this.f73509d);
        addView(this.f73523k);
        addView(this.f73526n, this.f73507c);
        if (TextUtils.isEmpty(this.f73535w)) {
            this.f73526n.setVisibility(8);
        }
        if (m80771j()) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.f73484E / 16);
            this.f73521j = layoutParams;
            layoutParams.addRule(3, DXError.DX_ERROR_CODE_SLIDER_LAYOUT_RECYCLER_VIEW_NULL);
            this.f73519i.addRule(3, 2010002);
            this.f73521j.setMargins(0, C23326q.m80163b(2.0f), 0, 0);
            addView(m80764d(), this.f73521j);
        } else {
            this.f73519i.addRule(3, DXError.DX_ERROR_CODE_SLIDER_LAYOUT_RECYCLER_VIEW_NULL);
        }
        this.f73519i.setMargins(0, C23326q.m80163b(2.0f), 0, 0);
        addView(m80767f(), this.f73519i);
    }

    @Override // com.ubix.ssp.p1504ad.p1569i.p1570e.AbstractViewOnClickListenerC23434a
    /* JADX INFO: renamed from: m */
    public void mo80774m() {
        TextView textView;
        ViewGroup.LayoutParams layoutParams = this.f73524l.getLayoutParams();
        int i = this.f73484E;
        layoutParams.width = i;
        layoutParams.height = (i * 9) / 16;
        this.f73524l.setLayoutParams(layoutParams);
        this.f73524l.invalidate();
        ViewGroup.LayoutParams layoutParams2 = this.f73523k.getLayoutParams();
        int i2 = this.f73484E;
        layoutParams2.width = i2;
        layoutParams2.height = (i2 * 9) / 16;
        this.f73523k.setLayoutParams(layoutParams2);
        this.f73523k.requestLayout();
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(2010001);
        if (relativeLayout != null && relativeLayout.getLayoutParams() != null) {
            relativeLayout.getLayoutParams().width = this.f73484E;
        }
        this.f73526n.getLayoutParams().width = this.f73484E;
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(2010002);
        if (relativeLayout2 == null || (textView = (TextView) findViewById(920101)) == null) {
            return;
        }
        relativeLayout2.getLayoutParams().height = (textView.getLineCount() + 1) * textView.getLineHeight();
    }
}
