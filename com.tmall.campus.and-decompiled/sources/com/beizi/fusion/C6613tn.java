package com.beizi.fusion;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.tn */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6613tn {

    /* JADX INFO: renamed from: b */
    private static volatile C6613tn f26520b;

    /* JADX INFO: renamed from: a */
    private Map f26521a = new HashMap();

    /* JADX INFO: renamed from: a */
    public static C6613tn m24669a() {
        if (f26520b == null) {
            synchronized (C6613tn.class) {
                try {
                    if (f26520b == null) {
                        f26520b = new C6613tn();
                    }
                } finally {
                }
            }
        }
        return f26520b;
    }

    /* JADX INFO: renamed from: b */
    public void m24672b(String str) {
        if (this.f26521a.containsKey(str)) {
            this.f26521a.remove(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24671a(String str, long j) {
        this.f26521a.put(str, Long.valueOf(j));
    }

    /* JADX INFO: renamed from: a */
    public long m24670a(String str) {
        if (this.f26521a.containsKey(str)) {
            return ((Long) this.f26521a.get(str)).longValue();
        }
        return 0L;
    }
}
