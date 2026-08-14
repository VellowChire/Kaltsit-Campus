package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.smartdigimkt.p1396r1.InterfaceC18615f2;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18607e2;
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: loaded from: classes6.dex */
public class ClickToReLoadView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public final ImageView f69172a;

    /* JADX INFO: renamed from: b */
    public final TextView f69173b;

    /* JADX INFO: renamed from: c */
    public InterfaceC18615f2 f69174c;

    /* JADX INFO: renamed from: d */
    public final int f69175d;

    public ClickToReLoadView(Context context) {
        super(context);
        setOrientation(1);
        setGravity(17);
        int iM78321a = AbstractC19247k.m78321a(context, 10.0f);
        this.f69175d = iM78321a;
        ImageView imageView = new ImageView(context);
        this.f69172a = imageView;
        imageView.setImageResource(AbstractC19247k.m78322a(context, "myoffer_webview_reload_icon", "drawable"));
        int i = (int) ((context.getResources().getDisplayMetrics().density * 30.0f) + 0.5f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i);
        layoutParams.gravity = 17;
        layoutParams.bottomMargin = iM78321a;
        TextView textView = new TextView(context);
        this.f69173b = textView;
        textView.setText(getResources().getText(AbstractC19247k.m78322a(context, "myoffer_webview_reload", "string")));
        textView.setTextColor(getResources().getColor(AbstractC19247k.m78322a(context, "color_reload_button", "color")));
        textView.setBackgroundResource(AbstractC19247k.m78322a(context, "myoffer_webview_bg_reload_button", "drawable"));
        int i2 = (int) ((context.getResources().getDisplayMetrics().density * 9.0f) + 0.5f);
        int i3 = (int) ((context.getResources().getDisplayMetrics().density * 5.0f) + 0.5f);
        textView.setPadding(i2, i3, i2, i3);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        layoutParams2.topMargin = iM78321a;
        addView(imageView, layoutParams);
        addView(textView, layoutParams2);
        textView.setOnClickListener(new ViewOnClickListenerC18607e2(this));
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (getHeight() < AbstractC19247k.m78321a(getContext(), 100.0f)) {
            try {
                this.f69172a.setVisibility(8);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f69173b.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.topMargin = 0;
                    this.f69173b.setLayoutParams(layoutParams);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void setListener(InterfaceC18615f2 interfaceC18615f2) {
        this.f69174c = interfaceC18615f2;
    }
}
