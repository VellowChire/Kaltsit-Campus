package com.anythink.core.common.inner.p136ui.thirdparty;

import android.content.Context;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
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
import com.anythink.core.common.inner.p136ui.MuteImageView;
import com.anythink.core.common.inner.p136ui.PanelView;
import com.anythink.core.common.inner.p136ui.thirdparty.C4806b;
import com.anythink.core.common.p117d.InterfaceC4565o;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p145l.InterfaceC4821a;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4839c;
import com.anythink.core.common.p145l.p156g.C4848d;
import com.anythink.core.common.p202v.C5180ak;
import com.anythink.core.common.p202v.C5193g;
import com.anythink.core.common.p202v.C5202p;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;

/* JADX INFO: loaded from: classes2.dex */
public class ThirdPartyFullScreenATView extends BaseScreenATView implements InterfaceC4839c {

    /* JADX INFO: renamed from: M */
    private static final String f14477M = "ThirdPartyFullScreenATView";

    /* JADX INFO: renamed from: K */
    View f14478K;

    /* JADX INFO: renamed from: L */
    Timer f14479L;

    /* JADX INFO: renamed from: N */
    private BaseAd f14480N;

    /* JADX INFO: renamed from: O */
    private CountDownTimer f14481O;

    /* JADX INFO: renamed from: P */
    private TextView f14482P;

    /* JADX INFO: renamed from: Q */
    private C4727b f14483Q;

    /* JADX INFO: renamed from: R */
    private boolean f14484R;

    /* JADX INFO: renamed from: S */
    private boolean f14485S;

    /* JADX INFO: renamed from: T */
    private FrameLayout f14486T;

