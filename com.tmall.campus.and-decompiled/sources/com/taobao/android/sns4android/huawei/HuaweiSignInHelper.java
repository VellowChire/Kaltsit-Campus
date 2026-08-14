package com.taobao.android.sns4android.huawei;

import android.app.Activity;
import com.ali.user.mobile.callback.CommonDataCallback;
import com.ali.user.mobile.model.SNSSignInAccount;
import com.ali.user.mobile.service.HuaweiService;
import com.ali.user.mobile.service.ServiceFactory;
import com.taobao.android.sns4android.C20133R;
import com.taobao.android.sns4android.SNSPlatform;
import com.taobao.android.sns4android.SNSSignInAbstractHelper;
import com.taobao.android.sns4android.SNSSignInListener;
import java.util.Map;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: loaded from: classes6.dex */
public class HuaweiSignInHelper extends SNSSignInAbstractHelper {
    public static String TAG = "login.Huawei";
    public String SNS_TYPE = SNSPlatform.PLATFORM_HUAWEI.getPlatform();

    public static HuaweiSignInHelper create() {
        return new HuaweiSignInHelper();
    }

    private HuaweiSignInHelper() {
        ServiceFactory.getService(HuaweiService.class);
    }

    @Override // com.taobao.android.sns4android.SNSSignInAbstractHelper
    public void signIn(final Activity activity) {
        if (ServiceFactory.getService(HuaweiService.class) != null) {
            ((HuaweiService) ServiceFactory.getService(HuaweiService.class)).launchAuth(activity, new CommonDataCallback() { // from class: com.taobao.android.sns4android.huawei.HuaweiSignInHelper.1
                @Override // com.ali.user.mobile.callback.CommonDataCallback
                public void onSuccess(Map<String, String> map) {
                    if (map != null) {
                        SNSSignInAccount sNSSignInAccount = new SNSSignInAccount();
                        sNSSignInAccount.snsType = HuaweiSignInHelper.this.SNS_TYPE;
                        sNSSignInAccount.token = map.get(XStateConstants.KEY_ACCESS_TOKEN);
                        SNSSignInListener sNSSignInListener = HuaweiSignInHelper.this.snsSignInListener;
                        if (sNSSignInListener != null) {
                            sNSSignInListener.onSucceed(activity, sNSSignInAccount);
                        }
                    }
                }

                @Override // com.ali.user.mobile.callback.CommonDataCallback
                public void onFail(int i, String str) {
                    HuaweiSignInHelper huaweiSignInHelper = HuaweiSignInHelper.this;
                    SNSSignInListener sNSSignInListener = huaweiSignInHelper.snsSignInListener;
                    if (sNSSignInListener != null) {
                        sNSSignInListener.onError(activity, huaweiSignInHelper.SNS_TYPE, i, str);
                    }
                }
            });
            return;
        }
        SNSSignInListener sNSSignInListener = this.snsSignInListener;
        if (sNSSignInListener != null) {
            sNSSignInListener.onError(activity, this.SNS_TYPE, 702, activity.getString(C20133R.string.aliuser_network_error));
        }
    }
}
