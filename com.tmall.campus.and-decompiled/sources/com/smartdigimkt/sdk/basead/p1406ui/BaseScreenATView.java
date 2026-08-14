package com.smartdigimkt.sdk.basead.p1406ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1303c2.AbstractC17592d;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1309d1.DialogC17649i;
import com.smartdigimkt.p1330g2.AbstractC17955f;
import com.smartdigimkt.p1330g2.C17957g;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1359l1.AbstractC18182s;
import com.smartdigimkt.p1359l1.C18183t;
import com.smartdigimkt.p1372n2.C18330l;
import com.smartdigimkt.p1372n2.C18338t;
import com.smartdigimkt.p1396r1.C18629h0;
import com.smartdigimkt.p1396r1.C18648j3;
import com.smartdigimkt.p1396r1.C18685o0;
import com.smartdigimkt.p1396r1.C18699q;
import com.smartdigimkt.p1396r1.C18700q0;
import com.smartdigimkt.p1396r1.C18706r;
import com.smartdigimkt.p1396r1.C18707r0;
import com.smartdigimkt.p1396r1.C18721t0;
import com.smartdigimkt.p1396r1.C18728u0;
import com.smartdigimkt.p1396r1.C18742w0;
import com.smartdigimkt.p1396r1.C18749x0;
import com.smartdigimkt.p1396r1.InterfaceC18584b3;
import com.smartdigimkt.p1396r1.RunnableC18621g0;
import com.smartdigimkt.p1396r1.RunnableC18677n0;
import com.smartdigimkt.p1396r1.RunnableC18693p0;
import com.smartdigimkt.p1396r1.RunnableC18714s0;
import com.smartdigimkt.p1396r1.RunnableC18735v0;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18637i0;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18645j0;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18653k0;
import com.smartdigimkt.p1407t.C18934n;
import com.smartdigimkt.p1413u.C18971a;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1419v.AbstractC19070p;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1419v.C19050b0;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.p1439y1.C19222e;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.p1443z.AbstractC19283s;
import com.smartdigimkt.p1448z4.AbstractC19310e;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.WebLandpagePlayerView;
import com.smartdigimkt.sdk.basead.p1406ui.component.CTAButtonLayout;
import com.smartdigimkt.sdk.basead.p1406ui.web.WebProgressBarView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseScreenATView extends BaseATView {
    public static final int FORMAT_INTERSTITIAL = 3;
    public static final int FORMAT_REWARD_VIDEO = 1;
    public static final String TAG = "BaseScreenATView";

    /* JADX INFO: renamed from: C */
    public final int f69084C;

    /* JADX INFO: renamed from: D */
    public final int f69085D;

    /* JADX INFO: renamed from: E */
    public int f69086E;

    /* JADX INFO: renamed from: F */
    public int f69087F;

    /* JADX INFO: renamed from: G */
    public int f69088G;

    /* JADX INFO: renamed from: H */
    public int f69089H;

    /* JADX INFO: renamed from: I */
    public final int f69090I;

    /* JADX INFO: renamed from: J */
    public long f69091J;

    /* JADX INFO: renamed from: K */
    public final long f69092K;

    /* JADX INFO: renamed from: L */
    public long f69093L;

    /* JADX INFO: renamed from: M */
    public boolean f69094M;

    /* JADX INFO: renamed from: N */
    public int f69095N;

    /* JADX INFO: renamed from: O */
    public int f69096O;

    /* JADX INFO: renamed from: P */
    public final long f69097P;

    /* JADX INFO: renamed from: Q */
    public final long f69098Q;

    /* JADX INFO: renamed from: R */
    public long f69099R;

    /* JADX INFO: renamed from: S */
    public long f69100S;

    /* JADX INFO: renamed from: T */
    public boolean f69101T;

    /* JADX INFO: renamed from: U */
    public boolean f69102U;

    /* JADX INFO: renamed from: V */
    public boolean f69103V;

    /* JADX INFO: renamed from: W */
    public boolean f69104W;

    /* JADX INFO: renamed from: a0 */
    public boolean f69105a0;

    /* JADX INFO: renamed from: b0 */
    public float f69106b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f69107c0;

    /* JADX INFO: renamed from: d0 */
    public boolean f69108d0;

    /* JADX INFO: renamed from: e0 */
    public RelativeLayout f69109e0;

    /* JADX INFO: renamed from: f0 */
    public PanelView f69110f0;

    /* JADX INFO: renamed from: g0 */
    public BaseEndCardView f69111g0;

    /* JADX INFO: renamed from: h0 */
    public C18648j3 f69112h0;

    /* JADX INFO: renamed from: i0 */
    public C18934n f69113i0;

    /* JADX INFO: renamed from: j0 */
    public CountDownView f69114j0;

    /* JADX INFO: renamed from: k0 */
    public CloseImageView f69115k0;

    /* JADX INFO: renamed from: l0 */
    public ViewGroup f69116l0;

    /* JADX INFO: renamed from: m0 */
    public MuteImageView f69117m0;

    /* JADX INFO: renamed from: n0 */
    public FullScreenHeaderPanelView f69118n0;

    /* JADX INFO: renamed from: o0 */
    public ValueAnimator f69119o0;

    /* JADX INFO: renamed from: p0 */
    public C18330l f69120p0;

    /* JADX INFO: renamed from: q0 */
    public C19222e f69121q0;

    /* JADX INFO: renamed from: r0 */
    public final C18338t f69122r0;

    /* JADX INFO: renamed from: s0 */
    public AbstractC18182s f69123s0;

    /* JADX INFO: renamed from: t0 */
    public boolean f69124t0;

    /* JADX INFO: renamed from: u0 */
    public boolean f69125u0;

    /* JADX INFO: renamed from: v0 */
    public final RunnableC18714s0 f69126v0;

    /* JADX INFO: renamed from: w0 */
    public int f69127w0;

    /* JADX INFO: renamed from: x0 */
    public int f69128x0;

    /* JADX INFO: renamed from: y0 */
    public int f69129y0;

    /* JADX INFO: renamed from: z0 */
    public int f69130z0;

    public BaseScreenATView(Context context) {
        super(context);
        this.f69096O = 100;
        this.f69101T = false;
        this.f69126v0 = new RunnableC18714s0(this);
    }

    private void getScreenParams() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        this.f69086E = i;
        int i2 = displayMetrics.heightPixels;
        this.f69087F = i2;
        this.f69127w0 = i;
        this.f69128x0 = i2;
    }

    /* JADX INFO: renamed from: A */
    public void mo77743A() {
    }

    /* JADX INFO: renamed from: B */
    public void mo77744B() {
    }

    /* JADX INFO: renamed from: C */
    public void mo77745C() {
    }

    /* JADX INFO: renamed from: D */
    public final void m77746D() {
        AbstractC18075d abstractC18075d;
        if (getFeedbackButton() != null && getFeedbackButton().getVisibility() != 0) {
            getFeedbackButton().setVisibility(0);
        }
        this.f69107c0 = true;
        View view = this.f69049m;
        if (view != null && (view instanceof CTAButtonLayout) && ((CTAButtonLayout) view).needInterceptCloseViewShow()) {
            ((CTAButtonLayout) this.f69049m).activateSubCloseButton();
            boolean z = this.f69102U;
            if (!z) {
                return;
            }
            if (z && getPanelView() != null && getPanelView().getVisibility() == 0) {
                return;
            }
        }
        if (getCloseView() == null || getCloseView().getVisibility() == 0) {
            return;
        }
        getCloseView().setVisibility(0);
        C18016a c18016a = this.f69038b;
        double d = this.f69044h ? 1.0d : (c18016a == null || (abstractC18075d = c18016a.f66605r) == null) ? 1.0d : abstractC18075d.f66921q1;
        CloseImageView closeView = getCloseView();
        float f = this.f69106b0;
        if (closeView != null) {
            closeView.setClickAreaScaleFactor(f);
            closeView.setClickViewAlpha(d);
        }
    }

    /* JADX INFO: renamed from: E */
    public void mo77747E() {
        int i;
        mo77722a(102);
        this.f69102U = true;
        int iNextInt = 0;
        if (AbstractC19080z.m77991b(this.f69039c)) {
            if (this.f69111g0 == null) {
                MraidEndCardView mraidEndCardView = new MraidEndCardView(getContext(), this.f69039c, this.f69038b, this.f69061y);
                mraidEndCardView.setEndCardListener(new C18742w0(this));
                m77725a(this.f69109e0);
                mraidEndCardView.init(false);
                this.f69111g0 = mraidEndCardView;
            }
            mo77772y();
            mo77770w();
        } else {
            this.f69095N = getPanelViewTypeForShowEndCard();
            EndCardView endCardView = new EndCardView(getContext(), this.f69039c, this.f69038b);
            endCardView.setSize(this.f69086E, this.f69087F);
            endCardView.init(false, false, new C18749x0(this));
            this.f69111g0 = endCardView;
            mo77772y();
            endCardView.load();
            if (mo77756b(this.f69095N)) {
                mo77748F();
                PanelView panelView = getPanelView();
                if (panelView != null && panelView.getVisibility() == 0) {
                    if (panelView.getCTAButton() == null || panelView.getCTAButton().getVisibility() != 0) {
                        setTrackClickAreaView(panelView);
                    } else {
                        setTrackClickAreaView(panelView.getCTAButton());
                    }
                }
            }
            mo77770w();
        }
        BaseEndCardView baseEndCardView = this.f69111g0;
        if (baseEndCardView != null) {
            RunnableC18735v0 runnableC18735v0 = new RunnableC18735v0(this);
            AbstractC18075d abstractC18075d = this.f69038b.f66605r;
            if (!this.f69107c0 && abstractC18075d != null && (i = (int) (abstractC18075d.f66928t / 100.0f)) != 0) {
                Random random = new Random();
                if (random.nextInt(100) <= i) {
                    int i2 = abstractC18075d.f66931u;
                    int i3 = abstractC18075d.f66934v;
                    if (i3 > 0) {
                        if (i2 == i3) {
                            iNextInt = i2;
                        } else {
                            try {
                                iNextInt = random.nextInt(i3 - i2) + i2;
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                    }
                }
            }
            baseEndCardView.postDelayed(runnableC18735v0, iNextInt);
        }
        AbstractC19070p.m77974a(6, this.f69039c, mo77731b());
    }

    /* JADX INFO: renamed from: F */
    public void mo77748F() {
        PanelView panelView = getPanelView();
        if (panelView != null) {
            if (panelView.getVisibility() != 0) {
                mo77722a(104);
                panelView.setVisibility(0);
            }
            if (panelView.getCTAButton() == null || panelView.getCTAButton().getVisibility() != 0) {
                return;
            }
            View view = this.f69049m;
            if (view == null || !view.equals(panelView.getCTAButton())) {
                if (this.f69049m != null && (panelView.getCTAButton() instanceof CTAButtonLayout)) {
                    View view2 = this.f69049m;
                    if (view2 instanceof CTAButtonLayout) {
                        String majorCTAText = ((CTAButtonLayout) view2).getMajorCTAText();
                        if (!TextUtils.isEmpty(majorCTAText)) {
                            ((CTAButtonLayout) panelView.getCTAButton()).setMajorCTAText(majorCTAText);
                        }
                    }
                }
                this.f69049m = panelView.getCTAButton();
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public void mo77749G() {
        if (this.f69118n0 == null) {
            mo77743A();
        }
        FullScreenHeaderPanelView fullScreenHeaderPanelView = this.f69118n0;
        if (fullScreenHeaderPanelView == null || fullScreenHeaderPanelView.getVisibility() == 0) {
            return;
        }
        ValueAnimator valueAnimator = this.f69119o0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.2f, 1.0f);
        this.f69119o0 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f69119o0.addUpdateListener(new C18685o0(this));
        this.f69119o0.start();
        this.f69118n0.setAlpha(0.2f);
        this.f69118n0.setVisibility(0);
    }

    /* JADX INFO: renamed from: H */
    public void mo77750H() {
        mo77758d(0);
        MuteImageView muteImageView = this.f69117m0;
        if (muteImageView != null && muteImageView.getVisibility() != 0) {
            this.f69117m0.setVisibility(0);
        }
        mo77744B();
    }

    /* JADX INFO: renamed from: I */
    public final void m77751I() {
        C19221d c19221d = this.f69050n;
        if (c19221d != null) {
            c19221d.m78206d();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: a */
    public void mo77721a() {
        getScreenParams();
        getMaterialRealSize();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: b */
    public final C17639l mo77731b() {
        C17639l c17639l = new C17639l(this.f69038b, this.f69045i);
        c17639l.f65416e = getWidth();
        c17639l.f65417f = getHeight();
        C19221d c19221d = this.f69050n;
        if (c19221d != null) {
            c17639l.f65419h = c19221d.m78199a(true);
        }
        try {
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            c17639l.f65423l = iArr[0];
            c17639l.f65424m = iArr[1];
        } catch (Throwable unused) {
        }
        c17639l.f65425n = 100;
        C19221d c19221d2 = this.f69050n;
        if (c19221d2 != null) {
            c17639l.f65419h = c19221d2.m78199a(true);
        }
        c17639l.f65426o = this.f69057u;
        return c17639l;
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo77756b(int i);

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: c */
    public final void mo77732c() {
        C17957g c17957g;
        AbstractC17592d abstractC17592d;
        super.mo77732c();
        C18706r c18706r = this.f69051o;
        if (c18706r != null) {
            C18707r0 c18707r0 = new C18707r0(this);
            ArrayList arrayList = c18706r.f66454e;
            if (arrayList == null || arrayList.size() <= 0) {
                c17957g = null;
                if (c17957g != null && (abstractC17592d = c17957g.f66473i) != null) {
                    abstractC17592d.f65253h = c18707r0;
                }
            } else {
                for (AbstractC17955f abstractC17955f : c18706r.f66454e) {
                    if (abstractC17955f instanceof C17957g) {
                        c17957g = (C17957g) abstractC17955f;
                        break;
                    }
                }
                c17957g = null;
                if (c17957g != null) {
                    abstractC17592d.f65253h = c18707r0;
                }
            }
        }
        C19221d c19221d = this.f69050n;
        if (c19221d != null) {
            c19221d.f70818g = this.f69051o;
        }
    }

    /* JADX INFO: renamed from: d */
    public void mo77758d(int i) {
        C19222e c19222e = this.f69121q0;
        if (c19222e != null) {
            c19222e.m78207a(i);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    public void destroy() {
        C18971a c18971a;
        super.destroy();
        this.f69123s0 = null;
        BaseEndCardView baseEndCardView = this.f69111g0;
        if (baseEndCardView != null) {
            baseEndCardView.mo77740a();
        }
        C19221d c19221d = this.f69050n;
        if (c19221d == null || (c18971a = c19221d.f70825n) == null) {
            return;
        }
        c18971a.m77887a();
        c19221d.f70825n = null;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: g */
    public final void mo77735g() {
        int i;
        AbstractC18182s abstractC18182s = this.f69123s0;
        if (abstractC18182s != null) {
            int i2 = this.f69096O;
            if (i2 == 101) {
                i = 7;
            } else if (i2 != 1) {
                i = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        i = 5;
                        if (i2 != 4) {
                            i = i2 != 5 ? 1 : 6;
                        }
                    } else {
                        i = 4;
                    }
                }
            } else {
                i = this.f69038b.f66605r.f66908m0 == 1 ? 2 : 8;
            }
            C18183t c18183t = new C18183t();
            c18183t.f67579c = i;
            if ((this instanceof LetterFullScreenATView) || (this instanceof LetterHalfScreenATView)) {
                c18183t.f67580d = 1;
            } else {
                c18183t.f67580d = 2;
            }
            if (this instanceof FullScreenATView) {
                c18183t.f67582f = false;
            } else {
                c18183t.f67582f = true;
            }
            c18183t.f67583g = this.f69038b.f66605r.f66888f1;
            abstractC18182s.mo77015b(c18183t);
        }
    }

    public float getCloseButtonScaleFactor() {
        return this.f69106b0;
    }

    public CloseImageView getCloseView() {
        return this.f69115k0;
    }

    public ViewGroup getFeedbackButton() {
        return this.f69116l0;
    }

    public long getHideBannerTime() {
        return this.f69093L;
    }

    public void getMaterialRealSize() {
        int i;
        String str = this.f69039c.f66774f;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AbstractC18074c abstractC18074c = this.f69039c;
        synchronized (abstractC18074c) {
            i = abstractC18074c.f66747I;
        }
        if (i > 0 || this.f69039c.m77076b() > 0) {
            this.f69129y0 = this.f69039c.m77079c();
            int iM77076b = this.f69039c.m77076b();
            this.f69130z0 = iM77076b;
            this.f69127w0 = this.f69129y0;
            this.f69128x0 = iM77076b;
            return;
        }
        C19202e.m78157a().getClass();
        if (C19202e.m78158b()) {
            return;
        }
        C19050b0.m77962a().getClass();
        int[] iArrM78413a = AbstractC19310e.m78413a(C19050b0.m77963a(1, str));
        if (iArrM78413a != null) {
            int i2 = iArrM78413a[0];
            this.f69129y0 = i2;
            int i3 = iArrM78413a[1];
            this.f69130z0 = i3;
            this.f69127w0 = i2;
            this.f69128x0 = i3;
        }
    }

    public PanelView getPanelView() {
        return this.f69110f0;
    }

    public abstract int getPanelViewTypeForShowEndCard();

    public int getPlayerViewType() {
        return this.f69096O;
    }

    public long getShowBannerTime() {
        return this.f69091J;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    public RelativeLayout.LayoutParams getSpecialNoteViewLayoutParams() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        if (this.f69085D == 2) {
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
        C18016a c18016a;
        AbstractC18075d abstractC18075d;
        this.f69105a0 = false;
        C19202e.m78157a().m78162a(new RunnableC18621g0(this));
        if (this.f69108d0 && this.f69084C == 3 && (c18016a = this.f69038b) != null && (abstractC18075d = c18016a.f66605r) != null && abstractC18075d.f66805D0 == 1) {
            C19221d c19221d = this.f69050n;
            if (c19221d != null) {
                c19221d.m78206d();
            }
            mo77757c(6);
        }
    }

    public void handleFullScreenClick() {
    }

    public boolean hasReward() {
        return this.f69103V;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: i */
    public final void mo77737i() {
        this.f69105a0 = true;
        if (this.f69112h0 == null) {
            this.f69112h0 = new C18648j3(this.f69109e0);
        }
        this.f69112h0.m77569a();
    }

    public void init() {
        mo77765r();
        if (this.f69102U) {
            mo77747E();
            return;
        }
        int i = this.f69084C;
        if (1 == i) {
            if (this.f69096O == 100) {
                mo77754a((List) null);
            } else {
                C19202e.m78157a().m78165c(new RunnableC18677n0(this, new C18728u0(this)));
            }
            if (AbstractC19080z.m77991b(this.f69039c)) {
                C18016a c18016a = this.f69038b;
                AbstractC18074c abstractC18074c = this.f69039c;
                HashMap map = AbstractC19283s.f71089a;
                if ((c18016a == null || abstractC18074c == null || !AbstractC19283s.f71090b.containsKey(AbstractC19283s.m78382a(2, c18016a, abstractC18074c))) && this.f69111g0 == null) {
                    MraidEndCardView mraidEndCardView = new MraidEndCardView(getContext(), this.f69039c, this.f69038b, this.f69061y);
                    mraidEndCardView.setEndCardListener(new C18742w0(this));
                    m77725a(this.f69109e0);
                    mraidEndCardView.init(true);
                    this.f69111g0 = mraidEndCardView;
                    return;
                }
                return;
            }
            return;
        }
        if (3 == i) {
            if (!AbstractC19080z.m77995e(this.f69039c, this.f69038b)) {
                mo77747E();
                if (!AbstractC19080z.m77991b(this.f69039c)) {
                    m77724a(Math.max(0, this.f69038b.f66605r.f66849S), new RunnableC18693p0(this));
                }
                mo77744B();
                return;
            }
            mo77754a(new ArrayList());
            if (AbstractC19080z.m77991b(this.f69039c)) {
                C18016a c18016a2 = this.f69038b;
                AbstractC18074c abstractC18074c2 = this.f69039c;
                HashMap map2 = AbstractC19283s.f71089a;
                if ((c18016a2 == null || abstractC18074c2 == null || !AbstractC19283s.f71090b.containsKey(AbstractC19283s.m78382a(2, c18016a2, abstractC18074c2))) && this.f69111g0 == null) {
                    MraidEndCardView mraidEndCardView2 = new MraidEndCardView(getContext(), this.f69039c, this.f69038b, this.f69061y);
                    mraidEndCardView2.setEndCardListener(new C18742w0(this));
                    m77725a(this.f69109e0);
                    mraidEndCardView2.init(true);
                    this.f69111g0 = mraidEndCardView2;
                }
            }
        }
    }

    public boolean isShowEndCard() {
        return this.f69102U;
    }

    public boolean isVideoMute() {
        return this.f69104W;
    }

    /* JADX INFO: renamed from: l */
    public void mo77759l() {
        if (getPanelView() == null || getPanelView().getVisibility() == 8) {
            return;
        }
        getPanelView().setVisibility(8);
    }

    /* JADX INFO: renamed from: m */
    public void mo77760m() {
        C18330l c18330l = new C18330l(this.f69039c, this.f69038b);
        this.f69120p0 = c18330l;
        c18330l.m77342a(this);
    }

    /* JADX INFO: renamed from: n */
    public void mo77761n() {
        if (getCloseView() != null) {
            this.f69106b0 = m77720a((InterfaceC18584b3) getCloseView(), false);
            getCloseView().setVisibility(8);
            getCloseView().setOnClickListener(new ViewOnClickListenerC18645j0(this));
        }
    }

    /* JADX INFO: renamed from: o */
    public void mo77762o() {
        if (getFeedbackButton() != null) {
            getFeedbackButton().setOnClickListener(new ViewOnClickListenerC18653k0(this));
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        C19221d c19221d;
        BasePlayerView basePlayerView;
        if (!m77766s() || (c19221d = this.f69050n) == null || (basePlayerView = c19221d.f70819h) == null || !(basePlayerView instanceof WebLandpagePlayerView)) {
            return;
        }
        ((WebLandpagePlayerView) basePlayerView).onActivityResult(i, i2, intent);
    }

    /* JADX INFO: renamed from: p */
    public void mo77763p() {
    }

    /* JADX INFO: renamed from: q */
    public void mo77764q() {
        PanelView panelView = this.f69110f0;
        if (panelView != null) {
            panelView.setVisibility(4);
            PanelView panelView2 = this.f69110f0;
            AbstractC18074c abstractC18074c = this.f69039c;
            C18016a c18016a = this.f69038b;
            panelView2.init(abstractC18074c, c18016a, this.f69085D, AbstractC19080z.m77987a(c18016a), new C18629h0(this));
        }
    }

    /* JADX INFO: renamed from: r */
    public void mo77765r() {
        this.f69109e0 = (RelativeLayout) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_rl_root", "id"));
        this.f69115k0 = (CloseImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_btn_close_id", "id"));
        this.f69110f0 = (PanelView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_banner_view_id", "id"));
        this.f69114j0 = (CountDownView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_count_down_view_id", "id"));
        this.f69117m0 = (MuteImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_btn_mute_id", "id"));
        this.f69116l0 = (ViewGroup) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_feedback_ll_id", "id"));
        C19221d c19221d = new C19221d(this, this.f69038b, this.f69039c, this.f69085D);
        this.f69050n = c19221d;
        int aTViewType = getATViewType();
        BasePlayerView basePlayerView = c19221d.f70819h;
        if (basePlayerView != null) {
            basePlayerView.setViewType(aTViewType);
        }
        C18706r c18706r = this.f69051o;
        if (c18706r != null) {
            this.f69050n.f70818g = c18706r;
            HashMap map = new HashMap();
            map.put("material_direction", Integer.valueOf(this.f69127w0 > this.f69128x0 ? 2 : 1));
            this.f69051o.m76932a(map);
        }
        this.f69050n.f70821j = new C18700q0(this);
        this.f69121q0 = new C19222e(this.f69038b.f66605r, this.f69114j0, (WebProgressBarView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_player_view_progress_bar_id", "id")));
        mo77760m();
        mo77758d(4);
        MuteImageView muteImageView = this.f69117m0;
        if (muteImageView != null) {
            if (muteImageView.getVisibility() != 4) {
                this.f69117m0.setVisibility(4);
            }
            if (this.f69104W) {
                this.f69117m0.setMute(true);
            } else {
                this.f69117m0.setMute(false);
            }
            this.f69117m0.setOnClickListener(new ViewOnClickListenerC18637i0(this));
        }
        mo77761n();
        mo77762o();
        mo77764q();
        mo77763p();
        this.f69094M = mo77756b(this.f69095N);
    }

    /* JADX INFO: renamed from: s */
    public final boolean m77766s() {
        C19221d c19221d;
        BasePlayerView basePlayerView;
        return this.f69084C == 1 && this.f69096O == 101 && (c19221d = this.f69050n) != null && (basePlayerView = c19221d.f70819h) != null && (basePlayerView instanceof WebLandpagePlayerView);
    }

    public void setCloseButtonScaleFactor(float f) {
        this.f69106b0 = f;
        if (getCloseView() != null) {
            getCloseView().setClickAreaScaleFactor(this.f69106b0);
        }
    }

    public void setCountDownDuration(long j) {
        C19222e c19222e = this.f69121q0;
        if (c19222e != null) {
            c19222e.f70834d = j;
            CountDownView countDownView = c19222e.f70832b;
            if (countDownView != null) {
                countDownView.setDuration(j);
            }
        }
    }

    public void setHasReward(boolean z) {
        this.f69103V = z;
    }

    public void setHideBannerTime(long j) {
        this.f69093L = j;
    }

    public void setIsShowEndCard(boolean z) {
        this.f69102U = z;
    }

    public void setListener(AbstractC18182s abstractC18182s) {
        this.f69123s0 = abstractC18182s;
    }

    public void setShowBannerTime(long j) {
        this.f69091J = j;
    }

    public void setVideoMute(boolean z) {
        this.f69104W = z;
    }

    /* JADX INFO: renamed from: t */
    public void mo77767t() {
        AbstractC18182s abstractC18182s;
        if (1 == this.f69084C) {
            m77746D();
            if (this.f69103V) {
                return;
            }
            this.f69103V = true;
            if (this.f69043g || (abstractC18182s = this.f69123s0) == null) {
                return;
            }
            abstractC18182s.mo77014b();
        }
    }

    /* JADX INFO: renamed from: u */
    public abstract void mo77768u();

    /* JADX INFO: renamed from: v */
    public void mo77769v() {
        destroy();
        C19202e c19202eM78157a = C19202e.m78157a();
        c19202eM78157a.f70788b.removeCallbacks(this.f69126v0);
        ValueAnimator valueAnimator = this.f69119o0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    /* JADX INFO: renamed from: w */
    public void mo77770w() {
        AbstractC18075d abstractC18075d;
        BasePlayerView basePlayerView;
        mo77722a(103);
        C19221d c19221d = this.f69050n;
        if (c19221d != null && (basePlayerView = c19221d.f70819h) != null && basePlayerView.getParent() != null && (c19221d.f70819h.getParent() instanceof ViewGroup) && (!AbstractC19080z.m77995e(this.f69039c, this.f69038b) || this.f69048l)) {
            mo77773z();
        }
        mo77758d(8);
        if (getCloseView() != null) {
            C18016a c18016a = this.f69038b;
            double d = this.f69044h ? 1.0d : (c18016a == null || (abstractC18075d = c18016a.f66605r) == null) ? 1.0d : abstractC18075d.f66921q1;
            CloseImageView closeView = getCloseView();
            float f = this.f69106b0;
            if (closeView != null) {
                closeView.setClickAreaScaleFactor(f);
                closeView.setClickViewAlpha(d);
            }
        }
        MuteImageView muteImageView = this.f69117m0;
        if (muteImageView != null && muteImageView.getVisibility() != 8) {
            this.f69117m0.setVisibility(8);
        }
        FullScreenHeaderPanelView fullScreenHeaderPanelView = this.f69118n0;
        if (fullScreenHeaderPanelView == null || fullScreenHeaderPanelView.getVisibility() == 8) {
            return;
        }
        this.f69118n0.setVisibility(8);
    }

    /* JADX INFO: renamed from: x */
    public final void m77771x() {
        DialogC17649i dialogC17649i;
        this.f69101T = true;
        try {
            C18934n c18934n = this.f69113i0;
            if (c18934n == null || (dialogC17649i = c18934n.f69955a) == null || !dialogC17649i.isShowing()) {
                mo77722a(110);
                C19221d c19221d = this.f69050n;
                if (c19221d != null) {
                    c19221d.m78205c();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: y */
    public abstract void mo77772y();

    /* JADX INFO: renamed from: z */
    public void mo77773z() {
        BasePlayerView basePlayerView;
        C19221d c19221d = this.f69050n;
        if (c19221d == null || (basePlayerView = c19221d.f70819h) == null || basePlayerView.getParent() == null) {
            return;
        }
        ((ViewGroup) c19221d.f70819h.getParent()).removeView(c19221d.f70819h);
        c19221d.f70819h = null;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: f */
    public final void mo77734f() {
        m77753a(new C17633f(C4691b.f13856k, C4691b.f13846ag));
        if (AbstractC19080z.m77995e(this.f69039c, this.f69038b)) {
            if (this.f69051o != null) {
                HashMap map = new HashMap();
                map.put("video_play_fail_message", "code[ 40002 ],desc[ the ad has been due ]");
                this.f69051o.m76932a(map);
            }
            mo77722a(108);
            this.f69048l = true;
            if (!this.f69102U) {
                mo77747E();
            }
            C19221d c19221d = this.f69050n;
            if (c19221d != null) {
                c19221d.m78202b();
            }
            mo77773z();
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo77754a(List list) {
        mo77745C();
        if (this.f69090I == 0) {
            m77746D();
        }
        C19221d c19221d = this.f69050n;
        if (c19221d == null) {
            return;
        }
        c19221d.f70820i = new C18721t0(this);
        AbstractC18182s abstractC18182s = this.f69123s0;
        if (abstractC18182s != null) {
            C18699q c18699q = (C18699q) abstractC18182s;
            c18699q.f68680d = "1";
            BaseATActivity baseATActivity = c18699q.f68681e;
            int i = BaseATActivity.f69010y;
            baseATActivity.m77718a("4", 0L);
        }
        if (mo77733e()) {
            this.f69050n.m78201a(this.f69104W, list, this.f69061y);
        }
        if (this.f69096O == 1) {
            mo77747E();
            return;
        }
        BasePlayerView basePlayerView = this.f69050n.f70819h;
        if (basePlayerView != null) {
            basePlayerView.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: c */
    public void mo77757c(int i) {
        C17639l c17639lMo77731b = mo77731b();
        c17639lMo77731b.f65418g = getAdClickRecord();
        AbstractC19070p.m77974a(7, this.f69039c, c17639lMo77731b);
        if (this.f69123s0 != null) {
            AbstractC19029h.m77928a(this.f69039c, this.f69038b, this.f69060x, this.f69059w);
            AbstractC18182s abstractC18182s = this.f69123s0;
            abstractC18182s.f67553b = i;
            abstractC18182s.mo77010a();
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo77755b(long j) {
        C19222e c19222e = this.f69121q0;
        if (c19222e != null) {
            CountDownView countDownView = c19222e.f70832b;
            if (countDownView != null) {
                countDownView.refresh(j);
            }
            WebProgressBarView webProgressBarView = c19222e.f70833c;
            if (webProgressBarView != null) {
                long j2 = c19222e.f70834d;
                if (j2 > 0) {
                    webProgressBarView.setProgress((int) ((j * 100.0d) / j2));
                } else {
                    webProgressBarView.setProgress(100);
                }
            }
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo77723a(int i, int i2) {
        this.f69106b0 = m77720a((InterfaceC18584b3) getCloseView(), true);
        if (this.f69105a0 || this.f69039c == null) {
            return;
        }
        if (i == -100) {
            mo77768u();
        } else {
            super.mo77723a(i, i2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77753a(C17633f c17633f) {
        AbstractC18182s abstractC18182s = this.f69123s0;
        if (abstractC18182s != null) {
            abstractC18182s.mo77011a(c17633f);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo77726a(C18183t c18183t) {
        this.f69108d0 = true;
        AbstractC18182s abstractC18182s = this.f69123s0;
        if (abstractC18182s != null) {
            abstractC18182s.mo77012a(c18183t);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo77728a(boolean z) {
        AbstractC18182s abstractC18182s = this.f69123s0;
        if (abstractC18182s != null) {
            abstractC18182s.mo77013a(z);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo77752a(long j) {
        long j2 = this.f69093L;
        if (j2 >= 0 && j > j2) {
            mo77759l();
        } else if (this.f69094M) {
            long j3 = this.f69091J;
            if (j3 >= 0 && j >= j3) {
                mo77748F();
            }
        }
        if (j <= this.f69098Q) {
            if (j >= this.f69097P) {
                mo77749G();
            }
        } else {
            FullScreenHeaderPanelView fullScreenHeaderPanelView = this.f69118n0;
            if (fullScreenHeaderPanelView == null || fullScreenHeaderPanelView.getVisibility() == 8) {
                return;
            }
            this.f69118n0.setVisibility(8);
        }
    }

    public BaseScreenATView(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, String str, int i, int i2) {
        AbstractC18075d abstractC18075d;
        super(context, c18016a, abstractC18074c, str);
        this.f69096O = 100;
        this.f69101T = false;
        this.f69126v0 = new RunnableC18714s0(this);
        this.f69084C = i;
        this.f69085D = i2;
        this.f69124t0 = false;
        this.f69107c0 = false;
        this.f69125u0 = false;
        if (c18016a != null && (abstractC18075d = c18016a.f66605r) != null && AbstractC19080z.m77990a(abstractC18075d)) {
            this.f69122r0 = new C18338t(abstractC18074c, c18016a.f66605r);
        }
        AbstractC18075d abstractC18075d2 = this.f69038b.f66605r;
        int i3 = abstractC18075d2.f66877c;
        long j = i3 > 0 ? i3 * 1000 : i3;
        this.f69091J = j;
        int i4 = abstractC18075d2.f66880d;
        long j2 = i4 > 0 ? i4 * 1000 : i4;
        this.f69092K = j2;
        if (j2 > 0 && j >= 0) {
            this.f69093L = j + j2;
        } else {
            this.f69093L = j2;
        }
        long j3 = abstractC18075d2.f66811F0;
        this.f69097P = j3;
        long j4 = abstractC18075d2.f66814G0;
        if (j4 > 0) {
            this.f69098Q = j3 + j4;
        }
        this.f69090I = abstractC18075d2.f66889g * 1000;
        this.f69104W = abstractC18075d2.f66886f == 0;
        if (1 == i) {
            if (this.f69039c.m77082g()) {
                this.f69096O = 100;
            } else {
                AbstractC18075d abstractC18075d3 = this.f69038b.f66605r;
                if (abstractC18075d3.f66905l0 == 1) {
                    this.f69096O = 101;
                } else {
                    int i5 = abstractC18075d3.f66908m0;
                    if (i5 > 0) {
                        this.f69096O = i5;
                    }
                }
            }
            long j5 = this.f69038b.f66605r.f66940x;
            this.f69100S = j5 <= 0 ? 30000L : j5;
        }
    }
}
