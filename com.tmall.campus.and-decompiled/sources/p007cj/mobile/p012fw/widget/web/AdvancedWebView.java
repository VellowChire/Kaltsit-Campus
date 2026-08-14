package p007cj.mobile.p012fw.widget.web;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.ClientCertRequest;
import android.webkit.ConsoleMessage;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.HttpAuthHandler;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.MissingResourceException;

/* JADX INFO: loaded from: classes.dex */
public final class AdvancedWebView extends WebView {

    /* JADX INFO: renamed from: _a */
    public WeakReference<Activity> f2985_a;

    /* JADX INFO: renamed from: _b */
    public final LinkedList f2986_b;

    /* JADX INFO: renamed from: _c */
    public ValueCallback<Uri> f2987_c;

    /* JADX INFO: renamed from: _d */
    public ValueCallback<Uri[]> f2988_d;

    /* JADX INFO: renamed from: _e */
    public long f2989_e;

    /* JADX INFO: renamed from: _f */
    public String f2990_f;

    /* JADX INFO: renamed from: _g */
    public int f2991_g;

    /* JADX INFO: renamed from: _h */
    public WebViewClient f2992_h;

    /* JADX INFO: renamed from: _i */
    public WebChromeClient f2993_i;

    /* JADX INFO: renamed from: _j */
    public boolean f2994_j;

    /* JADX INFO: renamed from: _k */
    public String f2995_k;

    /* JADX INFO: renamed from: _l */
    public final HashMap f2996_l;

    /* JADX INFO: renamed from: _m */
    public int f2997_m;

    /* JADX INFO: renamed from: _n */
    public boolean f2998_n;

    /* JADX INFO: renamed from: _o */
    public long f2999_o;

    /* JADX INFO: renamed from: _p */
    public final Handler f3000_p;

    /* JADX INFO: renamed from: _q */
    public final RunnableC2110_c f3001_q;

    /* JADX INFO: renamed from: _r */
    public boolean f3002_r;

    /* JADX INFO: renamed from: cj.mobile.fw.widget.web.AdvancedWebView$_a */
    public class C2108_a extends WebChromeClient {
        public C2108_a() {
        }

        @Override // android.webkit.WebChromeClient
        public final Bitmap getDefaultVideoPoster() {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            return webChromeClient != null ? webChromeClient.getDefaultVideoPoster() : super.getDefaultVideoPoster();
        }

        @Override // android.webkit.WebChromeClient
        public final View getVideoLoadingProgressView() {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            return webChromeClient != null ? webChromeClient.getVideoLoadingProgressView() : super.getVideoLoadingProgressView();
        }

        @Override // android.webkit.WebChromeClient
        public final void getVisitedHistory(ValueCallback<String[]> valueCallback) {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            if (webChromeClient != null) {
                webChromeClient.getVisitedHistory(valueCallback);
            } else {
                super.getVisitedHistory(valueCallback);
            }
        }

        @Override // android.webkit.WebChromeClient
        public final void onCloseWindow(WebView webView) {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            if (webChromeClient != null) {
                webChromeClient.onCloseWindow(webView);
            } else {
                super.onCloseWindow(webView);
            }
        }

        @Override // android.webkit.WebChromeClient
        public final void onConsoleMessage(String str, int i, String str2) {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            if (webChromeClient != null) {
                webChromeClient.onConsoleMessage(str, i, str2);
            } else {
                super.onConsoleMessage(str, i, str2);
            }
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            return webChromeClient != null ? webChromeClient.onConsoleMessage(consoleMessage) : super.onConsoleMessage(consoleMessage);
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            return webChromeClient != null ? webChromeClient.onCreateWindow(webView, z, z2, message) : super.onCreateWindow(webView, z, z2, message);
        }

        @Override // android.webkit.WebChromeClient
        public final void onExceededDatabaseQuota(String str, String str2, long j, long j2, long j3, WebStorage.QuotaUpdater quotaUpdater) {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            if (webChromeClient != null) {
                webChromeClient.onExceededDatabaseQuota(str, str2, j, j2, j3, quotaUpdater);
            } else {
                super.onExceededDatabaseQuota(str, str2, j, j2, j3, quotaUpdater);
            }
        }

