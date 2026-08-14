package com.nirvana.tools.jsoner;

import android.text.TextUtils;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.nirvana.tools.jsoner.b */
/* JADX INFO: loaded from: classes6.dex */
final class C17033b {

    /* JADX INFO: renamed from: a */
    String f62213a;

    /* JADX INFO: renamed from: b */
    final Class<?> f62214b;

    /* JADX INFO: renamed from: c */
    boolean f62215c;

    public C17033b(Field field) {
        JsonerTag jsonerTag = (JsonerTag) field.getAnnotation(JsonerTag.class);
        if (jsonerTag != null) {
            this.f62213a = jsonerTag.keyName();
            this.f62215c = jsonerTag.isExcluded();
        }
        if (TextUtils.isEmpty(this.f62213a)) {
            this.f62213a = field.getName();
        }
        this.f62214b = field.getType();
    }

    /* JADX INFO: renamed from: a */
    private static boolean m73392a(Class<?> cls) {
        return Integer.TYPE.equals(cls) || Integer.class.equals(cls) || int[].class.equals(cls) || Integer[].class.equals(cls) || Short.TYPE.equals(cls) || Short.class.equals(cls) || short[].class.equals(cls) || Short[].class.equals(cls) || Long.TYPE.equals(cls) || Long.class.equals(cls) || long[].class.equals(cls) || Long[].class.equals(cls) || Float.TYPE.equals(cls) || Float.class.equals(cls) || float[].class.equals(cls) || Float[].class.equals(cls) || Double.TYPE.equals(cls) || Double.class.equals(cls) || double[].class.equals(cls) || Double[].class.equals(cls);
    }

    /* JADX INFO: renamed from: b */
    private static boolean m73393b(Class<?> cls) {
        return String.class.equals(cls) || StringBuilder.class.equals(cls) || String[].class.equals(cls) || StringBuilder[].class.equals(cls) || StringBuffer.class.equals(cls) || CharSequence.class.equals(cls) || StringBuffer[].class.equals(cls) || CharSequence[].class.equals(cls);
    }

    /* JADX INFO: renamed from: c */
    private static boolean m73394c(Class<?> cls) {
        return Byte.TYPE.equals(cls) || Byte.class.equals(cls) || byte[].class.equals(cls) || Byte[].class.equals(cls) || Character.TYPE.equals(cls) || Character.class.equals(cls) || char[].class.equals(cls) || Character[].class.equals(cls);
    }

    /* JADX INFO: renamed from: d */
    private static boolean m73395d(Class<?> cls) {
        return Boolean.TYPE.equals(cls) || Boolean.class.equals(cls) || boolean[].class.equals(cls) || Boolean[].class.equals(cls);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m73396a() {
        return m73395d(this.f62214b) || m73394c(this.f62214b) || m73392a(this.f62214b) || m73393b(this.f62214b);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m73397b() {
        Class<?>[] interfaces = this.f62214b.getInterfaces();
        if (interfaces != null && interfaces.length > 0) {
            for (Class<?> cls : interfaces) {
                if (cls == Jsoner.class) {
                    return true;
                }
            }
        }
        return false;
    }
}
