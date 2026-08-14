package com.baidu.oauth.sdkbqt.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mobads.sdk.internal.p232b.C5721a;
import com.baidu.oauth.sdkbqt.R;
import com.baidu.oauth.sdkbqt.auth.AuthInfo;
import com.baidu.oauth.sdkbqt.auth.BdOauthSdk;
import com.baidu.oauth.sdkbqt.auth.C5837a;
import com.baidu.oauth.sdkbqt.auth.C5846i;
import com.baidu.oauth.sdkbqt.p233a.C5832d;
import com.baidu.oauth.sdkbqt.p233a.C5836i;
import com.p1574uc.webview.base.cyclone.ZipError;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class WebViewActivity extends ActivityC5868a {

    /* JADX INFO: renamed from: a */
    public static final String f22015a = "WebViewActivity";

    /* JADX INFO: renamed from: e */
    public boolean f22016e = false;

    /* JADX INFO: renamed from: f */
    public boolean f22017f = false;

    /* JADX INFO: renamed from: b */
    public final void m18838b() {
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m18839c();
        try {
            AuthInfo authInfo = BdOauthSdk.getAuthInfo();
            if (authInfo != null && authInfo.getFindViewDelegate() != null) {
                setContentView(authInfo.getFindViewDelegate().oauthResID(C5721a.b.f21239a));
            } else {
                setContentView(R.layout.layout_bd_oauth_sdk_webview_with_title);
            }
            this.f22016e = TextUtils.isEmpty(new C5837a().m18758a(this));
            m18838b();
            setupViews();
        } catch (Throwable unused) {
            setResult(0, C5836i.m18749a(ZipError.MZ_ZIP_UNDEFINED_ERROR));
            finish();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m18839c() {
        if (getActionBar() != null) {
            getActionBar().hide();
        }
        getWindow().getDecorView().setBackgroundColor(-657931);
    }

    @Override // com.baidu.oauth.sdkbqt.view.ActivityC5868a
    public void setupViews() {
        super.setupViews();
        setTitle("百度");
        String stringExtra = getIntent().getStringExtra("extra_redirect_url");
        String stringExtra2 = getIntent().getStringExtra("extra_qr_code_url");
        String stringExtra3 = getIntent().getStringExtra("extra_scope");
        boolean booleanExtra = getIntent().getBooleanExtra("extra_degrade_h5_auth", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("extra_degrade_exempt_auth_page", false);
        this.oauthWebView.m18801a(new C5874j(this));
        C5875k c5875k = new C5875k(this, stringExtra, stringExtra2, stringExtra3);
        C5846i.c cVar = new C5846i.c();
        cVar.f21977b = stringExtra;
        cVar.f21976a = c5875k;
        this.oauthWebView.m18798a(cVar);
        String stringExtra4 = getIntent().getStringExtra("extra_oauth_state");
        if (getIntent().getIntExtra("extra_guid_type", 0) == 1) {
            HashMap map = new HashMap();
            map.put("client", "android");
            map.put("clientfrom", "native");
            map.put("suppcheck", "1");
            map.put("oauth_redirect_uri", stringExtra);
            map.put("getauthorizationcode", "1");
            this.oauthWebView.m18804a(stringExtra2, (Map<String, String>) map);
            return;
        }
        if (booleanExtra2) {
            this.oauthWebView.m18809c(stringExtra4);
        } else if (booleanExtra) {
            this.oauthWebView.m18807b(stringExtra4);
        } else {
            this.oauthWebView.m18802a(stringExtra4);
        }
    }

    @Override // com.baidu.oauth.sdkbqt.view.ActivityC5868a
    public void onFinish() {
        setResult(0, C5836i.m18749a(-205));
        finish();
    }

    /* JADX INFO: renamed from: a */
    public final Intent m18837a(int i) {
        Intent intent = new Intent();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", i);
            jSONObject.put("showLogin", this.f22016e ? "1" : "0");
            jSONObject.put("finishLogin", this.f22017f ? "1" : "0");
        } catch (JSONException e) {
            C5832d.m18730a(e);
        }
        intent.putExtra("extra_oauth_result_json", jSONObject.toString());
        return intent;
    }
}