        @Override // android.webkit.WebChromeClient
        public final void onGeolocationPermissionsHidePrompt() {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            if (webChromeClient != null) {
                webChromeClient.onGeolocationPermissionsHidePrompt();
            } else {
                super.onGeolocationPermissionsHidePrompt();
            }
        }

        @Override // android.webkit.WebChromeClient
        public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
            AdvancedWebView advancedWebView = AdvancedWebView.this;
            if (advancedWebView.f2994_j) {
                callback.invoke(str, true, false);
                return;
            }
            WebChromeClient webChromeClient = advancedWebView.f2993_i;
            if (webChromeClient != null) {
                webChromeClient.onGeolocationPermissionsShowPrompt(str, callback);
            } else {
                super.onGeolocationPermissionsShowPrompt(str, callback);
            }
        }

        @Override // android.webkit.WebChromeClient
        public final void onHideCustomView() {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            if (webChromeClient != null) {
                webChromeClient.onHideCustomView();
            } else {
                super.onHideCustomView();
            }
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            return webChromeClient != null ? webChromeClient.onJsAlert(webView, str, str2, jsResult) : super.onJsAlert(webView, str, str2, jsResult);
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            return webChromeClient != null ? webChromeClient.onJsBeforeUnload(webView, str, str2, jsResult) : super.onJsBeforeUnload(webView, str, str2, jsResult);
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            return webChromeClient != null ? webChromeClient.onJsConfirm(webView, str, str2, jsResult) : super.onJsConfirm(webView, str, str2, jsResult);
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            return webChromeClient != null ? webChromeClient.onJsPrompt(webView, str, str2, str3, jsPromptResult) : super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onJsTimeout() {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            return webChromeClient != null ? webChromeClient.onJsTimeout() : super.onJsTimeout();
        }

        @Override // android.webkit.WebChromeClient
        public final void onPermissionRequest(PermissionRequest permissionRequest) {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            if (webChromeClient != null) {
                webChromeClient.onPermissionRequest(permissionRequest);
            } else {
                super.onPermissionRequest(permissionRequest);
            }
        }

        @Override // android.webkit.WebChromeClient
        public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            if (webChromeClient != null) {
                webChromeClient.onPermissionRequestCanceled(permissionRequest);
            } else {
                super.onPermissionRequestCanceled(permissionRequest);
            }
        }

        @Override // android.webkit.WebChromeClient
        public final void onProgressChanged(WebView webView, int i) {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            if (webChromeClient != null) {
                webChromeClient.onProgressChanged(webView, i);
            } else {
                super.onProgressChanged(webView, i);
            }
        }

        public final void onReachedMaxAppCacheSize(long j, long j2, WebStorage.QuotaUpdater quotaUpdater) {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            if (webChromeClient != null) {
                webChromeClient.onReachedMaxAppCacheSize(j, j2, quotaUpdater);
            } else {
                super.onReachedMaxAppCacheSize(j, j2, quotaUpdater);
            }
        }

        @Override // android.webkit.WebChromeClient
        public final void onReceivedIcon(WebView webView, Bitmap bitmap) {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            if (webChromeClient != null) {
                webChromeClient.onReceivedIcon(webView, bitmap);
            } else {
                super.onReceivedIcon(webView, bitmap);
            }
        }

        @Override // android.webkit.WebChromeClient
        public final void onReceivedTitle(WebView webView, String str) {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            if (webChromeClient != null) {
                webChromeClient.onReceivedTitle(webView, str);
            } else {
                super.onReceivedTitle(webView, str);
            }
        }

        @Override // android.webkit.WebChromeClient
        public final void onReceivedTouchIconUrl(WebView webView, String str, boolean z) {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            if (webChromeClient != null) {
                webChromeClient.onReceivedTouchIconUrl(webView, str, z);
            } else {
                super.onReceivedTouchIconUrl(webView, str, z);
            }
        }

