package com.byazt.p550ns;

import androidx.collection.SimpleArrayMap;
import androidx.fragment.app.Fragment;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.byazt.ns.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 782, 16})
public class C9220vf {
    /* JADX INFO: renamed from: vf */
    public static void m43479vf(Class cls) {
        try {
            if (Fragment.class.getName().contains("support")) {
                ((SimpleArrayMap) m43478vf(Fragment.class, "sClassMap").get(null)).put(cls.getName(), cls);
                return;
            }
            Field fieldM43478vf = m43478vf(Fragment.class, "sClassMap");
            if (fieldM43478vf != null) {
                ((SimpleArrayMap) fieldM43478vf.get(null)).put(cls.getName(), cls);
                return;
            }
            Class clsM43477vf = m43477vf("androidx.fragment.app.FragmentFactory");
            if (clsM43477vf == null) {
                return;
            }
            Field fieldM43478vf2 = m43478vf(clsM43477vf, "sClassMap");
            if (fieldM43478vf2 != null) {
                ((SimpleArrayMap) fieldM43478vf2.get(null)).put(cls.getName(), cls);
                return;
            }
            Field fieldM43478vf3 = m43478vf(clsM43477vf, "sClassCacheMap");
            if (fieldM43478vf3 != null) {
                SimpleArrayMap simpleArrayMap = (SimpleArrayMap) fieldM43478vf3.get(null);
                SimpleArrayMap simpleArrayMap2 = new SimpleArrayMap();
                simpleArrayMap2.put(cls.getName(), cls);
                simpleArrayMap.put(cls.getClassLoader(), simpleArrayMap2);
            }
        } catch (Exception e) {
            C7565w.m32366vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static Field m43478vf(Class cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            return declaredField;
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static Class m43477vf(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
