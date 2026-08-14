package com.kuaishou.weapon.p887p0;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.cp */
/* JADX INFO: loaded from: classes5.dex */
public class C12966cp {

    /* JADX INFO: renamed from: a */
    private static volatile boolean f54419a = false;

    /* JADX INFO: renamed from: b */
    private static volatile boolean f54420b = true;

    static {
        try {
            f54419a = ((Boolean) Class.forName("dalvik.system.VMRuntime").getDeclaredMethod("is64Bit", new Class[0]).invoke(Class.forName("dalvik.system.VMRuntime").getDeclaredMethod("getRuntime", new Class[0]).invoke(null, new Object[0]), new Object[0])).booleanValue();
        } catch (Exception unused) {
            f54419a = false;
        }
        f54420b = System.getProperty("java.vm.version").startsWith("2");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m58438a() {
        return f54419a;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m58439b() {
        return f54420b;
    }
}
