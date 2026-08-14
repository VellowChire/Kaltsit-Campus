package com.ali.user.open.oauth.dingtalk;

import android.app.Activity;
import android.content.Context;
import com.ali.user.open.core.Site;
import com.ali.user.open.oauth.AppCredential;
import com.ali.user.open.oauth.OauthCallback;
import com.ali.user.open.oauth.base.BaseOauthServiceProviderImpl;
import com.android.dingtalk.openauth.AuthLoginParam;
import com.android.dingtalk.openauth.DDAuthApiFactory;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class DingtalkOauthServiceProviderImpl extends BaseOauthServiceProviderImpl {
    @Override // com.ali.user.open.oauth.OauthServiceProvider
    public boolean isLoginUrl(String str) {
        return false;
    }

    @Override // com.ali.user.open.oauth.OauthServiceProvider
    public void logout(Context context, String str) {
    }

    @Override // com.ali.user.open.oauth.OauthServiceProvider
    public void oauth(Activity activity, String str, AppCredential appCredential, Map<String, String> map, OauthCallback oauthCallback) {
        try {
            if (activity == null) {
                oauthCallback.onFail(Site.DING, 901, "activity is null");
                return;
            }
            if (appCredential == null) {
                oauthCallback.onFail(Site.DING, 902, "appCredential is null");
                return;
            }
            DingtalkAuthRespHandler.getInstance().setCallback(oauthCallback);
            AuthLoginParam.AuthLoginParamBuilder authLoginParamBuilderNewBuilder = AuthLoginParam.AuthLoginParamBuilder.newBuilder();
            authLoginParamBuilderNewBuilder.appId(appCredential.appKey);
            authLoginParamBuilderNewBuilder.scope(appCredential.scope);
            authLoginParamBuilderNewBuilder.redirectUri(appCredential.redirectUrl);
            authLoginParamBuilderNewBuilder.responseType("code");
            authLoginParamBuilderNewBuilder.prompt("consent");
            DDAuthApiFactory.createDDAuthApi(activity, authLoginParamBuilderNewBuilder.build()).authLogin();
        } catch (Exception e) {
            oauthCallback.onFail(Site.DING, 905, "dingtalk oauth error:" + e.getMessage());
        }
    }
}
