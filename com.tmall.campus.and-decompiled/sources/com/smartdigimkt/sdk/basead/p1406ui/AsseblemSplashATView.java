package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1372n2.AbstractC18332n;
import com.smartdigimkt.p1372n2.C18338t;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1396r1.C18636i;
import com.smartdigimkt.p1396r1.C18644j;
import com.smartdigimkt.p1396r1.C18652k;
import com.smartdigimkt.p1396r1.C18676n;
import com.smartdigimkt.p1396r1.RunnableC18684o;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.component.CTAButtonLayout;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class AsseblemSplashATView extends BaseSdkSplashATView {

    /* JADX INFO: renamed from: i0 */
    public TextView f69002i0;

    /* JADX INFO: renamed from: j0 */
    public TextView f69003j0;

    /* JADX INFO: renamed from: k0 */
    public RoundImageView f69004k0;

    public AsseblemSplashATView(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView, com.smartdigimkt.sdk.basead.p1406ui.BaseSplashATView
    public void beforeSplashEndCardShow() {
        super.beforeSplashEndCardShow();
        TextView textView = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ad_title", "id"));
        View viewFindViewById = findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ad_cta_layout", "id"));
        TextView textView2 = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_desc", "id"));
        RoundImageView roundImageView = (RoundImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_icon", "id"));
        if (textView != null) {
            textView.setVisibility(8);
        }
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        if (roundImageView != null) {
            roundImageView.setVisibility(8);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: d */
    public final void mo77712d() {
        View viewInflate = this.f69038b.f66605r.f66907m == 2 ? LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ad_layout_asseblem_vertical_land", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this) : LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ad_layout_asseblem_vertical_port", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        mo77775n();
        C18338t c18338t = this.f69164Q;
        if (c18338t != null) {
            c18338t.f67966c = -102;
            c18338t.f67975l = new C18636i(this);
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
        C18478m.m77456a(getContext()).m77460a(new C18480o(1, this.f69039c.f66774f), getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels, new C18676n(this, frameLayout, wrapRoundImageView, roundImageView));
        if (this.f69038b.f66605r.f66883e != 1) {
            this.f69046j.add(wrapRoundImageView);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView
    /* JADX INFO: renamed from: o */
    public final void mo77714o() {
        findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ad_bottom_container", "id"));
        this.f69002i0 = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ad_title", "id"));
        this.f69003j0 = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_desc", "id"));
        this.f69004k0 = (RoundImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_icon", "id"));
        this.f69049m = findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ad_cta_layout", "id"));
        if (TextUtils.isEmpty(this.f69039c.f66773e)) {
            AbstractC18332n.m77344a((ImageView) this.f69004k0, false);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f69004k0.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.rightMargin = 0;
                this.f69004k0.setLayoutParams(layoutParams);
            }
            if (this.f69038b.f66605r.f66907m != 2) {
                TextView textView = this.f69002i0;
                if (textView != null) {
                    textView.setGravity(17);
                }
                TextView textView2 = this.f69003j0;
                if (textView2 != null) {
                    textView2.setGravity(17);
                }
            }
        } else {
            this.f69004k0.setVisibility(0);
            this.f69004k0.setNeedRadiu(true);
            this.f69004k0.setRadiusInDip(12);
            int i = this.f69004k0.getLayoutParams().width;
            C18478m.m77456a(getContext()).m77460a(new C18480o(1, this.f69039c.f66773e), i, i, new C18644j(this));
        }
        if (this.f69038b.f66605r.f66883e != 1) {
            this.f69046j.add(this.f69004k0);
        }
        if (TextUtils.isEmpty(this.f69039c.f66769c)) {
            this.f69002i0.setVisibility(4);
        } else {
            this.f69002i0.setText(this.f69039c.f66769c);
            this.f69002i0.setVisibility(0);
        }
        if (this.f69038b.f66605r.f66883e != 1) {
            this.f69046j.add(this.f69002i0);
        }
        View view = this.f69049m;
        if (view != null) {
            if (view instanceof CTAButtonLayout) {
                ((CTAButtonLayout) view).initSetting(this.f69039c, this.f69038b, false, new C18652k(this));
                ((CTAButtonLayout) this.f69049m).changeMinorButtonStyle();
            }
            this.f69046j.add(this.f69049m);
        }
        if (this.f69003j0 != null) {
            if (TextUtils.isEmpty(this.f69039c.f66771d)) {
                this.f69003j0.setVisibility(8);
            } else {
                this.f69003j0.setText(this.f69039c.f66771d);
            }
            if (this.f69038b.f66605r.f66883e != 1) {
                this.f69046j.add(this.f69003j0);
            }
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView
    /* JADX INFO: renamed from: p */
    public final void mo77715p() {
        int i = this.f69038b.f66605r.f66849S;
        if (i < 0) {
            i = 100;
        }
        m77724a(i, new RunnableC18684o(this));
    }

    public AsseblemSplashATView(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, InterfaceC18164a interfaceC18164a) {
        super(context, c18016a, abstractC18074c, interfaceC18164a);
    }
}
