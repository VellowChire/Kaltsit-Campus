package com.byazt.p646sa;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.byazt.bfq.InterfaceC7191a;
import com.byazt.bvr.C7291i;
import com.byazt.enx.C7657a;
import com.byazt.lrx.SSWebView;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7116u;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p405hc.InterfaceC8110vf;
import com.byazt.p435ih.C8325vf;
import com.byazt.p468js.C8568fo;
import com.byazt.p468js.C8574w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p741wh.AbstractEndCardFrameLayout;
import com.byazt.p759wz.C10635y;
import com.byazt.p762xc.C10651h;
import com.byazt.p817zn.C11119fj;
import com.byazt.p817zn.C11136po;
import com.byazt.sto.C10008a;
import com.byazt.xyy.C10864dt;
import com.byazt.xyy.C10865t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.mobile.auth.gatewayauth.Constant;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.sa.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.f51877xf1b57e33, 63})
public class C9881a extends AbstractC9884vf {

    /* JADX INFO: renamed from: gn */
    public double f44478gn;

    /* JADX INFO: renamed from: mg */
    public double f44479mg;

    /* JADX INFO: renamed from: n */
    public double f44480n;

    /* JADX INFO: renamed from: pw */
    public final Map<String, Bitmap> f44481pw;

    /* JADX INFO: renamed from: r */
    public String f44482r;

    /* JADX INFO: renamed from: s */
    public boolean f44483s;

    /* JADX INFO: renamed from: td */
    public final InterfaceC7191a f44484td;

    /* JADX INFO: renamed from: ww */
    public final InterfaceC8110vf f44485ww;

    /* JADX INFO: renamed from: yz */
    public double f44486yz;

    public C9881a(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k, String str, int i, int i2, boolean z, AbstractEndCardFrameLayout abstractEndCardFrameLayout) {
        super(tTBaseVideoActivity, c7088k, str, i, i2, z);
        this.f44481pw = new HashMap();
        this.f44485ww = new InterfaceC8110vf() { // from class: com.byazt.sa.a.1
            @Override // com.byazt.p405hc.InterfaceC8110vf
            /* JADX INFO: renamed from: vf */
            public void mo36470vf() {
                C9881a.this.f44555vf.mo35956y(1);
            }
        };
        this.f44484td = new InterfaceC7191a() { // from class: com.byazt.sa.a.2
            @Override // com.byazt.bfq.InterfaceC7191a
            /* JADX INFO: renamed from: vf */
            public void mo29480vf(boolean z2, int i3, String str2) {
                if (z2) {
                    C9881a c9881a = C9881a.this;
                    c9881a.f44552qa = true;
                    if (c9881a.f44483s) {
                        C9881a c9881a2 = C9881a.this;
                        c9881a2.m47655vf(c9881a2.f44486yz, C9881a.this.f44479mg, C9881a.this.f44478gn, C9881a.this.f44480n, C9881a.this.f44482r);
                        C9881a.this.f44483s = false;
                    }
                }
                if (C7104ox.m28728z(C9881a.this.f44535a)) {
                    C9881a.this.m47739vf(z2, i3, str2);
                }
                SSWebView sSWebView = C9881a.this.f44549mj;
                if (sSWebView != null) {
                    if (sSWebView.getVisibility() == 0) {
                        C9881a.this.f44557y.m44620w(true);
                        C9881a.this.m47738vf(true);
                        C9881a.this.m47740vf(false, true);
                    } else {
                        C9881a.this.f44557y.m44620w(false);
                        C9881a.this.m47738vf(false);
                        C9881a.this.m47740vf(true, false);
                    }
                }
            }
        };
        this.f44549mj = abstractEndCardFrameLayout.getEndCardWebView();
        m47732vf();
    }

