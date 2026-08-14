package com.octopus.p1218ad.internal.p1261d;

/* JADX INFO: renamed from: com.octopus.ad.internal.d.n */
/* JADX INFO: compiled from: Preconditions.java */
/* JADX INFO: loaded from: classes6.dex */
public final class C17278n {
    /* JADX INFO: renamed from: a */
    public static <T> T m75292a(T t) {
        t.getClass();
        return t;
    }

    /* JADX INFO: renamed from: a */
    public static void m75296a(Object... objArr) {
        for (Object obj : objArr) {
            obj.getClass();
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m75293a(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: renamed from: a */
    public static void m75294a(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m75295a(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }
}
