package com.anythink.core.common;

import android.text.TextUtils;
import com.anythink.core.api.AdError;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.common.p121h.C4623av;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.p215e.C5273l;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4543c {

    /* JADX INFO: renamed from: a */
    public static String f11145a = "c";

    /* JADX INFO: renamed from: f */
    private static volatile C4543c f11146f;

    /* JADX INFO: renamed from: b */
    ConcurrentHashMap<String, Long> f11147b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c */
    ConcurrentHashMap<String, Long> f11148c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: d */
    Map<String, a> f11149d = new ConcurrentHashMap(5);

    /* JADX INFO: renamed from: e */
    Map<String, C4623av> f11150e;

    /* JADX INFO: renamed from: com.anythink.core.common.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        String f11151a;

        /* JADX INFO: renamed from: b */
        String f11152b;

        /* JADX INFO: renamed from: c */
        long f11153c;
    }

    /* JADX INFO: renamed from: a */
    public static C4543c m8013a() {
        if (f11146f == null) {
            synchronized (C4543c.class) {
                try {
                    if (f11146f == null) {
                        f11146f = new C4543c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f11146f;
    }

    private C4543c() {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8020a(C4652bx c4652bx) {
        if (c4652bx.m9602T() == 0) {
            return false;
        }
        return (this.f11147b.get(c4652bx.m9576G()) != null ? this.f11147b.get(c4652bx.m9576G()).longValue() : 0L) + c4652bx.m9602T() >= System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: a */
    public final void m8017a(String str, long j) {
        this.f11147b.put(str, Long.valueOf(j));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8022b(C4652bx c4652bx) {
        if (c4652bx.m9830y() == 7) {
            return false;
        }
        if (c4652bx.m9604U() == 0) {
            return false;
        }
        return (this.f11148c.get(c4652bx.m9576G()) != null ? this.f11148c.get(c4652bx.m9576G()).longValue() : 0L) + c4652bx.m9604U() >= System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: b */
    private void m8015b(String str, long j) {
        this.f11148c.put(str, Long.valueOf(j));
    }

    /* JADX INFO: renamed from: a */
    public final long m8016a(String str) {
        Long l = this.f11148c.get(str);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: b */
    public final void m8021b(String str) {
        JSONObject jSONObjectOptJSONObject;
        this.f11150e = new ConcurrentHashMap(3);
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    if (!TextUtils.isEmpty(next) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(next)) != null) {
                        this.f11150e.put(next, new C4623av(jSONObjectOptJSONObject));
                    }
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8018a(String str, long j, AdError adError) {
        if (TextUtils.equals(adError.getCode(), ErrorCode.noADError)) {
            a aVar = this.f11149d.get(str);
            if (aVar == null) {
                aVar = new a();
            }
            aVar.f11151a = adError.getPlatformCode();
            aVar.f11152b = adError.getPlatformMSG();
            aVar.f11153c = j;
            this.f11149d.put(str, aVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8019a(int i, C5273l c5273l, C4652bx c4652bx) {
        int i2;
        if (this.f11150e == null) {
            return false;
        }
        List<Integer> listM15742z = c5273l.m15742z();
        if (listM15742z.isEmpty()) {
            return false;
        }
        a aVar = this.f11149d.get(c4652bx.m9576G());
        if (aVar == null) {
            return false;
        }
        switch (i) {
            case 1:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                i2 = 3;
                break;
            case 2:
            default:
                i2 = 1;
                break;
            case 8:
                i2 = 2;
                break;
        }
        if (!listM15742z.contains(Integer.valueOf(i2))) {
            return false;
        }
        C4623av c4623av = this.f11150e.get(String.valueOf(c4652bx.m9795n()));
        if (c4623av == null) {
            return false;
        }
        List<C4623av.a> listM9107a = c4623av.m9107a();
        if (listM9107a.isEmpty()) {
            return false;
        }
        return m8014a(listM9107a, aVar);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m8014a(List<C4623av.a> list, a aVar) {
        if (aVar == null || list == null) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            try {
                C4623av.a aVar2 = list.get(i);
                if (aVar2 != null) {
                    String strM9108a = aVar2.m9108a();
                    if (TextUtils.isEmpty(strM9108a)) {
                        continue;
                    } else {
                        long jM9110b = aVar2.m9110b();
                        Map<String, Long> mapM9111c = aVar2.m9111c();
                        if (strM9108a.equals("-88888")) {
                            if (!TextUtils.isEmpty(aVar.f11152b) && mapM9111c != null && !mapM9111c.isEmpty()) {
                                for (Map.Entry<String, Long> entry : mapM9111c.entrySet()) {
                                    String key = entry.getKey();
                                    Long value = entry.getValue();
                                    if (value.longValue() > 0 && !TextUtils.isEmpty(key) && aVar.f11152b.contains(key) && aVar.f11153c + value.longValue() > System.currentTimeMillis()) {
                                        return true;
                                    }
                                }
                            }
                        } else if (TextUtils.isEmpty(aVar.f11151a)) {
                            continue;
                        } else if (TextUtils.isEmpty(aVar.f11152b)) {
                            if (strM9108a.equals(aVar.f11151a) && ((mapM9111c == null || mapM9111c.isEmpty()) && jM9110b > 0 && aVar.f11153c + jM9110b > System.currentTimeMillis())) {
                                return true;
                            }
                        } else if (mapM9111c == null || mapM9111c.isEmpty()) {
                            if (jM9110b > 0 && aVar.f11153c + jM9110b > System.currentTimeMillis()) {
                                return true;
                            }
                        } else {
                            for (Map.Entry<String, Long> entry2 : mapM9111c.entrySet()) {
                                String key2 = entry2.getKey();
                                Long value2 = entry2.getValue();
                                if (value2.longValue() > 0 && !TextUtils.isEmpty(key2) && aVar.f11152b.contains(key2) && aVar.f11153c + value2.longValue() > System.currentTimeMillis()) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
        return false;
    }
}
