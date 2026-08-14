package com.huawei.hms.framework.network.grs.local.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.local.model.c */
/* JADX INFO: loaded from: classes5.dex */
public class C12608c {

    /* JADX INFO: renamed from: a */
    private String f53266a;

    /* JADX INFO: renamed from: b */
    private String f53267b;

    /* JADX INFO: renamed from: c */
    private Map<String, C12609d> f53268c = new HashMap(16);

    /* JADX INFO: renamed from: d */
    private List<C12607b> f53269d = new ArrayList(16);

    /* JADX INFO: renamed from: a */
    public C12609d m56665a(String str) {
        return this.f53268c.get(str);
    }

    /* JADX INFO: renamed from: a */
    public List<C12607b> m56666a() {
        return this.f53269d;
    }

    /* JADX INFO: renamed from: a */
    public void m56667a(String str, C12609d c12609d) {
        this.f53268c.put(str, c12609d);
    }

    /* JADX INFO: renamed from: a */
    public void m56668a(List<C12607b> list) {
        this.f53269d = list;
    }

    /* JADX INFO: renamed from: b */
    public String m56669b() {
        return this.f53267b;
    }

    /* JADX INFO: renamed from: b */
    public void m56670b(String str) {
        this.f53266a = str;
    }

    /* JADX INFO: renamed from: c */
    public void m56671c(String str) {
        this.f53267b = str;
    }
}
