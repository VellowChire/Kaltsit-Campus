package com.ali.user.mobile.rpc.impl;

import android.text.TextUtils;
import com.ali.user.mobile.app.LoginContext;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.app.dataprovider.IntOrangeResult;
import com.ali.user.mobile.callback.DataCallback;
import com.ali.user.mobile.callback.RpcRequestCallback;
import com.ali.user.mobile.callback.RpcRequestCallbackWithCode;
import com.ali.user.mobile.exception.RpcException;
import com.ali.user.mobile.info.AppInfo;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.rpc.RpcRequest;
import com.ali.user.mobile.rpc.RpcResponse;
import com.ali.user.mobile.rpc.filter.FilterManager;
import com.ali.user.mobile.utils.ResourceUtil;
import com.alibaba.fastjson.JSON;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.login4android.config.LoginSwitch;
import com.taobao.tao.remotebusiness.IRemoteBaseListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.mtop.common.MtopListener;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.MtopBuilder;
import mtopsdk.mtop.util.ErrorConstant;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes.dex */
public class MTOPWrapper {
    private static MTOPWrapper INSTANCE = null;
    private static final int MTOP_BIZ_CODE = 94;
    private static final String TAG = "login.MTOPWrapperImpl";

    public static synchronized MTOPWrapper getInstance() {
        try {
            if (INSTANCE == null) {
                synchronized (MTOPWrapper.class) {
                    try {
                        if (INSTANCE == null) {
                            INSTANCE = new MTOPWrapper();
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return INSTANCE;
    }

    private MTOPWrapper() {
    }

    public <T extends RpcResponse<?>> T post(RpcRequest rpcRequest, Class<T> cls) {
        return (T) post(rpcRequest, cls, null);
    }

    public <T extends RpcResponse<?>> T post(RpcRequest rpcRequest, Class<T> cls, String str) {
        MtopResponse mtopResponseSyncRequest;
        try {
            mtopRequestCommitTrack(rpcRequest);
            MtopBuilder mtopBuilderRetryTime = MtopRpcServiceImpl.getMtopInstance().build(buildMtopRequest(rpcRequest), DataProviderFactory.getDataProvider().getTTID()).reqMethod(MethodEnum.POST).setBizId(94).setConnectionTimeoutMilliSecond(rpcRequest.connectionTimeoutMilliSecond).setSocketTimeoutMilliSecond(rpcRequest.socketTimeoutMilliSecond).retryTime(1);
            if (!TextUtils.isEmpty(str)) {
                mtopBuilderRetryTime.setReqUserId(str);
            }
            IntOrangeResult mtopTimeOutMilliSecond = DataProviderFactory.getOrangeConfig().getMtopTimeOutMilliSecond();
            if (mtopTimeOutMilliSecond.orangeExist) {
                mtopBuilderRetryTime.setConnectionTimeoutMilliSecond(mtopTimeOutMilliSecond.value).setSocketTimeoutMilliSecond(mtopTimeOutMilliSecond.value);
            }
            Map<String, String> additionalHeaders = DataProviderFactory.getDataProvider().getAdditionalHeaders();
            if (additionalHeaders == null) {
                additionalHeaders = new HashMap<>();
            }
            if (LoginSwitch.getSwitch("baxia_switch", "true")) {
                additionalHeaders.put("login_sdk_version", AppInfo.getInstance().getSdkVersion().replace("android_", ""));
            }
            mtopBuilderRetryTime.headers(additionalHeaders);
            String onlineDomain = rpcRequest.onlineDomain;
            if (onlineDomain == null) {
                onlineDomain = DataProviderFactory.getDataProvider().getOnlineDomain();
            }
            String preDomain = rpcRequest.preDomain;
            if (preDomain == null) {
                preDomain = DataProviderFactory.getDataProvider().getPreDomain();
            }
            String dailyDomain = rpcRequest.dailyDomain;
            if (dailyDomain == null) {
                dailyDomain = DataProviderFactory.getDataProvider().getDailyDomain();
            }
            mtopBuilderRetryTime.setCustomDomain(onlineDomain, preDomain, dailyDomain);
            long jCurrentTimeMillis = System.currentTimeMillis();
            mtopResponseSyncRequest = mtopBuilderRetryTime.syncRequest();
            try {
                interceptForTools(mtopBuilderRetryTime.getMtopContext());
                TLogAdapter.m1843d(TAG, "receive MtopResponse" + mtopResponseSyncRequest + ",time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                if (mtopResponseSyncRequest != null && mtopResponseSyncRequest.isApiSuccess()) {
                    mtopRequestSuccessTrack(rpcRequest, mtopResponseSyncRequest);
                } else {
                    mtopRequestFailTrack(rpcRequest, mtopResponseSyncRequest);
                }
            } catch (Exception e) {
                e = e;
                TLogAdapter.m1845e(TAG, "MtopResponse error", e);
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e = e2;
            mtopResponseSyncRequest = null;
        }
        if (mtopResponseSyncRequest == null || cls == null) {
            TLogAdapter.m1844e(TAG, "MtopResponse response=null");
            return null;
        }
        if (!mtopResponseSyncRequest.isApiSuccess()) {
            rpcFailRecord(mtopResponseSyncRequest);
        }
        return (T) processMtopResponse(mtopResponseSyncRequest, cls);
    }

    public <T extends RpcResponse<?>> T processMtopResponse(MtopResponse mtopResponse, Class<T> cls) {
        if (mtopResponse != null && mtopResponse.isApiSuccess()) {
            return (T) getBizData(mtopResponse, cls);
        }
        if (mtopResponse == null) {
            return null;
        }
        if (mtopResponse.isNetworkError()) {
            throw new RpcException(3004, ResourceUtil.getNetworkError(), mtopResponse.getRetCode());
        }
        if (mtopResponse.isApiLockedResult()) {
            throw new RpcException(400, ResourceUtil.getNetworkError(), mtopResponse.getRetCode());
        }
        if (mtopResponse.is41XResult()) {
            throw new RpcException(401, ResourceUtil.getNetworkError(), mtopResponse.getRetCode());
        }
        if (mtopResponse.isExpiredRequest()) {
            throw new RpcException(402, ResourceUtil.getNetworkError(), mtopResponse.getRetCode());
        }
        if (mtopResponse.isIllegelSign()) {
            throw new RpcException(403, ResourceUtil.getNetworkError(), mtopResponse.getRetCode());
        }
        if (mtopResponse.isSystemError()) {
            if (TextUtils.equals(mtopResponse.getRetMsg(), ErrorConstant.MappingMsg.SERVICE_MAPPING_MSG)) {
                throw new RpcException(406, mtopResponse.getRetMsg(), mtopResponse.getRetCode());
            }
            throw new RpcException(406, ResourceUtil.getNetworkError(), mtopResponse.getRetCode());
        }
        if (mtopResponse.isMtopSdkError()) {
            throw new RpcException(406, ResourceUtil.getNetworkError(), mtopResponse.getRetCode());
        }
        if (mtopResponse.isSessionInvalid()) {
            throw new RpcException(407, ResourceUtil.getNetworkError(), mtopResponse.getRetCode());
        }
        return (T) getBizData(mtopResponse, cls);
    }

    private <T extends RpcResponse<?>> T getBizData(MtopResponse mtopResponse, Class<T> cls) {
        try {
            JSONObject dataJsonObject = mtopResponse.getDataJsonObject();
            if (dataJsonObject != null) {
                return (T) JSON.parseObject(dataJsonObject.toString(), cls);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public <T extends RpcResponse<?>> void remoteBusiness(RpcRequest rpcRequest, Class<T> cls, String str, RpcRequestCallback rpcRequestCallback) {
        if (rpcRequest == null || rpcRequestCallback == null) {
            return;
        }
        remoteBusiness(rpcRequest, cls, str, rpcRequestCallback, null);
    }

    public <T extends RpcResponse<?>> void remoteBusiness(RpcRequest rpcRequest, Class<T> cls, RpcRequestCallbackWithCode rpcRequestCallbackWithCode) {
        if (rpcRequest == null || rpcRequestCallbackWithCode == null) {
            return;
        }
        remoteBusiness(rpcRequest, cls, null, null, rpcRequestCallbackWithCode);
    }

    private <T extends RpcResponse<?>> void remoteBusiness(final RpcRequest rpcRequest, final Class<T> cls, String str, final RpcRequestCallback rpcRequestCallback, final RpcRequestCallbackWithCode rpcRequestCallbackWithCode) {
        try {
            mtopRequestCommitTrack(rpcRequest);
            final MtopBusiness mtopBusinessBuild = MtopBusiness.build(MtopRpcServiceImpl.getMtopInstance(), buildMtopRequest(rpcRequest), DataProviderFactory.getDataProvider().getTTID());
            Map<String, String> additionalHeaders = DataProviderFactory.getDataProvider().getAdditionalHeaders();
            if (additionalHeaders == null) {
                additionalHeaders = new HashMap<>();
            }
            if (LoginSwitch.getSwitch("baxia_switch", "true")) {
                additionalHeaders.put("login_sdk_version", AppInfo.getInstance().getSdkVersion().replace("android_", ""));
            }
            mtopBusinessBuild.headers(additionalHeaders);
            if (!TextUtils.isEmpty(str)) {
                mtopBusinessBuild.setReqUserId(str);
            }
            mtopBusinessBuild.reqMethod(MethodEnum.POST);
            String onlineDomain = rpcRequest.onlineDomain;
            if (onlineDomain == null) {
                onlineDomain = DataProviderFactory.getDataProvider().getOnlineDomain();
            }
            String preDomain = rpcRequest.preDomain;
            if (preDomain == null) {
                preDomain = DataProviderFactory.getDataProvider().getPreDomain();
            }
            String dailyDomain = rpcRequest.dailyDomain;
            if (dailyDomain == null) {
                dailyDomain = DataProviderFactory.getDataProvider().getDailyDomain();
            }
            mtopBusinessBuild.setCustomDomain(onlineDomain, preDomain, dailyDomain);
            IntOrangeResult mtopTimeOutMilliSecond = DataProviderFactory.getOrangeConfig().getMtopTimeOutMilliSecond();
            if (mtopTimeOutMilliSecond.orangeExist) {
                mtopBusinessBuild.setConnectionTimeoutMilliSecond(mtopTimeOutMilliSecond.value);
                mtopBusinessBuild.setSocketTimeoutMilliSecond(mtopTimeOutMilliSecond.value);
            } else {
                mtopBusinessBuild.setConnectionTimeoutMilliSecond(rpcRequest.connectionTimeoutMilliSecond);
                mtopBusinessBuild.setSocketTimeoutMilliSecond(rpcRequest.socketTimeoutMilliSecond);
            }
            mtopBusinessBuild.showLoginUI(rpcRequest.SHOW_LOGIN_UI);
            mtopBusinessBuild.addListener((MtopListener) new IRemoteBaseListener() { // from class: com.ali.user.mobile.rpc.impl.MTOPWrapper.1
                @Override // com.taobao.tao.remotebusiness.IRemoteListener
                public void onSuccess(int i, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
                    MTOPWrapper.this.interceptForTools(mtopBusinessBuild.getMtopContext());
                    TLogAdapter.m1847i(MTOPWrapper.TAG, "onSuccess() called with: requestType = [" + i + "], response = [" + mtopResponse + "], pojo = [" + baseOutDo + "], requestContext = [" + obj + "]");
                    RpcResponse rpcResponseProcessMtopResponse = MTOPWrapper.this.processMtopResponse(mtopResponse, cls);
                    FilterManager.getInstance().afterRpc(rpcRequest.getAfterFilters(), rpcResponseProcessMtopResponse);
                    RpcRequestCallback rpcRequestCallback2 = rpcRequestCallback;
                    if (rpcRequestCallback2 != null) {
                        rpcRequestCallback2.onSuccess(rpcResponseProcessMtopResponse);
                    } else {
                        RpcRequestCallbackWithCode rpcRequestCallbackWithCode2 = rpcRequestCallbackWithCode;
                        if (rpcRequestCallbackWithCode2 != null) {
                            rpcRequestCallbackWithCode2.onSuccess(rpcResponseProcessMtopResponse);
                        }
                    }
                    MTOPWrapper.this.mtopRequestSuccessTrack(rpcRequest, mtopResponse);
                }

                @Override // com.taobao.tao.remotebusiness.IRemoteListener
                public void onError(int i, MtopResponse mtopResponse, Object obj) {
                    String retCode;
                    MTOPWrapper.this.interceptForTools(mtopBusinessBuild.getMtopContext());
                    TLogAdapter.m1844e(MTOPWrapper.TAG, "onError() called with: requestType = [" + i + "], response = [" + mtopResponse + "], requestContext = [" + obj + "]");
                    if (mtopResponse == null) {
                        retCode = BiddingConst.ADN_ID.OTHER;
                    } else {
                        retCode = mtopResponse.getRetCode();
                    }
                    try {
                        RpcResponse rpcResponseProcessMtopResponse = MTOPWrapper.this.processMtopResponse(mtopResponse, cls);
                        if (rpcResponseProcessMtopResponse == null && mtopResponse != null) {
                            rpcResponseProcessMtopResponse = new RpcResponse();
                            rpcResponseProcessMtopResponse.code = 3004;
                            rpcResponseProcessMtopResponse.message = ResourceUtil.getStringById("aliuser_network_error");
                            rpcResponseProcessMtopResponse.msgCode = mtopResponse.getRetCode();
                            rpcResponseProcessMtopResponse.msgInfo = mtopResponse.getRetMsg();
                        }
                        FilterManager.getInstance().afterRpc(rpcRequest.getAfterFilters(), rpcResponseProcessMtopResponse);
                        RpcRequestCallback rpcRequestCallback2 = rpcRequestCallback;
                        if (rpcRequestCallback2 != null) {
                            rpcRequestCallback2.onError(rpcResponseProcessMtopResponse);
                        } else {
                            RpcRequestCallbackWithCode rpcRequestCallbackWithCode2 = rpcRequestCallbackWithCode;
                            if (rpcRequestCallbackWithCode2 != null) {
                                rpcRequestCallbackWithCode2.onError(retCode, rpcResponseProcessMtopResponse);
                            }
                        }
                        MTOPWrapper.this.rpcFailRecord(mtopResponse);
                        MTOPWrapper.this.mtopRequestFailTrack(rpcRequest, mtopResponse);
                    } catch (RpcException e) {
                        RpcResponse rpcResponse = new RpcResponse();
                        rpcResponse.code = e.getCode();
                        rpcResponse.msgCode = e.getExtCode();
                        if (TextUtils.equals(e.getMsg(), ErrorConstant.MappingMsg.SERVICE_MAPPING_MSG)) {
                            rpcResponse.message = e.getMsg();
                        } else {
                            rpcResponse.message = ResourceUtil.getNetworkError();
                        }
                        FilterManager.getInstance().afterRpc(rpcRequest.getAfterFilters(), rpcResponse);
                        RpcRequestCallback rpcRequestCallback3 = rpcRequestCallback;
                        if (rpcRequestCallback3 != null) {
                            rpcRequestCallback3.onError(rpcResponse);
                        } else {
                            RpcRequestCallbackWithCode rpcRequestCallbackWithCode3 = rpcRequestCallbackWithCode;
                            if (rpcRequestCallbackWithCode3 != null) {
                                rpcRequestCallbackWithCode3.onSystemError(retCode, rpcResponse);
                            }
                        }
                        MTOPWrapper.this.mtopRequestFailTrack(rpcRequest, mtopResponse);
                    }
                }

                @Override // com.taobao.tao.remotebusiness.IRemoteBaseListener
                public void onSystemError(int i, MtopResponse mtopResponse, Object obj) {
                    String retCode;
                    MTOPWrapper.this.interceptForTools(mtopBusinessBuild.getMtopContext());
                    TLogAdapter.m1844e(MTOPWrapper.TAG, "onSystemError() called with: requestType = [" + i + "], response = [" + mtopResponse + "], requestContext = [" + obj + "]");
                    if (mtopResponse == null) {
                        retCode = BiddingConst.ADN_ID.OTHER;
                    } else {
                        retCode = mtopResponse.getRetCode();
                    }
                    try {
                        RpcResponse rpcResponseProcessMtopResponse = MTOPWrapper.this.processMtopResponse(mtopResponse, cls);
                        if (rpcResponseProcessMtopResponse == null && mtopResponse != null) {
                            rpcResponseProcessMtopResponse = new RpcResponse();
                            rpcResponseProcessMtopResponse.code = 3004;
                            rpcResponseProcessMtopResponse.message = ResourceUtil.getStringById("aliuser_network_error");
                            rpcResponseProcessMtopResponse.msgCode = mtopResponse.getRetCode();
                            rpcResponseProcessMtopResponse.msgInfo = mtopResponse.getRetMsg();
                        }
                        FilterManager.getInstance().afterRpc(rpcRequest.getAfterFilters(), rpcResponseProcessMtopResponse);
                        RpcRequestCallback rpcRequestCallback2 = rpcRequestCallback;
                        if (rpcRequestCallback2 != null) {
                            rpcRequestCallback2.onError(rpcResponseProcessMtopResponse);
                        } else {
                            RpcRequestCallbackWithCode rpcRequestCallbackWithCode2 = rpcRequestCallbackWithCode;
                            if (rpcRequestCallbackWithCode2 != null) {
                                rpcRequestCallbackWithCode2.onSystemError(retCode, rpcResponseProcessMtopResponse);
                            }
                        }
                        MTOPWrapper.this.rpcFailRecord(mtopResponse);
                        MTOPWrapper.this.mtopRequestFailTrack(rpcRequest, mtopResponse);
                    } catch (RpcException e) {
                        RpcResponse rpcResponse = new RpcResponse();
                        rpcResponse.code = e.getCode();
                        rpcResponse.msgCode = e.getExtCode();
                        if (TextUtils.equals(e.getMsg(), ErrorConstant.MappingMsg.SERVICE_MAPPING_MSG)) {
                            rpcResponse.message = e.getMsg();
                        } else {
                            rpcResponse.message = ResourceUtil.getNetworkError();
                        }
                        FilterManager.getInstance().afterRpc(rpcRequest.getAfterFilters(), rpcResponse);
                        RpcRequestCallback rpcRequestCallback3 = rpcRequestCallback;
                        if (rpcRequestCallback3 != null) {
                            rpcRequestCallback3.onError(rpcResponse);
                        } else {
                            RpcRequestCallbackWithCode rpcRequestCallbackWithCode3 = rpcRequestCallbackWithCode;
                            if (rpcRequestCallbackWithCode3 != null) {
                                rpcRequestCallbackWithCode3.onSystemError(retCode, rpcResponse);
                            }
                        }
                        MTOPWrapper.this.mtopRequestFailTrack(rpcRequest, mtopResponse);
                    }
                }
            });
            mtopBusinessBuild.startRequest();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private MtopRequest buildMtopRequest(RpcRequest rpcRequest) {
        if (rpcRequest == null) {
            return null;
        }
        try {
            MtopRequest mtopRequest = new MtopRequest();
            mtopRequest.setApiName(rpcRequest.API_NAME);
            mtopRequest.setVersion(rpcRequest.VERSION);
            mtopRequest.setNeedEcode(rpcRequest.NEED_ECODE);
            mtopRequest.setNeedSession(rpcRequest.NEED_SESSION);
            JSONObject jSONObject = new JSONObject();
            for (int i = 0; i < rpcRequest.paramNames.size(); i++) {
                if (rpcRequest.paramNames.get(i) != null && rpcRequest.paramValues.get(i) != null) {
                    jSONObject.put(rpcRequest.paramNames.get(i), rpcRequest.paramValues.get(i).toString());
                }
            }
            mtopRequest.setData(jSONObject.toString());
            return mtopRequest;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rpcFailRecord(MtopResponse mtopResponse) {
        try {
            Properties properties = new Properties();
            properties.setProperty("api", mtopResponse.getApi() + "");
            properties.setProperty("errorCode", mtopResponse.getRetCode() + "");
            properties.setProperty(MediationConstant.KEY_ERROR_MSG, mtopResponse.getRetMsg() + "");
            try {
                properties.setProperty("traceid", mtopResponse.getHeaderFields().get("x-eagleeye-id").get(0) + "");
            } catch (Exception unused) {
            }
            UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "rpcResult", properties);
        } catch (Throwable unused2) {
        }
    }

    private void mtopRequestCommitTrack(RpcRequest rpcRequest) {
        Properties properties = new Properties();
        properties.setProperty("monitor", "T");
        UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "mtopRpc_commit", "", rpcRequest.API_NAME, properties);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mtopRequestSuccessTrack(RpcRequest rpcRequest, MtopResponse mtopResponse) {
        Properties properties = new Properties();
        properties.setProperty("monitor", "T");
        UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "mtopRpc_success", mtopResponse == null ? "-100" : mtopResponse.getRetCode(), rpcRequest.API_NAME, properties);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mtopRequestFailTrack(RpcRequest rpcRequest, MtopResponse mtopResponse) {
        Properties properties = new Properties();
        properties.setProperty("monitor", "T");
        if (mtopResponse == null || TextUtils.isEmpty(mtopResponse.getRetCode()) || mtopResponse.getRetCode().startsWith("FAIL_SYS") || mtopResponse.getRetCode().startsWith("ANDROID_SYS")) {
            UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "mtopRpc_failure", mtopResponse == null ? "-100" : mtopResponse.getRetCode(), rpcRequest.API_NAME, properties);
        } else {
            UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "mtopRpc_success", mtopResponse.getRetCode(), rpcRequest.API_NAME, properties);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void interceptForTools(MtopContext mtopContext) {
        try {
            DataCallback dataCallback = LoginContext.sMtopContextCallback;
            if (dataCallback != null) {
                dataCallback.result(mtopContext);
            }
        } catch (Throwable unused) {
        }
    }
}
