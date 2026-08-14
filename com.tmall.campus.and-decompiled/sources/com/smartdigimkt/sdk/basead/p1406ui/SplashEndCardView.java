package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.anythink.core.common.p114a.C4522b;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1383p1.C18444d;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1396r1.C18619f6;
import com.smartdigimkt.p1396r1.C18627g6;
import com.smartdigimkt.p1396r1.C18635h6;
import com.smartdigimkt.p1396r1.C18643i6;
import com.smartdigimkt.p1396r1.InterfaceC18597d0;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18603d6;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18611e6;
import com.smartdigimkt.p1419v.AbstractC19048a0;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.component.CTAButtonLayout;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class SplashEndCardView extends BaseEndCardView {

    /* JADX INFO: renamed from: e */
    public final String f69461e;

    /* JADX INFO: renamed from: f */
    public final RoundImageView f69462f;

    /* JADX INFO: renamed from: g */
    public final TextView f69463g;

    /* JADX INFO: renamed from: h */
    public final TextView f69464h;

    /* JADX INFO: renamed from: i */
    public final CTAButtonLayout f69465i;

    /* JADX INFO: renamed from: j */
    public final TextView f69466j;

    /* JADX INFO: renamed from: k */
    public final BaseShakeView f69467k;

    /* JADX INFO: renamed from: l */
    public final ImageView f69468l;

    /* JADX INFO: renamed from: m */
    public long f69469m;

    /* JADX INFO: renamed from: n */
    public final ViewOnClickListenerC18603d6 f69470n;

    public SplashEndCardView(Context context, AbstractC18074c abstractC18074c, C18016a c18016a) {
        View viewFindViewById;
        super(context, abstractC18074c, c18016a);
        this.f69461e = "Skip";
        ViewOnClickListenerC18603d6 viewOnClickListenerC18603d6 = new ViewOnClickListenerC18603d6(this);
        this.f69470n = viewOnClickListenerC18603d6;
        this.f69461e = getResources().getString(AbstractC19247k.m78322a(getContext(), "myoffer_splash_skip_text", "string"));
        View viewInflate = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_splash_endcard", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, true);
        RoundImageView roundImageView = (RoundImageView) viewInflate.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_endcard_icon", "id"));
        this.f69462f = roundImageView;
        CTAButtonLayout cTAButtonLayout = (CTAButtonLayout) viewInflate.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_endcard_cta", "id"));
        this.f69465i = cTAButtonLayout;
        this.f69463g = (TextView) viewInflate.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_endcard_title", "id"));
        this.f69464h = (TextView) viewInflate.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_endcard_desc", "id"));
        TextView textView = (TextView) viewInflate.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_endcard_count_down_text", "id"));
        this.f69466j = textView;
        this.f69467k = (BaseShakeView) viewInflate.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_endcard_shake_hint_text", "id"));
        this.f69468l = (ImageView) viewInflate.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_endcard_top_bg", "id"));
        this.f69068a.getClass();
        setOnClickListener(viewOnClickListenerC18603d6);
        if (roundImageView != null) {
            roundImageView.setNeedRadiu(true);
            roundImageView.setRadiusInDip(12);
        }
        if (cTAButtonLayout != null) {
            this.f69068a.getClass();
            cTAButtonLayout.setOnClickListener(viewOnClickListenerC18603d6);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(AbstractC19247k.m78321a(getContext(), 12.0f));
        setBackground(gradientDrawable);
        if (textView != null) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(Integer.MIN_VALUE);
            gradientDrawable2.setCornerRadius(AbstractC19247k.m78321a(getContext(), 12.0f));
            textView.setBackground(gradientDrawable2);
            textView.setOnClickListener(new ViewOnClickListenerC18611e6(this));
        }
        if (TextUtils.isEmpty(this.f69068a.f66769c) && TextUtils.isEmpty(this.f69068a.f66771d) && (viewFindViewById = viewInflate.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_endcard_header_container", "id"))) != null) {
            viewFindViewById.getLayoutParams().height = AbstractC19247k.m78321a(getContext(), 240.0f);
        }
        String strM77413b = C18444d.m77410a().m77413b(C4522b.d.f10991e);
        if (TextUtils.isEmpty(strM77413b)) {
            return;
        }
        AbstractC19048a0.m77961a().m77460a(new C18480o(3, strM77413b), -1, -1, new C18619f6(this));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseEndCardView
    /* JADX INFO: renamed from: a */
    public final void mo77740a() {
    }

    public void init(InterfaceC18597d0 interfaceC18597d0, long j) {
        this.mListener = interfaceC18597d0;
        String str = this.f69068a.f66773e;
        if (TextUtils.isEmpty(str)) {
            str = this.f69068a.f66774f;
        }
        int iM78321a = AbstractC19247k.m78321a(getContext(), 60.0f);
        C18478m.m77456a(getContext()).m77460a(new C18480o(1, str), iM78321a, iM78321a, new C18627g6(this, str));
        CTAButtonLayout cTAButtonLayout = this.f69465i;
        if (cTAButtonLayout != null) {
            cTAButtonLayout.initSetting(this.f69068a, this.f69069b, true, new C18635h6(this));
        }
        if (TextUtils.isEmpty(this.f69068a.f66769c)) {
            this.f69463g.setVisibility(8);
        } else {
            this.f69463g.setVisibility(0);
            this.f69463g.setText(this.f69068a.f66769c);
        }
        if (TextUtils.isEmpty(this.f69068a.f66771d)) {
            this.f69464h.setVisibility(8);
        } else {
            this.f69464h.setVisibility(0);
            this.f69464h.setText(this.f69068a.f66771d);
        }
        if (AbstractC19080z.m77987a(this.f69069b)) {
            this.f69467k.setVisibility(0);
            this.f69467k.setShakeSetting(this.f69069b.f66605r, this.f69068a.f66783o);
            if (this.f69070c.f66883e != 1) {
                this.f69068a.getClass();
                this.f69467k.setOnClickListener(this.f69470n);
            }
            this.f69467k.setOnShakeListener(new C18643i6(this), this.f69070c);
        } else {
            this.f69467k.setVisibility(8);
        }
        this.f69469m = j;
    }

    public void onCountDownTick(long j) {
        TextView textView = this.f69466j;
        if (textView != null) {
            textView.setText((j / 1000) + "s | " + this.f69461e);
        }
    }
}
