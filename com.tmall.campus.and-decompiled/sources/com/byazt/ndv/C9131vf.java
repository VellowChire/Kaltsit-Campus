package com.byazt.ndv;

import android.os.SystemClock;
import com.byazt.aze.C7132fo;
import com.byazt.aze.C7134h;
import com.byazt.bhj.C7238vf;
import com.byazt.ohi.C9297vf;
import com.byazt.p258ah.C6978i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p581pe.C9454y;
import com.byazt.p581pe.EnumC9451t;
import com.byazt.p581pe.InterfaceC9453w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xpe.AbstractRunnableC10817t;
import com.byazt.xpe.C10818vf;
import java.lang.Thread;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.ndv.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 749, 16})
public class C9131vf implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: vf */
    public static C9131vf f40519vf;

    /* JADX INFO: renamed from: a */
    public Thread.UncaughtExceptionHandler f40520a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC9129a f40521dt;

    /* JADX INFO: renamed from: t */
    public HashSet<Thread.UncaughtExceptionHandler> f40523t = new HashSet<>();

    /* JADX INFO: renamed from: i */
    public long f40522i = -1;

    /* JADX INFO: renamed from: w */
    public volatile boolean f40524w = true;

    private C9131vf() {
        m42891t();
    }

    /* JADX INFO: renamed from: vf */
    public static C9131vf m42893vf() {
        if (f40519vf == null) {
            f40519vf = new C9131vf();
        }
        return f40519vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m42896vf(InterfaceC9129a interfaceC9129a) {
        this.f40521dt = interfaceC9129a;
    }

    /* JADX INFO: renamed from: t */
    private void m42891t() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != this) {
            Thread.setDefaultUncaughtExceptionHandler(this);
            if (this.f40520a == null) {
                this.f40520a = defaultUncaughtExceptionHandler;
            } else {
                this.f40523t.add(defaultUncaughtExceptionHandler);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m42889a() {
        try {
            C9131vf c9131vf = f40519vf;
            if (c9131vf != null) {
                c9131vf.f40524w = false;
                InterfaceC9129a c9130t = f40519vf.f40521dt;
                f40519vf = new C9131vf();
                if (c9130t == null) {
                    c9130t = new C9130t(C9454y.m45119dt());
                }
                f40519vf.m42896vf(c9130t);
                return;
            }
            C7132fo.m29144vf("CrashCatchDispatcher id not init.");
        } catch (Throwable th) {
            C7132fo.m29145vf("CrashCatchDispatcher reRegister", th);
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        InterfaceC9129a interfaceC9129a;
        if (SystemClock.uptimeMillis() - this.f40522i < 20000) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            this.f40522i = SystemClock.uptimeMillis();
            if (!this.f40524w) {
                C7132fo.m29144vf("This CrashCatchDispatcher is disable");
                return;
            }
            boolean zM42895vf = m42895vf(thread, th);
            if (zM42895vf) {
                EnumC9451t enumC9451t = EnumC9451t.LAUNCH;
                m42890a(thread, th);
                if (zM42895vf && (interfaceC9129a = this.f40521dt) != null && interfaceC9129a.mo42888vf(th)) {
                    this.f40521dt.mo42887vf(jCurrentTimeMillis, thread, th);
                    C8826qa.m41136vf("crash_dispatcher", "end dispose ".concat(String.valueOf(th)));
                }
            }
        } catch (Throwable th2) {
            try {
                C7132fo.m29146vf(th2);
            } finally {
                m42892t(thread, th);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m42895vf(Thread thread, Throwable th) {
        InterfaceC9453w interfaceC9453wM45101dt = C9454y.m45118a().m45101dt();
        if (interfaceC9453wM45101dt != null) {
            try {
                if (!interfaceC9453wM45101dt.mo41350vf(th, thread)) {
                    return false;
                }
            } catch (Throwable unused) {
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m42890a(Thread thread, Throwable th) {
        List<Object> listM45100a = C9454y.m45118a().m45100a();
        EnumC9451t enumC9451t = EnumC9451t.LAUNCH;
        Iterator<Object> it = listM45100a.iterator();
        while (it.hasNext()) {
            it.next();
            try {
                C7134h.m29154vf(th);
            } catch (Throwable th2) {
                C7132fo.m29143a(th2);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private void m42892t(Thread thread, Throwable th) {
        try {
            Iterator<Thread.UncaughtExceptionHandler> it = this.f40523t.iterator();
            while (it.hasNext()) {
                try {
                    it.next().uncaughtException(thread, th);
                } catch (Throwable unused) {
                }
            }
            this.f40520a.uncaughtException(thread, th);
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m42894vf(final String str) {
        if (str == null) {
            return;
        }
        C10818vf.m52872vf().m52873vf(new AbstractRunnableC10817t() { // from class: com.byazt.ndv.vf.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C7238vf c7238vf = new C7238vf();
                    c7238vf.m29906vf("data", str);
                    c7238vf.m29906vf("userdefine", (Object) 1);
                    C7238vf c7238vfM26734vf = C6978i.m26731vf().m26734vf(EnumC9451t.CUSTOM_JAVA, c7238vf);
                    if (c7238vfM26734vf != null) {
                        C9297vf.m43929vf().m43931t(c7238vfM26734vf.m29905vf());
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
