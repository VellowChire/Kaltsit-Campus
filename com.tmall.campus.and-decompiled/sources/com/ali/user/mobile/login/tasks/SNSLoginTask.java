package com.ali.user.mobile.login.tasks;

import android.app.Activity;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.callback.CommonDataCallback;
import com.ali.user.mobile.callback.RpcRequestCallback;
import com.ali.user.mobile.exception.ErrorCode;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.service.impl.UserLoginServiceImpl;
import com.ali.user.mobile.model.LoginBaseParam;
import com.ali.user.mobile.model.SNSSignInAccount;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;
import com.taobao.android.sns4android.SNSPlatform;
import com.taobao.android.sns4android.SNSProviderFactory;
import com.taobao.android.sns4android.SNSSignInListener;
import com.taobao.android.sns4android.util.UTConstans;
import java.util.Properties;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class SNSLoginTask extends BaseLoginTask {
    public Activity activity;
    public JSONObject params;
    public SNSPlatform platform;

    @Override // com.ali.user.mobile.login.tasks.BaseLoginTask
    public String getLoginType() {
        return null;
    }

    public SNSLoginTask(SNSPlatform sNSPlatform, Activity activity, JSONObject jSONObject) {
        this.platform = sNSPlatform;
        this.activity = activity;
        this.params = jSONObject;
    }

    @Override // com.ali.user.mobile.login.tasks.BaseLoginTask
    public void buildLoginParam(final CommonDataCallback commonDataCallback) {
        String string;
        if (commonDataCallback == null) {
            return;
        }
        if (this.platform == null) {
            commonDataCallback.onFail(3002, "参数不合法");
            return;
        }
        if (SNSProviderFactory.getInstance().getSNSProvider(this.platform) != null) {
            Properties monitorProperties = getMonitorProperties();
            JSONObject jSONObject = this.params;
            if (jSONObject != null) {
                try {
                    string = jSONObject.getString(UTConstant.PageName.UT_KEY_PAGE_NAME);
                } catch (Exception e) {
                    e.printStackTrace();
                    string = null;
                }
            } else {
                string = null;
            }
            UserTrackAdapter.sendUT(string, UTConstans.CustomEvent.UT_SNS_AUTHCODE_COMMIT, "", UTConstans.convertSnsPlatformToLoginType(this.platform.getPlatform()), monitorProperties);
            SNSProviderFactory.getInstance().getSNSProvider(this.platform).auth(this.activity, new SNSSignInListener() { // from class: com.ali.user.mobile.login.tasks.SNSLoginTask.1
                @Override // com.taobao.android.sns4android.SNSSignInListener
                public void onSucceed(Activity activity, SNSSignInAccount sNSSignInAccount) {
                    SNSLoginTask sNSLoginTask = SNSLoginTask.this;
                    if (sNSLoginTask.loginParam == null) {
                        sNSLoginTask.loginParam = new LoginBaseParam();
                    }
                    LoginBaseParam loginBaseParam = SNSLoginTask.this.loginParam;
                    loginBaseParam.snsTrustLoginToken = sNSSignInAccount.token;
                    loginBaseParam.snsType = sNSSignInAccount.snsType;
                    commonDataCallback.onSuccess(null);
                }

                @Override // com.taobao.android.sns4android.SNSSignInListener
                public void onCancel(Activity activity, String str) {
                    commonDataCallback.onFail(ErrorCode.USER_CANCEL, "用户取消授权");
                }

                @Override // com.taobao.android.sns4android.SNSSignInListener
                public void onError(Activity activity, String str, int i, String str2) {
                    commonDataCallback.onFail(i, str2);
                }
            }, this.params);
            return;
        }
        commonDataCallback.onFail(703, "三方处理器异常");
    }

    @Override // com.ali.user.mobile.login.tasks.BaseLoginTask
    public void invokeLoginRpc(LoginBaseParam loginBaseParam, RpcRequestCallback<LoginReturnData> rpcRequestCallback) {
        UserLoginServiceImpl.getInstance().snslogin(loginBaseParam, rpcRequestCallback);
    }

    public static Properties getMonitorProperties() {
        Properties properties = new Properties();
        properties.setProperty("monitor", "T");
        return properties;
    }
}
