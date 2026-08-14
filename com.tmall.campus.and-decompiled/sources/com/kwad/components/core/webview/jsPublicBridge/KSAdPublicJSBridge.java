package com.kwad.components.core.webview.jsPublicBridge;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.annotation.Keep;
import com.kwad.components.core.webview.jsPublicBridge.p1040a.C14024a;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.core.webview.p1134b.p1137c.C15237b;
import com.kwad.sdk.core.webview.p1138c.C15241b;
import com.kwad.sdk.core.webview.p1138c.C15243d;
import com.kwad.sdk.core.webview.p1138c.C15244e;
import com.kwad.sdk.core.webview.p1138c.C15245f;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.C15612ce;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class KSAdPublicJSBridge {
    private WebView ade;
    private final Map<String, InterfaceC15240a> aou = new ConcurrentHashMap(32);
    private InterfaceC15240a aov = new C15243d();
    private boolean aow;

    public KSAdPublicJSBridge(WebView webView) {
        this.ade = webView;
        m65001yp();
    }

    /* JADX INFO: renamed from: yp */
    private void m65001yp() {
        m64999a(new C14024a());
    }

    /* JADX INFO: renamed from: a */
    private void m64999a(InterfaceC15240a interfaceC15240a) {
        if (!TextUtils.isEmpty(interfaceC15240a.getKey())) {
            if (this.aou.containsKey(interfaceC15240a.getKey())) {
                C14994c.m68249e("KSAdPublicJSBridge", "cannot register handler again, handler: " + interfaceC15240a.getKey());
            }
            this.aou.put(interfaceC15240a.getKey(), interfaceC15240a);
            return;
        }
        C14994c.m68249e("KSAdPublicJSBridge", "handler and handler'key cannot be null");
    }

    @JavascriptInterface
    @Keep
    public void callAdBridge(String str) {
        InterfaceC15242c interfaceC15242c;
        C14994c.m68247d("KSAdPublicJSBridge", "callAdBridge ==" + str);
        try {
            final C15241b c15241b = new C15241b();
            c15241b.parseJson(new JSONObject(str));
            InterfaceC15240a interfaceC15240a = this.aou.get(c15241b.bcX);
            if (interfaceC15240a == null) {
                interfaceC15240a = this.aov;
            }
            WebView webView = this.ade;
            if (webView != null && (webView instanceof KsAdWebView)) {
                KsAdWebView ksAdWebView = (KsAdWebView) webView;
                C15237b.m69562a(ksAdWebView.getLoadUrl(), ksAdWebView.getUniqueId(), c15241b.bcX, c15241b.data);
            }
            if (interfaceC15240a != null) {
                if (!TextUtils.isEmpty(c15241b.bcY)) {
                    interfaceC15242c = new InterfaceC15242c() { // from class: com.kwad.components.core.webview.jsPublicBridge.KSAdPublicJSBridge.1
                        @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15242c
                        /* JADX INFO: renamed from: b */
                        public final void mo64925b(InterfaceC14555b interfaceC14555b) {
                            KSAdPublicJSBridge.this.m65000q(c15241b.bcY, new C15245f(interfaceC14555b).toJson().toString());
                        }

                        @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15242c
                        public final void onError(int i, String str2) {
                            KSAdPublicJSBridge.this.m65000q(c15241b.bcY, new C15244e(i, str2).toJson().toString());
                        }
                    };
                } else {
                    interfaceC15242c = new InterfaceC15242c() { // from class: com.kwad.components.core.webview.jsPublicBridge.KSAdPublicJSBridge.2
                        @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15242c
                        /* JADX INFO: renamed from: b */
                        public final void mo64925b(InterfaceC14555b interfaceC14555b) {
                        }

                        @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15242c
                        public final void onError(int i, String str2) {
                        }
                    };
                }
                interfaceC15240a.mo59961a(c15241b.data, interfaceC15242c);
                return;
            }
            C14994c.m68249e("KSAdPublicJSBridge", "bridgeHandler is null");
        } catch (JSONException e) {
            C14994c.printStackTraceOnly(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public void m65000q(String str, String str2) {
        if (this.aow) {
            C14994c.m68247d("KSAdPublicJSBridge", "callJS after destroy jsInterface, " + str2);
        } else {
            if (TextUtils.isEmpty(str)) {
                C14994c.m68247d("KSAdPublicJSBridge", "callJS callback is empty");
                return;
            }
            C14994c.m68247d("KSAdPublicJSBridge", "callJS callback:+ " + str + "--params: " + str2);
            WebView webView = this.ade;
            if (webView == null) {
                return;
            }
            C15612ce.m71326a(webView, str, str2);
        }
    }

    public final void destroy() {
        C14994c.m68254i("KSAdPublicJSBridge", "destroy jsInterface");
        Iterator<Map.Entry<String, InterfaceC15240a>> it = this.aou.entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC15240a value = it.next().getValue();
            if (value != null) {
                value.onDestroy();
            }
        }
        this.aow = true;
    }
}
