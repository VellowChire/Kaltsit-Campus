package p007cj.mobile.p013jt.common.track;

import android.content.Context;
import android.util.Log;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p007cj.mobile.p013jt.common.utils.C2310e1;

/* JADX INFO: renamed from: cj.mobile.jt.common.track.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2286e {

    /* JADX INFO: renamed from: d */
    public static final int f3199d;

    /* JADX INFO: renamed from: e */
    public static final int f3200e;

    /* JADX INFO: renamed from: f */
    public static final LinkedBlockingQueue f3201f;

    /* JADX INFO: renamed from: g */
    public static final ThreadFactoryC2284c f3202g;

    /* JADX INFO: renamed from: a */
    public final int f3203a;

    /* JADX INFO: renamed from: b */
    public final ThreadPoolExecutor f3204b;

    /* JADX INFO: renamed from: c */
    public final ConcurrentHashMap f3205c;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f3199d = Math.max(2, Math.min(iAvailableProcessors - 1, 4));
        f3200e = iAvailableProcessors != 1 ? (iAvailableProcessors * 2) + 1 : 4;
        f3201f = new LinkedBlockingQueue(50);
        f3202g = new ThreadFactoryC2284c();
    }

    public C2286e(Context context) {
        this(context, 10000, 10000);
    }

    /* JADX INFO: renamed from: a */
    public static String m1457a(String str, C2282a c2282a) {
        if (c2282a != null) {
            try {
                for (Map.Entry entry : c2282a.f3187b.entrySet()) {
                    String str2 = (String) entry.getKey();
                    String str3 = (String) entry.getValue();
                    if (!C2310e1.m1476a(str2) && str.contains(str2) && str3 != null) {
                        str = str.replace(str2, str3);
                    }
                }
            } catch (Exception e) {
                Log.e("TrackingEvent", "Error replacing macros", e);
            }
        }
        return str;
    }

    public C2286e(Context context, int i, int i2) {
        this.f3203a = i;
        this.f3205c = new ConcurrentHashMap();
        this.f3204b = new ThreadPoolExecutor(f3199d, f3200e, 0L, TimeUnit.SECONDS, f3201f, f3202g, new ThreadPoolExecutor.CallerRunsPolicy());
    }
}
