package com.byazt.p691tz;

import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.byazt.tz.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 263, 71})
public final class C10180dt {
    /* JADX INFO: renamed from: vf */
    private static void m49677vf(Throwable th) {
        th.getMessage();
    }

    /* JADX INFO: renamed from: vf */
    public static int m49676vf() {
        ThreadGroup threadGroupM49675a = m49675a();
        if (threadGroupM49675a == null) {
            return 0;
        }
        int iActiveCount = threadGroupM49675a.activeCount();
        try {
            return threadGroupM49675a.enumerate(new Thread[(iActiveCount / 2) + iActiveCount]);
        } catch (Throwable unused) {
            return iActiveCount;
        }
    }

    /* JADX INFO: renamed from: a */
    public static ThreadGroup m49675a() {
        try {
            Field declaredField = ThreadGroup.class.getDeclaredField("systemThreadGroup");
            declaredField.setAccessible(true);
            return (ThreadGroup) declaredField.get(ThreadGroup.class);
        } catch (Exception e) {
            m49677vf(e);
            return null;
        }
    }
}
