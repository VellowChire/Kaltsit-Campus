package p007cj.mobile.p012fw.widget.web;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile._p4;
import p007cj.mobile.adsdk.lib.utils.TextUtil;

/* JADX INFO: loaded from: classes.dex */
public class AdTemplateWebView extends WebView {

    /* JADX INFO: renamed from: _a */
    public boolean f2978_a;

    /* JADX INFO: renamed from: _b */
    public _p4 f2979_b;

    /* JADX INFO: renamed from: cj.mobile.fw.widget.web.AdTemplateWebView$_a */
    public class C2105_a extends WebChromeClient {
        @Override // android.webkit.WebChromeClient
        public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            return true;
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.widget.web.AdTemplateWebView$_b */
    public static class C2106_b {

        /* JADX INFO: renamed from: _a */
        public AdTemplateWebView f2980_a;

        /* JADX INFO: renamed from: _b */
        public Handler f2981_b = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: cj.mobile.fw.widget.web.AdTemplateWebView$_b$_a */
        public class _a implements Runnable {

            /* JADX INFO: renamed from: _a */
            public final /* synthetic */ String f2982_a;

            /* JADX INFO: renamed from: _b */
            public final /* synthetic */ String f2983_b;

            public _a(String str, String str2) {
                this.f2982_a = str;
                this.f2983_b = str2;
            }

            /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                AdTemplateWebView adTemplateWebView = C2106_b.this.f2980_a;
                if (adTemplateWebView.f2979_b == null || adTemplateWebView.f2978_a) {
                    return;
                }
                try {
                    switch (this.f2982_a) {
                        case "onLoad":
                            C2106_b.m1302_a(C2106_b.this, this.f2983_b);
                            break;
                        case "onTimeEnd":
                            C2106_b.this.f2980_a.f2979_b.mo1009_f();
                            break;
                        case "onClick":
                            C2106_b c2106_b = C2106_b.this;
                            String str = this.f2983_b;
                            c2106_b.getClass();
                            if (!TextUtil.isEmpty(str)) {
                                JSONObject jSONObject = new JSONObject(str);
                                c2106_b.f2980_a.f2979_b.mo878_a(jSONObject.optInt(PushConstants.CLICK_TYPE, 1), jSONObject);
                                break;
                            }
                            break;
                        case "playVideo":
                            C2106_b.this.f2980_a.f2979_b.mo883_d();
                            break;
                        case "pauseVideo":
                            C2106_b.this.f2980_a.f2979_b.pauseVideo();
                            break;
                        case "getVideoProgress":
                            C2106_b.this.f2980_a.f2979_b.mo876_a();
                            break;
                        case "setMuted":
                            C2106_b c2106_b2 = C2106_b.this;
                            String str2 = this.f2983_b;
                            c2106_b2.getClass();
                            c2106_b2.f2980_a.f2979_b.mo879_a(TextUtil.isEmpty(str2) ? false : new JSONObject(str2).optBoolean("muted", false));
                            break;
                        case "triggerReward":
                            C2106_b.this.f2980_a.f2979_b.mo882_c();
                            break;
                        case "checkAppInstalled":
                            C2106_b.this.f2980_a.f2979_b.mo880_b();
                            break;
                        case "checkAppDownloaded":
                            C2106_b.this.f2980_a.f2979_b.mo884_e();
                            break;
                        case "onUploadMessage":
                            C2106_b.this.f2980_a.f2979_b.mo968_a(this.f2983_b);
                            break;
                        case "handleTimeUpdate":
                            C2106_b c2106_b3 = C2106_b.this;
                            String str3 = this.f2983_b;
                            c2106_b3.getClass();
                            if (!TextUtil.isEmpty(str3)) {
                                c2106_b3.f2980_a.f2979_b.mo877_a(new JSONObject(str3).optInt("time", 0));
                                break;
                            }
                            break;
                    }
                } catch (JSONException | Exception unused) {
                }
            }
        }

        public C2106_b(AdTemplateWebView adTemplateWebView) {
            this.f2980_a = adTemplateWebView;
        }

        /* JADX INFO: renamed from: _a */
        public static void m1302_a(C2106_b c2106_b, String str) {
            c2106_b.getClass();
            try {
                JSONObject jSONObject = TextUtil.isEmpty(str) ? new JSONObject() : new JSONObject(str);
                if (jSONObject.optInt("isSuccess", 0) == 1) {
                    c2106_b.f2980_a.f2979_b.mo885_g();
                } else {
                    c2106_b.f2980_a.f2979_b.mo881_b(jSONObject.optString("error", "web模版加载失败"));
                }
            } catch (JSONException unused) {
                c2106_b.f2980_a.f2979_b.mo881_b("参数解析失败");
            }
        }

        @JavascriptInterface
        public void handleNativeMethod(String str, String str2) {
            if (this.f2980_a == null) {
                return;
            }
            this.f2981_b.post(new _a(str, str2));
        }
    }

    public AdTemplateWebView(Context context) {
        this(context, null, 0);
    }

    public AdTemplateWebView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AdTemplateWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m1301_a();
    }

    /* JADX INFO: renamed from: _a */
    public final void m1301_a() {
        requestFocus();
        getSettings().setUseWideViewPort(true);
        getSettings().setLoadWithOverviewMode(true);
        getSettings().setSupportZoom(false);
        getSettings().setBuiltInZoomControls(false);
        getSettings().setDisplayZoomControls(false);
        getSettings().setJavaScriptEnabled(true);
        getSettings().setDomStorageEnabled(true);
        getSettings().setDatabaseEnabled(true);
        getSettings().setLoadsImagesAutomatically(true);
        addJavascriptInterface(new C2106_b(this), "androidJsBridge");
        setWebViewClient(new WebViewClient() { // from class: cj.mobile.fw.widget.web.AdTemplateWebView.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
        });
        setWebChromeClient(new C2105_a());
    }

    @Override // android.webkit.WebView
    public final void destroy() {
        super.destroy();
        this.f2978_a = true;
    }

    public void setWebViewBridgeListener(_p4 _p4Var) {
        this.f2979_b = _p4Var;
    }
}
