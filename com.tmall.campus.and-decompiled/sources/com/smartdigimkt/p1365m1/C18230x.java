package com.smartdigimkt.p1365m1;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.smartdigimkt.p1295b1.C17530e;
import com.smartdigimkt.p1383p1.C18448h;
import com.smartdigimkt.p1396r1.C18696p3;

/* JADX INFO: renamed from: com.smartdigimkt.m1.x */
/* JADX INFO: loaded from: classes6.dex */
public final class C18230x extends C17530e {

    /* JADX INFO: renamed from: b */
    public final String f67671b;

    /* JADX INFO: renamed from: c */
    public AbstractC18213g f67672c;

    public C18230x(String str) {
        this.f67671b = str;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        try {
            StringBuilder sb = new StringBuilder("javascript:");
            C18448h c18448hM77417a = C18448h.m77417a();
            sb.append(!TextUtils.isEmpty(c18448hM77417a.f68202a) ? c18448hM77417a.f68202a : C18448h.f68200e);
            webView.evaluateJavascript(sb.toString(), new C18229w());
        } catch (Throwable unused) {
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    @Override // com.smartdigimkt.p1295b1.C17530e, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        AbstractC18213g abstractC18213g;
        try {
            if (!TextUtils.equals(str, this.f67671b) && (abstractC18213g = this.f67672c) != null) {
                ((C18696p3) abstractC18213g).mo77278a(str);
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
