package com.ali.user.mobile.login.presenter;

import android.os.AsyncTask;
import android.text.TextUtils;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.callback.LoginTasksCallback;
import com.ali.user.mobile.coordinator.CoordinatorWrapper;
import com.ali.user.mobile.exception.LoginException;
import com.ali.user.mobile.log.ApiReferer;
import com.ali.user.mobile.login.LoginApi;
import com.ali.user.mobile.login.p022ui.BaseLoginView;
import com.ali.user.mobile.login.p022ui.FaceLoginView;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.model.LoginType;
import com.ali.user.mobile.model.TrackingModel;
import com.ali.user.mobile.model.UrlParam;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.login.model.LoginReturnData;
import com.ali.user.mobile.service.FaceService;
import com.ali.user.mobile.service.NavigatorService;
import com.ali.user.mobile.service.ServiceFactory;
import com.ali.user.mobile.verify.impl.VerifyServiceImpl;
import com.ali.user.mobile.verify.model.GetVerifyUrlResponse;
import com.ali.user.mobile.verify.model.GetVerifyUrlReturnData;
import com.ali.user.mobile.verify.model.VerifyParam;

/* JADX INFO: loaded from: classes.dex */
public class FaceLoginPresenter extends BaseLoginPresenter {
    public FaceLoginPresenter(BaseLoginView baseLoginView, LoginParam loginParam) {
        super(baseLoginView, loginParam);
    }

    public void fetchScanToken(LoginParam loginParam) {
        LoginApi.faceLogin(loginParam, buildTrackingModel(), this.mViewer, new LoginTasksCallback<LoginReturnData>() { // from class: com.ali.user.mobile.login.presenter.FaceLoginPresenter.1
            @Override // com.ali.user.mobile.callback.LoginTasksCallback
            public void onCancel() {
            }

            @Override // com.ali.user.mobile.callback.LoginTasksCallback
            public void onSuccess(RpcResponse<LoginReturnData> rpcResponse) {
            }

            @Override // com.ali.user.mobile.callback.LoginTasksCallback
            public void onFail(LoginException<LoginReturnData> loginException) {
                BaseLoginView baseLoginView = FaceLoginPresenter.this.mViewer;
                if (baseLoginView == null || !baseLoginView.isActive() || loginException == null) {
                    return;
                }
                int code = loginException.getCode();
                if (code == 3008) {
                    ((FaceLoginView) FaceLoginPresenter.this.mViewer).toLastLoginFragment();
                } else if (code == 3009) {
                    BaseLoginView baseLoginView2 = FaceLoginPresenter.this.mViewer;
                    baseLoginView2.toast(baseLoginView2.getBaseActivity().getString(C2956R.string.aliuser_scan_login_fail), 0);
                } else {
                    FaceLoginPresenter.this.mViewer.toast((loginException.getOrinResponse() == null || TextUtils.isEmpty(loginException.getOrinResponse().message)) ? FaceLoginPresenter.this.mViewer.getBaseActivity().getString(C2956R.string.aliuser_network_error) : loginException.getOrinResponse().message, 0);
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

    public void activeFaceLogin(final LoginParam loginParam) {
        if (loginParam == null) {
            return;
        }
        new CoordinatorWrapper().execute(new AsyncTask<Object, Void, GetVerifyUrlResponse>() { // from class: com.ali.user.mobile.login.presenter.FaceLoginPresenter.2
            private long userId;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.AsyncTask
            public GetVerifyUrlResponse doInBackground(Object[] objArr) {
                VerifyParam verifyParam = new VerifyParam();
                verifyParam.fromSite = FaceLoginPresenter.this.mViewer.getLoginSite();
                verifyParam.actionType = "h5_non_login_open_verify";
                LoginParam loginParam2 = loginParam;
                if (loginParam2 != null) {
                    verifyParam.deviceTokenKey = loginParam2.deviceTokenKey;
                    verifyParam.userId = loginParam.hid + "";
                    this.userId = loginParam.hid;
                }
                try {
                    return VerifyServiceImpl.getInstance().getNonLoginVerfiyUrl(verifyParam);
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.os.AsyncTask
            public void onPostExecute(GetVerifyUrlResponse getVerifyUrlResponse) {
                T t;
                if (getVerifyUrlResponse == null) {
                    return;
                }
                if (getVerifyUrlResponse.code == 3000 && (t = getVerifyUrlResponse.returnValue) != 0 && !TextUtils.isEmpty(((GetVerifyUrlReturnData) t).url)) {
                    UrlParam urlParam = new UrlParam();
                    urlParam.url = ((GetVerifyUrlReturnData) getVerifyUrlResponse.returnValue).url;
                    urlParam.ivScene = "h5_non_login_open_verify";
                    urlParam.userid = this.userId + "";
                    if (DataProviderFactory.getDataProvider().isTaobaoApp()) {
                        ((FaceService) ServiceFactory.getService(FaceService.class)).activeFaceLogin(((GetVerifyUrlReturnData) getVerifyUrlResponse.returnValue).url, null);
                        return;
                    } else {
                        ((NavigatorService) ServiceFactory.getService(NavigatorService.class)).openWebViewPage(DataProviderFactory.getApplicationContext(), urlParam);
                        return;
                    }
                }
                if (getVerifyUrlResponse.code == 13050) {
                    FaceLoginPresenter.this.fetchScanToken(loginParam);
                }
            }
        }, new Object[0]);
    }

    @Override // com.ali.user.mobile.login.presenter.BaseLoginPresenter
    public String getLocalLoginType() {
        return LoginType.LocalLoginType.SCAN_FACE_LOGIN;
    }
}
