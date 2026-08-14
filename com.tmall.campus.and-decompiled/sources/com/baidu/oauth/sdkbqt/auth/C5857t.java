package com.baidu.oauth.sdkbqt.auth;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.baidu.oauth.sdkbqt.p233a.C5832d;
import com.baidu.oauth.sdkbqt.p233a.C5835h;
import com.baidu.oauth.sdkbqt.result.C5867b;
import com.p1574uc.webview.base.cyclone.ZipError;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.t */
/* JADX INFO: loaded from: classes2.dex */
public class C5857t extends WebViewClient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5846i f21998a;

    public C5857t(C5846i c5846i) {
        this.f21998a = c5846i;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        C5832d.m18729a(C5846i.f21954b, "override the loading url that is " + str);
        if (!TextUtils.isEmpty(str) && str.contains(BdOauthSdk.getAuthInfo().getRedirectUrl())) {
            HashMap<String, String> mapM18739a = C5835h.m18739a(str.substring(str.indexOf("#") + 1, str.length()));
            C5867b c5867b = new C5867b();
            if (mapM18739a.containsKey("error")) {
                c5867b.setResultCode(ZipError.MZ_ZIP_UNSUPPORTED_METHOD);
                c5867b.setResultMsg(mapM18739a.get("error_description"));
                this.f21998a.f21968s.onFailure(c5867b);
            } else {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("code", mapM18739a.get("code"));
                    jSONObject.put("state", mapM18739a.get("state"));
                    jSONObject.put("showLogin", this.f21998a.f21961j ? "1" : "0");
                    jSONObject.put("finishLogin", "1");
                    c5867b.f22014a = jSONObject;
                    c5867b.setResultCode(0);
                    this.f21998a.f21968s.onSuccess(c5867b);
                } catch (JSONException e) {
                    C5832d.m18730a(e);
                    c5867b.setResultCode(ZipError.MZ_ZIP_UNDEFINED_ERROR);
                    this.f21998a.f21968s.onFailure(c5867b);
                }
            }
            this.f21998a.m18808c();
            return true;
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        if (!C5835h.m18742a(this.f21998a.getContext()) && !str.startsWith("javascript:")) {
            this.f21998a.m18817i();
        }
        this.f21998a.f21966o.m18828a(str);
        this.f21998a.f21965n.postDelayed(this.f21998a.f21966o, this.f21998a.f21964m);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        this.f21998a.m18816h();
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (C5835h.m18742a(this.f21998a.getContext()) && this.f21998a.f21958g != null && this.f21998a.f21958g.getVisibility() != 4) {
            this.f21998a.f21958g.setVisibility(4);
        }
        if (this.f21998a.f21956e != null) {
            this.f21998a.loadUrl("javascript:prompt(JSON.stringify({action:{name:'action_set_title',params:[document.title, 'prompt_on_cancel', 'prompt_on_cancel']}}));");
        }
        this.f21998a.f21965n.removeCallbacks(this.f21998a.f21966o);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        this.f21998a.m18816h();
    }
}
