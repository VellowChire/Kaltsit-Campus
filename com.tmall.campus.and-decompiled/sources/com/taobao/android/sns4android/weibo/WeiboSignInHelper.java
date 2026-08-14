package com.taobao.android.sns4android.weibo;

import android.app.Activity;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.SNSSignInAccount;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.util.ParamsConstants;
import com.ali.user.open.oauth.AppCredential;
import com.ali.user.open.oauth.OauthCallback;
import com.ali.user.open.oauth.OauthPlatformConfig;
import com.ali.user.open.oauth.OauthService;
import com.taobao.android.sns4android.C20133R;
import com.taobao.android.sns4android.SNSSignInAbstractHelper;
import com.taobao.android.sns4android.SNSSignInListener;
import com.taobao.android.sns4android.util.UTConstans;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: loaded from: classes6.dex */
public class WeiboSignInHelper extends SNSSignInAbstractHelper {
    public static String SNS_TYPE = LoginType.ServerLoginType.LoginTypeWeibo.getType();
    public static final String TAG = "login.weibo";

    public static WeiboSignInHelper create(String str, String str2, String str3) {
        try {
            AppCredential appCredential = new AppCredential();
            appCredential.appKey = str;
            appCredential.appSecret = str2;
            appCredential.redirectUrl = str3;
            OauthPlatformConfig.setOauthConfig("weibo", appCredential);
        } catch (Throwable unused) {
        }
        return new WeiboSignInHelper();
    }

    private WeiboSignInHelper() {
    }

    @Override // com.taobao.android.sns4android.SNSSignInAbstractHelper
    public void signIn(Activity activity) {
        auth(activity, this.snsSignInListener);
    }

    @Override // com.taobao.android.sns4android.SNSSignInAbstractHelper
    public void auth(final Activity activity, final SNSSignInListener sNSSignInListener) {
        UserTrackAdapter.sendControlUT(UTConstans.PageName.UT_PAGE_EXTENT_WEIBO, "Btn_Login");
        HashMap map = new HashMap();
        map.put(ParamsConstants.Key.PARAM_ONLY_AUTHCODE, "1");
        if (AliMemberSDK.getService(OauthService.class) != null) {
            ((OauthService) AliMemberSDK.getService(OauthService.class)).oauth(activity, "weibo", map, new OauthCallback() { // from class: com.taobao.android.sns4android.weibo.WeiboSignInHelper.1
                @Override // com.ali.user.open.oauth.OauthCallback
                public void onSuccess(String str, Map map2) {
                    WeiboSignInHelper.this.resultUT(UTConstans.PageName.UT_PAGE_EXTENT_WEIBO, "T");
                    if (sNSSignInListener != null) {
                        SNSSignInAccount sNSSignInAccount = new SNSSignInAccount();
                        sNSSignInAccount.token = (String) map2.get(XStateConstants.KEY_ACCESS_TOKEN);
                        sNSSignInAccount.userId = (String) map2.get("openId");
                        sNSSignInAccount.snsType = WeiboSignInHelper.SNS_TYPE;
                        sNSSignInListener.onSucceed(activity, sNSSignInAccount);
                    }
                }

                @Override // com.ali.user.open.oauth.OauthCallback
                public void onFail(String str, int i, String str2) {
                    WeiboSignInHelper.this.resultUT(UTConstans.PageName.UT_PAGE_EXTENT_WEIBO, UTConstant.Args.UT_SUCCESS_F);
                    SNSSignInListener sNSSignInListener2 = sNSSignInListener;
                    if (sNSSignInListener2 != null) {
                        if (i == 604) {
                            sNSSignInListener2.onCancel(activity, WeiboSignInHelper.SNS_TYPE);
                        } else {
                            sNSSignInListener2.onError(activity, WeiboSignInHelper.SNS_TYPE, 702, DataProviderFactory.getApplicationContext().getString(C20133R.string.aliuser_SNS_platform_auth_fail));
                        }
                    }
                }
            });
        }
    }
}
