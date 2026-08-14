package com.smartdigimkt.sdk.basead.p1406ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.smartdigimkt.p1309d1.DialogC17649i;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1361l3.C18190a;
import com.smartdigimkt.p1361l3.C18191b;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1396r1.C18574a1;
import com.smartdigimkt.p1396r1.C18582b1;
import com.smartdigimkt.p1396r1.C18590c1;
import com.smartdigimkt.p1396r1.C18598d1;
import com.smartdigimkt.p1396r1.C18606e1;
import com.smartdigimkt.p1396r1.C18622g1;
import com.smartdigimkt.p1396r1.C18706r;
import com.smartdigimkt.p1396r1.InterfaceC18584b3;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18591c2;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18614f1;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18763z0;
import com.smartdigimkt.p1407t.C18934n;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.api.SDMSDK;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView;
import com.smartdigimkt.sdk.basead.p1406ui.h5template.WTWebViewSplashATView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseSdkSplashATView extends BaseSplashATView {
    public static final int TYPE_ASSEBLEM = 1;
    public static final int TYPE_SINGLE_PICTURE = 0;

    /* JADX INFO: renamed from: b0 */
    public MuteImageView f69131b0;

    /* JADX INFO: renamed from: c0 */
    public ImageView f69132c0;

    /* JADX INFO: renamed from: d0 */
    public ImageView f69133d0;

    /* JADX INFO: renamed from: e0 */
    public final ViewOnClickListenerC18763z0 f69134e0;

    /* JADX INFO: renamed from: f0 */
    public SplashEndCardView f69135f0;

    /* JADX INFO: renamed from: g0 */
    public ValueAnimator f69136g0;

    /* JADX INFO: renamed from: h0 */
    public boolean f69137h0;

    public BaseSdkSplashATView(Context context) {
        super(context);
        this.f69134e0 = new ViewOnClickListenerC18763z0(this);
        this.f69137h0 = false;
    }

    public static boolean isSinglePicture(AbstractC18074c abstractC18074c, AbstractC18075d abstractC18075d) {
        return ((abstractC18074c instanceof C18190a) && (abstractC18075d instanceof C18191b)) ? 2 == ((C18191b) abstractC18075d).f67609Y1 : (abstractC18074c instanceof AbstractC18079h) && 1 == ((AbstractC18079h) abstractC18074c).f67002g0;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSplashATView, com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: a */
    public void mo77722a(int i) {
        C19221d c19221d;
        super.mo77722a(i);
        if (i == 110) {
            m77776q();
        } else if (i == 111 && (c19221d = this.f69050n) != null) {
            c19221d.m78203b(2);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSplashATView
    public void beforeSplashEndCardShow() {
        super.beforeSplashEndCardShow();
        TextView textView = this.f69150C;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View view = this.f69049m;
        if (view != null) {
            view.setVisibility(8);
        }
        View viewFindViewById = findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_fl_invalid_btn", "id"));
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        C19221d c19221d = this.f69050n;
        if (c19221d != null) {
            c19221d.m78203b(5);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: c */
    public final void mo77732c() {
        super.mo77732c();
        C19221d c19221d = this.f69050n;
        if (c19221d != null) {
            c19221d.f70818g = this.f69051o;
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSplashATView
    /* JADX INFO: renamed from: l */
    public final boolean mo77774l() {
        return !this.f69137h0 && this.f69038b.f66605r.f66817H0 == 1;
    }

    /* JADX INFO: renamed from: m */
    public void mo77713m() {
        this.f69137h0 = true;
    }

    /* JADX INFO: renamed from: n */
    public void mo77775n() {
        mo77714o();
        this.f69132c0 = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_player_view_cover_img_id", "id"));
        this.f69133d0 = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_player_view_cover_icon_id", "id"));
        this.f69152E = (ViewGroup) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_feedback_ll_id", "id"));
        if (!AbstractC19080z.m77995e(this.f69039c, this.f69038b)) {
            ImageView imageView = this.f69133d0;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.f69132c0;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        } else if (this.f69132c0 != null && !TextUtils.isEmpty(this.f69039c.f66774f)) {
            ImageView imageView3 = this.f69133d0;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
            }
            ImageView imageView4 = this.f69132c0;
            if (imageView4 != null) {
                imageView4.setVisibility(0);
            }
            C18478m.m77456a(getContext()).m77460a(new C18480o(1, this.f69039c.f66774f), getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels, new C18622g1(this));
        }
        if (!AbstractC19080z.m77995e(this.f69039c, this.f69038b)) {
            mo77713m();
            return;
        }
        C19221d c19221d = new C19221d(this, this.f69038b, this.f69039c, AbstractC19244h.m78310y(getContext()));
        this.f69050n = c19221d;
        int aTViewType = getATViewType();
        BasePlayerView basePlayerView = c19221d.f70819h;
        if (basePlayerView != null) {
            basePlayerView.setViewType(aTViewType);
        }
        C18706r c18706r = this.f69051o;
        if (c18706r != null) {
            this.f69050n.f70818g = c18706r;
        }
        BasePlayerView basePlayerView2 = this.f69050n.f70819h;
        this.f69137h0 = basePlayerView2 == null;
        if (basePlayerView2 != null) {
            basePlayerView2.setNeedInterruptRelease(true);
        }
        C19221d c19221d2 = this.f69050n;
        c19221d2.f70821j = new C18598d1(this);
        c19221d2.f70820i = new C18606e1(this);
        if (!(this instanceof WTWebViewSplashATView)) {
            BasePlayerView basePlayerView3 = c19221d2.f70819h;
            if (basePlayerView3 != null) {
                basePlayerView3.setVisibility(0);
            }
            this.f69050n.m78201a(true, null, this.f69061y);
        }
        MuteImageView muteImageView = (MuteImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_btn_mute_id", "id"));
        this.f69131b0 = muteImageView;
        if (muteImageView != null) {
            muteImageView.setMute(true);
            this.f69131b0.setVisibility(0);
            this.f69131b0.setOnClickListener(new ViewOnClickListenerC18614f1(this));
            if (this.f69039c.mo76847e() == 4) {
                try {
                    if (SDMSDK.getInstance().getDirectlyOfferSetting().getDirectlySplashMuteIconVisible() != null) {
                        this.f69131b0.setVisibility(SDMSDK.getInstance().getDirectlyOfferSetting().getDirectlySplashMuteIconVisible().booleanValue() ? 0 : 8);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public abstract void mo77714o();

    /* JADX WARN: Removed duplicated region for block: B:15:0x001e  */
    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSplashATView, com.smartdigimkt.sdk.basead.p1406ui.BaseATView, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f69136g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        C19221d c19221d = this.f69050n;
        if (c19221d != null) {
            int i = this.f69166S;
            int i2 = 2;
            if (i != 1) {
                if (i == 2) {
                    i2 = 1;
                } else if (i != 6) {
                    if (i != 7) {
                        i2 = 4;
                    }
                }
            }
            BasePlayerView basePlayerView = c19221d.f70819h;
            if (basePlayerView != null) {
                basePlayerView.release(i2);
            }
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseSplashATView
    public void onSplashEndCardCountDownTick(long j) {
        super.onSplashEndCardCountDownTick(j);
        if (this.f69135f0 == null) {
            beforeSplashEndCardShow();
            SplashEndCardView splashEndCardView = new SplashEndCardView(getContext(), this.f69039c, this.f69038b);
            this.f69135f0 = splashEndCardView;
            splashEndCardView.init(new C18574a1(this), this.f69058v);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            this.f69135f0.setAlpha(0.2f);
            addView(this.f69135f0, layoutParams);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.2f, 1.0f);
            this.f69136g0 = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(500L);
            this.f69136g0.setRepeatCount(0);
            View viewFindViewById = findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_ad_content_image_area", "id"));
            this.f69136g0.addUpdateListener(new C18582b1(this, viewFindViewById));
            this.f69136g0.addListener(new C18590c1(viewFindViewById));
            this.f69136g0.start();
        }
        this.f69135f0.onCountDownTick(j);
    }

    /* JADX INFO: renamed from: p */
    public abstract void mo77715p();

    /* JADX INFO: renamed from: q */
    public final void m77776q() {
        DialogC17649i dialogC17649i;
        if (this.f69050n != null) {
            C18934n c18934n = this.f69162O;
            if ((c18934n == null || (dialogC17649i = c18934n.f69955a) == null || !dialogC17649i.isShowing()) && !this.f69137h0) {
                if (!this.f69170W || this.f69038b.f66605r.f66817H0 == 1) {
                    this.f69050n.m78205c();
                }
            }
        }
    }

    public BaseSdkSplashATView(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, InterfaceC18164a interfaceC18164a) {
        super(context, c18016a, abstractC18074c, interfaceC18164a);
        this.f69134e0 = new ViewOnClickListenerC18763z0(this);
        this.f69137h0 = false;
        mo77715p();
        int size = this.f69046j.size();
        for (int i = 0; i < size; i++) {
            View view = (View) this.f69046j.get(i);
            if (view != null) {
                view.setOnClickListener(this.f69163P);
            }
        }
        ViewGroup viewGroup = this.f69152E;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new ViewOnClickListenerC18591c2(this));
        }
        setOnClickListener(this.f69134e0);
        m77720a((InterfaceC18584b3) this.f69151D, false);
    }
}
