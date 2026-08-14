package com.beizi.fusion;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.CookieSyncManager;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.VideoView;
import com.beizi.p235ad.AdActivity;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.beizi.fusion.z4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6807z4 implements AdActivity.InterfaceC5879b {

    /* JADX INFO: renamed from: j */
    public static LinkedList f27917j = new LinkedList();

    /* JADX INFO: renamed from: a */
    private Activity f27918a;

    /* JADX INFO: renamed from: b */
    private WebView f27919b;

    /* JADX INFO: renamed from: c */
    private ImageView f27920c;

    /* JADX INFO: renamed from: d */
    private boolean f27921d;

    /* JADX INFO: renamed from: e */
    private boolean f27922e;

    /* JADX INFO: renamed from: f */
    private String f27923f;

    /* JADX INFO: renamed from: g */
    private boolean f27924g;

    /* JADX INFO: renamed from: h */
    private boolean f27925h;

    /* JADX INFO: renamed from: i */
    private boolean f27926i;

    /* JADX INFO: renamed from: com.beizi.fusion.z4$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            C6807z4.this.f27925h = true;
            return false;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.z4$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements DownloadListener {
        public b() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.z4$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d extends AbstractC6828zp {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ProgressBar f27930d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Activity activity, ProgressBar progressBar) {
            super(activity);
            this.f27930d = progressBar;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
            if (callback != null) {
                try {
                    callback.invoke(str, false, false);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            jsResult.confirm();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            if (i < 100 && this.f27930d.getVisibility() == 8) {
                this.f27930d.setVisibility(0);
            }
            this.f27930d.setProgress(i);
            if (i == 100) {
                this.f27930d.setVisibility(8);
            }
        }

        @Override // com.beizi.fusion.AbstractC6828zp, android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            super.onShowCustomView(view, customViewCallback);
            if (view instanceof FrameLayout) {
                FrameLayout frameLayout = (FrameLayout) view;
                if (frameLayout.getFocusedChild() instanceof VideoView) {
                    VideoView videoView = (VideoView) frameLayout.getFocusedChild();
                    frameLayout.removeView(videoView);
                    if (C6807z4.this.f27919b.getContext() instanceof Activity) {
                        ((Activity) C6807z4.this.f27919b.getContext()).setContentView(videoView);
                    }
                    videoView.start();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.z4$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C6807z4.this.m26290d();
        }
    }

    public C6807z4(Activity activity, boolean z, boolean z2, String str, int i) {
        this.f27918a = activity;
        this.f27921d = z;
        this.f27922e = z2;
        this.f27923f = str;
        this.f27926i = i == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m26290d() {
        Activity activity = this.f27918a;
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m26291e() {
        try {
            if (this.f27926i && !this.f27924g && !TextUtils.isEmpty(this.f27923f)) {
                this.f27924g = true;
                Uri uri = Uri.parse(this.f27923f);
                if (uri.getScheme() == null || !uri.getScheme().equals("bzopen") || TextUtils.isEmpty(uri.getHost()) || uri.getPathSegments().size() <= 0) {
                    if (this.f27923f.startsWith("hwpps://landingpage")) {
                        Intent intent = new Intent();
                        intent.setData(uri);
                        intent.addFlags(268435456);
                        this.f27918a.startActivity(intent);
                        return;
                    }
                    if (this.f27923f.startsWith(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK)) {
                        Intent uri2 = Intent.parseUri(this.f27923f, 1);
                        uri2.addFlags(268435456);
                        this.f27918a.startActivity(uri2);
                        return;
                    } else {
                        Intent intent2 = new Intent("android.intent.action.VIEW", uri);
                        intent2.addFlags(805339136);
                        this.f27918a.startActivity(intent2);
                        return;
                    }
                }
                Intent intent3 = new Intent();
                intent3.setAction("android.intent.action.MAIN");
                intent3.setFlags(268435456);
                intent3.addCategory("android.intent.category.LAUNCHER");
                String queryParameter = uri.getQueryParameter("flags");
                if (!TextUtils.isEmpty(queryParameter)) {
                    try {
                        if (queryParameter.startsWith("0x") || queryParameter.startsWith("0X")) {
                            intent3.setFlags(Integer.parseInt(queryParameter.substring(2), 16));
                        } else {
                            intent3.setFlags(Integer.parseInt(queryParameter));
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                intent3.setComponent(new ComponentName(uri.getHost(), uri.getPathSegments().get(0)));
                String queryParameter2 = uri.getQueryParameter("rect");
                if (!TextUtils.isEmpty(queryParameter2)) {
                    try {
                        String[] strArrSplit = queryParameter2.split(SymbolExpUtil.SYMBOL_COLON);
                        if (strArrSplit.length == 4) {
                            Rect rect = new Rect();
                            rect.set(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), Integer.parseInt(strArrSplit[3]));
                            intent3.setSourceBounds(rect);
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
                this.f27918a.startActivity(intent3);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.beizi.p235ad.AdActivity.InterfaceC5879b
    public void destroy() {
        WebView webView = this.f27919b;
        if (webView == null) {
            return;
        }
        AbstractC6181eq.m21115a(webView);
        this.f27919b.destroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m26289c(String str) {
        if (this.f27926i) {
            if (this.f27924g && !this.f27925h) {
                return;
            } else {
                this.f27924g = true;
            }
        }
        Uri uri = AbstractC6586so.m24531b(str) ? null : Uri.parse(str);
        if (uri == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.setFlags(268435456);
        try {
            this.f27918a.startActivity(intent);
            destroy();
            m26290d();
        } catch (Exception unused) {
        }
    }

    @Override // com.beizi.p235ad.AdActivity.InterfaceC5879b
    /* JADX INFO: renamed from: b */
    public void mo18902b() {
        this.f27918a.setTheme(C5985R.style.BeiZiTheme);
        this.f27918a.setContentView(C5985R.layout.activity_in_app_browser);
        WebView webView = (WebView) f27917j.poll();
        this.f27919b = webView;
        if (webView != null && webView.getSettings() != null) {
            if (this.f27919b.getContext() instanceof MutableContextWrapper) {
                ((MutableContextWrapper) this.f27919b.getContext()).setBaseContext(this.f27918a);
            }
            WebView webView2 = (WebView) this.f27918a.findViewById(C5985R.id.web_view);
            webView2.getSettings().setSavePassword(false);
            ViewGroup.LayoutParams layoutParams = webView2.getLayoutParams();
            ViewGroup viewGroup = (ViewGroup) webView2.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(webView2);
            viewGroup.removeView(webView2);
            AbstractC6181eq.m21115a(this.f27919b);
            this.f27919b.setLayoutParams(layoutParams);
            this.f27919b.getSettings().setUseWideViewPort(true);
            this.f27919b.getSettings().setLoadWithOverviewMode(true);
            this.f27919b.getSettings().setJavaScriptEnabled(true);
            this.f27919b.getSettings().setGeolocationEnabled(false);
            WebView.setWebContentsDebuggingEnabled(false);
            viewGroup.addView(this.f27919b, iIndexOfChild);
            ProgressBar progressBar = (ProgressBar) this.f27918a.findViewById(C5985R.id.progress_bar);
            try {
                if (this.f27926i) {
                    this.f27919b.setOnTouchListener(new a());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.f27919b.setDownloadListener(new b());
            this.f27919b.setWebViewClient(new c());
            this.f27919b.setWebChromeClient(new d(this.f27918a, progressBar));
            ImageView imageView = (ImageView) this.f27918a.findViewById(C5985R.id.close_iv);
            this.f27920c = imageView;
            imageView.setOnClickListener(new e());
            return;
        }
        m26290d();
    }

    @Override // com.beizi.p235ad.AdActivity.InterfaceC5879b
    /* JADX INFO: renamed from: a */
    public WebView mo18901a() {
        return this.f27919b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m26284a(String str) {
        return !m26287b(str) || this.f27921d;
    }

    @Override // com.beizi.p235ad.AdActivity.InterfaceC5879b
    /* JADX INFO: renamed from: c */
    public void mo18903c() {
        AbstractC6440nh.m23342a("lance", "...........................backPressed...........................");
        if (this.f27919b.canGoBack()) {
            this.f27919b.goBack();
            AbstractC6440nh.m23342a("lance", " mWebView.goBack()");
        } else {
            m26290d();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.z4$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c extends WebViewClient {
        public c() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            CookieSyncManager cookieSyncManager = CookieSyncManager.getInstance();
            if (cookieSyncManager != null) {
                cookieSyncManager.sync();
            }
            C6807z4.this.m26291e();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            try {
                Uri url = webResourceRequest.getUrl();
                if (url == null) {
                    return false;
                }
                String string = url.toString();
                if (!string.startsWith("http")) {
                    if (C6807z4.this.m26284a(string)) {
                        C6807z4.this.m26289c(string);
                    }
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
                return true;
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("http")) {
                return false;
            }
            if (!C6807z4.this.m26284a(str)) {
                return true;
            }
            C6807z4.this.m26289c(str);
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m26287b(String str) {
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
}
