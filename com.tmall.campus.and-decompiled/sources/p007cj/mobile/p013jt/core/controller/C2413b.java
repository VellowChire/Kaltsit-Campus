package p007cj.mobile.p013jt.core.controller;

import java.util.HashMap;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.core.controller.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2413b {

    /* JADX INFO: renamed from: a */
    public final HashMap f3529a = new HashMap();

    /* JADX INFO: renamed from: a */
    public final void m1625a() {
        if (this.f3529a.containsKey("fetch_start") || this.f3529a.get("fetch_start") == null) {
            return;
        }
        long jLongValue = ((Long) this.f3529a.get("fetch_start")).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f3529a.put("fetch_end", Long.valueOf(jCurrentTimeMillis));
        C2168a.m1335a("广告提取完成，耗时: " + (jCurrentTimeMillis - jLongValue) + "ms");
    }

    /* JADX INFO: renamed from: b */
    public final void m1626b() {
        if (this.f3529a.containsKey("fetch_start") || this.f3529a.get("fetch_start") == null) {
            return;
        }
        long jLongValue = ((Long) this.f3529a.get("fetch_start")).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f3529a.put("load_end", Long.valueOf(jCurrentTimeMillis));
        C2168a.m1335a("广告加载完成，耗时: " + (jCurrentTimeMillis - jLongValue) + "ms");
    }

    /* JADX INFO: renamed from: c */
    public final void m1627c() {
        if (this.f3529a.containsKey("show_start") || this.f3529a.get("show_start") == null) {
            return;
        }
        long jLongValue = ((Long) this.f3529a.get("show_start")).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f3529a.put("show_end", Long.valueOf(jCurrentTimeMillis));
        C2168a.m1335a("广告展示结束，耗时: " + (jCurrentTimeMillis - jLongValue) + "ms");
    }
}
