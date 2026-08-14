package com.anythink.core.common.p191u.p192a;

import android.text.TextUtils;
import com.anythink.core.common.C4520a;
import com.anythink.core.common.C4550d;
import com.anythink.core.common.C5066p;
import com.anythink.core.common.C5071q;
import com.anythink.core.common.C5162v;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.AbstractC4651bw;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p121h.C4673o;
import com.anythink.core.common.p121h.C4679u;
import com.anythink.core.common.p191u.p192a.C5136b;
import com.anythink.core.common.p191u.p192a.p194b.C5137a;
import com.anythink.core.common.p191u.p192a.p194b.p195a.p197b.C5143a;
import com.anythink.core.common.p191u.p200c.C5157b;
import com.anythink.core.common.p202v.C5178ai;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.p204b.C5183b;
import com.anythink.core.p109c.p113d.C4515c;
import com.anythink.core.p212d.C5245a;
import com.anythink.core.p212d.C5250b;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import com.p1574uc.crashsdk.export.LogType;
import com.varbto.utils.api.MediationUtilsManager;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.utils.Common;

/* JADX INFO: renamed from: com.anythink.core.common.u.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5133a {

    /* JADX INFO: renamed from: a */
    public static final String f17222a = "a";

    /* JADX INFO: renamed from: c */
    private static a f17223c;

    /* JADX INFO: renamed from: d */
    private static volatile C5133a f17224d;

    /* JADX INFO: renamed from: b */
    private C5183b f17225b;

    /* JADX INFO: renamed from: e */
    private boolean f17226e;

    /* JADX INFO: renamed from: f */
    private boolean f17227f;

    /* JADX INFO: renamed from: g */
    private AtomicBoolean f17228g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public static C5133a m13904a() {
        if (f17224d == null) {
            synchronized (C5133a.class) {
                try {
                    if (f17224d == null) {
                        f17224d = new C5133a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17224d;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m13913b() {
        return this.f17226e;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m13914c() {
        return this.f17227f;
    }

    /* JADX INFO: renamed from: a */
    public final void m13912a(Runnable runnable) {
        C5183b c5183b = this.f17225b;
        if (c5183b == null) {
            return;
        }
        c5183b.execute(runnable);
    }

    /* JADX INFO: renamed from: d */
    public final void m13915d() {
        if (this.f17228g.getAndSet(true)) {
            return;
        }
        this.f17225b = new C5183b(1, 1, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(200), new ThreadFactory() { // from class: com.anythink.core.common.u.a.a.1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, "anythink_s_t_p");
                thread.setDaemon(true);
                return thread;
            }
        }, new ThreadPoolExecutor.DiscardPolicy());
        f17223c = new a();
        this.f17225b.execute(new Runnable() { // from class: com.anythink.core.common.u.a.a.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C5133a.m13905a(false);
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m13910a(final int i, final AbstractC4651bw abstractC4651bw, final C4652bx c4652bx, final long j) {
        C5183b c5183b;
        if (this.f17226e || abstractC4651bw == null || (c5183b = this.f17225b) == null) {
            return;
        }
        c5183b.execute(new Runnable() { // from class: com.anythink.core.common.u.a.a.3
            @Override // java.lang.Runnable
            public final void run() {
                C4672n c4672n;
                String strM9532aO;
                C5273l c5273lM15749a;
                List<String> listM15617S;
                List<C4655c> listM7796a;
                C4605ad c4605adM9612Y;
                try {
                    int i2 = i;
                    AbstractC4651bw abstractC4651bw2 = abstractC4651bw;
                    C4652bx c4652bx2 = c4652bx;
                    long jCurrentTimeMillis = j;
                    C5157b.m14030a(i2, c4652bx2, false);
                    if (i2 == 4) {
                        C4605ad c4605adM9612Y2 = c4652bx2 != null ? c4652bx2.m9612Y() : null;
                        if (c4605adM9612Y2 != null) {
                            C4515c.m7692a(c4605adM9612Y2, true, c4605adM9612Y2.getSortPrice(), true, false, c4652bx2);
                        }
                        if ((abstractC4651bw2 instanceof C4672n) && (c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a((strM9532aO = (c4672n = (C4672n) abstractC4651bw2).m9532aO()))) != null && (listM15617S = c5273lM15749a.m15617S()) != null && listM15617S.size() != 0 && (listM7796a = C4520a.m7776a().m7796a(strM9532aO)) != null) {
                            for (C4655c c4655c : listM7796a) {
                                if (c4655c != null && c4655c.m9856c() == 0) {
                                    C4672n c4672nM9863i = c4655c.m9863i();
                                    C4652bx unitGroupInfo = c4655c.m9859e().getUnitGroupInfo();
                                    boolean zM8877r = (!C5178ai.m14351b(unitGroupInfo) || unitGroupInfo.m9612Y() == null) ? false : unitGroupInfo.m9612Y().m8877r();
                                    if (listM15617S.contains(String.valueOf(unitGroupInfo.m9795n())) && !TextUtils.equals(c4672n.m10349x(), c4672nM9863i.m10349x()) && (c4605adM9612Y = unitGroupInfo.m9612Y()) != null) {
                                        C4515c.m7692a(c4605adM9612Y, false, C5201o.m14603a(c4652bx2), c4672n.m10144J() == 1, zM8877r, unitGroupInfo);
                                    }
                                }
                            }
                        }
                    }
                    if (i2 == 4) {
                        if (abstractC4651bw2 instanceof C4672n) {
                            if (c4652bx2 != null) {
                                C5245a.m14956a().m14962a((C4672n) abstractC4651bw2, c4652bx2);
                                if (c4652bx2.m9611X() && c4652bx2.m9645aK() > 0.0d) {
                                    ((C4672n) abstractC4651bw2).m10262e(c4652bx2.m9645aK());
                                }
                            }
                            if (((C4672n) abstractC4651bw2).m10282i() == 2) {
                                C5162v.m14189a().m14238a(abstractC4651bw2.m9532aO(), ((C4672n) abstractC4651bw2).m10177a());
                            }
                            C4550d.m8063a().m8068a(abstractC4651bw2.m9532aO(), abstractC4651bw2.m9533aP(), ((C4672n) abstractC4651bw2).m10150M());
                        }
                        C5250b.m15010a().m15014a(abstractC4651bw2, c4652bx2);
                    }
                    if (i2 == 6 && (abstractC4651bw2 instanceof C4672n)) {
                        C4550d.m8063a().m8070b(abstractC4651bw2.m9532aO(), abstractC4651bw2.m9533aP(), ((C4672n) abstractC4651bw2).m10150M());
                    }
                    C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
                    C4673o c4673o = new C4673o();
                    c4673o.f13476a = i2;
                    c4673o.f13477b = abstractC4651bw2;
                    if (jCurrentTimeMillis <= 0) {
                        jCurrentTimeMillis = System.currentTimeMillis();
                    }
                    c4673o.f13478c = jCurrentTimeMillis;
                    C5071q.m13335a(C4569s.m8182b().m8317g()).m13337a(i2, c4673o, c5263bM15374b);
                    if (4 == i2 && (abstractC4651bw2 instanceof C4672n)) {
                        C5066p.m13317a();
                        C5066p.m13318a((C4672n) abstractC4651bw2);
                    }
                    C5137a.m13961a().m13964a(c4673o);
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m13911a(final C4679u c4679u) {
        C5183b c5183b;
        if (this.f17227f || c4679u == null || (c5183b = this.f17225b) == null) {
            return;
        }
        c5183b.execute(new Runnable() { // from class: com.anythink.core.common.u.a.a.4
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C5137a.m13961a().m13965a(c4679u);
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public final void m13916e() {
        C5183b c5183b = this.f17225b;
        if (c5183b == null) {
            return;
        }
        c5183b.execute(new Runnable() { // from class: com.anythink.core.common.u.a.a.5
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (!C5133a.this.f17226e) {
                        C5137a.m13961a();
                        C5137a.m13962a(false);
                    }
                    if (C5133a.this.f17227f) {
                        return;
                    }
                    C5137a.m13961a();
                    C5137a.m13963b(false);
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public final void m13917f() {
        C5183b c5183b;
        if (this.f17227f || (c5183b = this.f17225b) == null) {
            return;
        }
        c5183b.execute(new Runnable() { // from class: com.anythink.core.common.u.a.a.6

            /* JADX INFO: renamed from: a */
            final /* synthetic */ boolean f17239a = false;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C5137a.m13961a();
                    C5137a.m13963b(this.f17239a);
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public final void m13918g() {
        C5183b c5183b;
        if (this.f17226e || (c5183b = this.f17225b) == null) {
            return;
        }
        c5183b.execute(new Runnable() { // from class: com.anythink.core.common.u.a.a.7

            /* JADX INFO: renamed from: a */
            final /* synthetic */ boolean f17241a = false;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C5137a.m13961a();
                    C5137a.m13962a(this.f17241a);
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public final void m13919h() {
        this.f17225b.execute(new Runnable() { // from class: com.anythink.core.common.u.a.a.8
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    new C5143a().m13984a();
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: j */
    private void m13909j() {
        C5183b c5183b = this.f17225b;
        if (c5183b == null || c5183b.isShutdown()) {
            return;
        }
        this.f17225b.shutdown();
        try {
            if (this.f17225b.awaitTermination(60L, TimeUnit.SECONDS)) {
                return;
            }
            this.f17225b.shutdownNow();
        } catch (InterruptedException unused) {
            this.f17225b.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m13905a(boolean z) {
        f17223c.m13922a(z);
    }

    /* JADX INFO: renamed from: i */
    public static a m13908i() {
        return f17223c;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.u.a.a$a */
    public class a {

        /* JADX INFO: renamed from: a */
        long f17244a;

        /* JADX INFO: renamed from: b */
        long f17245b;

        /* JADX INFO: renamed from: c */
        long f17246c;

        /* JADX INFO: renamed from: d */
        long f17247d;

        /* JADX INFO: renamed from: e */
        boolean f17248e;

        /* JADX INFO: renamed from: f */
        boolean f17249f;

        /* JADX INFO: renamed from: h */
        private boolean f17251h;

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final long m13921a() {
            return this.f17244a;
        }

        /* JADX INFO: renamed from: b */
        public final long m13923b() {
            return this.f17245b;
        }

        /* JADX INFO: renamed from: a */
        public final void m13922a(boolean z) {
            C5263b c5263bM15349a = C5265d.m15349a();
            if (c5263bM15349a == null) {
                return;
            }
            try {
                long jM15231ac = c5263bM15349a.m15231ac();
                this.f17244a = jM15231ac;
                long j = 50;
                if (jM15231ac == 0) {
                    jM15231ac = 50;
                }
                this.f17244a = jM15231ac;
                long jM15236ah = c5263bM15349a.m15236ah();
                this.f17245b = jM15236ah;
                if (jM15236ah != 0) {
                    j = jM15236ah;
                }
                this.f17245b = j;
                this.f17246c = c5263bM15349a.m15233ae();
                this.f17247d = c5263bM15349a.m15238aj();
                this.f17248e = c5263bM15349a.m15219aM() == 1;
                this.f17249f = c5263bM15349a.m15217aK() == 1;
                HashMap map = new HashMap();
                if (!C5133a.this.f17226e) {
                    map.put(Common.tkStr, new C5136b.b(this.f17246c, new C5136b.a() { // from class: com.anythink.core.common.u.a.a.a.1
                        @Override // com.anythink.core.common.p191u.p192a.C5136b.a
                        /* JADX INFO: renamed from: a */
                        public final void mo13924a() {
                            C5133a.this.m13918g();
                        }
                    }));
                }
                if (!C5133a.this.f17227f) {
                    map.put("da", new C5136b.b(this.f17247d, new C5136b.a() { // from class: com.anythink.core.common.u.a.a.a.2
                        @Override // com.anythink.core.common.p191u.p192a.C5136b.a
                        /* JADX INFO: renamed from: a */
                        public final void mo13924a() {
                            C5133a.this.m13917f();
                        }
                    }));
                }
                boolean z2 = this.f17248e;
                if (z2) {
                    try {
                        boolean z3 = this.f17249f;
                        if (!this.f17251h) {
                            this.f17251h = true;
                            MediationUtilsManager.getInstance(C4569s.m8182b().m8317g()).registerAnrSdk(1);
                            MediationUtilsManager.getInstance(C4569s.m8182b().m8317g()).initAnrMonitoring(5000L, z3, z2);
                        }
                        map.put(LogType.ANR_TYPE, new C5136b.b(0L, new C5136b.a() { // from class: com.anythink.core.common.u.a.a.a.3
                            @Override // com.anythink.core.common.p191u.p192a.C5136b.a
                            /* JADX INFO: renamed from: a */
                            public final void mo13924a() {
                                C5133a.this.m13919h();
                            }
                        }));
                    } catch (Throwable unused) {
                    }
                }
                C5136b.m13945a().m13952a(map);
                if (z) {
                    C5133a.this.m13916e();
                }
            } catch (Throwable unused2) {
            }
        }

        /* JADX INFO: renamed from: a */
        private void m13920a(boolean z, boolean z2) {
            if (this.f17251h) {
                return;
            }
            this.f17251h = true;
            MediationUtilsManager.getInstance(C4569s.m8182b().m8317g()).registerAnrSdk(1);
            MediationUtilsManager.getInstance(C4569s.m8182b().m8317g()).initAnrMonitoring(5000L, z2, z);
        }
    }
}
