package com.taobao.android.sns4android.p1460wc;

import android.app.Activity;
import android.text.TextUtils;
import cn.wh.auth.OnCallBack;
import cn.wh.auth.WAuthService;
import cn.wh.auth.bean.Result;
import cn.wh.auth.bean.WParams;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.model.SNSSignInAccount;
import com.taobao.android.sns4android.SNSPlatform;
import com.taobao.android.sns4android.SNSSignInAbstractHelper;
import com.taobao.android.sns4android.SNSSignInListener;

/* JADX INFO: loaded from: classes6.dex */
public class WCSignInHelper extends SNSSignInAbstractHelper {
    public static String TAG = "login.Huawei";
    private static String mAppId;
    private static String mOrgID;
    public String SNS_TYPE = SNSPlatform.PLATFORM_WC.getPlatform();

    public static WCSignInHelper create(String str, String str2) {
        mOrgID = str;
        mAppId = str2;
        return new WCSignInHelper();
    }

    @Override // com.taobao.android.sns4android.SNSSignInAbstractHelper
    public void signIn(Activity activity) {
        auth(activity, this.snsSignInListener);
    }

    @Override // com.taobao.android.sns4android.SNSSignInAbstractHelper
    public void auth(final Activity activity, final SNSSignInListener sNSSignInListener) {
        if (sNSSignInListener == null) {
            TLogAdapter.m1844e(TAG, "empty listener");
            return;
        }
        try {
            new WAuthService(activity, new WParams(mOrgID, mAppId, "00520211229094537128225673984632", 0)).getAuthResult(new OnCallBack() { // from class: com.taobao.android.sns4android.wc.WCSignInHelper.1
                public void onResult(Result result) {
                    if (result != null && !TextUtils.isEmpty(result.getResultCode())) {
                        String resultCode = result.getResultCode();
                        if ("C0000000".equals(resultCode)) {
                            String idCardAuthData = result.getResultData().getIdCardAuthData();
                            result.getResultData().getCertPwdData();
                            SNSSignInAccount sNSSignInAccount = new SNSSignInAccount();
                            sNSSignInAccount.snsType = WCSignInHelper.this.SNS_TYPE;
                            sNSSignInAccount.token = idCardAuthData;
                            sNSSignInListener.onSucceed(activity, sNSSignInAccount);
                            return;
                        }
                        if ("C0412003".equals(resultCode)) {
                            sNSSignInListener.onCancel(activity, WCSignInHelper.this.SNS_TYPE);
                            return;
                        } else {
                            WCSignInHelper.this.error(sNSSignInListener, activity, result.getResultCode());
                            return;
                        }
                    }
                    WCSignInHelper.this.error(sNSSignInListener, activity);
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
            error(sNSSignInListener, activity);
        }
    }

    public void error(SNSSignInListener sNSSignInListener, Activity activity) {
        error(sNSSignInListener, activity, null);
    }

    public void error(SNSSignInListener sNSSignInListener, Activity activity, String str) {
        String str2;
        if (sNSSignInListener != null) {
            if (TextUtils.isEmpty(str)) {
                str2 = "授权失败，请稍后重试";
            } else {
                str2 = "授权失败，请稍后重试:" + str;
            }
            sNSSignInListener.onError(activity, this.SNS_TYPE, 702, str2);
        }
    }
}
