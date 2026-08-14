package com.yxcorp.kuaishou.addfp.android.p1587b;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Process;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.yxcorp.kuaishou.addfp.android.b.a */
/* JADX INFO: loaded from: classes8.dex */
public class C24566a {
    /* JADX INFO: renamed from: a */
    public static String m86397a(Context context, String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.UserHandle");
            Class<?> cls2 = Integer.TYPE;
            Method declaredMethod = cls.getDeclaredMethod("getUserId", cls2);
            declaredMethod.setAccessible(true);
            Integer num = (Integer) declaredMethod.invoke(null, Integer.valueOf(Process.myUid()));
            num.intValue();
            Method declaredMethod2 = Class.forName("android.provider.Settings$" + str).getDeclaredMethod("getStringForUser", ContentResolver.class, String.class, cls2);
            declaredMethod2.setAccessible(true);
            return (String) declaredMethod2.invoke(null, context.getContentResolver(), str2, num);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }
}
