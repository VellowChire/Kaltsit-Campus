package com.taobao.aranger.core.handler.invoc;

import android.net.Uri;
import androidx.annotation.Keep;
import com.taobao.aranger.annotation.method.MethodName;
import com.taobao.aranger.annotation.method.oneway;
import com.taobao.aranger.core.entity.Call;
import com.taobao.aranger.core.entity.Reply;
import com.taobao.aranger.core.ipc.ChannelManager;
import com.taobao.aranger.core.ipc.channel.BaseRemoteChannel;
import com.taobao.aranger.core.wrapper.MethodWrapper;
import com.taobao.aranger.core.wrapper.ParameterWrapper;
import com.taobao.aranger.core.wrapper.ServiceWrapper;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.utils.ParameterTransformer;
import com.taobao.aranger.utils.TypeUtils;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class MethodInvocationHandler extends IPCInvocationHandler {
    public final BaseRemoteChannel mBaseRemoteChannel;
    public final Uri mRemoteProviderUri;
    public final ServiceWrapper mServiceWrapper;

    @Override // com.taobao.aranger.core.handler.invoc.IPCInvocationHandler, java.lang.reflect.InvocationHandler
    @Keep
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Method method, Object[] objArr) throws IPCException {
        return super.invoke(obj, method, objArr);
    }

    public MethodInvocationHandler(ServiceWrapper serviceWrapper, Uri uri) {
        this.mServiceWrapper = serviceWrapper;
        this.mRemoteProviderUri = uri;
        serviceWrapper.setType(3);
        this.mBaseRemoteChannel = ChannelManager.getRemoteChannel(uri);
    }

    @Override // com.taobao.aranger.core.handler.invoc.IPCInvocationHandler
    public Reply internalInvoke(Method method, Object[] objArr) throws IPCException {
        ParameterWrapper[] parameterWrapperArrWrapperParameters = ParameterTransformer.wrapperParameters(method, objArr);
        MethodName methodName = (MethodName) method.getAnnotation(MethodName.class);
        return this.mBaseRemoteChannel.sendCall(Call.obtain().setServiceWrapper(this.mServiceWrapper).setParameterWrappers(parameterWrapperArrWrapperParameters).setMethodWrapper(MethodWrapper.obtain().setMethodName(methodName == null ? method.getName() : methodName.value()).setReturnType(TypeUtils.getClassId(method.getReturnType()))).setRemoteProviderUri(this.mRemoteProviderUri).setVoid("void".equals(method.getReturnType().getName())).setOneWay(method.getAnnotation(oneway.class) != null));
    }
}
