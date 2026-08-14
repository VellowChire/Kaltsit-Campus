package com.ali.user.mobile.login.tasks;

import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.callback.CommonDataCallback;
import com.ali.user.mobile.callback.RpcRequestCallback;
import com.ali.user.mobile.data.LoginComponent;
import com.ali.user.mobile.log.ApiReferer;
import com.ali.user.mobile.model.LoginBaseParam;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.TrackingModel;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;
import com.ali.user.mobile.utils.BackgroundExecutor;
import com.ali.user.mobile.utils.MainThreadExecutor;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class NickSmsSendTask extends SmsSendTask {
    @Override // com.ali.user.mobile.login.tasks.SmsSendTask, com.ali.user.mobile.login.tasks.BaseLoginTask
    public void buildLoginParam(final CommonDataCallback commonDataCallback) {
        BackgroundExecutor.execute(new Runnable() { // from class: com.ali.user.mobile.login.tasks.NickSmsSendTask.1
            @Override // java.lang.Runnable
            public void run() {
                NickSmsSendTask nickSmsSendTask = NickSmsSendTask.this;
                if (nickSmsSendTask.loginParam == null) {
                    nickSmsSendTask.loginParam = new LoginBaseParam();
                    NickSmsSendTask.this.loginParam.site = DataProviderFactory.getDataProvider().getSite();
                }
                NickSmsSendTask nickSmsSendTask2 = NickSmsSendTask.this;
                TrackingModel trackingModel = nickSmsSendTask2.trackingModel;
                String str = trackingModel == null ? UTConstant.PageName.UT_PAGE_EXTEND : trackingModel.pageName;
                LoginBaseParam loginBaseParam = nickSmsSendTask2.loginParam;
                if (loginBaseParam.ext == null) {
                    loginBaseParam.ext = new HashMap();
                }
                NickSmsSendTask.this.loginParam.ext.put("apiReferer", ApiReferer.generateApiReferer());
                NickSmsSendTask.this.matchHistoryAccount();
                NickSmsSendTask nickSmsSendTask3 = NickSmsSendTask.this;
                LoginBaseParam loginBaseParam2 = nickSmsSendTask3.loginParam;
                TrackingModel trackingModel2 = nickSmsSendTask3.trackingModel;
                loginBaseParam2.sdkTraceId = trackingModel2 != null ? trackingModel2.traceId : ApiReferer.generateTraceId(LoginType.LocalLoginType.NICK_SMS_LOGIN, str);
                NickSmsSendTask nickSmsSendTask4 = NickSmsSendTask.this;
                LoginBaseParam loginBaseParam3 = nickSmsSendTask4.loginParam;
                loginBaseParam3.loginSourceType = LoginType.LocalLoginType.NICK_SMS_LOGIN;
                loginBaseParam3.utPageName = str;
                TrackingModel trackingModel3 = nickSmsSendTask4.trackingModel;
                loginBaseParam3.spm = trackingModel3 == null ? "" : trackingModel3.pageSpm;
                loginBaseParam3.nativeLoginType = nickSmsSendTask4.getLoginType();
                MainThreadExecutor.execute(new Runnable() { // from class: com.ali.user.mobile.login.tasks.NickSmsSendTask.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        commonDataCallback.onSuccess(null);
                    }
                });
            }
        });
    }

    @Override // com.ali.user.mobile.login.tasks.SmsSendTask, com.ali.user.mobile.login.tasks.BaseLoginTask
    public void invokeLoginRpc(LoginBaseParam loginBaseParam, RpcRequestCallback<LoginReturnData> rpcRequestCallback) {
        LoginComponent.getInstance().sendSmsByLoginWithNick(loginBaseParam, rpcRequestCallback);
    }

    @Override // com.ali.user.mobile.login.tasks.SmsSendTask, com.ali.user.mobile.login.tasks.BaseLoginTask
    public String getLoginType() {
        return LoginType.ServerLoginType.SMSLogin.getType();
    }
}
