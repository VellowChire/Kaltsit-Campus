package com.anythink.core.p102a;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.C5125t;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p119f.C4580e;
import com.anythink.core.common.p119f.C4592q;
import com.anythink.core.common.p121h.C4644bp;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p215e.C5273l;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4439a {

    /* JADX INFO: renamed from: g */
    private static volatile C4439a f10301g;

    /* JADX INFO: renamed from: a */
    C4592q f10302a;

    /* JADX INFO: renamed from: d */
    Context f10305d;

    /* JADX INFO: renamed from: f */
    private final String f10307f = getClass().getSimpleName();

    /* JADX INFO: renamed from: e */
    ConcurrentHashMap<String, C4644bp> f10306e = new ConcurrentHashMap<>(3);

    /* JADX INFO: renamed from: b */
    SimpleDateFormat f10303b = new SimpleDateFormat("yyyyMMdd");

    /* JADX INFO: renamed from: c */
    SimpleDateFormat f10304c = new SimpleDateFormat("yyyyMMddHH");

    /* JADX INFO: renamed from: a */
    public static C4439a m7307a(Context context) {
        if (f10301g == null) {
            synchronized (C4439a.class) {
                try {
                    if (f10301g == null) {
                        f10301g = new C4439a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10301g;
    }

    private C4439a(Context context) {
        this.f10302a = C4592q.m8599a(C4580e.m8507a(context));
        this.f10305d = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m7313a() {
        C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
                C4439a c4439a = C4439a.this;
                c4439a.f10302a.m8603a(c4439a.f10303b.format(new Date(System.currentTimeMillis())));
            }
        }, 2);
    }

    /* JADX INFO: renamed from: a */
    public final int m7309a(C5273l c5273l, String str) {
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (c5273l == null) {
            return C4440b.f10309n;
        }
        int iM7334a = C4440b.m7315a(C4569s.m8182b().m8317g()).m7334a(str, String.valueOf(c5273l.m15668ao()), c5273l.m15673at(), c5273l.m15674au());
        if (iM7334a != C4440b.f10309n) {
            return iM7334a;
        }
        if (!C4569s.m8182b().m8348x()) {
            if (c5273l.m15673at() == -1 && c5273l.m15674au() == -1) {
                return C4440b.f10309n;
            }
            C4644bp c4644bpM7312a = m7312a(str, c5273l.m15668ao());
            int iIntValue = c4644bpM7312a != null ? c4644bpM7312a.f12852c : 0;
            int iIntValue2 = c4644bpM7312a != null ? c4644bpM7312a.f12853d : 0;
            Date date = new Date();
            int i = Integer.parseInt(C4440b.m7322b(date));
            int i2 = Integer.parseInt(C4440b.m7325c(date));
            ConcurrentHashMap<String, Long> concurrentHashMap = C4440b.m7315a(C4569s.m8182b().m8317g()).f10321j;
            if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
                Long l = concurrentHashMap.get("day_" + i + "_" + str);
                if (l != null) {
                    iIntValue += l.intValue();
                }
                Long l2 = concurrentHashMap.get("hour_" + i2 + "_" + str);
                if (l2 != null) {
                    iIntValue2 += l2.intValue();
                }
            }
            if (c5273l.m15673at() != -1 && iIntValue >= c5273l.m15673at()) {
                return 2;
            }
            if (c5273l.m15674au() != -1 && iIntValue2 >= c5273l.m15674au()) {
                return 2;
            }
        }
        return C4440b.f10309n;
    }

    /* JADX INFO: renamed from: a */
    public final int m7310a(String str, C4652bx c4652bx, int i) {
        String strM9576G;
        int iM7336a;
        try {
            int iM9795n = c4652bx.m9795n();
            strM9576G = c4652bx.m9576G();
            C4440b c4440bM7315a = C4440b.m7315a(C4569s.m8182b().m8317g());
            String strValueOf = String.valueOf(iM9795n);
            String strValueOf2 = String.valueOf(i);
            long jM9803p = c4652bx.m9803p();
            long jM9807q = c4652bx.m9807q();
            c4652bx.m9574F();
            iM7336a = c4440bM7315a.m7336a(strValueOf, strM9576G, strValueOf2, jM9803p, jM9807q);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (iM7336a != C4440b.f10309n) {
            return iM7336a;
        }
        if (!C4569s.m8182b().m8348x()) {
            if (c4652bx.m9807q() == -1 && c4652bx.m9803p() == -1) {
                return C4440b.f10309n;
            }
            C4644bp.a aVarM7311a = m7311a(str, c4652bx.m9576G(), i);
            if (aVarM7311a == null) {
                return C4440b.f10309n;
            }
            int iIntValue = aVarM7311a.f12861d;
            int iIntValue2 = aVarM7311a.f12862e;
            Date date = new Date();
            int i2 = Integer.parseInt(C4440b.m7322b(date));
            int i3 = Integer.parseInt(C4440b.m7325c(date));
            ConcurrentHashMap<String, Long> concurrentHashMap = C4440b.m7315a(C4569s.m8182b().m8317g()).f10324m;
            if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
                Long l = concurrentHashMap.get("day_" + i2 + "_" + strM9576G);
                if (l != null) {
                    iIntValue += l.intValue();
                }
                Long l2 = concurrentHashMap.get("hour_" + i3 + "_" + strM9576G);
                if (l2 != null) {
                    iIntValue2 += l2.intValue();
                }
            }
            if (c4652bx.m9807q() != -1 && iIntValue2 >= c4652bx.m9807q()) {
                return 2;
            }
            if (c4652bx.m9803p() != -1 && iIntValue >= c4652bx.m9803p()) {
                return 2;
            }
        }
        return C4440b.f10309n;
    }

    /* JADX INFO: renamed from: a */
    public final C4644bp m7312a(String str, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = this.f10303b.format(new Date(jCurrentTimeMillis));
        String str3 = this.f10304c.format(new Date(jCurrentTimeMillis));
        C4644bp c4644bpM8602a = this.f10306e.get(str);
        if (c4644bpM8602a != null) {
            if (!TextUtils.equals(c4644bpM8602a.f12856g, str2)) {
                c4644bpM8602a.f12852c = 0;
                c4644bpM8602a.f12856g = str2;
                c4644bpM8602a.f12853d = 0;
                c4644bpM8602a.f12855f = str3;
            } else if (!TextUtils.equals(c4644bpM8602a.f12855f, str3)) {
                c4644bpM8602a.f12853d = 0;
                c4644bpM8602a.f12855f = str3;
            }
        }
        synchronized (C5125t.m13864a().m13868a(str)) {
            if (c4644bpM8602a == null) {
                try {
                    c4644bpM8602a = this.f10302a.m8602a(str, str2, str3);
                    if (c4644bpM8602a == null) {
                        c4644bpM8602a = new C4644bp();
                        c4644bpM8602a.f12851b = str;
                        c4644bpM8602a.f12850a = i;
                    }
                    c4644bpM8602a.f12856g = str2;
                    c4644bpM8602a.f12855f = str3;
                    this.f10306e.put(str, c4644bpM8602a);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c4644bpM8602a;
    }

    /* JADX INFO: renamed from: a */
    public final C4644bp.a m7311a(String str, String str2, int i) {
        C4644bp.a aVarM9459a;
        C4644bp c4644bpM7312a = m7312a(str, i);
        if (c4644bpM7312a == null || (aVarM9459a = c4644bpM7312a.m9459a(str2)) == null) {
            return null;
        }
        if (!TextUtils.equals(aVarM9459a.f12860c, c4644bpM7312a.f12856g)) {
            aVarM9459a.f12860c = c4644bpM7312a.f12856g;
            aVarM9459a.f12861d = 0;
            aVarM9459a.f12859b = c4644bpM7312a.f12855f;
            aVarM9459a.f12862e = 0;
        } else if (!TextUtils.equals(aVarM9459a.f12859b, c4644bpM7312a.f12855f)) {
            aVarM9459a.f12859b = c4644bpM7312a.f12855f;
            aVarM9459a.f12862e = 0;
        }
        return aVarM9459a;
    }

    /* JADX INFO: renamed from: a */
    public final int[] m7314a(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return this.f10302a.m8604a(i, this.f10303b.format(new Date(jCurrentTimeMillis)), this.f10304c.format(new Date(jCurrentTimeMillis)));
    }

    /* JADX INFO: renamed from: a */
    public static void m7308a(C4672n c4672n, String str, String str2, String str3) {
        C4440b.m7315a(C4569s.m8182b().m8317g()).m7338a(c4672n.m10173Y(), str, str2, str3);
    }
}
