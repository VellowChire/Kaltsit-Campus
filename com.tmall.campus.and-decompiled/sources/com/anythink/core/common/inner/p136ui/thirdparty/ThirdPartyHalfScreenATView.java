package com.anythink.core.common.inner.p136ui.thirdparty;

import android.content.Context;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.anythink.core.api.ATNetworkConfirmInfo;
import com.anythink.core.api.BaseAd;
import com.anythink.core.basead.p105b.C4471b;
import com.anythink.core.common.inner.mixad.p135f.C4726a;
import com.anythink.core.common.inner.mixad.p135f.C4727b;
import com.anythink.core.common.inner.p123a.C4688a;
import com.anythink.core.common.inner.p123a.C4689b;
import com.anythink.core.common.inner.p124b.C4691b;
import com.anythink.core.common.inner.p127e.C4705e;
import com.anythink.core.common.inner.p136ui.BaseEndCardView;
import com.anythink.core.common.inner.p136ui.BaseScreenATView;
import com.anythink.core.common.inner.p136ui.CloseShadeView;
import com.anythink.core.common.inner.p136ui.HalfScreenATView;
import com.anythink.core.common.inner.p136ui.MuteImageView;
import com.anythink.core.common.inner.p136ui.PanelView;
import com.anythink.core.common.inner.p136ui.thirdparty.C4806b;
import com.anythink.core.common.p117d.InterfaceC4565o;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p145l.InterfaceC4821a;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4839c;
import com.anythink.core.common.p202v.C5180ak;
import com.anythink.core.common.p202v.C5193g;
import com.anythink.core.common.p202v.C5202p;
import java.util.ArrayList;
import java.util.Timer;

/* JADX INFO: loaded from: classes2.dex */
public class ThirdPartyHalfScreenATView extends HalfScreenATView implements InterfaceC4839c {

    /* JADX INFO: renamed from: P */
    private static final String f14494P = "ThirdPartyHalfScreenATView";

    /* JADX INFO: renamed from: Q */
    private BaseAd f14495Q;

    /* JADX INFO: renamed from: R */
    private View f14496R;

    /* JADX INFO: renamed from: S */
    private Timer f14497S;

    /* JADX INFO: renamed from: T */
    private C4727b f14498T;

    /* JADX INFO: renamed from: U */
    private boolean f14499U;

    /* JADX INFO: renamed from: V */
    private boolean f14500V;

    /* JADX INFO: renamed from: W */
    private FrameLayout f14501W;

    /* JADX INFO: renamed from: aa */
    private CountDownTimer f14502aa;

