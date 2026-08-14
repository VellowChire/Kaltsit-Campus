package com.smartdigimkt.p1287a0;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.alibaba.fastjson.asm.Opcodes;
import com.anythink.core.common.p114a.C4522b;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1372n2.C18330l;
import com.smartdigimkt.p1372n2.InterfaceC18331m;
import com.smartdigimkt.p1383p1.C18444d;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1419v.AbstractC19048a0;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.component.CTAButtonLayout;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: renamed from: com.smartdigimkt.a0.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C17465g {

    /* JADX INFO: renamed from: a */
    public final CTAButtonLayout f64985a;

    /* JADX INFO: renamed from: b */
    public final ImageView f64986b;

    /* JADX INFO: renamed from: c */
    public final View f64987c;

    /* JADX INFO: renamed from: d */
    public final View f64988d;

    /* JADX INFO: renamed from: e */
    public ValueAnimator f64989e;

    /* JADX INFO: renamed from: f */
    public boolean f64990f;

    /* JADX INFO: renamed from: g */
    public boolean f64991g;

    /* JADX INFO: renamed from: h */
    public int f64992h;

    /* JADX INFO: renamed from: i */
    public int f64993i;

    public C17465g(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(AbstractC19247k.m78322a(context, "myoffer_letter_top_layout", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) null);
        this.f64987c = viewInflate;
        View view = new View(context);
        this.f64988d = view;
        view.setBackgroundResource(AbstractC19247k.m78322a(context, "myoffer_letter_bottom", "drawable"));
        this.f64985a = (CTAButtonLayout) viewInflate.findViewById(AbstractC19247k.m78322a(context, "myoffer_panel_cta_layout", "id"));
        this.f64986b = (ImageView) viewInflate.findViewById(AbstractC19247k.m78322a(context, "myoffer_letter_icon", "id"));
        String strM77413b = C18444d.m77410a().m77413b(C4522b.d.f10989c);
        String strM77413b2 = C18444d.m77410a().m77413b(C4522b.d.f10990d);
        if (!TextUtils.isEmpty(strM77413b)) {
            AbstractC19048a0.m77961a().m77460a(new C18480o(3, strM77413b), -1, -1, new C17459a(this, context));
        }
        if (TextUtils.isEmpty(strM77413b2)) {
            return;
        }
        AbstractC19048a0.m77961a().m77460a(new C18480o(3, strM77413b2), -1, -1, new C17460b(this, context));
    }

    /* JADX INFO: renamed from: a */
    public final void m76469a(RelativeLayout relativeLayout, int i) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(8, i);
        this.f64987c.setLayoutParams(layoutParams);
        relativeLayout.addView(this.f64987c, layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(8, this.f64987c.getId());
        layoutParams2.addRule(5, this.f64987c.getId());
        layoutParams2.addRule(7, this.f64987c.getId());
        relativeLayout.addView(this.f64988d, 0, layoutParams2);
    }

    /* JADX INFO: renamed from: a */
    public final void m76468a(int i) {
        this.f64992h = (i * 111) / 300;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f64987c.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = this.f64992h;
        this.f64987c.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f64988d.getLayoutParams();
        layoutParams2.width = i;
        layoutParams2.height = (layoutParams.height * 200) / 111;
        this.f64988d.setLayoutParams(layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.f64985a.getLayoutParams();
        layoutParams3.height = (layoutParams.height * 48) / Opcodes.IAND;
        layoutParams3.bottomMargin = (this.f64992h / 129) * 35;
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.f64986b.getLayoutParams();
        int i2 = this.f64992h;
        layoutParams4.bottomMargin = (i2 / 129) * 35;
        this.f64993i = i2 / 3;
    }

    /* JADX INFO: renamed from: a */
    public final void m76467a() {
        this.f64991g = true;
        try {
            ValueAnimator valueAnimator = this.f64989e;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                return;
            }
            this.f64989e.cancel();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76470a(AbstractC18074c abstractC18074c, C18016a c18016a, InterfaceC18331m interfaceC18331m) {
        if (!TextUtils.isEmpty(abstractC18074c.f66780l)) {
            this.f64985a.initSetting(abstractC18074c, c18016a, false, new C17461c(interfaceC18331m));
            this.f64985a.setOnClickListener(new ViewOnClickListenerC17462d(interfaceC18331m));
            this.f64986b.setVisibility(8);
            this.f64985a.setVisibility(0);
        } else {
            this.f64985a.setVisibility(8);
            this.f64986b.setVisibility(0);
        }
        new C18330l(abstractC18074c, c18016a).m77342a(this.f64987c);
    }
}
