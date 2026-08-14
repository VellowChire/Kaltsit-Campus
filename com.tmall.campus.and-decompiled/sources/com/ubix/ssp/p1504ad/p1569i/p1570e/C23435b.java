package com.ubix.ssp.p1504ad.p1569i.p1570e;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;

/* JADX INFO: renamed from: com.ubix.ssp.ad.i.e.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23435b extends AbstractViewOnClickListenerC23434a {
    public C23435b(Context context) {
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
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(3, this.f73526n.getId());
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(0, 0, 0, C23326q.m80163b(2.0f));
        layoutParams3.setMargins(0, 0, 0, C23326q.m80163b(2.0f));
        layoutParams4.addRule(3, this.f73526n.getId());
        addView(this.f73526n, layoutParams2);
        if (TextUtils.isEmpty(this.f73535w)) {
            this.f73526n.setVisibility(8);
        }
        this.f73523k.addView(this.f73524l, layoutParams4);
        addView(this.f73523k, layoutParams3);
        if (m80771j()) {
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams5.addRule(3, 2010003);
            layoutParams.addRule(3, 2010002);
            layoutParams5.setMargins(0, 0, 0, C23326q.m80163b(2.0f));
            addView(m80764d(), layoutParams5);
        } else {
            layoutParams.addRule(3, this.f73523k.getId());
        }
        layoutParams.setMargins(0, C23326q.m80163b(2.0f), 0, 0);
        addView(m80767f(), layoutParams);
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
