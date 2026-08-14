package com.huawei.hms.framework.network.grs.p854d;

import android.os.SystemClock;
import com.huawei.hms.framework.common.Logger;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.d.d */
/* JADX INFO: loaded from: classes5.dex */
public class C12602d {

    /* JADX INFO: renamed from: a */
    private static Map<String, a> f53252a = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.d.d$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private long f53253a;

        /* JADX INFO: renamed from: b */
        private long f53254b;

        public a(long j, long j2) {
            this.f53253a = j;
            this.f53254b = j2;
        }

        /* JADX INFO: renamed from: a */
        public boolean m56649a() {
            return SystemClock.elapsedRealtime() - this.f53254b <= this.f53253a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static a m56647a(String str) {
        Logger.m56459v("RequestUtil", "map size of get is before:" + f53252a.size());
        a aVar = f53252a.get(str);
        Logger.m56459v("RequestUtil", "map size of get is after:" + f53252a.size());
        return aVar;
    }

    /* JADX INFO: renamed from: a */
    public static void m56648a(String str, a aVar) {
        Logger.m56459v("RequestUtil", "map size of put is before:" + f53252a.size());
        f53252a.put(str, aVar);
        Logger.m56459v("RequestUtil", "map size of put is after:" + f53252a.size());
    }
}
