package com.taobao.android.weex_framework.util;

import androidx.annotation.RestrictTo;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class MUSReflectUtil {
    public static Method getMethod(Class cls, String str, Class... clsArr) throws Exception {
        Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
