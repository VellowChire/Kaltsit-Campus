package com.smartdigimkt.p1403s2;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.alibaba.fastjson.support.spring.FastJsonJsonView;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18479n;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1434x2.C19196a;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.smartdigimkt.s2.u */
/* JADX INFO: loaded from: classes6.dex */
public final class C18859u extends WebViewClient {

    /* JADX INFO: renamed from: a */
    public InterfaceC18841c f68857a;

    /* JADX INFO: renamed from: b */
    public C18845g f68858b;

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        InterfaceC18841c interfaceC18841c = this.f68857a;
        if (interfaceC18841c != null) {
            interfaceC18841c.mo77590a(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        InterfaceC18841c interfaceC18841c = this.f68857a;
        if (interfaceC18841c != null) {
            interfaceC18841c.mo77591a(webView, str, bitmap);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        InterfaceC18841c interfaceC18841c = this.f68857a;
        if (interfaceC18841c != null) {
            interfaceC18841c.mo77594a(webView, i, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        sslError.toString();
        InterfaceC18841c interfaceC18841c = this.f68857a;
        if (interfaceC18841c != null) {
            interfaceC18841c.mo77595a(webView, sslErrorHandler, sslError);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (("onRenderProcessGone:" + renderProcessGoneDetail) != null) {
            renderProcessGoneDetail.toString();
        }
        if (webView != null) {
            try {
                ViewGroup viewGroup = (ViewGroup) webView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(webView);
                }
                if (webView instanceof WTWebView) {
                    ((WTWebView) webView).release();
                } else {
                    webView.destroy();
                }
            } catch (Throwable unused) {
            }
        }
        InterfaceC18841c interfaceC18841c = this.f68857a;
        if (interfaceC18841c != null) {
            interfaceC18841c.mo77593a(webView);
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        Bitmap bitmapM77462b;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayInputStream byteArrayInputStream;
        WebResourceResponse webResourceResponse = null;
        if (str.startsWith("file:")) {
            String str2 = "";
            String strReplace = str.replace("file://", "");
            String strM77470b = C18479n.m77464a().m77470b(6);
            try {
                File canonicalFile = new File(strReplace).getCanonicalFile();
                File canonicalFile2 = new File(strM77470b).getCanonicalFile();
                if (canonicalFile.exists() && canonicalFile2.exists()) {
                    if (canonicalFile.getPath().startsWith(canonicalFile2.getPath())) {
                        if (str.endsWith(".js")) {
                            str2 = FastJsonJsonView.DEFAULT_JSONP_CONTENT_TYPE;
                        } else if (str.endsWith(".html")) {
                            str2 = "text/html";
                        } else if (str.endsWith(".css")) {
                            str2 = "text/css";
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            try {
                                File file = new File(strReplace);
                                if (file.exists()) {
                                    return new WebResourceResponse(str2, "UTF-8", new FileInputStream(file));
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
            return null;
        }
        try {
            if (!TextUtils.isEmpty(str) && AbstractC18846h.m77598a(str).startsWith("image") && (bitmapM77462b = C18478m.m77456a(C19229g.m78213f().m78225d()).m77462b(new C18480o(1, str), 0, 0)) != null && !bitmapM77462b.isRecycled()) {
                String strM77598a = AbstractC18846h.m77598a(str);
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmapM77462b.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                        byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused2) {
                        }
                    } catch (Exception unused3) {
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception unused4) {
                            }
                        }
                        byteArrayInputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception unused5) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception unused6) {
                    byteArrayOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    byteArrayOutputStream = null;
                }
                webResourceResponse = new WebResourceResponse(strM77598a, SymbolExpUtil.CHARSET_UTF8, byteArrayInputStream);
            }
        } catch (Throwable th4) {
            th4.getMessage();
        }
        return webResourceResponse != null ? webResourceResponse : super.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) throws C19196a {
        if (TextUtils.isEmpty(str) || !str.startsWith("atwt:")) {
            InterfaceC18841c interfaceC18841c = this.f68857a;
            if (interfaceC18841c != null) {
                interfaceC18841c.mo77592b(webView, str);
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }
        if (!TextUtils.isEmpty(str) && str.startsWith("atwt:")) {
            C18845g c18845g = this.f68858b;
            c18845g.getClass();
            if (AbstractC18846h.f68839a[0].equals("atwt:")) {
                c18845g.f68836a = AbstractC18846h.f68840b;
                this.f68858b.m77597a(str);
            }
        }
        return true;
    }
}
