package com.kwad.components.core.playable;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.webview.C14013a;
import com.kwad.components.core.webview.jshandler.C14040ag;
import com.kwad.components.core.webview.jshandler.C14041ah;
import com.kwad.components.core.webview.jshandler.C14046am;
import com.kwad.components.core.webview.jshandler.C14052as;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.jshandler.C14070bj;
import com.kwad.components.core.webview.jshandler.C14079j;
import com.kwad.components.core.webview.jshandler.C14083n;
import com.kwad.components.core.webview.jshandler.C14084o;
import com.kwad.components.core.webview.jshandler.InterfaceC14085p;
import com.kwad.components.core.webview.tachikoma.p1043b.C14110f;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.utils.C15599by;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.components.core.playable.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13907a implements InterfaceC14085p {
    private final KsAdWebView aiB;
    private long aiC;
    private int aiD;
    private PlayableSource aiE = PlayableSource.UNKNOWN_TRYPLAY_ENTRY_SOURCE;
    private List<C14052as.b> aiF = new CopyOnWriteArrayList();
    private List<KsAdWebView.InterfaceC15224e> aiG = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: fh */
    @Nullable
    private C14013a f59378fh;

    /* JADX INFO: renamed from: fk */
    private C14059az f59379fk;

    @Nullable
    private AdTemplate mAdTemplate;
    private C13609d mApkDownloadHelper;
    private Context mContext;
    private AdBaseFrameLayout mRootContainer;

    @SuppressLint({"ClickableViewAccessibility"})
    public C13907a(KsAdWebView ksAdWebView) {
        this.aiB = ksAdWebView;
        ksAdWebView.setOnTouchListener(new View.OnTouchListener() { // from class: com.kwad.components.core.playable.a.1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0) {
                    return false;
                }
                C13907a.this.aiC = SystemClock.elapsedRealtime();
                C13907a.this.aiB.getClientConfig().m69488bR(true);
                return false;
            }
        });
        ksAdWebView.setClientConfig(ksAdWebView.getClientConfig().m69495fo(this.mAdTemplate).m69485b(m64503jG()));
        m64495a(ksAdWebView);
    }

    /* JADX INFO: renamed from: jG */
    private KsAdWebView.InterfaceC15224e m64503jG() {
        return new KsAdWebView.InterfaceC15224e() { // from class: com.kwad.components.core.playable.a.2
            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15224e
            public final void onReceivedHttpError(int i, String str, String str2) {
                Iterator it = C13907a.this.aiG.iterator();
                while (it.hasNext()) {
                    ((KsAdWebView.InterfaceC15224e) it.next()).onReceivedHttpError(i, str, str2);
                }
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15224e
            public final void onPageStart() {
                Iterator it = C13907a.this.aiG.iterator();
                while (it.hasNext()) {
                    ((KsAdWebView.InterfaceC15224e) it.next()).onPageStart();
                }
            }

            @Override // com.kwad.sdk.core.webview.KsAdWebView.InterfaceC15224e
            public final void onPageFinished() {
                Iterator it = C13907a.this.aiG.iterator();
                while (it.hasNext()) {
                    ((KsAdWebView.InterfaceC15224e) it.next()).onPageFinished();
                }
            }
        };
    }

    /* JADX INFO: renamed from: a */
    private static void m64495a(KsAdWebView ksAdWebView) {
        if (C14969e.m68184Kj()) {
            ksAdWebView.getSettings().setMediaPlaybackRequiresUserGesture(false);
        }
    }

    @SuppressLint({"AddJavascriptInterface"})
    /* JADX INFO: renamed from: a */
    public final void m64506a(AdTemplate adTemplate, AdBaseFrameLayout adBaseFrameLayout, C13609d c13609d) {
        if (this.aiB == null) {
            C14994c.m68256w("PlayableViewHelper", "registerJsBridge mPlayableView is null");
            return;
        }
        this.mContext = adBaseFrameLayout.getContext();
        this.mRootContainer = adBaseFrameLayout;
        this.mAdTemplate = adTemplate;
        this.mApkDownloadHelper = c13609d;
        this.aiD = -1;
        C15229b c15229b = new C15229b();
        c15229b.setAdTemplate(adTemplate);
        c15229b.mScreenOrientation = 0;
        AdBaseFrameLayout adBaseFrameLayout2 = this.mRootContainer;
        c15229b.bbV = adBaseFrameLayout2;
        c15229b.adW = adBaseFrameLayout2;
        c15229b.ade = this.aiB;
        m64500bl();
        C14013a c14013a = new C14013a(this.aiB);
        this.f59378fh = c14013a;
        m64496a(c15229b, c14013a, c13609d);
        this.aiB.addJavascriptInterface(this.f59378fh, "KwaiAd");
    }

    /* JADX INFO: renamed from: vx */
    public final void m64511vx() {
        C14013a c14013a = this.f59378fh;
        if (c14013a != null) {
            c14013a.destroy();
            this.f59378fh = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m64505a(@Nullable C14052as.b bVar) {
        this.aiF.add(bVar);
    }

    /* JADX INFO: renamed from: b */
    public final void m64508b(@Nullable C14052as.b bVar) {
        this.aiF.remove(bVar);
    }

    /* JADX INFO: renamed from: a */
    public final void m64507a(@Nullable KsAdWebView.InterfaceC15224e interfaceC15224e) {
        this.aiG.add(interfaceC15224e);
    }

    /* JADX INFO: renamed from: vy */
    public final void m64512vy() {
        KsAdWebView ksAdWebView;
        if (this.mAdTemplate == null || (ksAdWebView = this.aiB) == null) {
            return;
        }
        ksAdWebView.getClientConfig().m69488bR(false);
        String url = getUrl();
        if (!TextUtils.isEmpty(url)) {
            this.aiB.loadUrl(url);
        }
        C14552c.m67166cz(this.mAdTemplate);
    }

    public final long getLoadTime() {
        KsAdWebView ksAdWebView = this.aiB;
        if (ksAdWebView != null) {
            return ksAdWebView.getLoadTime();
        }
        return -1L;
    }

    private String getUrl() {
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate == null) {
            return "";
        }
        return C15132a.m68868bX(C15136e.m69168eO(adTemplate));
    }

    /* JADX INFO: renamed from: e */
    public final void m64509e(PlayableSource playableSource) {
        if (playableSource != null) {
            this.aiE = playableSource;
        }
        if (this.aiB == null) {
            return;
        }
        m64504uv();
        C14994c.m68247d("PlayableViewHelper", "showPlayable");
        C14059az c14059az = this.f59379fk;
        if (c14059az != null) {
            c14059az.m65092yx();
        }
        this.aiB.setVisibility(0);
        C14059az c14059az2 = this.f59379fk;
        if (c14059az2 != null) {
            c14059az2.m65093yy();
        }
    }

    /* JADX INFO: renamed from: iW */
    public final void m64510iW() {
        C14994c.m68247d("PlayableViewHelper", "showPlayable");
        if (this.aiB == null) {
            return;
        }
        C14059az c14059az = this.f59379fk;
        if (c14059az != null) {
            c14059az.m65094yz();
        }
        this.aiB.setVisibility(8);
        C14059az c14059az2 = this.f59379fk;
        if (c14059az2 != null) {
            c14059az2.m65089yA();
        }
        this.aiB.reload();
    }

    /* JADX INFO: renamed from: vz */
    public final boolean m64513vz() {
        return this.aiB != null && this.aiD == 1;
    }

    @Nullable
    private AdTemplate getAdTemplate() {
        return this.mAdTemplate;
    }

    /* JADX INFO: renamed from: a */
    private void m64496a(C15229b c15229b, C14013a c14013a, C13609d c13609d) {
        c14013a.m64923a(new C14070bj(c15229b, c13609d, new a(this)));
        c14013a.m64923a(new C14052as(new C14052as.b() { // from class: com.kwad.components.core.playable.a.3
            @Override // com.kwad.components.core.webview.jshandler.C14052as.b
            /* JADX INFO: renamed from: a */
            public final void mo59366a(C14052as.a aVar) {
                C13907a.this.aiD = aVar.status;
                if (aVar.status == 1 && C13907a.this.mAdTemplate != null) {
                    C14552c.m67165cy(C13907a.this.mAdTemplate);
                }
                Iterator it = C13907a.this.aiF.iterator();
                while (it.hasNext()) {
                    ((C14052as.b) it.next()).mo59366a(aVar);
                }
            }
        }, getUrl()));
        c14013a.m64923a(new C14046am(c15229b));
        c14013a.m64924b(new C14084o(c15229b));
        c14013a.m64924b(new C14083n(c15229b));
        this.f59379fk = new C14059az();
        c14013a.m64923a(new C14041ah());
        c14013a.m64923a(new C14040ag(c15229b));
        c14013a.m64923a(new C14110f());
        c14013a.m64923a(this.f59379fk);
        c14013a.m64923a(new C14079j(this));
    }

    /* JADX INFO: renamed from: bl */
    private void m64500bl() {
        C14013a c14013a = this.f59378fh;
        if (c14013a != null) {
            c14013a.destroy();
            this.f59378fh = null;
        }
    }

    @Override // com.kwad.components.core.webview.jshandler.InterfaceC14085p
    /* JADX INFO: renamed from: a */
    public final void mo60733a(C14079j c14079j, String str) {
        AdTemplate adTemplate;
        if ("playableSrc".equals(str)) {
            c14079j.m65125f(this.aiE);
        }
        if (!"getAdType".equals(str) || (adTemplate = this.mAdTemplate) == null) {
            return;
        }
        c14079j.m65123cc(adTemplate.adStyle);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.playable.a$a */
    public static class a implements C14070bj.b {
        private final WeakReference<C13907a> aiI;

        public a(C13907a c13907a) {
            this.aiI = new WeakReference<>(c13907a);
        }

        @Override // com.kwad.components.core.webview.jshandler.C14070bj.b
        /* JADX INFO: renamed from: ao */
        public final void mo61805ao(int i) {
            C13907a c13907a = this.aiI.get();
            if (c13907a != null) {
                c13907a.m64499bP(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bP */
    public void m64499bP(int i) {
        if (getAdTemplate() == null) {
            return;
        }
        long jM68185Kk = C14969e.m68185Kk();
        if (jM68185Kk <= 0 || SystemClock.elapsedRealtime() - this.aiC <= jM68185Kk) {
            C13606a.m63178a(new C13606a.a(this.mContext).m63206aJ(this.mAdTemplate).m63229b(this.mApkDownloadHelper).m63221as(false).m63209aM(i).m63230d(this.mRootContainer.getTouchCoords()).m63223au(true));
        }
    }

    /* JADX INFO: renamed from: uv */
    private void m64504uv() {
        if (C15132a.m68864bT(C15136e.m69168eO(this.mAdTemplate)) > 0) {
            C15599by.runOnUiThreadDelay(new Runnable() { // from class: com.kwad.components.core.playable.a.4
                @Override // java.lang.Runnable
                @SuppressLint({"SetTextI18n"})
                public final void run() {
                    C13907a.this.aiB.getClientConfig().m69488bR(true);
                }
            }, C15132a.m68864bT(C15136e.m69168eO(this.mAdTemplate)));
        }
        if (C15132a.m68864bT(C15136e.m69168eO(this.mAdTemplate)) == 0) {
            this.aiB.getClientConfig().m69488bR(true);
        }
    }
}
