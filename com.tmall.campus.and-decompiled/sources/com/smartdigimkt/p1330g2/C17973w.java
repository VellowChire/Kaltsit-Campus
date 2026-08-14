package com.smartdigimkt.p1330g2;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1359l1.InterfaceC18181r;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.api.SDMSDK;
import com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView;
import com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView;
import com.smartdigimkt.sdk.basead.p1406ui.ShakeBorderThumbView;
import com.smartdigimkt.sdk.basead.p1406ui.ShakeNativeBorderThumbView;
import com.smartdigimkt.sdk.basead.p1406ui.ShakeThumbView;
import com.smartdigimkt.sdk.basead.p1406ui.ShakeView;
import java.util.HashMap;

/* JADX INFO: renamed from: com.smartdigimkt.g2.w */
/* JADX INFO: loaded from: classes6.dex */
public final class C17973w extends AbstractC17955f {

    /* JADX INFO: renamed from: i */
    public BaseShakeView f66513i;

    /* JADX INFO: renamed from: j */
    public ShakeBorderThumbView f66514j;

    /* JADX INFO: renamed from: k */
    public boolean f66515k = false;

    /* JADX INFO: renamed from: l */
    public boolean f66516l = false;

    /* JADX INFO: renamed from: m */
    public boolean f66517m = false;

    /* JADX INFO: renamed from: n */
    public boolean f66518n = false;

    /* JADX INFO: renamed from: o */
    public long f66519o;

