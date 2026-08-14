package com.anythink.core.basead.p106ui.web;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.anythink.core.basead.p104a.C4468e;
import com.anythink.core.common.p121h.C4660ce;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.res.C5094d;

/* JADX INFO: renamed from: com.anythink.core.basead.ui.web.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4486a extends WebViewClient {

    /* JADX INFO: renamed from: a */
    private InterfaceC4487b f10522a;

    public C4486a(InterfaceC4487b interfaceC4487b) {
        this.f10522a = interfaceC4487b;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        InterfaceC4487b interfaceC4487b = this.f10522a;
        if (interfaceC4487b != null) {
            interfaceC4487b.mo7524c(str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (!TextUtils.isEmpty(str) && !C5094d.f16966a.equals(str)) {
            InterfaceC4487b interfaceC4487b = this.f10522a;
            if (interfaceC4487b != null) {
                interfaceC4487b.mo7521a(str);
            }
            InterfaceC4487b interfaceC4487b2 = this.f10522a;
            if (interfaceC4487b2 != null && interfaceC4487b2.mo7525c()) {
                C4660ce c4660ceM7425a = C4468e.m7425a(webView.getContext(), str, this.f10522a.mo7526d());
                if (c4660ceM7425a.f13194m) {
                    InterfaceC4487b interfaceC4487b3 = this.f10522a;
                    if (interfaceC4487b3 != null) {
                        interfaceC4487b3.mo7520a(c4660ceM7425a);
                    }
                    return true;
                }
                InterfaceC4487b interfaceC4487b4 = this.f10522a;
                if (interfaceC4487b4 != null) {
                    interfaceC4487b4.mo7520a(c4660ceM7425a);
                }
                C4660ce c4660ceM7426a = C4468e.m7426a(str);
                InterfaceC4487b interfaceC4487b5 = this.f10522a;
                if (interfaceC4487b5 != null) {
                    interfaceC4487b5.mo7520a(c4660ceM7426a);
                }
                if (!TextUtils.equals(c4660ceM7426a.f13196o, str)) {
                    webView.loadUrl(c4660ceM7426a.f13196o);
                    return true;
                }
            }
            if (!C5202p.m14674d(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        InterfaceC4487b interfaceC4487b = this.f10522a;
        if (interfaceC4487b != null) {
            interfaceC4487b.mo7523b(str);
            WebProgressBarView webProgressBarViewMo7518a = this.f10522a.mo7518a();
            if (webProgressBarViewMo7518a != null) {
                webProgressBarViewMo7518a.setVisibility(0);
                webProgressBarViewMo7518a.setProgress(0);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        InterfaceC4487b interfaceC4487b = this.f10522a;
        if (interfaceC4487b != null) {
            interfaceC4487b.mo7519a(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(26)
    public final boolean onRenderProcessGone(@Nullable WebView webView, @Nullable RenderProcessGoneDetail renderProcessGoneDetail) {
        InterfaceC4487b interfaceC4487b = this.f10522a;
        if (interfaceC4487b == null) {
            return true;
        }
        interfaceC4487b.mo7522b();
        return true;
    }
}
