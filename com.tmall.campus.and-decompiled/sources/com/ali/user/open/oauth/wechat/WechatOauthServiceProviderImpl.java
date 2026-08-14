package com.ali.user.open.oauth.wechat;

import android.app.Activity;
import android.content.Context;
import com.ali.user.open.oauth.AppCredential;
import com.ali.user.open.oauth.OauthCallback;
import com.ali.user.open.oauth.base.BaseOauthServiceProviderImpl;
import com.tencent.p1478mm.opensdk.modelmsg.SendAuth;
import com.tencent.p1478mm.opensdk.openapi.IWXAPI;
import com.tencent.p1478mm.opensdk.openapi.WXAPIFactory;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class WechatOauthServiceProviderImpl extends BaseOauthServiceProviderImpl {
    public static final String TAG = "oa.WechatOauthServiceProviderImpl";
    private OauthCallback mWechatOauthCallback;

    @Override // com.ali.user.open.oauth.OauthServiceProvider
    public boolean isLoginUrl(String str) {
        return false;
    }

    @Override // com.ali.user.open.oauth.OauthServiceProvider
    public void logout(Context context, String str) {
    }

    @Override // com.ali.user.open.oauth.OauthServiceProvider
    public void oauth(Activity activity, String str, AppCredential appCredential, Map<String, String> map, OauthCallback oauthCallback) {
        if (activity == null) {
            oauthCallback.onFail("wechat", 401, "activity is null");
            return;
        }
        if (appCredential == null) {
            oauthCallback.onFail("wechat", 402, "appCredential is null");
            return;
        }
        WechatAuthRespHandler.getInstance().addOauthCallback(oauthCallback);
        IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(activity.getApplicationContext(), appCredential.appKey, true);
        iwxapiCreateWXAPI.registerApp(appCredential.appKey);
        SendAuth.Req req = new SendAuth.Req();
        req.scope = "snsapi_userinfo";
        req.state = "none";
        iwxapiCreateWXAPI.sendReq(req);
    }
}
