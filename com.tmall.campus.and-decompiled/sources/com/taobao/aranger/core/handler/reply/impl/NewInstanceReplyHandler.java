package com.taobao.aranger.core.handler.reply.impl;

import com.taobao.aranger.constant.Constants;
import com.taobao.aranger.core.entity.Call;
import com.taobao.aranger.core.handler.reply.BaseReplyHandler;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.intf.IServiceProxy;
import com.taobao.aranger.logs.IPCLog;
import com.taobao.aranger.utils.ServiceCenter;
import com.taobao.aranger.utils.TypeCenter;
import com.taobao.aranger.utils.TypeUtils;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes6.dex */
public class NewInstanceReplyHandler extends BaseReplyHandler {
    public static final String TAG = "NewInstanceReplyHandler";
    public String mConstructorId;
    public Constructor<?> mDefaultConstructor;
    public Constructor<?> mServiceProxyConstructor;
    public final String timeStamp;

    public NewInstanceReplyHandler(Call call) throws IPCException {
        Class<?> classType;
        boolean z;
        super(call);
        this.timeStamp = call.getServiceWrapper().getTimeStamp();
        Class<?> classType2 = TypeCenter.getInstance().getClassType(call.getServiceWrapper());
        try {
            classType = TypeCenter.getInstance().getClassType(classType2.getName() + Constants.PROXY_SUFFIX);
            z = true;
        } catch (IPCException unused) {
            classType = null;
            z = false;
        }
        if (z) {
            this.mConstructorId = TypeUtils.getMethodId(classType2.getSimpleName(), call.getParameterWrappers());
            this.mServiceProxyConstructor = TypeUtils.getConstructor(classType, new Class[0]);
        } else {
            this.mDefaultConstructor = TypeUtils.getConstructor(classType2, TypeCenter.getInstance().getClassTypes(call.getParameterWrappers()));
        }
    }

    @Override // com.taobao.aranger.core.handler.reply.BaseReplyHandler
    public Object invoke(Object[] objArr) throws IPCException {
        Object objNewInstance;
        try {
            Constructor<?> constructor = this.mServiceProxyConstructor;
            if (constructor != null) {
                objNewInstance = constructor.newInstance(new Object[0]);
                ((IServiceProxy) objNewInstance).create(this.mConstructorId, objArr);
            } else if (objArr.length == 0) {
                objNewInstance = this.mDefaultConstructor.newInstance(new Object[0]);
            } else {
                objNewInstance = this.mDefaultConstructor.newInstance(objArr);
            }
            ServiceCenter.getInstance().putService(this.timeStamp, objNewInstance);
            return null;
        } catch (Exception e) {
            IPCLog.m78545e(TAG, "[NewInstanceReplyHandler][invoke]", e, "timeStamp", this.timeStamp);
            if (e instanceof IPCException) {
                throw ((IPCException) e);
            }
            throw new IPCException(21, e);
        }
    }
}
