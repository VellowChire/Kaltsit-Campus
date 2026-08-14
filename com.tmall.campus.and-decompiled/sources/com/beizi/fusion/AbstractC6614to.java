package com.beizi.fusion;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.beizi.fusion.to */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6614to {

    /* JADX INFO: renamed from: a */
    private static Method f26522a;

    /* JADX INFO: renamed from: b */
    private static Method f26523b;

    /* JADX INFO: renamed from: c */
    private static Method f26524c;

    static {
        try {
            for (Method method : Class.forName("android.os.SystemProperties").getMethods()) {
                String name = method.getName();
                if (name.equals("getLong")) {
                    f26522a = method;
                } else if (name.equals("set")) {
                    f26524c = method;
                } else if (name.equals("get")) {
                    f26523b = method;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m24673a(String str, String str2) {
        try {
            return (String) f26523b.invoke(null, str, str2);
        } catch (Throwable th) {
            th.printStackTrace();
            return str2;
        }
    }
}
