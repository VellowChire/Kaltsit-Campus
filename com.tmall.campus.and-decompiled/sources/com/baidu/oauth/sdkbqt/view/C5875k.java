package com.baidu.oauth.sdkbqt.view;

import android.content.Intent;
import com.baidu.oauth.sdkbqt.auth.C5846i;
import com.baidu.oauth.sdkbqt.p233a.C5832d;
import com.p1574uc.webview.base.cyclone.ZipError;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.xstate.util.XStateConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.view.k */
/* JADX INFO: loaded from: classes2.dex */
public class C5875k implements C5846i.d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f22029a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f22030b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f22031c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ WebViewActivity f22032d;

    public C5875k(WebViewActivity webViewActivity, String str, String str2, String str3) {
        this.f22032d = webViewActivity;
        this.f22029a = str;
        this.f22030b = str2;
        this.f22031c = str3;
    }

    @Override // com.baidu.oauth.sdkbqt.auth.C5846i.d
    /* JADX INFO: renamed from: a */
    public void mo18821a(String str) {
        JSONObject jSONObject;
        int iOptInt;
        C5832d.m18729a(WebViewActivity.f22015a, "the url of BdOauthWebCallback is " + str);
        Intent intent = new Intent();
        try {
            jSONObject = new JSONObject(str);
            iOptInt = jSONObject.optInt("errNo");
        } catch (JSONException e) {
            C5832d.m18730a(e);
            WebViewActivity webViewActivity = this.f22032d;
            webViewActivity.setResult(0, webViewActivity.m18837a(ZipError.MZ_ZIP_UNDEFINED_ERROR));
        }
        if (iOptInt == -301) {
            WebViewActivity webViewActivity2 = this.f22032d;
            webViewActivity2.setResult(0, webViewActivity2.m18837a(-205));
            this.f22032d.finish();
            return;
        }
        String str2 = "1";
        if (iOptInt == 80103 || iOptInt == 80104) {
            C5832d.m18729a(WebViewActivity.f22015a, "oauth_sso_hash is old, just need generate a new value");
            HashMap map = new HashMap();
            map.put("client", "android");
            map.put("clientfrom", "native");
            map.put("suppcheck", "1");
            map.put("oauth_redirect_uri", this.f22029a);
            map.put("getauthorizationcode", "1");
            this.f22032d.oauthWebView.m18804a(this.f22030b, (Map<String, String>) map);
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(XStateConstants.KEY_ACCESS_TOKEN, jSONObject.optString("access_token"));
        jSONObject2.put("openid", jSONObject.optString("openid"));
        jSONObject2.put("expiresIn", jSONObject.optString("expires_in"));
        jSONObject2.put("scope", this.f22031c);
        jSONObject2.put("code", jSONObject.optString("authorization_code"));
        if (!this.f22032d.f22016e) {
            str2 = "0";
        }
        jSONObject2.put("showLogin", str2);
        jSONObject.put("state", jSONObject.optString("state"));
        intent.putExtra("extra_oauth_result_json", jSONObject2.toString());
        this.f22032d.setResult(-1, intent);
        this.f22032d.finish();
    }
}
