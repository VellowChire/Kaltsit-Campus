package com.ali.user.mobile.login.presenter;

import com.ali.user.mobile.callback.LoginTasksCallback;
import com.ali.user.mobile.exception.LoginException;
import com.ali.user.mobile.log.ApiReferer;
import com.ali.user.mobile.login.LoginApi;
import com.ali.user.mobile.login.p022ui.BaseLoginView;
import com.ali.user.mobile.login.p022ui.OneKeyLoginView;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.TrackingModel;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;

/* JADX INFO: loaded from: classes.dex */
public class SimVerifyPresenter extends BaseLoginPresenter {
    protected static final String TAG = "login." + SimVerifyPresenter.class.getSimpleName();

    public SimVerifyPresenter(BaseLoginView baseLoginView, LoginParam loginParam) {
        super(baseLoginView, loginParam);
    }

    public void simLoginWithUserInput(String str) {
        if (this.mLoginParam == null) {
            this.mLoginParam = new LoginParam();
        }
        LoginParam loginParam = this.mLoginParam;
        loginParam.loginId = str;
        login(loginParam);
    }

    public void login(LoginParam loginParam) {
        BaseLoginView baseLoginView = this.mViewer;
        if (baseLoginView == null || !baseLoginView.isActive()) {
            return;
        }
        LoginApi.mobileVerifyLogin(loginParam, buildTrackingModel(), this.mViewer, new LoginTasksCallback<LoginReturnData>() { // from class: com.ali.user.mobile.login.presenter.SimVerifyPresenter.1
            @Override // com.ali.user.mobile.callback.LoginTasksCallback
            public void onCancel() {
            }

            @Override // com.ali.user.mobile.callback.LoginTasksCallback
            public void onSuccess(RpcResponse<LoginReturnData> rpcResponse) {
            }

            @Override // com.ali.user.mobile.callback.LoginTasksCallback
            public void onFail(LoginException<LoginReturnData> loginException) {
                BaseLoginView baseLoginView2 = SimVerifyPresenter.this.mViewer;
                if (baseLoginView2 == null || !baseLoginView2.isActive()) {
                    return;
                }
                if (loginException.getCode() == 3013) {
                    BaseLoginView baseLoginView3 = SimVerifyPresenter.this.mViewer;
                    if (baseLoginView3 instanceof OneKeyLoginView) {
                        ((OneKeyLoginView) baseLoginView3).onGetAccessTokenFail();
                        return;
                    }
                    return;
                }
                if (loginException.getCode() == 14044 && loginException.getOrinResponse() != null && loginException.getOrinResponse().returnValue != null) {
                    BaseLoginView baseLoginView4 = SimVerifyPresenter.this.mViewer;
                    if (baseLoginView4 instanceof OneKeyLoginView) {
                        ((OneKeyLoginView) baseLoginView4).onNeedVerifyMobileForReg(loginException.getMsg(), loginException.getOrinResponse().returnValue.mobile);
                        return;
                    }
                    return;
                }
                if (loginException.getCode() == 800 || loginException.getCode() == 700) {
                    SimVerifyPresenter simVerifyPresenter = SimVerifyPresenter.this;
                    simVerifyPresenter.onReceiveToast(simVerifyPresenter.mLoginParam, loginException.getOrinResponse());
                } else {
                    SimVerifyPresenter.this.mViewer.toast(loginException.getMsg(), 0);
                }
            }
        });
    }

    private TrackingModel buildTrackingModel() {
        TrackingModel trackingModel = new TrackingModel();
        trackingModel.pageName = this.mViewer.getPageName();
        trackingModel.pageSpm = this.mViewer.getPageSpm();
        String localLoginType = getLocalLoginType();
        trackingModel.loginType = localLoginType;
        trackingModel.traceId = ApiReferer.generateTraceId(localLoginType, trackingModel.pageName);
        return trackingModel;
    }

    @Override // com.ali.user.mobile.login.presenter.BaseLoginPresenter
    public String getLocalLoginType() {
        return LoginType.LocalLoginType.MOBILE_VERIFY_LOGIN;
    }
}
