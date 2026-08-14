package com.ubix.ssp.p1504ad.p1509e.p1563x;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.AttributeSet;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.ubix.ssp.p1504ad.p1509e.p1520r.C23220k;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23241a;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.x.c */
/* JADX INFO: loaded from: classes7.dex */
public class C23400c extends WebView implements DownloadListener {

    /* JADX INFO: renamed from: a */
    private C23241a.a f73270a;

    /* JADX INFO: renamed from: b */
    private long f73271b;

    public C23400c(Activity activity) {
        super(activity);
        this.f73271b = 0L;
        m80518a(activity);
    }

    public C23400c(Context context) {
        super(context);
        this.f73271b = 0L;
        m80518a(context);
    }

    public C23400c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f73271b = 0L;
        m80518a(context);
    }

    public C23400c(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f73271b = 0L;
        m80518a(context);
    }

    @SuppressLint({"SetJavaScriptEnabled", "JavascriptInterface"})
    /* JADX INFO: renamed from: a */
    private void m80518a(Context context) {
        setAnimationCacheEnabled(true);
        setDrawingCacheEnabled(true);
        setOverScrollMode(2);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollbarOverlay(false);
        CookieManager.getInstance().setAcceptCookie(true);
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName(SymbolExpUtil.CHARSET_UTF8);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setGeolocationEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setSavePassword(false);
        settings.setSaveFormData(true);
        settings.setCacheMode(-1);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setLoadsImagesAutomatically(true);
        settings.setBlockNetworkImage(false);
        settings.setBlockNetworkLoads(false);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setDatabaseEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setSaveFormData(true);
        settings.setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(this, true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        try {
            removeJavascriptInterface("searchBoxJavaBridge_");
            removeJavascriptInterface("accessibility");
            removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        setDownloadListener(this);
    }

    /* JADX INFO: renamed from: a */
    public void m80519a(int i, HashMap<String, String> map) {
        try {
            if (this.f73270a != null) {
                C23220k.m79541a(getContext().getApplicationContext()).m79560a(this.f73270a, map, i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        C23329t.m80216b("webview download url: " + str);
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.setFlags(268435456);
            getContext().startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setMaterial(C23241a.a aVar) {
        this.f73270a = aVar;
    }

    public void setMaterial(byte[] bArr) {
        try {
            this.f73271b = System.currentTimeMillis();
            if (bArr == null) {
                C23329t.m80216b("adBytes==null");
            } else {
                this.f73270a = C23241a.parseFrom(bArr).ubixCreative;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
