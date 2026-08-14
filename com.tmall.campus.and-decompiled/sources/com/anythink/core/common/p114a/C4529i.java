package com.anythink.core.common.p114a;

import android.content.Context;
import com.anythink.core.common.C4543c;
import com.anythink.core.common.C4813k;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p202v.C5173ad;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.a.i */
/* JADX INFO: loaded from: classes2.dex */
public class C4529i {

    /* JADX INFO: renamed from: a */
    private static String f11050a = "i";

    /* JADX INFO: renamed from: b */
    private static C4529i f11051b;

    /* JADX INFO: renamed from: c */
    private Context f11052c;

    /* JADX INFO: renamed from: f */
    private final String f11055f = "rpr_";

    /* JADX INFO: renamed from: g */
    private final String f11056g = "bid_";

    /* JADX INFO: renamed from: d */
    private final Map<String, a> f11053d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e */
    private final Map<String, Long> f11054e = new ConcurrentHashMap(5);

    /* JADX INFO: renamed from: com.anythink.core.common.a.i$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public long f11057a;

        /* JADX INFO: renamed from: b */
        public int f11058b;

        /* JADX INFO: renamed from: c */
        public long f11059c;
    }

    private C4529i(Context context) {
        this.f11052c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static C4529i m7874a(Context context) {
        if (f11051b == null) {
            synchronized (C4529i.class) {
                try {
                    if (f11051b == null) {
                        f11051b = new C4529i(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f11051b;
    }

    /* JADX INFO: renamed from: a */
    public final void m7880a(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            this.f11053d.remove(str);
            C5173ad.m14306a(this.f11052c, C4570t.b.f11870p, m7875c(str));
            C5173ad.m14306a(this.f11052c, C4570t.b.f11870p, m7876d(str));
        } else {
            this.f11053d.put(str, m7873a(jSONObject));
            C5173ad.m14315b(this.f11052c, C4570t.b.f11870p, m7875c(str), jSONObject.toString());
        }
    }

    /* JADX INFO: renamed from: c */
    private static String m7875c(String str) {
        return "rpr_".concat(String.valueOf(str));
    }

    /* JADX INFO: renamed from: d */
    private static String m7876d(String str) {
        return "bid_".concat(String.valueOf(str));
    }

    /* JADX INFO: renamed from: a */
    private static a m7873a(JSONObject jSONObject) {
        a aVar = new a();
        aVar.f11057a = jSONObject.optLong("bid_inr", 0L);
        aVar.f11058b = jSONObject.optInt(C4813k.f14672aa, 2);
        aVar.f11059c = jSONObject.optLong(C4813k.f14640V, 0L);
        return aVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m7878a() {
        try {
            Map<String, ?> mapM14313b = C5173ad.m14313b(this.f11052c, C4570t.b.f11870p);
            if (mapM14313b == null || mapM14313b.size() <= 0) {
                return;
            }
            for (Map.Entry<String, ?> entry : mapM14313b.entrySet()) {
                String key = entry.getKey();
                if (key != null) {
                    if (key.startsWith("rpr_")) {
                        Object value = entry.getValue();
                        if (value instanceof String) {
                            try {
                                a aVarM7873a = m7873a(new JSONObject((String) value));
                                this.f11053d.put(key.replace("rpr_", ""), aVarM7873a);
                            } catch (Throwable unused) {
                            }
                        }
                    } else if (key.startsWith("bid_")) {
                        Object value2 = entry.getValue();
                        if (value2 instanceof Long) {
                            this.f11054e.put(key.replace("bid_", ""), (Long) value2);
                        }
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m7879a(String str, long j) {
        this.f11054e.put(str, Long.valueOf(j));
        C5173ad.m14308a(this.f11052c, C4570t.b.f11870p, m7876d(str), j);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7881a(String str) {
        Long l;
        a aVar = this.f11053d.get(str);
        if (aVar == null) {
            return false;
        }
        long j = aVar.f11057a;
        return j > 0 && (l = this.f11054e.get(str)) != null && System.currentTimeMillis() - l.longValue() <= j;
    }

    /* JADX INFO: renamed from: b */
    public final Boolean m7882b(String str) {
        a aVar = this.f11053d.get(str);
        if (aVar == null) {
            return null;
        }
        long j = aVar.f11059c;
        if (j <= 0) {
            return Boolean.FALSE;
        }
        long jM8016a = C4543c.m8013a().m8016a(str);
        if (jM8016a <= 0) {
            return Boolean.FALSE;
        }
        if (System.currentTimeMillis() - jM8016a > j) {
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: a */
    public final Boolean m7877a(C4652bx c4652bx) {
        a aVar = this.f11053d.get(c4652bx.m9576G());
        if (aVar == null) {
            return null;
        }
        if (aVar.f11058b == 2) {
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }
}
