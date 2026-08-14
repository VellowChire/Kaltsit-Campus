package com.byazt.p827zz;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Paint;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.byazt.lrx.C8862a;
import com.byazt.lrx.SSWebView;
import com.byazt.p505ln.C8811fo;
import com.byazt.p542nh.C9141vf;
import com.byazt.p542nh.InterfaceC9138a;
import com.byazt.p542nh.InterfaceC9139dt;
import com.byazt.p542nh.InterfaceC9140t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.push.constant.RemoteMessageConst;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_OPEN_VIDEO_FIRST, 1768})
public class WebViewImpl extends BaseWebView implements InterfaceC9139dt {

    /* JADX INFO: renamed from: gn */
    public static boolean f51579gn = false;

    /* JADX INFO: renamed from: n */
    public Map<String, AbstractC11322vf> f51580n;

    /* JADX INFO: renamed from: r */
    public volatile boolean f51581r;

    /* JADX INFO: renamed from: s */
    public final InterfaceC9138a f51582s;

    /* JADX INFO: renamed from: t */
    private void m55125t(Context context) {
    }

    /* JADX INFO: renamed from: vf */
    private static Context m55131vf(Context context) {
        return context;
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public View getView() {
        return this;
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public WebView getWebView() {
        return this;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    public WebViewImpl(InterfaceC9138a interfaceC9138a, Context context) {
        super(m55131vf(context));
        this.f51581r = false;
        this.f51582s = interfaceC9138a;
        m55102a(context);
    }

    public WebViewImpl(InterfaceC9138a interfaceC9138a, Context context, AttributeSet attributeSet) {
        super(m55131vf(context), attributeSet);
        this.f51581r = false;
        this.f51582s = interfaceC9138a;
        m55102a(context);
    }

    public WebViewImpl(InterfaceC9138a interfaceC9138a, Context context, AttributeSet attributeSet, int i) {
        super(m55131vf(context), attributeSet, i);
        this.f51581r = false;
        this.f51582s = interfaceC9138a;
        m55102a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m55102a(Context context) {
        m55125t(context);
        m55109dt();
        m55124t();
    }

    @Override // com.byazt.p827zz.BaseWebView
    public Map<String, AbstractC11322vf> getJavascriptInterfaces() {
        return this.f51580n;
    }

    @Override // com.byazt.p827zz.BaseWebView
    public C8862a getClient() {
        return this.f51450a;
    }

    @Override // com.byazt.p827zz.BaseWebView
    public WebChromeClient getChromeClient() {
        return this.f51470t;
    }

    @Override // com.byazt.p827zz.BaseWebView
    /* JADX INFO: renamed from: a */
    public void mo55080a() {
        super.mo55080a();
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.1
            @Override // java.lang.Runnable
            @SuppressLint({"[ByDesign3.3]AvoidContentOrFileExecuteJS", "SetJavaScriptEnabled"})
            public void run() {
                try {
                    WebSettings settings = WebViewImpl.this.getSettings();
                    WebViewImpl.this.removeAllViews();
                    WebViewImpl.this.stopLoading();
                    WebViewImpl.this.setWebChromeClient(null);
                    WebViewImpl.this.setWebViewClient(null);
                    WebViewImpl.this.setDownloadListener(null);
                    settings.setJavaScriptEnabled(true);
                    settings.setAppCacheEnabled(false);
                    settings.setSupportZoom(false);
                    settings.setUseWideViewPort(true);
                    settings.setJavaScriptCanOpenWindowsAutomatically(true);
                    settings.setDomStorageEnabled(true);
                    settings.setBuiltInZoomControls(false);
                    settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
                    settings.setLoadWithOverviewMode(false);
                    settings.setDefaultTextEncodingName("UTF-8");
                    settings.setDefaultFontSize(16);
                    if (WebViewImpl.this.f51580n != null) {
                        Iterator it = WebViewImpl.this.f51580n.keySet().iterator();
                        while (it.hasNext()) {
                            WebViewImpl.this.removeJavascriptInterface((String) it.next());
                        }
                        WebViewImpl.this.f51580n = null;
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.p542nh.InterfaceC9139dt
    public void setNetworkAvailable(final boolean z) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.12
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.f51477yz = Boolean.valueOf(z);
                    WebViewImpl.super.setNetworkAvailable(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView
    @TargetApi(19)
    public void loadUrl(final String str, final Map<String, String> map) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.23
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.setJavaScriptEnabled(str);
                    WebViewImpl.super.loadUrl(str, map);
                    C8862a c8862a = WebViewImpl.this.f51450a;
                    if (c8862a != null) {
                        c8862a.m41262vf(str);
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.p542nh.InterfaceC9139dt
    public void loadUrl(final String str) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.34
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.setJavaScriptEnabled(str);
                    WebViewImpl.super.loadUrl(str);
                    C8862a c8862a = WebViewImpl.this.f51450a;
                    if (c8862a != null) {
                        c8862a.m41262vf(str);
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView
    public void postUrl(final String str, final byte[] bArr) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.45
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.setJavaScriptEnabled(str);
                    WebViewImpl.super.postUrl(str, bArr);
                    C8862a c8862a = WebViewImpl.this.f51450a;
                    if (c8862a != null) {
                        c8862a.m41262vf(str);
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView
    public void loadData(final String str, final String str2, final String str3) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.56
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.loadData(str, str2, str3);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(final String str, final String str2, final String str3, final String str4, final String str5) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.58
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.setJavaScriptEnabled(str);
                    WebViewImpl.super.loadDataWithBaseURL(str, str2, str3, str4, str5);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView
    public void stopLoading() {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.59
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.stopLoading();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView
    public void reload() {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.60
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.reload();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.p542nh.InterfaceC9139dt
    public boolean canGoBack() {
        if (!m55084vf()) {
            return false;
        }
        try {
            return super.canGoBack();
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // android.webkit.WebView, com.byazt.p542nh.InterfaceC9139dt
    public void goBack() {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.goBack();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView
    public boolean canGoForward() {
        try {
            return super.canGoForward();
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // android.webkit.WebView
    public void goForward() {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.goForward();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.p542nh.InterfaceC9139dt
    public void onResume() {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.4
            @Override // java.lang.Runnable
            public void run() {
                WebViewImpl.super.onResume();
            }
        });
    }

    @Override // android.webkit.WebView
    public boolean canGoBackOrForward(int i) {
        try {
            return super.canGoBackOrForward(i);
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // android.webkit.WebView
    public void goBackOrForward(final int i) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.goBackOrForward(i);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.p542nh.InterfaceC9139dt
    public String getUrl() {
        if (m55084vf()) {
            try {
                return super.getUrl();
            } catch (Throwable unused) {
            }
        }
        C8862a c8862a = this.f51450a;
        if (c8862a != null) {
            return c8862a.m41260a();
        }
        return null;
    }

    @Override // android.webkit.WebView, com.byazt.p542nh.InterfaceC9139dt
    public int getProgress() {
        if (m55084vf()) {
            try {
                return super.getProgress();
            } catch (Throwable unused) {
                return 100;
            }
        }
        final Object obj = new Object();
        final int[] iArr = {-1};
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.6
            @Override // java.lang.Runnable
            public void run() {
                iArr[0] = WebViewImpl.super.getProgress();
                synchronized (obj) {
                    obj.notifyAll();
                }
            }
        });
        try {
            if (iArr[0] < 0) {
                synchronized (obj) {
                    obj.wait(5000L);
                }
            }
        } catch (InterruptedException unused2) {
        }
        return iArr[0];
    }

    @Override // android.webkit.WebView, com.byazt.p542nh.InterfaceC9139dt
    public int getContentHeight() {
        if (m55084vf()) {
            try {
                return super.getContentHeight();
            } catch (Throwable unused) {
                return 1;
            }
        }
        final Object obj = new Object();
        final int[] iArr = {-1};
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.7
            @Override // java.lang.Runnable
            public void run() {
                iArr[0] = WebViewImpl.super.getContentHeight();
                synchronized (obj) {
                    obj.notifyAll();
                }
            }
        });
        try {
            if (iArr[0] < 0) {
                synchronized (obj) {
                    obj.wait(5000L);
                }
            }
        } catch (InterruptedException unused2) {
        }
        return iArr[0];
    }

    @Override // android.webkit.WebView, com.byazt.p542nh.InterfaceC9139dt
    public void clearCache(final boolean z) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.8
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.clearCache(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView
    public void clearFormData() {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.clearFormData();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.p542nh.InterfaceC9139dt
    public void clearHistory() {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.10
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.clearHistory();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.p542nh.InterfaceC9139dt
    public void setWebViewClient(final WebViewClient webViewClient) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.11
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewClient webViewClientM41261vf = webViewClient;
                    if (webViewClientM41261vf == null) {
                        webViewClientM41261vf = new SSWebView.C8861vf();
                    } else if (webViewClientM41261vf instanceof C8862a) {
                        webViewClientM41261vf = ((C8862a) webViewClientM41261vf).m41261vf();
                    }
                    WebViewImpl.this.f51450a = new C8862a(webViewClientM41261vf);
                    WebViewImpl webViewImpl = WebViewImpl.this;
                    WebViewImpl.super.setWebViewClient(webViewImpl.f51450a);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.p542nh.InterfaceC9139dt
    public void setDownloadListener(final DownloadListener downloadListener) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.13
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl webViewImpl = WebViewImpl.this;
                    DownloadListener downloadListener2 = downloadListener;
                    webViewImpl.f51454dt = downloadListener2;
                    WebViewImpl.super.setDownloadListener(downloadListener2);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.p542nh.InterfaceC9139dt
    public void setWebChromeClient(final WebChromeClient webChromeClient) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.14
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl webViewImpl = WebViewImpl.this;
                    WebChromeClient webChromeClient2 = webChromeClient;
                    webViewImpl.f51470t = webChromeClient2;
                    WebViewImpl.super.setWebChromeClient(webChromeClient2);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, android.view.View, com.byazt.p542nh.InterfaceC9139dt
    public void setBackgroundColor(final int i) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.15
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.f51459i = Integer.valueOf(i);
                    WebViewImpl.super.setBackgroundColor(i);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, android.view.View, com.byazt.p542nh.InterfaceC9139dt
    public void computeScroll() {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.16
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.computeScroll();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, android.view.View, com.byazt.p542nh.InterfaceC9139dt
    public void setLayerType(final int i, final Paint paint) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.17
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.setLayerType(i, paint);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, android.view.View, com.byazt.p542nh.InterfaceC9139dt
    public void setOverScrollMode(final int i) {
        super.setOverScrollMode(i);
        C8811fo.m40998a().post(new Runnable() { // from class: com.byazt.zz.WebViewImpl.18
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.setOverScrollMode(i);
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: t */
    private void m55124t() {
        try {
            removeJavascriptInterface("searchBoxJavaBridge_");
            removeJavascriptInterface("accessibility");
            removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable unused) {
        }
    }

    @Override // android.webkit.WebView, com.byazt.p542nh.InterfaceC9139dt
    @SuppressLint({"JavascriptInterface"})
    public void addJavascriptInterface(final Object obj, final String str) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.19
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (WebViewImpl.this.f51580n == null) {
                        WebViewImpl.this.f51580n = new HashMap();
                    }
                    C11321a c11321a = new C11321a(obj, str, WebViewImpl.this.f51582s, WebViewImpl.this);
                    WebViewImpl.this.hashCode();
                    WebViewImpl.super.addJavascriptInterface(c11321a, str);
                    WebViewImpl.this.f51580n.put(str, c11321a);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setJavaScriptEnabled(final boolean z) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.20
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.f51471td = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setJavaScriptEnabled(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setDisplayZoomControls(final boolean z) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.21
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.f51475ww = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setDisplayZoomControls(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setCacheMode(final int i) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.22
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.f51468pw = Integer.valueOf(i);
                    WebViewImpl.this.getSettings().setCacheMode(i);
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: dt */
    private void m55109dt() {
        try {
            WebSettings settings = getSettings();
            if (settings != null) {
                settings.setSavePassword(false);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setJavaScriptEnabled(String str) {
        WebSettings settings;
        try {
            if (TextUtils.isEmpty(str) || (settings = getSettings()) == null || f51579gn) {
                return;
            }
            if (Uri.parse(str).getScheme().equals(FileSchemeHandler.SCHEME)) {
                settings.setJavaScriptEnabled(false);
            } else {
                settings.setJavaScriptEnabled(true);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.webkit.WebView, com.byazt.p542nh.InterfaceC9139dt
    public void onPause() {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.24
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.onPause();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public String getUserAgentString() {
        if (m55084vf()) {
            try {
                return getSettings().getUserAgentString();
            } catch (Throwable unused) {
                return "";
            }
        }
        final Object obj = new Object();
        final String[] strArr = {""};
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.25
            @Override // java.lang.Runnable
            public void run() {
                strArr[0] = WebViewImpl.this.getSettings().getUserAgentString();
                synchronized (obj) {
                    obj.notifyAll();
                }
            }
        });
        try {
            String str = strArr[0];
            if (str == null || str.length() == 0) {
                synchronized (obj) {
                    obj.wait(5000L);
                }
            }
        } catch (InterruptedException unused2) {
        }
        return strArr[0];
    }

    @Override // android.webkit.WebView, com.byazt.p542nh.InterfaceC9139dt
    public void evaluateJavascript(final String str, final ValueCallback<String> valueCallback) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.26
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.evaluateJavascript(str, valueCallback);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p827zz.BaseWebView, android.webkit.WebView
    public void destroy() {
        if (this.f51581r) {
            return;
        }
        C9141vf.m42906vf(this);
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.27
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (WebViewImpl.this.f51581r) {
                        return;
                    }
                    WebViewImpl.this.mo55080a();
                    if (WebViewImpl.this.f51580n != null) {
                        Iterator it = WebViewImpl.this.f51580n.keySet().iterator();
                        while (it.hasNext()) {
                            WebViewImpl.super.removeJavascriptInterface((String) it.next());
                        }
                        WebViewImpl.this.f51580n = null;
                    }
                    WebViewImpl.super.destroy();
                    WebViewImpl.this.hashCode();
                    WebViewImpl.this.f51582s.hashCode();
                    WebViewImpl.this.f51581r = true;
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.p542nh.InterfaceC9139dt
    public void removeJavascriptInterface(final String str) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.28
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (WebViewImpl.this.f51581r) {
                        return;
                    }
                    WebViewImpl.this.hashCode();
                    WebViewImpl.super.removeJavascriptInterface(str);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setAppCacheEnabled(final boolean z) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.29
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.f51455e = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setAppCacheEnabled(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setSupportZoom(final boolean z) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.30
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.f51452cp = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setSupportZoom(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setUseWideViewPort(final boolean z) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.31
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.f51467p = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setUseWideViewPort(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setJavaScriptCanOpenWindowsAutomatically(final boolean z) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.32
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.f51466ot = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setJavaScriptCanOpenWindowsAutomatically(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setDomStorageEnabled(final boolean z) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.33
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.f51451c = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setDomStorageEnabled(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setBuiltInZoomControls(final boolean z) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.35
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.f51472tn = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setBuiltInZoomControls(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setLayoutAlgorithm(final WebSettings.LayoutAlgorithm layoutAlgorithm) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.36
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl webViewImpl = WebViewImpl.this;
                    webViewImpl.f51460jq = layoutAlgorithm;
                    webViewImpl.getSettings().setLayoutAlgorithm(layoutAlgorithm);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setLoadWithOverviewMode(final boolean z) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.37
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.f51453cz = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setLoadWithOverviewMode(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setUserAgentString(final String str) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.38
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.getSettings().setUserAgentString(str);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setDefaultTextEncodingName(final String str) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.39
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl webViewImpl = WebViewImpl.this;
                    webViewImpl.f51469qa = str;
                    webViewImpl.getSettings().setDefaultTextEncodingName(str);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setDefaultFontSize(final int i) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.40
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.f51463lg = Integer.valueOf(i);
                    WebViewImpl.this.getSettings().setDefaultFontSize(i);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setMixedContentMode(final int i) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.41
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.f51458h = Integer.valueOf(i);
                    WebViewImpl.this.getSettings().setMixedContentMode(i);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setDatabaseEnabled(final boolean z) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.42
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.f51461ju = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setDatabaseEnabled(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.view.View, com.byazt.p542nh.InterfaceC9139dt
    public void setVisibility(final int i) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.43
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.setVisibility(i);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.view.View, com.byazt.p542nh.InterfaceC9139dt
    public void setAlpha(final float f) {
        super.setAlpha(f);
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.44
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.setAlpha(f);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setAllowFileAccess(final boolean z) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.46
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.f51462l = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setAllowFileAccess(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.p542nh.InterfaceC9139dt
    public void clearView() {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.47
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.clearView();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.p542nh.InterfaceC9139dt
    public void pauseTimers() {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.48
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.pauseTimers();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.webkit.WebView, com.byazt.p542nh.InterfaceC9139dt
    public void resumeTimers() {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.49
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.resumeTimers();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.view.ViewGroup, com.byazt.p542nh.InterfaceC9139dt
    public void removeAllViews() {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.50
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.super.removeAllViews();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setBlockNetworkImage(final boolean z) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.51
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.f51478z = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setBlockNetworkImage(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setAllowFileAccessFromFileURLs(final boolean z) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.52
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.f51456fo = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setAllowFileAccessFromFileURLs(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setAllowUniversalAccessFromFileURLs(final boolean z) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.53
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.f51457g = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setAllowUniversalAccessFromFileURLs(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setSavePassword(final boolean z) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.54
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.f51476y = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setSavePassword(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    public void setMediaPlaybackRequiresUserGesture(final boolean z) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.55
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl.this.f51465mj = Boolean.valueOf(z);
                    WebViewImpl.this.getSettings().setMediaPlaybackRequiresUserGesture(z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.view.View, com.byazt.p542nh.InterfaceC9139dt
    public void setOnScrollChangeListener(final View.OnScrollChangeListener onScrollChangeListener) {
        m55082vf(new Runnable() { // from class: com.byazt.zz.WebViewImpl.57
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WebViewImpl webViewImpl = WebViewImpl.this;
                    View.OnScrollChangeListener onScrollChangeListener2 = onScrollChangeListener;
                    webViewImpl.f51474w = onScrollChangeListener2;
                    WebViewImpl.super.setOnScrollChangeListener(onScrollChangeListener2);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.byazt.p542nh.InterfaceC9139dt
    /* JADX INFO: renamed from: vf */
    public void mo42902vf(String str, String str2, Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("event", str2);
            jSONObject.putOpt(RemoteMessageConst.MessageBody.PARAM, obj);
            m55081a(str, "csjEventListener", jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.byazt.p542nh.InterfaceC9140t
    public void setTouchEventListener(InterfaceC9140t.vf vfVar) {
        this.f51464mg = vfVar;
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Pair<Boolean, Boolean> pairMo40374vf;
        InterfaceC9140t.vf vfVar = this.f51464mg;
        if (vfVar != null && (pairMo40374vf = vfVar.mo40374vf(this, motionEvent)) != null && ((Boolean) pairMo40374vf.first).booleanValue()) {
            return ((Boolean) pairMo40374vf.second).booleanValue();
        }
        return super.onTouchEvent(motionEvent);
    }
}
