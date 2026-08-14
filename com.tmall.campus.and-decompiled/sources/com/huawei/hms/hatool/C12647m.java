package com.huawei.hms.hatool;

/* JADX INFO: renamed from: com.huawei.hms.hatool.m */
/* JADX INFO: loaded from: classes5.dex */
public class C12647m {

    /* JADX INFO: renamed from: a */
    public C12641k f53378a;

    /* JADX INFO: renamed from: b */
    public C12641k f53379b;

    /* JADX INFO: renamed from: c */
    public C12641k f53380c;

    /* JADX INFO: renamed from: d */
    public C12641k f53381d;

    public C12647m(String str) {
    }

    /* JADX INFO: renamed from: a */
    public C12641k m56929a() {
        return this.f53380c;
    }

    /* JADX INFO: renamed from: a */
    public C12641k m56930a(String str) {
        if (str.equals("oper")) {
            return m56934c();
        }
        if (str.equals("maint")) {
            return m56932b();
        }
        if (str.equals("diffprivacy")) {
            return m56929a();
        }
        if (str.equals("preins")) {
            return m56935d();
        }
        C12672y.m57060f("hmsSdk", "HiAnalyticsInstData.getConfig(type): wrong type: " + str);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m56931a(C12641k c12641k) {
        this.f53378a = c12641k;
    }

    /* JADX INFO: renamed from: b */
    public C12641k m56932b() {
        return this.f53378a;
    }

    /* JADX INFO: renamed from: b */
    public void m56933b(C12641k c12641k) {
        this.f53379b = c12641k;
    }

    /* JADX INFO: renamed from: c */
    public C12641k m56934c() {
        return this.f53379b;
    }

    /* JADX INFO: renamed from: d */
    public C12641k m56935d() {
        return this.f53381d;
    }
}
