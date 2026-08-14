package com.ali.user.mobile.ability.webview;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.net.http.SslError;
import android.taobao.windvane.extra.p001uc.WVUCWebViewClient;
import com.ali.user.mobile.base.p020ui.BaseActivity;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.security.biz.C2950R;
import com.p1574uc.webview.export.SslErrorHandler;
import com.p1574uc.webview.export.WebView;
import java.lang.ref.WeakReference;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public class LoginWebViewClient extends WVUCWebViewClient {
    protected boolean firstAlert;
    protected boolean proceed;
    protected WeakReference<Activity> reference;

    public boolean overrideUrlLoading(WebView webView, String str) {
        return true;
    }

    public LoginWebViewClient(Activity activity) {
        super(activity);
        this.firstAlert = true;
        this.proceed = false;
        this.reference = new WeakReference<>(activity);
    }

    @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (this.reference.get() != null) {
            try {
                if (overrideUrlLoading(webView, str)) {
                    return true;
                }
            } catch (Exception e) {
                TLogAdapter.m1845e("WebViewActivity", "webview内跳转地址有问题" + str, e);
            }
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
    public void onReceivedSslError(WebView webView, final SslErrorHandler sslErrorHandler, SslError sslError) {
        TLogAdapter.m1844e("WebViewActivity", "已忽略证书校验的错误！");
        Properties properties = new Properties();
        if (webView.getUrl() != null) {
            properties.setProperty("url", webView.getUrl());
        }
        UserTrackAdapter.sendUT("Event_ReceivedSslError", properties);
        Activity activity = this.reference.get();
        if (!this.firstAlert) {
            if (this.proceed) {
                sslErrorHandler.proceed();
                return;
            } else {
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                return;
            }
        }
        String string = webView.getContext().getResources().getString(C2950R.string.aliuser_ssl_error_title);
        String string2 = webView.getContext().getResources().getString(C2950R.string.aliuser_ssl_error_info);
        String string3 = webView.getContext().getResources().getString(C2950R.string.aliuser_confirm);
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.ali.user.mobile.ability.webview.LoginWebViewClient.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                sslErrorHandler.proceed();
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
                LoginWebViewClient.this.proceed = true;
            }
        };
        String string4 = webView.getContext().getResources().getString(C2950R.string.aliuser_cancel);
        DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: com.ali.user.mobile.ability.webview.LoginWebViewClient.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                sslErrorHandler.cancel();
                LoginWebViewClient.this.proceed = false;
                if (dialogInterface != null) {
                    dialogInterface.dismiss();
                }
            }
        };
        if (activity instanceof BaseActivity) {
            ((BaseActivity) activity).alert(string, string2, string3, onClickListener, string4, onClickListener2);
            this.firstAlert = false;
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(webView.getContext());
        builder.setPositiveButton(string3, onClickListener);
        builder.setNeutralButton(string4, onClickListener2);
        try {
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setTitle(string);
            alertDialogCreate.setMessage(string2);
            alertDialogCreate.show();
            this.firstAlert = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
