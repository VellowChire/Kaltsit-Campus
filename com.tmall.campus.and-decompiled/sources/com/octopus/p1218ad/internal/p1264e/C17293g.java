package com.octopus.p1218ad.internal.p1264e;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.google.android.material.badge.BadgeDrawable;
import com.octopus.p1218ad.C17080R;
import com.octopus.p1218ad.TextureViewSurfaceTextureListenerC17138d;
import com.octopus.p1218ad.internal.C17232c;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.internal.EnumC17305p;
import com.octopus.p1218ad.internal.p1258a.C17196b;
import com.octopus.p1218ad.internal.p1258a.EnumC17202h;
import com.octopus.p1218ad.internal.p1258a.EnumC17203i;
import com.octopus.p1218ad.internal.p1259b.C17225a;
import com.octopus.p1218ad.internal.p1260c.C17238f;
import com.octopus.p1218ad.internal.p1260c.C17252t;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;

/* JADX INFO: renamed from: com.octopus.ad.internal.e.g */
/* JADX INFO: compiled from: SplashAdViewImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17293g extends AbstractViewTreeObserverOnGlobalLayoutListenerC17287a {

    /* JADX INFO: renamed from: A */
    private InterfaceC17289c f64114A;

    /* JADX INFO: renamed from: B */
    private a f64115B;

    /* JADX INFO: renamed from: t */
    protected boolean f64116t;

    /* JADX INFO: renamed from: u */
    private int f64117u;

    /* JADX INFO: renamed from: v */
    private boolean f64118v;

    /* JADX INFO: renamed from: w */
    private boolean f64119w;

    /* JADX INFO: renamed from: x */
    private boolean f64120x;

    /* JADX INFO: renamed from: y */
    private C17196b f64121y;

    /* JADX INFO: renamed from: z */
    private String f64122z;

    @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a
    /* JADX INFO: renamed from: k */
    public boolean mo75454k() {
        return false;
    }

    public C17293g(Context context, ViewGroup viewGroup, String str) {
        super(context, viewGroup, str);
        this.f64122z = str;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a
    /* JADX INFO: renamed from: a */
    public void mo75423a(Context context, AttributeSet attributeSet) {
        super.mo75423a(context, attributeSet);
        C17177f.m74453d("OctopusAd_Time", "SplashAdViewImpl setup 开始");
        this.f64117u = -1;
        this.f64116t = false;
        this.f64119w = false;
        this.f64120x = false;
        if (C17306q.m75560a().f64250e == 0) {
            this.f64121y = new C17196b(getContext(), EnumC17203i.NONE, EnumC17202h.UP, 500L);
        }
        View view = (View) getParent();
        if (view != null) {
            int measuredHeight = view.getMeasuredHeight();
            int measuredHeight2 = view.getMeasuredHeight();
            C17306q c17306qM75560a = C17306q.m75560a();
            int iM75603q = (int) ((measuredHeight / c17306qM75560a.m75603q()) + 0.5f);
            this.f63974c.m75171b((int) ((measuredHeight2 / c17306qM75560a.m75602p()) + 0.5f));
            this.f63974c.m75176c(iM75603q);
        }
        EnumC17305p enumC17305p = EnumC17305p.SPLASH;
        this.f63977f = enumC17305p;
        this.f63974c.m75167a(enumC17305p);
        this.f63976e.m75041a(this.f64117u, this.f64122z);
    }

    @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.f64120x || z) {
            C17306q c17306qM75560a = C17306q.m75560a();
            int iM75602p = (int) (((i3 - i) / c17306qM75560a.m75602p()) + 0.5f);
            int iM75603q = (int) (((i4 - i2) / c17306qM75560a.m75603q()) + 0.5f);
            if (iM75602p < this.f63974c.m75189j() || (iM75603q < this.f63974c.m75190k() && iM75602p > 0 && iM75603q > 0)) {
                C17232c c17232c = this.f63976e;
                if (c17232c != null) {
                    c17232c.m75040a();
                    return;
                }
                return;
            }
            this.f63974c.m75171b(iM75602p);
            this.f63974c.m75176c(iM75603q);
            this.f64120x = true;
        }
    }

    @Override // com.octopus.p1218ad.internal.InterfaceC17194a
    public EnumC17305p getMediaType() {
        return EnumC17305p.SPLASH;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a
    /* JADX INFO: renamed from: a */
    public boolean mo75435a(C17225a.a aVar) {
        m75451h();
        if (!super.mo75435a(aVar)) {
            return false;
        }
        this.f64118v = true;
        return true;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a
    /* JADX INFO: renamed from: a */
    public boolean mo75436a(InterfaceC17289c interfaceC17289c) {
        if (interfaceC17289c == null || interfaceC17289c.mo74308j() || interfaceC17289c.getView() == null || interfaceC17289c.getAdWebView() == null) {
            m75438b(80102);
            C17238f.m75102e(C17238f.f63732a, "Loaded an ad with an invalid displayable");
            return false;
        }
        if (this.f63962b == interfaceC17289c) {
            m75438b(80102);
            return false;
        }
        this.f64114A = interfaceC17289c;
        if (getTransitionType() == EnumC17203i.NONE) {
            removeAllViews();
            InterfaceC17289c interfaceC17289c2 = this.f63962b;
            if (interfaceC17289c2 != null) {
                interfaceC17289c2.mo74309k();
            }
            View view = interfaceC17289c.getView();
            if (view instanceof TextureViewSurfaceTextureListenerC17138d) {
                setBackgroundColor(-16777216);
            }
            addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (view.getLayoutParams() != null) {
                ((FrameLayout.LayoutParams) view.getLayoutParams()).gravity = getAdAlignment().m75505a();
            }
            interfaceC17289c.mo74310l();
        } else if (this.f64121y != null) {
            if (interfaceC17289c.getView().getLayoutParams() != null) {
                ((FrameLayout.LayoutParams) interfaceC17289c.getView().getLayoutParams()).gravity = getAdAlignment().m75505a();
                this.f64121y.setLayoutParams(interfaceC17289c.getView().getLayoutParams());
            }
            if (getChildCount() == 0 || indexOfChild(this.f64121y) == -1) {
                removeAllViews();
                if (interfaceC17289c.getView() instanceof TextureViewSurfaceTextureListenerC17138d) {
                    interfaceC17289c.mo74310l();
                }
                addView(this.f64121y, 0);
                this.f64121y.addView(interfaceC17289c.getView());
            } else {
                if (interfaceC17289c.getView() instanceof TextureViewSurfaceTextureListenerC17138d) {
                    interfaceC17289c.mo74310l();
                }
                this.f64121y.addView(interfaceC17289c.getView());
                this.f64121y.showNext();
            }
            InterfaceC17289c interfaceC17289c3 = this.f63962b;
            if (interfaceC17289c3 != null) {
                if (interfaceC17289c3.getView().getAnimation() != null) {
                    interfaceC17289c3.getView().getAnimation().setAnimationListener(new b(interfaceC17289c3, this.f64121y));
                } else {
                    interfaceC17289c3.mo74309k();
                }
            }
        }
        this.f63962b = interfaceC17289c;
        return true;
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.e.g$b */
    /* JADX INFO: compiled from: SplashAdViewImpl.java */
    public class b implements Animation.AnimationListener {

        /* JADX INFO: renamed from: b */
        private final InterfaceC17289c f64135b;

        /* JADX INFO: renamed from: c */
        private final C17196b f64136c;

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        public b(InterfaceC17289c interfaceC17289c, C17196b c17196b) {
            this.f64135b = interfaceC17289c;
            this.f64136c = c17196b;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            animation.setAnimationListener(null);
            final InterfaceC17289c interfaceC17289c = this.f64135b;
            final C17196b c17196b = this.f64136c;
            if (interfaceC17289c == null || c17196b == null) {
                return;
            }
            interfaceC17289c.getView().getHandler().post(new Runnable() { // from class: com.octopus.ad.internal.e.g.b.1
                @Override // java.lang.Runnable
                public void run() {
                    c17196b.clearAnimation();
                    interfaceC17289c.mo74309k();
                    c17196b.m74629a();
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.e.g$1, reason: invalid class name */
    /* JADX INFO: compiled from: SplashAdViewImpl.java */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f64123a;

        static {
            int[] iArr = new int[a.values().length];
            f64123a = iArr;
            try {
                iArr[a.TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f64123a[a.TOP_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f64123a[a.TOP_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f64123a[a.CENTER_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f64123a[a.CENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f64123a[a.CENTER_RIGHT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f64123a[a.BOTTOM_LEFT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f64123a[a.BOTTOM_CENTER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f64123a[a.BOTTOM_RIGHT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.e.g$a */
    /* JADX INFO: compiled from: SplashAdViewImpl.java */
    public enum a {
        TOP_LEFT,
        TOP_CENTER,
        TOP_RIGHT,
        CENTER_LEFT,
        CENTER,
        CENTER_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_CENTER,
        BOTTOM_RIGHT;

        /* JADX INFO: renamed from: a */
        public int m75505a() {
            switch (AnonymousClass1.f64123a[ordinal()]) {
                case 1:
                    return 51;
                case 2:
                    return 49;
                case 3:
                    return BadgeDrawable.TOP_END;
                case 4:
                    return 8388627;
                case 5:
                default:
                    return 17;
                case 6:
                    return 8388629;
                case 7:
                    return BadgeDrawable.BOTTOM_START;
                case 8:
                    return 81;
                case 9:
                    return BadgeDrawable.BOTTOM_END;
            }
        }
    }

    public a getAdAlignment() {
        if (this.f64115B == null) {
            this.f64115B = a.CENTER;
        }
        return this.f64115B;
    }

    /* JADX INFO: renamed from: t */
    public void m75504t() {
        C17238f.m75098b(C17238f.f63734c, C17238f.m75089a(C17080R.string.stop));
        this.f63976e.m75040a();
        this.f64118v = false;
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            if (getChildAt(0) instanceof WebView) {
                C17252t.m75162b((WebView) getChildAt(0));
                return;
            }
            return;
        }
        C17177f.m74453d("OctopusAd", "enter onWindowVisibilityChanged before dismantleBroadcast");
        C17238f.m75098b(C17238f.f63732a, C17238f.m75089a(C17080R.string.hidden));
        if (this.f63976e != null && this.f64118v) {
            m75504t();
        }
        if (getChildAt(0) instanceof WebView) {
            C17252t.m75163c((WebView) getChildAt(0));
        }
    }

    @Override // com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a
    /* JADX INFO: renamed from: r */
    public void mo75461r() {
        InterfaceC17289c interfaceC17289c = this.f64114A;
        if (interfaceC17289c != null) {
            interfaceC17289c.mo74313o();
            this.f64114A = null;
        }
        C17177f.m74453d("OctopusAd", "enter activityOnDestroy before dismantleBroadcast");
        if (this.f63976e != null) {
            m75504t();
        }
    }

    public boolean getResizeAdToFitContainer() {
        return this.f64119w;
    }

    public EnumC17203i getTransitionType() {
        C17196b c17196b = this.f64121y;
        if (c17196b != null) {
            return c17196b.getTransitionType();
        }
        return EnumC17203i.NONE;
    }
}
