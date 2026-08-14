package com.kuaishou.weapon.p887p0;

import android.os.Build;
import com.kuaishou.weapon.p887p0.jni.Engine;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.cr */
/* JADX INFO: loaded from: classes5.dex */
public class C12968cr {

    /* JADX INFO: renamed from: a */
    private static int f54422a;

    /* JADX INFO: renamed from: b */
    private static boolean f54423b;

    public C12968cr() {
        m58443b();
    }

    /* JADX INFO: renamed from: b */
    private void m58443b() {
        if (!Engine.loadSuccess || f54423b) {
            return;
        }
        boolean zM58439b = C12966cp.m58439b();
        int i = Build.VERSION.SDK_INT;
        if (zM58439b && i < 29) {
            f54422a = Engine.off();
        }
        f54423b = true;
    }

    /* JADX INFO: renamed from: c */
    private boolean m58444c() {
        return f54423b && f54422a > 1;
    }

    /* JADX INFO: renamed from: a */
    private int m58442a(Method method) {
        try {
            int i = f54422a;
            if (i <= 1 || method == null) {
                return 0;
            }
            return Engine.mmo(method, i, method.getModifiers());
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m58447a(Class cls, String str, Object... objArr) {
        try {
            if (m58444c()) {
                return m58442a(C12983df.m58514a(cls, str, objArr));
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m58446a(int i, Class cls, String str, Object... objArr) {
        Method methodM58514a;
        try {
            if (!m58444c() || (methodM58514a = C12983df.m58514a(cls, str, objArr)) == null) {
                return 0;
            }
            return Engine.mqc(methodM58514a, i);
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m58445a() {
        if (!m58444c()) {
            return -1;
        }
        long jM58434a = C12965co.f54411b.m58434a();
        long jM58434a2 = C12965co.f54410a.m58434a();
        if (f54422a == jM58434a) {
            return (int) jM58434a2;
        }
        return -1;
    }
}
