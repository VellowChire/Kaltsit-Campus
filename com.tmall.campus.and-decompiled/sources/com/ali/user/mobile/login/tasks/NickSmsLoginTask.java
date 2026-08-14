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
public class NickSmsLoginTask extends BaseLoginTask {
    @Override // com.ali.user.mobile.login.tasks.BaseLoginTask
    public void buildLoginParam(final CommonDataCallback commonDataCallback) {
        BackgroundExecutor.execute(new Runnable() { // from class: com.ali.user.mobile.login.tasks.NickSmsLoginTask.1
            @Override // java.lang.Runnable
            public void run() {
                NickSmsLoginTask nickSmsLoginTask = NickSmsLoginTask.this;
                if (nickSmsLoginTask.loginParam == null) {
                    nickSmsLoginTask.loginParam = new LoginBaseParam();
                    NickSmsLoginTask.this.loginParam.site = DataProviderFactory.getDataProvider().getSite();
                }
                NickSmsLoginTask nickSmsLoginTask2 = NickSmsLoginTask.this;
                TrackingModel trackingModel = nickSmsLoginTask2.trackingModel;
                String str = trackingModel == null ? UTConstant.PageName.UT_PAGE_EXTEND : trackingModel.pageName;
                LoginBaseParam loginBaseParam = nickSmsLoginTask2.loginParam;
                if (loginBaseParam.ext == null) {
                    loginBaseParam.ext = new HashMap();
                }
                NickSmsLoginTask.this.loginParam.ext.put("apiReferer", ApiReferer.generateApiReferer());
                NickSmsLoginTask.this.matchHistoryAccount();
                NickSmsLoginTask nickSmsLoginTask3 = NickSmsLoginTask.this;
                LoginBaseParam loginBaseParam2 = nickSmsLoginTask3.loginParam;
                TrackingModel trackingModel2 = nickSmsLoginTask3.trackingModel;
                loginBaseParam2.sdkTraceId = trackingModel2 != null ? trackingModel2.traceId : ApiReferer.generateTraceId(LoginType.LocalLoginType.NICK_SMS_LOGIN, str);
                NickSmsLoginTask nickSmsLoginTask4 = NickSmsLoginTask.this;
                LoginBaseParam loginBaseParam3 = nickSmsLoginTask4.loginParam;
                loginBaseParam3.loginSourceType = LoginType.LocalLoginType.NICK_SMS_LOGIN;
                loginBaseParam3.utPageName = str;
                TrackingModel trackingModel3 = nickSmsLoginTask4.trackingModel;
                loginBaseParam3.spm = trackingModel3 == null ? "" : trackingModel3.pageSpm;
                loginBaseParam3.nativeLoginType = nickSmsLoginTask4.getLoginType();
                Properties properties = new Properties();
                properties.setProperty("sdkTraceId", NickSmsLoginTask.this.loginParam.sdkTraceId + "");
                properties.setProperty("monitor", "T");
                properties.setProperty("site", DataProviderFactory.getDataProvider().getSite() + "");
                properties.setProperty("loginId", NickSmsLoginTask.this.loginParam.loginId + "");
                UserTrackAdapter.sendUT(str, UTConstant.CustomEvent.UT_SINGLE_LOGIN_COMMIT, "", LoginType.LocalLoginType.NICK_SMS_LOGIN, properties);
                MainThreadExecutor.execute(new Runnable() { // from class: com.ali.user.mobile.login.tasks.NickSmsLoginTask.1.1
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
        LoginComponent.getInstance().smsLoginWithNick(loginBaseParam, rpcRequestCallback);
    }

    @Override // com.ali.user.mobile.login.tasks.BaseLoginTask
    public String getLoginType() {
        return LoginType.ServerLoginType.SMSLogin.getType();
    }
}
