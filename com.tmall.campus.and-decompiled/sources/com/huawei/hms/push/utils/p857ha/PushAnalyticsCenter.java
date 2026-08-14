package com.huawei.hms.push.utils.p857ha;

/* JADX INFO: loaded from: classes5.dex */
public class PushAnalyticsCenter {

    /* JADX INFO: renamed from: a */
    public PushBaseAnalytics f53610a;

    /* JADX INFO: renamed from: com.huawei.hms.push.utils.ha.PushAnalyticsCenter$a */
    public static class C12722a {

        /* JADX INFO: renamed from: a */
        public static PushAnalyticsCenter f53611a = new PushAnalyticsCenter();
    }

    public static PushAnalyticsCenter getInstance() {
        return C12722a.f53611a;
    }

    public PushBaseAnalytics getPushAnalytics() {
        return this.f53610a;
    }

    public void register(PushBaseAnalytics pushBaseAnalytics) {
        this.f53610a = pushBaseAnalytics;
    }
}
