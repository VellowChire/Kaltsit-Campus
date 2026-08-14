package com.byazt.p505ln;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.byazt.ln.yz */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, 434})
public final class C8835yz {
    /* JADX INFO: renamed from: vf */
    public static Method m41196vf(String str, String str2, Class<?>... clsArr) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            Class<?> clsM41194vf = m41194vf(str);
            if (clsM41194vf != null) {
                return clsM41194vf.getMethod(str2, clsArr);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Class<?> m41194vf(String str) {
        try {
            try {
                try {
                    return Class.forName(str, true, m41195vf());
                } catch (ClassNotFoundException unused) {
                    return Class.forName(str);
                }
            } catch (ClassNotFoundException unused2) {
                return null;
            }
        } catch (ClassNotFoundException unused3) {
            return Class.forName(str, true, C8835yz.class.getClassLoader());
        }
    }

    /* JADX INFO: renamed from: vf */
    private static ClassLoader m41195vf() {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        return contextClassLoader == null ? C8835yz.class.getClassLoader() : contextClassLoader;
    }
}
