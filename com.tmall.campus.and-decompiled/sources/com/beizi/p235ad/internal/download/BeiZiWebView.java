package com.beizi.p235ad.internal.download;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.beizi.fusion.AbstractC6586so;
import com.beizi.fusion.C6076b4;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes.dex */
public class BeiZiWebView extends WebView {

    /* JADX INFO: renamed from: a */
    private Map f22154a;

    /* JADX INFO: renamed from: b */
    private boolean f22155b;

    /* JADX INFO: renamed from: c */
    private boolean f22156c;

    /* JADX INFO: renamed from: d */
    private String f22157d;

    /* JADX INFO: renamed from: e */
    private String f22158e;

    /* JADX INFO: renamed from: f */
    private boolean f22159f;

    /* JADX INFO: renamed from: g */
    private boolean f22160g;

    /* JADX INFO: renamed from: h */
    private boolean f22161h;

    /* JADX INFO: renamed from: com.beizi.ad.internal.download.BeiZiWebView$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnTouchListenerC5894b implements View.OnTouchListener {
        public ViewOnTouchListenerC5894b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            BeiZiWebView.this.f22160g = true;
            return false;
        }
    }

    public BeiZiWebView(Context context) {
        super(context);
        m18946a();
    }

    /* JADX INFO: renamed from: c */
    private void m18954c() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setBuiltInZoomControls(false);
        settings.setEnableSmoothTransition(true);
        settings.setLightTouchEnabled(false);
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setLoadsImagesAutomatically(true);
        settings.setSavePassword(false);
        settings.setSupportZoom(false);
        settings.setUseWideViewPort(false);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setMixedContentMode(0);
        WebView.setWebContentsDebuggingEnabled(false);
        settings.setCacheMode(-1);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setGeolocationEnabled(false);
        CookieManager cookieManager = CookieManager.getInstance();
        if (cookieManager != null) {
            cookieManager.setAcceptThirdPartyCookies(this, true);
        }
        setHorizontalScrollbarOverlay(false);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollbarOverlay(false);
        setVerticalScrollBarEnabled(false);
        setScrollBarStyle(0);
        setWebViewClient(new C5893a());
        Map map = this.f22154a;
        if (map != null) {
            if (map.containsKey("isRedirectionCanJump") && (obj5 = this.f22154a.get("isRedirectionCanJump")) != null && (obj5 instanceof Boolean)) {
                this.f22155b = ((Boolean) obj5).booleanValue();
            }
            if (this.f22154a.containsKey("isDownload") && (obj4 = this.f22154a.get("isDownload")) != null && (obj4 instanceof Boolean)) {
                this.f22156c = ((Boolean) obj4).booleanValue();
            }
            if (this.f22154a.containsKey("landingPageUrl") && (obj3 = this.f22154a.get("landingPageUrl")) != null && (obj3 instanceof String)) {
                this.f22158e = (String) obj3;
            }
            if (this.f22154a.containsKey("deeplinkUrl") && (obj2 = this.f22154a.get("deeplinkUrl")) != null && (obj2 instanceof String)) {
                this.f22157d = (String) obj2;
            }
            if (this.f22154a.containsKey("webDeepLink") && (obj = this.f22154a.get("webDeepLink")) != null && (obj instanceof Boolean)) {
                this.f22161h = ((Boolean) obj).booleanValue();
            }
        }
        if (this.f22161h) {
            setOnTouchListener(new ViewOnTouchListenerC5894b());
        }
    }

    public BeiZiWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m18946a();
    }

    /* JADX INFO: renamed from: b */
    private boolean m18953b(String str) {
        List listM20095i = C6076b4.m20076j().m20095i();
        if (listM20095i == null || listM20095i.size() <= 0) {
            return false;
        }
        Iterator it = listM20095i.iterator();
        while (it.hasNext()) {
            if (str.contains((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private void m18946a() {
        try {
            m18954c();
        } catch (Throwable unused) {
        }
    }

    public BeiZiWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m18946a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m18949a(String str) {
        return !m18953b(str) || this.f22155b;
    }

    public BeiZiWebView(Context context, Map<String, Object> map) {
        super(context);
        this.f22154a = map;
        m18946a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m18950b() {
        try {
            if (this.f22161h && !this.f22159f && !TextUtils.isEmpty(this.f22157d)) {
                this.f22159f = true;
                Uri uri = Uri.parse(this.f22157d);
                if (uri.getScheme() != null && uri.getScheme().equals("bzopen") && !TextUtils.isEmpty(uri.getHost()) && uri.getPathSegments().size() > 0) {
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.MAIN");
                    intent.setFlags(268435456);
                    intent.addCategory("android.intent.category.LAUNCHER");
                    String queryParameter = uri.getQueryParameter("flags");
                    if (!TextUtils.isEmpty(queryParameter)) {
                        try {
                            if (!queryParameter.startsWith("0x") && !queryParameter.startsWith("0X")) {
                                intent.setFlags(Integer.parseInt(queryParameter));
                            } else {
                                intent.setFlags(Integer.parseInt(queryParameter.substring(2), 16));
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    intent.setComponent(new ComponentName(uri.getHost(), uri.getPathSegments().get(0)));
                    String queryParameter2 = uri.getQueryParameter("rect");
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        try {
                            String[] strArrSplit = queryParameter2.split(SymbolExpUtil.SYMBOL_COLON);
                            if (strArrSplit.length == 4) {
                                Rect rect = new Rect();
                                rect.set(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), Integer.parseInt(strArrSplit[3]));
                                intent.setSourceBounds(rect);
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                    getContext().startActivity(intent);
                    return;
                }
                if (this.f22157d.startsWith("hwpps://landingpage")) {
                    Intent intent2 = new Intent();
                    intent2.setData(uri);
                    intent2.addFlags(268435456);
                    getContext().startActivity(intent2);
                    return;
                }
                if (this.f22157d.startsWith(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK)) {
                    Intent uri2 = Intent.parseUri(this.f22157d, 1);
                    uri2.addFlags(268435456);
                    getContext().startActivity(uri2);
                } else {
                    Intent intent3 = new Intent("android.intent.action.VIEW", uri);
                    intent3.addFlags(805339136);
                    getContext().startActivity(intent3);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.beizi.ad.internal.download.BeiZiWebView$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C5893a extends WebViewClient {
        public C5893a() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            if (BeiZiWebView.this.f22154a != null) {
                BeiZiWebView.this.m18950b();
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            try {
                Uri url = webResourceRequest.getUrl();
                if (url == null) {
                    return false;
                }
                String string = url.toString();
                if (string.startsWith("http")) {
                    if (BeiZiWebView.this.f22154a != null && BeiZiWebView.this.m18949a(string)) {
                        BeiZiWebView.this.m18955c(string);
                    }
                    return false;
                }
                if (BeiZiWebView.this.f22154a == null) {
                    return true;
                }
                Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
                if (requestHeaders == null || requestHeaders.size() == 0) {
                    requestHeaders = new HashMap<>();
                }
                requestHeaders.put("X-Requested-With", "");
                webView.loadUrl(string, requestHeaders);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("http")) {
                return false;
            }
            if (BeiZiWebView.this.f22154a == null || !BeiZiWebView.this.m18949a(str)) {
                return true;
            }
            BeiZiWebView.this.m18955c(str);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m18955c(String str) {
        if (this.f22161h) {
            if (this.f22159f && !this.f22160g) {
                return;
            } else {
                this.f22159f = true;
            }
        }
        Uri uri = AbstractC6586so.m24531b(str) ? null : Uri.parse(str);
        if (uri == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.setFlags(268435456);
        try {
            getContext().startActivity(intent);
        } catch (Exception unused) {
        }
    }
}