    @Override // com.byazt.p646sa.AbstractC9884vf
    /* JADX INFO: renamed from: vf */
    public void mo47659vf(boolean z, Map<String, Object> map, View view) {
        if (this.f44549mj == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C8568fo c8568fo = new C8568fo(this.f44553t, this.f44535a, jSONObject, null);
        this.f44542g = c8568fo;
        c8568fo.m39564vf(jSONObject, "webview_source", (Object) 2);
        C8574w c8574wM39636a = new C8574w(this.f44535a, this.f44549mj).m39636a(true);
        this.f44547l = c8574wM39636a;
        c8574wM39636a.m39655vf(true);
        m47644mg();
        this.f44547l.m39653vf(m47654td() ? "landingpage_endcard" : z ? "reward_endcard" : "fullscreen_endcard");
        C9397gn c9397gn = new C9397gn(this.f44555vf);
        this.f44557y = c9397gn;
        c9397gn.m44518a(this.f44549mj).m44580vf(this.f44535a).m44519a(this.f44535a.mo28171dt()).m44528dt(this.f44535a.mo28488w_()).m44570t(z ? 7 : 5).m44585vf(this.f44551p).m44545i(C11136po.m54545tn(this.f44535a)).m44592vf(this.f44549mj).m44517a(C10635y.m51845vf(this.f44535a)).m44586vf(this.f44542g).m44595vf(this.f44553t).m44596vf(map).m44583vf(this.f44540e).m44579vf(view).m44571t(this.f44555vf.mo35932vf()).m44589vf(this.f44485ww);
        this.f44557y.m44581vf(this.f44484td);
    }

    /* JADX INFO: renamed from: mg */
    private void m47644mg() {
        float fM28183ej = this.f44535a.m28183ej();
        String strM28713g = C7104ox.m28713g(this.f44535a);
        this.f44541fo = strM28713g;
        if (TextUtils.isEmpty(strM28713g)) {
            return;
        }
        String strTrim = this.f44541fo.trim();
        this.f44541fo = strTrim;
        Uri.Builder builderBuildUpon = Uri.parse(strTrim).buildUpon();
        if (this.f44554tn == 1) {
            builderBuildUpon.appendQueryParameter(Constant.PROTOCOL_WEB_VIEW_ORIENTATION, "portrait");
        }
        String string = builderBuildUpon.appendQueryParameter("height", String.valueOf(this.f44550ot)).appendQueryParameter("width", String.valueOf(this.f44536c)).appendQueryParameter("aspect_ratio", String.valueOf(fM28183ej)).toString();
        this.f44541fo = string;
        String strM38210vf = C8325vf.m38210vf(string);
        this.f44541fo = strM38210vf;
        this.f44541fo = C11119fj.m54342t(strM38210vf);
    }

    @Override // com.byazt.p646sa.AbstractC9884vf
    /* JADX INFO: renamed from: vf */
    public void mo47657vf(DownloadListener downloadListener, C10008a c10008a) {
        if (this.f44549mj == null) {
            return;
        }
        C10864dt c10864dt = new C10864dt(this.f44555vf, this.f44557y, this.f44535a.mo28171dt(), this.f44547l) { // from class: com.byazt.sa.a.3
            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                WebResourceResponse webResourceResponseM47648vf = C9881a.this.m47648vf(str);
                return webResourceResponseM47648vf != null ? webResourceResponseM47648vf : super.shouldInterceptRequest(webView, str);
            }

            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                try {
                    String string = webResourceRequest.getUrl().toString();
                    C9881a c9881a = C9881a.this;
                    if (c9881a.f44535a != null) {
                        WebResourceResponse webResourceResponseM47648vf = c9881a.m47648vf(string);
                        if (webResourceResponseM47648vf != null) {
                            return webResourceResponseM47648vf;
                        }
                        if (TextUtils.isEmpty(C9881a.this.f44535a.mo28389t())) {
                            return super.shouldInterceptRequest(webView, string);
                        }
                        C9881a.this.f44544i++;
                        return super.shouldInterceptRequest(webView, string);
                    }
                    return super.shouldInterceptRequest(webView, string);
                } catch (Throwable th) {
                    C8826qa.m41128t("CommonEndCard", "shouldInterceptRequest error1", th);
                    return super.shouldInterceptRequest(webView, webResourceRequest);
                }
            }

            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                C9881a.this.f44538cz.set(false);
                C9881a.this.f44545jq = this.f49439y;
                C9881a c9881a = C9881a.this;
                c9881a.f44546ju = i;
                c9881a.f44543h = str;
                if (c9881a.f44542g != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", i);
                        jSONObject.put("msg", str);
                        C9881a.this.f44542g.m39542a(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                super.onReceivedError(webView, i, str, str2);
            }

            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            @TargetApi(23)
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                if (webResourceRequest.isForMainFrame()) {
                    C9881a.this.f44538cz.set(false);
                    C9881a.this.f44545jq = this.f49439y;
                }
                if (C9881a.this.f44542g != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", webResourceError.getErrorCode());
                        jSONObject.put("msg", webResourceError.getDescription());
                        C9881a.this.f44542g.m39542a(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                C9881a.this.f44546ju = webResourceError.getErrorCode();
                C9881a.this.f44543h = String.valueOf(webResourceError.getDescription());
                super.onReceivedError(webView, webResourceRequest, webResourceError);
            }

            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            @TargetApi(21)
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (C9881a.this.f44542g != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", webResourceResponse.getStatusCode());
                        jSONObject.put("msg", webResourceResponse.getReasonPhrase());
                        C9881a.this.f44542g.m39542a(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                if (C9881a.this.f44541fo.equals(String.valueOf(webResourceRequest.getUrl()))) {
                    if (webResourceRequest.isForMainFrame()) {
                        C9881a.this.f44538cz.set(false);
                        C9881a.this.f44545jq = this.f49439y;
                    }
                    if (webResourceResponse != null) {
                        C9881a.this.f44546ju = webResourceResponse.getStatusCode();
                        C9881a.this.f44543h = "onReceivedHttpError";
                    }
                }
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }

            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                C8568fo c8568fo = C9881a.this.f44542g;
                if (c8568fo != null) {
                    c8568fo.mo39552mj();
                }
                super.onPageFinished(webView, str);
            }

            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                C8568fo c8568fo = C9881a.this.f44542g;
                if (c8568fo != null) {
                    c8568fo.mo39565w();
                }
                super.onPageStarted(webView, str, bitmap);
            }
        };
        this.f44558z = c10864dt;
        this.f44549mj.setWebViewClient(c10864dt);
        m47736vf(this.f44549mj);
        this.f44549mj.setBackgroundColor(-1);
        this.f44549mj.setDisplayZoomControls(false);
        this.f44549mj.setWebChromeClient(new C10865t(this.f44557y, this.f44547l) { // from class: com.byazt.sa.a.4
            @Override // com.byazt.xyy.C10865t, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
            }
        });
        this.f44549mj.setDownloadListener(downloadListener);
    }

    /* JADX INFO: renamed from: td */
    public boolean m47654td() {
        String str = this.f44541fo;
        if (str == null) {
            return false;
        }
        try {
            return Uri.parse(str).getQueryParameterNames().contains("show_landingpage");
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: yz */
    public void m47660yz() {
        SSWebView sSWebView;
        if (this.f44548lg || (sSWebView = this.f44549mj) == null || sSWebView.getWebView() == null) {
            return;
        }
        this.f44549mj.loadUrl(this.f44541fo);
        this.f44548lg = true;
    }

    @Override // com.byazt.p646sa.AbstractC9884vf
    /* JADX INFO: renamed from: e */
    public String mo47652e() {
        return "endcard";
    }

    @Override // com.byazt.p646sa.AbstractC9884vf
    /* JADX INFO: renamed from: vf */
    public void mo47656vf(int i) {
        super.mo47656vf(i);
        m47738vf(true);
        m47729t(true);
        m47740vf(false, true);
    }

    /* JADX INFO: renamed from: vf */
    public void m47655vf(double d, double d2, double d3, double d4, String str) {
        if (this.f44557y == null || this.f44555vf.isFinishing()) {
            return;
        }
        if (!this.f44552qa) {
            this.f44486yz = d;
            this.f44479mg = d2;
            this.f44480n = d4;
            this.f44478gn = d3;
            this.f44482r = str;
            this.f44483s = true;
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("x", d);
            jSONObject.put("y", d2);
            jSONObject.put("width", d3);
            jSONObject.put("height", d4);
            jSONObject.put("videoFrameKey", str);
            this.f44557y.mo41240a("endcardTransform", jSONObject);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m47658vf(C10651h c10651h) {
        double dM51988y;
        double dM51968g;
        double d;
        double dM51975mj;
        if (C7116u.m28875e(this.f44535a)) {
            double d2 = this.f44536c;
            double d3 = this.f44550ot;
            if (c10651h == null || !this.f44555vf.m35871b().m30452mj() || (c10651h.m51988y() == 0.0d && c10651h.m51968g() == 0.0d)) {
                dM51988y = d2;
                dM51968g = d3;
                d = 0.0d;
                dM51975mj = 0.0d;
            } else {
                double dM51986w = c10651h.m51986w();
                d = dM51986w;
                dM51975mj = c10651h.m51975mj();
                dM51988y = c10651h.m51988y();
                dM51968g = c10651h.m51968g();
            }
            m47655vf(d, dM51975mj, dM51988y, dM51968g, null);
            if (this.f44555vf.m35871b() instanceof C7291i) {
                return;
            }
            final double d4 = d;
            final double d5 = dM51975mj;
            final double d6 = dM51988y;
            final double d7 = dM51968g;
            C7657a.m33237vf(2147483647L, C7104ox.m28725vf(this.f44535a), new C7657a.a() { // from class: com.byazt.sa.a.5
                @Override // com.byazt.enx.C7657a.a
                /* JADX INFO: renamed from: vf */
                public void mo33238vf(Bitmap bitmap) {
                    if (bitmap != null) {
                        String strValueOf = String.valueOf(bitmap.hashCode());
                        C9881a.this.f44481pw.put(strValueOf, bitmap);
                        C9881a.this.m47655vf(d4, d5, d6, d7, strValueOf);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public WebResourceResponse m47648vf(String str) {
        if (!str.startsWith("csjclientimg://")) {
            return null;
        }
        Bitmap bitmap = this.f44481pw.get(str.replace("csjclientimg://", ""));
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
    }

    @Override // com.byazt.p646sa.AbstractC9884vf
    /* JADX INFO: renamed from: lg */
    public void mo47653lg() {
        super.mo47653lg();
        this.f44481pw.clear();
    }
}
