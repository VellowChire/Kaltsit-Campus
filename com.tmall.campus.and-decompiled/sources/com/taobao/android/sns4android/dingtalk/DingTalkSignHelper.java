package com.taobao.android.sns4android.dingtalk;

import android.app.Activity;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.log.ApiReferer;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.SNSSignInAccount;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.Site;
import com.ali.user.open.core.util.ParamsConstants;
import com.ali.user.open.oauth.AppCredential;
import com.ali.user.open.oauth.OauthCallback;
import com.ali.user.open.oauth.OauthPlatformConfig;
import com.ali.user.open.oauth.OauthService;
import com.taobao.android.sns4android.C20133R;
import com.taobao.android.sns4android.SNSConfig;
import com.taobao.android.sns4android.SNSSignInAbstractHelper;
import com.taobao.android.sns4android.SNSSignInListener;
import com.taobao.android.sns4android.util.UTConstans;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.security.util.SignConstants;

/* JADX INFO: loaded from: classes6.dex */
public class DingTalkSignHelper extends SNSSignInAbstractHelper {
    public static String SNS_TYPE = LoginType.ServerLoginType.DingTalk.getType();
    private boolean isEa;

    public static DingTalkSignHelper create(SNSConfig sNSConfig, boolean z) {
        try {
            AppCredential appCredential = new AppCredential();
            appCredential.appKey = sNSConfig.app_id;
            appCredential.redirectUrl = sNSConfig.callback;
            appCredential.scope = sNSConfig.scope;
            OauthPlatformConfig.setOauthConfig(Site.DING, appCredential);
        } catch (Throwable unused) {
        }
        return new DingTalkSignHelper(z);
    }

    public DingTalkSignHelper(boolean z) {
        this.isEa = z;
    }

    @Override // com.taobao.android.sns4android.SNSSignInAbstractHelper
    public void signIn(Activity activity) {
        auth(activity, this.snsSignInListener);
    }

    @Override // com.taobao.android.sns4android.SNSSignInAbstractHelper
    public void auth(final Activity activity, final SNSSignInListener sNSSignInListener) {
        try {
            UserTrackAdapter.sendControlUT(UTConstans.PageName.UT_PAGE_EXTENT_DINGTALK, "Btn_Login");
            HashMap map = new HashMap();
            map.put(ParamsConstants.Key.PARAM_ONLY_AUTHCODE, "1");
            if (AliMemberSDK.getService(OauthService.class) != null) {
                ((OauthService) AliMemberSDK.getService(OauthService.class)).oauth(activity, Site.DING, map, new OauthCallback() { // from class: com.taobao.android.sns4android.dingtalk.DingTalkSignHelper.1
                    @Override // com.ali.user.open.oauth.OauthCallback
                    public void onSuccess(String str, Map map2) {
                        DingTalkSignHelper.this.resultUT(UTConstans.PageName.UT_PAGE_EXTENT_DINGTALK, "T");
                        SNSSignInAccount sNSSignInAccount = new SNSSignInAccount();
                        sNSSignInAccount.token = (String) map2.get(SignConstants.MIDDLE_PARAM_AUTHCODE);
                        sNSSignInAccount.snsType = DingTalkSignHelper.SNS_TYPE;
                        HashMap map3 = new HashMap();
                        if (DingTalkSignHelper.this.isEa) {
                            map3.put("oauthType", "client");
                        } else {
                            map3.put("oauthType", "ding_talk_personal_app");
                        }
                        sNSSignInAccount.ext = map3;
                        SNSSignInListener sNSSignInListener2 = sNSSignInListener;
                        if (sNSSignInListener2 != null) {
                            sNSSignInListener2.onSucceed(activity, sNSSignInAccount);
                        }
                    }

                    @Override // com.ali.user.open.oauth.OauthCallback
                    public void onFail(String str, int i, String str2) {
                        DingTalkSignHelper.this.resultUT(UTConstans.PageName.UT_PAGE_EXTENT_DINGTALK, UTConstant.Args.UT_SUCCESS_F);
                        SNSSignInListener sNSSignInListener2 = sNSSignInListener;
                        if (sNSSignInListener2 != null) {
                            if (i == 904) {
                                sNSSignInListener2.onCancel(activity, DingTalkSignHelper.SNS_TYPE);
                            } else {
                                sNSSignInListener2.onError(activity, DingTalkSignHelper.SNS_TYPE, 702, DataProviderFactory.getApplicationContext().getString(C20133R.string.aliuser_SNS_platform_auth_fail));
                            }
                        }
                    }
                });
            } else if (sNSSignInListener != null) {
                sNSSignInListener.onError(activity, SNS_TYPE, 10012, activity.getString(C20133R.string.aliuser_SNS_platform_auth_not_init_ucc));
            }
        } catch (Exception e) {
            TLogAdapter.m1844e(ApiReferer.TAG, "auth error:" + e.getMessage());
            if (sNSSignInListener != null) {
                sNSSignInListener.onError(activity, SNS_TYPE, 702, DataProviderFactory.getApplicationContext().getString(C20133R.string.aliuser_SNS_platform_auth_fail));
            }
        }
    }
}
