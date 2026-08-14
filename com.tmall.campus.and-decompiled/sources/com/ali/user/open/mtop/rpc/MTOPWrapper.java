package com.ali.user.open.mtop.rpc;

import android.text.TextUtils;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.config.ConfigManager;
import com.ali.user.open.core.context.KernelContext;
import com.ali.user.open.core.exception.RpcException;
import com.ali.user.open.core.model.RpcRequest;
import com.ali.user.open.core.model.RpcRequestCallbackWithCode;
import com.ali.user.open.core.model.RpcResponse;
import com.ali.user.open.core.trace.SDKLogger;
import com.ali.user.open.core.util.JSONUtils;
import com.ali.user.open.ucc.util.UccConstants;
import com.taobao.tao.remotebusiness.IRemoteBaseListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.mtop.common.MtopListener;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopUnitStrategy;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes2.dex */
public class MTOPWrapper {
    private static MTOPWrapper INSTANCE = null;
    private static final String TAG = "login.MTOPWrapperImpl";

    public static synchronized MTOPWrapper getInstance() {
        try {
            if (INSTANCE == null) {
                INSTANCE = new MTOPWrapper();
            }
        } catch (Throwable th) {
            throw th;
        }
        return INSTANCE;
    }

    private MtopRequest buildMtopRequest(RpcRequest rpcRequest) throws JSONException {
        MtopRequest mtopRequest = new MtopRequest();
        mtopRequest.setApiName(rpcRequest.target);
        mtopRequest.setVersion(rpcRequest.version);
        mtopRequest.setNeedEcode(rpcRequest.NEED_ECODE);
        mtopRequest.setNeedSession(rpcRequest.NEED_SESSION);
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < rpcRequest.paramNames.size(); i++) {
            if (rpcRequest.paramNames.get(i) != null) {
                jSONObject.put(rpcRequest.paramNames.get(i), rpcRequest.paramValues.get(i).toString());
            }
        }
        mtopRequest.setData(jSONObject.toString());
        return mtopRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <V> RpcResponse<V> processMtopResponse(MtopResponse mtopResponse, Class<V> cls) {
        if (mtopResponse != null && mtopResponse.isApiSuccess()) {
            return getBizRpcResponse(mtopResponse, cls);
        }
        if (mtopResponse == null) {
            return null;
        }
        if (mtopResponse.isNetworkError()) {
            throw new RpcException((Integer) 7, mtopResponse.getRetMsg());
        }
        if (mtopResponse.isApiLockedResult()) {
            throw new RpcException((Integer) 400, mtopResponse.getRetMsg());
        }
        if (mtopResponse.is41XResult()) {
            throw new RpcException((Integer) 401, mtopResponse.getRetMsg());
        }
        if (mtopResponse.isExpiredRequest()) {
            throw new RpcException((Integer) 402, mtopResponse.getRetMsg());
        }
        if (mtopResponse.isIllegelSign()) {
            throw new RpcException((Integer) 403, mtopResponse.getRetMsg());
        }
        if (mtopResponse.isSystemError()) {
            throw new RpcException((Integer) 406, mtopResponse.getRetMsg());
        }
        if (mtopResponse.isSessionInvalid()) {
            throw new RpcException((Integer) 407, mtopResponse.getRetMsg());
        }
        if (mtopResponse.isMtopServerError()) {
            throw new RpcException((Integer) 406, mtopResponse.getRetMsg());
        }
        if (mtopResponse.isMtopSdkError()) {
            throw new RpcException((Integer) 406, mtopResponse.getRetMsg());
        }
        return getBizRpcResponse(mtopResponse, cls);
    }

