package com.taobao.aranger.core.handler.reply.impl;

import com.taobao.aranger.core.entity.Call;
import com.taobao.aranger.core.handler.reply.BaseReplyHandler;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.intf.IServiceProxy;
import com.taobao.aranger.logs.IPCLog;
import com.taobao.aranger.utils.ServiceCenter;
import com.taobao.aranger.utils.TypeCenter;
import com.taobao.aranger.utils.TypeUtils;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class MethodInvokeReplyHandler extends BaseReplyHandler {
    public static final String TAG = "MethodInvokeReplyHandler";
    public Method invokeMethod;
    public String mMethodId;
    public final Object mService;
    public final String timeStamp;

    public MethodInvokeReplyHandler(Call call) throws IPCException {
        super(call);
        String timeStamp = call.getServiceWrapper().getTimeStamp();
        this.timeStamp = timeStamp;
        Object service = ServiceCenter.getInstance().getService(timeStamp);
        this.mService = service;
        if (service != null && (service instanceof IServiceProxy)) {
            this.mMethodId = TypeUtils.getMethodId(call.getMethodWrapper().getName(), call.getParameterWrappers());
        } else {
            this.invokeMethod = TypeCenter.getInstance().getMethod(TypeCenter.getInstance().getClassType(call.getServiceWrapper()), call.getMethodWrapper(), call.getParameterWrappers());
        }
    }

    @Override // com.taobao.aranger.core.handler.reply.BaseReplyHandler
    public Object invoke(Object[] objArr) throws IPCException {
        Object obj = this.mService;
        if (obj == null) {
            IPCLog.m78546e(TAG, "[MethodInvokeReplyHandler][invoke] proxy is null", "timeStamp", this.timeStamp);
            throw new IPCException(20, "can't find ipc object proxy");
        }
        try {
            return obj instanceof IServiceProxy ? ((IServiceProxy) obj).invoke(this.mMethodId, objArr) : this.invokeMethod.invoke(obj, objArr);
        } catch (Exception e) {
            IPCLog.m78546e(TAG, "[MethodInvokeReplyHandler][invoke]", "timeStamp", this.timeStamp);
            if (e instanceof IPCException) {
                throw ((IPCException) e);
            }
            throw new IPCException(3, e);
        }
    }
}
