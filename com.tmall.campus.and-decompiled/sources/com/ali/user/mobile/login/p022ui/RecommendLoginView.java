package com.ali.user.mobile.login.p022ui;

import com.ali.user.mobile.login.presenter.LoginFlowReturnData;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.rpc.RpcResponse;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface RecommendLoginView extends OneKeyLoginView {
    void onFlowLimitLocked(String str);

    void onGuideH5(LoginParam loginParam, RpcResponse<LoginFlowReturnData> rpcResponse);

    void onNeedAlert(LoginParam loginParam, RpcResponse<LoginFlowReturnData> rpcResponse);

    void onRecommendBioLogin(String str, List<String> list, LoginParam loginParam);

    void onRecommendFaceLogin(String str, List<String> list, LoginParam loginParam);

    void onRecommendPwdLogin(String str, List<String> list, LoginParam loginParam);

    void onRecommendSimLogin(String str, List<String> list, LoginParam loginParam);

    void onRecommendSmsLogin(String str, List<String> list, LoginParam loginParam);

    void updateAccountInfo(LoginFlowReturnData loginFlowReturnData);
}
