package com.anythink.core.common.p180o;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p202v.C5173ad;
import com.anythink.core.p215e.C5263b;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.anythink.core.common.o.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5065e {

    /* JADX INFO: renamed from: d */
    private static C5065e f16696d;

    /* JADX INFO: renamed from: b */
    long f16698b;

    /* JADX INFO: renamed from: f */
    private Context f16701f;

    /* JADX INFO: renamed from: g */
    private ActivityManager f16702g;

    /* JADX INFO: renamed from: h */
    private C5064d f16703h;

    /* JADX INFO: renamed from: j */
    private boolean f16705j;

    /* JADX INFO: renamed from: k */
    private volatile Integer f16706k;

    /* JADX INFO: renamed from: l */
    private volatile Integer f16707l;

    /* JADX INFO: renamed from: m */
    private volatile Long f16708m;

    /* JADX INFO: renamed from: e */
    private boolean f16700e = false;

    /* JADX INFO: renamed from: i */
    private final File f16704i = Environment.getDataDirectory();

    /* JADX INFO: renamed from: a */
    final long f16697a = 5000;

    /* JADX INFO: renamed from: c */
    AtomicInteger f16699c = new AtomicInteger();

    /* JADX INFO: renamed from: a */
    public static C5065e m13304a() {
        if (f16696d == null) {
            synchronized (C5065e.class) {
                try {
                    if (f16696d == null) {
                        f16696d = new C5065e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f16696d;
    }

    private C5065e() {
        Context contextM8317g = C4569s.m8182b().m8317g();
        this.f16701f = contextM8317g;
        this.f16702g = (ActivityManager) contextM8317g.getSystemService("activity");
        this.f16703h = new C5064d();
    }

    /* JADX INFO: renamed from: a */
    public final void m13309a(C5263b c5263b) {
        this.f16700e = c5263b.m15269h();
        synchronized (this) {
            try {
                if (!this.f16705j) {
                    C5064d c5064d = this.f16703h;
                    Context context = this.f16701f;
                    ActivityManager activityManager = this.f16702g;
                    int memoryClass = activityManager.getMemoryClass();
                    if ((context.getApplicationContext().getApplicationInfo().flags & 1048576) == 1048576) {
                        memoryClass = activityManager.getLargeMemoryClass();
                    }
                    c5064d.f16691d = memoryClass;
                    if (!C4569s.m8182b().m8303c("t_mem")) {
                        if (this.f16706k == null) {
                            this.f16706k = Integer.valueOf(C5173ad.m14311b(this.f16701f, C4570t.b.f11855a, C4570t.a.f11836h, -1));
                        }
                        if (this.f16706k.intValue() <= 0) {
                            this.f16706k = Integer.valueOf(C5062b.m13283a());
                            C5173ad.m14307a(this.f16701f, C4570t.b.f11855a, C4570t.a.f11836h, this.f16706k.intValue());
                        }
                        this.f16703h.f16688a = this.f16706k.intValue();
                    }
                    if (!C4569s.m8182b().m8303c("c_num")) {
                        if (this.f16707l == null) {
                            this.f16707l = Integer.valueOf(C5173ad.m14311b(this.f16701f, C4570t.b.f11855a, C4570t.a.f11837i, -1));
                        }
                        if (this.f16707l.intValue() <= 0) {
                            this.f16707l = Integer.valueOf(Runtime.getRuntime().availableProcessors());
                            C5173ad.m14307a(this.f16701f, C4570t.b.f11855a, C4570t.a.f11837i, this.f16707l.intValue());
                        }
                        this.f16703h.f16692e = this.f16707l.intValue();
                    }
                    if (!C4569s.m8182b().m8303c("t_store")) {
                        if (this.f16708m == null) {
                            this.f16708m = Long.valueOf(C5173ad.m14312b(this.f16701f, C4570t.b.f11855a, C4570t.a.f11838j, -1L));
                        }
                        if (this.f16708m.longValue() <= 0) {
                            try {
                                StatFs statFs = new StatFs(this.f16704i.getPath());
                                this.f16708m = Long.valueOf((statFs.getBlockCountLong() * ((long) statFs.getBlockSize())) / 1048576);
                            } catch (Throwable unused) {
                            }
                            C5173ad.m14308a(this.f16701f, C4570t.b.f11855a, C4570t.a.f11838j, this.f16708m.longValue());
                        }
                        this.f16703h.f16693f = this.f16708m.longValue();
                    }
                    this.f16705j = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final C5064d m13310b() {
        if (!this.f16700e) {
            return null;
        }
        if (SystemClock.elapsedRealtime() - this.f16698b <= 5000) {
            return this.f16703h;
        }
        this.f16698b = SystemClock.elapsedRealtime();
        this.f16703h.f16695h = C5061a.m13282a();
        this.f16703h.f16689b = C5062b.m13287b();
        this.f16703h.f16694g = m13308l();
        this.f16703h.f16690c = C5062b.m13285a(this.f16702g);
        return this.f16703h;
    }

    /* JADX INFO: renamed from: i */
    private void m13305i() {
        C5064d c5064d = this.f16703h;
        Context context = this.f16701f;
        ActivityManager activityManager = this.f16702g;
        int memoryClass = activityManager.getMemoryClass();
        if ((context.getApplicationContext().getApplicationInfo().flags & 1048576) == 1048576) {
            memoryClass = activityManager.getLargeMemoryClass();
        }
        c5064d.f16691d = memoryClass;
        if (C4569s.m8182b().m8303c("t_mem")) {
            return;
        }
        if (this.f16706k == null) {
            this.f16706k = Integer.valueOf(C5173ad.m14311b(this.f16701f, C4570t.b.f11855a, C4570t.a.f11836h, -1));
        }
        if (this.f16706k.intValue() <= 0) {
            this.f16706k = Integer.valueOf(C5062b.m13283a());
            C5173ad.m14307a(this.f16701f, C4570t.b.f11855a, C4570t.a.f11836h, this.f16706k.intValue());
        }
        this.f16703h.f16688a = this.f16706k.intValue();
    }

    /* JADX INFO: renamed from: j */
    private void m13306j() {
        if (C4569s.m8182b().m8303c("c_num")) {
            return;
        }
        if (this.f16707l == null) {
            this.f16707l = Integer.valueOf(C5173ad.m14311b(this.f16701f, C4570t.b.f11855a, C4570t.a.f11837i, -1));
        }
        if (this.f16707l.intValue() <= 0) {
            this.f16707l = Integer.valueOf(Runtime.getRuntime().availableProcessors());
            C5173ad.m14307a(this.f16701f, C4570t.b.f11855a, C4570t.a.f11837i, this.f16707l.intValue());
        }
        this.f16703h.f16692e = this.f16707l.intValue();
    }

    /* JADX INFO: renamed from: k */
    private void m13307k() {
        if (C4569s.m8182b().m8303c("t_store")) {
            return;
        }
        if (this.f16708m == null) {
            this.f16708m = Long.valueOf(C5173ad.m14312b(this.f16701f, C4570t.b.f11855a, C4570t.a.f11838j, -1L));
        }
        if (this.f16708m.longValue() <= 0) {
            try {
                StatFs statFs = new StatFs(this.f16704i.getPath());
                this.f16708m = Long.valueOf((statFs.getBlockCountLong() * ((long) statFs.getBlockSize())) / 1048576);
            } catch (Throwable unused) {
            }
            C5173ad.m14308a(this.f16701f, C4570t.b.f11855a, C4570t.a.f11838j, this.f16708m.longValue());
        }
        this.f16703h.f16693f = this.f16708m.longValue();
    }

    /* JADX INFO: renamed from: l */
    private long m13308l() {
        try {
            StatFs statFs = new StatFs(this.f16704i.getPath());
            return (statFs.getAvailableBlocksLong() * ((long) statFs.getBlockSize())) / 1048576;
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m13311c() {
        this.f16699c.incrementAndGet();
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m13312d() {
        this.f16699c.decrementAndGet();
    }

    /* JADX INFO: renamed from: e */
    public final synchronized int m13313e() {
        return this.f16699c.get();
    }

    /* JADX INFO: renamed from: f */
    public final int m13314f() {
        if (C4569s.m8182b().m8303c("t_mem")) {
            return 0;
        }
        if (this.f16706k == null) {
            this.f16706k = Integer.valueOf(C5173ad.m14311b(this.f16701f, C4570t.b.f11855a, C4570t.a.f11836h, -1));
        }
        if (this.f16706k.intValue() > 0) {
            return this.f16706k.intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public final int m13315g() {
        if (C4569s.m8182b().m8303c("c_num")) {
            return 0;
        }
        if (this.f16707l == null) {
            this.f16707l = Integer.valueOf(C5173ad.m14311b(this.f16701f, C4570t.b.f11855a, C4570t.a.f11837i, -1));
        }
        if (this.f16707l.intValue() > 0) {
            return this.f16707l.intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: h */
    public final long m13316h() {
        if (C4569s.m8182b().m8303c("t_store")) {
            return 0L;
        }
        if (this.f16708m == null) {
            this.f16708m = Long.valueOf(C5173ad.m14312b(this.f16701f, C4570t.b.f11855a, C4570t.a.f11838j, -1L));
        }
        if (this.f16708m.longValue() > 0) {
            return this.f16708m.longValue();
        }
        return 0L;
    }
}
