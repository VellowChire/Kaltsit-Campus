package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.anythink.core.common.p114a.C4522b;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1372n2.C18338t;
import com.smartdigimkt.p1383p1.C18444d;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1396r1.C18572a;
import com.smartdigimkt.p1396r1.C18580b;
import com.smartdigimkt.p1396r1.C18588c;
import com.smartdigimkt.p1396r1.C18596d;
import com.smartdigimkt.p1396r1.C18620g;
import com.smartdigimkt.p1396r1.RunnableC18628h;
import com.smartdigimkt.p1419v.AbstractC19048a0;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class AsseblemCardSplashATView extends BaseNewStyleSDKSplashATView {

    /* JADX INFO: renamed from: k0 */
    public TextView f68996k0;

    /* JADX INFO: renamed from: l0 */
    public TextView f68997l0;

    /* JADX INFO: renamed from: m0 */
    public TextView f68998m0;

    /* JADX INFO: renamed from: n0 */
    public RoundImageView f68999n0;

    /* JADX INFO: renamed from: o0 */
    public SplashShakeTextHintView f69000o0;

    /* JADX INFO: renamed from: p0 */
    public ImageView f69001p0;

    public AsseblemCardSplashATView(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: d */
    public final void mo77712d() {
        View viewInflate = this.f69082i0 > this.f69083j0 ? LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ad_layout_asseblem_card_horizontal", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this) : LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ad_layout_asseblem_card_vertical", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        mo77775n();
        C18338t c18338t = this.f69164Q;
        if (c18338t != null) {
            c18338t.f67966c = -102;
            c18338t.f67975l = new C18572a(this);
            c18338t.m77352a(getContext(), viewInflate);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView
    /* JADX INFO: renamed from: m */
    public final void mo77713m() {
        this.f69137h0 = true;
        FrameLayout frameLayout = (FrameLayout) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ad_content_image_area", "id"));
        RoundImageView roundImageView = (RoundImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_bg", "id"));
        frameLayout.removeAllViews();
        WrapRoundImageView wrapRoundImageView = new WrapRoundImageView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        wrapRoundImageView.setLayoutParams(layoutParams);
        wrapRoundImageView.setNeedRadiu(false);
        wrapRoundImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        wrapRoundImageView.setVisibility(4);
        frameLayout.addView(wrapRoundImageView, layoutParams);
        frameLayout.setVisibility(0);
        roundImageView.setNeedRadiu(false);
        roundImageView.setVisibility(0);
        if (TextUtils.isEmpty(this.f69039c.f66774f)) {
            roundImageView.setBackgroundColor(Color.parseColor("#EFEFEF"));
            return;
        }
        C18478m.m77456a(getContext()).m77460a(new C18480o(1, this.f69039c.f66774f), getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels, new C18620g(this, frameLayout, wrapRoundImageView, roundImageView));
        if (this.f69038b.f66605r.f66883e != 1) {
            this.f69046j.add(wrapRoundImageView);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView
    /* JADX INFO: renamed from: o */
    public final void mo77714o() {
        this.f68996k0 = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ad_title", "id"));
        this.f68997l0 = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_desc", "id"));
        this.f68998m0 = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_cta_text", "id"));
        this.f68999n0 = (RoundImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_icon", "id"));
        this.f69049m = findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ad_cta_layout", "id"));
        this.f69000o0 = (SplashShakeTextHintView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_cta_shake", "id"));
        this.f69001p0 = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ambience_bg", "id"));
        if (TextUtils.isEmpty(this.f69039c.f66773e)) {
            AbstractC19107d.m78049a(0, 0, this.f68999n0);
        } else {
            this.f68999n0.setVisibility(0);
            this.f68999n0.setNeedRadiu(true);
            this.f68999n0.setRadiusInDip(12);
            int i = this.f68999n0.getLayoutParams().width;
            C18478m.m77456a(getContext()).m77460a(new C18480o(1, this.f69039c.f66773e), i, i, new C18580b(this));
        }
        if (TextUtils.isEmpty(this.f69039c.f66769c)) {
            AbstractC19107d.m78049a(0, 0, this.f68996k0);
        } else {
            this.f68996k0.setText(this.f69039c.f66769c);
            this.f68996k0.setVisibility(0);
        }
        if (this.f68997l0 != null) {
            if (TextUtils.isEmpty(this.f69039c.f66771d)) {
                this.f68997l0.setVisibility(8);
            } else {
                this.f68997l0.setText(this.f69039c.f66771d);
            }
        }
        View view = this.f69049m;
        if (view != null) {
            this.f69046j.add(view);
        }
        if (AbstractC19080z.m77987a(this.f69038b)) {
            TextView textView = this.f68998m0;
            if (textView != null) {
                textView.setVisibility(8);
            }
            SplashShakeTextHintView splashShakeTextHintView = this.f69000o0;
            if (splashShakeTextHintView != null) {
                if (this.f69082i0 > this.f69083j0) {
                    splashShakeTextHintView.setTextSize(17);
                }
                this.f69000o0.setVisibility(0);
                this.f69000o0.setShakeSetting(this.f69038b.f66605r, this.f69039c.f66783o);
                this.f69000o0.setOnShakeListener(new C18588c(this), this.f69038b.f66605r);
            }
        } else {
            if (this.f68998m0 != null && this.f69082i0 > this.f69083j0) {
                if (TextUtils.isEmpty(this.f69039c.f66776h)) {
                    this.f68998m0.setText(AbstractC19080z.m77984a(getContext(), this.f69039c));
                } else {
                    this.f68998m0.setText(this.f69039c.f66776h);
                }
            }
            SplashShakeTextHintView splashShakeTextHintView2 = this.f69000o0;
            if (splashShakeTextHintView2 != null) {
                splashShakeTextHintView2.setVisibility(8);
            }
        }
        if (this.f69001p0 != null) {
            String strM77413b = C18444d.m77410a().m77413b(C4522b.d.f10996j);
            if (TextUtils.isEmpty(strM77413b)) {
                return;
            }
            AbstractC19048a0.m77961a().m77460a(new C18480o(3, strM77413b), -1, -1, new C18596d(this));
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView
    /* JADX INFO: renamed from: p */
    public final void mo77715p() {
        int i = this.f69038b.f66605r.f66849S;
        if (i < 0) {
            i = 100;
        }
        m77724a(i, new RunnableC18628h(this));
    }

    public AsseblemCardSplashATView(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, InterfaceC18164a interfaceC18164a) {
        super(context, c18016a, abstractC18074c, interfaceC18164a);
    }
}
