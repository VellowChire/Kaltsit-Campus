package com.ali.user.open.mtop.rpc.impl;

import android.text.TextUtils;
import com.ali.user.open.core.config.ConfigManager;
import com.ali.user.open.core.context.KernelContext;
import com.ali.user.open.core.device.DeviceInfo;
import com.ali.user.open.core.model.RpcRequest;
import com.ali.user.open.core.model.RpcRequestCallbackWithCode;
import com.ali.user.open.core.service.RpcService;
import com.ali.user.open.core.trace.SDKLogger;
import com.ali.user.open.core.util.CommonUtils;
import com.ali.user.open.mtop.rpc.MTOPWrapper;
import mtopsdk.mtop.intf.Mtop;

/* JADX INFO: loaded from: classes2.dex */
public class MtopRpcServiceImpl implements RpcService {
    private static final String TAG = "RpcService";

    @Override // com.ali.user.open.core.service.RpcService
    public <T> void remoteBusiness(RpcRequest rpcRequest, Class<T> cls, RpcRequestCallbackWithCode rpcRequestCallbackWithCode) {
        MTOPWrapper.getInstance().remoteBusiness(rpcRequest, cls, rpcRequestCallbackWithCode);
    }

    @Override // com.ali.user.open.core.service.RpcService
    public void registerSessionInfo(String str, String str2, String str3) {
        try {
            if (!TextUtils.isEmpty(str)) {
                CommonUtils.sendUT("ucc_register_session_info_" + str);
                SDKLogger.m1852e(TAG, "ucc_register_session_info_" + str);
                Mtop.instance(str, KernelContext.applicationContext, "", 0).registerSessionInfo(str2, str3);
            } else if (ConfigManager.getInstance().isRegisterSidToMtopDefault()) {
                CommonUtils.sendUT("ucc_register_session_info");
                SDKLogger.m1852e(TAG, "ucc_register_session_info");
                Mtop.instance(KernelContext.applicationContext).registerSessionInfo(str2, str3);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ali.user.open.core.service.RpcService
    public String getDeviceId() {
        return DeviceInfo.deviceId;
    }

    @Override // com.ali.user.open.core.service.RpcService
    public void logout(String str) {
        try {
            Mtop.instance(str, KernelContext.applicationContext, "").logout();
        } catch (Throwable unused) {
        }
    }
}
