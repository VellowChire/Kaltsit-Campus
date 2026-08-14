package com.anythink.core.common;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p121h.C4657cb;
import com.anythink.core.common.p202v.C5173ad;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.w */
/* JADX INFO: loaded from: classes2.dex */
public class C5213w {

    /* JADX INFO: renamed from: c */
    private static final String f17872c = "w";

    /* JADX INFO: renamed from: d */
    private static volatile C5213w f17873d;

    /* JADX INFO: renamed from: a */
    Map<String, C4657cb> f17874a;

    /* JADX INFO: renamed from: b */
    Context f17875b;

    /* JADX INFO: renamed from: b */
    private static void m14775b() {
    }

    /* JADX INFO: renamed from: a */
    public static C5213w m14772a(Context context) {
        if (f17873d == null) {
            synchronized (C5213w.class) {
                try {
                    if (f17873d == null) {
                        f17873d = new C5213w(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17873d;
    }

    private C5213w(Context context) {
        this.f17875b = context.getApplicationContext();
        m14773a();
    }

    /* JADX INFO: renamed from: a */
    private void m14773a() {
        if (this.f17874a == null) {
            this.f17874a = new ConcurrentHashMap(5);
            try {
                Map<String, ?> mapM14313b = C5173ad.m14313b(this.f17875b, C4570t.b.f11866l);
                if (mapM14313b != null) {
                    for (Map.Entry<String, ?> entry : mapM14313b.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value instanceof String) {
                            this.f17874a.put(key, C4657cb.m9880a((String) value));
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m14777a(String str, String str2, C4657cb.a aVar, C4657cb.a aVar2) {
        Map<String, C4657cb> map = this.f17874a;
        if (map == null) {
            return;
        }
        C4657cb c4657cb = map.get(str);
        if (c4657cb == null) {
            synchronized (this) {
                try {
                    c4657cb = this.f17874a.get(str);
                    if (c4657cb == null) {
                        c4657cb = new C4657cb();
                        c4657cb.m9894b(str2);
                        this.f17874a.put(str, c4657cb);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (TextUtils.equals(str2, c4657cb.m9892b())) {
            if (aVar != null) {
                c4657cb.m9891a(aVar);
                c4657cb.m9890a(System.currentTimeMillis());
            }
            if (aVar2 != null) {
                c4657cb.m9893b(aVar2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private C4657cb m14774b(String str) {
        Map<String, C4657cb> map = this.f17874a;
        if (map != null) {
            return map.remove(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m14776a(String str) {
        Map<String, C4657cb> map = this.f17874a;
        if (map == null) {
            return;
        }
        try {
            C4657cb c4657cb = map.get(str);
            if (c4657cb != null) {
                C5173ad.m14315b(this.f17875b, C4570t.b.f11866l, str, c4657cb.m9889a().toString());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