    private <V> RpcResponse<V> getBizRpcResponse(MtopResponse mtopResponse, Class<V> cls) {
        try {
            return getRpcResponse(mtopResponse, cls);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [T, java.lang.Object] */
    private <V> RpcResponse<V> getRpcResponse(MtopResponse mtopResponse, Class<V> cls) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        RpcResponse<V> rpcResponse = new RpcResponse<>();
        byte[] bytedata = mtopResponse.getBytedata();
        if (bytedata != null && (jSONObjectOptJSONObject = new JSONObject(new String(bytedata)).optJSONObject("data")) != null) {
            rpcResponse.code = jSONObjectOptJSONObject.optInt("code");
            rpcResponse.codeGroup = jSONObjectOptJSONObject.optString(UccConstants.PARAM_ACTION_CODEG_ROUP);
            rpcResponse.message = jSONObjectOptJSONObject.optString("message");
            rpcResponse.actionType = jSONObjectOptJSONObject.optString("actionType");
            rpcResponse.success = jSONObjectOptJSONObject.optBoolean("success");
            if (!TextUtils.isEmpty(jSONObjectOptJSONObject.optString("returnValue"))) {
                rpcResponse.returnValue = JSONUtils.parseStringValue(jSONObjectOptJSONObject.optString("returnValue"), cls);
            }
        }
        return rpcResponse;
    }

    public <T> void remoteBusiness(RpcRequest rpcRequest, final Class<T> cls, final RpcRequestCallbackWithCode rpcRequestCallbackWithCode) {
        if (rpcRequest == null || rpcRequestCallbackWithCode == null) {
            return;
        }
        try {
            SDKLogger.m1852e(TAG, "start request=" + rpcRequest.target);
            final MtopBusiness mtopBusinessBuild = MtopBusiness.build(Mtop.instance(TextUtils.isEmpty(rpcRequest.mtopInstanceName) ? Mtop.InterfaceC25476Id.INNER : rpcRequest.mtopInstanceName, KernelContext.applicationContext, ""), buildMtopRequest(rpcRequest), AliMemberSDK.ttid);
            boolean z = rpcRequest.NEED_ECODE;
            String str = MtopUnitStrategy.CENTER_DAILY_DOMAIN;
            String str2 = MtopUnitStrategy.CENTER_PRE_DOMAIN;
            String str3 = MtopUnitStrategy.CENTER_ONLINE_DOMAIN;
            if (z) {
                if (!TextUtils.isEmpty(ConfigManager.getInstance().sessionOnlineDomain)) {
                    str3 = ConfigManager.getInstance().sessionOnlineDomain;
                }
                if (!TextUtils.isEmpty(ConfigManager.getInstance().sessionPreDomain)) {
                    str2 = ConfigManager.getInstance().sessionPreDomain;
                }
                if (!TextUtils.isEmpty(ConfigManager.getInstance().sessionDailyDomain)) {
                    str = ConfigManager.getInstance().sessionPreDomain;
                }
                mtopBusinessBuild.setCustomDomain(str3, str2, str);
            } else {
                if (!TextUtils.isEmpty(ConfigManager.getInstance().onlineDomain)) {
                    str3 = ConfigManager.getInstance().onlineDomain;
                }
                if (!TextUtils.isEmpty(ConfigManager.getInstance().preDomain)) {
                    str2 = ConfigManager.getInstance().preDomain;
                }
                if (!TextUtils.isEmpty(ConfigManager.getInstance().dailyDomain)) {
                    str = ConfigManager.getInstance().dailyDomain;
                }
                mtopBusinessBuild.setCustomDomain(str3, str2, str);
            }
            mtopBusinessBuild.reqMethod(MethodEnum.POST);
            mtopBusinessBuild.showLoginUI(rpcRequest.SHOW_LOGIN_UI);
            mtopBusinessBuild.addListener((MtopListener) new IRemoteBaseListener() { // from class: com.ali.user.open.mtop.rpc.MTOPWrapper.1
                @Override // com.taobao.tao.remotebusiness.IRemoteListener
                public void onSuccess(int i, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
                    SDKLogger.m1852e(MTOPWrapper.TAG, "response=" + mtopResponse.getDataJsonObject().toString());
                    try {
                        SDKLogger.m1852e(MTOPWrapper.TAG, "traceid=" + mtopResponse.getHeaderFields().get("x-eagleeye-id").get(0));
                        MTOPWrapper.this.interceptForTools(mtopBusinessBuild.getMtopContext());
                    } catch (Throwable unused) {
                    }
                    rpcRequestCallbackWithCode.onSuccess(MTOPWrapper.this.processMtopResponse(mtopResponse, cls));
                }

                @Override // com.taobao.tao.remotebusiness.IRemoteListener
                public void onError(int i, MtopResponse mtopResponse, Object obj) {
                    String retCode;
                    try {
                        SDKLogger.m1852e(MTOPWrapper.TAG, "retCode=" + mtopResponse.getRetCode() + ":retMsg=" + mtopResponse.getRetMsg());
                        StringBuilder sb = new StringBuilder();
                        sb.append("traceid=");
                        sb.append(mtopResponse.getHeaderFields().get("x-eagleeye-id").get(0));
                        SDKLogger.m1852e(MTOPWrapper.TAG, sb.toString());
                        MTOPWrapper.this.interceptForTools(mtopBusinessBuild.getMtopContext());
                    } catch (Throwable unused) {
                    }
                    if (mtopResponse == null) {
                        retCode = BiddingConst.ADN_ID.OTHER;
                    } else {
                        retCode = mtopResponse.getRetCode();
                    }
                    try {
                        rpcRequestCallbackWithCode.onError(retCode, MTOPWrapper.this.processMtopResponse(mtopResponse, cls));
                    } catch (RpcException e) {
                        RpcResponse rpcResponse = new RpcResponse();
                        rpcResponse.code = e.getCode();
                        rpcResponse.message = "亲，您的手机网络不太顺畅哦~";
                        rpcRequestCallbackWithCode.onError(retCode, rpcResponse);
                    }
                }

                @Override // com.taobao.tao.remotebusiness.IRemoteBaseListener
                public void onSystemError(int i, MtopResponse mtopResponse, Object obj) {
                    String retCode;
                    try {
                        SDKLogger.m1852e(MTOPWrapper.TAG, "retCode=" + mtopResponse.getRetCode() + ":retMsg=" + mtopResponse.getRetMsg());
                        StringBuilder sb = new StringBuilder();
                        sb.append("traceid=");
                        sb.append(mtopResponse.getHeaderFields().get("x-eagleeye-id").get(0));
                        SDKLogger.m1852e(MTOPWrapper.TAG, sb.toString());
                        MTOPWrapper.this.interceptForTools(mtopBusinessBuild.getMtopContext());
                    } catch (Throwable unused) {
                    }
                    if (mtopResponse == null) {
                        retCode = BiddingConst.ADN_ID.OTHER;
                    } else {
                        retCode = mtopResponse.getRetCode();
                    }
                    try {
                        rpcRequestCallbackWithCode.onSystemError(retCode, MTOPWrapper.this.processMtopResponse(mtopResponse, cls));
                    } catch (RpcException e) {
                        RpcResponse rpcResponse = new RpcResponse();
                        rpcResponse.code = e.getCode();
                        rpcResponse.message = "亲，您的手机网络不太顺畅哦~";
                        rpcRequestCallbackWithCode.onSystemError(retCode, rpcResponse);
                    }
                }
            });
            mtopBusinessBuild.startRequest();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void interceptForTools(MtopContext mtopContext) {
        try {
            if (ConfigManager.getInstance().sMtopContextCallback != null) {
                ConfigManager.getInstance().sMtopContextCallback.onSuccess(mtopContext);
            }
        } catch (Throwable unused) {
        }
    }
}
