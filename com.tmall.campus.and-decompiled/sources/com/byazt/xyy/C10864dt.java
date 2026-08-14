package com.byazt.xyy;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.alibaba.wireless.security.securitybodysdk.BuildConfig;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.byakv.p250z.SoftDecTool;
import com.byazt.lrx.SSWebView;
import com.byazt.p271az.C7078gn;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7123xj;
import com.byazt.p370fm.C7833mj;
import com.byazt.p468js.C8567dt;
import com.byazt.p468js.C8574w;
import com.byazt.p468js.C8575y;
import com.byazt.p505ln.C8805a;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8814h;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8821mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9389a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p615qt.C9665i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11113c;
import com.byazt.p817zn.C11117e;
import com.byazt.p817zn.C11129m;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11139r;
import com.byazt.rzt.C9870t;
import com.byazt.vev.C10323a;
import com.byazt.vev.C10324dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.provider.ContentProviderManager;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xyy.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 357, 71})
public class C10864dt extends WebViewClient implements SSWebView.InterfaceC8860t {

    /* JADX INFO: renamed from: z */
    public static final HashSet<String> f49429z;

    /* JADX INFO: renamed from: a */
    public final C9397gn f49430a;

    /* JADX INFO: renamed from: dt */
    public final String f49431dt;

    /* JADX INFO: renamed from: i */
    public C8574w f49434i;

    /* JADX INFO: renamed from: t */
    public final Context f49436t;

    /* JADX INFO: renamed from: vf */
    public C10324dt f49437vf;

    /* JADX INFO: renamed from: w */
    public boolean f49438w = true;

    /* JADX INFO: renamed from: mj */
    public boolean f49435mj = true;

    /* JADX INFO: renamed from: y */
    public volatile AtomicInteger f49439y = new AtomicInteger(0);

    /* JADX INFO: renamed from: g */
    public long f49433g = -1;

    /* JADX INFO: renamed from: fo */
    public boolean f49432fo = false;

    public C10864dt(Context context, C9397gn c9397gn, String str) {
        this.f49436t = context;
        this.f49430a = c9397gn;
        this.f49431dt = str;
    }

    public C10864dt(Context context, C9397gn c9397gn, String str, C8574w c8574w) {
        this.f49436t = context;
        this.f49430a = c9397gn;
        this.f49431dt = str;
        this.f49434i = c8574w;
    }

