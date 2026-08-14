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
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class GetInstanceReplyHandler extends BaseReplyHandler {
    public static final String TAG = "GetInstanceReplyHandler";
    public static final ConcurrentHashMap<String, Object> sProxyMap = new ConcurrentHashMap<>();
    public Method mGetInstanceMethod;
    public Object mService;
    public final Class<?> mServiceClass;
    public Constructor<?> mServiceProxyConstructor;
    public String mSingleId;
    public final String timeStamp;

    public GetInstanceReplyHandler(Call call) throws IPCException {
        Class<?> classType;
        boolean z;
        super(call);
        this.timeStamp = call.getServiceWrapper().getTimeStamp();
        Class<?> classType2 = TypeCenter.getInstance().getClassType(call.getServiceWrapper());
        this.mServiceClass = classType2;
        Object obj = sProxyMap.get(classType2.getName());
        this.mService = obj;
        if (obj == null) {
            try {
                classType = TypeCenter.getInstance().getClassType(classType2.getName() + Constants.PROXY_SUFFIX);
                z = true;
            } catch (IPCException unused) {
                classType = null;
                z = false;
            }
            if (z) {
                this.mSingleId = TypeUtils.getMethodId(call.getMethodWrapper().getName(), call.getParameterWrappers());
                this.mServiceProxyConstructor = TypeUtils.getConstructor(classType, new Class[0]);
                return;
            }
            Method methodForGettingInstance = TypeUtils.getMethodForGettingInstance(this.mServiceClass, call.getMethodWrapper().getName(), TypeCenter.getInstance().getClassTypes(call.getParameterWrappers()));
            this.mGetInstanceMethod = methodForGettingInstance;
            if (Modifier.isStatic(methodForGettingInstance.getModifiers())) {
                return;
            }
            throw new IPCException(37, "Method " + this.mGetInstanceMethod.getName() + " of class " + this.mServiceClass.getName() + " is not static. Only the static method can be invoked to get an instance.");
        }
    }

    @Override // com.taobao.aranger.core.handler.reply.BaseReplyHandler
    public Object invoke(Object[] objArr) throws IPCException {
        try {
            if (this.mService == null) {
                Constructor<?> constructor = this.mServiceProxyConstructor;
                if (constructor != null) {
                    Object objNewInstance = constructor.newInstance(new Object[0]);
                    this.mService = objNewInstance;
                    ((IServiceProxy) objNewInstance).create(this.mSingleId, objArr);
                } else {
                    this.mService = this.mGetInstanceMethod.invoke(null, objArr);
                }
                sProxyMap.putIfAbsent(this.mServiceClass.getName(), this.mService);
            }
            ServiceCenter.getInstance().putService(this.timeStamp, this.mService);
            return null;
        } catch (Exception e) {
            IPCLog.m78545e(TAG, "[GetInstanceReplyHandler][invoke]", e, "timeStamp", this.timeStamp);
            if (e instanceof IPCException) {
                throw ((IPCException) e);
            }
            throw new IPCException(22, e);
        }
    }
}
