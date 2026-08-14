package com.anythink.core.common.inner.p136ui.thirdparty;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.anythink.core.common.inner.p136ui.thirdparty.C4805a;
import com.anythink.core.common.p145l.p147b.p148a.InterfaceC4827c;
import com.anythink.core.common.p202v.C5202p;

/* JADX INFO: loaded from: classes2.dex */
public class ThirdPartySplashBannerATView extends RelativeLayout implements InterfaceC4827c {

    /* JADX INFO: renamed from: a */
    private Context f14531a;

    /* JADX INFO: renamed from: b */
    private C4805a f14532b;

    public ThirdPartySplashBannerATView(Context context) {
        this(context, null);
    }

    public ThirdPartySplashBannerATView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ThirdPartySplashBannerATView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14531a = context;
        TextView textView = new TextView(this.f14531a);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        int iM14640a = C5202p.m14640a(this.f14531a, 5.0f);
        layoutParams.leftMargin = iM14640a;
        layoutParams.topMargin = iM14640a;
        layoutParams.addRule(10);
        layoutParams.addRule(9);
        textView.setBackgroundResource(C5202p.m14641a(this.f14531a, "myoffer_splash_ad_label_bg", "drawable"));
        int iM14640a2 = C5202p.m14640a(this.f14531a, 2.0f);
        textView.setPadding(iM14640a, iM14640a2, iM14640a, iM14640a2);
        textView.setText(C5202p.m14641a(this.f14531a, "basead_ad_text", "string"));
        textView.setTextColor(Color.parseColor("#ffffff"));
        textView.setTextSize(2, 11.0f);
        textView.setGravity(17);
        addView(textView, layoutParams);
    }

    public void addCountDownView(int i, C4805a.a aVar) {
        C4805a c4805a = new C4805a(this.f14531a, this, ((long) i) * 1000, aVar);
        this.f14532b = c4805a;
        View viewM11368a = c4805a.m11368a();
        if (viewM11368a == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11);
        layoutParams.addRule(10);
        layoutParams.setMargins(0, C5202p.m14640a(this.f14531a, 32.0f), C5202p.m14640a(this.f14531a, 18.0f), 0);
        addView(viewM11368a, layoutParams);
        this.f14532b.m11369b();
    }

    public void addBannerView(View view) {
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(view);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(12);
        layoutParams.addRule(14);
        addView(view, layoutParams);
    }

    /* JADX INFO: renamed from: b */
    private void m11355b() {
        TextView textView = new TextView(this.f14531a);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        int iM14640a = C5202p.m14640a(this.f14531a, 5.0f);
        layoutParams.leftMargin = iM14640a;
        layoutParams.topMargin = iM14640a;
        layoutParams.addRule(10);
        layoutParams.addRule(9);
        textView.setBackgroundResource(C5202p.m14641a(this.f14531a, "myoffer_splash_ad_label_bg", "drawable"));
        int iM14640a2 = C5202p.m14640a(this.f14531a, 2.0f);
        textView.setPadding(iM14640a, iM14640a2, iM14640a, iM14640a2);
        textView.setText(C5202p.m14641a(this.f14531a, "basead_ad_text", "string"));
        textView.setTextColor(Color.parseColor("#ffffff"));
        textView.setTextSize(2, 11.0f);
        textView.setGravity(17);
        addView(textView, layoutParams);
    }

    /* JADX INFO: renamed from: a */
    private void m11354a() {
        TextView textView = new TextView(this.f14531a);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        int iM14640a = C5202p.m14640a(this.f14531a, 5.0f);
        layoutParams.leftMargin = iM14640a;
        layoutParams.topMargin = iM14640a;
        layoutParams.addRule(10);
        layoutParams.addRule(9);
        textView.setBackgroundResource(C5202p.m14641a(this.f14531a, "myoffer_splash_ad_label_bg", "drawable"));
        int iM14640a2 = C5202p.m14640a(this.f14531a, 2.0f);
        textView.setPadding(iM14640a, iM14640a2, iM14640a, iM14640a2);
        textView.setText(C5202p.m14641a(this.f14531a, "basead_ad_text", "string"));
        textView.setTextColor(Color.parseColor("#ffffff"));
        textView.setTextSize(2, 11.0f);
        textView.setGravity(17);
        addView(textView, layoutParams);
    }
}
