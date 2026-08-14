package com.p1574uc.webview.base.task;

import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.task.AbstractCallableC23708c;
import com.p1574uc.webview.base.task.ITaskExecutor;

/* JADX INFO: renamed from: com.uc.webview.base.task.d */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23709d {

    /* JADX INFO: renamed from: a */
    private static final String f74142a = "d";

    /* JADX INFO: renamed from: a */
    public static AbstractCallableC23708c.a m81681a(String str, Runnable runnable, long j) {
        return m81679a(m81685c(str, runnable), j);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractCallableC23708c.a m81680a(String str, Runnable runnable) {
        return m81679a(m81685c(str, runnable), 0L);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractCallableC23708c.a m81678a(AbstractCallableC23708c abstractCallableC23708c) {
        return m81679a(abstractCallableC23708c, 0L);
    }

    /* JADX INFO: renamed from: b */
    public static void m81684b(final String str, final Runnable runnable) {
        Runnable runnable2 = new Runnable() { // from class: com.uc.webview.base.task.d.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    runnable.run();
                } catch (Throwable th) {
                    Log.m81522w(C23709d.f74142a, "runTask [" + str + "] failed", th);
                }
            }
        };
        try {
            m81683b().execute(runnable2);
        } catch (Throwable th) {
            Log.m81522w(f74142a, "postTask [" + str + "] failed", th);
            runnable2.run();
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractCallableC23708c.a m81679a(AbstractCallableC23708c abstractCallableC23708c, long j) {
        try {
            AbstractCallableC23708c.a aVar = new AbstractCallableC23708c.a(abstractCallableC23708c);
            if (j > 0) {
                Log.m81515d(abstractCallableC23708c.m81671c(), "execute delay " + j + "ms");
                m81683b().schedule(aVar, j);
            } else {
                m81683b().execute(aVar);
            }
            return aVar;
        } catch (Throwable th) {
            Log.m81522w(f74142a, "postTask [" + abstractCallableC23708c.m81671c() + "] failed", th);
            try {
                abstractCallableC23708c.call();
                return null;
            } catch (Throwable th2) {
                Log.m81522w(f74142a, "runTask [" + abstractCallableC23708c.m81671c() + "] failed", th2);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static AbstractCallableC23708c m81685c(final String str, final Runnable runnable) {
        return new AbstractCallableC23708c() { // from class: com.uc.webview.base.task.d.2
            @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
            /* JADX INFO: renamed from: d */
            public final void mo81672d() {
                runnable.run();
            }

            @Override // com.p1574uc.webview.base.task.AbstractCallableC23708c
            /* JADX INFO: renamed from: e */
            public final String mo81673e() {
                return str;
            }
        };
    }

    /* JADX INFO: renamed from: b */
    private static ITaskExecutor m81683b() {
        ITaskExecutor iTaskExecutor = ITaskExecutor.Instance.get();
        return iTaskExecutor != null ? iTaskExecutor : C23710e.m81686a();
    }
}
