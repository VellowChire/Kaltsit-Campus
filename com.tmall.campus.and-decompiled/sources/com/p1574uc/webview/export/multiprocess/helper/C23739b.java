package com.p1574uc.webview.export.multiprocess.helper;

import android.os.Process;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.uc.webview.export.multiprocess.helper.b */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23739b {

    /* JADX INFO: renamed from: a */
    private static boolean f74255a;

    /* JADX INFO: renamed from: b */
    private static boolean f74256b;

    /* JADX INFO: renamed from: c */
    private static final Object f74257c = new Object();

    /* JADX INFO: renamed from: a */
    public static boolean m81742a() {
        if (!f74256b) {
            synchronized (f74257c) {
                try {
                    if (!f74256b) {
                        f74255a = m81743b();
                        f74256b = true;
                    }
                } finally {
                }
            }
        }
        return f74255a;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m81743b() {
        try {
            Method declaredMethod = Process.class.getDeclaredMethod("isIsolated", new Class[0]);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(null, new Object[0]);
                if (objInvoke != null && (objInvoke instanceof Boolean)) {
                    return ((Boolean) objInvoke).booleanValue();
                }
            }
        } catch (Throwable unused) {
        }
        int iMyUid = Process.myUid() % 100000;
        return iMyUid >= 99000 && iMyUid <= 99999;
    }
}
