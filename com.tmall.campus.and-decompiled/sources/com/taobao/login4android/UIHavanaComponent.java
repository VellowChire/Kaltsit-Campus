package com.taobao.login4android;

import androidx.annotation.NonNull;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.callback.RpcRequestCallback;
import com.ali.user.mobile.info.AppInfo;
import com.ali.user.mobile.login.service.impl.UserLoginServiceImpl;
import com.ali.user.mobile.rpc.ApiConstants;
import com.ali.user.mobile.rpc.RpcRequest;
import com.ali.user.mobile.rpc.login.model.DefaultLoginResponseData;
import com.ali.user.mobile.rpc.login.model.MemberRequestBase;
import com.ali.user.mobile.rpc.login.model.TokenLoginRequest;
import com.ali.user.mobile.security.SecurityGuardManagerWraper;
import com.ali.user.mobile.service.RpcService;
import com.ali.user.mobile.service.ServiceFactory;
import com.alibaba.fastjson.JSON;
import com.taobao.login4android.qrcode.data.GenQrResponse;
import com.taobao.login4android.qrcode.data.QrCodeGenRequest;
import com.taobao.login4android.qrcode.data.QrCodeParam2;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class UIHavanaComponent {
    private static long mCurrentTime;

    public static void genQrCode(@NonNull QrCodeParam2 qrCodeParam2, RpcRequestCallback rpcRequestCallback) {
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.API_NAME = ApiConstants.ApiName.HAVANA_GEN_QR_CODE;
        rpcRequest.VERSION = "1.0";
        QrCodeGenRequest qrCodeGenRequest = new QrCodeGenRequest();
        DataProviderFactory.getApplicationContext();
        qrCodeGenRequest.appName = DataProviderFactory.getDataProvider().getAppkey();
        qrCodeGenRequest.sdkVersion = AppInfo.getInstance().getSdkVersion();
        qrCodeGenRequest.utdid = AppInfo.getInstance().getUtdid();
        qrCodeGenRequest.qrCodeSize = qrCodeParam2.qrCodeSize;
        qrCodeGenRequest.genShortUrl = qrCodeParam2.genShortUrl;
        rpcRequest.addParam("qrCodeGenInfo", JSON.toJSONString(qrCodeGenRequest));
        rpcRequest.addParam("riskControlInfo", JSON.toJSONString(SecurityGuardManagerWraper.buildWSecurityData()));
        rpcRequest.addParam("ext", JSON.toJSONString(new HashMap()));
        ((RpcService) ServiceFactory.getService(RpcService.class)).remoteBusiness(rpcRequest, GenQrResponse.class, rpcRequestCallback);
    }

    @NonNull
    private static RpcRequest getRpcRequest(String str) {
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.API_NAME = ApiConstants.ApiName.HAVANA_LOGIN_BY_QR_CODE;
        rpcRequest.VERSION = "1.0";
        TokenLoginRequest tokenLoginRequest = new TokenLoginRequest();
        tokenLoginRequest.token = str;
        tokenLoginRequest.tokenType = "newQRCode";
        buildBaseLoginRequest(tokenLoginRequest);
        rpcRequest.addParam("tokenInfo", JSON.toJSONString(tokenLoginRequest));
        rpcRequest.addParam("riskControlInfo", JSON.toJSONString(SecurityGuardManagerWraper.buildWSecurityData()));
        UserLoginServiceImpl.buildExt(tokenLoginRequest);
        return rpcRequest;
    }

    public static DefaultLoginResponseData qrLogin(String str) {
        return (DefaultLoginResponseData) ((RpcService) ServiceFactory.getService(RpcService.class)).post(getRpcRequest(str), DefaultLoginResponseData.class);
    }

    private static void buildBaseLoginRequest(MemberRequestBase memberRequestBase) {
        memberRequestBase.appName = DataProviderFactory.getDataProvider().getAppkey();
        memberRequestBase.sdkVersion = AppInfo.getInstance().getSdkVersion();
        memberRequestBase.ttid = DataProviderFactory.getDataProvider().getTTID();
        memberRequestBase.utdid = AppInfo.getInstance().getUtdid();
    }
}
