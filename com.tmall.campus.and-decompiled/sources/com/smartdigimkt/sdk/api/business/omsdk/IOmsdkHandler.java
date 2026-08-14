package com.smartdigimkt.sdk.api.business.omsdk;

import android.content.Context;
import android.webkit.WebView;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1390q1.InterfaceC18489a;

/* JADX INFO: loaded from: classes6.dex */
public interface IOmsdkHandler {
    InterfaceC18489a createNativeAdSession(Context context, boolean z, AbstractC18074c abstractC18074c, C18016a c18016a);

    InterfaceC18489a createWebViewAdSession(Context context, WebView webView, AbstractC18074c abstractC18074c, C18016a c18016a);

    String getOmsdkVersion();

    String injectScriptContentIntoHtml(String str, AbstractC18074c abstractC18074c, C18016a c18016a);

    boolean supportOmsdk();
}
