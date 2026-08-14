package com.taobao.monitor.performance;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultApmAdapterFactory implements IApmAdapterFactory {
    @Override // com.taobao.monitor.performance.IApmAdapterFactory
    public IWXApmAdapter createApmAdapter() {
        return new DefaultWXApmAdapter();
    }
}
