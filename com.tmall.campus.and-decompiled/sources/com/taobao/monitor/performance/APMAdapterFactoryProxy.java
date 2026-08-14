package com.taobao.monitor.performance;

/* JADX INFO: loaded from: classes6.dex */
public class APMAdapterFactoryProxy implements IApmAdapterFactory {
    public static final APMAdapterFactoryProxy INSTANCE = new APMAdapterFactoryProxy();
    public IApmAdapterFactory remoteFactory = new DefaultApmAdapterFactory();

    @Override // com.taobao.monitor.performance.IApmAdapterFactory
    public IWXApmAdapter createApmAdapter() {
        return this.remoteFactory.createApmAdapter();
    }

    public void setFactory(IApmAdapterFactory iApmAdapterFactory) {
        this.remoteFactory = iApmAdapterFactory;
    }

    public static APMAdapterFactoryProxy instance() {
        return INSTANCE;
    }
}
