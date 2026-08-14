package p007cj.mobile.p013jt.core.p014ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.HashMap;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2310e1;
import p007cj.mobile.p013jt.core.modle.C2462d0;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2569h extends WebViewClient {

    /* JADX INFO: renamed from: a */
    public final Context f4008a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2556g f4009b;

    /* JADX INFO: renamed from: c */
    public boolean f4010c = false;

    /* JADX INFO: renamed from: d */
    public final HashMap f4011d = new HashMap();

    public C2569h(Context context, InterfaceC2556g interfaceC2556g) {
        this.f4008a = context;
        this.f4009b = interfaceC2556g;
    }

    /* JADX INFO: renamed from: a */
    public final void m1766a(Context context, String str, String str2) {
        try {
            String scheme = Uri.parse(str).getScheme();
            HashMap map = C2462d0.m1686a().f3671b;
            if (map != null) {
                for (String str3 : map.keySet()) {
                    if (!TextUtils.isEmpty(str3) && scheme != null && scheme.equals(str3)) {
                        if (this.f4011d.containsKey(scheme)) {
                            Integer num = (Integer) this.f4011d.get(scheme);
                            if (num != null) {
                                this.f4011d.put(scheme, Integer.valueOf(num.intValue() + 1));
                            }
                        } else {
                            this.f4011d.put(scheme, 0);
                        }
                        Integer num2 = (Integer) map.get(scheme);
                        Integer num3 = (Integer) this.f4011d.get(scheme);
                        if (num2 == null || num3 == null || num3.intValue() >= num2.intValue()) {
                            C2168a.m1335a("Deeplink blocked: " + scheme);
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (this.f4010c) {
            try {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.addFlags(268435456);
                intent.setData(Uri.parse(str));
                if (!C2310e1.m1476a(str2)) {
                    intent.putExtra("android.intent.extra.REFERRER", Uri.parse("android-app://" + str2));
                }
                context.startActivity(intent);
                C2168a.m1335a("has app deepLink jump success");
            } catch (Exception unused) {
                C2168a.m1335a("no app deepLink jump failed");
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        InterfaceC2556g interfaceC2556g = this.f4009b;
        if (interfaceC2556g != null) {
            ((JuTuiWebActivity) interfaceC2556g).m1743a(webView.getProgress(), false, true);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        InterfaceC2556g interfaceC2556g = this.f4009b;
        if (interfaceC2556g != null) {
            ((JuTuiWebActivity) interfaceC2556g).m1743a(webView.getProgress(), true, false);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return false;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            String string = webResourceRequest.getUrl().toString();
            if (!TextUtils.isEmpty(string) && Uri.parse(string).getScheme() != null) {
                String lowerCase = Uri.parse(string).getScheme().toLowerCase();
                if (!lowerCase.equals("http") && !lowerCase.equals("https")) {
                    InterfaceC2556g interfaceC2556g = this.f4009b;
                    m1766a(this.f4008a, string, interfaceC2556g != null ? ((JuTuiWebActivity) interfaceC2556g).f3924e : null);
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }
}
