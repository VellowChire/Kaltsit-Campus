package com.kwad.components.core.webview;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.kwad.components.core.webview.jshandler.C14035ab;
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
import com.kwad.sdk.core.webview.p1139d.C15248a;
import com.kwad.sdk.core.webview.p1139d.C15251b;
import com.kwad.sdk.utils.C15612ce;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14013a {
    private WebView ade;
    private final Map<String, InterfaceC15240a> aou = new ConcurrentHashMap(32);
    private InterfaceC15240a aov = new C15243d();
    private boolean aow;

    public C14013a(WebView webView) {
        this.ade = webView;
        m64922xZ();
    }

    /* JADX INFO: renamed from: xZ */
    private void m64922xZ() {
        m64923a(new C15248a());
        m64923a(new C15251b());
        m64923a(new C14035ab());
    }

    @JavascriptInterface
    public final void callAdBridge(String str) {
        InterfaceC15242c interfaceC15242c;
        C14994c.m68247d("KSAdJSBridge", "callAdBridge ==" + str);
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
                    interfaceC15242c = new InterfaceC15242c() { // from class: com.kwad.components.core.webview.a.1
                        @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15242c
                        /* JADX INFO: renamed from: b */
                        public final void mo64925b(InterfaceC14555b interfaceC14555b) {
                            C14013a.this.m64921q(c15241b.bcY, new C15245f(interfaceC14555b).toJson().toString());
                        }

                        @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15242c
                        public final void onError(int i, String str2) {
                            C14013a.this.m64921q(c15241b.bcY, new C15244e(i, str2).toJson().toString());
                        }
                    };
                } else {
                    interfaceC15242c = new InterfaceC15242c() { // from class: com.kwad.components.core.webview.a.2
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
            C14994c.m68249e("KSAdJSBridge", "bridgeHandler is null");
        } catch (JSONException e) {
            C14994c.printStackTrace(e);
            C14994c.m68249e("KSAdJSBridge", "callAdBridge JSONException:" + e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public void m64921q(String str, String str2) {
        if (this.aow) {
            C14994c.m68247d("KSAdJSBridge", "callJS after destroy jsInterface, " + str2);
        } else {
            if (TextUtils.isEmpty(str)) {
                C14994c.m68247d("KSAdJSBridge", "callJS callback is empty");
                return;
            }
            C14994c.m68247d("KSAdJSBridge", "callJS callback:+ " + str + "--params: " + str2);
            WebView webView = this.ade;
            if (webView == null) {
                return;
            }
            C15612ce.m71326a(webView, str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m64923a(InterfaceC15240a interfaceC15240a) {
        if (interfaceC15240a == null || TextUtils.isEmpty(interfaceC15240a.getKey())) {
            C14994c.m68249e("KSAdJSBridge", "handler and handler'key cannot be null");
            return;
        }
        if (this.aou.containsKey(interfaceC15240a.getKey())) {
            C14994c.m68249e("KSAdJSBridge", "cannot register handler again, handler: " + interfaceC15240a.getKey());
        }
        this.aou.put(interfaceC15240a.getKey(), interfaceC15240a);
    }

    /* JADX INFO: renamed from: b */
    public final void m64924b(InterfaceC15240a interfaceC15240a) {
        if (!TextUtils.isEmpty(interfaceC15240a.getKey())) {
            this.aou.put(interfaceC15240a.getKey(), interfaceC15240a);
        } else {
            C14994c.m68249e("KSAdJSBridge", "handler and handler'key cannot be null");
        }
    }

    public final void destroy() {
        C14994c.m68254i("KSAdJSBridge", "destroy jsInterface");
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
