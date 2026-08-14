package com.ali.user.open.core.webview;

import android.app.Activity;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes2.dex */
public interface IWebViewProxy {
    void addBridgeObject(String str, Object obj);

    boolean canGoBack();

    void destroy();

    ViewParent getParent();

    String getUrl();

    View getWebView(Activity activity);

    void goBack();

    void loadUrl(String str);

    void onResume();

    void removeAllViews();

    void resumeTimers();
}
