package com.kwad.components.p890ad.p932l;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.core.webview.p1133a.C15228c;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.p1084c.p1085a.C14445a;

/* JADX INFO: renamed from: com.kwad.components.ad.l.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13220a {

    /* JADX INFO: renamed from: ND */
    private KsAdWebView f56188ND;

    /* JADX INFO: renamed from: NE */
    private boolean f56189NE;

    /* JADX INFO: renamed from: NF */
    private boolean f56190NF;

    /* JADX INFO: renamed from: NG */
    protected AdBaseFrameLayout f56191NG;

    /* JADX INFO: renamed from: NH */
    private a f56192NH;

    /* JADX INFO: renamed from: NL */
    private C15228c.a f56196NL;

    /* JADX INFO: renamed from: NM */
    private b f56197NM;

    /* JADX INFO: renamed from: fl */
    @Nullable
    private InterfaceC15249a f56198fl;

    /* JADX INFO: renamed from: fu */
    private FrameLayout f56199fu;

    /* JADX INFO: renamed from: gN */
    private AdBaseFrameLayout f56200gN;
    private Activity mActivity;
    private AdTemplate mAdTemplate;
    private ImageView mBackIcon;
    private long mLastDown;

    /* JADX INFO: renamed from: NC */
    private boolean f56187NC = true;

    /* JADX INFO: renamed from: jk */
    private Handler f56201jk = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: NI */
    private boolean f56193NI = false;

    /* JADX INFO: renamed from: NJ */
    private boolean f56194NJ = false;

    /* JADX INFO: renamed from: NK */
    private boolean f56195NK = false;

    /* JADX INFO: renamed from: com.kwad.components.ad.l.a$a */
    public interface a {
        /* JADX INFO: renamed from: T */
        void mo60587T(boolean z);
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.l.a$b */
    public interface b {
        /* JADX INFO: renamed from: jS */
        void mo60588jS();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m60562a(C13220a c13220a, boolean z) {
        c13220a.f56194NJ = true;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m60564b(C13220a c13220a, boolean z) {
        c13220a.f56187NC = true;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m60566c(C13220a c13220a, boolean z) {
        c13220a.f56193NI = true;
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ boolean m60569d(C13220a c13220a, boolean z) {
        c13220a.f56189NE = true;
        return true;
    }

    /* JADX INFO: renamed from: ai */
    public final C13220a m60584ai(boolean z) {
        this.f56190NF = true;
        return this;
    }

    /* JADX INFO: renamed from: bj */
    public final void m60586bj() {
        this.f56199fu.setVisibility(4);
        String strM60559O = m60559O(this.mAdTemplate);
        if (TextUtils.isEmpty(strM60559O)) {
            return;
        }
        this.f56188ND.loadUrl(strM60559O);
    }

    /* JADX INFO: renamed from: a */
    public final void m60581a(a aVar) {
        this.f56192NH = aVar;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: gE */
    private void m60573gE() {
        this.f56199fu.removeAllViews();
        this.f56199fu.setVisibility(4);
        this.f56191NG = (AdBaseFrameLayout) ((ViewGroup) C14445a.m66636a((ViewGroup) this.f56199fu, C14385R.layout.ksad_ad_landingpage_layout, true)).findViewById(C14385R.id.ksad_web_card_frame);
        KsAdWebView ksAdWebView = (KsAdWebView) this.f56199fu.findViewById(C14385R.id.ksad_web_card_webView);
        this.f56188ND = ksAdWebView;
        ksAdWebView.setBackgroundColor(-1);
        C15228c.a aVarM69485b = this.f56188ND.getClientConfig().m69488bR(false).m69492bV(true).m69491bU(false).m69487bQ(true).m69495fo(this.mAdTemplate).m69482a(m60578oq()).m69485b(m60577jG());
        this.f56196NL = aVarM69485b;
        this.f56188ND.setClientConfig(aVarM69485b);
        this.f56188ND.setDownloadListener(new DownloadListener() { // from class: com.kwad.components.ad.l.a.1
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                C13220a.m60562a(C13220a.this, true);
                if (C13220a.this.f56192NH != null) {
                    C13220a.this.f56192NH.mo60587T(C13220a.this.m60567cN());
                }
            }
        });
        ImageView imageView = (ImageView) this.f56191NG.findViewById(C14385R.id.ksad_end_close_btn);
        this.mBackIcon = imageView;
        imageView.setVisibility(8);
        this.mBackIcon.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.l.a.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (C13220a.this.f56197NM != null) {
                    C13220a.this.f56197NM.mo60588jS();
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m60580a(FrameLayout frameLayout, AdBaseFrameLayout adBaseFrameLayout, AdTemplate adTemplate) {
        this.f56199fu = frameLayout;
        this.f56200gN = adBaseFrameLayout;
        this.mAdTemplate = adTemplate;
        m60573gE();
        this.f56187NC = false;
    }

    /* JADX INFO: renamed from: jG */
    private KsAdWebView.InterfaceC15224e m60577jG() {
        return new KsAdWebView.InterfaceC15224e() { // from class: com.kwad.components.ad.l.a.3
            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15224e
            public final void onPageStart() {
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15224e
            public final void onReceivedHttpError(int i, String str, String str2) {
                C13220a.m60564b(C13220a.this, true);
                if (C13220a.this.f56192NH != null) {
                    C13220a.this.f56192NH.mo60587T(C13220a.this.m60567cN());
                }
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15224e
            public final void onPageFinished() {
                if (C13220a.this.f56192NH != null) {
                    C13220a.this.f56192NH.mo60587T(C13220a.this.m60567cN());
                }
            }
        };
    }

    /* JADX INFO: renamed from: oq */
    private KsAdWebView.InterfaceC15221b m60578oq() {
        return new KsAdWebView.InterfaceC15221b() { // from class: com.kwad.components.ad.l.a.4
            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15221b
            public final void onSuccess() {
                C13220a.m60566c(C13220a.this, true);
                if (C13220a.this.f56192NH != null) {
                    C13220a.this.f56192NH.mo60587T(C13220a.this.m60567cN());
                }
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15221b
            public final void onFailed() {
                C13220a.m60566c(C13220a.this, true);
                if (C13220a.this.f56192NH != null) {
                    C13220a.this.f56192NH.mo60587T(C13220a.this.m60567cN());
                }
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public final void m60582a(b bVar) {
        this.f56197NM = bVar;
    }

    public final void setActivity(Activity activity) {
        this.mActivity = activity;
    }

    /* JADX INFO: renamed from: O */
    private static String m60559O(AdTemplate adTemplate) {
        return C15132a.m68815aY(C15136e.m69168eO(adTemplate));
    }

    /* JADX INFO: renamed from: a */
    public final void m60583a(InterfaceC15249a interfaceC15249a) {
        this.f56198fl = interfaceC15249a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cN */
    public boolean m60567cN() {
        return this.f56195NK ? !this.f56187NC : (this.f56187NC || this.f56193NI || this.f56194NJ) ? false : true;
    }

    /* JADX INFO: renamed from: or */
    private boolean m60579or() {
        if (m60567cN()) {
            FrameLayout frameLayout = this.f56199fu;
            if (frameLayout == null) {
                return true;
            }
            frameLayout.setVisibility(0);
            return true;
        }
        FrameLayout frameLayout2 = this.f56199fu;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        return false;
    }

    /* JADX INFO: renamed from: bc */
    public final boolean m60585bc() {
        boolean zM60579or = m60579or();
        this.f56195NK = true;
        if (zM60579or && this.mActivity != null) {
            if (this.f56188ND.getClientConfig() != null) {
                this.f56188ND.getClientConfig().m69488bR(true);
                this.f56188ND.getClientConfig().m69491bU(true);
            }
            this.f56191NG.m69425a(new View.OnTouchListener() { // from class: com.kwad.components.ad.l.a.5
                @Override // android.view.View.OnTouchListener
                @SuppressLint({"ClickableViewAccessibility"})
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getX() > C13220a.this.mBackIcon.getX() && motionEvent.getX() - C13220a.this.mBackIcon.getX() < C13220a.this.mBackIcon.getWidth() && motionEvent.getY() > C13220a.this.mBackIcon.getY() && motionEvent.getY() - C13220a.this.mBackIcon.getY() < C13220a.this.mBackIcon.getHeight()) {
                        C14994c.m68247d("LandingPageWebCard", "onClick backIcon");
                        return false;
                    }
                    if (motionEvent.getAction() == 0) {
                        C13220a.this.mLastDown = SystemClock.elapsedRealtime();
                    } else if (motionEvent.getAction() == 1) {
                        long jElapsedRealtime = SystemClock.elapsedRealtime() - C13220a.this.mLastDown;
                        if (C13220a.this.mLastDown > 0 && jElapsedRealtime > 30 && jElapsedRealtime < 500) {
                            C14552c.m67123a(C13220a.this.mAdTemplate, 155, C13220a.this.f56200gN.getTouchCoords());
                            if (!C13220a.this.f56189NE) {
                                C13220a.m60569d(C13220a.this, true);
                                if (C13220a.this.f56198fl != null) {
                                    C15252a c15252a = new C15252a();
                                    c15252a.ara = 3;
                                    C13220a.this.f56198fl.mo59194a(c15252a);
                                }
                            }
                        }
                        C13220a.this.mLastDown = 0L;
                    }
                    return false;
                }
            });
            long jM68833aq = C15132a.m68833aq(C15136e.m69168eO(this.mAdTemplate));
            if (jM68833aq == 0 || !this.f56190NF) {
                this.mBackIcon.setVisibility(0);
            } else {
                this.f56201jk.postDelayed(new Runnable() { // from class: com.kwad.components.ad.l.a.6
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (C13220a.this.mActivity == null || C13220a.this.mActivity.isFinishing()) {
                            return;
                        }
                        C13220a.this.mBackIcon.setVisibility(0);
                        C13220a.this.mBackIcon.setAlpha(0.0f);
                        C13220a.this.mBackIcon.animate().alpha(1.0f).setDuration(500L).start();
                    }
                }, jM68833aq);
            }
            KsAdWebView ksAdWebView = this.f56188ND;
            if (ksAdWebView != null) {
                ksAdWebView.onActivityCreate();
            }
        }
        return zM60579or;
    }
}
