package com.ubix.ssp.p1504ad.p1569i.p1570e;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.taobao.android.dinamicx.DXError;
import com.ubix.ssp.p1504ad.p1508d.ViewOnClickListenerC23163g;
import com.ubix.ssp.p1504ad.p1509e.C23180l;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import p007cj.mobile.p015wm.common.utils.ErrorInfo;

/* JADX INFO: renamed from: com.ubix.ssp.ad.i.e.e */
/* JADX INFO: loaded from: classes7.dex */
public class C23438e extends AbstractViewOnClickListenerC23434a {

    /* JADX INFO: renamed from: k0 */
    private boolean f73547k0;

    public C23438e(Context context) {
        super(context);
        this.f73547k0 = false;
    }

    @Override // com.ubix.ssp.p1504ad.p1569i.p1570e.AbstractViewOnClickListenerC23434a
    /* JADX INFO: renamed from: a */
    public void mo80756a(String[] strArr, String[] strArr2) {
        if (strArr != null) {
            try {
                if (strArr.length > 0) {
                    super.m80753a(strArr[0], (ImageView) findViewById(200024));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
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
        this.f73519i = new RelativeLayout.LayoutParams(-1, -2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(12);
        layoutParams2.addRule(11);
        this.f73519i.addRule(10);
        this.f73519i.setMargins(C23326q.m80163b(6.0f), C23326q.m80163b(6.0f), C23326q.m80163b(6.0f), 0);
        this.f73507c.addRule(12);
        ViewOnClickListenerC23163g viewOnClickListenerC23163g = new ViewOnClickListenerC23163g(getContext(), bundle);
        viewOnClickListenerC23163g.setId(2060001);
        this.f73523k.addView(this.f73524l, layoutParams);
        this.f73523k.addView(viewOnClickListenerC23163g, layoutParams);
        addView(this.f73523k);
        RelativeLayout relativeLayoutM80767f = m80767f();
        viewOnClickListenerC23163g.addView(this.f73526n, this.f73507c);
        this.f73523k.addView(relativeLayoutM80767f, this.f73519i);
        if (m80771j()) {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
            this.f73521j = layoutParams3;
            layoutParams3.addRule(3, 2010001);
            this.f73521j.addRule(5, 2010001);
            this.f73521j.addRule(7, 2010001);
            this.f73521j.addRule(15);
            this.f73521j.setMargins(0, 0, 0, 0);
            this.f73523k.addView(m80766e(), this.f73521j);
        }
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams4.addRule(2, DXError.DX_ERROR_CODE_SLIDER_LAYOUT_RECYCLER_VIEW_NULL);
        layoutParams4.addRule(3, 2010001);
        viewOnClickListenerC23163g.addView(m80769h(), layoutParams4);
    }

    @Override // com.ubix.ssp.p1504ad.p1569i.p1570e.AbstractViewOnClickListenerC23434a
    /* JADX INFO: renamed from: m */
    public void mo80774m() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = this.f73523k.getLayoutParams();
        if (layoutParams2 != null) {
            int i = this.f73484E;
            layoutParams2.width = i;
            layoutParams2.height = (i * 9) / 16;
            this.f73523k.setLayoutParams(layoutParams2);
        }
        ViewGroup.LayoutParams layoutParams3 = this.f73524l.getLayoutParams();
        int i2 = this.f73484E;
        layoutParams3.width = i2;
        layoutParams3.height = (i2 * 9) / 16;
        this.f73524l.setLayoutParams(layoutParams3);
        this.f73524l.invalidate();
        this.f73526n.setMaxLines(1);
        this.f73526n.setTextSize(this.f73490K);
        this.f73526n.setTextColor(-1);
        this.f73526n.setPadding(C23326q.m80163b(6.0f), C23326q.m80163b(8.0f), C23326q.m80163b(6.0f), C23326q.m80163b(8.0f));
        this.f73526n.setBackground(C23312c.m79975a(0, -1291845632, 8));
        TextView textView = (TextView) findViewById(DXError.DX_ERROR_CODE_RECYCLER_VIEW_ERROR_200007);
        if (textView != null) {
            textView.setTextColor(-1);
            textView.setShadowLayer(3.0f, 0.0f, 3.0f, 1711276032);
        }
        ImageView imageView = this.f73527o;
        if (imageView != null) {
            imageView.setImageDrawable(C23180l.m79245a("ubix/ic_close_gray.webp"));
        }
        ImageView imageView2 = (ImageView) findViewById(200006);
        if (imageView2 != null) {
            imageView2.getLayoutParams().width = (int) (((double) ((this.f73484E / 3) / 7)) * 1.4d);
            imageView2.getLayoutParams().height = (int) (((double) ((this.f73484E / 6) / 7)) * 1.5d);
        }
        if (findViewById(2030001) != null) {
            findViewById(2030001).setBackgroundColor(0);
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(200100);
        if (viewGroup != null && (layoutParams = viewGroup.getLayoutParams()) != null) {
            TextView textView2 = (TextView) findViewById(ErrorInfo.Code.WM_200018);
            TextView textView3 = (TextView) findViewById(ErrorInfo.Code.WM_200012);
            if (textView2 != null && textView3 != null) {
                int measuredWidth = viewGroup.getMeasuredWidth();
                int iMeasureText = (int) textView3.getPaint().measureText("|权限");
                int iMeasureText2 = (int) textView2.getPaint().measureText(((Object) textView2.getText()) + "");
                if (measuredWidth > 0) {
                    int i3 = iMeasureText * 2;
                    int i4 = iMeasureText2 + i3;
                    if (i4 >= measuredWidth) {
                        textView2.getLayoutParams().width = measuredWidth - i3;
                        layoutParams.width = measuredWidth;
                    } else {
                        textView2.getLayoutParams().width = iMeasureText2;
                        layoutParams.width = i4;
                    }
                }
            }
        }
        View viewFindViewById = findViewById(ErrorInfo.Code.WM_200019);
        if (viewFindViewById != null) {
            viewFindViewById.bringToFront();
        }
    }
}
