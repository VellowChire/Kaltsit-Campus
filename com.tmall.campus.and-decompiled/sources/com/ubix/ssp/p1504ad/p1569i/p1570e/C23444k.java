package com.ubix.ssp.p1504ad.p1569i.p1570e;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.taobao.android.dinamicx.DXError;
import com.ubix.ssp.p1504ad.p1508d.ViewOnClickListenerC23163g;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;

/* JADX INFO: renamed from: com.ubix.ssp.ad.i.e.k */
/* JADX INFO: loaded from: classes7.dex */
public class C23444k extends AbstractViewOnClickListenerC23434a {

    /* JADX INFO: renamed from: k0 */
    private boolean f73549k0;

    public C23444k(Context context) {
        super(context);
        this.f73549k0 = false;
    }

    @Override // com.ubix.ssp.p1504ad.p1569i.p1570e.AbstractViewOnClickListenerC23434a
    /* JADX INFO: renamed from: a */
    public void mo80756a(String[] strArr, String[] strArr2) {
        if (strArr != null && strArr.length > 0) {
            super.m80753a(strArr[0], (ImageView) findViewById(200024));
        }
        if (strArr2 == null || strArr2.length <= 0) {
            return;
        }
        super.m80760b(strArr2);
    }

    @Override // com.ubix.ssp.p1504ad.p1569i.p1570e.AbstractViewOnClickListenerC23434a
    /* JADX INFO: renamed from: b */
    public void mo80757b() {
        ViewOnClickListenerC23163g viewOnClickListenerC23163g = (ViewOnClickListenerC23163g) findViewById(2060001);
        if (viewOnClickListenerC23163g != null) {
            viewOnClickListenerC23163g.m78983a();
        }
        super.mo80757b();
    }

    @Override // com.ubix.ssp.p1504ad.p1569i.p1570e.AbstractViewOnClickListenerC23434a
    /* JADX INFO: renamed from: c */
    public void mo80763c(Bundle bundle) {
        this.f73507c = new RelativeLayout.LayoutParams(-1, -2);
        this.f73509d = new RelativeLayout.LayoutParams(-1, -2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        this.f73519i = new RelativeLayout.LayoutParams(-1, -2);
        this.f73509d.addRule(10);
        this.f73507c.addRule(3, 2010003);
        this.f73507c.setMargins(0, C23326q.m80163b(2.0f), 0, 0);
        ViewOnClickListenerC23163g viewOnClickListenerC23163g = new ViewOnClickListenerC23163g(getContext(), bundle);
        viewOnClickListenerC23163g.setId(2060001);
        this.f73523k.addView(this.f73524l, this.f73509d);
        this.f73523k.addView(viewOnClickListenerC23163g, this.f73509d);
        layoutParams.addRule(13);
        addView(this.f73523k);
        addView(this.f73526n, this.f73507c);
        if (TextUtils.isEmpty(this.f73535w)) {
            this.f73526n.setVisibility(8);
        }
        if (m80771j()) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, Math.min(150, this.f73484E / 7));
            this.f73521j = layoutParams2;
            layoutParams2.addRule(3, DXError.DX_ERROR_CODE_SLIDER_LAYOUT_RECYCLER_VIEW_NULL);
            this.f73519i.addRule(3, 2010002);
            this.f73521j.setMargins(0, C23326q.m80163b(2.0f), 0, 0);
            addView(m80764d(), this.f73521j);
        } else {
            this.f73519i.addRule(3, DXError.DX_ERROR_CODE_SLIDER_LAYOUT_RECYCLER_VIEW_NULL);
        }
        this.f73519i.setMargins(0, C23326q.m80163b(2.0f), 0, 0);
        addView(m80767f(), this.f73519i);
        this.f73523k.addView(m80770i(), new ViewGroup.LayoutParams(-1, -1));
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
