package com.smartdigimkt.p1372n2;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1348j2.InterfaceC18106a;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView;

/* JADX INFO: renamed from: com.smartdigimkt.n2.t */
/* JADX INFO: loaded from: classes6.dex */
public final class C18338t {

    /* JADX INFO: renamed from: a */
    public final AbstractC18074c f67964a;

    /* JADX INFO: renamed from: b */
    public final AbstractC18075d f67965b;

    /* JADX INFO: renamed from: c */
    public int f67966c;

    /* JADX INFO: renamed from: d */
    public View f67967d;

    /* JADX INFO: renamed from: e */
    public View f67968e;

    /* JADX INFO: renamed from: f */
    public View f67969f;

    /* JADX INFO: renamed from: g */
    public View f67970g;

    /* JADX INFO: renamed from: h */
    public View f67971h;

    /* JADX INFO: renamed from: i */
    public View f67972i;

    /* JADX INFO: renamed from: j */
    public View f67973j;

    /* JADX INFO: renamed from: k */
    public View f67974k;

    /* JADX INFO: renamed from: l */
    public InterfaceC18106a f67975l;

    public C18338t(AbstractC18074c abstractC18074c, AbstractC18075d abstractC18075d) {
        this.f67964a = abstractC18074c;
        this.f67965b = abstractC18075d;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x03da  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m77352a(Context context, View view) {
        boolean z;
        View view2;
        this.f67967d = view;
        if (view == null || this.f67964a == null || !AbstractC19080z.m77990a(this.f67965b)) {
            return;
        }
        View viewFindViewById = this.f67967d.findViewById(AbstractC19247k.m78322a(context, "myoffer_include_invalid_button_full_screen", "id"));
        this.f67972i = viewFindViewById;
        if (viewFindViewById == null) {
            this.f67972i = this.f67967d.findViewById(AbstractC19247k.m78322a(context, "myoffer_fl_invalid_btn", "id"));
        }
        this.f67968e = this.f67967d.findViewById(AbstractC19247k.m78322a(context, "myoffer_splash_ad_bottom_container", "id"));
        this.f67971h = this.f67967d.findViewById(AbstractC19247k.m78322a(context, "myoffer_ll_top_content", "id"));
        this.f67969f = this.f67967d.findViewById(AbstractC19247k.m78322a(context, "myoffer_panel_cta_layout", "id"));
        this.f67970g = this.f67967d.findViewById(AbstractC19247k.m78322a(context, "myoffer_shake_hint_text", "id"));
        this.f67974k = this.f67967d.findViewById(AbstractC19247k.m78322a(context, "myoffer_ll_title_desc_container", "id"));
        View view3 = this.f67972i;
        if (view3 != null) {
            this.f67973j = view3.findViewById(AbstractC19247k.m78322a(context, "myoffer_invalid_btn", "id"));
        }
        if (this.f67972i == null) {
            return;
        }
        if (TextUtils.equals(String.valueOf(this.f67965b.f66871a), "4")) {
            if (this.f67969f == null) {
                this.f67969f = this.f67967d.findViewById(AbstractC19247k.m78322a(context, "myoffer_splash_ad_cta_layout", "id"));
            }
            if (this.f67970g == null) {
                this.f67970g = this.f67967d.findViewById(AbstractC19247k.m78322a(context, "myoffer_shake_view", "id"));
            }
            if (BaseSdkSplashATView.isSinglePicture(this.f67964a, this.f67965b)) {
                this.f67972i.setPadding(0, AbstractC19247k.m78321a(context, 26.0f), 0, 0);
                m77351a(context, this.f67969f, 100.0f);
                m77351a(context, this.f67970g, 100.0f);
            } else if (this.f67965b.f66907m == 2) {
                this.f67972i.setPadding(0, 0, 0, 0);
                View view4 = this.f67973j;
                if (view4 != null && view4.getLayoutParams() != null) {
                    ViewGroup.LayoutParams layoutParams = this.f67973j.getLayoutParams();
                    layoutParams.height = AbstractC19247k.m78321a(context, 46.0f);
                    this.f67973j.setLayoutParams(layoutParams);
                    this.f67973j.setPadding((int) ((context.getResources().getDisplayMetrics().density * 31.0f) + 0.5f), (int) ((context.getResources().getDisplayMetrics().density * 13.0f) + 0.5f), (int) ((context.getResources().getDisplayMetrics().density * 33.0f) + 0.5f), (int) ((context.getResources().getDisplayMetrics().density * 13.0f) + 0.5f));
                    this.f67973j.setBackgroundResource(AbstractC19247k.m78322a(context, "myoffer_invalid_button_shape_radius_24", "drawable"));
                }
                View view5 = this.f67974k;
                if (view5 != null && view5.getLayoutParams() != null) {
                    ViewGroup.LayoutParams layoutParams2 = this.f67974k.getLayoutParams();
                    if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams2;
                        layoutParams3.addRule(0, AbstractC19247k.m78322a(context, "myoffer_fl_invalid_btn", "id"));
                        layoutParams3.rightMargin = AbstractC19247k.m78321a(context, 10.0f);
                        this.f67974k.setLayoutParams(layoutParams3);
                    }
                    this.f67974k.setPadding(0, 0, 0, 0);
                }
            } else {
                this.f67972i.setPadding(0, AbstractC19247k.m78321a(context, 26.0f), 0, 0);
                View view6 = this.f67968e;
                if (view6 != null) {
                    view6.setPadding(0, (int) ((context.getResources().getDisplayMetrics().density * 25.0f) + 0.5f), 0, 0);
                }
            }
            this.f67972i.setVisibility(0);
            View view7 = this.f67972i;
            if (view7 == null) {
                return;
            }
            view7.setOnClickListener(new ViewOnClickListenerC18335q(this));
            return;
        }
        int i = this.f67966c;
        if (i != -101) {
            switch (i) {
                case 101:
                case 105:
                    this.f67972i.setPadding(0, AbstractC19247k.m78321a(context, 26.0f), 0, 0);
                    if (!TextUtils.isEmpty(this.f67964a.f66773e)) {
                        m77351a(context, this.f67969f, 84.0f);
                        m77351a(context, this.f67970g, 138.0f);
                    }
                    z = false;
                    break;
                case 102:
                case 106:
                    this.f67972i.setPadding(0, AbstractC19247k.m78321a(context, 10.0f), 0, 0);
                    if (!TextUtils.isEmpty(this.f67964a.f66773e)) {
                        m77351a(context, this.f67971h, 144.0f);
                        m77351a(context, this.f67969f, 54.0f);
                        m77351a(context, this.f67970g, 108.0f);
                    }
                    z = false;
                    break;
                case 103:
                case 104:
                case 107:
                    if (AbstractC19244h.m78310y(context) != 2) {
                        this.f67972i.setPadding(0, AbstractC19247k.m78321a(context, 10.0f), 0, 0);
                        z = false;
                    } else {
                        View view8 = this.f67973j;
                        if (view8 != null && view8.getLayoutParams() != null) {
                            ViewGroup.LayoutParams layoutParams4 = this.f67973j.getLayoutParams();
                            layoutParams4.width = AbstractC19247k.m78321a(context, 80.0f);
                            layoutParams4.height = (int) ((context.getResources().getDisplayMetrics().density * 48.0f) + 0.5f);
                            this.f67973j.setLayoutParams(layoutParams4);
                            this.f67973j.setPadding((int) ((context.getResources().getDisplayMetrics().density * 34.0f) + 0.5f), (int) ((context.getResources().getDisplayMetrics().density * 14.0f) + 0.5f), (int) ((context.getResources().getDisplayMetrics().density * 34.0f) + 0.5f), (int) ((context.getResources().getDisplayMetrics().density * 14.0f) + 0.5f));
                            this.f67973j.setBackgroundResource(AbstractC19247k.m78322a(context, "myoffer_invalid_button_shape_radius_24", "drawable"));
                        }
                        z = true;
                    }
                    break;
                case 108:
                    if (AbstractC19244h.m78310y(context) == 2) {
                        this.f67972i.setPadding(0, 0, 0, 0);
                        View view9 = this.f67973j;
                        if (view9 != null) {
                            ViewGroup.LayoutParams layoutParams5 = view9.getLayoutParams();
                            layoutParams5.height = AbstractC19247k.m78321a(context, 48.0f);
                            this.f67973j.setLayoutParams(layoutParams5);
                            this.f67973j.setPadding((int) ((context.getResources().getDisplayMetrics().density * 34.0f) + 0.5f), (int) ((context.getResources().getDisplayMetrics().density * 14.0f) + 0.5f), (int) ((context.getResources().getDisplayMetrics().density * 34.0f) + 0.5f), (int) ((context.getResources().getDisplayMetrics().density * 14.0f) + 0.5f));
                            this.f67973j.setBackgroundResource(AbstractC19247k.m78322a(context, "myoffer_invalid_button_shape_radius_24", "drawable"));
                        }
                        if (this.f67966c == -101) {
                            ViewGroup.LayoutParams layoutParams6 = this.f67972i.getLayoutParams();
                            layoutParams6.width = -2;
                            if (layoutParams6 instanceof RelativeLayout.LayoutParams) {
                                RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) layoutParams6;
                                layoutParams7.addRule(11);
                                layoutParams7.rightMargin = AbstractC19247k.m78321a(context, 20.0f);
                                layoutParams7.bottomMargin = (int) ((context.getResources().getDisplayMetrics().density * 30.0f) + 0.5f);
                            }
                            this.f67972i.setLayoutParams(layoutParams6);
                        }
                    } else {
                        this.f67972i.setPadding(0, AbstractC19247k.m78321a(context, 26.0f), 0, 0);
                        m77351a(context, this.f67969f, 100.0f);
                        m77351a(context, this.f67970g, 152.0f);
                        if (this.f67966c == -101) {
                            m77351a(context, this.f67972i, 35.0f);
                        }
                    }
                    z = false;
                    break;
                default:
                    if (AbstractC19244h.m78310y(context) == 2) {
                        this.f67972i.setPadding(0, 0, 0, 0);
                        View view10 = this.f67973j;
                        if (view10 != null) {
                            ViewGroup.LayoutParams layoutParams8 = view10.getLayoutParams();
                            layoutParams8.height = AbstractC19247k.m78321a(context, 48.0f);
                            this.f67973j.setLayoutParams(layoutParams8);
                            this.f67973j.setPadding((int) ((context.getResources().getDisplayMetrics().density * 34.0f) + 0.5f), (int) ((context.getResources().getDisplayMetrics().density * 14.0f) + 0.5f), (int) ((context.getResources().getDisplayMetrics().density * 34.0f) + 0.5f), (int) ((context.getResources().getDisplayMetrics().density * 14.0f) + 0.5f));
                            this.f67973j.setBackgroundResource(AbstractC19247k.m78322a(context, "myoffer_invalid_button_shape_radius_24", "drawable"));
                        }
                        View view11 = this.f67974k;
                        if (view11 != null && view11.getLayoutParams() != null) {
                            ViewGroup.LayoutParams layoutParams9 = this.f67974k.getLayoutParams();
                            if (layoutParams9 instanceof RelativeLayout.LayoutParams) {
                                RelativeLayout.LayoutParams layoutParams10 = (RelativeLayout.LayoutParams) layoutParams9;
                                layoutParams10.addRule(0, AbstractC19247k.m78322a(context, "myoffer_fl_invalid_btn", "id"));
                                this.f67974k.setLayoutParams(layoutParams10);
                            }
                        }
                        if (this.f67966c == -100) {
                            ViewGroup.LayoutParams layoutParams11 = this.f67972i.getLayoutParams();
                            layoutParams11.width = -2;
                            if (layoutParams11 instanceof RelativeLayout.LayoutParams) {
                                RelativeLayout.LayoutParams layoutParams12 = (RelativeLayout.LayoutParams) layoutParams11;
                                layoutParams12.addRule(11);
                                layoutParams12.rightMargin = AbstractC19247k.m78321a(context, 20.0f);
                                layoutParams12.bottomMargin = (int) ((context.getResources().getDisplayMetrics().density * 30.0f) + 0.5f);
                            }
                            this.f67972i.setLayoutParams(layoutParams11);
                        }
                    } else {
                        this.f67972i.setPadding(0, AbstractC19247k.m78321a(context, 26.0f), 0, 0);
                        View view12 = this.f67968e;
                        if (view12 != null) {
                            view12.setPadding(0, 0, 0, 0);
                        }
                        View view13 = this.f67971h;
                        if (view13 != null) {
                            ViewGroup.LayoutParams layoutParams13 = view13.getLayoutParams();
                            if (layoutParams13 instanceof RelativeLayout.LayoutParams) {
                                ((RelativeLayout.LayoutParams) layoutParams13).topMargin = AbstractC19247k.m78321a(context, 14.0f);
                            } else if (layoutParams13 instanceof LinearLayout.LayoutParams) {
                                ((LinearLayout.LayoutParams) layoutParams13).topMargin = AbstractC19247k.m78321a(context, 14.0f);
                            }
                        }
                        View view14 = this.f67969f;
                        if (view14 != null) {
                            ViewGroup.LayoutParams layoutParams14 = view14.getLayoutParams();
                            if (layoutParams14 instanceof RelativeLayout.LayoutParams) {
                                ((RelativeLayout.LayoutParams) layoutParams14).topMargin = AbstractC19247k.m78321a(context, 92.0f);
                            } else if (layoutParams14 instanceof LinearLayout.LayoutParams) {
                                ((LinearLayout.LayoutParams) layoutParams14).topMargin = AbstractC19247k.m78321a(context, 92.0f);
                            }
                        }
                        if (this.f67966c == -100) {
                            m77351a(context, this.f67972i, 44.0f);
                        }
                    }
                    z = false;
                    break;
            }
        }
        this.f67972i.setVisibility(0);
        if (z && (view2 = this.f67973j) != null) {
            view2.setOnClickListener(new ViewOnClickListenerC18334p(this));
            return;
        }
        View view15 = this.f67972i;
        if (view15 == null) {
            return;
        }
        view15.setOnClickListener(new ViewOnClickListenerC18335q(this));
    }

    /* JADX INFO: renamed from: a */
    public static void m77351a(Context context, View view, float f) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).bottomMargin = AbstractC19247k.m78321a(context, f);
        } else if (layoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) layoutParams).bottomMargin = AbstractC19247k.m78321a(context, f);
        }
    }
}
