package p007cj.mobile.p013jt.core.p014ui.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import p007cj.mobile.p013jt.common.utils.C2300b0;
import p007cj.mobile.p013jt.common.utils.C2324j0;
import p007cj.mobile.p013jt.common.utils.C2325j1;
import p007cj.mobile.p013jt.core.modle.C2455a;
import p007cj.mobile.p013jt.core.modle.C2458b0;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.reward.AbstractC2533f;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.n */
/* JADX INFO: loaded from: classes.dex */
public final class C2607n extends AbstractC2598j {

    /* JADX INFO: renamed from: c */
    public FrameLayout f4099c;

    /* JADX INFO: renamed from: d */
    public FrameLayout f4100d;

    /* JADX INFO: renamed from: e */
    public FrameLayout f4101e;

    /* JADX INFO: renamed from: f */
    public TextView f4102f;

    /* JADX INFO: renamed from: g */
    public FrameLayout f4103g;

    /* JADX INFO: renamed from: h */
    public TextView f4104h;

    /* JADX INFO: renamed from: i */
    public TextView f4105i;

    /* JADX INFO: renamed from: j */
    public FrameLayout f4106j;

    /* JADX INFO: renamed from: k */
    public FrameLayout f4107k;

    public C2607n(Context context, C2468g0 c2468g0, C2458b0 c2458b0) {
        super(context, c2468g0, c2458b0);
    }

    /* JADX INFO: renamed from: a */
    public static void m1788a(FrameLayout frameLayout, String str) {
        if (frameLayout == null || TextUtils.isEmpty(str)) {
            return;
        }
        C2324j0 c2324j0M1511a = C2324j0.m1511a();
        c2324j0M1511a.getClass();
        c2324j0M1511a.m1514a(str, frameLayout, new C2300b0(frameLayout));
    }

    public View getCtaView() {
        return this.f4106j;
    }

