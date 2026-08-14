package com.taobao.android.sns4android.alipayinside;

import android.app.Activity;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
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

/* JADX INFO: loaded from: classes6.dex */
public class AlipayInsideSignInHelper extends SNSSignInAbstractHelper {
    public static String SNS_TYPE = SNSPlatform.PLATFORM_ALIPAYINSIDE.getPlatform();
    public static String TAG = "login.alipayinside";

    public static AlipayInsideSignInHelper create(SNSConfig sNSConfig) {
        try {
            AppCredential appCredential = new AppCredential();
            appCredential.appKey = sNSConfig.app_id;
            appCredential.pid = sNSConfig.pid;
            appCredential.signType = sNSConfig.sign_type;
            appCredential.targetId = sNSConfig.target_id;
            OauthPlatformConfig.setOauthConfig("alipay", appCredential);
        } catch (Throwable unused) {
        }
        return new AlipayInsideSignInHelper();
    }

    @Override // com.taobao.android.sns4android.SNSSignInAbstractHelper
    public void signIn(Activity activity) {
        auth(activity, this.snsSignInListener);
    }

    @Override // com.taobao.android.sns4android.SNSSignInAbstractHelper
    public void auth(final Activity activity, final SNSSignInListener sNSSignInListener) {
        UserTrackAdapter.sendControlUT(UTConstans.PageName.UT_PAGE_EXTENT_ALIPAY3, "Btn_Login");
        HashMap map = new HashMap();
        map.put(ParamsConstants.Key.PARAM_ONLY_AUTHCODE, "1");
        map.put(ParamsConstants.Key.PARAM_INSIDE_ALIPAY, "1");
        if (AliMemberSDK.getService(OauthService.class) != null) {
            ((OauthService) AliMemberSDK.getService(OauthService.class)).oauth(activity, "alipay", map, new OauthCallback() { // from class: com.taobao.android.sns4android.alipayinside.AlipayInsideSignInHelper.1
                @Override // com.ali.user.open.oauth.OauthCallback
                public void onSuccess(String str, Map map2) {
                    AlipayInsideSignInHelper.this.resultUT(UTConstans.PageName.UT_PAGE_EXTENT_ALIPAY3, "T");
                    if (sNSSignInListener != null) {
                        SNSSignInAccount sNSSignInAccount = new SNSSignInAccount();
                        sNSSignInAccount.token = (String) map2.get(SignConstants.MIDDLE_PARAM_AUTHCODE);
                        sNSSignInAccount.snsType = AlipayInsideSignInHelper.SNS_TYPE;
                        sNSSignInListener.onSucceed(activity, sNSSignInAccount);
                    }
                }

                @Override // com.ali.user.open.oauth.OauthCallback
                public void onFail(String str, int i, String str2) {
                    AlipayInsideSignInHelper.this.resultUT(UTConstans.PageName.UT_PAGE_EXTENT_ALIPAY3, UTConstant.Args.UT_SUCCESS_F);
                    SNSSignInListener sNSSignInListener2 = sNSSignInListener;
                    if (sNSSignInListener2 != null) {
                        if (i == 204) {
                            sNSSignInListener2.onCancel(activity, AlipayInsideSignInHelper.SNS_TYPE);
                        } else {
                            sNSSignInListener2.onError(activity, AlipayInsideSignInHelper.SNS_TYPE, 702, DataProviderFactory.getApplicationContext().getString(C20133R.string.aliuser_SNS_platform_auth_fail));
                        }
                    }
                }
            });
        }
    }
}
