package com.ali.user.open.core.webview;

/* JADX INFO: loaded from: classes2.dex */
public interface IWebViewClient {
    void onPageFinished(String str);

    void onPageStarted(String str);

    void onReceivedTitle(String str);

    boolean shouldOverrideUrlLoading(String str);
}