    /* JADX INFO: renamed from: a */
    public static void m1789a(ImageView imageView, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C2324j0 c2324j0M1511a = C2324j0.m1511a();
        c2324j0M1511a.getClass();
        c2324j0M1511a.m1514a(str, imageView, new C2300b0(imageView));
    }

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.AbstractC2598j
    /* JADX INFO: renamed from: a */
    public final void mo1785a() {
        String str;
        C2455a c2455a;
        C2455a c2455a2;
        C2455a c2455a3;
        C2455a c2455a4;
        setBackgroundColor(Color.parseColor("#80000000"));
        this.f4103g = new FrameLayout(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C2325j1.m1518a(getContext(), 273.0f), C2325j1.m1518a(getContext(), 358.0f));
        layoutParams.gravity = 17;
        addView(this.f4103g, layoutParams);
        FrameLayout frameLayout = new FrameLayout(getContext());
        m1788a(frameLayout, AbstractC2533f.f3887e);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C2325j1.m1518a(getContext(), 273.0f), C2325j1.m1518a(getContext(), 358.0f));
        layoutParams2.gravity = 80;
        LinearLayout linearLayout = new LinearLayout(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = C2325j1.m1518a(getContext(), 75.0f);
        layoutParams3.leftMargin = C2325j1.m1518a(getContext(), 70.0f);
        linearLayout.setOrientation(0);
        TextView textView = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        String str2 = null;
        textView.setTypeface(null, 3);
        textView.setTextSize(31.0f);
        textView.setTextColor(Color.parseColor("#FB233A"));
        linearLayout.addView(textView, layoutParams4);
        this.f4104h = textView;
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(C2325j1.m1518a(getContext(), 125.0f), C2325j1.m1518a(getContext(), 21.0f));
        layoutParams5.gravity = 80;
        m1789a(imageView, AbstractC2533f.f3888f);
        linearLayout.addView(imageView, layoutParams5);
        frameLayout.addView(linearLayout, layoutParams3);
        this.f4103g.addView(frameLayout, layoutParams2);
        this.f4099c = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        m1788a(frameLayout2, AbstractC2533f.f3886d);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(C2325j1.m1518a(getContext(), 263.0f), C2325j1.m1518a(getContext(), 321.0f));
        layoutParams6.gravity = 80;
        frameLayout2.setVisibility(8);
        this.f4103g.addView(frameLayout2, layoutParams6);
        this.f4101e = frameLayout2;
        FrameLayout frameLayout3 = new FrameLayout(getContext());
        m1788a(frameLayout3, AbstractC2533f.f3885c);
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(C2325j1.m1518a(getContext(), 263.0f), C2325j1.m1518a(getContext(), 321.0f));
        layoutParams7.gravity = 80;
        frameLayout3.setVisibility(8);
        this.f4103g.addView(frameLayout3, layoutParams7);
        this.f4100d = frameLayout3;
        FrameLayout frameLayout4 = this.f4103g;
        int iM1518a = C2325j1.m1518a(getContext(), 165.0f);
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(-1, C2325j1.m1518a(getContext(), 35.0f));
        layoutParams8.gravity = 80;
        layoutParams8.bottomMargin = iM1518a;
        layoutParams8.leftMargin = C2325j1.m1518a(getContext(), 30.0f);
        C2612p0 c2612p0 = new C2612p0(getContext());
        c2612p0.setScaleType(ImageView.ScaleType.CENTER_CROP);
        c2612p0.setBackgroundColor(Color.parseColor("#BDBDBD"));
        c2612p0.setCornerParams(C2325j1.m1518a(getContext(), 10.0f));
        C2468g0 c2468g0 = this.f4080a;
        if (c2468g0 != null && (c2455a4 = c2468g0.f3685b) != null) {
            str2 = c2455a4.f3648i;
        }
        if (!TextUtils.isEmpty(str2)) {
            m1789a(c2612p0, str2);
        }
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(C2325j1.m1518a(getContext(), 35.0f), C2325j1.m1518a(getContext(), 35.0f));
        TextView textView2 = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams10.gravity = 16;
        layoutParams10.leftMargin = C2325j1.m1518a(getContext(), 10.0f);
        C2468g0 c2468g02 = this.f4080a;
        if (c2468g02 != null && (c2455a3 = c2468g02.f3685b) != null && !TextUtils.isEmpty(c2455a3.f3649j)) {
            str = this.f4080a.f3685b.f3649j;
        } else {
            str = "应用名称";
        }
        textView2.setText(str);
        textView2.setTextColor(Color.parseColor("#262626"));
        textView2.setTextSize(2, 15.0f);
        textView2.setMaxLines(1);
        textView2.setTypeface(Typeface.DEFAULT_BOLD);
        linearLayout2.addView(c2612p0, layoutParams9);
        linearLayout2.addView(textView2, layoutParams10);
        frameLayout4.addView(linearLayout2, layoutParams8);
        FrameLayout frameLayout5 = this.f4103g;
        int iM1518a2 = C2325j1.m1518a(getContext(), 140.0f);
        TextView textView3 = new TextView(getContext());
        FrameLayout.LayoutParams layoutParams11 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams11.gravity = 80;
        layoutParams11.bottomMargin = iM1518a2;
        layoutParams11.leftMargin = C2325j1.m1518a(getContext(), 30.0f);
        textView3.setLayoutParams(layoutParams11);
        C2468g0 c2468g03 = this.f4080a;
        String str3 = "";
        textView3.setText((c2468g03 == null || (c2455a2 = c2468g03.f3685b) == null) ? "" : c2455a2.f3644e);
        textView3.setTextColor(Color.parseColor("#797979"));
        textView3.setTextSize(2, 10.0f);
        textView3.setMaxLines(2);
        frameLayout5.addView(textView3);
        FrameLayout frameLayout6 = this.f4103g;
        this.f4106j = new FrameLayout(getContext());
        FrameLayout.LayoutParams layoutParams12 = new FrameLayout.LayoutParams(-1, C2325j1.m1518a(getContext(), 90.0f));
        layoutParams12.rightMargin = C2325j1.m1518a(getContext(), 15.0f);
        layoutParams12.leftMargin = C2325j1.m1518a(getContext(), 8.0f);
        layoutParams12.bottomMargin = C2325j1.m1518a(getContext(), 8.0f);
        layoutParams12.gravity = 80;
        m1788a(this.f4106j, AbstractC2533f.f3892j);
        this.f4102f = new TextView(getContext());
        FrameLayout.LayoutParams layoutParams13 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams13.gravity = 1;
        layoutParams13.topMargin = C2325j1.m1518a(getContext(), 23.0f);
        this.f4102f.setText(this.f4081b.f3658b ? "摇一摇或点击查看详情" : "点击查看详情");
        this.f4102f.setTextColor(-1);
        this.f4102f.setTextSize(2, 16.0f);
        this.f4106j.addView(this.f4102f, layoutParams13);
        frameLayout6.addView(this.f4106j, layoutParams12);
        FrameLayout frameLayout7 = this.f4103g;
        TextView textView4 = new TextView(getContext());
        FrameLayout.LayoutParams layoutParams14 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams14.gravity = 81;
        layoutParams14.bottomMargin = C2325j1.m1518a(getContext(), 8.0f);
        textView4.setLayoutParams(layoutParams14);
        C2468g0 c2468g04 = this.f4080a;
        if (c2468g04 != null && (c2455a = c2468g04.f3685b) != null) {
            str3 = c2455a.f3644e;
        }
        textView4.setText(str3);
        textView4.setTextColor(Color.parseColor("#797979"));
        textView4.setTextSize(2, 10.0f);
        textView4.setMaxLines(1);
        textView4.setVisibility(8);
        frameLayout7.addView(textView4);
        this.f4105i = textView4;
        FrameLayout frameLayout8 = this.f4103g;
        this.f4107k = new FrameLayout(getContext());
        FrameLayout.LayoutParams layoutParams15 = new FrameLayout.LayoutParams(C2325j1.m1518a(getContext(), 85.0f), C2325j1.m1518a(getContext(), 78.0f));
        ImageView imageView2 = new ImageView(getContext());
        FrameLayout.LayoutParams layoutParams16 = new FrameLayout.LayoutParams(C2325j1.m1518a(getContext(), 35.0f), C2325j1.m1518a(getContext(), 35.0f));
        m1789a(imageView2, AbstractC2533f.f3889g);
        ImageView imageView3 = new ImageView(getContext());
        FrameLayout.LayoutParams layoutParams17 = new FrameLayout.LayoutParams(C2325j1.m1518a(getContext(), 67.0f), C2325j1.m1518a(getContext(), 60.0f));
        layoutParams17.gravity = 85;
        m1789a(imageView3, AbstractC2533f.f3890h);
        this.f4107k.addView(imageView2, layoutParams16);
        this.f4107k.addView(imageView3, layoutParams17);
        layoutParams15.gravity = 85;
        frameLayout8.addView(this.f4107k, layoutParams15);
    }
}
