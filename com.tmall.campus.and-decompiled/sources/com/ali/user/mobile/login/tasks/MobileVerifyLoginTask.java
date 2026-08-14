package com.ali.user.mobile.login.tasks;

import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.callback.CommonDataCallback;
import com.ali.user.mobile.callback.LoginTasksCallback;
import com.ali.user.mobile.callback.RpcRequestCallback;
import com.ali.user.mobile.exception.ErrorCode;
import com.ali.user.mobile.exception.LoginException;
import com.ali.user.mobile.log.ApiReferer;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.LoginDataRepository;
import com.ali.user.mobile.model.LoginBaseParam;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.NumAuthTokenCallback;
import com.ali.user.mobile.model.TokenType;
import com.ali.user.mobile.model.TrackingModel;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;
import com.ali.user.mobile.service.NumberAuthService;
import com.ali.user.mobile.service.ServiceFactory;
import com.ali.user.mobile.utils.BackgroundExecutor;
import com.ali.user.mobile.utils.MainThreadExecutor;
import java.util.HashMap;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public class MobileVerifyLoginTask extends BaseLoginTask {
    @Override // com.ali.user.mobile.login.tasks.BaseLoginTask
    public void buildLoginParam(final CommonDataCallback commonDataCallback) {
        BackgroundExecutor.execute(new Runnable() { // from class: com.ali.user.mobile.login.tasks.MobileVerifyLoginTask.1
            @Override // java.lang.Runnable
            public void run() {
                MobileVerifyLoginTask.this.matchHistoryAccount();
                MainThreadExecutor.execute(new Runnable() { // from class: com.ali.user.mobile.login.tasks.MobileVerifyLoginTask.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        RunnableC28221 runnableC28221 = RunnableC28221.this;
                        MobileVerifyLoginTask.this.fetchVerificationToken(commonDataCallback);
                    }
                });
            }
        });
    }

    public void fetchVerificationToken(final CommonDataCallback commonDataCallback) {
        TrackingModel trackingModel = this.trackingModel;
        final String str = trackingModel == null ? UTConstant.PageName.UT_PAGE_EXTEND : trackingModel.pageName;
        String str2 = trackingModel == null ? "" : trackingModel.pageSpm;
        if (this.loginParam == null) {
            LoginBaseParam loginBaseParam = new LoginBaseParam();
            this.loginParam = loginBaseParam;
            loginBaseParam.site = DataProviderFactory.getDataProvider().getSite();
        }
        LoginBaseParam loginBaseParam2 = this.loginParam;
        TrackingModel trackingModel2 = this.trackingModel;
        loginBaseParam2.sdkTraceId = trackingModel2 != null ? trackingModel2.traceId : ApiReferer.generateTraceId(LoginType.LocalLoginType.MOBILE_VERIFY_LOGIN, str);
        LoginBaseParam loginBaseParam3 = this.loginParam;
        loginBaseParam3.loginSourceType = LoginType.LocalLoginType.MOBILE_VERIFY_LOGIN;
        loginBaseParam3.utPageName = str;
        loginBaseParam3.spm = str2;
        loginBaseParam3.nativeLoginType = getLoginType();
        HashMap map = new HashMap();
        map.put("sdkTraceId", this.loginParam.sdkTraceId + "");
        UserTrackAdapter.control(str, str2, UTConstant.CustomEvent.UT_LOGIN_ACTION, "", LoginType.LocalLoginType.MOBILE_VERIFY_LOGIN, map);
        if (ServiceFactory.getService(NumberAuthService.class) == null) {
            if (commonDataCallback != null) {
                commonDataCallback.onFail(ErrorCode.MOBILE_VERIFY_LOGIN_GET_TOKEN_FAIL, "");
            }
        } else {
            showLoading();
            Properties properties = new Properties();
            properties.setProperty("monitor", "T");
            UserTrackAdapter.sendUT(str, "sim_access_code_commit", "", LoginType.LocalLoginType.MOBILE_VERIFY_LOGIN, properties);
            ((NumberAuthService) ServiceFactory.getService(NumberAuthService.class)).getToken(new NumAuthTokenCallback() { // from class: com.ali.user.mobile.login.tasks.MobileVerifyLoginTask.2
                @Override // com.ali.user.mobile.model.NumAuthTokenCallback
                public void onGetAuthTokenSuccess(String str3) {
                    MobileVerifyLoginTask.this.dismissLoading();
                    Properties properties2 = new Properties();
                    properties2.setProperty("monitor", "T");
                    UserTrackAdapter.sendUT(str, "sim_access_code_success", "", LoginType.LocalLoginType.MOBILE_VERIFY_LOGIN, properties2);
                    Properties properties3 = new Properties();
                    properties3.setProperty("sdkTraceId", MobileVerifyLoginTask.this.loginParam.sdkTraceId + "");
                    properties3.setProperty("monitor", "T");
                    properties3.setProperty("site", DataProviderFactory.getDataProvider().getSite() + "");
                    properties3.setProperty("loginId", MobileVerifyLoginTask.this.loginParam.loginId + "");
                    UserTrackAdapter.sendUT(str, UTConstant.CustomEvent.UT_SINGLE_LOGIN_COMMIT, "", LoginType.LocalLoginType.MOBILE_VERIFY_LOGIN, properties3);
                    LoginBaseParam loginBaseParam4 = MobileVerifyLoginTask.this.loginParam;
                    loginBaseParam4.token = str3;
                    loginBaseParam4.tokenType = TokenType.NUMBER;
                    CommonDataCallback commonDataCallback2 = commonDataCallback;
                    if (commonDataCallback2 != null) {
                        commonDataCallback2.onSuccess(null);
                    }
                }

                @Override // com.ali.user.mobile.model.NumAuthTokenCallback
                public void onGetAuthTokenFail(int i, final String str3) {
                    MobileVerifyLoginTask.this.dismissLoading();
                    Properties properties2 = new Properties();
                    properties2.setProperty("monitor", "T");
                    UserTrackAdapter.sendUT(str, "sim_access_code_failure", i + "", LoginType.LocalLoginType.MOBILE_VERIFY_LOGIN, properties2);
                    MainThreadExecutor.execute(new Runnable() { // from class: com.ali.user.mobile.login.tasks.MobileVerifyLoginTask.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            CommonDataCallback commonDataCallback2 = commonDataCallback;
                            if (commonDataCallback2 != null) {
                                commonDataCallback2.onFail(ErrorCode.MOBILE_VERIFY_LOGIN_GET_TOKEN_FAIL, str3);
                            }
                        }
                    });
                }
            });
        }
    }

    @Override // com.ali.user.mobile.login.tasks.BaseLoginTask
    public void invokeLoginRpc(LoginBaseParam loginBaseParam, RpcRequestCallback<LoginReturnData> rpcRequestCallback) {
        LoginDataRepository.getInstance().simLoginWithUserInput(loginBaseParam, rpcRequestCallback);
    }

    @Override // com.ali.user.mobile.login.tasks.BaseLoginTask
    public void onReceiveRegister(LoginBaseParam loginBaseParam, RpcResponse<LoginReturnData> rpcResponse, LoginTasksCallback<LoginReturnData> loginTasksCallback) {
        String str;
        if (rpcResponse.code == 14044) {
            if (loginBaseParam == null) {
                str = UTConstant.PageName.UT_PAGE_EXTEND;
            } else {
                str = loginBaseParam.utPageName;
            }
            Properties properties = new Properties();
            properties.setProperty("monitor", "T");
            UserTrackAdapter.sendUT(str, UTConstant.CustomEvent.UT_SINGLE_LOGIN_FAILURE, UTConstant.ErrorCode.LOGIN2REG_CANCEL_ALERT, LoginType.LocalLoginType.MOBILE_VERIFY_LOGIN, properties);
            if (loginTasksCallback != null) {
                loginTasksCallback.onFail(new LoginException<>(ErrorCode.ACTION_TYPE_REGISTER_FAIL_14044, "", rpcResponse));
                return;
            }
            return;
        }
        super.onReceiveRegister(loginBaseParam, rpcResponse, loginTasksCallback);
    }

    @Override // com.ali.user.mobile.login.tasks.BaseLoginTask
    public String getLoginType() {
        return LoginType.ServerLoginType.MobileVerifyLogin.getType();
    }
}
