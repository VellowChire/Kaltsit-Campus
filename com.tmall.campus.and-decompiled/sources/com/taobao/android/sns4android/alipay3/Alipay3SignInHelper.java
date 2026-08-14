package com.taobao.android.sns4android.alipay3;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.model.SNSSignInAccount;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.util.ParamsConstants;
import com.ali.user.open.oauth.AppCredential;
import com.ali.user.open.oauth.OauthCallback;
import com.ali.user.open.oauth.OauthPlatformConfig;
import com.ali.user.open.oauth.OauthService;
import com.taobao.android.sns4android.C20133R;
import com.taobao.android.sns4android.SNSConfig;
import com.taobao.android.sns4android.SNSPlatform;
import com.taobao.android.sns4android.SNSSignInAbstractHelper;
import com.taobao.android.sns4android.SNSSignInListener;
import com.taobao.android.sns4android.util.UTConstans;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.security.util.SignConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class Alipay3SignInHelper extends SNSSignInAbstractHelper {
    public static String SNS_TYPE = SNSPlatform.PLATFORM_ALIPAY.getPlatform();
    public static String TAG = "Login.alipay3";

    public static Alipay3SignInHelper create(SNSConfig sNSConfig) {
        try {
            TLogAdapter.m1844e(TAG, "in Alipay3SignInHelper create");
            AppCredential appCredential = new AppCredential();
            appCredential.appKey = sNSConfig.app_id;
            appCredential.pid = sNSConfig.pid;
            appCredential.signType = sNSConfig.sign_type;
            appCredential.targetId = sNSConfig.target_id;
            appCredential.scope = sNSConfig.scope;
            OauthPlatformConfig.setOauthConfig("alipay", appCredential);
        } catch (Throwable unused) {
        }
        return new Alipay3SignInHelper();
    }

    private Alipay3SignInHelper() {
    }

    @Override // com.taobao.android.sns4android.SNSSignInAbstractHelper
    public void auth(Activity activity, SNSSignInListener sNSSignInListener, JSONObject jSONObject) {
        authInner(false, activity, sNSSignInListener, jSONObject);
    }

    private void authInner(boolean z, Activity activity, SNSSignInListener sNSSignInListener) {
        authInner(z, activity, sNSSignInListener, null);
    }

    private void authInner(boolean z, Activity activity, SNSSignInListener sNSSignInListener, JSONObject jSONObject) {
        authInner(z, activity, sNSSignInListener, jSONObject, null);
    }

    private void authInner(boolean z, final Activity activity, final SNSSignInListener sNSSignInListener, JSONObject jSONObject, Map<String, String> map) {
        UserTrackAdapter.sendControlUT(UTConstans.PageName.UT_PAGE_EXTENT_ALIPAY3, "Btn_Login");
        HashMap map2 = new HashMap();
        map2.put(ParamsConstants.Key.PARAM_ONLY_AUTHCODE, "1");
        if (z && DataProviderFactory.getDataProvider().isTaobaoApp()) {
            map2.put(ParamsConstants.Key.PARAM_ALIPAY_QUICK_LOGIN, "1");
        }
        if (jSONObject != null) {
            try {
                map2.put(ParamsConstants.Key.PARAM_ALIPAY_URL, jSONObject.opt(ParamsConstants.Key.PARAM_ALIPAY_URL));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (map != null && !map.isEmpty()) {
            String strRemove = map.remove(UTConstant.PageName.UT_KEY_PAGE_NAME);
            if (!TextUtils.isEmpty(strRemove)) {
                UserTrackAdapter.sendControlUT(strRemove, "Btn_Login");
            }
            map2.putAll(map);
        }
        final Context applicationContext = DataProviderFactory.getApplicationContext();
        if (AliMemberSDK.getService(OauthService.class) != null) {
            TLogAdapter.m1844e(TAG, "oauthservice != null");
            ((OauthService) AliMemberSDK.getService(OauthService.class)).oauth(activity, "alipay", map2, new OauthCallback() { // from class: com.taobao.android.sns4android.alipay3.Alipay3SignInHelper.1
                @Override // com.ali.user.open.oauth.OauthCallback
                public void onSuccess(String str, Map map3) {
                    Alipay3SignInHelper.this.resultUT(UTConstans.PageName.UT_PAGE_EXTENT_ALIPAY3, "T");
                    if (sNSSignInListener != null) {
                        SNSSignInAccount sNSSignInAccount = new SNSSignInAccount();
                        sNSSignInAccount.token = (String) map3.get(SignConstants.MIDDLE_PARAM_AUTHCODE);
                        sNSSignInAccount.snsType = Alipay3SignInHelper.SNS_TYPE;
                        sNSSignInListener.onSucceed(activity, sNSSignInAccount);
                    }
                }

                @Override // com.ali.user.open.oauth.OauthCallback
                public void onFail(String str, int i, String str2) {
                    Alipay3SignInHelper.this.resultUT(UTConstans.PageName.UT_PAGE_EXTENT_ALIPAY3, UTConstant.Args.UT_SUCCESS_F);
                    SNSSignInListener sNSSignInListener2 = sNSSignInListener;
                    if (sNSSignInListener2 != null) {
                        if (i == 204) {
                            sNSSignInListener2.onCancel(activity, Alipay3SignInHelper.SNS_TYPE);
                        } else {
                            sNSSignInListener2.onError(activity, Alipay3SignInHelper.SNS_TYPE, i, applicationContext.getString(C20133R.string.aliuser_SNS_platform_auth_fail));
                        }
                    }
                }
            });
        } else {
            TLogAdapter.m1844e(TAG, "OauthService is null");
            if (sNSSignInListener != null) {
                sNSSignInListener.onError(activity, SNS_TYPE, 10012, applicationContext.getString(C20133R.string.aliuser_SNS_platform_auth_not_init_ucc));
            }
        }
    }

    @Override // com.taobao.android.sns4android.SNSSignInAbstractHelper
    public void signIn(Activity activity) {
        authInner(true, activity, this.snsSignInListener);
    }

    @Override // com.taobao.android.sns4android.SNSSignInAbstractHelper
    public void signIn(Activity activity, Map<String, String> map) {
        authInner(true, activity, this.snsSignInListener, null, map);
    }
}
