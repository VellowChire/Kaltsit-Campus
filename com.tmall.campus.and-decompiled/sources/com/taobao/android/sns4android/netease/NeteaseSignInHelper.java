package com.taobao.android.sns4android.netease;

import android.app.Activity;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.model.SNSSignInAccount;
import com.ali.user.mobile.utils.NetworkUtil;
import com.taobao.android.sns4android.C20133R;
import com.taobao.android.sns4android.SNSPlatform;
import com.taobao.android.sns4android.SNSSignInAbstractHelper;
import com.taobao.android.sns4android.SNSSignInListener;
import com.taobao.android.sns4android.util.UTConstans;

/* JADX INFO: loaded from: classes6.dex */
public class NeteaseSignInHelper extends SNSSignInAbstractHelper {
    public static final String SNS_TYPE = SNSPlatform.PLATFORM_NETEASE.getPlatform();
    private static final String TAG = "login.netease";
    private static String mAppId;
    private static String mRedirectUrl;

    public static NeteaseSignInHelper create(String str, String str2) {
        mAppId = str;
        mRedirectUrl = str2;
        return new NeteaseSignInHelper();
    }

    private NeteaseSignInHelper() {
    }

    @Override // com.taobao.android.sns4android.SNSSignInAbstractHelper
    public void signIn(final Activity activity) {
        UserTrackAdapter.sendControlUT(UTConstans.PageName.UT_PAGE_EXTENT_QQ, "Btn_Login");
        if (!NetworkUtil.isNetworkConnected()) {
            SNSSignInListener sNSSignInListener = this.snsSignInListener;
            if (sNSSignInListener != null) {
                sNSSignInListener.onError(activity, SNS_TYPE, -1, DataProviderFactory.getApplicationContext().getString(C20133R.string.aliuser_network_error));
                return;
            }
            return;
        }
        try {
            NeteaseAuth.auth(mAppId, mRedirectUrl, new SNSSignInListener() { // from class: com.taobao.android.sns4android.netease.NeteaseSignInHelper.1
                @Override // com.taobao.android.sns4android.SNSSignInListener
                public void onSucceed(Activity activity2, SNSSignInAccount sNSSignInAccount) {
                    if (NeteaseSignInHelper.this.snsSignInListener != null) {
                        SNSSignInAccount sNSSignInAccount2 = new SNSSignInAccount();
                        sNSSignInAccount2.token = sNSSignInAccount.token;
                        sNSSignInAccount2.snsType = NeteaseSignInHelper.SNS_TYPE;
                        NeteaseSignInHelper.this.snsSignInListener.onSucceed(activity, sNSSignInAccount2);
                    }
                }

                @Override // com.taobao.android.sns4android.SNSSignInListener
                public void onCancel(Activity activity2, String str) {
                    SNSSignInListener sNSSignInListener2 = NeteaseSignInHelper.this.snsSignInListener;
                    if (sNSSignInListener2 != null) {
                        sNSSignInListener2.onCancel(activity, NeteaseSignInHelper.SNS_TYPE);
                    }
                }

                @Override // com.taobao.android.sns4android.SNSSignInListener
                public void onError(Activity activity2, String str, int i, String str2) {
                    SNSSignInListener sNSSignInListener2 = NeteaseSignInHelper.this.snsSignInListener;
                    if (sNSSignInListener2 != null) {
                        sNSSignInListener2.onError(activity, NeteaseSignInHelper.SNS_TYPE, i, str2);
                    }
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
