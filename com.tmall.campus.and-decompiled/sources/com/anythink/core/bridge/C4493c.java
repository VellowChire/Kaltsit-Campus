package com.anythink.core.bridge;

import android.os.Bundle;
import android.util.Log;
import com.anythink.core.bridge.entity.AbstractC4495b;
import com.anythink.core.bridge.entity.DataField;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.bridge.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4493c {

    /* JADX INFO: renamed from: a */
    private static final String f10579a = "c";

    /* JADX INFO: renamed from: b */
    private static final Map<Class<?>, List<a>> f10580b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static Bundle m7545a(Object obj) {
        Bundle bundle = new Bundle();
        try {
            for (a aVar : m7548a(obj.getClass())) {
                try {
                    Object obj2 = aVar.f10581a.get(obj);
                    if (obj2 != null) {
                        String str = aVar.f10582b;
                        if (obj2 instanceof String) {
                            bundle.putString(str, (String) obj2);
                        } else if (obj2 instanceof String[]) {
                            bundle.putStringArray(str, (String[]) obj2);
                        } else if (obj2 instanceof Integer) {
                            bundle.putInt(str, ((Integer) obj2).intValue());
                        } else if (obj2 instanceof Boolean) {
                            bundle.putBoolean(str, ((Boolean) obj2).booleanValue());
                        } else if (obj2 instanceof Long) {
                            bundle.putLong(str, ((Long) obj2).longValue());
                        } else if (obj2 instanceof Double) {
                            bundle.putDouble(str, ((Double) obj2).doubleValue());
                        } else if (obj2 instanceof Float) {
                            bundle.putFloat(str, ((Float) obj2).floatValue());
                        } else if (obj2 instanceof Byte) {
                            bundle.putByte(str, ((Byte) obj2).byteValue());
                        } else if (obj2 instanceof Short) {
                            bundle.putShort(str, ((Short) obj2).shortValue());
                        } else if (obj2 instanceof AbstractC4495b) {
                            bundle.putBundle(str, m7545a(obj2));
                        } else {
                            Log.e(f10579a, "putToBundle() >>> unsupported type.");
                        }
                    }
                } catch (Throwable th) {
                    Log.e(f10579a, "toBundle() >>> field get failed.", th);
                }
            }
        } catch (Throwable unused) {
        }
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    private static <T extends AbstractC4495b> T m7546a(Bundle bundle, Class<T> cls) {
        Object objValueOf;
        try {
            T tNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            for (a aVar : m7548a((Class<?>) cls)) {
                String str = aVar.f10582b;
                Class<?> type = aVar.f10581a.getType();
                if (type == String.class) {
                    objValueOf = bundle.getString(str);
                } else if (type == String[].class) {
                    objValueOf = bundle.getStringArray(str);
                } else if (type == Integer.TYPE || type == Integer.class) {
                    objValueOf = Integer.valueOf(bundle.getInt(str));
                } else if (type == Boolean.TYPE || type == Boolean.class) {
                    objValueOf = Boolean.valueOf(bundle.getBoolean(str));
                } else if (type == Long.TYPE || type == Long.class) {
                    objValueOf = Long.valueOf(bundle.getLong(str));
                } else if (type == Double.TYPE || type == Double.class) {
                    objValueOf = Double.valueOf(bundle.getDouble(str));
                } else if (type == Float.TYPE || type == Float.class) {
                    objValueOf = Float.valueOf(bundle.getFloat(str));
                } else if (type == Byte.TYPE || type == Byte.class) {
                    objValueOf = Byte.valueOf(bundle.getByte(str));
                } else if (type == Short.TYPE || type == Short.class) {
                    objValueOf = Short.valueOf(bundle.getShort(str));
                } else if (type == Bundle.class) {
                    objValueOf = bundle.getBundle(str);
                } else {
                    Log.e(f10579a, "getFromBundle() >>> unsupported type.");
                    objValueOf = null;
                }
                if (objValueOf != null) {
                    try {
                        if (objValueOf instanceof Bundle) {
                            objValueOf = m7546a((Bundle) objValueOf, aVar.f10581a.getType());
                        }
                        aVar.f10581a.set(tNewInstance, objValueOf);
                    } catch (Throwable th) {
                        Log.e(f10579a, "parse() >>> field set failed.", th);
                    }
                }
            }
            return tNewInstance;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static List<a> m7548a(Class<?> cls) {
        List<a> list = f10580b.get(cls);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Field field : cls.getDeclaredFields()) {
            DataField dataField = (DataField) field.getAnnotation(DataField.class);
            if (dataField != null) {
                field.setAccessible(true);
                arrayList.add(new a(field, dataField.value()));
            }
        }
        f10580b.put(cls, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static void m7549a(Bundle bundle, String str, Object obj) {
        if (obj instanceof String) {
            bundle.putString(str, (String) obj);
            return;
        }
        if (obj instanceof String[]) {
            bundle.putStringArray(str, (String[]) obj);
            return;
        }
        if (obj instanceof Integer) {
            bundle.putInt(str, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Boolean) {
            bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Float) {
            bundle.putFloat(str, ((Float) obj).floatValue());
            return;
        }
        if (obj instanceof Byte) {
            bundle.putByte(str, ((Byte) obj).byteValue());
            return;
        }
        if (obj instanceof Short) {
            bundle.putShort(str, ((Short) obj).shortValue());
        } else if (obj instanceof AbstractC4495b) {
            bundle.putBundle(str, m7545a(obj));
        } else {
            Log.e(f10579a, "putToBundle() >>> unsupported type.");
        }
    }

    /* JADX INFO: renamed from: a */
    private static Object m7547a(Bundle bundle, String str, Class<?> cls) {
        if (cls == String.class) {
            return bundle.getString(str);
        }
        if (cls == String[].class) {
            return bundle.getStringArray(str);
        }
        if (cls == Integer.TYPE || cls == Integer.class) {
            return Integer.valueOf(bundle.getInt(str));
        }
        if (cls == Boolean.TYPE || cls == Boolean.class) {
            return Boolean.valueOf(bundle.getBoolean(str));
        }
        if (cls == Long.TYPE || cls == Long.class) {
            return Long.valueOf(bundle.getLong(str));
        }
        if (cls == Double.TYPE || cls == Double.class) {
            return Double.valueOf(bundle.getDouble(str));
        }
        if (cls == Float.TYPE || cls == Float.class) {
            return Float.valueOf(bundle.getFloat(str));
        }
        if (cls == Byte.TYPE || cls == Byte.class) {
            return Byte.valueOf(bundle.getByte(str));
        }
        if (cls == Short.TYPE || cls == Short.class) {
            return Short.valueOf(bundle.getShort(str));
        }
        if (cls == Bundle.class) {
            return bundle.getBundle(str);
        }
        Log.e(f10579a, "getFromBundle() >>> unsupported type.");
        return null;
    }

    /* JADX INFO: renamed from: com.anythink.core.bridge.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        final Field f10581a;

        /* JADX INFO: renamed from: b */
        final String f10582b;

        public a(Field field, String str) {
            this.f10581a = field;
            this.f10582b = str;
        }
    }
}
