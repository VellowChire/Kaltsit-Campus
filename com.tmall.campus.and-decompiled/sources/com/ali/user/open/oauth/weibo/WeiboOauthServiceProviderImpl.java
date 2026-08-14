package com.ali.user.open.oauth.weibo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.ali.user.open.core.trace.SDKLogger;
import com.ali.user.open.oauth.AppCredential;
import com.ali.user.open.oauth.OauthCallback;
import com.ali.user.open.oauth.base.BaseOauthServiceProviderImpl;
import com.sina.weibo.sdk.auth.AuthInfo;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.sina.weibo.sdk.auth.WbAuthListener;
import com.sina.weibo.sdk.common.UiError;
import com.sina.weibo.sdk.openapi.IWBAPI;
import com.sina.weibo.sdk.openapi.SdkListener;
import com.sina.weibo.sdk.openapi.WBAPIFactory;
import com.tencent.tauth.IUiListener;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: loaded from: classes2.dex */
public class WeiboOauthServiceProviderImpl extends BaseOauthServiceProviderImpl {
    private static String SCOPE = "email,direct_messages_read,direct_messages_write,friendships_groups_read,friendships_groups_write,statuses_to_me_read,follow_app_official_microblog,invitation_write";
    public static final String TAG = "oa.WeiboOauthServiceProviderImpl";
    private WeakReference<Activity> mActivityWeakReference;
    private IUiListener mQQAuthListener;
    private IWBAPI mSsoHandler;
    private boolean registerAppSuccess = false;

    @Override // com.ali.user.open.oauth.OauthServiceProvider
    public boolean isLoginUrl(String str) {
        return false;
    }

    @Override // com.ali.user.open.oauth.OauthServiceProvider
    public void logout(Context context, String str) {
    }

    @Override // com.ali.user.open.oauth.OauthServiceProvider
    public void oauth(final Activity activity, String str, AppCredential appCredential, Map<String, String> map, final OauthCallback oauthCallback) {
        if (activity == null) {
            oauthCallback.onFail("weibo", 601, "activity is null");
            return;
        }
        if (appCredential == null) {
            oauthCallback.onFail("weibo", 602, "appCredential is null");
            return;
        }
        try {
            this.mActivityWeakReference = new WeakReference<>(activity);
            if (this.registerAppSuccess) {
                this.mSsoHandler.authorize(activity, new SelfWbAuthListener(oauthCallback));
                return;
            }
            AuthInfo authInfo = new AuthInfo(activity, appCredential.appKey, appCredential.redirectUrl, "email");
            IWBAPI iwbapiCreateWBAPI = WBAPIFactory.createWBAPI(activity);
            this.mSsoHandler = iwbapiCreateWBAPI;
            iwbapiCreateWBAPI.registerApp(activity, authInfo, new SdkListener() { // from class: com.ali.user.open.oauth.weibo.WeiboOauthServiceProviderImpl.1
                public void onInitSuccess() {
                    WeiboOauthServiceProviderImpl.this.registerAppSuccess = true;
                    WeiboOauthServiceProviderImpl.this.mSsoHandler.authorize(activity, new SelfWbAuthListener(oauthCallback));
                }

                public void onInitFailure(Exception exc) {
                    SDKLogger.m1852e(WeiboOauthServiceProviderImpl.TAG, "init failed : " + exc.getMessage());
                    oauthCallback.onFail("weibo", 603, "weibo sdk init failed");
                }
            });
        } catch (Throwable th) {
            SDKLogger.m1852e(TAG, "sign in failed : " + th.getMessage());
        }
    }

    public static class SelfWbAuthListener implements WbAuthListener {
        OauthCallback oauthCallback;

        public SelfWbAuthListener(OauthCallback oauthCallback) {
            this.oauthCallback = oauthCallback;
        }

        public void onComplete(Oauth2AccessToken oauth2AccessToken) {
            if (oauth2AccessToken.isSessionValid()) {
                if (this.oauthCallback != null) {
                    HashMap map = new HashMap();
                    map.put(XStateConstants.KEY_ACCESS_TOKEN, oauth2AccessToken.getAccessToken());
                    map.put("openId", oauth2AccessToken.getUid());
                    this.oauthCallback.onSuccess("weibo", map);
                    return;
                }
                return;
            }
            OauthCallback oauthCallback = this.oauthCallback;
            if (oauthCallback != null) {
                oauthCallback.onFail("weibo", 603, "");
            }
        }

        public void onCancel() {
            OauthCallback oauthCallback = this.oauthCallback;
            if (oauthCallback != null) {
                oauthCallback.onFail("weibo", 604, "");
            }
        }

        public void onError(UiError uiError) {
            OauthCallback oauthCallback = this.oauthCallback;
            if (oauthCallback != null) {
                oauthCallback.onFail("weibo", 603, uiError != null ? uiError.errorMessage : "");
            }
        }
    }

    @Override // com.ali.user.open.oauth.base.BaseOauthServiceProviderImpl, com.ali.user.open.oauth.OauthServiceProvider
    public void onActivityResult(int i, int i2, Intent intent) {
        WeakReference<Activity> weakReference;
        SDKLogger.m1852e(TAG, " onActivityResult mSsoHandler: " + this.mSsoHandler + " mActivityWeakReference" + this.mActivityWeakReference);
        if (this.mSsoHandler == null || (weakReference = this.mActivityWeakReference) == null) {
            return;
        }
        Activity activity = weakReference.get();
        SDKLogger.m1852e(TAG, " onActivityResult activity: " + activity);
        if (activity != null) {
            this.mSsoHandler.authorizeCallback(activity, i, i2, intent);
        }
    }
}