        @Override // android.webkit.WebChromeClient
        public final void onRequestFocus(WebView webView) {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            if (webChromeClient != null) {
                webChromeClient.onRequestFocus(webView);
            } else {
                super.onRequestFocus(webView);
            }
        }

        @Override // android.webkit.WebChromeClient
        public final void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            if (webChromeClient != null) {
                webChromeClient.onShowCustomView(view, i, customViewCallback);
            } else {
                super.onShowCustomView(view, i, customViewCallback);
            }
        }

        @Override // android.webkit.WebChromeClient
        public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            WebChromeClient webChromeClient = AdvancedWebView.this.f2993_i;
            if (webChromeClient != null) {
                webChromeClient.onShowCustomView(view, customViewCallback);
            } else {
                super.onShowCustomView(view, customViewCallback);
            }
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            AdvancedWebView.this.m1306_a((ValueCallback<Uri>) null, valueCallback, fileChooserParams.getMode() == 1);
            return true;
        }

        public void openFileChooser(ValueCallback<Uri> valueCallback) {
            openFileChooser(valueCallback, null);
        }

        public void openFileChooser(ValueCallback<Uri> valueCallback, String str) {
            openFileChooser(valueCallback, str, null);
        }

        public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
            AdvancedWebView.this.m1306_a(valueCallback, (ValueCallback<Uri[]>) null, false);
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.widget.web.AdvancedWebView$_b */
    public class C2109_b implements DownloadListener {
        public C2109_b() {
        }

        @Override // android.webkit.DownloadListener
        public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            URLUtil.guessFileName(str, str3, str4);
            AdvancedWebView.this.getClass();
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.widget.web.AdvancedWebView$_c */
    public class RunnableC2110_c implements Runnable {
        public RunnableC2110_c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AdvancedWebView advancedWebView = AdvancedWebView.this;
            long j = advancedWebView.f2999_o + 1;
            advancedWebView.f2999_o = j;
            if (advancedWebView.f2998_n && j == 2) {
                advancedWebView.f2998_n = false;
                advancedWebView.f3000_p.removeCallbacks(this);
                AdvancedWebView.this.getClass();
            } else {
                long jUptimeMillis = SystemClock.uptimeMillis();
                long j2 = (1000 - (jUptimeMillis % 1000)) + jUptimeMillis;
                AdvancedWebView advancedWebView2 = AdvancedWebView.this;
                advancedWebView2.f3000_p.postAtTime(advancedWebView2.f3001_q, j2);
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.widget.web.AdvancedWebView$_d */
    public interface InterfaceC2111_d {
        /* JADX INFO: renamed from: _a */
        void m1309_a();

        /* JADX INFO: renamed from: _b */
        void m1310_b();
    }

    public AdvancedWebView(Context context) {
        super(context);
        this.f2986_b = new LinkedList();
        this.f2991_g = 51426;
        this.f2995_k = "*/*";
        this.f2996_l = new HashMap();
        this.f2997_m = 0;
        this.f3000_p = new Handler();
        this.f3001_q = new RunnableC2110_c();
        this.f3002_r = true;
        m1305_a(context);
    }

    /* JADX INFO: renamed from: _a */
    public static String m1303_a(String str) {
        return new String(Base64.decode(str, 0), "UTF-8");
    }

    private int getBackwardSize() {
        try {
            WebBackForwardList webBackForwardListCopyBackForwardList = copyBackForwardList();
            if (webBackForwardListCopyBackForwardList != null) {
                return webBackForwardListCopyBackForwardList.getSize();
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String getLanguageIso3() {
        try {
            return Locale.getDefault().getISO3Language().toLowerCase(Locale.US);
        } catch (MissingResourceException unused) {
            return "eng";
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0057, code lost:
    
        r4 = null;
     */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1304_a(int i, int i2, Intent intent) {
        Uri[] uriArr;
        int i3;
        if (i == this.f2991_g) {
            if (i2 != -1) {
                ValueCallback<Uri> valueCallback = this.f2987_c;
                if (valueCallback != null) {
                    valueCallback.onReceiveValue(null);
                    this.f2987_c = null;
                    return;
                }
                ValueCallback<Uri[]> valueCallback2 = this.f2988_d;
                if (valueCallback2 != null) {
                    valueCallback2.onReceiveValue(null);
                    this.f2988_d = null;
                }
                return;
            }
            if (intent != null) {
                ValueCallback<Uri> valueCallback3 = this.f2987_c;
                if (valueCallback3 != null) {
                    valueCallback3.onReceiveValue(intent.getData());
                    this.f2987_c = null;
                    return;
                }
                if (this.f2988_d != null) {
                    try {
                    } catch (Exception unused) {
                        uriArr = null;
                    }
                    if (intent.getDataString() != null) {
                        uriArr = new Uri[]{Uri.parse(intent.getDataString())};
                    } else if (intent.getClipData() != null) {
                        int itemCount = intent.getClipData().getItemCount();
                        Uri[] uriArr2 = new Uri[itemCount];
                        for (i3 = 0; i3 < itemCount; i3++) {
                            try {
                                uriArr2[i3] = intent.getClipData().getItemAt(i3).getUri();
                            } catch (Exception unused2) {
                            }
                        }
                        uriArr = uriArr2;
                    } else {
                        uriArr = null;
                    }
                    this.f2988_d.onReceiveValue(uriArr);
                    this.f2988_d = null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m1305_a(Context context) {
        if (isInEditMode()) {
            return;
        }
        if (context instanceof Activity) {
            this.f2985_a = new WeakReference<>((Activity) context);
        }
        this.f2990_f = getLanguageIso3();
        setFocusable(true);
        setFocusableInTouchMode(true);
        setSaveEnabled(true);
        String path = context.getFilesDir().getPath();
        StringBuilder sb = new StringBuilder();
        sb.append(path.substring(0, path.lastIndexOf("/")));
        sb.append("/databases");
        WebSettings settings = getSettings();
        settings.setUserAgentString(settings.getUserAgentString());
        settings.setBuiltInZoomControls(false);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setMixedContentMode(0);
        setThirdPartyCookiesEnabled(true);
        super.setWebChromeClient(new C2108_a());
        super.setWebViewClient(new WebViewClient() { // from class: cj.mobile.fw.widget.web.AdvancedWebView.2
            @Override // android.webkit.WebViewClient
            public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
                WebViewClient webViewClient = AdvancedWebView.this.f2992_h;
                if (webViewClient != null) {
                    webViewClient.doUpdateVisitedHistory(webView, str, z);
                } else {
                    super.doUpdateVisitedHistory(webView, str, z);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onFormResubmission(WebView webView, Message message, Message message2) {
                WebViewClient webViewClient = AdvancedWebView.this.f2992_h;
                if (webViewClient != null) {
                    webViewClient.onFormResubmission(webView, message, message2);
                } else {
                    super.onFormResubmission(webView, message, message2);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onLoadResource(WebView webView, String str) {
                AdvancedWebView.this.getClass();
                WebViewClient webViewClient = AdvancedWebView.this.f2992_h;
                if (webViewClient != null) {
                    webViewClient.onLoadResource(webView, str);
                } else {
                    super.onLoadResource(webView, str);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                if (AdvancedWebView.this.f2989_e + 500 < System.currentTimeMillis()) {
                    AdvancedWebView.this.getClass();
                }
                WebViewClient webViewClient = AdvancedWebView.this.f2992_h;
                if (webViewClient != null) {
                    webViewClient.onPageFinished(webView, str);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                if (AdvancedWebView.this.f2989_e + 500 < System.currentTimeMillis()) {
                    AdvancedWebView.this.getClass();
                }
                WebViewClient webViewClient = AdvancedWebView.this.f2992_h;
                if (webViewClient != null) {
                    webViewClient.onPageStarted(webView, str, bitmap);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
                WebViewClient webViewClient = AdvancedWebView.this.f2992_h;
                if (webViewClient != null) {
                    webViewClient.onReceivedClientCertRequest(webView, clientCertRequest);
                } else {
                    super.onReceivedClientCertRequest(webView, clientCertRequest);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i, String str, String str2) {
                AdvancedWebView advancedWebView = AdvancedWebView.this;
                advancedWebView.getClass();
                advancedWebView.f2989_e = System.currentTimeMillis();
                AdvancedWebView.this.getClass();
                WebViewClient webViewClient = AdvancedWebView.this.f2992_h;
                if (webViewClient != null) {
                    webViewClient.onReceivedError(webView, i, str, str2);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
                WebViewClient webViewClient = AdvancedWebView.this.f2992_h;
                if (webViewClient != null) {
                    webViewClient.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
                } else {
                    super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
                WebViewClient webViewClient = AdvancedWebView.this.f2992_h;
                if (webViewClient != null) {
                    webViewClient.onReceivedLoginRequest(webView, str, str2, str3);
                } else {
                    super.onReceivedLoginRequest(webView, str, str2, str3);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onScaleChanged(WebView webView, float f, float f2) {
                WebViewClient webViewClient = AdvancedWebView.this.f2992_h;
                if (webViewClient != null) {
                    webViewClient.onScaleChanged(webView, f, f2);
                } else {
                    super.onScaleChanged(webView, f, f2);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
                WebViewClient webViewClient = AdvancedWebView.this.f2992_h;
                if (webViewClient != null) {
                    webViewClient.onUnhandledKeyEvent(webView, keyEvent);
                } else {
                    super.onUnhandledKeyEvent(webView, keyEvent);
                }
            }

            @Override // android.webkit.WebViewClient
            public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                WebViewClient webViewClient = AdvancedWebView.this.f2992_h;
                return webViewClient != null ? webViewClient.shouldInterceptRequest(webView, webResourceRequest) : super.shouldInterceptRequest(webView, webResourceRequest);
            }

            @Override // android.webkit.WebViewClient
            public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                WebViewClient webViewClient = AdvancedWebView.this.f2992_h;
                return webViewClient != null ? webViewClient.shouldInterceptRequest(webView, str) : super.shouldInterceptRequest(webView, str);
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
                WebViewClient webViewClient = AdvancedWebView.this.f2992_h;
                return webViewClient != null ? webViewClient.shouldOverrideKeyEvent(webView, keyEvent) : super.shouldOverrideKeyEvent(webView, keyEvent);
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                AdvancedWebView advancedWebView = AdvancedWebView.this;
                if (!advancedWebView.f2986_b.isEmpty()) {
                    String host = Uri.parse(str).getHost();
                    for (String str2 : advancedWebView.f2986_b) {
                        if (!host.equals(str2)) {
                            if (host.endsWith("." + str2)) {
                            }
                        }
                    }
                    AdvancedWebView.this.getClass();
                    return true;
                }
                WebViewClient webViewClient = AdvancedWebView.this.f2992_h;
                if (webViewClient != null && webViewClient.shouldOverrideUrlLoading(webView, str)) {
                    return true;
                }
                if (str.startsWith("https") || str.startsWith("http")) {
                    webView.loadUrl(str);
                    return false;
                }
                try {
                    if (AdvancedWebView.this.getContext() != null) {
                        AdvancedWebView.this.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                    }
                } catch (ActivityNotFoundException | Exception unused) {
                }
                return true;
            }
        });
        setDownloadListener(new C2109_b());
    }

    /* JADX INFO: renamed from: _a */
    public final void m1306_a(ValueCallback<Uri> valueCallback, ValueCallback<Uri[]> valueCallback2, boolean z) {
        ValueCallback<Uri> valueCallback3 = this.f2987_c;
        if (valueCallback3 != null) {
            valueCallback3.onReceiveValue(null);
        }
        this.f2987_c = valueCallback;
        ValueCallback<Uri[]> valueCallback4 = this.f2988_d;
        if (valueCallback4 != null) {
            valueCallback4.onReceiveValue(null);
        }
        this.f2988_d = valueCallback2;
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        if (z) {
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        intent.setType(this.f2995_k);
        try {
            WeakReference<Activity> weakReference = this.f2985_a;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f2985_a.get().startActivityForResult(Intent.createChooser(intent, getFileUploadPromptLabel()), this.f2991_g);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: _a */
    public final boolean m1307_a() {
        int backwardSize = getBackwardSize();
        int i = this.f2997_m;
        boolean z = true;
        if ((backwardSize != i || (backwardSize != 1 && backwardSize != 2)) && i - backwardSize < 1) {
            z = false;
        }
        this.f2997_m = backwardSize;
        return z;
    }

    /* JADX INFO: renamed from: _b */
    public final boolean m1308_b() {
        boolean z = false;
        try {
            try {
                if (!canGoBack()) {
                    return true;
                }
                if (m1307_a()) {
                    return true;
                }
                try {
                    goBack();
                } catch (Exception unused) {
                }
                return false;
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
            if (canGoBack()) {
                goBack();
                z = true;
            }
        }
        return !z;
    }

    public String getFileUploadPromptLabel() {
        try {
            return this.f2990_f.equals("zho") ? m1303_a("6YCJ5oup5LiA5Liq5paH5Lu2") : this.f2990_f.equals("spa") ? m1303_a("RWxpamEgdW4gYXJjaGl2bw==") : this.f2990_f.equals("hin") ? m1303_a("4KSP4KSVIOCkq+CkvOCkvuCkh+CksiDgpJrgpYHgpKjgpYfgpII=") : this.f2990_f.equals("ben") ? m1303_a("4KaP4KaV4Kaf4Ka/IOCmq+CmvuCmh+CmsiDgpqjgpr/gprDgp43gpqzgpr7gpprgpqg=") : this.f2990_f.equals("ara") ? m1303_a("2KfYrtiq2YrYp9ixINmF2YTZgSDZiNin2K3Yrw==") : this.f2990_f.equals("por") ? m1303_a("RXNjb2xoYSB1bSBhcnF1aXZv") : this.f2990_f.equals("rus") ? m1303_a("0JLRi9Cx0LXRgNC40YLQtSDQvtC00LjQvSDRhNCw0LnQuw==") : this.f2990_f.equals("jpn") ? m1303_a("MeODleOCoeOCpOODq+OCkumBuOaKnuOBl+OBpuOBj+OBoOOBleOBhA==") : this.f2990_f.equals("pan") ? m1303_a("4KiH4Kmx4KiVIOCoq+CovuCoh+CosiDgqJrgqYHgqKPgqYs=") : this.f2990_f.equals("deu") ? m1303_a("V8OkaGxlIGVpbmUgRGF0ZWk=") : this.f2990_f.equals("jav") ? m1303_a("UGlsaWggc2lqaSBiZXJrYXM=") : this.f2990_f.equals("msa") ? m1303_a("UGlsaWggc2F0dSBmYWls") : this.f2990_f.equals(MUSConstants.TEL) ? m1303_a("4LCS4LCVIOCwq+CxhuCxluCwsuCxjeCwqOCxgSDgsI7gsILgsJrgsYHgsJXgsYvgsILgsKHgsL8=") : this.f2990_f.equals("vie") ? m1303_a("Q2jhu41uIG3hu5l0IHThuq1wIHRpbg==") : this.f2990_f.equals("kor") ? m1303_a("7ZWY64KY7J2YIO2MjOydvOydhCDshKDtg50=") : this.f2990_f.equals("fra") ? m1303_a("Q2hvaXNpc3NleiB1biBmaWNoaWVy") : this.f2990_f.equals("mar") ? m1303_a("4KSr4KS+4KSH4KSyIOCkqOCkv+CkteCkoeCkvg==") : this.f2990_f.equals("tam") ? m1303_a("4K6S4K6w4K+BIOCuleCvh+CuvuCuquCvjeCuquCviCDgrqTgr4fgrrDgr43grrXgr4E=") : this.f2990_f.equals("urd") ? m1303_a("2KfbjNqpINmB2KfYptmEINmF24zauiDYs9uSINin2YbYqtiu2KfYqCDaqdix24zaug==") : this.f2990_f.equals("fas") ? m1303_a("2LHYpyDYp9mG2KrYrtin2Kgg2qnZhtuM2K8g24zaqSDZgdin24zZhA==") : this.f2990_f.equals("tur") ? m1303_a("QmlyIGRvc3lhIHNlw6dpbg==") : this.f2990_f.equals("ita") ? m1303_a("U2NlZ2xpIHVuIGZpbGU=") : this.f2990_f.equals("tha") ? m1303_a("4LmA4Lil4Li34Lit4LiB4LmE4Lif4Lil4LmM4Lir4LiZ4Li24LmI4LiH") : this.f2990_f.equals("guj") ? m1303_a("4KqP4KqVIOCqq+CqvuCqh+CqsuCqqOCrhyDgqqrgqrjgqoLgqqY=") : "Choose a file";
        } catch (Exception unused) {
            return "Choose a file";
        }
    }

    public List<String> getPermittedHostnames() {
        return this.f2986_b;
    }

    @Override // android.webkit.WebView
    public final void loadUrl(String str) {
        if (this.f2996_l.isEmpty()) {
            super.loadUrl(str);
        } else {
            super.loadUrl(str, this.f2996_l);
        }
    }

    @Override // android.webkit.WebView
    public final void loadUrl(String str, Map<String, String> map) {
        if (map == null) {
            map = this.f2996_l;
        } else if (this.f2996_l.size() > 0) {
            map.putAll(this.f2996_l);
        }
        super.loadUrl(str, map);
    }

    @Override // android.webkit.WebView
    public final void onPause() {
        pauseTimers();
        super.onPause();
    }

    @Override // android.webkit.WebView
    public final void onResume() {
        super.onResume();
        resumeTimers();
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        Math.abs(i4 - i2);
    }

    public void setCanScrollListener(boolean z) {
        this.f3002_r = z;
    }

    public void setCookiesEnabled(boolean z) {
        CookieManager.getInstance().setAcceptCookie(z);
    }

    public void setDesktopMode(boolean z) {
        WebSettings settings = getSettings();
        String userAgentString = settings.getUserAgentString();
        settings.setUserAgentString(z ? userAgentString.replace("Mobile", "eliboM").replace(MUSConfig.ANDROID, "diordnA") : userAgentString.replace("eliboM", "Mobile").replace("diordnA", MUSConfig.ANDROID));
        settings.setUseWideViewPort(z);
        settings.setLoadWithOverviewMode(z);
        settings.setSupportZoom(z);
        settings.setBuiltInZoomControls(z);
    }

    public void setGeolocationEnabled(boolean z) {
        if (z) {
            getSettings().setJavaScriptEnabled(true);
            getSettings().setGeolocationEnabled(true);
            WeakReference<Activity> weakReference = this.f2985_a;
            if (weakReference != null && weakReference.get() != null) {
                getSettings().setGeolocationDatabasePath(this.f2985_a.get().getFilesDir().getPath());
            }
        }
        this.f2994_j = z;
    }

    public void setMixedContentAllowed(boolean z) {
        getSettings().setMixedContentMode(!z ? 1 : 0);
    }

    public void setScrollListener(InterfaceC2111_d interfaceC2111_d) {
    }

    public void setThirdPartyCookiesEnabled(boolean z) {
        CookieManager.getInstance().setAcceptThirdPartyCookies(this, z);
    }

    public void setUploadableFileTypes(String str) {
        this.f2995_k = str;
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        this.f2993_i = webChromeClient;
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        this.f2992_h = webViewClient;
    }
}
