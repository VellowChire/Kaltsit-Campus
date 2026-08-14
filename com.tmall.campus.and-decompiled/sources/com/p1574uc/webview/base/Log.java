package com.p1574uc.webview.base;

import com.p1574uc.webview.base.annotations.Reflection;
import com.p1574uc.webview.base.klog.C23705a;
import com.p1574uc.webview.base.klog.KLogHandler;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class Log {

    /* JADX INFO: renamed from: a */
    private static volatile C23686b f74051a;

    /* JADX INFO: renamed from: b */
    private static volatile C23685a f74052b = new C23685a();

    /* JADX INFO: renamed from: b */
    public static void m81514b() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81513a() {
        return KLogHandler.m81654a();
    }

    @Reflection
    /* JADX INFO: renamed from: d */
    public static void m81515d(String str, String str2) {
        m81516d(str, str2, null);
    }

    @Reflection
    /* JADX INFO: renamed from: d */
    public static void m81516d(String str, String str2, Throwable th) {
        m81510a(1, str, str2, th);
    }

    @Reflection
    /* JADX INFO: renamed from: i */
    public static void m81519i(String str, String str2) {
        m81520i(str, str2, null);
    }

    @Reflection
    /* JADX INFO: renamed from: i */
    public static void m81520i(String str, String str2, Throwable th) {
        m81510a(1, str, str2, th);
    }

    @Reflection
    /* JADX INFO: renamed from: w */
    public static void m81521w(String str, String str2) {
        m81522w(str, str2, null);
    }

    @Reflection
    /* JADX INFO: renamed from: w */
    public static void m81522w(String str, String str2, Throwable th) {
        m81510a(2, str, str2, th);
    }

    @Reflection
    /* JADX INFO: renamed from: e */
    public static void m81517e(String str, String str2) {
        m81518e(str, str2, null);
    }

    @Reflection
    /* JADX INFO: renamed from: e */
    public static void m81518e(String str, String str2, Throwable th) {
        m81510a(3, str, str2, th);
    }

    @Reflection
    public static void rInfo(String str, String str2) {
        rInfo(str, str2, null);
    }

    @Reflection
    public static void rInfo(String str, String str2, Throwable th) {
        m81510a(1, str, str2, th);
        C23686b.m81527a(str, str2, th);
    }

    /* JADX INFO: renamed from: a */
    private static void m81510a(int i, String str, String str2, Throwable th) {
        C23705a c23705a = new C23705a(i, "ucbs.".concat(String.valueOf(str)), str2, th);
        if (f74052b != null) {
            f74052b.m81525a(c23705a);
        }
        if (f74051a != null) {
            C23686b.m81526a(c23705a);
        }
        KLogHandler.m81652a(c23705a);
    }

    /* JADX INFO: renamed from: a */
    public static String m81507a(long j) {
        return C23705a.m81659a(j);
    }

    /* JADX INFO: renamed from: a */
    public static String m81509a(Throwable th) {
        return C23705a.m81661a(th);
    }

    /* JADX INFO: renamed from: a */
    public static void m81511a(StringBuilder sb) {
        synchronized (Log.class) {
            try {
                if (f74052b == null) {
                    return;
                }
                LinkedList<C23705a> linkedListM81524a = f74052b.m81524a();
                if (linkedListM81524a != null) {
                    Iterator<C23705a> it = linkedListM81524a.iterator();
                    while (it.hasNext()) {
                        sb.append(it.next().toString());
                        sb.append("\n");
                    }
                }
                f74052b = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.base.Log$a */
    /* JADX INFO: compiled from: U4Source */
    public static final class C23685a {

        /* JADX INFO: renamed from: a */
        private LinkedList<C23705a> f74053a = new LinkedList<>();

        /* JADX INFO: renamed from: a */
        public final void m81525a(C23705a c23705a) {
            synchronized (this) {
                try {
                    LinkedList<C23705a> linkedList = this.f74053a;
                    if (linkedList == null) {
                        return;
                    }
                    if (linkedList.size() > 512) {
                        m81523b();
                    }
                    this.f74053a.add(c23705a);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final LinkedList<C23705a> m81524a() {
            LinkedList<C23705a> linkedList;
            synchronized (this) {
                linkedList = this.f74053a;
                this.f74053a = null;
            }
            return linkedList;
        }

        /* JADX INFO: renamed from: b */
        private void m81523b() {
            while (this.f74053a.size() > 460) {
                this.f74053a.pop();
            }
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.base.Log$b */
    /* JADX INFO: compiled from: U4Source */
    public static final class C23686b {

        /* JADX INFO: renamed from: a */
        private static final Method[] f74054a = null;

        /* JADX INFO: renamed from: a */
        public static void m81526a(C23705a c23705a) {
            android.util.Log.e(c23705a.f74121g, "[InfoLevelMessage] " + c23705a.f74122h, c23705a.f74123i);
        }

        /* JADX INFO: renamed from: a */
        public static void m81527a(String str, String str2, Throwable th) {
            android.util.Log.e("ucbs.".concat(String.valueOf(str)), "[InfoLevelMessage] ".concat(String.valueOf(str2)), th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81512a(boolean z) {
        if (z && f74051a == null) {
            f74051a = new C23686b();
        } else {
            if (z || f74051a == null) {
                return;
            }
            f74051a = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m81508a(String str) {
        if (str == null || str.length() <= 6) {
            return str;
        }
        return str.substring(0, 6) + "...";
    }
}
