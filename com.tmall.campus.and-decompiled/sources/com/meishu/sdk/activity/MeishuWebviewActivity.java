package com.meishu.sdk.activity;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.ZoomButtonsController;
import com.alipay.sdk.p048m.p071l.C3722b;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.loader.ShareInfo;
import com.meishu.sdk.core.loader.ShareInteractionListener;
import com.meishu.sdk.core.safe.SafeAppCompatActivity;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;
import com.meishu.sdk.core.utils.C16094k0;
import com.meishu.sdk.core.utils.C16114r;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.core.webview.C16157d;
import com.meishu.sdk.core.webview.C16169l;
import com.meishu.sdk.core.webview.C16177m;
import java.lang.ref.SoftReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class MeishuWebviewActivity extends SafeAppCompatActivity {
    public static final String EXTRA_AD_AMID_KEY = "EXTRA_AD_AMID_KEY";
    public static final String EXTRA_AD_DURL_KEY = "EXTRA_AD_DURL_KEY";
    public static final String EXTRA_AD_UUID_KEY = "EXTRA_AD_UUID_KEY";
    private static ShareInteractionListener shareListener;
    public Map<String, String> extraHeaders = new HashMap();
    private String shareInfo;
    private WebView webView;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$safeOnCreate$0(C16177m c16177m) {
        try {
            c16177m.m72057a(this.webView);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void setShareListener(ShareInteractionListener shareInteractionListener) {
        shareListener = shareInteractionListener;
    }

    private void showLoading() {
        try {
            View viewFindViewById = findViewById(C15841R.id.ms_webivew_loading);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.safe.SafeAppCompatActivity
    public void safeOnCreate(Bundle bundle) {
        final C16177m c16177m;
        super.safeOnCreate(bundle);
        setContentView(C15841R.layout.ms_activity_meishu_webview);
        String[] stringArrayExtra = getIntent().getStringArrayExtra(EXTRA_AD_DURL_KEY);
        ImageView imageView = (ImageView) findViewById(C15841R.id.ms_img_share);
        WebView webView = (WebView) findViewById(C15841R.id.ms_webView);
        this.webView = webView;
        webView.setScrollBarStyle(0);
        this.extraHeaders.put("X-Requested-With", "");
        WebSettings settings = this.webView.getSettings();
        settings.setSavePassword(false);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        if (Build.VERSION.SDK_INT < 31) {
            settings.setAppCachePath(getCacheDir().getAbsolutePath());
            settings.setAppCacheEnabled(true);
        }
        this.webView.setWebChromeClient(new WebChromeClient());
        int i = C16177m.f60430d;
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (AdSdk.adConfig() == null || AdSdk.adConfig().webViewClient() == null) {
            c16177m = new C16177m(this);
        } else {
            Constructor<? extends C16177m> declaredConstructor = AdSdk.adConfig().webViewClient().getDeclaredConstructor(Context.class);
            declaredConstructor.setAccessible(true);
            c16177m = declaredConstructor.newInstance(this);
        }
        this.webView.setWebViewClient(c16177m);
        C16157d c16157dM72044a = C16157d.m72044a(this);
        c16157dM72044a.f60409b = new C16157d.a() { // from class: com.meishu.sdk.activity.MeishuWebviewActivity$$ExternalSyntheticLambda0
            @Override // com.meishu.sdk.core.webview.C16157d.a
            public final void onDownloadStart() {
                this.f$0.lambda$safeOnCreate$0(c16177m);
            }
        };
        this.webView.setDownloadListener(c16157dM72044a);
        try {
            if (C16094k0.f60215a) {
                C16094k0.f60215a = false;
                String defaultUserAgent = WebSettings.getDefaultUserAgent(this);
                if (defaultUserAgent != null) {
                    AdSdk.getSharedPreferences().edit().putString(C3722b.f5206b, defaultUserAgent).apply();
                    C16114r.m71956a().m71964b(C3722b.f5206b, defaultUserAgent);
                }
            }
        } catch (Throwable unused) {
        }
        if (stringArrayExtra != null && stringArrayExtra.length > 0) {
            try {
                String queryParameter = Uri.parse(stringArrayExtra[0]).getQueryParameter("__ms_share_info");
                this.shareInfo = queryParameter;
                if (shareListener == null || TextUtils.isEmpty(queryParameter)) {
                    imageView.setVisibility(4);
                } else {
                    imageView.setVisibility(0);
                    imageView.setOnClickListener(new ViewOnClickListenerC16039o() { // from class: com.meishu.sdk.activity.MeishuWebviewActivity.1
                        @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
                        public void safeOnClick(View view) {
                            if (MeishuWebviewActivity.shareListener != null) {
                                MeishuWebviewActivity.shareListener.onShareButtonClicked(new ShareInfo(MeishuWebviewActivity.this.shareInfo, MeishuWebviewActivity.this.webView.getUrl()));
                            }
                        }
                    });
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.webView.loadUrl(stringArrayExtra[0], this.extraHeaders);
            showLoading();
            WebView webView2 = this.webView;
            c16177m.getClass();
            SdkHandler.getInstance().postDelay(new C16169l(c16177m, new SoftReference(webView2)), 5000L);
        }
        findViewById(C15841R.id.ms_img_close).setOnClickListener(new ViewOnClickListenerC16039o() { // from class: com.meishu.sdk.activity.MeishuWebviewActivity.2
            @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
            public void safeOnClick(View view) {
                MeishuWebviewActivity.this.finish();
            }
        });
    }

    @Override // com.meishu.sdk.core.safe.SafeAppCompatActivity
    public void safeOnDestroy() {
        try {
            super.safeOnDestroy();
            shareListener = null;
            this.webView.destroy();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.safe.SafeAppCompatActivity
    public boolean safeOnKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || !this.webView.canGoBack()) {
            return super.safeOnKeyDown(i, keyEvent);
        }
        this.webView.goBack();
        return true;
    }

    @Override // com.meishu.sdk.core.safe.SafeAppCompatActivity
    public void safeOnPause() {
        try {
            super.safeOnPause();
            this.webView.onPause();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.core.safe.SafeAppCompatActivity
    public void safeOnResume() {
        try {
            super.safeOnResume();
            this.webView.onResume();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setZoomControlGone(View view) {
        try {
            Field declaredField = WebView.class.getDeclaredField("mZoomButtonsController");
            declaredField.setAccessible(true);
            ZoomButtonsController zoomButtonsController = new ZoomButtonsController(view);
            zoomButtonsController.getZoomControls().setVisibility(8);
            try {
                try {
                    declaredField.set(view, zoomButtonsController);
                } catch (IllegalArgumentException e) {
                    e.printStackTrace();
                }
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}
