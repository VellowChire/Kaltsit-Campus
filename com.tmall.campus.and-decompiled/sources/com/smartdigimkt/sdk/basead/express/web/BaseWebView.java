package com.smartdigimkt.sdk.basead.express.web;

import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import com.anythink.core.common.res.C5094d;
import com.smartdigimkt.p1295b1.C17530e;
import com.smartdigimkt.p1295b1.InterfaceC17527b;
import com.smartdigimkt.p1295b1.RunnableC17529d;
import com.smartdigimkt.p1295b1.ViewOnTouchListenerC17528c;
import com.smartdigimkt.p1385p3.C18479n;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class BaseWebView extends WebView {

    /* JADX INFO: renamed from: a */
    public final Context f68974a;

    /* JADX INFO: renamed from: b */
    public boolean f68975b;

    /* JADX INFO: renamed from: c */
    public final ViewOnTouchListenerC17528c f68976c;

    /* JADX INFO: renamed from: d */
    public View.OnTouchListener f68977d;
    public long lastTouchTime;
    public C17530e mWebViewClient;

    public BaseWebView(Context context) {
        super(context);
        this.lastTouchTime = 0L;
        this.f68975b = false;
        this.f68976c = new ViewOnTouchListenerC17528c(this);
        this.f68974a = context.getApplicationContext();
        mo77708a();
    }

    /* JADX INFO: renamed from: a */
    public void mo77708a() {
        Looper.myLooper();
        Looper.getMainLooper();
        if (this.mWebViewClient == null) {
            C17530e c17530e = new C17530e();
            this.mWebViewClient = c17530e;
            setWebViewClient(c17530e);
        }
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        requestFocus();
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setCacheMode(-1);
        settings.setAllowFileAccess(true);
        settings.setBuiltInZoomControls(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setDomStorageEnabled(true);
        settings.setSupportZoom(false);
        settings.setSavePassword(false);
        settings.setDatabaseEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        try {
            settings.setSafeBrowsingEnabled(false);
        } catch (Throwable unused) {
        }
        settings.setMediaPlaybackRequiresUserGesture(false);
        try {
            settings.setAllowUniversalAccessFromFileURLs(false);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            settings.setMixedContentMode(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            Method declaredMethod = WebSettings.class.getDeclaredMethod(AbstractC19240d.m78247a("c2V0TWl4ZWRDb250ZW50TW9kZQ=="), Integer.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(settings, 0);
        } catch (Throwable unused2) {
        }
        settings.setDatabaseEnabled(true);
        String str = C19229g.m78213f().f70864J;
        settings.setDatabasePath(str);
        settings.setGeolocationEnabled(true);
        settings.setGeolocationDatabasePath(str);
        try {
            Method declaredMethod2 = WebSettings.class.getDeclaredMethod("setDisplayZoomControls", Boolean.TYPE);
            declaredMethod2.setAccessible(true);
            declaredMethod2.invoke(settings, Boolean.FALSE);
        } catch (Throwable unused3) {
        }
        try {
            Method declaredMethod3 = WebSettings.class.getDeclaredMethod(AbstractC19240d.m78247a("c2V0QWxsb3dVbml2ZXJzYWxBY2Nlc3NGcm9tRmlsZVVSTHM="), Boolean.TYPE);
            declaredMethod3.setAccessible(true);
            declaredMethod3.invoke(settings, Boolean.TRUE);
        } catch (Throwable unused4) {
        }
        super.setOnTouchListener(this.f68976c);
    }

    public String checkToGetUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (!str.contains("../")) {
            if (!str.startsWith(FileSchemeHandler.SCHEME)) {
                return str;
            }
            String path = Uri.parse(str).getPath();
            if (!TextUtils.isEmpty(path) && path.contains(C18479n.m77464a().f68313b.getAbsolutePath())) {
                return str;
            }
        }
        Log.e("sdm_express", "illegal URL: " + str);
        return C5094d.f16966a;
    }

    public C17530e getBaseWebViewClient() {
        return this.mWebViewClient;
    }

    public boolean isDestroyed() {
        return this.f68975b;
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(@Nullable String str, String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        super.loadDataWithBaseURL(checkToGetUrl(str), str2, str3, str4, str5);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        super.loadUrl(checkToGetUrl(str));
    }

    public void release() {
        try {
            removeAllViews();
            setDownloadListener(null);
            Context context = getContext();
            if (context == null) {
                context = C19229g.m78213f().m78225d();
            }
            float fM78320a = AbstractC19247k.m78320a(context);
            if (fM78320a == 0.0f) {
                this.f68975b = true;
                destroy();
            } else {
                C19202e.m78157a().m78160a((long) (fM78320a * 1000.0f), new RunnableC17529d(this));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.webkit.WebView
    public void reload() {
        super.reload();
    }

    public void setFilter(InterfaceC17527b interfaceC17527b) {
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f68977d = onTouchListener;
    }

    public void setTransparent() {
        setLayerType(1, null);
        setBackgroundColor(0);
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        if (webViewClient instanceof C17530e) {
            this.mWebViewClient = (C17530e) webViewClient;
        }
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str, Map<String, String> map) {
        super.loadUrl(checkToGetUrl(str), map);
    }

    public BaseWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.lastTouchTime = 0L;
        this.f68975b = false;
        this.f68976c = new ViewOnTouchListenerC17528c(this);
        this.f68974a = context.getApplicationContext();
        mo77708a();
    }

    public BaseWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.lastTouchTime = 0L;
        this.f68975b = false;
        this.f68976c = new ViewOnTouchListenerC17528c(this);
        this.f68974a = context.getApplicationContext();
        mo77708a();
    }
}
