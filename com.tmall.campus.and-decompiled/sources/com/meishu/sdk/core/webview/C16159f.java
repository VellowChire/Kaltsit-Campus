package com.meishu.sdk.core.webview;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.service.C16043d;
import com.meishu.sdk.core.utils.C16100m0;
import com.meishu.sdk.core.utils.C16109p0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.webview.listener.InterfaceC16175f;
import com.meishu.sdk.core.webview.listener.InterfaceC16176g;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.ArrayList;
import java.util.Iterator;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.core.webview.f */
/* JADX INFO: compiled from: FreedomWebViewClient.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16159f extends C16177m {

    /* JADX INFO: renamed from: e */
    public final C16160g f60411e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f60412f;

    /* JADX INFO: renamed from: g */
    public InterfaceC16175f f60413g;

    public C16159f(Context context, String str, @NotNull C16160g c16160g) {
        super(context);
        this.f60412f = true;
        this.f60411e = c16160g;
    }

    @Override // com.meishu.sdk.core.webview.C16177m
    /* JADX INFO: renamed from: a */
    public boolean mo72046a(Intent intent) {
        if (!this.f60412f) {
            return false;
        }
        try {
            InterfaceC16175f interfaceC16175f = this.f60413g;
            if (interfaceC16175f != null) {
                interfaceC16175f.onDPStart();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        final boolean[] zArr = {false};
        final C16100m0 c16100m0 = new C16100m0(1500L, true);
        C16109p0.b.f60246a.f60245a = new C16109p0.a() { // from class: com.meishu.sdk.core.webview.f$$ExternalSyntheticLambda0
            @Override // com.meishu.sdk.core.utils.C16109p0.a
            /* JADX INFO: renamed from: a */
            public final void mo71879a(boolean z) {
                this.f$0.m72045a(zArr, c16100m0, z);
            }
        };
        C16043d.m71785a(c16100m0);
        zArr[0] = super.mo72046a(intent);
        StringBuilder sbM71655a = C15897a.m71655a("super.jump res:");
        sbM71655a.append(zArr[0]);
        LogUtil.dev("FreedomWebViewClient", sbM71655a.toString());
        if (!zArr[0]) {
            boolean z = c16100m0.f60231e;
            try {
                InterfaceC16175f interfaceC16175f2 = this.f60413g;
                if (interfaceC16175f2 != null) {
                    interfaceC16175f2.onJumpDPRes(false, z);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            C16109p0.b.f60246a.f60245a = null;
            C16043d.m71788b(c16100m0);
        }
        return zArr[0];
    }

    @Override // com.meishu.sdk.core.webview.C16177m, android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        boolean z;
        boolean z2;
        LogUtil.dev("FreedomWebViewClient", "onPageFinished:" + str);
        super.onPageFinished(webView, str);
        C16160g c16160g = this.f60411e;
        c16160g.getClass();
        try {
            LogUtil.dev("H5LoadSate", "notifyOnPageFinished:" + str);
            if (TextUtils.isEmpty(str)) {
                LogUtil.dev("H5LoadSate", "notifyOnPageFinished url null");
                return;
            }
            if (!c16160g.f60416c.contains(str)) {
                c16160g.f60416c.add(str);
            }
            if (c16160g.f60414a.isEmpty()) {
                LogUtil.dev("H5LoadSate", "notifyOnPageFinished listener null");
                return;
            }
            try {
                ArrayList arrayList = null;
                for (InterfaceC16176g interfaceC16176g : new ArrayList(c16160g.f60414a)) {
                    try {
                        z = false;
                        z2 = c16160g.f60416c.size() == 1 && str.equals(c16160g.f60418e);
                        try {
                            if (!TextUtils.isEmpty(str) && c16160g.f60416c.contains(str) && !c16160g.f60415b.containsKey(str) && !C16181q.m72068a(str)) {
                                z = true;
                            }
                        } catch (Exception unused) {
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    if (!interfaceC16176g.onPageFinished(str, z2, z, c16160g.m72047a(str))) {
                        LogUtil.dev("H5LoadSate", "notifyOnPageFinished nokeep");
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(interfaceC16176g);
                    }
                }
                if (arrayList != null) {
                    c16160g.f60414a.removeAll(arrayList);
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        LogUtil.dev("FreedomWebViewClient", "onPageStarted:" + str);
        C16160g c16160g = this.f60411e;
        c16160g.getClass();
        try {
            c16160g.f60417d = str;
            LogUtil.dev("H5LoadSate", "notifyOnPageStarted:" + str);
            if (!TextUtils.isEmpty(str) && !c16160g.f60414a.isEmpty()) {
                try {
                    Iterator it = new ArrayList(c16160g.f60414a).iterator();
                    while (it.hasNext()) {
                        try {
                            ((InterfaceC16176g) it.next()).onPageStarted(str);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        try {
            LogUtil.dev("FreedomWebViewClient", "onReceivedError1:" + webView.getUrl() + TextNode.PADDING_TEXT + webResourceRequest.getUrl());
            this.f60411e.m72049a(webResourceRequest.getUrl().toString(), -1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        try {
            int statusCode = webResourceResponse.getStatusCode();
            LogUtil.dev("FreedomWebViewClient", "onReceivedHttpError " + webResourceRequest.isForMainFrame() + " statusCode:" + statusCode + SymbolExpUtil.SYMBOL_COLON + webView.getUrl() + TextNode.PADDING_TEXT + webResourceRequest.getUrl());
            if (statusCode == 404 || statusCode >= 500) {
                this.f60411e.m72049a(webResourceRequest.getUrl().toString(), statusCode);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        StringBuilder sbM71655a = C15897a.m71655a("onReceivedSslError:");
        sbM71655a.append(webView.getUrl());
        sbM71655a.append(TextNode.PADDING_TEXT);
        sbM71655a.append(sslError.toString());
        LogUtil.dev("FreedomWebViewClient", sbM71655a.toString());
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        StringBuilder sbM71655a = C15897a.m71655a("onReceivedError2:");
        sbM71655a.append(webView.getUrl());
        sbM71655a.append("  ");
        sbM71655a.append(i);
        sbM71655a.append("  ");
        sbM71655a.append(str);
        sbM71655a.append(TextNode.PADDING_TEXT);
        sbM71655a.append(str2);
        LogUtil.dev("FreedomWebViewClient", sbM71655a.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m72045a(boolean[] zArr, C16100m0 c16100m0, boolean z) {
        LogUtil.dev("FreedomWebViewClient", "h5 openDeepLink res :" + z);
        if (zArr[0]) {
            boolean z2 = c16100m0.f60231e;
            try {
                InterfaceC16175f interfaceC16175f = this.f60413g;
                if (interfaceC16175f != null) {
                    interfaceC16175f.onJumpDPRes(z, z2);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
