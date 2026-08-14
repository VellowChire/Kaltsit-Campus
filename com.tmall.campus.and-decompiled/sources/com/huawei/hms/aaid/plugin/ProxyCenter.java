package com.huawei.hms.aaid.plugin;

/* JADX INFO: loaded from: classes4.dex */
public class ProxyCenter {
    public PushProxy proxy;

    /* JADX INFO: renamed from: com.huawei.hms.aaid.plugin.ProxyCenter$a */
    public static class C12476a {

        /* JADX INFO: renamed from: a */
        public static ProxyCenter f52912a = new ProxyCenter();
    }

    public static ProxyCenter getInstance() {
        return C12476a.f52912a;
    }

    public static PushProxy getProxy() {
        return getInstance().proxy;
    }

    public static void register(PushProxy pushProxy) {
        getInstance().proxy = pushProxy;
    }
}
