package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.annotation.JSONField;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.JDKUtils;
import com.alibaba.fastjson2.util.JdbcSupport$DateReader;
import com.alibaba.fastjson2.util.JdbcSupport$TimeReader;
import com.alibaba.fastjson2.util.JdbcSupport$TimestampReader;
import com.alibaba.fastjson2.util.TypeUtils;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FieldReader<T> implements Comparable<FieldReader> {
    public final Object defaultValue;
    public final long features;
    public final Field field;
    public final Class fieldClass;
    public final boolean fieldClassSerializable;
    public final String fieldName;
    public final long fieldNameHash;
    public final long fieldNameHashLCase;
    public final long fieldOffset;
    public final Type fieldType;
    public final String format;
    public Class itemClass;
    public volatile ObjectReader itemReader;
    public Type itemType;
    public final Locale locale;
    public final Method method;
    public final boolean noneStaticMemberClass;
    public final int ordinal;
    public final boolean readOnly;
    public volatile ObjectReader reader;
    public volatile JSONPath referenceCache;

    public abstract void accept(T t, long j);

    public abstract void accept(T t, Object obj);

    public void acceptExtra(Object obj, String str, Object obj2) {
    }

    public ObjectReader getInitReader() {
        return null;
    }

    public abstract Object readFieldValue(JSONReader jSONReader);

    public abstract void readFieldValue(JSONReader jSONReader, T t);

    public FieldReader(String str, Type type, Class cls, int i, long j, String str2, Locale locale, Object obj, Method method, Field field) {
        Class<?> declaringClass;
        this.fieldName = str;
        this.fieldType = type;
        this.fieldClass = cls;
        boolean zIsNoneStaticMemberClass = false;
        this.fieldClassSerializable = cls != null && (cls.isPrimitive() || cls == String.class || cls == List.class || Serializable.class.isAssignableFrom(cls) || Modifier.isInterface(cls.getModifiers()));
        this.features = j;
        this.fieldNameHash = Fnv.hashCode64(str);
        this.fieldNameHashLCase = Fnv.hashCode64LCase(str);
        this.ordinal = i;
        this.format = str2;
        this.locale = locale;
        this.defaultValue = obj;
        this.method = method;
        this.field = field;
        this.readOnly = (field != null && Modifier.isFinal(field.getModifiers())) || (72057594037927936L & j) != 0;
        long jObjectFieldOffset = (field == null || (j & 36028797018963968L) != 0) ? -1L : JDKUtils.UNSAFE.objectFieldOffset(field);
        this.fieldOffset = jObjectFieldOffset;
        if (jObjectFieldOffset == -1 && field != null && method == null) {
            try {
                field.setAccessible(true);
            } catch (Throwable unused) {
            }
        }
        if (cls != null && !cls.isPrimitive() && cls != String.class && cls != List.class && cls != Map.class && !cls.isEnum()) {
            if (method != null) {
                declaringClass = method.getDeclaringClass();
            } else {
                declaringClass = field != null ? field.getDeclaringClass() : null;
            }
            zIsNoneStaticMemberClass = BeanUtils.isNoneStaticMemberClass(declaringClass, cls);
        }
        this.noneStaticMemberClass = zIsNoneStaticMemberClass;
    }

    public void acceptDefaultValue(T t) {
        Object obj = this.defaultValue;
        if (obj != null) {
            accept(t, obj);
        }
    }

    public ObjectReader getObjectReader(JSONReader jSONReader) {
        if (this.reader != null) {
            return this.reader;
        }
        ObjectReader objectReader = jSONReader.getObjectReader(this.fieldType);
        this.reader = objectReader;
        return objectReader;
    }

    public ObjectReader getObjectReader(JSONReader.Context context) {
        if (this.reader != null) {
            return this.reader;
        }
        ObjectReader objectReader = context.getObjectReader(this.fieldType);
        this.reader = objectReader;
        return objectReader;
    }

    public Type getItemType() {
        return this.itemType;
    }

    public String toString() {
        Member member = this.method;
        if (member == null) {
            member = this.field;
        }
        if (member != null) {
            return member.getName();
        }
        return this.fieldName;
    }

    public void addResolveTask(JSONReader jSONReader, Object obj, String str) {
        JSONPath jSONPathM1906of;
        if (this.referenceCache != null && this.referenceCache.toString().equals(str)) {
            jSONPathM1906of = this.referenceCache;
        } else {
            jSONPathM1906of = JSONPath.m1906of(str);
            this.referenceCache = jSONPathM1906of;
        }
        jSONReader.addResolveTask(this, obj, jSONPathM1906of);
    }

    @Override // java.lang.Comparable
    public int compareTo(FieldReader fieldReader) {
        Class<?> cls;
        Class<?> cls2;
        Class<?> declaringClass;
        Class<?> declaringClass2;
        int iCompareTo = this.fieldName.compareTo(fieldReader.fieldName);
        if (iCompareTo != 0) {
            int i = this.ordinal;
            int i2 = fieldReader.ordinal;
            if (i < i2) {
                return -1;
            }
            if (i > i2) {
                return 1;
            }
            return iCompareTo;
        }
        int i3 = isReadOnly() == fieldReader.isReadOnly() ? 0 : isReadOnly() ? 1 : -1;
        if (i3 != 0) {
            return i3;
        }
        Member member = this.field;
        if (member == null) {
            member = this.method;
        }
        Member member2 = fieldReader.field;
        if (member2 == null) {
            member2 = fieldReader.method;
        }
        if (member != null && member2 != null && member.getClass() != member2.getClass() && (declaringClass2 = member.getDeclaringClass()) != (declaringClass = member2.getDeclaringClass())) {
            if (declaringClass2.isAssignableFrom(declaringClass)) {
                return 1;
            }
            if (declaringClass.isAssignableFrom(declaringClass2)) {
                return -1;
            }
        }
        Field field = this.field;
        if (field != null && fieldReader.field != null) {
            Class<?> declaringClass3 = field.getDeclaringClass();
            Class<?> declaringClass4 = fieldReader.field.getDeclaringClass();
            for (Class<? super Object> superclass = declaringClass3.getSuperclass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                if (superclass == declaringClass4) {
                    return 1;
                }
            }
            do {
                declaringClass4 = declaringClass4.getSuperclass();
                if (declaringClass4 == null || declaringClass4 == Object.class) {
                }
            } while (declaringClass4 != declaringClass3);
            return -1;
        }
        Method method = this.method;
        if (method != null && fieldReader.method != null) {
            Class<?> declaringClass5 = method.getDeclaringClass();
            Class<?> declaringClass6 = fieldReader.method.getDeclaringClass();
            for (Class<? super Object> superclass2 = declaringClass5.getSuperclass(); superclass2 != null && superclass2 != Object.class; superclass2 = superclass2.getSuperclass()) {
                if (superclass2 == declaringClass6) {
                    return -1;
                }
            }
            do {
                declaringClass6 = declaringClass6.getSuperclass();
                if (declaringClass6 == null || declaringClass6 == Object.class) {
                    Class<?>[] parameterTypes = this.method.getParameterTypes();
                    Class<?>[] parameterTypes2 = fieldReader.method.getParameterTypes();
                    if (parameterTypes.length == 1 && parameterTypes2.length == 1 && (cls = parameterTypes[0]) != (cls2 = parameterTypes2[0])) {
                        if (cls.isAssignableFrom(cls2)) {
                            return 1;
                        }
                        if (cls2.isAssignableFrom(cls)) {
                            return -1;
                        }
                        if (cls.isEnum() && (cls2 == Integer.class || cls2 == Integer.TYPE)) {
                            return 1;
                        }
                        if (cls2.isEnum() && (cls == Integer.class || cls == Integer.TYPE)) {
                            return -1;
                        }
                        JSONField jSONField = (JSONField) BeanUtils.findAnnotation(this.method, JSONField.class);
                        JSONField jSONField2 = (JSONField) BeanUtils.findAnnotation(fieldReader.method, JSONField.class);
                        if (jSONField != null && jSONField2 == null) {
                            return -1;
                        }
                        if (jSONField == null && jSONField2 != null) {
                            return 1;
                        }
                    }
                    String name = this.method.getName();
                    String name2 = fieldReader.method.getName();
                    if (!name.equals(name2)) {
                        String str = BeanUtils.setterName(name, (String) null);
                        String str2 = BeanUtils.setterName(name2, (String) null);
                        if (this.fieldName.equals(str) && !fieldReader.fieldName.equals(str2)) {
                            return 1;
                        }
                        if (fieldReader.fieldName.equals(str2) && !this.fieldName.equals(str)) {
                            return -1;
                        }
                    }
                }
            } while (declaringClass6 != declaringClass5);
            return 1;
        }
        ObjectReader initReader = getInitReader();
        ObjectReader initReader2 = fieldReader.getInitReader();
        if (initReader != null && initReader2 == null) {
            return -1;
        }
        if (initReader == null && initReader2 != null) {
            return 1;
        }
        Class cls3 = this.fieldClass;
        Class cls4 = fieldReader.fieldClass;
        boolean zIsPrimitive = cls3.isPrimitive();
        boolean zIsPrimitive2 = cls4.isPrimitive();
        if (zIsPrimitive && !zIsPrimitive2) {
            return -1;
        }
        if (!zIsPrimitive && zIsPrimitive2) {
            return 1;
        }
        boolean zStartsWith = cls3.getName().startsWith("java.", 0);
        boolean zStartsWith2 = cls4.getName().startsWith("java.", 0);
        if (zStartsWith && !zStartsWith2) {
            return -1;
        }
        if (zStartsWith || !zStartsWith2) {
            return i3;
        }
        return 1;
    }

    public boolean isUnwrapped() {
        return (this.features & 562949953421312L) != 0;
    }

    public void addResolveTask(JSONReader jSONReader, List list, int i, String str) {
        jSONReader.addResolveTask(list, i, JSONPath.m1906of(str));
    }

    public void readFieldValueJSONB(JSONReader jSONReader, T t) {
        readFieldValue(jSONReader, t);
    }

    public boolean supportAcceptType(Class cls) {
        return this.fieldClass == cls;
    }

    public void accept(T t, int i) {
        accept(t, Integer.valueOf(i));
    }

    public void accept(T t, char c) {
        accept(t, Character.valueOf(c));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void acceptAny(T t, Object obj, long j) {
        JSONReader.Feature[] featureArr;
        Class cls;
        Function typeConvert;
        ObjectReaderProvider objectReaderProvider = JSONFactory.defaultObjectReaderProvider;
        boolean z = true;
        if (obj != null) {
            Class<?> cls2 = obj.getClass();
            if (!supportAcceptType(cls2)) {
                if (cls2 == String.class) {
                    if (this.fieldClass == Date.class) {
                        z = false;
                    }
                } else if (cls2 == Integer.class && (((cls = this.fieldClass) == Boolean.TYPE || cls == Boolean.class) && (JSONReader.Feature.NonZeroNumberCastToBooleanAsTrue.mask & j) != 0)) {
                    obj = Boolean.valueOf(((Integer) obj).intValue() != 0);
                }
                Class<?> cls3 = this.fieldClass;
                if (cls2 != cls3 && z && (typeConvert = objectReaderProvider.getTypeConvert(cls2, cls3)) != 0) {
                    obj = typeConvert.apply(obj);
                }
            }
        }
        if (obj != null && this.fieldType != obj.getClass()) {
            if (obj instanceof JSONObject) {
                JSONReader.Feature feature = JSONReader.Feature.SupportSmartMatch;
                if ((j & feature.mask) != 0) {
                    featureArr = new JSONReader.Feature[]{feature};
                } else {
                    featureArr = new JSONReader.Feature[0];
                }
                obj = ((JSONObject) obj).m1905to(this.fieldType, featureArr);
            } else if (obj instanceof JSONArray) {
                obj = ((JSONArray) obj).m1895to(this.fieldType);
            } else if (j == 0 && !this.fieldClass.isInstance(obj) && this.format == null) {
                ObjectReader initReader = getInitReader();
                if (initReader != null) {
                    obj = initReader.readObject(JSONReader.m1908of(JSON.toJSONString(obj)), null, null, j);
                } else {
                    obj = TypeUtils.cast(obj, (Class<Object>) this.fieldClass, objectReaderProvider);
                }
            } else if (z) {
                JSONReader jSONReaderM1909of = JSONReader.m1909of(JSON.toJSONString(obj), JSONFactory.createReadContext(j));
                try {
                    Object object = getObjectReader(jSONReaderM1909of).readObject(jSONReaderM1909of, null, this.fieldName, j);
                    if (jSONReaderM1909of != null) {
                        jSONReaderM1909of.close();
                    }
                    obj = object;
                } catch (Throwable th) {
                    if (jSONReaderM1909of != null) {
                        try {
                            jSONReaderM1909of.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        }
        accept(t, obj);
    }

    public boolean isReadOnly() {
        return this.readOnly;
    }

    public void processExtra(JSONReader jSONReader, Object obj) {
        jSONReader.skipValue();
    }

    public ObjectReader getItemObjectReader(JSONReader.Context context) {
        if (this.itemReader != null) {
            return this.itemReader;
        }
        ObjectReader objectReader = context.getObjectReader(this.itemType);
        this.itemReader = objectReader;
        return objectReader;
    }

    public ObjectReader getObjectReader(ObjectReaderProvider objectReaderProvider) {
        if (this.reader != null) {
            return this.reader;
        }
        ObjectReader objectReader = objectReaderProvider.getObjectReader(this.fieldType, (this.features & JSONReader.Feature.FieldBased.mask) != 0);
        this.reader = objectReader;
        return objectReader;
    }

    public static ObjectReader createFormattedObjectReader(Type type, Class cls, String str, Locale locale) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        String typeName = TypeUtils.getTypeName(type);
        typeName.hashCode();
        switch (typeName) {
            case "byte[]":
            case "[B":
                return new ObjectReaderImplInt8Array(str);
            case "java.sql.Date":
                return new JdbcSupport$DateReader(str, locale);
            case "java.sql.Time":
                return new JdbcSupport$TimeReader(str, locale);
            case "java.sql.Timestamp":
                return new JdbcSupport$TimestampReader(str, locale);
            default:
                if (Calendar.class.isAssignableFrom(cls)) {
                    return ObjectReaderImplCalendar.m1917of(str, locale);
                }
                if (cls == Date.class) {
                    return ObjectReaderImplDate.m1918of(str, locale);
                }
                return null;
        }
    }
}
