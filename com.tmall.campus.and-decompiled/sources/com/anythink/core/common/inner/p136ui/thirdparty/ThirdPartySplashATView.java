package com.anythink.core.common.inner.p136ui.thirdparty;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.anythink.core.api.BaseAd;
import com.anythink.core.basead.p105b.C4471b;
import com.anythink.core.common.inner.mixad.p135f.C4726a;
import com.anythink.core.common.inner.p127e.InterfaceC4701a;
import com.anythink.core.common.inner.p136ui.AsseblemSplashATView;
import com.anythink.core.common.inner.p136ui.CloseShadeView;
import com.anythink.core.common.inner.p136ui.p142e.C4787a;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p145l.InterfaceC4821a;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4842f;
import com.anythink.core.common.p201ui.component.RoundImageView;
import com.anythink.core.common.p202v.C5202p;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ThirdPartySplashATView extends AsseblemSplashATView implements InterfaceC4842f {

    /* JADX INFO: renamed from: E */
    BaseAd f14528E;

    /* JADX INFO: renamed from: F */
    private View f14529F;

    public ThirdPartySplashATView(Context context) {
        super(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ThirdPartySplashATView(Context context, C4682x c4682x, AbstractC4681w abstractC4681w, InterfaceC4701a interfaceC4701a, String str, BaseAd baseAd, InterfaceC4821a interfaceC4821a) {
        BaseAd baseAd2;
        BaseAd baseAd3;
        BaseAd baseAd4;
        super(context, c4682x, abstractC4681w, interfaceC4701a);
        this.f14528E = baseAd;
        FrameLayout frameLayout = (FrameLayout) findViewById(C5202p.m14641a(getContext(), "myoffer_splash_ad_lable_area", "id"));
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
            this.f14090j.add(frameLayout);
        }
        FrameLayout frameLayout2 = (FrameLayout) findViewById(C5202p.m14641a(getContext(), "myoffer_splash_ad_content_image_area", "id"));
        if (frameLayout2 != null && (baseAd4 = this.f14528E) != null && baseAd4.getAdMediaView(new Object[0]) != null) {
            View adMediaView = this.f14528E.getAdMediaView(new Object[0]);
            this.f14529F = adMediaView;
            if (adMediaView.getParent() != null) {
                ((ViewGroup) this.f14529F.getParent()).removeView(this.f14529F);
            }
            frameLayout2.addView(this.f14529F, new FrameLayout.LayoutParams(-1, -1));
        }
        RoundImageView roundImageView = (RoundImageView) findViewById(C5202p.m14641a(getContext(), "myoffer_splash_icon", "id"));
        if (roundImageView != null && (baseAd3 = this.f14528E) != null && baseAd3.getAdIconView() != null && roundImageView.getParent() != null && (roundImageView.getParent() instanceof ViewGroup)) {
            TextView textView = (TextView) findViewById(C5202p.m14641a(getContext(), "myoffer_splash_ad_title", "id"));
            if (textView != null) {
                textView.setGravity(3);
            }
            TextView textView2 = (TextView) findViewById(C5202p.m14641a(getContext(), "myoffer_splash_desc", "id"));
            if (textView2 != null) {
                textView2.setGravity(3);
            }
            roundImageView.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = roundImageView.getLayoutParams();
            layoutParams.width = layoutParams.height;
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                if (this.f14086f.f13661t.m10773l() == 2) {
                    ((RelativeLayout.LayoutParams) layoutParams).rightMargin = C5202p.m14640a(getContext(), 18.0f);
                } else {
                    ((RelativeLayout.LayoutParams) layoutParams).rightMargin = C5202p.m14640a(getContext(), 12.0f);
                }
            }
            roundImageView.setLayoutParams(layoutParams);
            ((ViewGroup) roundImageView.getParent()).addView(this.f14528E.getAdIconView(), roundImageView.getLayoutParams());
        }
        if (this.f14149l != null && (baseAd2 = this.f14528E) != null && baseAd2.getAdLogoView() != null && this.f14149l.getParent() != null && (this.f14149l.getParent() instanceof ViewGroup)) {
            this.f14149l.setVisibility(4);
            ((ViewGroup) this.f14149l.getParent()).addView(this.f14528E.getAdLogoView(), this.f14149l.getLayoutParams());
        }
        if (interfaceC4821a instanceof View) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(13);
            addView((View) interfaceC4821a, layoutParams2);
        }
        BaseAd baseAd5 = this.f14528E;
        if (baseAd5 == null || !baseAd5.isNativeExpress()) {
            return;
        }
        this.f14197z = -1;
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseSdkSplashATView
    /* JADX INFO: renamed from: f */
    public final void mo11097f() {
        super.mo11097f();
    }

    /* JADX INFO: renamed from: i */
    private void m11349i() {
        BaseAd baseAd;
        BaseAd baseAd2;
        BaseAd baseAd3;
        FrameLayout frameLayout = (FrameLayout) findViewById(C5202p.m14641a(getContext(), "myoffer_splash_ad_lable_area", "id"));
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
            this.f14090j.add(frameLayout);
        }
        FrameLayout frameLayout2 = (FrameLayout) findViewById(C5202p.m14641a(getContext(), "myoffer_splash_ad_content_image_area", "id"));
        if (frameLayout2 != null && (baseAd3 = this.f14528E) != null && baseAd3.getAdMediaView(new Object[0]) != null) {
            View adMediaView = this.f14528E.getAdMediaView(new Object[0]);
            this.f14529F = adMediaView;
            if (adMediaView.getParent() != null) {
                ((ViewGroup) this.f14529F.getParent()).removeView(this.f14529F);
            }
            frameLayout2.addView(this.f14529F, new FrameLayout.LayoutParams(-1, -1));
        }
        RoundImageView roundImageView = (RoundImageView) findViewById(C5202p.m14641a(getContext(), "myoffer_splash_icon", "id"));
        if (roundImageView != null && (baseAd2 = this.f14528E) != null && baseAd2.getAdIconView() != null && roundImageView.getParent() != null && (roundImageView.getParent() instanceof ViewGroup)) {
            TextView textView = (TextView) findViewById(C5202p.m14641a(getContext(), "myoffer_splash_ad_title", "id"));
            if (textView != null) {
                textView.setGravity(3);
            }
            TextView textView2 = (TextView) findViewById(C5202p.m14641a(getContext(), "myoffer_splash_desc", "id"));
            if (textView2 != null) {
                textView2.setGravity(3);
            }
            roundImageView.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = roundImageView.getLayoutParams();
            layoutParams.width = layoutParams.height;
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                if (this.f14086f.f13661t.m10773l() == 2) {
                    ((RelativeLayout.LayoutParams) layoutParams).rightMargin = C5202p.m14640a(getContext(), 18.0f);
                } else {
                    ((RelativeLayout.LayoutParams) layoutParams).rightMargin = C5202p.m14640a(getContext(), 12.0f);
                }
            }
            roundImageView.setLayoutParams(layoutParams);
            ((ViewGroup) roundImageView.getParent()).addView(this.f14528E.getAdIconView(), roundImageView.getLayoutParams());
        }
        if (this.f14149l == null || (baseAd = this.f14528E) == null || baseAd.getAdLogoView() == null || this.f14149l.getParent() == null || !(this.f14149l.getParent() instanceof ViewGroup)) {
            return;
        }
        this.f14149l.setVisibility(4);
        ((ViewGroup) this.f14149l.getParent()).addView(this.f14528E.getAdLogoView(), this.f14149l.getLayoutParams());
    }

    /* JADX INFO: renamed from: a */
    private void m11347a(View view) {
        List<View> arrayList;
        FrameLayout.LayoutParams layoutParamsM11011a = C4726a.m11011a(this.f14086f.f13651j, 0, 0);
        if (this.f14528E != null) {
            C4471b c4471b = new C4471b();
            C4787a c4787a = this.f14196y;
            if (c4787a != null) {
                c4787a.m11220a(this.f14528E, c4471b, true);
            }
            c4471b.m7454a(((AsseblemSplashATView) this).f14047a);
            c4471b.m7462e(this.f14091k);
            c4471b.m7460d(((AsseblemSplashATView) this).f14048b);
            c4471b.m7456b(getIconView());
            if (this.f14086f.f13661t.m10793q() == 0) {
                this.f14090j.add(this);
                arrayList = this.f14090j;
            } else if (this.f14086f.f13661t.m10793q() == 2) {
                arrayList = new ArrayList<>();
                View view2 = this.f14050d;
                if (view2 != null) {
                    arrayList.add(view2);
                }
            } else {
                C4682x c4682x = this.f14086f;
                if (c4682x != null && c4682x.f13651j == 59) {
                    C4807c.m11372a(this.f14528E.getAdIconView());
                }
                arrayList = new ArrayList<>();
                arrayList.add(this.f14091k);
            }
            if (arrayList != null) {
                if (this.f14197z >= this.ranDom) {
                    arrayList.add(this.f14190s);
                } else {
                    CloseShadeView closeShadeView = this.f14190s;
                    if (closeShadeView != null) {
                        closeShadeView.setVisibility(8);
                    }
                }
            }
            this.f14528E.registerListener(view, arrayList, layoutParamsM11011a, c4471b);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C4569s.m8182b().m8264a(new Runnable() { // from class: com.anythink.core.common.inner.ui.thirdparty.ThirdPartySplashATView.1
            @Override // java.lang.Runnable
            public final void run() {
                BaseAd baseAd = ThirdPartySplashATView.this.f14528E;
                if (baseAd != null) {
                    baseAd.destroy();
                    ThirdPartySplashATView.this.f14528E = null;
                }
            }
        }, 1000L);
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseSplashATView
    /* JADX INFO: renamed from: g */
    public final void mo11118g() {
        m11119h();
        if (this.f14193v) {
            return;
        }
        this.f14193v = true;
        InterfaceC4701a interfaceC4701a = this.f14194w;
        if (interfaceC4701a != null) {
            interfaceC4701a.mo10887b();
        }
    }

    public View getIconView() {
        BaseAd baseAd = this.f14528E;
        if (baseAd == null) {
            return null;
        }
        if (!TextUtils.isEmpty(baseAd.getIconImageUrl())) {
            return ((AsseblemSplashATView) this).f14049c;
        }
        View adIconView = this.f14528E.getAdIconView();
        if (adIconView != null) {
            return adIconView;
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    private boolean m11350j() {
        C4682x c4682x = this.f14086f;
        return c4682x != null && c4682x.f13651j == 59;
    }

    /* JADX INFO: renamed from: k */
    private boolean m11351k() {
        C4682x c4682x = this.f14086f;
        return c4682x != null && c4682x.f13651j == 39;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private void m11348a(InterfaceC4821a interfaceC4821a) {
        if (interfaceC4821a instanceof View) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            addView((View) interfaceC4821a, layoutParams);
        }
    }

    public CloseShadeView getCloseShadeView() {
        CloseShadeView closeShadeView = this.f14190s;
        if (closeShadeView != null) {
            return closeShadeView;
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    private boolean m11352l() {
        AbstractC4683y abstractC4683y;
        C4682x c4682x = this.f14086f;
        return (c4682x == null || (abstractC4683y = c4682x.f13661t) == null || abstractC4683y.m10793q() == 0) ? false : true;
    }

    /* JADX INFO: renamed from: m */
    private boolean m11353m() {
        BaseAd baseAd = this.f14528E;
        return baseAd != null && baseAd.isNativeExpress();
    }

    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4842f
    public void registerNativeAdContainer(View view) {
        List<View> arrayList;
        FrameLayout.LayoutParams layoutParamsM11011a = C4726a.m11011a(this.f14086f.f13651j, 0, 0);
        if (this.f14528E != null) {
            C4471b c4471b = new C4471b();
            C4787a c4787a = this.f14196y;
            if (c4787a != null) {
                c4787a.m11220a(this.f14528E, c4471b, true);
            }
            c4471b.m7454a(((AsseblemSplashATView) this).f14047a);
            c4471b.m7462e(this.f14091k);
            c4471b.m7460d(((AsseblemSplashATView) this).f14048b);
            c4471b.m7456b(getIconView());
            if (this.f14086f.f13661t.m10793q() == 0) {
                this.f14090j.add(this);
                arrayList = this.f14090j;
            } else if (this.f14086f.f13661t.m10793q() == 2) {
                arrayList = new ArrayList<>();
                View view2 = this.f14050d;
                if (view2 != null) {
                    arrayList.add(view2);
                }
            } else {
                C4682x c4682x = this.f14086f;
                if (c4682x != null && c4682x.f13651j == 59) {
                    C4807c.m11372a(this.f14528E.getAdIconView());
                }
                arrayList = new ArrayList<>();
                arrayList.add(this.f14091k);
            }
            if (arrayList != null) {
                if (this.f14197z >= this.ranDom) {
                    arrayList.add(this.f14190s);
                } else {
                    CloseShadeView closeShadeView = this.f14190s;
                    if (closeShadeView != null) {
                        closeShadeView.setVisibility(8);
                    }
                }
            }
            this.f14528E.registerListener(view, arrayList, layoutParamsM11011a, c4471b);
        }
    }

    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4842f
    public void handleFullScreenClick(View view) {
        C4682x c4682x;
        AbstractC4683y abstractC4683y;
        if (view == null || (c4682x = this.f14086f) == null || c4682x.f13651j != 39 || c4682x == null || (abstractC4683y = c4682x.f13661t) == null || abstractC4683y.m10793q() == 0) {
            return;
        }
        C4807c.m11372a(view);
    }
}