    @Override // com.anythink.core.common.inner.p136ui.HalfScreenATView
    public boolean isAttachRoot() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m11300b(ThirdPartyHalfScreenATView thirdPartyHalfScreenATView) {
        thirdPartyHalfScreenATView.f14499U = true;
        return true;
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ boolean m11313n(ThirdPartyHalfScreenATView thirdPartyHalfScreenATView) {
        thirdPartyHalfScreenATView.f14500V = true;
        return true;
    }

    public ThirdPartyHalfScreenATView(Context context) {
        super(context);
        this.f14499U = false;
        this.f14500V = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ThirdPartyHalfScreenATView(Context context, C4682x c4682x, AbstractC4681w abstractC4681w, String str, int i, int i2, BaseAd baseAd, InterfaceC4821a interfaceC4821a) {
        FrameLayout.LayoutParams layoutParams;
        super(context, c4682x, abstractC4681w, str, i, i2);
        this.f14499U = false;
        this.f14500V = false;
        this.f14495Q = baseAd;
        this.f14496R = baseAd.getAdMediaView(new Object[0]);
        if (interfaceC4821a instanceof View) {
            View view = (View) interfaceC4821a;
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams = new FrameLayout.LayoutParams(layoutParams2.width, layoutParams2.height);
            } else {
                layoutParams = new FrameLayout.LayoutParams(-2, -2);
            }
            layoutParams.gravity = 17;
            this.f14501W.addView(view, layoutParams);
        }
        if (m11293F()) {
            this.f14138r = -1;
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.HalfScreenATView, com.anythink.core.common.inner.p136ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo11027a() {
        super.mo11027a();
        this.f14501W = new FrameLayout(getContext());
        this.f14501W.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f14501W.addView(((HalfScreenATView) this).f14263K);
        addView(this.f14501W);
    }

    @Override // com.anythink.core.common.inner.p136ui.HalfScreenATView, com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: b */
    public final void mo11074b() {
        ViewGroup customAdContainer;
        super.mo11074b();
        ViewGroup viewGroup = this.f14113A;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        try {
            if (this.f14142v != null && (customAdContainer = this.f14495Q.getCustomAdContainer()) != null) {
                handleFullScreenClick(customAdContainer);
                ViewParent parent = this.f14142v.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup2 = (ViewGroup) parent;
                    int iIndexOfChild = viewGroup2.indexOfChild(this.f14142v);
                    if (iIndexOfChild >= 0) {
                        viewGroup2.removeViewAt(iIndexOfChild);
                    }
                    ViewGroup.LayoutParams layoutParams = this.f14142v.getLayoutParams();
                    ViewGroup.LayoutParams layoutParams2 = customAdContainer.getLayoutParams();
                    if (layoutParams2 == null) {
                        layoutParams2 = new ViewGroup.LayoutParams(layoutParams.width, layoutParams.height);
                    } else {
                        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams2).gravity = 17;
                        } else if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                            ((RelativeLayout.LayoutParams) layoutParams2).addRule(13);
                        } else if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                            ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
                        }
                        layoutParams2.width = layoutParams.width;
                        layoutParams2.height = layoutParams.height;
                    }
                    customAdContainer.addView(this.f14142v, layoutParams2);
                    RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(layoutParams.width, layoutParams.height);
                    layoutParams3.addRule(13);
                    layoutParams3.leftMargin = C5202p.m14640a(getContext(), 26.0f);
                    layoutParams3.rightMargin = C5202p.m14640a(getContext(), 26.0f);
                    if (customAdContainer.getParent() instanceof ViewGroup) {
                        ((ViewGroup) customAdContainer.getParent()).removeView(customAdContainer);
                    }
                    viewGroup2.addView(customAdContainer, iIndexOfChild, layoutParams3);
                }
            }
        } catch (Throwable th) {
            Log.e("anythink", "addCustomAdContainer error", th);
        }
        View viewFindViewById = findViewById(C5202p.m14641a(getContext(), "myoffer_ad_lable", "id"));
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.HalfScreenATView, com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: j */
    public final void mo11082j() {
        View cTAButton;
        super.mo11082j();
        AbstractC4681w abstractC4681w = this.f14087g;
        String strM10516p = abstractC4681w != null ? abstractC4681w.m10516p() : "";
        if (this.f14143w == null || !TextUtils.isEmpty(strM10516p) || (cTAButton = this.f14143w.getCTAButton()) == null) {
            return;
        }
        cTAButton.setVisibility(8);
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    public void init() {
        BaseAd baseAd;
        mo11074b();
        this.f14135o = mo11073a(this.f14136p);
        this.f14495Q.setNativeEventListener(new InterfaceC4565o() { // from class: com.anythink.core.common.inner.ui.thirdparty.ThirdPartyHalfScreenATView.1
            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onAdDislikeButtonClick() {
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onAdVideoProgress(int i) {
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onDeeplinkCallback(boolean z) {
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onDownloadConfirmCallback(Context context, View view, ATNetworkConfirmInfo aTNetworkConfirmInfo) {
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onAdImpressed() {
                if (ThirdPartyHalfScreenATView.this.f14499U) {
                    return;
                }
                ThirdPartyHalfScreenATView.m11300b(ThirdPartyHalfScreenATView.this);
                if (((BaseScreenATView) ThirdPartyHalfScreenATView.this).f14117E != null) {
                    ((BaseScreenATView) ThirdPartyHalfScreenATView.this).f14117E.mo10899a(new C4705e());
                }
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onAdClicked(View view) {
                int iM11018a = C4727b.f14018a;
                if (ThirdPartyHalfScreenATView.this.f14498T != null) {
                    iM11018a = ThirdPartyHalfScreenATView.this.f14498T.m11018a();
                }
                ThirdPartyHalfScreenATView thirdPartyHalfScreenATView = ThirdPartyHalfScreenATView.this;
                thirdPartyHalfScreenATView.hasClick = true;
                int i = C4727b.f14024g;
                if (((BaseScreenATView) thirdPartyHalfScreenATView).f14146z != null) {
                    if (((BaseScreenATView) ThirdPartyHalfScreenATView.this).f14146z.isTouch()) {
                        i = C4727b.f14025h;
                    }
                    ((BaseScreenATView) ThirdPartyHalfScreenATView.this).f14146z.setVisibility(8);
                }
                if (((BaseScreenATView) ThirdPartyHalfScreenATView.this).f14117E != null) {
                    ((BaseScreenATView) ThirdPartyHalfScreenATView.this).f14117E.mo10902b(new C4705e().m10916a(i, iM11018a));
                }
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onAdVideoStart() {
                if (((BaseScreenATView) ThirdPartyHalfScreenATView.this).f14117E != null) {
                    ((BaseScreenATView) ThirdPartyHalfScreenATView.this).f14117E.mo10896a();
                }
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onAdVideoEnd() {
                if (ThirdPartyHalfScreenATView.this.f14500V) {
                    return;
                }
                ThirdPartyHalfScreenATView.m11313n(ThirdPartyHalfScreenATView.this);
                ThirdPartyHalfScreenATView.this.mo11088p();
                if (((BaseScreenATView) ThirdPartyHalfScreenATView.this).f14117E != null) {
                    ((BaseScreenATView) ThirdPartyHalfScreenATView.this).f14117E.mo10901b();
                }
                ThirdPartyHalfScreenATView.this.mo11078f();
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4565o
            /* JADX INFO: renamed from: a */
            public final void mo8145a(String str, String str2) {
                ThirdPartyHalfScreenATView.this.mo11078f();
                ThirdPartyHalfScreenATView.this.m11072a(C4691b.m10863a(str, str2));
            }
        });
        if (this.f14139s) {
            mo11078f();
        } else if (3 == this.f14128a) {
            if (m11293F() || ((baseAd = this.f14495Q) != null && TextUtils.equals(baseAd.getAdType(), "1") && this.f14496R != null)) {
                mo11077c();
            } else {
                mo11078f();
            }
            int i = this.f14134n;
            if (i <= 0) {
                m11075b(8);
                mo11088p();
            } else {
                m11076b(i);
                m11075b(0);
            }
            if (this.f14134n > 0) {
                if (this.f14502aa == null) {
                    this.f14502aa = new CountDownTimerC48004(this.f14134n).start();
                }
            } else {
                mo11088p();
            }
        }
        m11291D();
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: c */
    public final void mo11077c() {
        BaseAd baseAd;
        try {
            if (this.f14496R == null || (baseAd = this.f14495Q) == null) {
                return;
            }
            baseAd.getVideoDuration();
            View viewFindViewById = findViewById(C5202p.m14641a(getContext(), "myoffer_player_view_id", "id"));
            if (viewFindViewById != null) {
                this.f14142v.addView(this.f14496R, 1, viewFindViewById.getLayoutParams());
            }
            mo11086n();
            m11324y();
        } catch (Throwable unused) {
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: i */
    public final void mo11081i() {
        PanelView panelView = this.f14143w;
        if (panelView != null) {
            panelView.setVisibility(4);
            this.f14143w.init(this.f14087g, this.f14086f, this.f14129b, false, null);
            BaseAd baseAd = this.f14495Q;
            if (baseAd != null) {
                this.f14143w.setBaseAdIconView(baseAd.getAdIconView());
            }
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: k */
    public final void mo11083k() {
        MuteImageView muteImageView = this.f14114B;
        if (muteImageView == null) {
            return;
        }
        if (this.f14141u) {
            muteImageView.setMute(true);
        } else {
            muteImageView.setMute(false);
        }
        this.f14114B.setVisibility(4);
        this.f14114B.setOnClickListener(new View.OnClickListener() { // from class: com.anythink.core.common.inner.ui.thirdparty.ThirdPartyHalfScreenATView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (ThirdPartyHalfScreenATView.this.f14496R == null || ((BaseScreenATView) ThirdPartyHalfScreenATView.this).f14114B == null || ThirdPartyHalfScreenATView.this.f14495Q == null) {
                    return;
                }
                ((BaseScreenATView) ThirdPartyHalfScreenATView.this).f14141u = !((BaseScreenATView) r2).f14141u;
                ((BaseScreenATView) ThirdPartyHalfScreenATView.this).f14114B.setMute(((BaseScreenATView) ThirdPartyHalfScreenATView.this).f14141u);
                ThirdPartyHalfScreenATView.this.f14495Q.setVideoMute(((BaseScreenATView) ThirdPartyHalfScreenATView.this).f14141u);
            }
        });
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: n */
    public final void mo11086n() {
        super.mo11086n();
        C4682x c4682x = this.f14086f;
        if (c4682x == null) {
            return;
        }
        int i = c4682x.f13651j;
        MuteImageView muteImageView = this.f14114B;
        if (muteImageView == null || i == 8) {
            return;
        }
        muteImageView.setVisibility(8);
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: p */
    public final void mo11088p() {
        if (m11091s() != null && m11091s().getVisibility() != 0) {
            m11091s().setVisibility(0);
        }
        CountDownTimer countDownTimer = this.f14502aa;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f14502aa = null;
        }
        CloseShadeView closeShadeView = this.f14146z;
        if (closeShadeView != null) {
            if (this.f14138r >= this.ranDom && !this.hasClick) {
                closeShadeView.setVisibility(0);
            } else {
                closeShadeView.setVisibility(8);
            }
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.HalfScreenATView, com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: a */
    public final boolean mo11073a(int i) {
        if (i == 3 || i == 4) {
            return C4688a.m10857a(this.f14087g);
        }
        return i == 7;
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: f */
    public final void mo11078f() {
        if (m11293F()) {
            return;
        }
        AbstractC4681w abstractC4681w = this.f14087g;
        if (abstractC4681w != null && TextUtils.isEmpty(abstractC4681w.m10510n()) && this.f14496R == null) {
            return;
        }
        super.mo11078f();
    }

    @Override // com.anythink.core.common.inner.p136ui.HalfScreenATView, com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: q */
    public final void mo11089q() {
        if (m11292E()) {
            C5180ak.m14359a(this.f14496R);
            View viewFindViewById = findViewById(C5202p.m14641a(getContext(), "myoffer_player_view_id", "id"));
            if (viewFindViewById != null) {
                this.f14142v.addView(this.f14496R, 1, viewFindViewById.getLayoutParams());
            }
        } else {
            super.mo11089q();
        }
        m11291D();
        m11324y();
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: r */
    public final void mo11090r() {
        if (this.f14496R != null && !m11292E() && this.f14496R.getParent() != null) {
            ((ViewGroup) this.f14496R.getParent()).removeView(this.f14496R);
        }
        m11075b(8);
        MuteImageView muteImageView = this.f14114B;
        if (muteImageView != null) {
            muteImageView.setVisibility(8);
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.HalfScreenATView, com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: h */
    public final void mo11080h() {
        String strM10510n = this.f14087g.m10510n();
        if (TextUtils.isEmpty(strM10510n)) {
            return;
        }
        C4689b.m10858a();
        int[] iArrM14462a = C5193g.m14462a(C4689b.m10859a(strM10510n));
        if (iArrM14462a != null) {
            int i = iArrM14462a[0];
            this.f14121I = i;
            int i2 = iArrM14462a[1];
            this.f14122J = i2;
            this.f14119G = i;
            this.f14120H = i2;
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView, com.anythink.core.common.inner.p136ui.BaseATView
    public void destroy() {
        super.destroy();
        Timer timer = this.f14497S;
        if (timer != null) {
            timer.cancel();
            this.f14497S = null;
        }
        CountDownTimer countDownTimer = this.f14502aa;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f14502aa = null;
        }
        BaseAd baseAd = this.f14495Q;
        if (baseAd != null) {
            baseAd.setNativeEventListener(null);
            this.f14495Q.clear(this);
            this.f14495Q.destroy();
        }
        RelativeLayout relativeLayout = this.f14142v;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        PanelView panelView = this.f14143w;
        if (panelView != null) {
            panelView.removeAllViews();
        }
        BaseEndCardView baseEndCardView = this.f14144x;
        if (baseEndCardView != null) {
            baseEndCardView.mListener = null;
        }
        ViewGroup viewGroup = this.f14113A;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(null);
            this.f14113A.removeAllViews();
        }
        removeAllViews();
    }

    /* JADX INFO: renamed from: y */
    private void m11324y() {
        ArrayList arrayList = new ArrayList();
        if (this.f14138r >= this.ranDom) {
            arrayList.add(this.f14146z);
        } else {
            CloseShadeView closeShadeView = this.f14146z;
            if (closeShadeView != null) {
                closeShadeView.setVisibility(8);
            }
        }
        int iM10793q = this.f14086f.f13661t.m10793q();
        if (iM10793q == 0) {
            arrayList.addAll(this.f14143w.getClickViews());
            arrayList.add(this.f14143w);
            BaseEndCardView baseEndCardView = this.f14144x;
            if (baseEndCardView != null) {
                arrayList.add(baseEndCardView);
            }
        } else if (iM10793q == 1) {
            if (this.f14143w.getCTAButton() != null) {
                arrayList.add(this.f14143w.getCTAButton());
            }
            if (m11093u()) {
                C4807c.m11372a(this.f14495Q.getAdIconView());
            }
        } else if (iM10793q == 2) {
            arrayList.addAll(this.f14143w.getClickViews());
            arrayList.add(this.f14143w);
        }
        final C4471b c4471b = new C4471b();
        c4471b.m7454a(this.f14143w.getTitleView());
        c4471b.m7460d(this.f14143w.getDescView());
        c4471b.m7462e(this.f14143w.getCTAButton());
        c4471b.m7456b(this.f14143w.getIconView());
        C4806b.m11370a(this.f14142v, this.f14495Q, new C4806b.a() { // from class: com.anythink.core.common.inner.ui.thirdparty.ThirdPartyHalfScreenATView.3
            @Override // com.anythink.core.common.inner.p136ui.thirdparty.C4806b.a
            /* JADX INFO: renamed from: a */
            public final void mo11287a(View view, View view2, View view3) {
                c4471b.m7466g(view);
                c4471b.m7468h(view2);
                c4471b.m7464f(view3);
            }
        });
        this.f14495Q.registerListener(this.f14501W, arrayList, C4726a.m11011a(this.f14086f.f13651j, 0, 0), c4471b);
    }

    /* JADX INFO: renamed from: z */
    private void m11325z() {
        int i = this.f14134n;
        if (i <= 0) {
            m11075b(8);
            mo11088p();
        } else {
            m11076b(i);
            m11075b(0);
        }
        if (this.f14134n > 0) {
            if (this.f14502aa == null) {
                this.f14502aa = new CountDownTimerC48004(this.f14134n).start();
                return;
            }
            return;
        }
        mo11088p();
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.thirdparty.ThirdPartyHalfScreenATView$4 */
    public class CountDownTimerC48004 extends CountDownTimer {
        public CountDownTimerC48004(long j) {
            super(j, 500L);
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
            ThirdPartyHalfScreenATView.m11294a(ThirdPartyHalfScreenATView.this, j);
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            ThirdPartyHalfScreenATView.this.mo11088p();
            ThirdPartyHalfScreenATView.this.m11075b(8);
        }
    }

    /* JADX INFO: renamed from: A */
    private void m11288A() {
        Timer timer = this.f14497S;
        if (timer != null) {
            timer.cancel();
            this.f14497S = null;
        }
        CountDownTimer countDownTimer = this.f14502aa;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f14502aa = null;
        }
    }

    /* JADX INFO: renamed from: B */
    private boolean m11289B() {
        if (m11293F()) {
            return true;
        }
        BaseAd baseAd = this.f14495Q;
        return (baseAd == null || !TextUtils.equals(baseAd.getAdType(), "1") || this.f14496R == null) ? false : true;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.thirdparty.ThirdPartyHalfScreenATView$5 */
    public class RunnableC48015 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f14508a;

        public RunnableC48015(long j) {
            this.f14508a = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ThirdPartyHalfScreenATView.this.m11071a(this.f14508a);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m11302c(long j) {
        post(new RunnableC48015(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private void m11296a(InterfaceC4821a interfaceC4821a) {
        FrameLayout.LayoutParams layoutParams;
        if (interfaceC4821a instanceof View) {
            View view = (View) interfaceC4821a;
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams = new FrameLayout.LayoutParams(layoutParams2.width, layoutParams2.height);
            } else {
                layoutParams = new FrameLayout.LayoutParams(-2, -2);
            }
            layoutParams.gravity = 17;
            this.f14501W.addView(view, layoutParams);
        }
    }

    /* JADX INFO: renamed from: C */
    private void m11290C() {
        ViewGroup customAdContainer;
        if (this.f14142v == null || (customAdContainer = this.f14495Q.getCustomAdContainer()) == null) {
            return;
        }
        handleFullScreenClick(customAdContainer);
        ViewParent parent = this.f14142v.getParent();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            int iIndexOfChild = viewGroup.indexOfChild(this.f14142v);
            if (iIndexOfChild >= 0) {
                viewGroup.removeViewAt(iIndexOfChild);
            }
            ViewGroup.LayoutParams layoutParams = this.f14142v.getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = customAdContainer.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new ViewGroup.LayoutParams(layoutParams.width, layoutParams.height);
            } else {
                if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                    ((FrameLayout.LayoutParams) layoutParams2).gravity = 17;
                } else if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                    ((RelativeLayout.LayoutParams) layoutParams2).addRule(13);
                } else if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                    ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
                }
                layoutParams2.width = layoutParams.width;
                layoutParams2.height = layoutParams.height;
            }
            customAdContainer.addView(this.f14142v, layoutParams2);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(layoutParams.width, layoutParams.height);
            layoutParams3.addRule(13);
            layoutParams3.leftMargin = C5202p.m14640a(getContext(), 26.0f);
            layoutParams3.rightMargin = C5202p.m14640a(getContext(), 26.0f);
            if (customAdContainer.getParent() instanceof ViewGroup) {
                ((ViewGroup) customAdContainer.getParent()).removeView(customAdContainer);
            }
            viewGroup.addView(customAdContainer, iIndexOfChild, layoutParams3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        C4727b c4727b = this.f14498T;
        if (c4727b != null) {
            c4727b.m11019a(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: D */
    private void m11291D() {
        ArrayList arrayList = new ArrayList();
        View view = this.f14496R;
        if (view != null) {
            arrayList.add(view);
        }
        BaseEndCardView baseEndCardView = this.f14144x;
        if (baseEndCardView != null) {
            arrayList.add(baseEndCardView);
        }
        PanelView panelView = this.f14143w;
        if (panelView != null) {
            arrayList.add(panelView.getIconView());
        }
        this.f14498T = new C4727b.a().m11021a(arrayList).m11020a(this.f14143w.getTitleView()).m11023b(this.f14143w.getDescView()).m11024c(this.f14143w.getCTAButton()).m11022a();
    }

    /* JADX INFO: renamed from: E */
    private boolean m11292E() {
        AbstractC4681w abstractC4681w = this.f14087g;
        return (abstractC4681w == null || !TextUtils.isEmpty(abstractC4681w.m10510n()) || this.f14496R == null) ? false : true;
    }

    /* JADX INFO: renamed from: F */
    private boolean m11293F() {
        BaseAd baseAd = this.f14495Q;
        return baseAd != null && baseAd.isNativeExpress();
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    public void handleFullScreenClick(ViewGroup viewGroup) {
        if (m11293F() || !m11096x() || viewGroup == null || !m11095w()) {
            return;
        }
        C4807c.m11372a(viewGroup);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m11294a(ThirdPartyHalfScreenATView thirdPartyHalfScreenATView, long j) {
        thirdPartyHalfScreenATView.post(thirdPartyHalfScreenATView.new RunnableC48015(j));
    }
}
