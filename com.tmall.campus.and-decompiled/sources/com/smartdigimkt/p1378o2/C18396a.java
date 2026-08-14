package com.smartdigimkt.p1378o2;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.anythink.core.common.res.C5094d;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.C18082k;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1437y.AbstractC19210e;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.web.WebProgressBarView;

/* JADX INFO: renamed from: com.smartdigimkt.o2.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18396a extends WebViewClient {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18397b f68089a;

    /* JADX INFO: renamed from: b */
    public int f68090b = 0;

    /* JADX INFO: renamed from: c */
    public boolean f68091c = false;

    /* JADX INFO: renamed from: d */
    public boolean f68092d = false;

    /* JADX INFO: renamed from: e */
    public int f68093e = 0;

    public C18396a(InterfaceC18397b interfaceC18397b) {
        this.f68089a = interfaceC18397b;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        InterfaceC18397b interfaceC18397b = this.f68089a;
        if (interfaceC18397b != null) {
            interfaceC18397b.onWebPageFinish(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        InterfaceC18397b interfaceC18397b = this.f68089a;
        if (interfaceC18397b != null) {
            interfaceC18397b.onWebPageStart(webView, str);
            WebProgressBarView webProgressBarView = this.f68089a.getWebProgressBarView();
            if (webProgressBarView != null) {
                webProgressBarView.setVisibility(0);
                webProgressBarView.setProgress(0);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        InterfaceC18397b interfaceC18397b = this.f68089a;
        if (interfaceC18397b != null) {
            interfaceC18397b.onWebPageLoadError(webView, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        InterfaceC18397b interfaceC18397b = this.f68089a;
        if (interfaceC18397b == null) {
            return true;
        }
        interfaceC18397b.onWebFinish();
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        int i;
        if (!this.f68091c) {
            if (this.f68092d && (i = this.f68093e) > 0) {
                int i2 = this.f68090b + 1;
                this.f68090b = i2;
                if (i2 > i) {
                    this.f68091c = true;
                    InterfaceC18397b interfaceC18397b = this.f68089a;
                    if (interfaceC18397b != null) {
                        AbstractC18074c baseAdContent = interfaceC18397b.getBaseAdContent();
                        C18016a baseAdRequestInfo = this.f68089a.getBaseAdRequestInfo();
                        if (baseAdContent != null && baseAdRequestInfo != null) {
                            AbstractC19029h.m77925a(baseAdContent, baseAdRequestInfo, "3", this.f68089a.getOriginalUrl());
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(str) && !C5094d.f16966a.equals(str)) {
                InterfaceC18397b interfaceC18397b2 = this.f68089a;
                if (interfaceC18397b2 != null) {
                    interfaceC18397b2.recordRedirectUrl(str);
                }
                InterfaceC18397b interfaceC18397b3 = this.f68089a;
                if (interfaceC18397b3 != null && interfaceC18397b3.supportDeeplinkJump()) {
                    C18082k c18082kM78175a = AbstractC19210e.m78175a(webView.getContext(), str, this.f68089a.getBaseAdContent());
                    if (c18082kM78175a.f67089b) {
                        InterfaceC18397b interfaceC18397b4 = this.f68089a;
                        if (interfaceC18397b4 != null) {
                            interfaceC18397b4.callbackClickResult(c18082kM78175a);
                        }
                        return true;
                    }
                    InterfaceC18397b interfaceC18397b5 = this.f68089a;
                    if (interfaceC18397b5 != null) {
                        interfaceC18397b5.callbackClickResult(c18082kM78175a);
                    }
                    C18082k c18082kM78187d = AbstractC19210e.m78187d(str);
                    InterfaceC18397b interfaceC18397b6 = this.f68089a;
                    if (interfaceC18397b6 != null) {
                        interfaceC18397b6.callbackClickResult(c18082kM78187d);
                    }
                    if (!TextUtils.equals(c18082kM78187d.f67091d, str)) {
                        webView.loadUrl(c18082kM78187d.f67091d);
                        return true;
                    }
                }
                char[] cArr = AbstractC19247k.f70998a;
                if (!AbstractC19247k.f71005h.matcher(str.toLowerCase()).matches()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
}
