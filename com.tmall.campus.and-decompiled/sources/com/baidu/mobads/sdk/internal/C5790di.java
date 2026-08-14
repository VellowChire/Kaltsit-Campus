package com.baidu.mobads.sdk.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.baidu.mobads.sdk.api.BaiduHybridAdViewListener;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.api.IXHybridAdRenderer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.di */
/* JADX INFO: loaded from: classes2.dex */
public class C5790di extends AbstractC5731bj {

    /* JADX INFO: renamed from: a */
    private WebView f21590a;

    /* JADX INFO: renamed from: t */
    private BaiduHybridAdViewListener f21591t;

    /* JADX INFO: renamed from: u */
    private IXHybridAdRenderer f21592u;

    public C5790di(WebView webView) {
        super(webView.getContext());
        this.f21590a = webView;
        webView.removeJavascriptInterface("searchBoxJavaBridge_");
        this.f21590a.removeJavascriptInterface("accessibility");
        this.f21590a.removeJavascriptInterface("accessibilityTraversal");
        this.f21590a.getSettings().setAllowContentAccess(false);
        this.f21590a.getSettings().setSavePassword(false);
        this.f21590a.getSettings().setAllowFileAccess(false);
    }

    /* JADX INFO: renamed from: a */
    public void m18503a(BaiduHybridAdViewListener baiduHybridAdViewListener) {
        this.f21591t = baiduHybridAdViewListener;
    }

    /* JADX INFO: renamed from: a */
    public void m18502a(WebView webView, String str, Bitmap bitmap) {
        IXHybridAdRenderer iXHybridAdRenderer = this.f21592u;
        if (iXHybridAdRenderer != null) {
            iXHybridAdRenderer.onPageStarted(webView, str, bitmap);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18501a(WebView webView, String str) {
        IXHybridAdRenderer iXHybridAdRenderer = this.f21592u;
        if (iXHybridAdRenderer != null) {
            iXHybridAdRenderer.onPageFinished(webView, str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18499a(WebView webView, int i, String str, String str2) {
        IXHybridAdRenderer iXHybridAdRenderer = this.f21592u;
        if (iXHybridAdRenderer != null) {
            iXHybridAdRenderer.onReceivedError(webView, i, str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m18504b(WebView webView, String str) {
        IXHybridAdRenderer iXHybridAdRenderer = this.f21592u;
        if (iXHybridAdRenderer == null) {
            return false;
        }
        return iXHybridAdRenderer.shouldOverrideUrlLoading(webView, str);
    }

    /* JADX INFO: renamed from: a */
    public void m18500a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        IXHybridAdRenderer iXHybridAdRenderer = this.f21592u;
        if (iXHybridAdRenderer != null) {
            iXHybridAdRenderer.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: h */
    public void mo18210h() {
        IXHybridAdRenderer iXHybridAdRenderer = (IXHybridAdRenderer) C5715av.m18055a(C5823z.f21892k, C5742bu.m18281a(this.f21274i), (Class<?>[]) new Class[]{Context.class}, this.f21274i);
        this.f21592u = iXHybridAdRenderer;
        this.f21278m = iXHybridAdRenderer;
        if (this.f21279n) {
            return;
        }
        mo17923a();
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17923a() {
        if (this.f21592u == null) {
            this.f21279n = false;
            return;
        }
        this.f21279n = true;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(IAdInterListener.AdReqParam.PROD, IAdInterListener.AdProdType.PRODUCT_JSSDK);
            this.f21592u.createProdHandler(jSONObject3);
            m18222m();
            if (!TextUtils.isEmpty(this.f21282q)) {
                jSONObject.put("appid", this.f21282q);
            }
            jSONObject.put(IAdInterListener.AdReqParam.PROD, IAdInterListener.AdProdType.PRODUCT_JSSDK);
            jSONObject2.put("timeout", 10000);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        this.f21592u.loadAd(jSONObject, jSONObject2);
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17928a(IOAdEvent iOAdEvent) {
        this.f21592u.setCustomerWebView(this.f21590a);
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: q */
    public void mo18226q() {
        super.mo18226q();
        BaiduHybridAdViewListener baiduHybridAdViewListener = this.f21591t;
        if (baiduHybridAdViewListener != null) {
            baiduHybridAdViewListener.onAdShow(0, null);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: h */
    public void mo18211h(IOAdEvent iOAdEvent) {
        super.mo18211h(iOAdEvent);
        BaiduHybridAdViewListener baiduHybridAdViewListener = this.f21591t;
        if (baiduHybridAdViewListener != null) {
            baiduHybridAdViewListener.onAdClick(0, null);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17931a(String str, int i, String str2) {
        super.mo17931a(str, i, str2);
        BaiduHybridAdViewListener baiduHybridAdViewListener = this.f21591t;
        if (baiduHybridAdViewListener != null) {
            baiduHybridAdViewListener.onAdFailed(0, "", str);
        }
    }
}
