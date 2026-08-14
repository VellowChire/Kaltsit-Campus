package com.xiaomi.push;

/* JADX INFO: renamed from: com.xiaomi.push.ac */
/* JADX INFO: loaded from: classes8.dex */
public class C24166ac {

    /* JADX INFO: renamed from: a */
    public static int f76039a;

    /* JADX INFO: renamed from: a */
    public static final String f76040a;

    /* JADX INFO: renamed from: a */
    public static final boolean f76041a;

    /* JADX INFO: renamed from: b */
    public static final boolean f76042b;

    /* JADX INFO: renamed from: c */
    public static final boolean f76043c;

    /* JADX INFO: renamed from: d */
    public static final boolean f76044d;

    /* JADX INFO: renamed from: e */
    public static boolean f76045e;

    /* JADX INFO: renamed from: f */
    public static final boolean f76046f;

    /* JADX INFO: renamed from: g */
    public static final boolean f76047g;

    static {
        int i;
        String str = C24169af.f76050b ? "ONEBOX" : "@SHIP.TO.2A2FE0D7@";
        f76040a = str;
        boolean zContains = str.contains("2A2FE0D7");
        f76041a = zContains;
        f76042b = zContains || "DEBUG".equalsIgnoreCase(str);
        f76043c = "LOGABLE".equalsIgnoreCase(str);
        f76044d = str.contains("YY");
        f76045e = str.equalsIgnoreCase("TEST");
        f76046f = "BETA".equalsIgnoreCase(str);
        f76047g = str.startsWith("RC");
        f76039a = 1;
        if (str.equalsIgnoreCase("SANDBOX")) {
            i = 2;
        } else {
            if (!str.equalsIgnoreCase("ONEBOX")) {
                f76039a = 1;
                return;
            }
            i = 3;
        }
        f76039a = i;
    }

    /* JADX INFO: renamed from: a */
    public static int m84015a() {
        return f76039a;
    }

    /* JADX INFO: renamed from: a */
    public static void m84016a(int i) {
        f76039a = i;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m84017a() {
        return f76039a == 2;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m84018b() {
        return f76039a == 3;
    }
}
