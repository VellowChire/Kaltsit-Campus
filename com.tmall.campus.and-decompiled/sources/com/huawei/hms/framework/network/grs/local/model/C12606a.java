package com.huawei.hms.framework.network.grs.local.model;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.local.model.a */
/* JADX INFO: loaded from: classes5.dex */
public class C12606a {

    /* JADX INFO: renamed from: a */
    private String f53259a;

    /* JADX INFO: renamed from: b */
    private long f53260b;

    /* JADX INFO: renamed from: c */
    private Map<String, C12608c> f53261c = new HashMap(16);

    /* JADX INFO: renamed from: a */
    public C12608c m56653a(String str) {
        return this.f53261c.get(str);
    }

    /* JADX INFO: renamed from: a */
    public void m56654a() {
        Map<String, C12608c> map = this.f53261c;
        if (map != null) {
            map.clear();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m56655a(long j) {
        this.f53260b = j;
    }

    /* JADX INFO: renamed from: a */
    public void m56656a(String str, C12608c c12608c) {
        this.f53261c.put(str, c12608c);
    }

    /* JADX INFO: renamed from: b */
    public String m56657b() {
        return this.f53259a;
    }

    /* JADX INFO: renamed from: b */
    public void m56658b(String str) {
        this.f53259a = str;
    }
}
