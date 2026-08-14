package com.smartdigimkt.sdk.basead.p1406ui.component.emdcardimprove;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.anythink.core.common.p114a.C4522b;
import com.smartdigimkt.p1289a2.C17481o;
import com.smartdigimkt.p1289a2.C17485s;
import com.smartdigimkt.p1289a2.C17486t;
import com.smartdigimkt.p1289a2.ViewOnClickListenerC17482p;
import com.smartdigimkt.p1289a2.ViewOnClickListenerC17483q;
import com.smartdigimkt.p1289a2.ViewOnClickListenerC17484r;
import com.smartdigimkt.p1372n2.InterfaceC18331m;
import com.smartdigimkt.p1383p1.C18444d;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1419v.AbstractC19048a0;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.ScanningAnimButton;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class SecondEndCardView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public RelativeLayout f69645a;

    /* JADX INFO: renamed from: b */
    public RoundImageView f69646b;

    /* JADX INFO: renamed from: c */
    public ImageView f69647c;

    /* JADX INFO: renamed from: d */
    public TextView f69648d;

    /* JADX INFO: renamed from: e */
    public TextView f69649e;

    /* JADX INFO: renamed from: f */
    public ScanningAnimButton f69650f;

    /* JADX INFO: renamed from: g */
    public InterfaceC18331m f69651g;

    /* JADX INFO: renamed from: h */
    public ObjectAnimator f69652h;

    public SecondEndCardView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public void mo77819a() {
        LayoutInflater.from(getContext()).inflate(getLayoutInflateID(), this);
        this.f69645a = (RelativeLayout) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_second_ec_container", "id"));
        this.f69646b = (RoundImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_second_ec_ad_icon", "id"));
        this.f69647c = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_second_ec_ad_poster", "id"));
        if (AbstractC19244h.m78310y(getContext()) == 2) {
            this.f69646b.setRadiusInDip(18);
        } else {
            this.f69646b.setRadiusInDip(24);
        }
        this.f69646b.setNeedRadiu(true);
        this.f69648d = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_second_ec_ad_title", "id"));
        this.f69649e = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_second_ec_ad_desc", "id"));
        this.f69650f = (ScanningAnimButton) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_second_ec_cta", "id"));
        mo77820b();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 0.2f, 1.0f);
        this.f69652h = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(500L);
        if (this.f69647c != null) {
            String strM77413b = C18444d.m77410a().m77413b(C4522b.d.f11002p);
            if (TextUtils.isEmpty(strM77413b)) {
                return;
            }
            AbstractC19048a0.m77961a().m77460a(new C18480o(3, strM77413b), -1, -1, new C17481o(this));
        }
    }

    public void addCloseView(View view, ViewGroup.LayoutParams layoutParams) {
        RelativeLayout relativeLayout = this.f69645a;
        if (relativeLayout != null) {
            relativeLayout.addView(view, layoutParams);
        } else {
            addView(view, layoutParams);
        }
    }

    public void addComplianceElements(boolean z) {
        RelativeLayout relativeLayout;
        View viewInflate = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_include_4_element", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) null);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        if (z || (relativeLayout = this.f69645a) == null) {
            addView(viewInflate, layoutParams);
        } else {
            relativeLayout.addView(viewInflate, layoutParams);
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo77820b() {
        ScanningAnimButton scanningAnimButton = this.f69650f;
        if (scanningAnimButton != null) {
            scanningAnimButton.setOnClickListener(new ViewOnClickListenerC17482p(this));
        }
        RelativeLayout relativeLayout = this.f69645a;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new ViewOnClickListenerC17483q(this));
        }
        setOnClickListener(new ViewOnClickListenerC17484r(this));
    }

    public int getLayoutInflateID() {
        return AbstractC19247k.m78322a(getContext(), "myoffer_endcard_improve_second_endcard", DinamicConstant.DEFAULT_TEMPLATE_TYPE);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ObjectAnimator objectAnimator = this.f69652h;
        if (objectAnimator != null) {
            objectAnimator.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ObjectAnimator objectAnimator = this.f69652h;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    public void setAdDesc(String str) {
        if (this.f69649e == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f69649e.setText(str);
    }

    public void setAdIcon(String str) {
        if (this.f69646b == null || TextUtils.isEmpty(str)) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.f69646b.getLayoutParams();
        C18478m.m77456a(getContext()).m77460a(new C18480o(1, str), layoutParams.width, layoutParams.height, new C17485s(this, str));
    }

    public void setAdPoster(String str) {
        if (this.f69647c == null || TextUtils.isEmpty(str)) {
            return;
        }
        C18478m.m77456a(getContext()).m77460a(new C18480o(1, str), -1, -1, new C17486t(this, str));
    }

    public void setAdTitle(String str) {
        if (this.f69648d == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f69648d.setText(str);
    }

    public void setCTAText(String str) {
        if (this.f69650f == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f69650f.setText(str);
    }

    public void setSecondECClickListener(InterfaceC18331m interfaceC18331m) {
        this.f69651g = interfaceC18331m;
    }

    public SecondEndCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SecondEndCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        mo77819a();
    }
}
