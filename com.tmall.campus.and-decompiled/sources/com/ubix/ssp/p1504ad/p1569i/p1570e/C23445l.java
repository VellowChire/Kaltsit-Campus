package com.ubix.ssp.p1504ad.p1569i.p1570e;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.taobao.android.dinamicx.DXError;
import com.ubix.ssp.p1504ad.p1508d.ViewOnClickListenerC23163g;
import com.ubix.ssp.p1504ad.p1509e.C23180l;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import p007cj.mobile.p015wm.common.utils.ErrorInfo;

/* JADX INFO: renamed from: com.ubix.ssp.ad.i.e.l */
/* JADX INFO: loaded from: classes7.dex */
public class C23445l extends AbstractViewOnClickListenerC23434a {

    /* JADX INFO: renamed from: k0 */
    private boolean f73550k0;

    public C23445l(Context context) {
        super(context);
        this.f73550k0 = false;
    }

    @Override // com.ubix.ssp.p1504ad.p1569i.p1570e.AbstractViewOnClickListenerC23434a
    /* JADX INFO: renamed from: a */
    public void mo80756a(String[] strArr, String[] strArr2) {
        if (strArr != null && strArr.length > 0) {
            super.m80753a(strArr[0], (ImageView) findViewById(200024));
        }
        if (strArr2 != null && strArr2.length > 0) {
            super.m80760b(strArr2);
        }
        ImageView imageView = (ImageView) findViewById(200006);
        if (imageView != null) {
            imageView.setImageDrawable(C23180l.m79245a("ubix/ic_logo.png"));
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1569i.p1570e.AbstractViewOnClickListenerC23434a
    /* JADX INFO: renamed from: c */
    public void mo80763c(Bundle bundle) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C23326q.m80163b(11.0f), C23326q.m80163b(11.0f));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        this.f73507c = new RelativeLayout.LayoutParams(-1, -2);
        this.f73509d = new RelativeLayout.LayoutParams(-1, -2);
        this.f73519i = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(10);
        layoutParams.addRule(11);
        layoutParams.rightMargin = C23326q.m80163b(5.0f);
        layoutParams.topMargin = C23326q.m80163b(5.0f);
        this.f73509d.addRule(10);
        this.f73507c.addRule(3, 2010003);
        if (TextUtils.isEmpty(this.f73535w)) {
            this.f73526n.setVisibility(8);
        } else {
            this.f73507c.setMargins(C23326q.m80163b(3.0f), C23326q.m80163b(6.0f), C23326q.m80163b(3.0f), C23326q.m80163b(6.0f));
        }
        ViewOnClickListenerC23163g viewOnClickListenerC23163g = new ViewOnClickListenerC23163g(getContext(), bundle);
        viewOnClickListenerC23163g.setId(2060001);
        this.f73523k.addView(this.f73524l, this.f73509d);
        this.f73523k.addView(viewOnClickListenerC23163g, this.f73509d);
        layoutParams2.addRule(13);
        addView(this.f73523k);
        addView(this.f73526n, this.f73507c);
        if (m80771j()) {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
            this.f73521j = layoutParams3;
            layoutParams3.addRule(10);
            this.f73521j.addRule(0, 2000014);
            this.f73521j.setMargins(C23326q.m80163b(2.0f), C23326q.m80163b(4.0f), C23326q.m80163b(2.0f), 0);
            this.f73523k.addView(m80766e(), this.f73521j);
        }
        this.f73519i.addRule(12);
        this.f73519i.setMargins(C23326q.m80163b(4.0f), C23326q.m80163b(2.0f), C23326q.m80163b(4.0f), 0);
        this.f73523k.addView(m80750a(false), this.f73519i);
        this.f73526n.setTextSize(this.f73488I);
        this.f73526n.setSingleLine();
        this.f73527o.setBackground(C23180l.m79245a("ubix/ic_close_gray.webp"));
        this.f73523k.addView(this.f73527o, layoutParams);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams4.addRule(2, 2010001);
        layoutParams4.addRule(3, 2000014);
        View view = new View(getContext());
        view.setId(ErrorInfo.Code.WM_200025);
        viewOnClickListenerC23163g.addView(view);
        viewOnClickListenerC23163g.addView(m80769h(), layoutParams4);
        this.f73523k.addView(m80770i(), new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // com.ubix.ssp.p1504ad.p1569i.p1570e.AbstractViewOnClickListenerC23434a
    /* JADX INFO: renamed from: m */
    public void mo80774m() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = this.f73524l.getLayoutParams();
        int i = this.f73484E;
        layoutParams2.width = i;
        layoutParams2.height = (i * 16) / 9;
        this.f73524l.setLayoutParams(layoutParams2);
        this.f73524l.invalidate();
        ViewGroup.LayoutParams layoutParams3 = this.f73523k.getLayoutParams();
        int i2 = this.f73484E;
        layoutParams3.width = i2;
        layoutParams3.height = (i2 * 16) / 9;
        this.f73523k.setLayoutParams(layoutParams3);
        this.f73523k.requestLayout();
        View viewFindViewById = findViewById(200100);
        if (viewFindViewById != null && (layoutParams = viewFindViewById.getLayoutParams()) != null) {
            layoutParams.width = this.f73484E - C23326q.m80163b(20.0f);
        }
        ImageView imageView = (ImageView) findViewById(200006);
        if (imageView != null && imageView.getLayoutParams() != null) {
            imageView.getLayoutParams().width = C23326q.m80163b(15.0f);
            imageView.getLayoutParams().height = C23326q.m80163b(7.0f);
        }
        TextView textView = (TextView) findViewById(DXError.DX_ERROR_CODE_RECYCLER_VIEW_ERROR_200007);
        if (textView != null) {
            textView.setTextColor(-1);
            textView.setShadowLayer(3.0f, 0.0f, 1.0f, 1711276032);
        }
        ImageView imageView2 = (ImageView) findViewById(ErrorInfo.Code.WM_200019);
        if (imageView2 != null && imageView2.getLayoutParams() != null) {
        }
        if (findViewById(2030001) != null) {
            findViewById(2030001).setBackgroundColor(0);
        }
        TextView textView2 = this.f73526n;
        if (textView2 != null) {
            textView2.setTextSize(TypedValue.applyDimension(0, Math.max(this.f73488I, 12), getContext().getResources().getDisplayMetrics()));
        }
        View viewFindViewById2 = findViewById(ErrorInfo.Code.WM_200019);
        if (viewFindViewById2 != null) {
            viewFindViewById2.bringToFront();
        }
    }
}
