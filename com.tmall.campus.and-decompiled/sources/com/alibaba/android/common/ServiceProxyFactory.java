package com.alibaba.android.common;

import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class ServiceProxyFactory {
    public static HashMap<String, ServiceProxy> proxyMap = new HashMap<>();

    public static synchronized void registerProxy(ServiceProxy serviceProxy) {
        proxyMap.put("common_base_proxy", serviceProxy);
    }

    public static ServiceProxy getProxy() {
        return proxyMap.get("common_base_proxy");
    }

    public static ServiceProxy getProxy(String str) {
        ServiceProxy serviceProxy = proxyMap.get(str);
        return serviceProxy != null ? serviceProxy : getProxy();
    }
}
