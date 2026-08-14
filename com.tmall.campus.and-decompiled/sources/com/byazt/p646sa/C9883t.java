package com.byazt.p646sa;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.anythink.core.common.res.C5094d;
import com.byazt.bfq.InterfaceC7191a;
import com.byazt.bfq.InterfaceC7193i;
import com.byazt.bfq.InterfaceC7195t;
import com.byazt.bvr.C7297y;
import com.byazt.ckr.C7388vf;
import com.byazt.lrx.SSWebView;
import com.byazt.oqi.PlayableEndcardFrameLayout;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7115tn;
import com.byazt.p271az.C7116u;
import com.byazt.p273ba.RewardLpBottomView;
import com.byazt.p281bi.C7241i;
import com.byazt.p281bi.C7242t;
import com.byazt.p339dz.C7587a;
import com.byazt.p386gf.C7966vf;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p411hi.C8132vf;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8232w;
import com.byazt.p452iz.BaseLandingPageActivity;
import com.byazt.p468js.C8568fo;
import com.byazt.p468js.C8571mj;
import com.byazt.p468js.C8574w;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9420y;
import com.byazt.p592pr.C9514mj;
import com.byazt.p592pr.C9518y;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p741wh.AbstractEndCardFrameLayout;
import com.byazt.p759wz.C10635y;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11134ot;
import com.byazt.p817zn.C11136po;
import com.byazt.sto.C10008a;
import com.byazt.wac.C10401t;
import com.byazt.xyy.C10864dt;
import com.byazt.xyy.C10865t;
import com.byazt.ymt.InterfaceC10937vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.mobile.auth.gatewayauth.Constant;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.sa.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.f51877xf1b57e33, 15})
public class C9883t extends AbstractC9884vf implements InterfaceC9804fj.vf, C8574w.a {

    /* JADX INFO: renamed from: oi */
    public static final C9514mj.vf f44497oi = new C9514mj.vf() { // from class: com.byazt.sa.t.2
        @Override // com.byazt.p592pr.C9514mj.vf
        /* JADX INFO: renamed from: vf */
        public void mo45502vf(String str, String str2, Throwable th) {
            C8826qa.m41128t(str, str2, th);
        }
    };

    /* JADX INFO: renamed from: ab */
    public PlayableEndcardFrameLayout f44498ab;

    /* JADX INFO: renamed from: b */
    public String f44499b;

    /* JADX INFO: renamed from: bp */
    public C7587a.vf f44500bp;

    /* JADX INFO: renamed from: em */
    public final InterfaceC7195t f44501em;

    /* JADX INFO: renamed from: f */
    public final C8132vf f44502f;

    /* JADX INFO: renamed from: fj */
    public boolean f44503fj;

    /* JADX INFO: renamed from: gn */
    public final AtomicBoolean f44504gn;

    /* JADX INFO: renamed from: if */
    public DownloadListener f44505if;

    /* JADX INFO: renamed from: jr */
    public C10008a f44506jr;

    /* JADX INFO: renamed from: k */
    public final vf f44507k;

    /* JADX INFO: renamed from: m */
    public C7966vf f44508m;

    /* JADX INFO: renamed from: mg */
    public long f44509mg;

    /* JADX INFO: renamed from: mp */
    public RewardLpBottomView f44510mp;

    /* JADX INFO: renamed from: n */
    public FrameLayout f44511n;

    /* JADX INFO: renamed from: po */
    public C7587a.a f44512po;

    /* JADX INFO: renamed from: pw */
    public final AtomicBoolean f44513pw;

    /* JADX INFO: renamed from: r */
    public C10401t f44514r;

    /* JADX INFO: renamed from: s */
    public C8571mj f44515s;

    /* JADX INFO: renamed from: sh */
    public final InterfaceC7193i f44516sh;

    /* JADX INFO: renamed from: td */
    public final AtomicBoolean f44517td;

    /* JADX INFO: renamed from: ww */
    public final AtomicBoolean f44518ww;

