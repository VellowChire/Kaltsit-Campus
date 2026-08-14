package com.taobao.android.virtual_thread;

import com.taobao.android.virtual_thread.logger.Logger;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class ThreadLocalManager {
    private static final Field sInheritableThreadLocalsField;
    private static final Field sThreadLocalsField;

    static {
        Field field;
        Throwable th;
        Field field2;
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            declaredMethod.setAccessible(true);
            field = (Field) declaredMethod.invoke(Thread.class, "threadLocals");
            try {
                field.setAccessible(true);
                field2 = (Field) declaredMethod.invoke(Thread.class, "inheritableThreadLocals");
                try {
                    field2.setAccessible(true);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        Logger.printThrowable(th);
                    } finally {
                        sThreadLocalsField = field;
                        sInheritableThreadLocalsField = field2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                field2 = null;
            }
        } catch (Throwable th4) {
            field = null;
            th = th4;
            field2 = null;
        }
    }

    public static void preVirtualThreadRun(Thread thread, Thread thread2) {
        Field field;
        Object obj;
        Object obj2;
        synchronized (ThreadLocalManager.class) {
            try {
                Field field2 = sThreadLocalsField;
                if (field2 != null && (obj2 = field2.get(thread)) != null) {
                    field2.set(thread2, obj2);
                }
                field = sInheritableThreadLocalsField;
            } finally {
            }
            if (field != null && (obj = field.get(thread)) != null) {
                field.set(thread2, obj);
            }
        }
    }

    public static void postVirtualThreadRun(Thread thread, Thread thread2) {
        Field field;
        Object obj;
        Object obj2;
        synchronized (ThreadLocalManager.class) {
            try {
                Field field2 = sThreadLocalsField;
                if (field2 != null && (obj2 = field2.get(thread2)) != null) {
                    field2.set(thread, obj2);
                    field2.set(thread2, null);
                }
                field = sInheritableThreadLocalsField;
            } finally {
            }
            if (field != null && (obj = field.get(thread2)) != null) {
                field.set(thread, obj);
                field.set(thread2, null);
            }
        }
    }
}
