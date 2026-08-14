package com.huawei.hms.hatool;

import android.content.Context;
import android.util.Pair;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.hatool.k0 */
/* JADX INFO: loaded from: classes5.dex */
public class C12642k0 implements InterfaceRunnableC12648m0 {

    /* JADX INFO: renamed from: a */
    public Context f53352a = AbstractC12614b.m56702f();

    /* JADX INFO: renamed from: b */
    public String f53353b;

    /* JADX INFO: renamed from: c */
    public String f53354c;

    /* JADX INFO: renamed from: d */
    public String f53355d;

    public C12642k0(String str, String str2, String str3) {
        this.f53353b = str;
        this.f53354c = str2;
        this.f53355d = str3;
    }

    /* JADX INFO: renamed from: a */
    public final void m56890a(String str, List<C12656q> list) {
        Pair<String, String> pairM56990a = AbstractC12661s0.m56990a(str);
        new C12662t(list, (String) pairM56990a.first, (String) pairM56990a.second, this.f53355d).m56995a();
    }

    @Override // java.lang.Runnable
    public void run() {
        Map<String, List<C12656q>> mapM57017a;
        C12672y.m57055c("hmsSdk", "eventReportTask is running");
        boolean zM56958a = C12655p0.m56958a(this.f53352a);
        if (zM56958a) {
            C12672y.m57055c("hmsSdk", "workKey is refresh,begin report all data");
            this.f53354c = "alltype";
        }
        try {
            try {
                try {
                    mapM57017a = C12668w.m57017a(this.f53352a, this.f53353b, this.f53354c);
                } catch (IllegalArgumentException e) {
                    C12672y.m57059e("hmsSdk", "readEventRecords handData IllegalArgumentException:" + e.getMessage());
                    if ("alltype".equals(this.f53354c)) {
                        C12630g0.m56802a(this.f53352a, "stat_v2_1", new String[0]);
                        C12630g0.m56802a(this.f53352a, "cached_v2_1", new String[0]);
                    } else {
                        String strM56992a = AbstractC12661s0.m56992a(this.f53353b, this.f53354c);
                        C12630g0.m56802a(this.f53352a, "stat_v2_1", strM56992a);
                        C12630g0.m56802a(this.f53352a, "cached_v2_1", strM56992a);
                    }
                }
            } catch (Exception e2) {
                C12672y.m57059e("hmsSdk", "readEventRecords handData Exception:" + e2.getMessage());
                if ("alltype".equals(this.f53354c)) {
                    C12630g0.m56802a(this.f53352a, "stat_v2_1", new String[0]);
                    C12630g0.m56802a(this.f53352a, "cached_v2_1", new String[0]);
                } else {
                    String strM56992a2 = AbstractC12661s0.m56992a(this.f53353b, this.f53354c);
                    C12630g0.m56802a(this.f53352a, "stat_v2_1", strM56992a2);
                    C12630g0.m56802a(this.f53352a, "cached_v2_1", strM56992a2);
                }
            }
            if (mapM57017a.size() == 0) {
                C12672y.m57053b("hmsSdk", "no have events to report: tag:%s : type:%s", this.f53353b, this.f53354c);
                if ("alltype".equals(this.f53354c)) {
                    C12630g0.m56802a(this.f53352a, "stat_v2_1", new String[0]);
                    C12630g0.m56802a(this.f53352a, "cached_v2_1", new String[0]);
                    return;
                } else {
                    String strM56992a3 = AbstractC12661s0.m56992a(this.f53353b, this.f53354c);
                    C12630g0.m56802a(this.f53352a, "stat_v2_1", strM56992a3);
                    C12630g0.m56802a(this.f53352a, "cached_v2_1", strM56992a3);
                    return;
                }
            }
            for (Map.Entry<String, List<C12656q>> entry : mapM57017a.entrySet()) {
                m56890a(entry.getKey(), entry.getValue());
            }
            if ("alltype".equals(this.f53354c)) {
                C12630g0.m56802a(this.f53352a, "stat_v2_1", new String[0]);
                C12630g0.m56802a(this.f53352a, "cached_v2_1", new String[0]);
            } else {
                String strM56992a4 = AbstractC12661s0.m56992a(this.f53353b, this.f53354c);
                C12630g0.m56802a(this.f53352a, "stat_v2_1", strM56992a4);
                C12630g0.m56802a(this.f53352a, "cached_v2_1", strM56992a4);
            }
            if (zM56958a) {
                C12672y.m57055c("hmsSdk", "refresh local key");
                C12621d0.m56749f().m56754b();
            }
        } catch (Throwable th) {
            if ("alltype".equals(this.f53354c)) {
                C12630g0.m56802a(this.f53352a, "stat_v2_1", new String[0]);
                C12630g0.m56802a(this.f53352a, "cached_v2_1", new String[0]);
            } else {
                String strM56992a5 = AbstractC12661s0.m56992a(this.f53353b, this.f53354c);
                C12630g0.m56802a(this.f53352a, "stat_v2_1", strM56992a5);
                C12630g0.m56802a(this.f53352a, "cached_v2_1", strM56992a5);
            }
            throw th;
        }
    }
}
