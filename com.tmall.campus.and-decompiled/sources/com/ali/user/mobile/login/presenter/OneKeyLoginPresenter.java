package com.ali.user.mobile.login.presenter;

import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.callback.LoginTasksCallback;
import com.ali.user.mobile.exception.LoginException;
import com.ali.user.mobile.log.ApiReferer;
import com.ali.user.mobile.login.LoginApi;
import com.ali.user.mobile.login.p022ui.BaseLoginView;
import com.ali.user.mobile.login.p022ui.OneKeyLoginFragment;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.TrackingModel;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;

/* JADX INFO: loaded from: classes.dex */
public class OneKeyLoginPresenter extends BaseLoginPresenter {
    protected static final String TAG = "login." + OneKeyLoginPresenter.class.getSimpleName();

    public OneKeyLoginPresenter(BaseLoginView baseLoginView, LoginParam loginParam) {
        super(baseLoginView, loginParam);
    }

    @Override // com.ali.user.mobile.login.presenter.BaseLoginPresenter
    public void login() {
        BaseLoginView baseLoginView = this.mViewer;
        if (baseLoginView == null || !baseLoginView.isActive()) {
            return;
        }
        LoginApi.simLogin(this.mLoginParam, buildTrackingModel(), this.mViewer, new LoginTasksCallback<LoginReturnData>() { // from class: com.ali.user.mobile.login.presenter.OneKeyLoginPresenter.1
            @Override // com.ali.user.mobile.callback.LoginTasksCallback
            public void onCancel() {
            }

            @Override // com.ali.user.mobile.callback.LoginTasksCallback
            public void onSuccess(RpcResponse<LoginReturnData> rpcResponse) {
            }

            @Override // com.ali.user.mobile.callback.LoginTasksCallback
            public void onFail(LoginException<LoginReturnData> loginException) {
                BaseLoginView baseLoginView2 = OneKeyLoginPresenter.this.mViewer;
                if (baseLoginView2 == null || !baseLoginView2.isActive()) {
                    return;
                }
                if (loginException.getCode() == 3010 || loginException.getCode() == 14076) {
                    OneKeyLoginPresenter.this.mViewer.toast(DataProviderFactory.getApplicationContext().getString(C2956R.string.aliuser_onekey_login_fail_tip), 0);
                    BaseLoginView baseLoginView3 = OneKeyLoginPresenter.this.mViewer;
                    if (baseLoginView3 instanceof OneKeyLoginFragment) {
                        ((OneKeyLoginFragment) baseLoginView3).switchToRecommendLogin();
                        return;
                    }
                    return;
                }
                if (loginException.getCode() == 14044 && loginException.getOrinResponse() != null && loginException.getOrinResponse().returnValue != null) {
                    BaseLoginView baseLoginView4 = OneKeyLoginPresenter.this.mViewer;
                    if (baseLoginView4 instanceof OneKeyLoginFragment) {
                        ((OneKeyLoginFragment) baseLoginView4).onNeedVerifyMobileForReg(loginException.getMsg(), loginException.getOrinResponse().returnValue.mobile);
                        return;
                    }
                    return;
                }
                if (loginException.getCode() == 800 || loginException.getCode() == 700) {
                    OneKeyLoginPresenter oneKeyLoginPresenter = OneKeyLoginPresenter.this;
                    oneKeyLoginPresenter.onReceiveToast(oneKeyLoginPresenter.mLoginParam, loginException.getOrinResponse());
                } else {
                    OneKeyLoginPresenter.this.mViewer.toast(loginException.getMsg(), 0);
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
        return LoginType.LocalLoginType.SIM_LOGIN;
    }
}