    /* JADX WARN: Removed duplicated region for block: B:29:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x017c  */
    @Override // com.smartdigimkt.p1330g2.AbstractC17955f
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo76937a(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, ViewGroup viewGroup, RelativeLayout relativeLayout, View view, int i, InterfaceC17953e interfaceC17953e) {
        boolean z;
        super.mo76937a(context, abstractC18074c, c18016a, viewGroup, relativeLayout, view, i, interfaceC17953e);
        int i2 = this.f66467e;
        if (i2 == 1 || i2 == 2) {
            this.f66513i = new ShakeThumbView(context);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            if (i == 2 && AbstractC19244h.m78310y(context) == 2 && c18016a.f66605r.f66883e == 0) {
                this.f66513i.setPadding(0, 0, 0, AbstractC19247k.m78321a(context, 42.0f));
            }
            this.f66513i.setLayoutParams(layoutParams);
            this.f66514j = new ShakeBorderThumbView(context);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(9);
            layoutParams2.addRule(12);
            int iM78321a = AbstractC19247k.m78321a(context, 12.0f);
            if (i == 1) {
                if (AbstractC19244h.m78310y(context) == 2) {
                    layoutParams2.setMargins(iM78321a, 0, 0, (int) ((context.getResources().getDisplayMetrics().density * 132.0f) + 0.5f));
                } else {
                    layoutParams2.setMargins(iM78321a, 0, 0, (int) ((context.getResources().getDisplayMetrics().density * 252.0f) + 0.5f));
                }
            }
            if (i == 2 && !AbstractC19080z.m77988a(this.f66464b)) {
                if (c18016a.f66605r.f66883e == 0) {
                    layoutParams2.setMargins(iM78321a, 0, 0, (int) ((context.getResources().getDisplayMetrics().density * 48.0f) + 0.5f));
                } else {
                    layoutParams2.setMargins(iM78321a, 0, 0, (int) ((context.getResources().getDisplayMetrics().density * 86.0f) + 0.5f));
                }
            }
            this.f66514j.setLayoutParams(layoutParams2);
            m76945a(this.f66513i, c18016a.f66605r.f66883e != 1);
            m76945a(this.f66514j, c18016a.f66605r.f66883e != 1);
        } else if (i2 == 3) {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            AbstractC18075d abstractC18075d = this.f66465c.f66605r;
            if (abstractC18075d.f66920q0 != 1 || TextUtils.isEmpty(abstractC18075d.f66926s0)) {
                AbstractC18075d abstractC18075d2 = this.f66465c.f66605r;
                boolean z2 = abstractC18075d2.f66881d0 || abstractC18075d2.f66911n0 == 1;
                if (this.f66464b.m77085j()) {
                    if (z2) {
                        this.f66513i = new ShakeBorderThumbView(context);
                        layoutParams3.addRule(11);
                        layoutParams3.addRule(15);
                    } else {
                        this.f66513i = new ShakeThumbView(context);
                        layoutParams3.addRule(13);
                        this.f66513i.setPadding(0, 0, 0, AbstractC19247k.m78321a(context, 26.0f));
                    }
                } else if (BaseSdkSplashATView.isSinglePicture(this.f66464b, this.f66465c.f66605r)) {
                    this.f66513i = new ShakeView(context);
                    layoutParams3.addRule(14);
                    layoutParams3.addRule(12);
                    int iM78321a2 = this.f66465c.f66605r.f66907m == 2 ? AbstractC19247k.m78321a(context, 46.0f) : AbstractC19247k.m78321a(context, 63.0f);
                    if (this.f66465c.f66605r.f66911n0 == 1) {
                        iM78321a2 = AbstractC19247k.m78321a(context, 100.0f);
                    }
                    if (abstractC18074c.mo76847e() == 4) {
                        String directlySplashAdShakeIconString = SDMSDK.getInstance().getDirectlyOfferSetting().getDirectlySplashAdShakeIconString();
                        if (!TextUtils.isEmpty(directlySplashAdShakeIconString)) {
                            ((ShakeView) this.f66513i).setShakeHintText(directlySplashAdShakeIconString);
                        }
                        View directlySplashShakeButton = SDMSDK.getInstance().getDirectlyOfferSetting().getDirectlySplashShakeButton();
                        if (directlySplashShakeButton != null) {
                            ((ShakeView) this.f66513i).replaceShakeCTAButton(directlySplashShakeButton);
                        }
                    }
                    ((ShakeView) this.f66513i).setNeedHideShakeIcon(z2);
                    layoutParams3.setMargins(0, 0, 0, iM78321a2);
                    z = true;
                    this.f66513i.setLayoutParams(layoutParams3);
                    m76945a(this.f66513i, (z && c18016a.f66605r.f66883e == 1) ? false : true);
                } else if (!z2 || this.f66465c.f66605r.f66907m == 1) {
                    this.f66513i = new ShakeThumbView(context);
                    layoutParams3.addRule(13);
                    if (this.f66465c.f66605r.f66907m == 2) {
                        this.f66513i.setPadding(0, 0, 0, AbstractC19247k.m78321a(context, 26.0f));
                    }
                } else {
                    this.f66513i = new ShakeBorderThumbView(context);
                    layoutParams3.addRule(11);
                    layoutParams3.addRule(15);
                }
                z = false;
                this.f66513i.setLayoutParams(layoutParams3);
                if (z) {
                    m76945a(this.f66513i, (z && c18016a.f66605r.f66883e == 1) ? false : true);
                }
            }
        } else if (i2 == 5 || i2 == 6) {
            this.f66513i = new ShakeNativeBorderThumbView(context);
            this.f66513i.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            m76945a(this.f66513i, c18016a.f66605r.f66883e != 1);
        } else if (i2 == 100) {
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
            this.f66513i = new ShakeBorderThumbView(context);
            layoutParams4.addRule(13);
            this.f66513i.setAlpha(0.0f);
            this.f66513i.setLayoutParams(layoutParams4);
            m76945a(this.f66513i, false);
        }
        BaseShakeView baseShakeView = this.f66513i;
        if (baseShakeView != null) {
            baseShakeView.setShakeSetting(this.f66465c.f66605r, this.f66464b.f66783o);
        }
        ShakeBorderThumbView shakeBorderThumbView = this.f66514j;
        if (shakeBorderThumbView != null) {
            shakeBorderThumbView.setShakeSetting(this.f66465c.f66605r, this.f66464b.f66783o);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m76948b() {
        BaseShakeView baseShakeView = this.f66513i;
        if (baseShakeView != null) {
            baseShakeView.setVisibility(8);
        }
        ShakeBorderThumbView shakeBorderThumbView = this.f66514j;
        if (shakeBorderThumbView != null) {
            shakeBorderThumbView.setVisibility(8);
        }
    }

    @Override // com.smartdigimkt.p1330g2.AbstractC17955f
    /* JADX INFO: renamed from: a */
    public final void mo76936a(int i, HashMap map) {
        ShakeBorderThumbView shakeBorderThumbView;
        if (i == 102) {
            this.f66516l = true;
            if (this.f66467e == 1 && AbstractC19080z.m77995e(this.f66464b, this.f66465c)) {
                m76948b();
                if (this.f66514j == null || this.f66467e != 1 || AbstractC19080z.m77991b(this.f66464b) || AbstractC19080z.m77988a(this.f66464b)) {
                    return;
                }
                if (this.f66465c.f66605r.f66883e == 0 || AbstractC19244h.m78310y(this.f66463a) == 2) {
                    this.f66514j.setAlpha(1.0f);
                    this.f66514j.setVisibility(0);
                }
                return;
            }
            return;
        }
        if (i == 103) {
            Object obj = map.get("key_has_endcard_improve");
            if (obj != null && (obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
                m76948b();
                return;
            }
            return;
        }
        if (i == 105) {
            m76948b();
            return;
        }
        if (i == 106) {
            if (this.f66467e == 3 && AbstractC19080z.m77991b(this.f66464b)) {
                m76946a(map);
                return;
            }
            return;
        }
        if (i == 118) {
            if (this.f66467e == 3 && AbstractC19080z.m77994d(this.f66464b, this.f66465c)) {
                m76948b();
                return;
            }
            return;
        }
        if (i == 119) {
            m76948b();
            return;
        }
        if (i == 303) {
            if (this.f66467e == 100) {
                BaseShakeView baseShakeView = this.f66513i;
                if (baseShakeView != null) {
                    baseShakeView.setAlpha(0.0f);
                }
                m76946a(map);
                return;
            }
            return;
        }
        if (i == 304) {
            if (this.f66467e == 100) {
                m76948b();
                return;
            }
            return;
        }
        switch (i) {
            case 110:
                this.f66517m = true;
                break;
            case 111:
                this.f66517m = false;
                break;
            case 112:
                m76948b();
                break;
            default:
                switch (i) {
                    case 114:
                        this.f66519o = System.currentTimeMillis();
                        Object obj2 = map.get("screen_style");
                        boolean z = (obj2 instanceof Integer) && ((Integer) obj2).intValue() == 1;
                        if (z && (shakeBorderThumbView = this.f66514j) != null) {
                            ViewGroup.LayoutParams layoutParams = shakeBorderThumbView.getLayoutParams();
                            int iM78321a = AbstractC19247k.m78321a(this.f66463a, 12.0f);
                            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                                ((RelativeLayout.LayoutParams) layoutParams).setMargins(iM78321a, 0, 0, AbstractC19247k.m78321a(this.f66463a, 48.0f));
                            }
                        }
                        int i2 = this.f66467e;
                        if (i2 == 1) {
                            m76946a(map);
                            if (this.f66513i != null && this.f66514j != null && !this.f66515k && m76947a()) {
                                this.f66515k = true;
                                this.f66513i.setVisibility(0);
                                this.f66513i.postDelayed(new RunnableC17970t(this), C3774b.f5560a);
                                break;
                            }
                        } else if (!z && (i2 != 2 || AbstractC19080z.m77988a(this.f66464b))) {
                            int i3 = this.f66467e;
                            if (i3 == 5 || i3 == 6) {
                                m76946a(map);
                            } else if (i3 == 100) {
                                BaseShakeView baseShakeView2 = this.f66513i;
                                if (baseShakeView2 != null) {
                                    baseShakeView2.setAlpha(1.0f);
                                }
                                m76946a(map);
                            }
                            break;
                        } else {
                            m76946a(map);
                            if (this.f66513i != null && this.f66514j != null && !this.f66515k && m76947a()) {
                                this.f66515k = true;
                                this.f66513i.setVisibility(0);
                                this.f66513i.postDelayed(new RunnableC17970t(this), C3774b.f5560a);
                                break;
                            }
                        }
                        break;
                    case SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED /* 115 */:
                        this.f66518n = true;
                        break;
                    case SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT /* 116 */:
                        if (this.f66467e == 3 && !AbstractC19080z.m77991b(this.f66464b)) {
                            m76946a(map);
                            break;
                        }
                        break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76946a(HashMap map) {
        RelativeLayout relativeLayout;
        BaseShakeView baseShakeView;
        View view = this.f66469g;
        int iIndexOfChild = (view == null || this.f66466d.indexOfChild(view) <= 0) ? -1 : this.f66466d.indexOfChild(this.f66469g);
        int i = this.f66467e;
        if (i == 1 || i == 2) {
            try {
                relativeLayout = (RelativeLayout) this.f66466d.findViewById(AbstractC19247k.m78322a(this.f66463a, "myoffer_end_card_id", "id"));
            } catch (Throwable unused) {
                relativeLayout = null;
            }
            BaseShakeView baseShakeView2 = this.f66513i;
            if (baseShakeView2 != null) {
                AbstractC19107d.m78052a(baseShakeView2);
                this.f66513i.setVisibility(8);
                if (relativeLayout != null) {
                    relativeLayout.addView(this.f66513i);
                    return;
                } else {
                    this.f66466d.addView(this.f66513i, iIndexOfChild);
                    return;
                }
            }
            return;
        }
        if (i == 3) {
            BaseShakeView baseShakeView3 = this.f66513i;
            if (baseShakeView3 != null) {
                AbstractC19107d.m78052a(baseShakeView3);
                this.f66513i.setVisibility(0);
                if (iIndexOfChild > 0) {
                    iIndexOfChild++;
                }
                this.f66466d.addView(this.f66513i, iIndexOfChild);
                return;
            }
            return;
        }
        if (i != 5 && i != 6) {
            if (i == 100 && (baseShakeView = this.f66513i) != null) {
                AbstractC19107d.m78052a(baseShakeView);
                this.f66513i.setVisibility(0);
                this.f66466d.addView(this.f66513i);
                return;
            }
            return;
        }
        BaseShakeView baseShakeView4 = this.f66513i;
        if (baseShakeView4 != null) {
            AbstractC19107d.m78052a(baseShakeView4);
            Object obj = map.get("shake_view_extra_container");
            if (obj != null && (obj instanceof ViewGroup)) {
                BaseShakeView baseShakeView5 = this.f66513i;
                if (baseShakeView5 instanceof ShakeNativeBorderThumbView) {
                    ((ShakeNativeBorderThumbView) baseShakeView5).changeBackground();
                    if (obj instanceof FrameLayout) {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 17;
                        this.f66513i.setLayoutParams(layoutParams);
                    }
                }
                ((ViewGroup) obj).addView(this.f66513i);
                return;
            }
            int measuredWidth = this.f66466d.getMeasuredWidth();
            C17967q c17967qM76943a = C17967q.m76943a();
            Context context = this.f66463a;
            if (c17967qM76943a.f66500e == 0) {
                c17967qM76943a.f66500e = AbstractC19247k.m78321a(context, 148.0f);
            }
            if (measuredWidth >= c17967qM76943a.f66500e) {
                int measuredHeight = this.f66466d.getMeasuredHeight();
                C17967q c17967qM76943a2 = C17967q.m76943a();
                Context context2 = this.f66463a;
                if (c17967qM76943a2.f66501f == 0) {
                    c17967qM76943a2.f66501f = AbstractC19247k.m78321a(context2, 50.0f);
                }
                if (measuredHeight >= c17967qM76943a2.f66501f) {
                    if (this.f66466d instanceof FrameLayout) {
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams2.gravity = 21;
                        this.f66513i.setLayoutParams(layoutParams2);
                    }
                    this.f66466d.addView(this.f66513i);
                    return;
                }
            }
            Object obj2 = map.get("native_ad_event_listener");
            if (obj2 == null || !(obj2 instanceof InterfaceC18181r)) {
                return;
            }
            ((InterfaceC18181r) obj2).mo76492a(1);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76945a(BaseShakeView baseShakeView, boolean z) {
        if (z) {
            baseShakeView.setOnClickListener(new ViewOnClickListenerC17971u(this));
        }
        baseShakeView.setOnShakeListener(new C17972v(this), this.f66465c.f66605r);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m76947a() {
        return (this.f66467e == 1 && AbstractC19080z.m77995e(this.f66464b, this.f66465c) && this.f66516l) ? false : true;
    }
}
