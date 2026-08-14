package com.byazt.p606qi;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.webkit.DownloadListener;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.res.C5094d;
import com.byazt.bfq.InterfaceC7191a;
import com.byazt.bfq.InterfaceC7194mj;
import com.byazt.bfq.InterfaceC7196vf;
import com.byazt.bvr.C7297y;
import com.byazt.eoy.InterfaceC7667t;
import com.byazt.lrx.SSWebView;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p292bz.InterfaceC7306a;
import com.byazt.p292bz.InterfaceC7307vf;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p405hc.InterfaceC8110vf;
import com.byazt.p435ih.C8325vf;
import com.byazt.p468js.C8568fo;
import com.byazt.p468js.C8574w;
import com.byazt.p476kc.C8586vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p542nh.InterfaceC9139dt;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9419xj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p753wt.C10552vf;
import com.byazt.p759wz.C10635y;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11113c;
import com.byazt.p817zn.C11136po;
import com.byazt.xyy.C10863a;
import com.byazt.xyy.C10864dt;
import com.byazt.xyy.C10865t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.android.weex_framework.event.MUSEvent;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qi.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC7306a
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_RENDER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C9592g implements InterfaceC7667t {

    /* JADX INFO: renamed from: c */
    @InterfaceC7307vf(m30656vf = "is_reward")
    public boolean f43044c;

    /* JADX INFO: renamed from: cp */
    @InterfaceC7307vf(m30656vf = C4813k.f14658aM)
    public View f43045cp;

    /* JADX INFO: renamed from: cz */
    @InterfaceC7307vf(m30656vf = "web_view")
    public WeakReference<SSWebView> f43046cz;

    /* JADX INFO: renamed from: dt */
    public C9397gn f43047dt;

    /* JADX INFO: renamed from: e */
    @InterfaceC7307vf(m30656vf = "show_type")
    public int f43048e;

    /* JADX INFO: renamed from: fj */
    public String f43050fj;

    /* JADX INFO: renamed from: i */
    public C8568fo f43055i;

    /* JADX INFO: renamed from: jq */
    @InterfaceC7307vf(m30656vf = "material_meta")
    public C7088k f43056jq;

    /* JADX INFO: renamed from: mg */
    @InterfaceC7307vf(m30656vf = "action_type")
    public int f43060mg;

    /* JADX INFO: renamed from: mj */
    public C10864dt f43061mj;

    /* JADX INFO: renamed from: n */
    public double f43063n;

    /* JADX INFO: renamed from: ot */
    @InterfaceC7307vf(m30656vf = "extra_map")
    public Map<String, Object> f43064ot;

    /* JADX INFO: renamed from: p */
    @InterfaceC7307vf(m30656vf = "download_listener")
    public DownloadListener f43065p;

    /* JADX INFO: renamed from: po */
    public boolean f43066po;

    /* JADX INFO: renamed from: pw */
    @InterfaceC7307vf(m30656vf = "end_card_param")
    public C8586vf f43067pw;

    /* JADX INFO: renamed from: r */
    public double f43069r;

    /* JADX INFO: renamed from: s */
    public double f43070s;

    /* JADX INFO: renamed from: td */
    @InterfaceC7307vf(m30656vf = "end_card_width")
    public int f43072td;

    /* JADX INFO: renamed from: tn */
    @InterfaceC7307vf(m30656vf = "event_tag")
    public String f43073tn;

    /* JADX INFO: renamed from: vf */
    @InterfaceC7307vf(m30656vf = "activity")
    public TTBaseVideoActivity f43074vf;

    /* JADX INFO: renamed from: w */
    public String f43075w;

    /* JADX INFO: renamed from: ww */
    @InterfaceC7307vf(m30656vf = Constant.PROTOCOL_WEB_VIEW_ORIENTATION)
    public int f43076ww;

    /* JADX INFO: renamed from: xj */
    public double f43077xj;

    /* JADX INFO: renamed from: y */
    public C8574w f43078y;

    /* JADX INFO: renamed from: yz */
    @InterfaceC7307vf(m30656vf = "end_card_height")
    public int f43079yz;

    /* JADX INFO: renamed from: gn */
    public final Map<String, Bitmap> f43053gn = new HashMap();

    /* JADX INFO: renamed from: a */
    public int f43042a = 0;

    /* JADX INFO: renamed from: t */
    public int f43071t = 0;

    /* JADX INFO: renamed from: g */
    public int f43052g = 0;

    /* JADX INFO: renamed from: fo */
    public String f43051fo = "";

    /* JADX INFO: renamed from: z */
    public boolean f43080z = false;

    /* JADX INFO: renamed from: l */
    public boolean f43058l = false;

    /* JADX INFO: renamed from: ju */
    public final AtomicBoolean f43057ju = new AtomicBoolean(true);

    /* JADX INFO: renamed from: ab */
    public Handler f43043ab = new Handler(Looper.myLooper()) { // from class: com.byazt.qi.g.1
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            switch (message.what) {
                case 1:
                    C9592g.this.m46004ju();
                    break;
                case 2:
                    C9592g.this.m46002i();
                    break;
                case 3:
                    C9592g.this.m46007mj();
                    break;
                case 4:
                    C9592g.this.m46018y();
                    break;
                case 5:
                    C9592g.this.m46000g();
                    break;
                case 6:
                    C9592g.this.m45999fo();
                    break;
                case 7:
                    C9592g.this.m46019z();
                    break;
                case 8:
                    C9592g.this.m46005l();
                    break;
                case 9:
                    C9592g.this.m46001h();
                    break;
                case 10:
                    C9592g.this.m46006lg();
                    break;
                case 11:
                    C9592g.this.m46008qa();
                    break;
                case 12:
                    C9592g.this.m45997cz();
                    break;
                case 13:
                    C9592g.this.m46003jq();
                    break;
                case 14:
                    C9592g.this.m46010tn();
                    break;
            }
        }
    };

    /* JADX INFO: renamed from: h */
    public AtomicBoolean f43054h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: lg */
    public InterfaceC7196vf f43059lg = new InterfaceC7196vf() { // from class: com.byazt.qi.g.6
        @Override // com.byazt.bfq.InterfaceC7196vf
        /* JADX INFO: renamed from: vf */
        public int mo29489vf() {
            SSWebView sSWebView = C9592g.this.f43046cz != null ? (SSWebView) C9592g.this.f43046cz.get() : null;
            int measuredHeight = sSWebView != null ? sSWebView.getMeasuredHeight() : -1;
            return measuredHeight <= 0 ? C11112ab.m54244i((Context) C9592g.this.f43074vf) : measuredHeight;
        }

        @Override // com.byazt.bfq.InterfaceC7196vf
        /* JADX INFO: renamed from: a */
        public int mo29488a() {
            SSWebView sSWebView = C9592g.this.f43046cz != null ? (SSWebView) C9592g.this.f43046cz.get() : null;
            int measuredWidth = sSWebView != null ? sSWebView.getMeasuredWidth() : -1;
            return measuredWidth <= 0 ? C11112ab.m54234dt((Context) C9592g.this.f43074vf) : measuredWidth;
        }
    };

    /* JADX INFO: renamed from: qa */
    public InterfaceC7194mj f43068qa = new InterfaceC7194mj() { // from class: com.byazt.qi.g.7
        @Override // com.byazt.bfq.InterfaceC7194mj
        /* JADX INFO: renamed from: vf */
        public void mo29486vf() {
            SSWebView sSWebView = C9592g.this.f43046cz != null ? (SSWebView) C9592g.this.f43046cz.get() : null;
            if (sSWebView == null) {
                return;
            }
            sSWebView.onPause();
        }

        @Override // com.byazt.bfq.InterfaceC7194mj
        /* JADX INFO: renamed from: a */
        public void mo29485a() {
            SSWebView sSWebView = C9592g.this.f43046cz != null ? (SSWebView) C9592g.this.f43046cz.get() : null;
            if (sSWebView == null) {
                return;
            }
            sSWebView.pauseTimers();
        }
    };

    /* JADX INFO: renamed from: mp */
    public final InterfaceC7191a f43062mp = new InterfaceC7191a() { // from class: com.byazt.qi.g.8
        @Override // com.byazt.bfq.InterfaceC7191a
        /* JADX INFO: renamed from: vf */
        public void mo29480vf(boolean z, int i, String str) {
            if (z) {
                C9592g c9592g = C9592g.this;
                c9592g.f43058l = true;
                if (c9592g.f43066po) {
                    C9592g c9592g2 = C9592g.this;
                    c9592g2.m46012vf(c9592g2.f43063n, C9592g.this.f43069r, C9592g.this.f43070s, C9592g.this.f43077xj, C9592g.this.f43050fj);
                    C9592g.this.f43066po = false;
                }
            }
            if (C7104ox.m28728z(C9592g.this.f43056jq)) {
                C9592g.this.m46015vf(z, i, str);
            }
        }
    };

    /* JADX INFO: renamed from: f */
    public final InterfaceC8110vf f43049f = new InterfaceC8110vf() { // from class: com.byazt.qi.g.9
        @Override // com.byazt.p405hc.InterfaceC8110vf
        /* JADX INFO: renamed from: vf */
        public void mo36470vf() {
            C9592g.this.f43074vf.mo35956y(1);
        }
    };

    @Override // com.byazt.eoy.InterfaceC7667t
    /* JADX INFO: renamed from: vf */
    public boolean mo33290vf(Map<String, Object> map, Map<String, Object> map2, C10552vf c10552vf) {
        if (this.f43060mg != 0) {
            m46017w();
            return true;
        }
        m46011vf();
        m45995a();
        m46009t();
        m45978c();
        return true;
    }

    /* JADX INFO: renamed from: c */
    private void m45978c() {
        C8586vf c8586vf = this.f43067pw;
        if (c8586vf == null) {
            return;
        }
        c8586vf.m39738vf(new C8586vf() { // from class: com.byazt.qi.g.10
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m46015vf(boolean z, int i, String str) {
        C8568fo c8568fo = this.f43055i;
        if (c8568fo == null) {
            return;
        }
        if (z) {
            c8568fo.mo39537a();
        } else {
            c8568fo.mo39560vf(i, str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m46011vf() {
        final SSWebView sSWebView;
        WeakReference<SSWebView> weakReference = this.f43046cz;
        if (weakReference == null || (sSWebView = weakReference.get()) == null) {
            return;
        }
        sSWebView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.byazt.qi.g.11
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                SSWebView sSWebView2 = sSWebView;
                if (sSWebView2 == null || sSWebView2.getViewTreeObserver() == null) {
                    return;
                }
                sSWebView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int measuredWidth = sSWebView.getMeasuredWidth();
                int measuredHeight = sSWebView.getMeasuredHeight();
                if (sSWebView.getVisibility() == 0) {
                    C9592g.this.m45990vf(measuredWidth, measuredHeight);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m45990vf(int i, int i2) {
        if (this.f43047dt == null || this.f43074vf.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", i);
            jSONObject.put("height", i2);
            this.f43047dt.mo41240a(MUSEvent.ON_RESIZE, jSONObject);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m45995a() {
        SSWebView sSWebView;
        WeakReference<SSWebView> weakReference = this.f43046cz;
        if (weakReference == null || (sSWebView = weakReference.get()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C8568fo c8568fo = new C8568fo(this.f43073tn, this.f43056jq, jSONObject, null);
        this.f43055i = c8568fo;
        c8568fo.m39564vf(jSONObject, "webview_source", (Object) 2);
        C8574w c8574wM39636a = new C8574w(this.f43056jq, sSWebView).m39636a(true);
        this.f43078y = c8574wM39636a;
        c8574wM39636a.m39655vf(true);
        m45984ot();
        this.f43078y.m39653vf(m45998dt() ? "landingpage_endcard" : this.f43044c ? "reward_endcard" : "fullscreen_endcard");
        C9397gn c9397gn = new C9397gn(this.f43074vf) { // from class: com.byazt.qi.g.12
        };
        this.f43047dt = c9397gn;
        c9397gn.m44518a(sSWebView).m44580vf(this.f43056jq).m44519a(this.f43056jq.mo28171dt()).m44528dt(this.f43056jq.mo28488w_()).m44570t(this.f43044c ? 7 : 5).m44585vf(this.f43059lg).m44545i(C11136po.m54545tn(this.f43056jq)).m44592vf(sSWebView).m44517a(C10635y.m51845vf(this.f43056jq)).m44586vf(this.f43055i).m44595vf(this.f43073tn).m44596vf(this.f43064ot).m44583vf(this.f43068qa).m44579vf(this.f43045cp).m44589vf(this.f43049f);
        this.f43047dt.m44581vf(this.f43062mp);
    }

    /* JADX INFO: renamed from: ot */
    private void m45984ot() {
        this.f43075w = C7104ox.m28713g(this.f43056jq);
        float fM28183ej = this.f43056jq.m28183ej();
        if (TextUtils.isEmpty(this.f43075w)) {
            return;
        }
        if (this.f43076ww == 1) {
            if (this.f43075w.contains("?")) {
                this.f43075w += "&orientation=portrait";
            } else {
                this.f43075w += "?orientation=portrait";
            }
        }
        if (this.f43075w.contains("?")) {
            this.f43075w += "&height=" + this.f43079yz + "&width=" + this.f43072td + "&aspect_ratio=" + fM28183ej;
        } else {
            this.f43075w += "?height=" + this.f43079yz + "&width=" + this.f43072td + "&aspect_ratio=" + fM28183ej;
        }
        this.f43075w = C8325vf.m38210vf(this.f43075w);
    }

    /* JADX INFO: renamed from: t */
    public void m46009t() {
        SSWebView sSWebView;
        WeakReference<SSWebView> weakReference = this.f43046cz;
        if (weakReference == null || (sSWebView = weakReference.get()) == null) {
            return;
        }
        C10864dt c10864dt = new C10864dt(this.f43074vf, this.f43047dt, this.f43056jq.mo28171dt(), this.f43078y) { // from class: com.byazt.qi.g.13
            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                WebResourceResponse webResourceResponseM45988vf = C9592g.this.m45988vf(str);
                return webResourceResponseM45988vf != null ? webResourceResponseM45988vf : super.shouldInterceptRequest(webView, str);
            }

            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                try {
                    String string = webResourceRequest.getUrl().toString();
                    if (C9592g.this.f43056jq != null) {
                        WebResourceResponse webResourceResponseM45988vf = C9592g.this.m45988vf(string);
                        if (webResourceResponseM45988vf != null) {
                            return webResourceResponseM45988vf;
                        }
                        if (TextUtils.isEmpty(C9592g.this.f43056jq.mo28389t())) {
                            return super.shouldInterceptRequest(webView, string);
                        }
                        C9592g.this.f43042a++;
                        return super.shouldInterceptRequest(webView, string);
                    }
                    return super.shouldInterceptRequest(webView, string);
                } catch (Throwable unused) {
                    return super.shouldInterceptRequest(webView, webResourceRequest);
                }
            }

            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                C9592g.this.f43057ju.set(false);
                C9592g c9592g = C9592g.this;
                c9592g.f43052g = i;
                c9592g.f43051fo = str;
                if (c9592g.f43055i != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", i);
                        jSONObject.put("msg", str);
                        C9592g.this.f43055i.m39542a(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                super.onReceivedError(webView, i, str, str2);
            }

            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            @TargetApi(23)
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                if (webResourceRequest.isForMainFrame()) {
                    C9592g.this.f43057ju.set(false);
                }
                if (C9592g.this.f43055i != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", webResourceError.getErrorCode());
                        jSONObject.put("msg", webResourceError.getDescription());
                        C9592g.this.f43055i.m39542a(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                C9592g.this.f43052g = webResourceError.getErrorCode();
                C9592g.this.f43051fo = String.valueOf(webResourceError.getDescription());
                super.onReceivedError(webView, webResourceRequest, webResourceError);
            }

            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            @TargetApi(21)
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (C9592g.this.f43055i != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", webResourceResponse.getStatusCode());
                        jSONObject.put("msg", webResourceResponse.getReasonPhrase());
                        C9592g.this.f43055i.m39542a(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                if (C9592g.this.f43075w.equals(String.valueOf(webResourceRequest.getUrl()))) {
                    if (webResourceRequest.isForMainFrame()) {
                        C9592g.this.f43057ju.set(false);
                    }
                    if (webResourceResponse != null) {
                        C9592g.this.f43052g = webResourceResponse.getStatusCode();
                        C9592g.this.f43051fo = "onReceivedHttpError";
                    }
                }
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }

            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                C8568fo c8568fo = C9592g.this.f43055i;
                if (c8568fo != null) {
                    c8568fo.mo39552mj();
                }
                super.onPageFinished(webView, str);
            }

            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                C8568fo c8568fo = C9592g.this.f43055i;
                if (c8568fo != null) {
                    c8568fo.mo39565w();
                }
                super.onPageStarted(webView, str, bitmap);
            }
        };
        this.f43061mj = c10864dt;
        sSWebView.setWebViewClient(c10864dt);
        m46013vf(sSWebView);
        sSWebView.setBackgroundColor(-1);
        sSWebView.setDisplayZoomControls(false);
        sSWebView.setWebChromeClient(new C10865t(this.f43047dt, this.f43078y) { // from class: com.byazt.qi.g.2
            @Override // com.byazt.xyy.C10865t, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
            }
        });
        sSWebView.setDownloadListener(this.f43065p);
    }

    /* JADX INFO: renamed from: vf */
    public void m46013vf(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        C10863a.m53018vf(this.f43074vf).m53022vf(false).m53021a(false).m53024vf(sSWebView);
        C11113c.m54300vf(sSWebView, C9414td.f41929dt, C7088k.m28105i(this.f43056jq));
        C11112ab.m54284vf((InterfaceC9139dt) sSWebView);
        sSWebView.setMixedContentMode(0);
    }

    /* JADX INFO: renamed from: dt */
    public boolean m45998dt() {
        String str = this.f43075w;
        if (str == null) {
            return false;
        }
        try {
            return Uri.parse(str).getQueryParameterNames().contains("show_landingpage");
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public void m46002i() {
        SSWebView sSWebView;
        WeakReference<SSWebView> weakReference = this.f43046cz;
        if (weakReference == null || (sSWebView = weakReference.get()) == null || this.f43080z) {
            return;
        }
        sSWebView.loadUrl(this.f43075w);
        this.f43080z = true;
    }

    /* JADX INFO: renamed from: w */
    public void m46017w() {
        SSWebView sSWebView;
        WeakReference<SSWebView> weakReference = this.f43046cz;
        if (weakReference == null || (sSWebView = weakReference.get()) == null) {
            return;
        }
        C11112ab.m54270vf((View) sSWebView, 0);
        if (this.f43048e == 1) {
            C11112ab.m54269vf((View) sSWebView, 0.0f);
        }
        if (this.f43048e == 2) {
            m45979cp();
        }
        C9397gn c9397gn = this.f43047dt;
        if (c9397gn != null) {
            c9397gn.m44615vf(C11136po.m54545tn(this.f43056jq), false);
        }
        m46014vf(true);
        m45996a(true);
        m46016vf(false, true);
    }

    /* JADX INFO: renamed from: vf */
    public void m46014vf(boolean z) {
        if (this.f43047dt == null || this.f43074vf.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewStatus", z ? 1 : 0);
            this.f43047dt.mo41240a("viewableChange", jSONObject);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m46016vf(boolean z, boolean z2) {
        if (this.f43047dt == null || this.f43074vf.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z);
            jSONObject.put("endcard_show", z2);
            this.f43047dt.mo41240a("endcard_control_event", jSONObject);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m45996a(boolean z) {
        if (this.f43047dt == null || this.f43074vf.isFinishing()) {
            return;
        }
        try {
            this.f43047dt.m44620w(z);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: cp */
    private void m45979cp() {
        WeakReference<SSWebView> weakReference;
        if (this.f43054h.getAndSet(true) || (weakReference = this.f43046cz) == null) {
            return;
        }
        try {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(weakReference.get(), "translationY", C11112ab.m54244i((Context) this.f43074vf), 0.0f);
            objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            objectAnimatorOfFloat.setDuration(1000L);
            objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.qi.g.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    C9592g.this.f43054h.set(false);
                }
            });
            objectAnimatorOfFloat.start();
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m46012vf(double d, double d2, double d3, double d4, String str) {
        if (this.f43047dt == null || this.f43074vf.isFinishing()) {
            return;
        }
        if (!this.f43058l) {
            this.f43063n = d;
            this.f43069r = d2;
            this.f43077xj = d4;
            this.f43070s = d3;
            this.f43050fj = str;
            this.f43066po = true;
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("x", d);
            jSONObject.put("y", d2);
            jSONObject.put("width", d3);
            jSONObject.put("height", d4);
            jSONObject.put("videoFrameKey", str);
            this.f43047dt.mo41240a("endcardTransform", jSONObject);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public WebResourceResponse m45988vf(String str) {
        if (!str.startsWith("csjclientimg://")) {
            return null;
        }
        Bitmap bitmap = this.f43053gn.get(str.replace("csjclientimg://", ""));
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
    }

    /* JADX INFO: renamed from: mj */
    public void m46007mj() {
        C8574w c8574w = this.f43078y;
        if (c8574w != null) {
            c8574w.m39647vf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: y */
    public void m46018y() {
        if (this.f43074vf.m35871b() instanceof C7297y) {
            m45985p();
            return;
        }
        WeakReference<SSWebView> weakReference = this.f43046cz;
        if (weakReference == null) {
            return;
        }
        C11112ab.m54270vf((View) weakReference.get(), 8);
    }

    /* JADX INFO: renamed from: p */
    private void m45985p() {
        WeakReference<SSWebView> weakReference;
        final SSWebView sSWebView;
        if (this.f43054h.getAndSet(true) || (weakReference = this.f43046cz) == null || (sSWebView = weakReference.get()) == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(sSWebView, "translationY", 0.0f, C11112ab.m54244i((Context) this.f43074vf));
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.qi.g.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                C11112ab.m54270vf((View) sSWebView, 8);
                C9592g.this.f43054h.set(false);
            }
        });
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: g */
    public void m46000g() {
        this.f43055i = null;
    }

    /* JADX INFO: renamed from: fo */
    public void m45999fo() {
        WeakReference<SSWebView> weakReference = this.f43046cz;
        SSWebView sSWebView = weakReference != null ? weakReference.get() : null;
        if (sSWebView != null) {
            sSWebView.onResume();
        }
        C9397gn c9397gn = this.f43047dt;
        if (c9397gn != null) {
            c9397gn.m44556mg();
            if (sSWebView != null) {
                if (sSWebView.getVisibility() == 0) {
                    this.f43047dt.m44620w(true);
                    m46014vf(true);
                    m46016vf(false, true);
                } else {
                    this.f43047dt.m44620w(false);
                    m46014vf(false);
                    m46016vf(true, false);
                }
            }
        }
        C8574w c8574w = this.f43078y;
        if (c8574w != null) {
            c8574w.m39640dt();
        }
        C10864dt c10864dt = this.f43061mj;
        if (c10864dt != null) {
            c10864dt.m53029a(false);
        }
    }

    /* JADX INFO: renamed from: z */
    public void m46019z() {
        WeakReference<SSWebView> weakReference = this.f43046cz;
        SSWebView sSWebView = weakReference != null ? weakReference.get() : null;
        if (sSWebView != null) {
            sSWebView.onPause();
        }
        C9397gn c9397gn = this.f43047dt;
        if (c9397gn != null) {
            c9397gn.m44541gn();
            this.f43047dt.m44620w(false);
            m46014vf(false);
            m46016vf(true, false);
        }
        C10864dt c10864dt = this.f43061mj;
        if (c10864dt != null) {
            c10864dt.m53031t();
        }
    }

    /* JADX INFO: renamed from: l */
    public void m46005l() {
        C8574w c8574w = this.f43078y;
        if (c8574w != null) {
            c8574w.m39641i();
        }
    }

    /* JADX INFO: renamed from: ju */
    public void m46004ju() {
        WeakReference<SSWebView> weakReference = this.f43046cz;
        SSWebView sSWebView = weakReference != null ? weakReference.get() : null;
        if (sSWebView != null) {
            C9419xj.m44853vf(this.f43074vf, sSWebView);
            C9419xj.m44854vf(sSWebView);
            sSWebView.destroy();
        }
        WeakReference<SSWebView> weakReference2 = this.f43046cz;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        C9397gn c9397gn = this.f43047dt;
        if (c9397gn != null) {
            c9397gn.m44561n();
        }
        C8568fo c8568fo = this.f43055i;
        if (c8568fo != null) {
            c8568fo.mo33055vf(true);
            this.f43055i.mo33053qa();
        }
        C8574w c8574w = this.f43078y;
        if (c8574w != null) {
            c8574w.m39656w();
        }
        this.f43053gn.clear();
    }

    /* JADX INFO: renamed from: h */
    public void m46001h() {
        SSWebView sSWebView;
        WeakReference<SSWebView> weakReference = this.f43046cz;
        if (weakReference == null || (sSWebView = weakReference.get()) == null) {
            return;
        }
        sSWebView.onResume();
        sSWebView.resumeTimers();
        C11112ab.m54269vf((View) sSWebView, 1.0f);
        m45981e();
    }

    /* JADX INFO: renamed from: e */
    private void m45981e() {
        C9397gn c9397gn = this.f43047dt;
        if (c9397gn == null) {
            return;
        }
        c9397gn.m44610vf(new SSWebView.InterfaceC8859a() { // from class: com.byazt.qi.g.5
            @Override // com.byazt.lrx.SSWebView.InterfaceC8859a
            /* JADX INFO: renamed from: vf */
            public void mo34601vf(int i) {
                C9397gn c9397gn2 = C9592g.this.f43047dt;
                if (c9397gn2 != null) {
                    c9397gn2.m44605vf(i);
                }
            }
        });
    }

    /* JADX INFO: renamed from: lg */
    public void m46006lg() {
        C8568fo c8568fo = this.f43055i;
        if (c8568fo != null) {
            c8568fo.m39546g();
        }
    }

    /* JADX INFO: renamed from: qa */
    public void m46008qa() {
        C8568fo c8568fo = this.f43055i;
        if (c8568fo != null) {
            c8568fo.m39568z();
        }
    }

    /* JADX INFO: renamed from: cz */
    public void m45997cz() {
        C8568fo c8568fo = this.f43055i;
        if (c8568fo != null) {
            c8568fo.m39551l();
        }
    }

    /* JADX INFO: renamed from: jq */
    public void m46003jq() {
        C8568fo c8568fo = this.f43055i;
        if (c8568fo != null) {
            c8568fo.mo39554t();
            this.f43055i.m39543dt();
        }
    }

    /* JADX INFO: renamed from: tn */
    public void m46010tn() {
        SSWebView sSWebView;
        WeakReference<SSWebView> weakReference = this.f43046cz;
        if (weakReference == null || (sSWebView = weakReference.get()) == null) {
            return;
        }
        sSWebView.loadUrl(C5094d.f16966a);
    }
}
