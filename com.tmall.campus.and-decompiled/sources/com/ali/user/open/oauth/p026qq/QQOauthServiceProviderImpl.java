package com.ali.user.open.oauth.p026qq;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.ali.user.open.oauth.AppCredential;
import com.ali.user.open.oauth.OauthCallback;
import com.ali.user.open.oauth.base.BaseOauthServiceProviderImpl;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.Tencent;
import com.tencent.tauth.UiError;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.xstate.util.XStateConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class QQOauthServiceProviderImpl extends BaseOauthServiceProviderImpl {
    public static final String TAG = "oa.QQOauthServiceProviderImpl";
    private IUiListener mQQAuthListener;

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
            if (oauthCallback != null) {
                oauthCallback.onFail("qq", 501, "activity is null");
            }
        } else {
            if (appCredential == null) {
                if (oauthCallback != null) {
                    oauthCallback.onFail("qq", 502, "appCredential is null");
                    return;
                }
                return;
            }
            try {
                Tencent tencentCreateInstance = Tencent.createInstance(appCredential.appKey, activity.getApplicationContext());
                this.mQQAuthListener = new BaseUiListener(oauthCallback);
                if (tencentCreateInstance.isSessionValid()) {
                    return;
                }
                tencentCreateInstance.login(activity, "get_simple_userinfo", this.mQQAuthListener);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public class BaseUiListener implements IUiListener {
        private OauthCallback oauthCallback;

        public BaseUiListener(OauthCallback oauthCallback) {
            this.oauthCallback = oauthCallback;
        }

        public void onComplete(Object obj) {
            if (obj != null) {
                try {
                    JSONObject jSONObject = new JSONObject(obj.toString());
                    String strOptString = jSONObject.optString("access_token");
                    String strOptString2 = jSONObject.optString("openid");
                    if (this.oauthCallback != null) {
                        HashMap map = new HashMap();
                        map.put(XStateConstants.KEY_ACCESS_TOKEN, strOptString);
                        map.put("openId", strOptString2);
                        this.oauthCallback.onSuccess("qq", map);
                    }
                } catch (JSONException unused) {
                    OauthCallback oauthCallback = this.oauthCallback;
                    if (oauthCallback != null) {
                        oauthCallback.onFail("qq", 503, "");
                    }
                }
            }
        }

        public void onError(UiError uiError) {
            OauthCallback oauthCallback = this.oauthCallback;
            if (oauthCallback != null) {
                oauthCallback.onFail("qq", 503, uiError.errorMessage);
            }
        }

        public void onCancel() {
            OauthCallback oauthCallback = this.oauthCallback;
            if (oauthCallback != null) {
                oauthCallback.onFail("qq", 504, "");
            }
        }
    }

    @Override // com.ali.user.open.oauth.base.BaseOauthServiceProviderImpl, com.ali.user.open.oauth.OauthServiceProvider
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 11101) {
            Tencent.onActivityResultData(i, i2, intent, this.mQQAuthListener);
        }
    }
}
