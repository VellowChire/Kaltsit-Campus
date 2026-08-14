package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.wireless.security.SecExceptionCode;
import com.anythink.core.common.inner.p124b.C4691b;
import com.anythink.core.common.p114a.C4522b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1359l1.C18183t;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1372n2.C18330l;
import com.smartdigimkt.p1372n2.C18338t;
import com.smartdigimkt.p1396r1.C18648j3;
import com.smartdigimkt.p1396r1.C18764z1;
import com.smartdigimkt.p1396r1.InterfaceC18584b3;
import com.smartdigimkt.p1396r1.RunnableC18575a2;
import com.smartdigimkt.p1396r1.RunnableC18583b2;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18743w1;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18750x1;
import com.smartdigimkt.p1407t.C18934n;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1429w3.C19178f;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.api.SDMSDK;
import com.smartdigimkt.sdk.basead.p1406ui.component.CTAButtonLayout;
import java.util.Map;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseSplashATView extends BaseATView {

    /* JADX INFO: renamed from: C */
    public final TextView f69150C;

    /* JADX INFO: renamed from: D */
    public final CloseFrameLayout f69151D;

    /* JADX INFO: renamed from: E */
    public ViewGroup f69152E;

    /* JADX INFO: renamed from: F */
    public final String f69153F;

    /* JADX INFO: renamed from: G */
    public Timer f69154G;

    /* JADX INFO: renamed from: H */
    public volatile boolean f69155H;

    /* JADX INFO: renamed from: I */
    public InterfaceC18164a f69156I;

    /* JADX INFO: renamed from: J */
    public C18648j3 f69157J;

    /* JADX INFO: renamed from: K */
    public final C19178f f69158K;

    /* JADX INFO: renamed from: L */
    public long f69159L;

    /* JADX INFO: renamed from: M */
    public long f69160M;

    /* JADX INFO: renamed from: N */
    public boolean f69161N;

    /* JADX INFO: renamed from: O */
    public C18934n f69162O;

    /* JADX INFO: renamed from: P */
    public final ViewOnClickListenerC18743w1 f69163P;

    /* JADX INFO: renamed from: Q */
    public C18338t f69164Q;

    /* JADX INFO: renamed from: R */
    public Map f69165R;

    /* JADX INFO: renamed from: S */
    public int f69166S;

    /* JADX INFO: renamed from: T */
    public final AtomicInteger f69167T;

    /* JADX INFO: renamed from: U */
    public boolean f69168U;

    /* JADX INFO: renamed from: V */
    public boolean f69169V;

    /* JADX INFO: renamed from: W */
    public boolean f69170W;

    /* JADX INFO: renamed from: a0 */
    public boolean f69171a0;

    public BaseSplashATView(Context context) {
        super(context);
        this.f69153F = "Skip";
        this.f69159L = 5000L;
        this.f69160M = 5000L;
        this.f69161N = false;
        this.f69163P = new ViewOnClickListenerC18743w1(this);
        this.f69166S = 2;
        this.f69167T = new AtomicInteger(1);
        this.f69168U = false;
        this.f69169V = false;
        this.f69170W = false;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: a */
    public void mo77721a() {
        C18016a c18016a = this.f69038b;
        if (c18016a != null) {
            this.f69164Q = new C18338t(this.f69039c, c18016a.f66605r);
        }
    }

    public void beforeSplashEndCardShow() {
        mo77722a(118);
        Map map = this.f69165R;
        if (map != null) {
            map.put(C4522b.b.f10982d, 1);
        }
    }

    public void checkSkipViewLocation() {
        try {
            ViewGroup.LayoutParams layoutParams = this.f69150C.getLayoutParams();
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                int iM78339e = ((FrameLayout.LayoutParams) layoutParams).topMargin + AbstractC19247k.m78339e(getContext());
                int[] iArr = new int[2];
                this.f69150C.getLocationOnScreen(iArr);
                int i = iArr[1];
                if (i < iM78339e) {
                    int i2 = iM78339e - i;
                    ViewParent parent = this.f69150C.getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).setPadding(((ViewGroup) parent).getPaddingLeft(), ((ViewGroup) parent).getPaddingTop() + i2, ((ViewGroup) parent).getPaddingRight(), ((ViewGroup) parent).getPaddingBottom());
                    }
                    View viewFindViewById = findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_btn_mute_id", "id"));
                    if (viewFindViewById != null && (viewFindViewById.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
                        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams();
                        layoutParams2.topMargin += i2;
                        viewFindViewById.setLayoutParams(layoutParams2);
                    }
                    View viewFindViewById2 = findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_feedback_ll_id", "id"));
                    if (viewFindViewById2 == null || !(viewFindViewById2.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
                        return;
                    }
                    RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) viewFindViewById2.getLayoutParams();
                    layoutParams3.topMargin += i2;
                    viewFindViewById2.setLayoutParams(layoutParams3);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    public void destroy() {
        super.destroy();
        this.f69156I = null;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: g */
    public final void mo77735g() {
        this.f69168U = true;
        InterfaceC18164a interfaceC18164a = this.f69156I;
        if (interfaceC18164a != null) {
            interfaceC18164a.onAdShow(new C18183t());
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    public int getATViewType() {
        return 3;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    public RelativeLayout.LayoutParams getSpecialNoteViewLayoutParams() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        if (this.f69038b.f66605r.f66907m == 2) {
            layoutParams.addRule(11);
            layoutParams.addRule(12);
            layoutParams.setMargins(0, 0, 0, AbstractC19247k.m78321a(getContext(), 154.0f));
        } else {
            int measuredHeight = (getMeasuredHeight() * 2) / 3;
            layoutParams.addRule(11);
            layoutParams.setMargins(0, measuredHeight, 0, 0);
        }
        return layoutParams;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: h */
    public final void mo77736h() {
        if (!(this.f69039c instanceof AbstractC18079h) || this.f69157J == null) {
            return;
        }
        post(new RunnableC18583b2(this));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: i */
    public final void mo77737i() {
        if (this.f69039c instanceof AbstractC18079h) {
            if (this.f69157J == null) {
                this.f69157J = new C18648j3(this);
            }
            this.f69157J.m77569a();
        }
    }

    /* JADX INFO: renamed from: l */
    public boolean mo77774l() {
        return false;
    }

    public boolean needShowSplashEndCard() {
        return (!this.f69044h || this.f69161N) && AbstractC19080z.m77994d(this.f69039c, this.f69038b);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        mo77742a(3, false);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        checkSkipViewLocation();
    }

    public void onSplashEndCardCountDownTick(long j) {
        this.f69161N = true;
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        if (z) {
            mo77722a(110);
        } else {
            mo77722a(111);
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (Build.VERSION.SDK_INT < 28) {
            if (z) {
                mo77722a(110);
            } else {
                mo77722a(111);
            }
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i != 0 || this.f69169V) {
            return;
        }
        this.f69169V = true;
        if (this.f69171a0) {
            return;
        }
        this.f69151D.setVisibility(0);
        this.f69151D.setOnClickListener(new ViewOnClickListenerC18750x1(this));
        this.f69170W = false;
        Timer timer = new Timer();
        this.f69154G = timer;
        timer.schedule(new C18764z1(this), 1000L, 1000L);
        m77780a(this.f69159L);
        this.f69159L -= 1000;
    }

    public void setAdExtraInfoMap(Map<String, Object> map) {
        this.f69165R = map;
    }

    public void setDontCountDown(boolean z) {
        CloseFrameLayout closeFrameLayout;
        this.f69171a0 = z;
        if (!z || (closeFrameLayout = this.f69151D) == null) {
            return;
        }
        closeFrameLayout.setVisibility(8);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: f */
    public final void mo77734f() {
        m77781a(new C17633f(C4691b.f13856k, C4691b.f13846ag));
    }

    /* JADX INFO: renamed from: a */
    public final void m77781a(C17633f c17633f) {
        if (this.f69168U) {
            return;
        }
        this.f69168U = true;
        InterfaceC18164a interfaceC18164a = this.f69156I;
        if (interfaceC18164a != null) {
            interfaceC18164a.onShowFailed(c17633f);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77780a(long j) {
        if (this.f69038b.f66605r.f66901k == 0) {
            this.f69150C.setText((j / 1000) + "s | " + this.f69153F);
            return;
        }
        this.f69150C.setText((j / 1000) + " s");
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo77726a(C18183t c18183t) {
        AbstractC18075d abstractC18075d;
        InterfaceC18164a interfaceC18164a = this.f69156I;
        if (interfaceC18164a != null) {
            interfaceC18164a.onAdClick(c18183t);
        }
        AbstractC18074c abstractC18074c = this.f69039c;
        if (abstractC18074c == null || (abstractC18075d = abstractC18074c.f66791w) == null || abstractC18075d.f66805D0 != 1) {
            return;
        }
        C19202e.m78157a().m78162a(new RunnableC18575a2(this));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo77728a(boolean z) {
        InterfaceC18164a interfaceC18164a = this.f69156I;
        if (interfaceC18164a != null) {
            interfaceC18164a.onDeeplinkCallback(z);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo77723a(int i, int i2) {
        super.mo77723a(i, i2);
        m77720a((InterfaceC18584b3) this.f69151D, true);
    }

    /* JADX INFO: renamed from: a */
    public void mo77742a(int i, boolean z) {
        AbstractC18075d abstractC18075d;
        AbstractC18075d abstractC18075d2;
        C19221d c19221d;
        Timer timer = this.f69154G;
        if (timer != null) {
            timer.cancel();
        }
        this.f69154G = null;
        if (!((i != 2 && i != 7) || (abstractC18075d = this.f69038b.f66605r) == null || abstractC18075d.f66803C1 == 1) || this.f69155H) {
            return;
        }
        if (i == 2 && mo77774l()) {
            Map map = this.f69165R;
            if (map != null) {
                map.put(C4522b.b.f10981c, 1);
                return;
            }
            return;
        }
        this.f69155H = true;
        this.f69166S = i;
        if (i == 6 && (c19221d = this.f69050n) != null) {
            c19221d.m78206d();
        }
        if (i == 1 && this.f69170W && (abstractC18075d2 = this.f69038b.f66605r) != null && abstractC18075d2.f66803C1 != 1) {
            i = 11;
        }
        mo77722a(SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED);
        if (!this.f69168U) {
            m77781a(new C17633f(C4691b.f13856k, "SplashView not showing on screen."));
        }
        AbstractC19029h.m77928a(this.f69039c, this.f69038b, this.f69060x, this.f69059w);
        Map map2 = this.f69165R;
        if (map2 != null) {
            map2.put(C4522b.b.f10979a, Integer.valueOf(i));
            this.f69165R.put(C4522b.b.f10980b, Boolean.valueOf(z));
        }
        InterfaceC18164a interfaceC18164a = this.f69156I;
        if (interfaceC18164a != null) {
            interfaceC18164a.onAdClosed();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: a */
    public void mo77722a(int i) {
        super.mo77722a(i);
        if (i == 110) {
            this.f69167T.set(2);
        } else {
            if (i != 111) {
                return;
            }
            this.f69167T.set(3);
        }
    }

    public BaseSplashATView(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, InterfaceC18164a interfaceC18164a) {
        Drawable directlySplashAdCTAButtongBgDrawable;
        AbstractC18075d abstractC18075d;
        super(context, c18016a, abstractC18074c);
        this.f69153F = "Skip";
        this.f69159L = 5000L;
        this.f69160M = 5000L;
        this.f69161N = false;
        this.f69163P = new ViewOnClickListenerC18743w1(this);
        this.f69166S = 2;
        int iM77098a = 1;
        this.f69167T = new AtomicInteger(1);
        this.f69168U = false;
        this.f69169V = false;
        this.f69170W = false;
        if (abstractC18074c != null && (abstractC18075d = abstractC18074c.f66791w) != null) {
            iM77098a = abstractC18075d.m77098a();
        }
        this.f69158K = new C19178f(iM77098a);
        this.f69156I = interfaceC18164a;
        this.f69153F = getResources().getString(AbstractC19247k.m78322a(getContext(), "myoffer_splash_skip_text", "string"));
        this.f69150C = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_skip", "id"));
        CloseFrameLayout closeFrameLayout = (CloseFrameLayout) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_splash_skip_area", "id"));
        this.f69151D = closeFrameLayout;
        this.f69152E = (ViewGroup) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_feedback_ll_id", "id"));
        this.f69159L = this.f69038b.f66605r.f66904l;
        this.f69155H = false;
        m77720a((InterfaceC18584b3) closeFrameLayout, false);
        if (abstractC18074c.mo76847e() == 4) {
            try {
                View view = this.f69049m;
                if (view != null && (view instanceof CTAButtonLayout) && (directlySplashAdCTAButtongBgDrawable = SDMSDK.getInstance().getDirectlyOfferSetting().getDirectlySplashAdCTAButtongBgDrawable()) != null) {
                    ((CTAButtonLayout) this.f69049m).changeMajorButtonBackground(directlySplashAdCTAButtongBgDrawable);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        C18016a c18016a2 = this.f69038b;
        this.f69160M = c18016a2.f66605r.f66808E0;
        new C18330l(this.f69039c, c18016a2).m77342a(this);
    }
}
