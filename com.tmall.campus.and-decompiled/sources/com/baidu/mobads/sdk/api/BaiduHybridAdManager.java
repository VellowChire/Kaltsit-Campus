package com.baidu.mobads.sdk.api;

import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.WebView;
import com.baidu.mobads.sdk.internal.C5790di;

/* JADX INFO: loaded from: classes2.dex */
public class BaiduHybridAdManager {
    private C5790di mAdProd;
    private String mAppSid;
    private WebView mWebView;
    private BaiduHybridAdViewListener mBaiduHybridAdViewListener = new BaiduHybridAdViewListener() { // from class: com.baidu.mobads.sdk.api.BaiduHybridAdManager.1
        @Override // com.baidu.mobads.sdk.api.BaiduHybridAdViewListener
        public void onAdClick(int i, String str) {
        }

        @Override // com.baidu.mobads.sdk.api.BaiduHybridAdViewListener
        public void onAdFailed(int i, String str, String str2) {
        }

        @Override // com.baidu.mobads.sdk.api.BaiduHybridAdViewListener
        public void onAdShow(int i, String str) {
        }
    };
    private boolean mAppPageReceivedError = false;

    public void setBaiduHybridAdViewListener(BaiduHybridAdViewListener baiduHybridAdViewListener) {
        this.mBaiduHybridAdViewListener = baiduHybridAdViewListener;
    }

    public void injectJavaScriptBridge(WebView webView) {
        if (this.mAppPageReceivedError) {
            return;
        }
        this.mWebView = webView;
        C5790di c5790di = new C5790di(this.mWebView);
        this.mAdProd = c5790di;
        c5790di.m18212h(this.mAppSid);
        this.mAdProd.m18503a(this.mBaiduHybridAdViewListener);
        this.mAdProd.mo17923a();
    }

    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.mAppPageReceivedError = false;
    }

    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        C5790di c5790di;
        if (!this.mAppPageReceivedError && (c5790di = this.mAdProd) != null) {
            c5790di.m18504b(webView, str);
        }
        try {
            Uri uri = Uri.parse(str);
            if ("mobadssdk".equals(uri.getScheme())) {
                return true;
            }
            return "mobads".equals(uri.getScheme());
        } catch (Exception e) {
            System.err.println(e);
            return false;
        }
    }

    public void onReceivedError(WebView webView, int i, String str, String str2) {
        this.mAppPageReceivedError = true;
    }

    public void setAppSid(String str) {
        this.mAppSid = str;
    }
}
