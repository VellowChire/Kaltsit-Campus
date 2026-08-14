package com.ali.user.mobile.login.tasks;

import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.callback.CommonDataCallback;
import com.ali.user.mobile.callback.RpcRequestCallback;
import com.ali.user.mobile.data.LoginComponent;
import com.ali.user.mobile.log.ApiReferer;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.model.LoginBaseParam;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.TrackingModel;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;
import com.ali.user.mobile.utils.BackgroundExecutor;
import com.ali.user.mobile.utils.MainThreadExecutor;
import java.util.HashMap;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public class SmsLoginTask extends BaseLoginTask {
    @Override // com.ali.user.mobile.login.tasks.BaseLoginTask
    public void buildLoginParam(final CommonDataCallback commonDataCallback) {
        BackgroundExecutor.execute(new Runnable() { // from class: com.ali.user.mobile.login.tasks.SmsLoginTask.1
            @Override // java.lang.Runnable
            public void run() {
                SmsLoginTask smsLoginTask = SmsLoginTask.this;
                if (smsLoginTask.loginParam == null) {
                    smsLoginTask.loginParam = new LoginBaseParam();
                    SmsLoginTask.this.loginParam.site = DataProviderFactory.getDataProvider().getSite();
                }
                SmsLoginTask smsLoginTask2 = SmsLoginTask.this;
                TrackingModel trackingModel = smsLoginTask2.trackingModel;
                String str = trackingModel == null ? UTConstant.PageName.UT_PAGE_EXTEND : trackingModel.pageName;
                smsLoginTask2.loginParam.nativeLoginType = LoginType.ServerLoginType.SMSLogin.getType();
                LoginBaseParam loginBaseParam = SmsLoginTask.this.loginParam;
                if (loginBaseParam.ext == null) {
                    loginBaseParam.ext = new HashMap();
                }
                SmsLoginTask.this.loginParam.ext.put("apiReferer", ApiReferer.generateApiReferer());
                SmsLoginTask.this.matchHistoryAccount();
                SmsLoginTask smsLoginTask3 = SmsLoginTask.this;
                LoginBaseParam loginBaseParam2 = smsLoginTask3.loginParam;
                TrackingModel trackingModel2 = smsLoginTask3.trackingModel;
                loginBaseParam2.sdkTraceId = trackingModel2 != null ? trackingModel2.traceId : ApiReferer.generateTraceId(LoginType.LocalLoginType.SMS_LOGIN, str);
                SmsLoginTask smsLoginTask4 = SmsLoginTask.this;
                LoginBaseParam loginBaseParam3 = smsLoginTask4.loginParam;
                loginBaseParam3.loginSourceType = LoginType.LocalLoginType.SMS_LOGIN;
                loginBaseParam3.utPageName = str;
                TrackingModel trackingModel3 = smsLoginTask4.trackingModel;
                loginBaseParam3.spm = trackingModel3 == null ? "" : trackingModel3.pageSpm;
                loginBaseParam3.nativeLoginType = smsLoginTask4.getLoginType();
                Properties properties = new Properties();
                properties.setProperty("sdkTraceId", SmsLoginTask.this.loginParam.sdkTraceId + "");
                properties.setProperty("monitor", "T");
                properties.setProperty("site", DataProviderFactory.getDataProvider().getSite() + "");
                properties.setProperty("loginId", SmsLoginTask.this.loginParam.loginId + "");
                UserTrackAdapter.sendUT(str, UTConstant.CustomEvent.UT_SINGLE_LOGIN_COMMIT, "", LoginType.LocalLoginType.SMS_LOGIN, properties);
                MainThreadExecutor.execute(new Runnable() { // from class: com.ali.user.mobile.login.tasks.SmsLoginTask.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        commonDataCallback.onSuccess(null);
                    }
                });
            }
        });
    }

    @Override // com.ali.user.mobile.login.tasks.BaseLoginTask
    public void invokeLoginRpc(LoginBaseParam loginBaseParam, RpcRequestCallback<LoginReturnData> rpcRequestCallback) {
        LoginComponent.getInstance().smsLogin(loginBaseParam, rpcRequestCallback);
    }

    @Override // com.ali.user.mobile.login.tasks.BaseLoginTask
    public String getLoginType() {
        return LoginType.ServerLoginType.SMSLogin.getType();
    }
}
