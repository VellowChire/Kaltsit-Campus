package com.ali.user.open.core.webview;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.taobao.windvane.extra.p001uc.WVUCWebChromeClient;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.extra.p001uc.WVUCWebViewClient;
import android.util.AttributeSet;
import com.ali.user.open.core.trace.SDKLogger;
import com.ali.user.open.core.util.CommonUtils;
import com.ali.user.open.core.util.DialogHelper;
import com.p1574uc.webview.export.SslErrorHandler;
import com.p1574uc.webview.export.WebSettings;
import com.p1574uc.webview.export.WebView;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"SetJavaScriptEnabled"})
public class MemberUCWebView extends WVUCWebView {
    private static final String TAG = "MemberUCWebView";
    private String appCacheDir;
    protected boolean firstAlert;
    protected boolean proceed;

    @Override // android.taobao.windvane.extra.p001uc.WVUCWebView, com.p1574uc.webview.export.WebView
    public final void addJavascriptInterface(Object obj, String str) {
    }

    public MemberUCWebView(Context context) {
        super(context);
        this.firstAlert = true;
        this.proceed = false;
        initSettings(context);
    }

    public MemberUCWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.firstAlert = true;
        this.proceed = false;
        initSettings(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @TargetApi(21)
    private void initSettings(Context context) {
        WebSettings settings = getSettings();
        try {
            settings.setJavaScriptEnabled(true);
        } catch (Exception unused) {
        }
        settings.setSavePassword(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        settings.setDomStorageEnabled(true);
        String path = context.getApplicationContext().getDir("cache", 0).getPath();
        this.appCacheDir = path;
        try {
            settings.setAppCachePath(path);
            settings.setAppCacheEnabled(true);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        settings.setAllowFileAccess(true);
        if (CommonUtils.isNetworkAvailable(context)) {
            settings.setCacheMode(-1);
        } else {
            settings.setCacheMode(1);
        }
        settings.setBuiltInZoomControls(false);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        WebView.setWebContentsDebuggingEnabled(SDKLogger.isDebugEnabled());
        settings.setSaveFormData(false);
        settings.setSupportZoom(false);
        try {
            removeJavascriptInterface("searchBoxJavaBridge_");
            removeJavascriptInterface("accessibility");
            removeJavascriptInterface("accessibilityTraversal");
        } catch (Exception e) {
            e.printStackTrace();
        }
        final IWebViewClient iWebViewClient = (IWebViewClient) context;
        setWebViewClient(new WVUCWebViewClient(context) { // from class: com.ali.user.open.core.webview.MemberUCWebView.1
            @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                return iWebViewClient.shouldOverrideUrlLoading(str);
            }

            @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                iWebViewClient.onPageStarted(str);
            }

            @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                iWebViewClient.onPageFinished(str);
            }

            @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
            public void onReceivedSslError(WebView webView, final SslErrorHandler sslErrorHandler, SslError sslError) {
                MemberUCWebView memberUCWebView = MemberUCWebView.this;
                if (!memberUCWebView.firstAlert) {
                    if (memberUCWebView.proceed) {
                        sslErrorHandler.proceed();
                        return;
                    } else {
                        super.onReceivedSslError(webView, sslErrorHandler, sslError);
                        return;
                    }
                }
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.ali.user.open.core.webview.MemberUCWebView.1.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        sslErrorHandler.proceed();
                        MemberUCWebView.this.proceed = true;
                    }
                };
                DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: com.ali.user.open.core.webview.MemberUCWebView.1.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        sslErrorHandler.cancel();
                        MemberUCWebView.this.proceed = false;
                    }
                };
                if (webView.getContext() instanceof Activity) {
                    DialogHelper.getInstance().alert((Activity) webView.getContext(), "SSL证书错误", "证书错误. 是否继续访问?", "确定", onClickListener, "取消", onClickListener2);
                    return;
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(webView.getContext());
                builder.setPositiveButton("确定", onClickListener);
                builder.setNeutralButton("取消", onClickListener2);
                try {
                    AlertDialog alertDialogCreate = builder.create();
                    alertDialogCreate.setTitle("SSL证书错误");
                    alertDialogCreate.setMessage("证书错误. 是否继续访问?");
                    alertDialogCreate.show();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        });
        setWebChromeClient(new WVUCWebChromeClient() { // from class: com.ali.user.open.core.webview.MemberUCWebView.2
            @Override // android.taobao.windvane.extra.p001uc.WVUCWebChromeClient, com.p1574uc.webview.export.WebChromeClient
            public void onReceivedTitle(WebView webView, String str) {
                super.onReceivedTitle(webView, str);
                iWebViewClient.onReceivedTitle(str);
            }
        });
        setDownloadListener(new UCDownloadListener(context));
    }
}
