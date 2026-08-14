package com.beizi.fusion;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.beizi.fusion.uo */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6642uo {

    /* JADX INFO: renamed from: a */
    private Method f26647a;

    /* JADX INFO: renamed from: b */
    private Method f26648b;

    /* JADX INFO: renamed from: com.beizi.fusion.uo$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static C6642uo f26649a = new C6642uo();
    }

    /* JADX INFO: renamed from: a */
    private void m24805a() {
        try {
            for (Method method : Class.forName("android.os.SystemProperties").getMethods()) {
                String name = method.getName();
                if (name.equals("getLong")) {
                    this.f26647a = method;
                } else if (name.equals("get")) {
                    this.f26648b = method;
                }
            }
        } catch (ClassNotFoundException unused) {
        }
    }

    private C6642uo() {
        if (b.f26649a != null) {
            throw new RuntimeException("Singleton ...");
        }
        m24805a();
    }

    /* JADX INFO: renamed from: a */
    public static long m24803a(String str, long j) {
        try {
            if (b.f26649a.f26647a != null) {
                return ((Long) b.f26649a.f26647a.invoke(null, str, Long.valueOf(j))).longValue();
            }
        } catch (Throwable unused) {
        }
        return j;
    }

    /* JADX INFO: renamed from: a */
    public static String m24804a(String str, String str2) {
        try {
            if (b.f26649a.f26648b != null) {
                return b.f26649a.f26648b.invoke(null, str, str2).toString();
            }
        } catch (Throwable unused) {
        }
        return str2;
    }
}
