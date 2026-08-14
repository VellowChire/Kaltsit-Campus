package com.smartdigimkt.p1378o2;

import android.webkit.WebView;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.C18082k;
import com.smartdigimkt.sdk.basead.p1406ui.web.WebProgressBarView;

/* JADX INFO: renamed from: com.smartdigimkt.o2.b */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC18397b {
    void callbackClickResult(C18082k c18082k);

    AbstractC18074c getBaseAdContent();

    C18016a getBaseAdRequestInfo();

    String getOriginalUrl();

    WebProgressBarView getWebProgressBarView();

    void onWebFinish();

    void onWebPageFinish(WebView webView, String str);

    void onWebPageLoadError(WebView webView, String str);

    void onWebPageStart(WebView webView, String str);

    void recordRedirectUrl(String str);

    boolean supportDeeplinkJump();
}
