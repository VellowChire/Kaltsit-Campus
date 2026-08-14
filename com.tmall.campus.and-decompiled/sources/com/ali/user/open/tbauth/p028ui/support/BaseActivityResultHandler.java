package com.ali.user.open.tbauth.p028ui.support;

import android.app.Activity;
import android.content.Intent;
import android.webkit.WebView;
import com.ali.user.open.core.trace.SDKLogger;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseActivityResultHandler implements ActivityResultHandler {
    private static final String TAG = "system";

    public abstract void onCallbackContext(int i, int i2, Intent intent, Activity activity, Map<Class<?>, Object> map, WebView webView);

    @Override // com.ali.user.open.tbauth.p028ui.support.ActivityResultHandler
    public void onActivityResult(int i, int i2, int i3, Intent intent, Activity activity, Map<Class<?>, Object> map, WebView webView) {
        if (i == 1) {
            onCallbackContext(i2, i3, intent, activity, map, webView);
            return;
        }
        SDKLogger.m1852e("system", "Unrecognized source " + i);
    }
}
