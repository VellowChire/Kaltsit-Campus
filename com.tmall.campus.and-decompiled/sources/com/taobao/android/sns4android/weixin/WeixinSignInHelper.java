package com.taobao.android.sns4android.weixin;

import android.app.Activity;
import android.os.AsyncTask;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.coordinator.CoordinatorWrapper;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.SNSSignInAccount;
import com.ali.user.mobile.utils.BundleUtil;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.util.ParamsConstants;
import com.ali.user.open.oauth.AppCredential;
import com.ali.user.open.oauth.OauthCallback;
import com.ali.user.open.oauth.OauthPlatformConfig;
import com.ali.user.open.oauth.OauthService;
import com.alibaba.fastjson.JSON;
import com.taobao.android.sns4android.C20133R;
import com.taobao.android.sns4android.SNSPlatform;
import com.taobao.android.sns4android.SNSSignInAbstractHelper;
import com.taobao.android.sns4android.SNSSignInListener;
import com.taobao.android.sns4android.TokenModel;
import com.taobao.android.sns4android.util.UTConstans;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.security.util.SignConstants;

/* JADX INFO: loaded from: classes6.dex */
public class WeixinSignInHelper extends SNSSignInAbstractHelper {
    public static String SNS_TYPE = LoginType.ServerLoginType.LoginTypeWeixin.getType();
    protected static String appid;
    private static WeakReference<Activity> mActivity;

    public static WeixinSignInHelper create(String str, String str2) {
        try {
            AppCredential appCredential = new AppCredential();
            appid = str;
            appCredential.appKey = str;
            appCredential.appSecret = str2;
            OauthPlatformConfig.setOauthConfig("wechat", appCredential);
        } catch (Throwable unused) {
        }
        return new WeixinSignInHelper();
    }

    @Override // com.taobao.android.sns4android.SNSSignInAbstractHelper
    public void signIn(Activity activity) {
        mActivity = new WeakReference<>(activity);
        UserTrackAdapter.sendControlUT(UTConstans.PageName.UT_PAGE_EXTENT_WEIXIN, "Btn_Login");
        auth(activity, this.snsSignInListener, true);
    }

    @Override // com.taobao.android.sns4android.SNSSignInAbstractHelper
    public void auth(final Activity activity, final SNSSignInListener sNSSignInListener) {
        new CoordinatorWrapper().execute(new AsyncTask<Object, Void, Boolean>() { // from class: com.taobao.android.sns4android.weixin.WeixinSignInHelper.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.AsyncTask
            public Boolean doInBackground(Object[] objArr) {
                return Boolean.valueOf(BundleUtil.isAppInstalled(DataProviderFactory.getApplicationContext(), SNSPlatform.PLATFORM_WEIXIN.getPackageName()));
            }

            @Override // android.os.AsyncTask
            public void onPostExecute(Boolean bool) {
                if (bool.booleanValue()) {
                    WeixinSignInHelper.this.auth(activity, sNSSignInListener, false);
                    return;
                }
                SNSSignInListener sNSSignInListener2 = sNSSignInListener;
                if (sNSSignInListener2 != null) {
                    sNSSignInListener2.onError(activity, WeixinSignInHelper.SNS_TYPE, 10011, DataProviderFactory.getApplicationContext().getString(C20133R.string.aliuser_wechat_uninstalled));
                }
            }
        }, new Object[0]);
    }

    public void auth(Activity activity, final SNSSignInListener sNSSignInListener, final boolean z) {
        HashMap map = new HashMap();
        map.put(ParamsConstants.Key.PARAM_ONLY_AUTHCODE, "1");
        if (AliMemberSDK.getService(OauthService.class) != null) {
            ((OauthService) AliMemberSDK.getService(OauthService.class)).oauth(activity, "wechat", map, new OauthCallback() { // from class: com.taobao.android.sns4android.weixin.WeixinSignInHelper.2
                @Override // com.ali.user.open.oauth.OauthCallback
                public void onSuccess(String str, Map map2) {
                    WeixinSignInHelper.this.resultUT(UTConstans.PageName.UT_PAGE_EXTENT_WEIXIN, "T");
                    if (sNSSignInListener != null) {
                        SNSSignInAccount sNSSignInAccount = new SNSSignInAccount();
                        if (z) {
                            TokenModel tokenModel = new TokenModel();
                            tokenModel.authToken = (String) map2.get(SignConstants.MIDDLE_PARAM_AUTHCODE);
                            tokenModel.consumerKey = WeixinSignInHelper.appid;
                            sNSSignInAccount.token = JSON.toJSONString(tokenModel);
                        } else {
                            sNSSignInAccount.token = (String) map2.get(SignConstants.MIDDLE_PARAM_AUTHCODE);
                        }
                        sNSSignInAccount.snsType = WeixinSignInHelper.SNS_TYPE;
                        sNSSignInListener.onSucceed(WeixinSignInHelper.getContext(), sNSSignInAccount);
                    }
                }

                @Override // com.ali.user.open.oauth.OauthCallback
                public void onFail(String str, int i, String str2) {
                    WeixinSignInHelper.this.resultUT(UTConstans.PageName.UT_PAGE_EXTENT_WEIXIN, UTConstant.Args.UT_SUCCESS_F);
                    SNSSignInListener sNSSignInListener2 = sNSSignInListener;
                    if (sNSSignInListener2 != null) {
                        if (i == 404) {
                            sNSSignInListener2.onCancel(WeixinSignInHelper.getContext(), WeixinSignInHelper.SNS_TYPE);
                        } else {
                            sNSSignInListener2.onError(WeixinSignInHelper.getContext(), WeixinSignInHelper.SNS_TYPE, 702, DataProviderFactory.getApplicationContext().getString(C20133R.string.aliuser_SNS_platform_auth_fail));
                        }
                    }
                }
            });
        } else if (sNSSignInListener != null) {
            sNSSignInListener.onError(activity, SNS_TYPE, 10012, activity.getString(C20133R.string.aliuser_SNS_platform_auth_not_init_ucc));
        }
    }

    public static Activity getContext() {
        WeakReference<Activity> weakReference = mActivity;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }
}
