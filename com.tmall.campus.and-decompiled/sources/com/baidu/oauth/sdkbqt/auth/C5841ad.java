package com.baidu.oauth.sdkbqt.auth;

import com.baidu.oauth.sdkbqt.callback.AbstractC5864a;
import com.baidu.oauth.sdkbqt.p233a.C5832d;
import com.baidu.oauth.sdkbqt.result.C5866a;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.ad */
/* JADX INFO: loaded from: classes2.dex */
public class C5841ad extends AbstractC5864a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5840ac f21950a;

    public C5841ad(C5840ac c5840ac) {
        this.f21950a = c5840ac;
    }

    @Override // com.baidu.oauth.sdkbqt.callback.OauthCallback
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onSuccess(C5866a c5866a) {
        C5832d.m18729a(C5846i.f21954b, "FE need get a new sso_hash");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 0);
            jSONObject.put("sso_hash", c5866a.f22013a);
        } catch (JSONException e) {
            C5832d.m18730a(e);
        }
        this.f21950a.f21949a.f21970u.confirm(c5866a.f22013a);
    }
}
