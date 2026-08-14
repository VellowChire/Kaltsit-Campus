package com.smartdigimkt.p1363m;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.smartdigimkt.m.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18197d {

    /* JADX INFO: renamed from: b */
    public static final Object f67617b;

    /* JADX INFO: renamed from: c */
    public static final Method f67618c;

    /* JADX INFO: renamed from: a */
    public final String f67619a;

    static {
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            f67617b = cls.newInstance();
            f67618c = cls.getMethod("getOAID", Context.class);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C18197d(Context context) {
        String str;
        Method method = f67618c;
        Object obj = f67617b;
        if (obj == null || method == null) {
            str = null;
        } else {
            try {
                Object objInvoke = method.invoke(obj, context);
                if (objInvoke != null) {
                    str = (String) objInvoke;
                }
            } catch (Throwable unused) {
            }
        }
        this.f67619a = str;
    }
}
