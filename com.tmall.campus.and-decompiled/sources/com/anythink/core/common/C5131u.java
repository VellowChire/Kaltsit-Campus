package com.anythink.core.common;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p121h.C4646br;
import com.anythink.core.common.p202v.C5173ad;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.u */
/* JADX INFO: loaded from: classes2.dex */
public class C5131u {

    /* JADX INFO: renamed from: b */
    private static final String f17213b = "u";

    /* JADX INFO: renamed from: f */
    private static volatile C5131u f17214f;

    /* JADX INFO: renamed from: a */
    Context f17215a;

    /* JADX INFO: renamed from: c */
    private final Map<String, Integer> f17216c = new ConcurrentHashMap(8);

    /* JADX INFO: renamed from: d */
    private final Map<String, C4646br> f17217d = new ConcurrentHashMap(8);

    /* JADX INFO: renamed from: e */
    private final Map<String, Boolean> f17218e = new ConcurrentHashMap(8);

    /* JADX INFO: renamed from: a */
    public static C5131u m13896a(Context context) {
        if (f17214f == null) {
            synchronized (C5131u.class) {
                try {
                    if (f17214f == null) {
                        f17214f = new C5131u(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17214f;
    }

    private C5131u(Context context) {
        this.f17215a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public final void m13901a(String str, String str2, boolean z) {
        C4646br c4646br;
        if (TextUtils.isEmpty(str) || (c4646br = this.f17217d.get(str)) == null || !TextUtils.equals(str2, c4646br.m9478a())) {
            return;
        }
        c4646br.m9479a(z);
    }

    /* JADX INFO: renamed from: b */
    private boolean m13897b(String str) {
        Boolean bool = this.f17218e.get(str);
        if (bool == null) {
            boolean zM14318c = C5173ad.m14318c(this.f17215a, C4570t.b.f11867m, str);
            Boolean boolValueOf = Boolean.valueOf(zM14318c);
            if (zM14318c) {
                C5173ad.m14314b(this.f17215a, C4570t.b.f11867m, str);
            }
            this.f17218e.put(str, Boolean.FALSE);
            bool = boolValueOf;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m13900a(String str) {
        Integer num = this.f17216c.get(str);
        if (num == null) {
            this.f17216c.put(str, 1);
        } else {
            this.f17216c.put(str, Integer.valueOf(num.intValue() + 1));
        }
    }

    /* JADX INFO: renamed from: c */
    private int m13898c(String str) {
        Integer num = this.f17216c.get(str);
        if (num == null) {
            return 1;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: a */
    public final C4646br m13899a(String str, String str2) {
        Boolean bool = this.f17218e.get(str);
        if (bool == null) {
            boolean zM14318c = C5173ad.m14318c(this.f17215a, C4570t.b.f11867m, str);
            Boolean boolValueOf = Boolean.valueOf(zM14318c);
            if (zM14318c) {
                C5173ad.m14314b(this.f17215a, C4570t.b.f11867m, str);
            }
            this.f17218e.put(str, Boolean.FALSE);
            bool = boolValueOf;
        }
        boolean zBooleanValue = bool.booleanValue();
        C4646br c4646brRemove = this.f17217d.remove(str);
        if (c4646brRemove == null) {
            c4646brRemove = new C4646br("", zBooleanValue);
        }
        this.f17217d.put(str, new C4646br(str2, false));
        return c4646brRemove;
    }
}