    /* JADX INFO: renamed from: xj */
    public C9518y f44519xj;

    /* JADX INFO: renamed from: yq */
    public final InterfaceC7191a f44520yq;

    /* JADX INFO: renamed from: yz */
    public final HandlerC8813gn f44521yz;

    /* JADX INFO: renamed from: com.byazt.sa.t$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo47709vf(WebView webView, String str);

        /* JADX INFO: renamed from: vf */
        void mo47710vf(WebView webView, String str, Bitmap bitmap);
    }

    public C9883t(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k, String str, int i, int i2, boolean z, AbstractEndCardFrameLayout abstractEndCardFrameLayout) {
        super(tTBaseVideoActivity, c7088k, str, i, i2, z);
        this.f44513pw = new AtomicBoolean(false);
        this.f44518ww = new AtomicBoolean(false);
        this.f44517td = new AtomicBoolean(false);
        this.f44504gn = new AtomicBoolean(false);
        this.f44521yz = new HandlerC8813gn(Looper.getMainLooper(), this);
        this.f44509mg = 0L;
        this.f44507k = new vf() { // from class: com.byazt.sa.t.1
            @Override // com.byazt.p646sa.C9883t.vf
            /* JADX INFO: renamed from: vf */
            public void mo47709vf(WebView webView, String str2) {
                if (C9883t.this.f44555vf.m35871b() instanceof C7297y) {
                    return;
                }
                C9883t.this.f44521yz.removeMessages(101);
                if (C9883t.this.f44513pw.getAndSet(true)) {
                    return;
                }
                if (C11134ot.m54451t(C9883t.this.f44535a) || C9883t.this.f44503fj) {
                    if (!C9883t.this.m47718cp()) {
                        if (C9883t.this.f44500bp != null) {
                            C9883t.this.f44500bp.mo32517vf();
                            return;
                        }
                        return;
                    }
                    C9883t.this.mo47656vf(0);
                }
            }

            @Override // com.byazt.p646sa.C9883t.vf
            /* JADX INFO: renamed from: vf */
            public void mo47710vf(WebView webView, String str2, Bitmap bitmap) {
                if (C11134ot.m54451t(C9883t.this.f44535a)) {
                    if (C9883t.this.f44535a.m28326om() == 1 || C7115tn.m28855ju(C9883t.this.f44535a)) {
                        C9883t.this.m47676t(1);
                        C9883t.this.f44521yz.sendEmptyMessageDelayed(101, 10000L);
                    }
                    if (C9883t.this.f44518ww.getAndSet(true)) {
                        return;
                    }
                    C9883t.this.f44509mg = System.currentTimeMillis();
                    C9883t.this.f44512po.mo32520vf();
                }
            }
        };
        this.f44516sh = new InterfaceC7193i() { // from class: com.byazt.sa.t.3
            @Override // com.byazt.bfq.InterfaceC7193i
            /* JADX INFO: renamed from: vf */
            public void mo29484vf(int i3) {
                C9883t.this.f44557y.m44539g(true);
                if (C7115tn.m28855ju(C9883t.this.f44535a)) {
                    C9883t.this.f44512po.mo32518a();
                }
                C9883t.this.f44555vf.mo35925t(i3);
            }

            @Override // com.byazt.bfq.InterfaceC7193i
            /* JADX INFO: renamed from: vf */
            public void mo29483vf() {
                if (C7116u.m28905z(C9883t.this.f44535a)) {
                    C9883t.this.f44555vf.mo35880dt(3);
                }
            }

            @Override // com.byazt.bfq.InterfaceC7193i
            /* JADX INFO: renamed from: a */
            public void mo29482a() {
                if (!C7115tn.m28861vf(C9883t.this.f44535a) || C7115tn.m28855ju(C9883t.this.f44535a)) {
                    return;
                }
                C9883t.this.f44555vf.mo31124vf(1);
            }
        };
        this.f44520yq = new InterfaceC7191a() { // from class: com.byazt.sa.t.4
            @Override // com.byazt.bfq.InterfaceC7191a
            /* JADX INFO: renamed from: vf */
            public void mo29480vf(boolean z2, int i3, String str2) {
                if (z2) {
                    C9883t.this.f44552qa = true;
                }
            }
        };
        this.f44501em = new InterfaceC7195t() { // from class: com.byazt.sa.t.5
            @Override // com.byazt.bfq.InterfaceC7195t
            /* JADX INFO: renamed from: vf */
            public void mo29487vf() {
                C9883t.this.f44521yz.removeMessages(101);
            }
        };
        this.f44549mj = abstractEndCardFrameLayout.getPlayableWebView();
        this.f44511n = (FrameLayout) this.f44555vf.findViewById(2114387919);
        this.f44498ab = (PlayableEndcardFrameLayout) this.f44555vf.findViewById(2114387675);
        this.f44510mp = (RewardLpBottomView) this.f44555vf.findViewById(2114387824);
        this.f44502f = new C8132vf(this.f44553t, tTBaseVideoActivity, c7088k, C11134ot.m54451t(this.f44535a) ? 2 : 1, tTBaseVideoActivity.m35871b().mo30443fj(), abstractEndCardFrameLayout.getVideoArea());
        m47732vf();
    }

    /* JADX INFO: renamed from: vf */
    public void m47704vf(C7966vf c7966vf) {
        this.f44508m = c7966vf;
    }

    @Override // com.byazt.p646sa.AbstractC9884vf
    /* JADX INFO: renamed from: vf */
    public void mo47659vf(boolean z, Map<String, Object> map, View view) {
        if (C11136po.m54528p(this.f44535a) && this.f44511n != null) {
            m47683vf(map, view);
        } else {
            m47664a(z, map, view);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m47683vf(final Map<String, Object> map, final View view) {
        C8571mj c8571mj = new C8571mj(this.f44535a);
        this.f44515s = c8571mj;
        c8571mj.m39595vf(true);
        this.f44515s.m39596vf();
        this.f44511n.setVisibility(0);
        TTBaseVideoActivity tTBaseVideoActivity = this.f44555vf;
        FrameLayout frameLayout = this.f44511n;
        C8571mj c8571mj2 = this.f44515s;
        C7088k c7088k = this.f44535a;
        String str = this.f44553t;
        C10401t c10401t = new C10401t(tTBaseVideoActivity, frameLayout, c8571mj2, c7088k, str, C11136po.m54487dt(str), this.f44508m);
        this.f44514r = c10401t;
        c10401t.m50848vf();
        this.f44514r.m50849vf(new InterfaceC10937vf() { // from class: com.byazt.sa.t.6
            @Override // com.byazt.ymt.InterfaceC10937vf
            /* JADX INFO: renamed from: vf */
            public void mo40238vf(View view2) {
                C9883t.this.m47686xj();
            }

            @Override // com.byazt.ymt.InterfaceC10937vf
            /* JADX INFO: renamed from: vf */
            public void mo40237vf(int i) {
                C9883t.this.f44514r = null;
                C8811fo.m40998a().post(new Runnable() { // from class: com.byazt.sa.t.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C9883t.this.f44511n != null) {
                            C9883t.this.f44511n.setVisibility(8);
                        }
                        AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                        C9883t c9883t = C9883t.this;
                        c9883t.f44548lg = false;
                        c9883t.m47664a(c9883t.f44539dt, map, view);
                        C9883t c9883t2 = C9883t.this;
                        c9883t2.m47663a(c9883t2.f44505if, C9883t.this.f44506jr);
                        C9883t.this.f44505if = null;
                        C9883t.this.m47701td();
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: xj */
    public void m47686xj() {
        this.f44552qa = true;
        this.f44517td.set(true);
        this.f44521yz.sendMessage(m47661a(4));
        TTBaseVideoActivity tTBaseVideoActivity = this.f44555vf;
        if (tTBaseVideoActivity != null) {
            tTBaseVideoActivity.m35900ju(8);
        }
        C7587a.a aVar = this.f44512po;
        if (aVar != null) {
            aVar.mo32520vf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m47664a(boolean z, Map<String, Object> map, View view) {
        SSWebView sSWebView = this.f44549mj;
        if (sSWebView == null) {
            return;
        }
        C8574w c8574wM39636a = new C8574w(this.f44535a, sSWebView).m39636a(true);
        this.f44547l = c8574wM39636a;
        c8574wM39636a.m39652vf(this);
        this.f44547l.m39655vf(true);
        this.f44547l.m39653vf(z ? "reward_endcard" : "fullscreen_endcard");
        C9397gn c9397gn = new C9397gn(this.f44555vf);
        this.f44557y = c9397gn;
        c9397gn.m44518a(this.f44549mj).m44580vf(this.f44535a).m44519a(this.f44535a.mo28171dt()).m44528dt(this.f44535a.mo28488w_()).m44570t(z ? 7 : 5).m44585vf(this.f44551p).m44545i(C11136po.m54545tn(this.f44535a)).m44592vf(this.f44549mj).m44517a(C10635y.m51845vf(this.f44535a)).m44595vf(this.f44553t).m44596vf(map).m44583vf(this.f44540e).m44579vf(view).m44571t(this.f44555vf.mo35932vf()).m44582vf(this.f44516sh);
        if (!C11134ot.m54451t(this.f44535a)) {
            this.f44557y.m44628y(true);
        }
        this.f44557y.m44581vf(this.f44520yq);
        this.f44557y.m44584vf(this.f44501em);
        m47668fj();
        m47674po();
        m47700s();
    }

    /* JADX INFO: renamed from: fj */
    private void m47668fj() {
        RewardLpBottomView rewardLpBottomView;
        if (!C11134ot.m54450mj(this.f44535a)) {
            this.f44510mp = null;
            return;
        }
        if (C7115tn.m28849dt(this.f44535a)) {
            this.f44510mp = null;
            return;
        }
        if (!C7115tn.m28858mj(this.f44535a)) {
            this.f44510mp = null;
        } else {
            if (this.f44498ab == null || (rewardLpBottomView = this.f44510mp) == null) {
                return;
            }
            rewardLpBottomView.m29255vf(this.f44535a, this.f44553t);
            this.f44498ab.m44212vf(new PlayableEndcardFrameLayout.InterfaceC9351vf() { // from class: com.byazt.sa.t.7
                @Override // com.byazt.oqi.PlayableEndcardFrameLayout.InterfaceC9351vf
                /* JADX INFO: renamed from: vf */
                public void mo40242vf() {
                    if (C9883t.this.f44510mp != null) {
                        C9883t.this.f44510mp.m29253a();
                    }
                    TTBaseVideoActivity tTBaseVideoActivity = C9883t.this.f44555vf;
                    if (tTBaseVideoActivity != null) {
                        tTBaseVideoActivity.m35887fo(1);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: po */
    private void m47674po() {
        this.f44541fo = C11134ot.m54452vf(this.f44535a);
        float fM28183ej = this.f44535a.m28183ej();
        if (TextUtils.isEmpty(this.f44541fo)) {
            return;
        }
        String strTrim = this.f44541fo.trim();
        this.f44541fo = strTrim;
        Uri.Builder builderBuildUpon = Uri.parse(strTrim).buildUpon();
        if (this.f44554tn == 1) {
            builderBuildUpon.appendQueryParameter(Constant.PROTOCOL_WEB_VIEW_ORIENTATION, "portrait");
        }
        this.f44541fo = builderBuildUpon.appendQueryParameter("height", String.valueOf(this.f44550ot)).appendQueryParameter("width", String.valueOf(this.f44536c)).appendQueryParameter("aspect_ratio", String.valueOf(fM28183ej)).toString();
    }

    @Override // com.byazt.p646sa.AbstractC9884vf
    /* JADX INFO: renamed from: vf */
    public void mo47657vf(DownloadListener downloadListener, C10008a c10008a) {
        this.f44505if = downloadListener;
        this.f44506jr = c10008a;
        m47663a(downloadListener, c10008a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m47663a(DownloadListener downloadListener, C10008a c10008a) {
        if (this.f44549mj == null) {
            return;
        }
        this.f44506jr = null;
        C10864dt c10864dt = new C10864dt(this.f44555vf, this.f44557y, this.f44535a.mo28171dt(), this.f44547l) { // from class: com.byazt.sa.t.8

            /* JADX INFO: renamed from: g */
            public final long f44531g = System.currentTimeMillis();

            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                return super.shouldInterceptRequest(webView, str);
            }

            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            @TargetApi(21)
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                try {
                    String string = webResourceRequest.getUrl().toString();
                    C7088k c7088k = C9883t.this.f44535a;
                    if (c7088k == null) {
                        return super.shouldInterceptRequest(webView, string);
                    }
                    if (TextUtils.isEmpty(c7088k.mo28389t())) {
                        return super.shouldInterceptRequest(webView, string);
                    }
                    C9883t.this.f44544i++;
                    return super.shouldInterceptRequest(webView, string);
                } catch (Throwable th) {
                    C8826qa.m41128t("PlayableEndCard", "shouldInterceptRequest error1", th);
                    return super.shouldInterceptRequest(webView, webResourceRequest);
                }
            }

            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                C9883t.this.f44538cz.set(false);
                C9883t.this.f44545jq = this.f49439y;
                C9883t c9883t = C9883t.this;
                c9883t.f44546ju = i;
                c9883t.f44543h = str;
                if (c9883t.f44519xj != null) {
                    C9883t.this.f44519xj.m45606vf(i, str, str2);
                }
                super.onReceivedError(webView, i, str, str2);
            }

            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            @TargetApi(23)
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                if (webResourceRequest.isForMainFrame()) {
                    C9883t.this.f44538cz.set(false);
                    C9883t.this.f44545jq = this.f49439y;
                }
                C9883t.this.f44546ju = webResourceError.getErrorCode();
                C9883t.this.f44543h = String.valueOf(webResourceError.getDescription());
                super.onReceivedError(webView, webResourceRequest, webResourceError);
            }

            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            @TargetApi(21)
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (C9883t.this.f44519xj != null) {
                    try {
                        C9883t.this.f44519xj.m45610vf(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                    } catch (Throwable unused) {
                    }
                }
                if (C9883t.this.f44541fo.equals(String.valueOf(webResourceRequest.getUrl()))) {
                    if (webResourceRequest.isForMainFrame()) {
                        C9883t.this.f44538cz.set(false);
                        C9883t.this.f44545jq = this.f49439y;
                    }
                    if (webResourceResponse != null) {
                        C9883t.this.f44546ju = webResourceResponse.getStatusCode();
                        C9883t.this.f44543h = "onReceivedHttpError";
                    }
                }
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }

            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                if (C9883t.this.f44519xj != null && str != null && !str.contains(C5094d.f16966a)) {
                    C9883t.this.f44519xj.m45581mj(str);
                }
                super.onPageFinished(webView, str);
                C9883t.this.f44507k.mo47709vf(webView, str);
                if (C9883t.this.f44510mp != null) {
                    C9883t.this.f44510mp.m29254vf();
                }
                if (webView == null || !C7115tn.m28861vf(C9883t.this.f44535a)) {
                    return;
                }
                webView.evaluateJavascript(BaseLandingPageActivity.m38783vf(this.f44531g), null);
            }

            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                C9883t.this.f44517td.set(true);
                C9883t.this.f44507k.mo47710vf(webView, str, bitmap);
            }
        };
        this.f44558z = c10864dt;
        this.f44549mj.setWebViewClient(c10864dt);
        this.f44549mj.setWebChromeClient(new C10865t(this.f44557y, this.f44547l));
        m47736vf(this.f44549mj);
        this.f44549mj.setBackgroundColor(-16777216);
        this.f44549mj.setDisplayZoomControls(false);
        this.f44549mj.setDownloadListener(downloadListener);
        m47682vf(c10008a);
    }

    /* JADX INFO: renamed from: vf */
    private void m47682vf(C10008a c10008a) {
        RewardLpBottomView rewardLpBottomView;
        if (!C11134ot.m54450mj(this.f44535a) || (rewardLpBottomView = this.f44510mp) == null) {
            return;
        }
        rewardLpBottomView.setDownLoadClickListener(c10008a);
    }

    /* JADX INFO: renamed from: td */
    public void m47701td() {
        SSWebView sSWebView;
        if (this.f44548lg || (sSWebView = this.f44549mj) == null || sSWebView.getWebView() == null) {
            return;
        }
        this.f44549mj.loadUrl(this.f44541fo);
        this.f44548lg = true;
        C9518y c9518y = this.f44519xj;
        if (c9518y != null) {
            c9518y.m45612w(this.f44541fo);
        }
    }

    @Override // com.byazt.p646sa.AbstractC9884vf
    /* JADX INFO: renamed from: e */
    public String mo47652e() {
        return "playable";
    }

    @Override // com.byazt.p646sa.AbstractC9884vf
    /* JADX INFO: renamed from: ju */
    public void mo47694ju() {
        super.mo47694ju();
        C9518y c9518y = this.f44519xj;
        if (c9518y != null) {
            c9518y.m45551a(false);
        }
        C10401t c10401t = this.f44514r;
        if (c10401t != null) {
            c10401t.m50846a();
        }
    }

    @Override // com.byazt.p646sa.AbstractC9884vf
    /* JADX INFO: renamed from: l */
    public void mo47695l() {
        super.mo47695l();
        if (this.f44519xj != null && C11112ab.m54238dt(this.f44549mj)) {
            this.f44519xj.m45551a(true);
        }
        C10401t c10401t = this.f44514r;
        if (c10401t != null) {
            c10401t.m50847t();
        }
        C8571mj c8571mj = this.f44515s;
        if (c8571mj != null) {
            c8571mj.m39594t();
        }
    }

    @Override // com.byazt.p646sa.AbstractC9884vf
    /* JADX INFO: renamed from: h */
    public void mo47692h() {
        super.mo47692h();
        C8571mj c8571mj = this.f44515s;
        if (c8571mj != null) {
            c8571mj.m39597vf(0);
        }
    }

    @Override // com.byazt.p646sa.AbstractC9884vf
    /* JADX INFO: renamed from: lg */
    public void mo47653lg() {
        super.mo47653lg();
        C9518y c9518y = this.f44519xj;
        if (c9518y != null) {
            c9518y.m45590s();
        }
        C8574w c8574w = this.f44547l;
        if (c8574w != null) {
            c8574w.m39652vf((C8574w.a) null);
        }
        this.f44502f.m36581dt();
        C10401t c10401t = this.f44514r;
        if (c10401t != null) {
            c10401t.mo50814dt();
        }
        C8571mj c8571mj = this.f44515s;
        if (c8571mj != null) {
            c8571mj.m39593dt();
        }
        this.f44505if = null;
    }

    @Override // com.byazt.p646sa.AbstractC9884vf
    /* JADX INFO: renamed from: vf */
    public void mo47656vf(int i) {
        super.mo47656vf(i);
        m47667f();
    }

    @Override // com.byazt.p646sa.AbstractC9884vf
    /* JADX INFO: renamed from: pw */
    public void mo47698pw() {
        super.mo47698pw();
        this.f44502f.m36582t();
        C10401t c10401t = this.f44514r;
        if (c10401t != null) {
            c10401t.m50847t();
        }
    }

    @Override // com.byazt.p646sa.AbstractC9884vf
    /* JADX INFO: renamed from: dt */
    public void mo47690dt(boolean z) {
        super.mo47690dt(z);
        if (!z) {
            this.f44502f.m36580a();
        }
        C10401t c10401t = this.f44514r;
        if (c10401t != null) {
            c10401t.m50846a();
        }
    }

    /* JADX INFO: renamed from: yz */
    public void m47708yz() {
        m47738vf(true);
        C9518y c9518y = this.f44519xj;
        if (c9518y != null) {
            c9518y.m45551a(true);
        }
        m47729t(true);
        m47740vf(false, true);
        C10864dt c10864dt = this.f44558z;
        if (c10864dt != null) {
            c10864dt.m53029a(false);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m47693i(boolean z) {
        if (this.f44557y == null || this.f44555vf.isFinishing()) {
            return;
        }
        try {
            this.f44557y.m44559mj(z);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isReward", z);
            this.f44557y.mo41240a("isVerifyReward", jSONObject);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m47688a(int i, int i2) {
        if (this.f44557y == null || this.f44555vf.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("skip_remain_time", i);
            if (this.f44539dt) {
                jSONObject.put("reward_remain_time", i2);
            }
            this.f44557y.mo41240a("reward_button_status", jSONObject);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m47702vf(C7587a.a aVar) {
        this.f44512po = aVar;
    }

    /* JADX INFO: renamed from: mg */
    public long m47696mg() {
        return System.currentTimeMillis() - this.f44509mg;
    }

    /* JADX INFO: renamed from: gn */
    public boolean m47691gn() {
        C9397gn c9397gn = this.f44557y;
        if (c9397gn != null) {
            return c9397gn.m44632z();
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    public C9397gn m47697n() {
        return this.f44557y;
    }

    /* JADX INFO: renamed from: r */
    public boolean m47699r() {
        return !this.f44517td.get();
    }

    @Override // com.byazt.p646sa.AbstractC9884vf
    /* JADX INFO: renamed from: a */
    public void mo47689a(boolean z) {
        C9518y c9518y = this.f44519xj;
        if (c9518y != null) {
            c9518y.m45603vf(z);
        }
        this.f44502f.m36585vf(z);
    }

    @Override // com.byazt.p646sa.AbstractC9884vf
    /* JADX INFO: renamed from: w */
    public void mo47706w() {
        SSWebView sSWebView = this.f44549mj;
        if (sSWebView != null && sSWebView.getVisibility() == 0) {
            this.f44512po.mo32519t().m32555vf(true);
        }
        super.mo47706w();
        this.f44502f.m36583vf();
        C9518y c9518y = this.f44519xj;
        if (c9518y != null) {
            c9518y.m45551a(false);
        }
        m47740vf(true, false);
    }

    /* JADX INFO: renamed from: s */
    public void m47700s() {
        if (this.f44549mj == null || this.f44519xj != null) {
            return;
        }
        if (C9420y.m44864qa().m44877bp()) {
            C9514mj.m45499vf(f44497oi);
        }
        C7242t c7242t = new C7242t();
        C9882dt c9882dt = new C9882dt(this.f44516sh);
        C7241i c7241i = new C7241i(this.f44557y);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(InnoMain.INNO_KEY_CID, this.f44535a.mo28171dt());
            jSONObject.put("log_extra", this.f44535a.mo28488w_());
        } catch (Throwable unused) {
        }
        HashSet hashSet = new HashSet();
        hashSet.add("subscribe_app_ad");
        hashSet.add("adInfo");
        hashSet.add("webview_time_track");
        hashSet.add("download_app_ad");
        C9518y c9518yM45603vf = c7242t.m29915vf(C9390c.getContext(), this.f44549mj, c7241i, c9882dt, hashSet, C9518y.vf.LAND_PAGE).m45573i(this.f44541fo).m45560dt(C7388vf.m31155y()).m45601vf(C7388vf.m31152vf()).m45574i(jSONObject).m45602vf("sdkEdition", C7388vf.m31150t()).m45550a(C7388vf.m31154w()).m45591t(C7388vf.m31148i()).m45600vf(10L).m45549a(10L).m45592t(false).m45603vf(false);
        this.f44519xj = c9518yM45603vf;
        Set<String> setM45566fo = c9518yM45603vf.m45566fo();
        if (this.f44557y == null || setM45566fo == null || setM45566fo.size() <= 0) {
            return;
        }
        final WeakReference weakReference = new WeakReference(this.f44519xj);
        Iterator<String> it = setM45566fo.iterator();
        while (it.hasNext()) {
            this.f44557y.m44619w().m37276vf(it.next(), (AbstractC8219i<?, ?>) new AbstractC8219i<JSONObject, JSONObject>() { // from class: com.byazt.sa.t.9
                @Override // com.byazt.p429ia.AbstractC8219i
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public JSONObject mo34650vf(JSONObject jSONObject2, C8232w c8232w) throws Exception {
                    try {
                        C9518y c9518y = (C9518y) weakReference.get();
                        if (c9518y == null) {
                            return null;
                        }
                        return c9518y.m45563dt(mo37260vf(), jSONObject2);
                    } catch (Throwable unused2) {
                        return null;
                    }
                }
            });
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        int i = message.what;
        if (i == 101) {
            m47673mp();
            return;
        }
        if (i != 102) {
            return;
        }
        this.f44521yz.removeMessages(102);
        this.f44512po.mo32519t().m32555vf(true);
        this.f44555vf.m35870au();
        int i2 = message.arg1;
        if (i2 == 2) {
            m47665ab();
        } else if (i2 == 0 || i2 == 1) {
            m47708yz();
        }
    }

    /* JADX INFO: renamed from: ab */
    private void m47665ab() {
        C7587a.vf vfVar = this.f44500bp;
        if (vfVar != null) {
            vfVar.mo32517vf();
            m47676t(2);
        }
    }

    @Override // com.byazt.p468js.C8574w.a
    /* JADX INFO: renamed from: vf */
    public void mo39658vf(String str) {
        if (TextUtils.isEmpty(this.f44499b)) {
            this.f44499b = str;
        }
        if (TextUtils.equals(this.f44499b, str)) {
            return;
        }
        this.f44499b = str;
        this.f44555vf.m35887fo(1);
    }

    /* JADX INFO: renamed from: mp */
    private void m47673mp() {
        this.f44521yz.sendMessage(m47661a(3));
        m47665ab();
        this.f44555vf.mo35925t(0);
    }

    /* JADX INFO: renamed from: w */
    public void m47707w(boolean z) {
        if (this.f44557y == null || this.f44555vf.isFinishing()) {
            return;
        }
        this.f44503fj = z;
    }

    /* JADX INFO: renamed from: a */
    private Message m47661a(int i) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 102;
        messageObtain.arg1 = i;
        return messageObtain;
    }

    /* JADX INFO: renamed from: vf */
    public void m47703vf(C7587a.vf vfVar) {
        this.f44500bp = vfVar;
    }

    @Override // com.byazt.p646sa.AbstractC9884vf
    /* JADX INFO: renamed from: vf */
    public void mo47705vf(Map<String, Object> map) {
        C8568fo c8568fo = this.f44542g;
        if (c8568fo != null) {
            c8568fo.m39545fo();
        }
        if (map == null || !C11134ot.m54451t(this.f44535a)) {
            return;
        }
        map.put("duration", Long.valueOf(m47696mg()));
    }

    /* JADX INFO: renamed from: f */
    private void m47667f() {
        if (this.f44555vf.m35895if() == null) {
            return;
        }
        long jM32645qa = !this.f44555vf.m35895if().m32665vf() ? this.f44555vf.m35895if().m32645qa() : 0L;
        boolean zM32634ju = this.f44555vf.m35895if().m32634ju();
        if (!(this.f44555vf.m35871b() instanceof C7297y)) {
            C9518y c9518y = this.f44519xj;
            zM32634ju = c9518y != null && c9518y.m45583mj();
        }
        this.f44502f.m36584vf(jM32645qa, zM32634ju);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m47676t(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", i);
        } catch (Exception unused) {
        }
        C10944h.m53426vf().m53457t(jSONObject);
    }
}
