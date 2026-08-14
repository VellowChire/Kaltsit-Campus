package com.ali.user.mobile.url.service.impl;

import android.text.TextUtils;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.callback.RpcRequestCallback;
import com.ali.user.mobile.info.AlipayInfo;
import com.ali.user.mobile.info.AppInfo;
import com.ali.user.mobile.model.DeviceTokenSignParam;
import com.ali.user.mobile.rpc.ApiConstants;
import com.ali.user.mobile.rpc.RpcRequest;
import com.ali.user.mobile.rpc.p024h5.MtopAccountCenterUrlResponseData;
import com.ali.user.mobile.rpc.p024h5.MtopCanChangeNickResponseData;
import com.ali.user.mobile.rpc.p024h5.MtopFoundPasswordResponseData;
import com.ali.user.mobile.security.AlibabaSecurityTokenService;
import com.ali.user.mobile.security.SecurityGuardManagerWraper;
import com.ali.user.mobile.service.RpcService;
import com.ali.user.mobile.service.ServiceFactory;
import com.ali.user.mobile.url.model.AcBaseParam;
import com.ali.user.mobile.utils.ResourceUtil;
import com.alibaba.fastjson.JSON;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class UrlFetchServiceImpl {
    private static UrlFetchServiceImpl instance;

    public static UrlFetchServiceImpl getInstance() {
        if (instance == null) {
            instance = new UrlFetchServiceImpl();
        }
        return instance;
    }

    private UrlFetchServiceImpl() {
    }

    public void foundH5urls(AcBaseParam acBaseParam, RpcRequestCallback rpcRequestCallback) {
        RpcRequest rpcRequestBuildBaseRequest = buildBaseRequest(acBaseParam);
        rpcRequestBuildBaseRequest.API_NAME = ApiConstants.ApiName.GET_HAVANA_ACCOUNT_URL;
        try {
            HashMap map = new HashMap();
            map.put("taobao", SecurityGuardManagerWraper.getWUA());
            rpcRequestBuildBaseRequest.addParam(ApiConstants.ApiField.RDS_INFO, JSON.toJSONString(map));
        } catch (Exception unused) {
        }
        rpcRequestBuildBaseRequest.addParam(ApiConstants.ApiField.APDID, AlipayInfo.getInstance().getApdid());
        HashMap map2 = new HashMap();
        map2.put("sdkTraceId", acBaseParam.sdkTraceId);
        if (DataProviderFactory.getDataProvider().getExternalData() != null) {
            map2.putAll(DataProviderFactory.getDataProvider().getExternalData());
        }
        rpcRequestBuildBaseRequest.addParam(MediationConstant.KEY_EXTRA_INFO, JSON.toJSONString(map2));
        rpcRequestBuildBaseRequest.addParam("scene", acBaseParam.scene);
        rpcRequestBuildBaseRequest.addParam(ApiConstants.ApiField.FROM_SITE, Integer.valueOf(acBaseParam.fromSite));
        rpcRequestBuildBaseRequest.addParam("version", "android:new");
        rpcRequestBuildBaseRequest.addParam(ApiConstants.ApiField.TRUST_LOGIN, "true");
        if (!TextUtils.isEmpty(acBaseParam.userInputName)) {
            rpcRequestBuildBaseRequest.addParam(ApiConstants.ApiField.USER_INPUT_NAME, acBaseParam.userInputName);
        }
        long j = acBaseParam.havanaId;
        if (j != 0) {
            rpcRequestBuildBaseRequest.addParam("havanaId", Long.valueOf(j));
        }
        ((RpcService) ServiceFactory.getService(RpcService.class)).remoteBusiness(rpcRequestBuildBaseRequest, MtopAccountCenterUrlResponseData.class, rpcRequestCallback);
    }

    public MtopFoundPasswordResponseData foundPassword(AcBaseParam acBaseParam) {
        RpcRequest rpcRequestBuildBaseRequest = buildBaseRequest(acBaseParam);
        rpcRequestBuildBaseRequest.API_NAME = ApiConstants.ApiName.GENERATE_URL;
        rpcRequestBuildBaseRequest.addParam("appVersion", AppInfo.getInstance().getAndroidAppVersion());
        rpcRequestBuildBaseRequest.addParam("sdkVersion", AppInfo.getInstance().getSdkVersion());
        rpcRequestBuildBaseRequest.addParam("deviceTokenKey", acBaseParam.deviceTokenKey);
        String strValueOf = String.valueOf(acBaseParam.havanaId);
        rpcRequestBuildBaseRequest.addParam(ApiConstants.ApiField.HID, strValueOf);
        String strValueOf2 = String.valueOf(System.currentTimeMillis());
        rpcRequestBuildBaseRequest.addParam("timestamp", strValueOf2);
        HashMap map = new HashMap();
        map.put("taobao", SecurityGuardManagerWraper.getWUA());
        rpcRequestBuildBaseRequest.addParam(ApiConstants.ApiField.WIRELESS_ENVM, JSON.toJSONString(map));
        DeviceTokenSignParam deviceTokenSignParam = new DeviceTokenSignParam();
        if (!TextUtils.isEmpty(DataProviderFactory.getDataProvider().getAppkey())) {
            deviceTokenSignParam.addAppKey(DataProviderFactory.getDataProvider().getAppkey());
        }
        deviceTokenSignParam.addAppVersion(AppInfo.getInstance().getAndroidAppVersion());
        deviceTokenSignParam.addHavanaId(strValueOf);
        deviceTokenSignParam.addTimestamp(strValueOf2);
        deviceTokenSignParam.addSDKVersion(AppInfo.getInstance().getSdkVersion());
        if (!TextUtils.isEmpty(acBaseParam.deviceTokenKey)) {
            rpcRequestBuildBaseRequest.addParam(ApiConstants.ApiField.LOGIN_SIGN, AlibabaSecurityTokenService.sign(acBaseParam.deviceTokenKey, deviceTokenSignParam.build()));
        }
        return (MtopFoundPasswordResponseData) ((RpcService) ServiceFactory.getService(RpcService.class)).post(rpcRequestBuildBaseRequest, MtopFoundPasswordResponseData.class, String.valueOf(acBaseParam.havanaId));
    }

    public void navBySceneRemote(AcBaseParam acBaseParam, RpcRequestCallback rpcRequestCallback) {
        ((RpcService) ServiceFactory.getService(RpcService.class)).remoteBusiness(buildNavBySceneRequest(acBaseParam), MtopAccountCenterUrlResponseData.class, rpcRequestCallback);
    }

    private RpcRequest buildNavBySceneRequest(AcBaseParam acBaseParam) {
        RpcRequest rpcRequestBuildBaseRequest = buildBaseRequest(acBaseParam);
        rpcRequestBuildBaseRequest.API_NAME = ApiConstants.ApiName.GET_URL_WITH_SESSION;
        rpcRequestBuildBaseRequest.NEED_ECODE = true;
        rpcRequestBuildBaseRequest.NEED_SESSION = true;
        if (DataProviderFactory.getDataProvider().isYoukuApps()) {
            rpcRequestBuildBaseRequest.preDomain = DataProviderFactory.getDataProvider().getSessionPreDomain();
            rpcRequestBuildBaseRequest.onlineDomain = DataProviderFactory.getDataProvider().getSessionOnlineDomain();
        }
        rpcRequestBuildBaseRequest.addParam(ApiConstants.ApiField.APDID, AlipayInfo.getInstance().getApdid());
        try {
            HashMap map = new HashMap();
            map.put("taobao", SecurityGuardManagerWraper.getWUA());
            rpcRequestBuildBaseRequest.addParam(ApiConstants.ApiField.RDS_INFO, map);
        } catch (Exception e) {
            e.printStackTrace();
        }
        rpcRequestBuildBaseRequest.addParam("scene", acBaseParam.scene);
        rpcRequestBuildBaseRequest.addParam(ApiConstants.ApiField.FROM_SITE, Integer.valueOf(acBaseParam.fromSite));
        rpcRequestBuildBaseRequest.addParam("appVersion", AppInfo.getInstance().getAppVersion());
        rpcRequestBuildBaseRequest.addParam("sdkVersion", AppInfo.getInstance().getSdkVersion());
        rpcRequestBuildBaseRequest.addParam(ApiConstants.ApiField.TRUST_LOGIN, "true");
        if (DataProviderFactory.getDataProvider().getExternalData() != null) {
            rpcRequestBuildBaseRequest.addParam(MediationConstant.KEY_EXTRA_INFO, JSON.toJSONString(DataProviderFactory.getDataProvider().getExternalData()));
        }
        return rpcRequestBuildBaseRequest;
    }

    public void checkNickModifiable(RpcRequestCallback rpcRequestCallback) {
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.API_NAME = ApiConstants.ApiName.CAN_CHANGE_NICK;
        rpcRequest.VERSION = "1.0";
        rpcRequest.NEED_ECODE = true;
        rpcRequest.NEED_SESSION = true;
        ((RpcService) ServiceFactory.getService(RpcService.class)).remoteBusiness(rpcRequest, MtopCanChangeNickResponseData.class, rpcRequestCallback);
    }

    private RpcRequest buildBaseRequest(AcBaseParam acBaseParam) {
        RpcRequest rpcRequest = new RpcRequest();
        rpcRequest.requestSite = acBaseParam.fromSite;
        rpcRequest.addParam("appKey", DataProviderFactory.getDataProvider().getAppkey());
        rpcRequest.addParam("locale", ResourceUtil.getLocaleStr());
        rpcRequest.addParam("umidToken", AppInfo.getInstance().getUmidToken());
        return rpcRequest;
    }
}
