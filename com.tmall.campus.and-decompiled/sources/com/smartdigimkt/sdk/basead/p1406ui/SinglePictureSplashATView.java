package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1372n2.C18338t;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1396r1.C18587b6;
import com.smartdigimkt.p1396r1.C18761y5;
import com.smartdigimkt.p1396r1.RunnableC18595c6;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.api.SDMSDK;
import com.smartdigimkt.sdk.basead.p1406ui.component.CTAButtonLayout;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class SinglePictureSplashATView extends BaseSdkSplashATView {

    /* JADX INFO: renamed from: i0 */
    public static final /* synthetic */ int f69460i0 = 0;

    public SinglePictureSplashATView(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: d */
    public final void mo77712d() {
        View viewInflate = this.f69038b.f66605r.f66907m == 2 ? LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ad_layout_single_land", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this) : LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ad_layout_single_port", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        mo77775n();
        C18338t c18338t = this.f69164Q;
        if (c18338t != null) {
            c18338t.f67966c = -102;
            c18338t.f67975l = new C18761y5(this);
            c18338t.m77352a(getContext(), viewInflate);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView
    /* JADX INFO: renamed from: m */
    public final void mo77713m() {
        this.f69137h0 = true;
        C18478m.m77456a(getContext()).m77460a(new C18480o(1, this.f69039c.f66774f), getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels, new C18587b6(this));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView
    /* JADX INFO: renamed from: o */
    public final void mo77714o() {
        View view;
        this.f69049m = findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ad_cta_layout", "id"));
        if (this.f69039c.mo76847e() == 4) {
            try {
                View directlySplashCTAButton = SDMSDK.getInstance().getDirectlyOfferSetting().getDirectlySplashCTAButton();
                if (directlySplashCTAButton != null) {
                    try {
                        int iIndexOfChild = indexOfChild(this.f69049m);
                        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f69049m.getLayoutParams();
                        this.f69049m.setVisibility(8);
                        this.f69049m = directlySplashCTAButton;
                        if (directlySplashCTAButton.getLayoutParams() != null && (directlySplashCTAButton.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
                            layoutParams = (RelativeLayout.LayoutParams) directlySplashCTAButton.getLayoutParams();
                        }
                        AbstractC19107d.m78052a(directlySplashCTAButton);
                        addView(directlySplashCTAButton, iIndexOfChild, layoutParams);
                        if (C19229g.m78213f().m78231k()) {
                            Log.d(this.f69037a, "DIRECTLY Splash View replace cta success");
                        }
                    } catch (Throwable unused) {
                        Log.w(this.f69037a, "DIRECTLY Splash View replace cta fail");
                        this.f69049m = findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ad_cta_layout", "id"));
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        C18016a c18016a = this.f69038b;
        if (c18016a.f66605r == null || (view = this.f69049m) == null) {
            return;
        }
        if (view instanceof CTAButtonLayout) {
            ((CTAButtonLayout) view).initSetting(this.f69039c, c18016a, false, null);
        } else if (view instanceof TextView) {
            if (TextUtils.isEmpty(this.f69039c.f66776h)) {
                ((TextView) this.f69049m).setText(AbstractC19080z.m77984a(getContext(), this.f69039c));
            } else {
                ((TextView) this.f69049m).setText(this.f69039c.f66776h);
            }
        }
        if (AbstractC19080z.m77987a(this.f69038b)) {
            this.f69049m.setVisibility(8);
        } else {
            this.f69046j.add(this.f69049m);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView
    /* JADX INFO: renamed from: p */
    public final void mo77715p() {
        int i = this.f69038b.f66605r.f66849S;
        if (i < 0) {
            i = 100;
        }
        m77724a(i, new RunnableC18595c6(this));
    }

    public SinglePictureSplashATView(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, InterfaceC18164a interfaceC18164a) {
        super(context, c18016a, abstractC18074c, interfaceC18164a);
    }
}
