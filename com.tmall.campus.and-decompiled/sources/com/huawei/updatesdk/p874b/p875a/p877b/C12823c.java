package com.huawei.updatesdk.p874b.p875a.p877b;

import android.util.ArrayMap;
import android.util.ArraySet;
import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.security.PublicKey;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.a.b.c */
/* JADX INFO: loaded from: classes5.dex */
class C12823c {

    /* JADX INFO: renamed from: com.huawei.updatesdk.b.a.b.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        ArrayMap<String, ArraySet<PublicKey>> f54029a = null;

        /* JADX INFO: renamed from: b */
        ArraySet<String> f54030b = null;
    }

    /* JADX INFO: renamed from: a */
    public static a m57788a(File file) {
        a aVar = new a();
        Object objM57790b = m57790b(file);
        if (objM57790b != null) {
            Object objM57789a = m57789a(objM57790b, "mKeySetMapping");
            if (objM57789a instanceof ArrayMap) {
                aVar.f54029a = (ArrayMap) objM57789a;
            }
            Object objM57789a2 = m57789a(objM57790b, "mUpgradeKeySets");
            if (objM57789a2 instanceof ArraySet) {
                aVar.f54030b = (ArraySet) objM57789a2;
            }
        }
        return aVar;
    }

    /* JADX INFO: renamed from: a */
    private static Object m57789a(Object obj, String str) {
        String str2;
        try {
            return Class.forName("android.content.pm.PackageParser$Package").getDeclaredField(str).get(obj);
        } catch (ClassNotFoundException unused) {
            str2 = "can not find class,ClassNotFoundException";
            C12796a.m57643c("KeySetsUtils", str2);
            return null;
        } catch (IllegalAccessException unused2) {
            str2 = "can not find field,IllegalAccessException";
            C12796a.m57643c("KeySetsUtils", str2);
            return null;
        } catch (NoSuchFieldError unused3) {
            str2 = "can not find field,NoSuchFieldError";
            C12796a.m57643c("KeySetsUtils", str2);
            return null;
        } catch (NoSuchFieldException unused4) {
            str2 = "can not find field,NoSuchFieldException";
            C12796a.m57643c("KeySetsUtils", str2);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static Object m57790b(File file) {
        String str;
        try {
            Class<?> cls = Class.forName("android.content.pm.PackageParser");
            return cls.getDeclaredMethod("parsePackage", File.class, Integer.TYPE).invoke(cls.newInstance(), file, 0);
        } catch (ClassNotFoundException unused) {
            str = "can not get PackageParser,ClassNotFoundException";
            C12796a.m57643c("KeySetsUtils", str);
            return null;
        } catch (IllegalAccessException unused2) {
            str = "can not get PackageParser,IllegalAccessException";
            C12796a.m57643c("KeySetsUtils", str);
            return null;
        } catch (InstantiationException unused3) {
            str = "can not get PackageParser,InstantiationException";
            C12796a.m57643c("KeySetsUtils", str);
            return null;
        } catch (NoSuchMethodException unused4) {
            str = "can not get PackageParser,NoSuchMethodException";
            C12796a.m57643c("KeySetsUtils", str);
            return null;
        } catch (InvocationTargetException unused5) {
            str = "can not get PackageParser,InvocationTargetException";
            C12796a.m57643c("KeySetsUtils", str);
            return null;
        } catch (Exception e) {
            str = "can not get PackageParser," + e.getMessage();
            C12796a.m57643c("KeySetsUtils", str);
            return null;
        }
    }
}
