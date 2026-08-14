package com.taobao.tao.remotebusiness.listener;

import com.taobao.tao.remotebusiness.MtopBusiness;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import mtopsdk.mtop.common.MtopListener;

/* JADX INFO: loaded from: classes6.dex */
public class DynamicProxyHandler implements InvocationHandler {
    public MtopCacheListenerImpl cacheListener;
    public MtopFinishListenerImpl finishListener;
    public MtopListener listener;
    public MtopBusiness mtopBusiness;
    public MtopProgressListenerImpl progressListener;
    public MtopStreamListenerImpl streamListener;

    public DynamicProxyHandler(MtopBusiness mtopBusiness, MtopListener mtopListener) {
        this.finishListener = new MtopFinishListenerImpl(mtopBusiness, mtopListener);
        this.mtopBusiness = mtopBusiness;
        this.listener = mtopListener;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        String name = method.getName();
        name.hashCode();
        switch (name) {
            case "onDataReceived":
            case "onHeader":
                if (this.progressListener == null) {
                    this.progressListener = new MtopProgressListenerImpl(this.mtopBusiness, this.listener);
                }
                return method.invoke(this.progressListener, objArr);
            case "onReceiveData":
            case "onFinish":
                if (this.streamListener == null) {
                    this.streamListener = new MtopStreamListenerImpl(this.mtopBusiness, this.listener);
                }
                return method.invoke(this.streamListener, objArr);
            case "onCached":
                if (this.cacheListener == null) {
                    this.cacheListener = new MtopCacheListenerImpl(this.mtopBusiness, this.listener);
                }
                return method.invoke(this.cacheListener, objArr);
            case "onFinished":
                return method.invoke(this.finishListener, objArr);
            default:
                return null;
        }
    }
}
