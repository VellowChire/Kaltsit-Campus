package com.kwad.sdk.crash.utils;

import java.io.PrintWriter;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: renamed from: com.kwad.sdk.crash.utils.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C15324f {
    /* JADX INFO: renamed from: a */
    public static void m69829a(Throwable th, PrintWriter printWriter) {
        m69827a(th, new b(printWriter));
    }

    /* JADX INFO: renamed from: com.kwad.sdk.crash.utils.f$a */
    public static abstract class a {
        private a() {
        }

        /* JADX INFO: renamed from: QM */
        public abstract Object mo69830QM();

        public abstract void println(Object obj);

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.crash.utils.f$b */
    public static class b extends a {
        private final PrintWriter bgn;

        public b(PrintWriter printWriter) {
            super((byte) 0);
            this.bgn = printWriter;
        }

        @Override // com.kwad.sdk.crash.utils.C15324f.a
        /* JADX INFO: renamed from: QM */
        public final Object mo69830QM() {
            return this.bgn;
        }

        @Override // com.kwad.sdk.crash.utils.C15324f.a
        public final void println(Object obj) {
            this.bgn.println(obj);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m69827a(Throwable th, a aVar) {
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        setNewSetFromMap.add(th);
        synchronized (aVar.mo69830QM()) {
            try {
                aVar.println(th);
                for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                    aVar.println("\tat " + stackTraceElement);
                }
                for (Throwable th2 : th.getSuppressed()) {
                    m69828a(th2, aVar, "Suppressed: ", "\t", setNewSetFromMap);
                }
                Throwable cause = th.getCause();
                if (cause != null) {
                    m69828a(cause, aVar, "Caused by: ", "", setNewSetFromMap);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m69828a(Throwable th, a aVar, String str, String str2, Set<Throwable> set) {
        while (!set.contains(th)) {
            set.add(th);
            StackTraceElement[] stackTrace = th.getStackTrace();
            aVar.println(str2 + str + th);
            int length = stackTrace.length;
            for (int i = 0; i < length; i++) {
                aVar.println(str2 + "\tat " + stackTrace[i]);
            }
            for (Throwable th2 : th.getSuppressed()) {
                m69828a(th2, aVar, "Suppressed: ", str2 + "\t", set);
            }
            th = th.getCause();
            if (th == null) {
                return;
            } else {
                str = "Caused by: ";
            }
        }
        aVar.println("\t[CIRCULAR REFERENCE:" + th + "]");
    }
}