    /* JADX INFO: renamed from: F */
    private void m11250F() {
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m11262b(ThirdPartyFullScreenATView thirdPartyFullScreenATView) {
        thirdPartyFullScreenATView.f14484R = true;
        return true;
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ boolean m11275n(ThirdPartyFullScreenATView thirdPartyFullScreenATView) {
        thirdPartyFullScreenATView.f14485S = true;
        return true;
    }

    public ThirdPartyFullScreenATView(Context context) {
        super(context);
        this.f14484R = false;
        this.f14485S = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ThirdPartyFullScreenATView(Context context, C4682x c4682x, AbstractC4681w abstractC4681w, String str, int i, int i2, BaseAd baseAd, InterfaceC4821a interfaceC4821a) {
        super(context, c4682x, abstractC4681w, str, i, i2);
        this.f14484R = false;
        this.f14485S = false;
        this.f14480N = baseAd;
        View adMediaView = baseAd.getAdMediaView(new Object[0]);
        this.f14478K = adMediaView;
        if (adMediaView != null && this.f14086f.f13651j == 28) {
            C4807c.m11372a(adMediaView);
        }
        if (interfaceC4821a instanceof View) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            this.f14486T.addView((View) interfaceC4821a, layoutParams);
        }
        if (m11252H()) {
            this.f14138r = -1;
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo11027a() {
        this.f14486T = new FrameLayout(getContext());
        this.f14486T.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f14486T.addView(LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "myoffer_thirdparty_full_screen", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, false));
        addView(this.f14486T);
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: b */
    public final void mo11074b() {
        super.mo11074b();
        this.f14482P = (TextView) findViewById(C5202p.m14641a(getContext(), "myoffer_tv_reward_tip", "id"));
        ViewGroup viewGroup = this.f14113A;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        if (this.f14482P != null) {
            BaseAd baseAd = this.f14480N;
            if ((baseAd instanceof C4848d) && ((C4848d) baseAd).m11540s()) {
                this.f14482P.setVisibility(0);
            }
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    public void init() {
        mo11074b();
        this.f14135o = mo11073a(this.f14136p);
        this.f14480N.setNativeEventListener(new InterfaceC4565o() { // from class: com.anythink.core.common.inner.ui.thirdparty.ThirdPartyFullScreenATView.1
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
                if (ThirdPartyFullScreenATView.this.f14484R) {
                    return;
                }
                ThirdPartyFullScreenATView.m11262b(ThirdPartyFullScreenATView.this);
                if (((BaseScreenATView) ThirdPartyFullScreenATView.this).f14117E != null) {
                    ((BaseScreenATView) ThirdPartyFullScreenATView.this).f14117E.mo10899a(new C4705e());
                }
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onAdClicked(View view) {
                int iM11018a = C4727b.f14018a;
                if (ThirdPartyFullScreenATView.this.f14483Q != null) {
                    iM11018a = ThirdPartyFullScreenATView.this.f14483Q.m11018a();
                }
                ThirdPartyFullScreenATView thirdPartyFullScreenATView = ThirdPartyFullScreenATView.this;
                thirdPartyFullScreenATView.hasClick = true;
                int i = C4727b.f14024g;
                if (((BaseScreenATView) thirdPartyFullScreenATView).f14146z != null) {
                    if (((BaseScreenATView) ThirdPartyFullScreenATView.this).f14146z.isTouch()) {
                        i = C4727b.f14025h;
                    }
                    ((BaseScreenATView) ThirdPartyFullScreenATView.this).f14146z.setVisibility(8);
                }
                if (((BaseScreenATView) ThirdPartyFullScreenATView.this).f14117E != null) {
                    ((BaseScreenATView) ThirdPartyFullScreenATView.this).f14117E.mo10902b(new C4705e().m10916a(i, iM11018a));
                }
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onAdVideoStart() {
                if (((BaseScreenATView) ThirdPartyFullScreenATView.this).f14117E != null) {
                    ((BaseScreenATView) ThirdPartyFullScreenATView.this).f14117E.mo10896a();
                }
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4564n
            public final void onAdVideoEnd() {
                if (ThirdPartyFullScreenATView.this.f14485S) {
                    return;
                }
                ThirdPartyFullScreenATView.m11275n(ThirdPartyFullScreenATView.this);
                ThirdPartyFullScreenATView.this.mo11088p();
                if (((BaseScreenATView) ThirdPartyFullScreenATView.this).f14117E != null) {
                    ((BaseScreenATView) ThirdPartyFullScreenATView.this).f14117E.mo10901b();
                }
                ThirdPartyFullScreenATView.this.mo11078f();
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4565o
            /* JADX INFO: renamed from: a */
            public final void mo8145a(String str, String str2) {
                ThirdPartyFullScreenATView.this.mo11078f();
                ThirdPartyFullScreenATView.this.m11072a(C4691b.m10863a(str, str2));
            }
        });
        if (this.f14139s) {
            mo11078f();
        } else {
            int i = this.f14128a;
            if (3 == i || 1 == i) {
                if (m11248D()) {
                    mo11077c();
                } else {
                    mo11078f();
                }
                int i2 = this.f14134n;
                if (i2 <= 0) {
                    m11075b(8);
                    mo11088p();
                } else {
                    m11076b(i2);
                    m11075b(0);
                }
                if (this.f14134n > 0) {
                    if (this.f14481O == null) {
                        this.f14481O = new CountDownTimerC47932(this.f14134n).start();
                    }
                } else {
                    mo11088p();
                }
            }
        }
        m11285y();
    }

    /* JADX INFO: renamed from: y */
    private void m11285y() {
        ArrayList arrayList = new ArrayList();
        View view = this.f14478K;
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
        this.f14483Q = new C4727b.a().m11021a(arrayList).m11020a(this.f14143w.getTitleView()).m11023b(this.f14143w.getDescView()).m11024c(this.f14143w.getCTAButton()).m11022a();
    }

    /* JADX INFO: renamed from: z */
    private void m11286z() {
        int i = this.f14134n;
        if (i <= 0) {
            m11075b(8);
            mo11088p();
        } else {
            m11076b(i);
            m11075b(0);
        }
        if (this.f14134n > 0) {
            if (this.f14481O == null) {
                this.f14481O = new CountDownTimerC47932(this.f14134n).start();
                return;
            }
            return;
        }
        mo11088p();
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.thirdparty.ThirdPartyFullScreenATView$2 */
    public class CountDownTimerC47932 extends CountDownTimer {
        public CountDownTimerC47932(long j) {
            super(j, 500L);
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
            ThirdPartyFullScreenATView.m11255a(ThirdPartyFullScreenATView.this, j);
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            ThirdPartyFullScreenATView.this.mo11088p();
            ThirdPartyFullScreenATView.this.m11075b(8);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.thirdparty.ThirdPartyFullScreenATView$3 */
    public class RunnableC47943 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f14489a;

        public RunnableC47943(long j) {
            this.f14489a = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ThirdPartyFullScreenATView.this.m11071a(this.f14489a);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m11264c(long j) {
        post(new RunnableC47943(j));
    }

    /* JADX INFO: renamed from: A */
    private void m11245A() {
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
            if (m11094v()) {
                m11258a(arrayList);
            }
        } else if (iM10793q == 1) {
            m11258a(arrayList);
            if (m11093u()) {
                C4807c.m11372a(this.f14480N.getAdIconView());
            }
        } else if (iM10793q == 2) {
            arrayList.addAll(this.f14143w.getClickViews());
            arrayList.add(this.f14143w);
            if (m11094v()) {
                m11258a(arrayList);
            }
        }
        final C4471b c4471b = new C4471b();
        c4471b.m7454a(this.f14143w.getTitleView());
        c4471b.m7460d(this.f14143w.getDescView());
        c4471b.m7462e(this.f14143w.getCTAButton());
        c4471b.m7456b(this.f14143w.getIconView());
        C4806b.m11370a(this.f14142v, this.f14480N, new C4806b.a() { // from class: com.anythink.core.common.inner.ui.thirdparty.ThirdPartyFullScreenATView.4
            @Override // com.anythink.core.common.inner.p136ui.thirdparty.C4806b.a
            /* JADX INFO: renamed from: a */
            public final void mo11287a(View view, View view2, View view3) {
                c4471b.m7466g(view);
                c4471b.m7468h(view2);
                c4471b.m7464f(view3);
            }
        });
        this.f14480N.registerListener(this.f14486T, arrayList, C4726a.m11011a(this.f14086f.f13651j, 0, 0), c4471b);
    }

    /* JADX INFO: renamed from: a */
    private void m11258a(List<View> list) {
        if (this.f14143w.getCTAButton() != null) {
            list.add(this.f14143w.getCTAButton());
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: c */
    public final void mo11077c() {
        View view = this.f14478K;
        if (view != null) {
            this.f14142v.addView(view, 0, new RelativeLayout.LayoutParams(-1, -1));
            mo11086n();
            m11245A();
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: i */
    public final void mo11081i() {
        PanelView panelView = this.f14143w;
        if (panelView != null) {
            panelView.setVisibility(4);
            this.f14143w.init(this.f14087g, this.f14086f, this.f14129b, false, null);
            BaseAd baseAd = this.f14480N;
            if (baseAd != null) {
                this.f14143w.setBaseAdIconView(baseAd.getAdIconView());
            }
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: j */
    public final void mo11082j() {
        View cTAButton;
        super.mo11082j();
        if (this.f14143w != null) {
            if (!C4688a.m10857a(this.f14087g)) {
                this.f14136p = 8;
            } else {
                this.f14136p = 0;
            }
            this.f14143w.setLayoutType(this.f14136p);
            AbstractC4681w abstractC4681w = this.f14087g;
            if ((TextUtils.isEmpty(abstractC4681w != null ? abstractC4681w.m10516p() : "") || (this.f14136p == 8 && this.f14086f.f13661t.m10793q() == 0)) && (cTAButton = this.f14143w.getCTAButton()) != null) {
                cTAButton.setVisibility(8);
            }
            this.f14143w.setVisibility(0);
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
        this.f14114B.setOnClickListener(new View.OnClickListener() { // from class: com.anythink.core.common.inner.ui.thirdparty.ThirdPartyFullScreenATView.5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThirdPartyFullScreenATView thirdPartyFullScreenATView = ThirdPartyFullScreenATView.this;
                if (thirdPartyFullScreenATView.f14478K == null || ((BaseScreenATView) thirdPartyFullScreenATView).f14114B == null || ThirdPartyFullScreenATView.this.f14480N == null) {
                    return;
                }
                ((BaseScreenATView) ThirdPartyFullScreenATView.this).f14141u = !((BaseScreenATView) r2).f14141u;
                ((BaseScreenATView) ThirdPartyFullScreenATView.this).f14114B.setMute(((BaseScreenATView) ThirdPartyFullScreenATView.this).f14141u);
                ThirdPartyFullScreenATView.this.f14480N.setVideoMute(((BaseScreenATView) ThirdPartyFullScreenATView.this).f14141u);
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
    /* JADX INFO: renamed from: a */
    public final boolean mo11073a(int i) {
        if (i == 0 || i == 1 || i == 2 || i == 5 || i == 6) {
            return C4688a.m10857a(this.f14087g);
        }
        return i == 8;
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: p */
    public final void mo11088p() {
        super.mo11088p();
        CountDownTimer countDownTimer = this.f14481O;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f14481O = null;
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

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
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

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: g */
    public final int mo11079g() {
        int i = this.f14136p;
        return i == 8 ? i : this.f14130c < this.f14131d ? this.f14119G >= this.f14120H ? 1 : 5 : this.f14119G < this.f14120H ? 2 : 6;
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: f */
    public final void mo11078f() {
        if (m11252H()) {
            return;
        }
        AbstractC4681w abstractC4681w = this.f14087g;
        if (abstractC4681w != null && TextUtils.isEmpty(abstractC4681w.m10510n()) && this.f14478K == null) {
            return;
        }
        super.mo11078f();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo11089q() {
        BaseEndCardView baseEndCardView;
        int iM14640a;
        if (this.f14142v != null && (baseEndCardView = this.f14144x) != null && baseEndCardView.getParent() == null) {
            if (!m11248D()) {
                if (m11251G()) {
                    m11254a(new RelativeLayout.LayoutParams(-1, -1));
                } else {
                    this.f14144x.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                    m11092t().setVisibility(0);
                    this.f14142v.addView(this.f14144x, 1);
                }
            } else {
                this.f14144x.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                if (mo11073a(this.f14136p)) {
                    int i = this.f14136p;
                    if (i == 1) {
                        this.f14142v.setBackgroundColor(-1);
                        int i2 = (int) (this.f14131d * 0.5f);
                        if (TextUtils.isEmpty(this.f14087g.m10507m())) {
                            iM14640a = this.f14131d - i2;
                        } else {
                            iM14640a = (this.f14131d - i2) + C5202p.m14640a(getContext(), 50.0f);
                        }
                        this.f14144x.setLayoutParams(new RelativeLayout.LayoutParams(-1, i2));
                        this.f14144x.setNeedArc(true);
                        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f14143w.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = this.f14130c;
                            layoutParams.height = iM14640a;
                            this.f14143w.setLayoutParams(layoutParams);
                            this.f14143w.removeAllViews();
                            this.f14143w.setLayoutType(this.f14136p);
                        }
                    } else if (i == 2) {
                        int iM14640a2 = C5202p.m14640a(getContext(), 300.0f);
                        this.f14144x.setLayoutParams(new RelativeLayout.LayoutParams(this.f14130c - iM14640a2, -1));
                        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f14143w.getLayoutParams();
                        if (layoutParams2 != null) {
                            layoutParams2.width = iM14640a2;
                            layoutParams2.height = -1;
                            this.f14143w.setLayoutParams(layoutParams2);
                            this.f14143w.removeAllViews();
                            this.f14143w.setLayoutType(this.f14136p);
                        }
                    } else if (i == 5) {
                        int i3 = this.f14131d;
                        int i4 = (int) (i3 * 0.5f);
                        this.f14144x.setLayoutParams(new RelativeLayout.LayoutParams(-1, i3 - i4));
                        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.f14143w.getLayoutParams();
                        if (layoutParams3 != null) {
                            layoutParams3.width = this.f14130c;
                            layoutParams3.height = i4;
                            this.f14143w.setLayoutParams(layoutParams3);
                            this.f14143w.removeAllViews();
                            this.f14143w.setLayoutType(this.f14136p);
                        }
                    } else if (i == 6) {
                    }
                }
                if (m11251G()) {
                    m11254a(this.f14144x.getLayoutParams());
                } else {
                    this.f14142v.addView(this.f14144x, 1);
                }
            }
            m11245A();
        }
        m11285y();
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: r */
    public final void mo11090r() {
        if (this.f14478K != null && !m11251G() && this.f14478K.getParent() != null) {
            ((ViewGroup) this.f14478K.getParent()).removeView(this.f14478K);
        }
        m11075b(8);
        MuteImageView muteImageView = this.f14114B;
        if (muteImageView != null) {
            muteImageView.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    /* JADX INFO: renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m11246B() {
        int iM14640a;
        this.f14144x.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        if (mo11073a(this.f14136p)) {
            int i = this.f14136p;
            if (i == 1) {
                this.f14142v.setBackgroundColor(-1);
                int i2 = (int) (this.f14131d * 0.5f);
                if (TextUtils.isEmpty(this.f14087g.m10507m())) {
                    iM14640a = this.f14131d - i2;
                } else {
                    iM14640a = (this.f14131d - i2) + C5202p.m14640a(getContext(), 50.0f);
                }
                this.f14144x.setLayoutParams(new RelativeLayout.LayoutParams(-1, i2));
                this.f14144x.setNeedArc(true);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f14143w.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = this.f14130c;
                    layoutParams.height = iM14640a;
                    this.f14143w.setLayoutParams(layoutParams);
                    this.f14143w.removeAllViews();
                    this.f14143w.setLayoutType(this.f14136p);
                }
            } else if (i == 2) {
                int iM14640a2 = C5202p.m14640a(getContext(), 300.0f);
                this.f14144x.setLayoutParams(new RelativeLayout.LayoutParams(this.f14130c - iM14640a2, -1));
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f14143w.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = iM14640a2;
                    layoutParams2.height = -1;
                    this.f14143w.setLayoutParams(layoutParams2);
                    this.f14143w.removeAllViews();
                    this.f14143w.setLayoutType(this.f14136p);
                }
            } else if (i == 5) {
                int i3 = this.f14131d;
                int i4 = (int) (i3 * 0.5f);
                this.f14144x.setLayoutParams(new RelativeLayout.LayoutParams(-1, i3 - i4));
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.f14143w.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.width = this.f14130c;
                    layoutParams3.height = i4;
                    this.f14143w.setLayoutParams(layoutParams3);
                    this.f14143w.removeAllViews();
                    this.f14143w.setLayoutType(this.f14136p);
                }
            } else if (i == 6) {
            }
        }
        if (m11251G()) {
            m11254a(this.f14144x.getLayoutParams());
        } else {
            this.f14142v.addView(this.f14144x, 1);
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: l */
    public final void mo11084l() {
        super.m11085m();
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView, com.anythink.core.common.inner.p136ui.BaseATView
    public void destroy() {
        super.destroy();
        Timer timer = this.f14479L;
        if (timer != null) {
            timer.cancel();
            this.f14479L = null;
        }
        CountDownTimer countDownTimer = this.f14481O;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f14481O = null;
        }
        BaseAd baseAd = this.f14480N;
        if (baseAd != null) {
            baseAd.setNativeEventListener(null);
            this.f14480N.clear(this);
            this.f14480N.destroy();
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

    /* JADX INFO: renamed from: C */
    private void m11247C() {
        Timer timer = this.f14479L;
        if (timer != null) {
            timer.cancel();
            this.f14479L = null;
        }
        CountDownTimer countDownTimer = this.f14481O;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.f14481O = null;
        }
    }

    /* JADX INFO: renamed from: D */
    private boolean m11248D() {
        if (m11252H()) {
            return true;
        }
        BaseAd baseAd = this.f14480N;
        return (baseAd == null || !TextUtils.equals(baseAd.getAdType(), "1") || this.f14478K == null) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        C4727b c4727b = this.f14483Q;
        if (c4727b != null) {
            c4727b.m11019a(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private void m11257a(InterfaceC4821a interfaceC4821a) {
        if (interfaceC4821a instanceof View) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            this.f14486T.addView((View) interfaceC4821a, layoutParams);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m11253a(View view) {
        if (view == null || this.f14086f.f13651j != 28) {
            return;
        }
        C4807c.m11372a(view);
    }

    /* JADX INFO: renamed from: E */
    private void m11249E() {
        this.f14144x.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        m11092t().setVisibility(0);
        this.f14142v.addView(this.f14144x, 1);
    }

    /* JADX INFO: renamed from: a */
    private void m11254a(ViewGroup.LayoutParams layoutParams) {
        View view = this.f14478K;
        if (view == null || this.f14142v == null) {
            return;
        }
        C5180ak.m14359a(view);
        this.f14142v.addView(this.f14478K, 1, layoutParams);
    }

    /* JADX INFO: renamed from: G */
    private boolean m11251G() {
        AbstractC4681w abstractC4681w = this.f14087g;
        return (abstractC4681w == null || !TextUtils.isEmpty(abstractC4681w.m10510n()) || this.f14478K == null) ? false : true;
    }

    /* JADX INFO: renamed from: H */
    private boolean m11252H() {
        BaseAd baseAd = this.f14480N;
        return baseAd != null && baseAd.isNativeExpress();
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    public void handleFullScreenClick(ViewGroup viewGroup) {
        if (m11252H() || !m11096x() || viewGroup == null || !m11095w()) {
            return;
        }
        C4807c.m11372a(viewGroup);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m11255a(ThirdPartyFullScreenATView thirdPartyFullScreenATView, long j) {
        thirdPartyFullScreenATView.post(thirdPartyFullScreenATView.new RunnableC47943(j));
    }
}
