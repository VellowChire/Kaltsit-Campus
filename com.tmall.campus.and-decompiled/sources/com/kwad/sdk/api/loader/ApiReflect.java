package com.kwad.sdk.api.loader;

import androidx.annotation.Nullable;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class ApiReflect {
    private final Class<?> aHG;
    private final Object aHH;

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.ApiReflect$b */
    public static class C14404b {
        private C14404b() {
        }
    }

    public static class ReflectException extends RuntimeException {
        private static final long serialVersionUID = -6213149635297151442L;

        public ReflectException(String str) {
            super(str);
        }

        public ReflectException(String str, Throwable th) {
            super(str, th);
        }

        public ReflectException() {
        }

        public ReflectException(Throwable th) {
            super(th);
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.ApiReflect$a */
    public static class C14403a {
        private static final Method aHI;
        private static final Method aHJ;
        private static final Method aHK;
        private static final Method aHL;
        private static final Method aHM;
        private static final Method aHN;
        private static final Method aHO;
        private static final Method aHP;
        private static final Method aHQ;
        private static final Method aHR;
        private static final Method aHS;
        private static final Method aHT;
        private static final Method aHU;
        private static final Method aHV;

        static {
            try {
                aHI = Class.class.getDeclaredMethod("forName", String.class);
                aHJ = Class.class.getDeclaredMethod("forName", String.class, Boolean.TYPE, ClassLoader.class);
                aHK = Class.class.getDeclaredMethod("getDeclaredField", String.class);
                aHL = Class.class.getDeclaredMethod("getDeclaredFields", new Class[0]);
                aHM = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
                aHN = Class.class.getDeclaredMethod("getDeclaredMethods", new Class[0]);
                aHO = Class.class.getDeclaredMethod("getDeclaredConstructor", Class[].class);
                aHP = Class.class.getDeclaredMethod("getDeclaredConstructors", new Class[0]);
                aHQ = Class.class.getDeclaredMethod("getField", String.class);
                aHR = Class.class.getDeclaredMethod("getFields", new Class[0]);
                aHS = Class.class.getDeclaredMethod("getMethod", String.class, Class[].class);
                aHT = Class.class.getDeclaredMethod("getMethods", new Class[0]);
                aHU = Class.class.getDeclaredMethod("getConstructor", Class[].class);
                aHV = Class.class.getDeclaredMethod("getConstructors", new Class[0]);
            } catch (NoSuchMethodException e) {
                throw new ReflectException(e);
            }
        }

        public static Class forName(String str) throws ClassNotFoundException {
            try {
                return (Class) aHI.invoke(null, str);
            } catch (Exception e) {
                ClassNotFoundException classNotFoundException = new ClassNotFoundException();
                classNotFoundException.initCause(e);
                throw classNotFoundException;
            }
        }

        /* JADX INFO: renamed from: a */
        public static Field m66410a(Class cls, String str) throws NoSuchFieldException {
            try {
                return (Field) aHK.invoke(cls, str);
            } catch (Exception e) {
                NoSuchFieldException noSuchFieldException = new NoSuchFieldException();
                noSuchFieldException.initCause(e);
                throw noSuchFieldException;
            }
        }

        /* JADX INFO: renamed from: b */
        public static Field m66411b(Class cls, String str) throws NoSuchFieldException {
            try {
                return (Field) aHQ.invoke(cls, str);
            } catch (Exception e) {
                NoSuchFieldException noSuchFieldException = new NoSuchFieldException();
                noSuchFieldException.initCause(e);
                throw noSuchFieldException;
            }
        }

        /* JADX INFO: renamed from: c */
        public static Method m66412c(Class cls, String str, Class<?>... clsArr) throws NoSuchMethodException {
            try {
                return (Method) aHM.invoke(cls, str, clsArr);
            } catch (Exception e) {
                NoSuchMethodException noSuchMethodException = new NoSuchMethodException();
                noSuchMethodException.initCause(e);
                throw noSuchMethodException;
            }
        }

        /* JADX INFO: renamed from: d */
        public static Method m66414d(Class cls, String str, Class<?>... clsArr) throws NoSuchMethodException {
            try {
                return (Method) aHS.invoke(cls, str, clsArr);
            } catch (Exception e) {
                NoSuchMethodException noSuchMethodException = new NoSuchMethodException();
                noSuchMethodException.initCause(e);
                throw noSuchMethodException;
            }
        }

        /* JADX INFO: renamed from: c */
        public static Method[] m66413c(Class cls) {
            try {
                return (Method[]) aHN.invoke(cls, new Object[0]);
            } catch (Exception e) {
                throw new ReflectException(e);
            }
        }

        /* JADX INFO: renamed from: d */
        public static Method[] m66415d(Class cls) {
            try {
                return (Method[]) aHT.invoke(cls, new Object[0]);
            } catch (Exception e) {
                throw new ReflectException(e);
            }
        }

        /* JADX INFO: renamed from: a */
        public static Constructor m66409a(Class cls, Class<?>... clsArr) throws NoSuchMethodException {
            try {
                return (Constructor) aHO.invoke(cls, clsArr);
            } catch (Exception e) {
                NoSuchMethodException noSuchMethodException = new NoSuchMethodException();
                noSuchMethodException.initCause(e);
                throw noSuchMethodException;
            }
        }

        /* JADX INFO: renamed from: e */
        public static Constructor[] m66416e(Class cls) {
            try {
                return (Constructor[]) aHP.invoke(cls, new Object[0]);
            } catch (Exception e) {
                throw new ReflectException(e);
            }
        }
    }

    /* JADX INFO: renamed from: cW */
    public static ApiReflect m66398cW(String str) {
        return m66386a(forName(str));
    }

    /* JADX INFO: renamed from: a */
    public static ApiReflect m66386a(Class<?> cls) {
        return new ApiReflect(cls);
    }

    /* JADX INFO: renamed from: k */
    public static ApiReflect m66402k(Object obj) {
        return new ApiReflect(obj == null ? Object.class : obj.getClass(), obj);
    }

    /* JADX INFO: renamed from: a */
    private static ApiReflect m66387a(Class<?> cls, Object obj) {
        return new ApiReflect(cls, obj);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static <T extends AccessibleObject> T m66390a(T t) {
        if (t == null) {
            return null;
        }
        if (t instanceof Member) {
            Member member = (Member) t;
            if (Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(member.getDeclaringClass().getModifiers())) {
                return t;
            }
        }
        if (!t.isAccessible()) {
            t.setAccessible(true);
        }
        return t;
    }

    private ApiReflect(Class<?> cls) {
        this(cls, cls);
    }

    private ApiReflect(Class<?> cls, Object obj) {
        this.aHG = cls;
        this.aHH = obj;
    }

    public final <T> T get() {
        return (T) this.aHH;
    }

    /* JADX INFO: renamed from: b */
    public final ApiReflect m66407b(String str, Object obj) {
        try {
            Field fieldM66400cY = m66400cY(str);
            if ((fieldM66400cY.getModifiers() & 16) == 16) {
                try {
                    Field fieldM66410a = C14403a.m66410a(Field.class, "modifiers");
                    fieldM66410a.setAccessible(true);
                    fieldM66410a.setInt(fieldM66400cY, fieldM66400cY.getModifiers() & (-17));
                } catch (NoSuchFieldException unused) {
                }
            }
            fieldM66400cY.set(this.aHH, m66403l(obj));
            return this;
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    public final <T> T get(String str) {
        return (T) m66399cX(str).get();
    }

    /* JADX INFO: renamed from: cX */
    private ApiReflect m66399cX(String str) {
        try {
            Field fieldM66400cY = m66400cY(str);
            return m66387a(fieldM66400cY.getType(), fieldM66400cY.get(this.aHH));
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    /* JADX INFO: renamed from: cY */
    private Field m66400cY(String str) {
        Class<?> clsType = type();
        try {
            return (Field) m66390a(C14403a.m66411b(clsType, str));
        } catch (NoSuchFieldException e) {
            do {
                try {
                    return (Field) m66390a(C14403a.m66410a(clsType, str));
                } catch (NoSuchFieldException unused) {
                    clsType = clsType.getSuperclass();
                    if (clsType == null) {
                        throw new ReflectException(e);
                    }
                }
            } while (clsType == null);
            throw new ReflectException(e);
        }
    }

    /* JADX INFO: renamed from: cZ */
    public final ApiReflect m66408cZ(String str) {
        return m66401h(str, new Object[0]);
    }

    /* JADX INFO: renamed from: h */
    private ApiReflect m66401h(String str, Object... objArr) {
        return m66405a(str, m66397c(objArr), objArr);
    }

    /* JADX INFO: renamed from: a */
    public final ApiReflect m66405a(String str, Class<?>[] clsArr, Object... objArr) {
        try {
            try {
                return m66389a(m66391a(str, clsArr), this.aHH, objArr);
            } catch (NoSuchMethodException unused) {
                return m66389a(m66396b(str, clsArr), this.aHH, objArr);
            }
        } catch (NoSuchMethodException e) {
            throw new ReflectException(e);
        }
    }

    /* JADX INFO: renamed from: a */
    private Method m66391a(String str, Class<?>[] clsArr) throws NoSuchMethodException {
        Class<?> clsType = type();
        try {
            return C14403a.m66414d(clsType, str, clsArr);
        } catch (NoSuchMethodException unused) {
            do {
                try {
                    return C14403a.m66412c(clsType, str, clsArr);
                } catch (NoSuchMethodException unused2) {
                    clsType = clsType.getSuperclass();
                }
            } while (clsType != null);
            throw new NoSuchMethodException();
        }
    }

    /* JADX INFO: renamed from: b */
    private Method m66396b(String str, Class<?>[] clsArr) throws NoSuchMethodException {
        Class<?> clsType = type();
        for (Method method : C14403a.m66415d(clsType)) {
            if (m66392a(method, str, clsArr)) {
                return method;
            }
        }
        do {
            for (Method method2 : C14403a.m66413c(clsType)) {
                if (m66392a(method2, str, clsArr)) {
                    return method2;
                }
            }
            clsType = clsType.getSuperclass();
        } while (clsType != null);
        throw new NoSuchMethodException("No similar method " + str + " with params " + Arrays.toString(clsArr) + " could be found on type " + type() + ".");
    }

    /* JADX INFO: renamed from: a */
    private boolean m66392a(Method method, String str, Class<?>[] clsArr) {
        return method.getName().equals(str) && m66393a(method.getParameterTypes(), clsArr);
    }

    /* JADX INFO: renamed from: HC */
    public final ApiReflect m66404HC() {
        return m66394b(new Object[0]);
    }

    /* JADX INFO: renamed from: b */
    private ApiReflect m66394b(Object... objArr) {
        return m66406a(m66397c(objArr), objArr);
    }

    /* JADX INFO: renamed from: a */
    public final ApiReflect m66406a(Class<?>[] clsArr, Object... objArr) {
        try {
            return m66388a((Constructor<?>) C14403a.m66409a(type(), clsArr), objArr);
        } catch (NoSuchMethodException e) {
            for (Constructor constructor : C14403a.m66416e(type())) {
                if (m66393a(constructor.getParameterTypes(), clsArr)) {
                    return m66388a((Constructor<?>) constructor, objArr);
                }
            }
            throw new ReflectException(e);
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m66393a(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i = 0; i < clsArr2.length; i++) {
            if (clsArr2[i] != C14404b.class && !m66395b(clsArr[i]).isAssignableFrom(m66395b(clsArr2[i]))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.aHH.hashCode();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ApiReflect) {
            return this.aHH.equals(((ApiReflect) obj).get());
        }
        return false;
    }

    public final String toString() {
        return String.valueOf(this.aHH);
    }

    /* JADX INFO: renamed from: a */
    private static ApiReflect m66388a(Constructor<?> constructor, Object... objArr) {
        try {
            return m66387a(constructor.getDeclaringClass(), ((Constructor) m66390a(constructor)).newInstance(objArr));
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    /* JADX INFO: renamed from: a */
    private static ApiReflect m66389a(Method method, Object obj, Object... objArr) {
        try {
            m66390a(method);
            if (method.getReturnType() == Void.TYPE) {
                method.invoke(obj, objArr);
                return m66402k(obj);
            }
            return m66402k(method.invoke(obj, objArr));
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    /* JADX INFO: renamed from: l */
    private static Object m66403l(Object obj) {
        return obj instanceof ApiReflect ? ((ApiReflect) obj).get() : obj;
    }

    /* JADX INFO: renamed from: c */
    private static Class<?>[] m66397c(Object... objArr) {
        if (objArr == null) {
            return new Class[0];
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            clsArr[i] = obj == null ? C14404b.class : obj.getClass();
        }
        return clsArr;
    }

    private static Class<?> forName(String str) {
        try {
            return C14403a.forName(str);
        } catch (Exception e) {
            throw new ReflectException(e);
        }
    }

    private Class<?> type() {
        return this.aHG;
    }

    /* JADX INFO: renamed from: b */
    private static Class<?> m66395b(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        if (!cls.isPrimitive()) {
            return cls;
        }
        if (Boolean.TYPE == cls) {
            return Boolean.class;
        }
        if (Integer.TYPE == cls) {
            return Integer.class;
        }
        if (Long.TYPE == cls) {
            return Long.class;
        }
        if (Short.TYPE == cls) {
            return Short.class;
        }
        if (Byte.TYPE == cls) {
            return Byte.class;
        }
        if (Double.TYPE == cls) {
            return Double.class;
        }
        if (Float.TYPE == cls) {
            return Float.class;
        }
        if (Character.TYPE == cls) {
            return Character.class;
        }
        return Void.TYPE == cls ? Void.class : cls;
    }
}
