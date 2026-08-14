package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1372n2.C18330l;
import com.smartdigimkt.p1390q1.C18491c;
import com.smartdigimkt.p1396r1.C18688o3;
import com.smartdigimkt.p1396r1.InterfaceC18584b3;
import com.smartdigimkt.p1396r1.RunnableC18581b0;
import com.smartdigimkt.p1396r1.ViewOnTouchListenerC18589c0;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class MraidBannerATView extends BaseBannerATView {

    /* JADX INFO: renamed from: H */
    public MraidContainerView f69291H;

    /* JADX INFO: renamed from: I */
    public boolean f69292I;

    /* JADX INFO: renamed from: J */
    public boolean f69293J;

    /* JADX INFO: renamed from: K */
    public boolean f69294K;

    public MraidBannerATView(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: d */
    public final void mo77712d() {
        int iM78321a;
        int iM78321a2;
        String str = this.f69038b.f66605r.f66910n;
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_web_banner_ad_layout", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        this.f69065D = (CloseImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_banner_close", "id"));
        iM78321a = AbstractC19247k.m78321a(getContext(), 50.0f);
        iM78321a2 = AbstractC19247k.m78321a(getContext(), 320.0f);
        str.getClass();
        switch (str) {
            case "300x250":
                iM78321a2 = AbstractC19247k.m78321a(getContext(), 300.0f);
                iM78321a = AbstractC19247k.m78321a(getContext(), 250.0f);
                break;
            case "320x90":
                iM78321a2 = AbstractC19247k.m78321a(getContext(), 320.0f);
                iM78321a = AbstractC19247k.m78321a(getContext(), 90.0f);
                break;
            case "728x90":
                iM78321a2 = AbstractC19247k.m78321a(getContext(), 720.0f);
                iM78321a = AbstractC19247k.m78321a(getContext(), 90.0f);
                break;
        }
        int iMin = Math.min(iM78321a2, getResources().getDisplayMetrics().widthPixels);
        if (this.f69061y != null) {
            m77725a(findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_banner_root", "id")));
            C18491c c18491c = this.f69061y;
            CloseImageView closeImageView = this.f69065D;
            c18491c.getClass();
            if (closeImageView != null) {
                new WeakReference(closeImageView);
            }
        }
        MraidContainerView mraidContainerView = new MraidContainerView(getContext(), this.f69039c, this.f69038b, this.f69061y, new C18688o3(this));
        this.f69291H = mraidContainerView;
        mraidContainerView.init();
        FrameLayout frameLayout = (FrameLayout) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_banner_web", "id"));
        this.f69291H.setMinimumHeight(AbstractC19247k.m78321a(getContext(), 50.0f));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iMin, iM78321a);
        layoutParams.gravity = 17;
        frameLayout.addView(this.f69291H, 0, layoutParams);
        setLayoutParams(new ViewGroup.LayoutParams(iMin, iM78321a));
        if (this.f69038b.f66605r.f66913o == 0) {
            this.f69065D.setVisibility(0);
            m77720a((InterfaceC18584b3) this.f69065D, false);
        } else {
            this.f69065D.setVisibility(8);
        }
        new C18330l(this.f69039c, this.f69038b).m77342a(this);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    public void destroy() {
        super.destroy();
        MraidContainerView mraidContainerView = this.f69291H;
        if (mraidContainerView != null) {
            mraidContainerView.release();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m77791l() {
        if (this.f69291H == null) {
            return;
        }
        int i = this.f69038b.f66605r.f66849S;
        if (i < 0) {
            i = 100;
        }
        m77724a(i, new RunnableC18581b0(this));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseBannerATView, com.smartdigimkt.sdk.basead.p1406ui.BaseATView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f69293J = true;
        synchronized (this) {
            if (this.f69292I && this.f69293J && !this.f69294K) {
                this.f69294K = true;
                AbstractC19029h.m77921a(this.f69039c, this.f69038b);
            }
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f69293J = false;
    }

    public MraidBannerATView(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, InterfaceC18164a interfaceC18164a) {
        super(context, c18016a, abstractC18074c, interfaceC18164a);
        this.f69065D.setOnTouchListener(new ViewOnTouchListenerC18589c0(this));
    }
}
