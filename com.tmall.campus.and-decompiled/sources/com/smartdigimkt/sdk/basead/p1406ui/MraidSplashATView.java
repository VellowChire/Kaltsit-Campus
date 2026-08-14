package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1372n2.C18338t;
import com.smartdigimkt.p1396r1.C18577a4;
import com.smartdigimkt.p1396r1.C18585b4;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class MraidSplashATView extends BaseSplashATView {

    /* JADX INFO: renamed from: c0 */
    public static final /* synthetic */ int f69321c0 = 0;

    /* JADX INFO: renamed from: b0 */
    public MraidContainerView f69322b0;

    public MraidSplashATView(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: d */
    public final void mo77712d() {
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_web_splash_ad_layout", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        C18338t c18338t = this.f69164Q;
        if (c18338t != null) {
            c18338t.f67966c = -102;
            c18338t.f67975l = new C18577a4(this);
            c18338t.m77352a(getContext(), this);
        }
        if (this.f69061y != null) {
            m77725a(this);
            View viewFindViewById = findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_skip_area", "id"));
            this.f69061y.getClass();
            if (viewFindViewById != null) {
                new WeakReference(viewFindViewById);
            }
        }
        MraidContainerView mraidContainerView = new MraidContainerView(getContext(), this.f69039c, this.f69038b, this.f69061y, new C18585b4(this));
        this.f69322b0 = mraidContainerView;
        mraidContainerView.setNeedRegisterVolumeChangeReceiver(true);
        this.f69322b0.init();
        FrameLayout frameLayout = (FrameLayout) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_web", "id"));
        if (frameLayout != null) {
            this.f69322b0.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout.addView(this.f69322b0);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSplashATView, com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    public void destroy() {
        super.destroy();
        MraidContainerView mraidContainerView = this.f69322b0;
        if (mraidContainerView != null) {
            mraidContainerView.release();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSplashATView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        MraidContainerView mraidContainerView = this.f69322b0;
        if (mraidContainerView != null) {
            mraidContainerView.fireMraidIsViewable(z);
        }
    }

    public MraidSplashATView(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, InterfaceC18164a interfaceC18164a) {
        super(context, c18016a, abstractC18074c, interfaceC18164a);
    }
}
