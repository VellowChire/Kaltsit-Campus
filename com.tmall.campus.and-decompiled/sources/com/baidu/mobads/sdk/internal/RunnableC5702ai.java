package com.baidu.mobads.sdk.internal;

import android.webkit.WebView;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.ai */
/* JADX INFO: loaded from: classes2.dex */
class RunnableC5702ai implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ JSONObject f21041a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ WebView f21042b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C5698ae f21043c;

    public RunnableC5702ai(C5698ae c5698ae, JSONObject jSONObject, WebView webView) {
        this.f21043c = c5698ae;
        this.f21041a = jSONObject;
        this.f21042b = webView;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f21041a == null || this.f21042b == null) {
            return;
        }
        this.f21042b.loadUrl("javascript:window.sdkCallback.userInteractCb(\"" + this.f21041a.toString().replace("\"", "\\\"") + "\")");
    }
}
