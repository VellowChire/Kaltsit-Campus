package com.beizi.fusion;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.sl */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6583sl {
    /* JADX INFO: renamed from: a */
    public static boolean m24507a(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static List m24508b(Class cls) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, cls.getDeclaredFields());
        m24506a(arrayList, cls);
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m24509c(Class cls) {
        if (cls.isPrimitive() || String.class.isAssignableFrom(cls)) {
            return true;
        }
        return m24510d(cls);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m24510d(Class cls) {
        Object obj;
        try {
            obj = cls.getField("TYPE").get(null);
            Objects.requireNonNull(obj);
        } catch (Exception unused) {
        }
        return ((Class) obj).isPrimitive();
    }

    /* JADX INFO: renamed from: a */
    private static void m24506a(List list, Class cls) {
        Class superclass = cls.getSuperclass();
        if (superclass != null) {
            Field[] declaredFields = superclass.getDeclaredFields();
            if (declaredFields.length > 0) {
                Collections.addAll(list, declaredFields);
                m24506a(list, superclass);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m24505a(Object obj, Field field, Object obj2) {
        try {
            if (!Modifier.isPublic(field.getModifiers())) {
                field.setAccessible(true);
            }
            Class<?> type = field.getType();
            if (String.class.isAssignableFrom(type)) {
                field.set(obj, obj2 != null ? obj2.toString() : "");
            } else {
                field.set(obj, m24501a(type, obj2));
            }
        } catch (IllegalAccessException e) {
            e = e;
            AbstractC6556rm.m24193a(e);
        } catch (IllegalArgumentException e2) {
            e = e2;
            AbstractC6556rm.m24193a(e);
        } catch (NullPointerException e3) {
            e = e3;
            AbstractC6556rm.m24193a(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m24501a(Class cls, Object obj) {
        if (!Integer.TYPE.isAssignableFrom(cls) && !Integer.class.isAssignableFrom(cls)) {
            if (!Float.TYPE.isAssignableFrom(cls) && !Float.class.isAssignableFrom(cls)) {
                if (!Boolean.TYPE.isAssignableFrom(cls) && !Boolean.class.isAssignableFrom(cls)) {
                    if (!Double.TYPE.isAssignableFrom(cls) && !Double.class.isAssignableFrom(cls)) {
                        if (Long.TYPE.isAssignableFrom(cls) || Long.class.isAssignableFrom(cls)) {
                            return Long.valueOf(AbstractC6531qo.m24046j(obj.toString()));
                        }
                    } else {
                        return Double.valueOf(AbstractC6531qo.m24043g(obj.toString()));
                    }
                } else {
                    if (obj instanceof String) {
                        if (!Boolean.parseBoolean(obj.toString())) {
                            return Boolean.valueOf(AbstractC6531qo.m24045i(obj.toString()) > 0);
                        }
                    } else if (obj instanceof Integer) {
                        return Boolean.valueOf(AbstractC6531qo.m24045i(obj.toString()) > 0);
                    }
                }
                return obj;
            }
            return Float.valueOf(AbstractC6531qo.m24044h(obj.toString()));
        }
        return Integer.valueOf(AbstractC6531qo.m24045i(obj.toString()));
    }

    /* JADX INFO: renamed from: a */
    public static Object m24503a(Object obj, Field field) {
        try {
            if (!Modifier.isPublic(field.getModifiers())) {
                field.setAccessible(true);
            }
            return field.get(obj);
        } catch (IllegalAccessException e) {
            AbstractC6556rm.m24193a(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static List m24504a(Class cls) {
        try {
            return (List) cls.newInstance();
        } catch (IllegalAccessException | InstantiationException e) {
            AbstractC6556rm.m24193a(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m24502a(Class cls, JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            Constructor constructor = cls.getConstructor(JSONObject.class);
            constructor.setAccessible(true);
            return constructor.newInstance(jSONObject);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            AbstractC6556rm.m24193a(e);
            return null;
        }
    }
}
