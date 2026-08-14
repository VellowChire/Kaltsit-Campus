package com.ali.user.mobile.login.presenter;

import android.content.DialogInterface;
import android.text.TextUtils;
import com.ali.user.mobile.callback.LoginTasksCallback;
import com.ali.user.mobile.exception.LoginException;
import com.ali.user.mobile.log.ApiReferer;
import com.ali.user.mobile.login.LoginApi;
import com.ali.user.mobile.login.p022ui.BaseLoginView;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.TrackingModel;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.rpc.ApiConstants;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;
import com.ali.user.mobile.utils.ResourceUtil;

/* JADX INFO: loaded from: classes.dex */
public class BioPresenter extends BaseLoginPresenter {
    public LoginParam mLoginParam;
    public BaseLoginView mViewer;

    public BioPresenter(BaseLoginView baseLoginView, LoginParam loginParam) {
        super(baseLoginView, loginParam);
        this.mViewer = baseLoginView;
        this.mLoginParam = loginParam;
    }

    public void buildLoginParam() {
        if (this.mLoginParam == null) {
            this.mLoginParam = new LoginParam();
        }
    }

    @Override // com.ali.user.mobile.login.presenter.BaseLoginPresenter
    public void login() {
        BaseLoginView baseLoginView = this.mViewer;
        if (baseLoginView == null || !baseLoginView.isActive()) {
            return;
        }
        LoginParam loginParamM86915clone = this.mLoginParam.m86915clone();
        LoginApi.fingerLogin(loginParamM86915clone, buildTrackingModel(loginParamM86915clone), this.mViewer, new LoginTasksCallback<LoginReturnData>() { // from class: com.ali.user.mobile.login.presenter.BioPresenter.1
            @Override // com.ali.user.mobile.callback.LoginTasksCallback
            public void onSuccess(RpcResponse<LoginReturnData> rpcResponse) {
                BioPresenter.this.dismissLoading();
            }

            @Override // com.ali.user.mobile.callback.LoginTasksCallback
            public void onFail(LoginException<LoginReturnData> loginException) {
                BaseLoginView baseLoginView2 = BioPresenter.this.mViewer;
                if (baseLoginView2 == null || !baseLoginView2.isActive()) {
                    return;
                }
                BioPresenter.this.dismissLoading();
                if (loginException.getCode() == 700) {
                    BioPresenter bioPresenter = BioPresenter.this;
                    bioPresenter.onReceiveAlert(bioPresenter.mLoginParam, loginException.getOrinResponse());
                } else {
                    BioPresenter.this.mViewer.toast(loginException.getMsg(), 0);
                }
            }

            @Override // com.ali.user.mobile.callback.LoginTasksCallback
            public void onCancel() {
                BioPresenter.this.dismissLoading();
            }
        });
    }

    @Override // com.ali.user.mobile.login.presenter.BaseLoginPresenter
    public void onReceiveAlert(LoginParam loginParam, RpcResponse<LoginReturnData> rpcResponse) {
        boolean z;
        String str;
        String str2;
        String str3;
        if (this.mViewer != null) {
            String networkError = rpcResponse.message;
            LoginReturnData loginReturnData = rpcResponse.returnValue;
            if (loginReturnData == null || loginReturnData.extMap == null) {
                z = false;
                str = "";
            } else {
                String str4 = loginReturnData.extMap.get(ApiConstants.ApiField.SNS_BIND_TITLE);
                String str5 = rpcResponse.returnValue.extMap.get(ApiConstants.ApiField.SNS_BIND_CONTENT);
                z = true;
                str = str4;
                networkError = str5;
            }
            if (TextUtils.isEmpty(networkError)) {
                networkError = ResourceUtil.getNetworkError();
            }
            if (z) {
                str2 = networkError;
                str3 = str;
            } else {
                str3 = networkError;
                str2 = "";
            }
            BaseLoginView baseLoginView = this.mViewer;
            baseLoginView.alert(str3, str2, baseLoginView.getBaseActivity().getResources().getString(C2956R.string.aliuser_common_ok), new DialogInterface.OnClickListener() { // from class: com.ali.user.mobile.login.presenter.BioPresenter.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    BaseLoginView baseLoginView2 = BioPresenter.this.mViewer;
                    if (baseLoginView2 == null || !baseLoginView2.isActive()) {
                        return;
                    }
                    BioPresenter.this.mViewer.dismissAlertDialog();
                }
            }, null, null);
        }
    }

    @Override // com.ali.user.mobile.login.presenter.BaseLoginPresenter
    public void dismissLoading() {
        BaseLoginView baseLoginView = this.mViewer;
        if (baseLoginView == null || !baseLoginView.isActive()) {
            return;
        }
        this.mViewer.dismissLoading();
    }

    private TrackingModel buildTrackingModel(LoginParam loginParam) {
        TrackingModel trackingModel = new TrackingModel();
        trackingModel.pageName = loginParam.utPageName;
        trackingModel.pageSpm = loginParam.spm;
        String localLoginType = getLocalLoginType();
        trackingModel.loginType = localLoginType;
        trackingModel.traceId = ApiReferer.generateTraceId(localLoginType, trackingModel.pageName);
        return trackingModel;
    }

    @Override // com.ali.user.mobile.login.presenter.BaseLoginPresenter
    public String getLocalLoginType() {
        return LoginType.LocalLoginType.BIO_LOGIN;
    }
}