    public C10864dt(Context context, C9397gn c9397gn, String str, C8574w c8574w, C10324dt c10324dt) {
        this.f49436t = context;
        this.f49430a = c9397gn;
        this.f49431dt = str;
        this.f49434i = c8574w;
        this.f49437vf = c10324dt;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m53028vf(Uri uri) {
        File fileM41055a = C8821mj.m41055a(C9390c.getContext(), false, null);
        if (uri != null) {
            try {
                String lastPathSegment = uri.getLastPathSegment();
                if (lastPathSegment != null) {
                    File canonicalFile = new File(fileM41055a, lastPathSegment).getCanonicalFile();
                    if (canonicalFile.exists()) {
                        if (!canonicalFile.getPath().startsWith(fileM41055a.toString())) {
                            return true;
                        }
                    }
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        return false;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (webResourceRequest != null && m53028vf(webResourceRequest.getUrl())) {
            return null;
        }
        WebResourceResponse webResourceResponseShouldInterceptRequest = super.shouldInterceptRequest(webView, webResourceRequest);
        if (this.f49437vf != null) {
            webResourceResponseShouldInterceptRequest = this.f49437vf.m50445vf(webView, new C10323a(webResourceRequest, null), webResourceResponseShouldInterceptRequest);
        }
        if (mo49959vf(webView, webResourceRequest)) {
            return new WebResourceResponse("", "", null);
        }
        Set<C7078gn.t> setM54420vf = C11129m.m54413vf().m54420vf(webResourceRequest.getUrl().toString());
        if (setM54420vf == null || setM54420vf.isEmpty()) {
            return webResourceResponseShouldInterceptRequest;
        }
        C11129m c11129mM54413vf = C11129m.m54413vf();
        String string = webResourceRequest.getUrl().toString();
        C8574w c8574w = this.f49434i;
        return c11129mM54413vf.m54419vf(webResourceResponseShouldInterceptRequest, string, setM54420vf, c8574w != null ? c8574w.m39657y() : null);
    }

    /* JADX INFO: renamed from: vf */
    public boolean mo49959vf(WebView webView, WebResourceRequest webResourceRequest) {
        return C7123xj.m29004vf(webView, this.f49439y, this.f49430a, webResourceRequest, false, m53030a()) && !(this instanceof C7833mj);
    }

    /* JADX INFO: renamed from: vf */
    public boolean mo49960vf(WebView webView, String str) {
        return C7123xj.m29005vf(webView, this.f49439y, this.f49430a, str, false, m53030a()) && !(this instanceof C7833mj);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (str != null && m53028vf(Uri.parse(str))) {
            return null;
        }
        WebResourceResponse webResourceResponseShouldInterceptRequest = super.shouldInterceptRequest(webView, str);
        if (this.f49437vf != null) {
            webResourceResponseShouldInterceptRequest = this.f49437vf.m50445vf(webView, new C10323a(null, str), webResourceResponseShouldInterceptRequest);
        }
        if (mo49960vf(webView, str)) {
            return new WebResourceResponse("", "", null);
        }
        Set<C7078gn.t> setM54420vf = C11129m.m54413vf().m54420vf(str);
        if (setM54420vf == null || setM54420vf.isEmpty()) {
            return webResourceResponseShouldInterceptRequest;
        }
        C11129m c11129mM54413vf = C11129m.m54413vf();
        C8574w c8574w = this.f49434i;
        return c11129mM54413vf.m54419vf(webResourceResponseShouldInterceptRequest, str, setM54420vf, c8574w != null ? c8574w.m39657y() : null);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
    }

    /* JADX INFO: renamed from: vf */
    private void m53027vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.contains("weixin://wap/pay") || str.contains("weixin://dl/business/?ticket") || str.contains("alipays://platformapi/startapp?appId")) {
            C8567dt.m39468t(this.f49430a.m44626y(), "landingpage", "lp_pay");
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        C9397gn c9397gn;
        m53027vf(str);
        try {
        } catch (Exception e) {
            C8826qa.m41122a("WebChromeClient", "shouldOverrideUrlLoading", e);
            C10944h.m53426vf().m53487vf("wb_loading", e);
            C9397gn c9397gn2 = this.f49430a;
            if (c9397gn2 != null && c9397gn2.m44540g()) {
                return true;
            }
        }
        if (mo49960vf(webView, str)) {
            return true;
        }
        C10324dt c10324dt = this.f49437vf;
        if (c10324dt != null) {
            c10324dt.m50448vf(webView, str);
        }
        Uri uri = Uri.parse(str);
        String lowerCase = uri.getScheme().toLowerCase();
        if ("bytedance".equals(lowerCase)) {
            C11113c.m54299vf(uri, this.f49430a);
            return true;
        }
        if (C9420y.m44864qa().m44927po() != null && ((Boolean) C9420y.m44864qa().m44927po().apply(C9289dt.m43885vf().m43888vf(15).m43890vf(Boolean.class).m43889vf(0, new C11139r().m54614vf(ContentProviderManager.PROVIDER_URI, uri)).m43887a())).booleanValue()) {
            C9397gn c9397gn3 = this.f49430a;
            boolean zM47439vf = (c9397gn3 == null || c9397gn3.m44626y() == null) ? false : C9870t.m47439vf(uri, this.f49430a.m44626y(), this.f49436t, this.f49430a.m44629yz(), hashCode());
            C9389a.m44356vf().put("is_landing_page_open_market", true);
            if (zM47439vf) {
                return true;
            }
        }
        if (!C8816jq.m41022vf(str) && (c9397gn = this.f49430a) != null && c9397gn.m44626y() != null) {
            String strM44629yz = this.f49430a.m44629yz();
            C7088k c7088kM44626y = this.f49430a.m44626y();
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.addFlags(268435456);
            HashMap map = new HashMap();
            map.put("source", "TTWebViewClient");
            map.put(NativeModel.JSON_KEY_SCHEME, lowerCase);
            C8567dt.m39501vf(c7088kM44626y, strM44629yz, (Map<String, Object>) map, true);
            if (C11136po.m54579ww()) {
                if (C11136po.m54571vf(intent)) {
                    m53026vf(this.f49436t, intent, c7088kM44626y, strM44629yz);
                } else {
                    C8567dt.m39498vf(c7088kM44626y, strM44629yz, (Throwable) new RuntimeException("query is true,install is false"), true, false);
                }
            } else {
                try {
                    ComponentName componentNameResolveActivity = intent.resolveActivity(this.f49436t.getPackageManager());
                    if (componentNameResolveActivity == null || !componentNameResolveActivity.getPackageName().equals(this.f49436t.getPackageName())) {
                        if ((intent.getFlags() & MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO) == 0) {
                            m53026vf(this.f49436t, intent, c7088kM44626y, strM44629yz);
                        } else {
                            C8567dt.m39498vf(c7088kM44626y, strM44629yz, (Throwable) new RuntimeException("webview client intent flag error"), true, false);
                        }
                    }
                } catch (Throwable th) {
                    C8567dt.m39498vf(c7088kM44626y, strM44629yz, th, true, false);
                }
            }
            return true;
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    /* JADX INFO: renamed from: vf */
    private void m53026vf(Context context, Intent intent, final C7088k c7088k, final String str) {
        C8805a.m40975vf(context, intent, new C8805a.vf() { // from class: com.byazt.xyy.dt.1
            @Override // com.byazt.p505ln.C8805a.vf
            /* JADX INFO: renamed from: vf */
            public void mo32159vf() {
                C8567dt.m39498vf(c7088k, str, (Throwable) null, true, true);
                C8575y.m39660vf().m39662vf(c7088k, str, true, false, null);
            }

            @Override // com.byazt.p505ln.C8805a.vf
            /* JADX INFO: renamed from: vf */
            public void mo32160vf(Throwable th) {
                C8567dt.m39498vf(c7088k, str, th, true, false);
            }
        }, TextUtils.equals(C9414td.f41937y, BuildConfig.FLAVOR));
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        C8574w c8574w = this.f49434i;
        if (c8574w != null) {
            c8574w.m39648vf(webView);
        }
        if (webView != null && this.f49438w) {
            try {
                String strM53019vf = C10863a.m53019vf(C9390c.m44357a().m52396u(), this.f49431dt);
                if (!TextUtils.isEmpty(strM53019vf)) {
                    C8814h.m41002vf(webView, strM53019vf);
                }
            } catch (Throwable unused) {
            }
        }
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        C8574w c8574w = this.f49434i;
        if (c8574w != null) {
            c8574w.m39650vf(webView, str, bitmap);
        }
        if (this.f49435mj) {
            C10863a.m53018vf(this.f49436t).m53022vf(true).m53023vf(webView);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        C8574w c8574w = this.f49434i;
        if (c8574w != null) {
            c8574w.m39646vf(i, str, str2, m53025a(str2));
        }
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(23)
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (this.f49434i == null || webResourceError == null) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String str = "";
        String string = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        if (requestHeaders.containsKey("Accept")) {
            str = requestHeaders.get("Accept");
        } else if (requestHeaders.containsKey("accept")) {
            str = requestHeaders.get("accept");
        }
        this.f49434i.m39646vf(webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), string, str);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(21)
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (this.f49434i == null || webResourceResponse == null) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String str = "";
        String string = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        if (requestHeaders.containsKey("Accept")) {
            str = requestHeaders.get("Accept");
        } else if (requestHeaders.containsKey("accept")) {
            str = requestHeaders.get("accept");
        }
        this.f49434i.m39646vf(webResourceResponse.getStatusCode(), String.valueOf(webResourceResponse.getReasonPhrase()), string, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (sslErrorHandler != null) {
            try {
                sslErrorHandler.cancel();
            } catch (Throwable unused) {
            }
        }
        if (this.f49434i != null) {
            int primaryError = 0;
            String str = "SslError: unknown";
            String url = null;
            if (sslError != null) {
                try {
                    primaryError = sslError.getPrimaryError();
                    str = "SslError: " + String.valueOf(sslError);
                    url = sslError.getUrl();
                } catch (Throwable unused2) {
                }
            }
            this.f49434i.m39646vf(primaryError, str, url, m53025a(url));
        }
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        f49429z = hashSet;
        hashSet.add("png");
        hashSet.add("ico");
        hashSet.add("jpg");
        hashSet.add("gif");
        hashSet.add("svg");
        hashSet.add("jpeg");
    }

    /* JADX INFO: renamed from: a */
    private static String m53025a(String str) {
        int iLastIndexOf;
        String strSubstring;
        if (str == null || (iLastIndexOf = str.lastIndexOf(46)) < 0 || iLastIndexOf == str.length() - 1 || (strSubstring = str.substring(iLastIndexOf)) == null || !f49429z.contains(strSubstring.toLowerCase(Locale.getDefault()))) {
            return null;
        }
        return "image/" + strSubstring;
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (!renderProcessGoneDetail.didCrash()) {
            C8826qa.m41125dt("WebChromeClient", "System killed the WebView rendering process to reclaim memory. Recreating...");
            if (webView != null) {
                ViewGroup viewGroup = (ViewGroup) webView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(webView);
                }
                webView.destroy();
                C9665i.m46183vf().m46186a();
            }
            return true;
        }
        C8826qa.m41125dt("WebChromeClient", "The WebView rendering process crashed!");
        if (webView != null) {
            ViewGroup viewGroup2 = (ViewGroup) webView.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(webView);
            }
            webView.destroy();
            C9665i.m46183vf().m46186a();
        }
        return true;
    }

    @Override // com.byazt.lrx.SSWebView.InterfaceC8860t
    /* JADX INFO: renamed from: vf */
    public void mo41259vf(boolean z) {
        C9397gn c9397gn = this.f49430a;
        if (c9397gn != null) {
            c9397gn.m44576t(z);
        }
    }

    @Override // com.byazt.lrx.SSWebView.InterfaceC8860t
    /* JADX INFO: renamed from: vf */
    public void mo41258vf(MotionEvent motionEvent) {
        C7088k c7088kM44626y;
        JSONObject jSONObjectMo28351q_;
        C9397gn c9397gn = this.f49430a;
        if (c9397gn == null || (c7088kM44626y = c9397gn.m44626y()) == null || (jSONObjectMo28351q_ = c7088kM44626y.mo28351q_()) == null) {
            return;
        }
        final int iOptInt = jSONObjectMo28351q_.optInt("rit", 0);
        int toolType = motionEvent.getToolType(0);
        if (motionEvent.getActionMasked() == 0) {
            C11117e.m54329vf(motionEvent);
            if (toolType == 0) {
                C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.xyy.dt.2
                    @Override // java.lang.Runnable
                    public void run() {
                        SoftDecTool.codeIdCountMap.put(Integer.valueOf(iOptInt), Integer.valueOf(SoftDecTool.codeIdCountMap.getOrDefault(Integer.valueOf(iOptInt), 0).intValue() + 1));
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m53030a() {
        return System.currentTimeMillis() - this.f49433g < ((long) C9390c.m44357a().m52291ic());
    }

    /* JADX INFO: renamed from: a */
    public void m53029a(boolean z) {
        if (!z || this.f49432fo) {
            this.f49433g = System.currentTimeMillis();
        }
    }

    /* JADX INFO: renamed from: t */
    public void m53031t() {
        this.f49432fo = true;
    }
}
