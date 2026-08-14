package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.codec.BeanInfo;
import com.alibaba.fastjson2.codec.FieldInfo;
import com.alibaba.fastjson2.filter.Filter;
import com.alibaba.fastjson2.function.Consumer;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.function.ToIntFunction;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.writer.ObjectWriterProvider;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectWriterCreator {
    public static final ObjectWriterCreator INSTANCE = new ObjectWriterCreator();

    public ObjectWriter createObjectWriter(Class cls, FieldWriter... fieldWriterArr) {
        return createObjectWriter(cls, 0L, fieldWriterArr);
    }

    public ObjectWriter createObjectWriter(Class cls, long j, FieldWriter... fieldWriterArr) {
        if (fieldWriterArr.length == 0) {
            return createObjectWriter(cls, j, JSONFactory.defaultObjectWriterProvider);
        }
        if (cls != null) {
            String name = cls.getName();
            if ("com.google.common.collect.AbstractMapBasedMultimap$RandomAccessWrappedList".equals(name) || "com.google.common.collect.AbstractMapBasedMultimap$WrappedSet".equals(name)) {
                return new ObjectWriterAdapter(cls, null, null, j, Arrays.asList(fieldWriterArr));
            }
        }
        switch (fieldWriterArr.length) {
            case 1:
                if ((fieldWriterArr[0].features & 281474976710656L) == 0) {
                    return new ObjectWriter1(cls, null, null, j, Arrays.asList(fieldWriterArr));
                }
                return new ObjectWriterAdapter(cls, null, null, j, Arrays.asList(fieldWriterArr));
            case 2:
                return new ObjectWriter2(cls, null, null, j, Arrays.asList(fieldWriterArr));
            case 3:
                return new ObjectWriter3(cls, null, null, j, Arrays.asList(fieldWriterArr));
            case 4:
                return new ObjectWriter4(cls, null, null, j, Arrays.asList(fieldWriterArr));
            case 5:
                return new ObjectWriter5(cls, null, null, j, Arrays.asList(fieldWriterArr));
            case 6:
                return new ObjectWriter6(cls, null, null, j, Arrays.asList(fieldWriterArr));
            case 7:
                return new ObjectWriter7(cls, null, null, j, Arrays.asList(fieldWriterArr));
            case 8:
                return new ObjectWriter8(cls, null, null, j, Arrays.asList(fieldWriterArr));
            case 9:
                return new ObjectWriter9(cls, null, null, j, Arrays.asList(fieldWriterArr));
            case 10:
                return new ObjectWriter10(cls, null, null, j, Arrays.asList(fieldWriterArr));
            case 11:
                return new ObjectWriter11(cls, null, null, j, Arrays.asList(fieldWriterArr));
            case 12:
                return new ObjectWriter12(cls, null, null, j, Arrays.asList(fieldWriterArr));
            default:
                return new ObjectWriterAdapter(cls, null, null, j, Arrays.asList(fieldWriterArr));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.alibaba.fastjson2.writer.ObjectWriter] */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.alibaba.fastjson2.writer.ObjectWriterCreator] */
    /* JADX WARN: Type inference failed for: r5v12, types: [com.alibaba.fastjson2.writer.ObjectWriterImplMap] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [com.alibaba.fastjson2.writer.ObjectWriterProvider$VoidObjectWriter] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FieldWriter creteFieldWriter(Class cls, long j, ObjectWriterProvider objectWriterProvider, BeanInfo beanInfo, FieldInfo fieldInfo, Field field) {
        String name;
        ?? M1938of;
        String str;
        Class<?> cls2;
        ObjectWriter objectWriter;
        Class<?> cls3;
        String[] strArr;
        fieldInfo.features = j;
        objectWriterProvider.getFieldInfo(beanInfo, fieldInfo, cls, field);
        ObjectWriter objectWriter2 = null;
        if (fieldInfo.ignore) {
            return null;
        }
        String str2 = fieldInfo.fieldName;
        if (str2 == null || str2.isEmpty()) {
            name = field.getName();
            String str3 = beanInfo.namingStrategy;
            if (str3 != null) {
                name = BeanUtils.fieldName(name, str3);
            }
        } else {
            name = fieldInfo.fieldName;
        }
        if (beanInfo.orders != null) {
            int i = 0;
            boolean z = false;
            while (true) {
                strArr = beanInfo.orders;
                if (i >= strArr.length) {
                    break;
                }
                if (name.equals(strArr[i])) {
                    fieldInfo.ordinal = i;
                    z = true;
                }
                i++;
            }
            if (!z && fieldInfo.ordinal == 0) {
                fieldInfo.ordinal = strArr.length;
            }
        }
        String[] strArr2 = beanInfo.includes;
        if (strArr2 != null && strArr2.length > 0) {
            for (String str4 : strArr2) {
                if (!str4.equals(name)) {
                }
            }
            return null;
        }
        Class<?> cls4 = fieldInfo.writeUsing;
        if (cls4 != null) {
            try {
                Constructor<?> declaredConstructor = cls4.getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                M1938of = (ObjectWriter) declaredConstructor.newInstance(new Object[0]);
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                throw new JSONException("create writeUsing Writer error", e);
            }
        } else {
            M1938of = 0;
        }
        try {
            field.setAccessible(true);
        } catch (Throwable unused) {
        }
        if (M1938of == 0 && fieldInfo.fieldClassMixIn) {
            M1938of = ObjectWriterProvider.VoidObjectWriter.INSTANCE;
        }
        if (M1938of == 0) {
            Class<?> type = field.getType();
            if (type == Date.class) {
                ObjectWriter objectWriter3 = objectWriterProvider.cache.get(type);
                if (objectWriter3 != ObjectWriterImplDate.INSTANCE) {
                    M1938of = objectWriter3;
                }
            } else if (Map.class.isAssignableFrom(type) && ((cls2 = fieldInfo.keyUsing) != null || fieldInfo.valueUsing != null)) {
                if (cls2 != null) {
                    try {
                        Constructor<?> declaredConstructor2 = cls2.getDeclaredConstructor(new Class[0]);
                        declaredConstructor2.setAccessible(true);
                        objectWriter = (ObjectWriter) declaredConstructor2.newInstance(new Object[0]);
                    } catch (Exception unused2) {
                        objectWriter = null;
                    }
                    cls3 = fieldInfo.valueUsing;
                    if (cls3 != null) {
                        try {
                            Constructor<?> declaredConstructor3 = cls3.getDeclaredConstructor(new Class[0]);
                            declaredConstructor3.setAccessible(true);
                            objectWriter2 = (ObjectWriter) declaredConstructor3.newInstance(new Object[0]);
                        } catch (Exception unused3) {
                        }
                    }
                    if (objectWriter == null || objectWriter2 != null) {
                        M1938of = ObjectWriterImplMap.m1938of(field.getType(), type);
                        M1938of.keyWriter = objectWriter;
                        M1938of.valueWriter = objectWriter2;
                    }
                } else {
                    objectWriter = null;
                    cls3 = fieldInfo.valueUsing;
                    if (cls3 != null) {
                    }
                    if (objectWriter == null) {
                        M1938of = ObjectWriterImplMap.m1938of(field.getType(), type);
                        M1938of.keyWriter = objectWriter;
                        M1938of.valueWriter = objectWriter2;
                    }
                }
            }
        }
        ?? r10 = M1938of;
        String str5 = fieldInfo.format;
        return createFieldWriter(objectWriterProvider, name, fieldInfo.ordinal, fieldInfo.features, (str5 != null || (str = beanInfo.format) == null) ? str5 : str, fieldInfo.label, field, r10);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ObjectWriter createObjectWriter(final Class cls, long j, final ObjectWriterProvider objectWriterProvider) {
        int i;
        ArrayList arrayList;
        ObjectWriterAdapter objectWriterAdapter;
        final BeanInfo beanInfo = new BeanInfo();
        objectWriterProvider.getBeanInfo(beanInfo, cls);
        Class cls2 = beanInfo.serializer;
        if (cls2 != null && ObjectWriter.class.isAssignableFrom(cls2)) {
            try {
                return (ObjectWriter) beanInfo.serializer.newInstance();
            } catch (IllegalAccessException | InstantiationException e) {
                throw new JSONException("create serializer error", e);
            }
        }
        long j2 = beanInfo.writerFeatures;
        if (beanInfo.seeAlso != null) {
            j2 &= ~JSONWriter.Feature.WriteClassName.mask;
        }
        final long j3 = (j | j2) & (~JSONWriter.Feature.BeanToArray.mask);
        boolean z = (JSONWriter.Feature.FieldBased.mask & j3) != 0;
        boolean z2 = (z && cls.isInterface()) ? false : z;
        final FieldInfo fieldInfo = new FieldInfo();
        if (z2) {
            final TreeMap treeMap = new TreeMap();
            BeanUtils.declaredFields(cls, new Consumer() { // from class: com.alibaba.fastjson2.writer.ObjectWriterCreator$$ExternalSyntheticLambda0
                @Override // com.alibaba.fastjson2.function.Consumer
                public final void accept(Object obj) {
                    this.f$0.lambda$createObjectWriter$0(fieldInfo, cls, j3, objectWriterProvider, beanInfo, treeMap, (Field) obj);
                }
            });
            arrayList = new ArrayList(treeMap.values());
            i = 0;
        } else {
            final TreeMap treeMap2 = new TreeMap();
            i = 0;
            BeanUtils.declaredFields(cls, new Consumer() { // from class: com.alibaba.fastjson2.writer.ObjectWriterCreator$$ExternalSyntheticLambda1
                @Override // com.alibaba.fastjson2.function.Consumer
                public final void accept(Object obj) {
                    this.f$0.lambda$createObjectWriter$1(fieldInfo, cls, j3, objectWriterProvider, beanInfo, treeMap2, (Field) obj);
                }
            });
            BeanUtils.getters(cls, objectWriterProvider.getMixIn(cls), beanInfo.f79101kotlin, new Consumer() { // from class: com.alibaba.fastjson2.writer.ObjectWriterCreator$$ExternalSyntheticLambda2
                @Override // com.alibaba.fastjson2.function.Consumer
                public final void accept(Object obj) {
                    this.f$0.lambda$createObjectWriter$2(fieldInfo, j3, beanInfo, objectWriterProvider, cls, treeMap2, (Method) obj);
                }
            });
            arrayList = new ArrayList(treeMap2.values());
        }
        long j4 = j | beanInfo.writerFeatures;
        if (!z2 && Throwable.class.isAssignableFrom(cls)) {
            return new ObjectWriterException(cls, j4, arrayList);
        }
        handleIgnores(beanInfo, arrayList);
        if (beanInfo.alphabetic) {
            Collections.sort(arrayList);
        }
        String name = cls.getName();
        if (!"com.google.common.collect.AbstractMapBasedMultimap$RandomAccessWrappedList".equals(name) && !"com.google.common.collect.AbstractMapBasedMultimap$WrappedSet".equals(name)) {
            switch (arrayList.size()) {
                case 1:
                    if ((arrayList.get(i).features & 281474976710656L) == 0) {
                        objectWriterAdapter = new ObjectWriter1(cls, beanInfo.typeKey, beanInfo.typeName, j4, arrayList);
                        break;
                    }
                    break;
                case 2:
                    objectWriterAdapter = new ObjectWriter2(cls, beanInfo.typeKey, beanInfo.typeName, j4, arrayList);
                    break;
                case 3:
                    objectWriterAdapter = new ObjectWriter3(cls, beanInfo.typeKey, beanInfo.typeName, j4, arrayList);
                    break;
                case 4:
                    objectWriterAdapter = new ObjectWriter4(cls, beanInfo.typeKey, beanInfo.typeName, j4, arrayList);
                    break;
                case 5:
                    objectWriterAdapter = new ObjectWriter5(cls, beanInfo.typeKey, beanInfo.typeName, j4, arrayList);
                    break;
                case 6:
                    objectWriterAdapter = new ObjectWriter6(cls, beanInfo.typeKey, beanInfo.typeName, j4, arrayList);
                    break;
                case 7:
                    objectWriterAdapter = new ObjectWriter7(cls, beanInfo.typeKey, beanInfo.typeName, j4, arrayList);
                    break;
                case 8:
                    objectWriterAdapter = new ObjectWriter8(cls, beanInfo.typeKey, beanInfo.typeName, j4, arrayList);
                    break;
                case 9:
                    objectWriterAdapter = new ObjectWriter9(cls, beanInfo.typeKey, beanInfo.typeName, j4, arrayList);
                    break;
                case 10:
                    objectWriterAdapter = new ObjectWriter10(cls, beanInfo.typeKey, beanInfo.typeName, j4, arrayList);
                    break;
                case 11:
                    objectWriterAdapter = new ObjectWriter11(cls, beanInfo.typeKey, beanInfo.typeName, j4, arrayList);
                    break;
                case 12:
                    objectWriterAdapter = new ObjectWriter12(cls, beanInfo.typeKey, beanInfo.typeName, j4, arrayList);
                    break;
            }
        } else {
            objectWriterAdapter = null;
        }
        if (objectWriterAdapter == null) {
            objectWriterAdapter = new ObjectWriterAdapter(cls, beanInfo.typeKey, beanInfo.typeName, j4, arrayList);
        }
        if (beanInfo.serializeFilters != null) {
            configSerializeFilters(beanInfo, objectWriterAdapter);
        }
        return objectWriterAdapter;
    }

    public final /* synthetic */ void lambda$createObjectWriter$0(FieldInfo fieldInfo, Class cls, long j, ObjectWriterProvider objectWriterProvider, BeanInfo beanInfo, Map map, Field field) {
        fieldInfo.init();
        FieldWriter fieldWriterCreteFieldWriter = creteFieldWriter(cls, j, objectWriterProvider, beanInfo, fieldInfo, field);
        if (fieldWriterCreteFieldWriter != null) {
            map.put(fieldWriterCreteFieldWriter.fieldName, fieldWriterCreteFieldWriter);
        }
    }

    public final /* synthetic */ void lambda$createObjectWriter$1(FieldInfo fieldInfo, Class cls, long j, ObjectWriterProvider objectWriterProvider, BeanInfo beanInfo, Map map, Field field) {
        fieldInfo.init();
        fieldInfo.ignore = (field.getModifiers() & 1) == 0;
        FieldWriter fieldWriterCreteFieldWriter = creteFieldWriter(cls, j, objectWriterProvider, beanInfo, fieldInfo, field);
        if (fieldWriterCreteFieldWriter != null) {
            FieldWriter fieldWriter = (FieldWriter) map.get(fieldWriterCreteFieldWriter.fieldName);
            if (fieldWriter == null) {
                map.put(fieldWriterCreteFieldWriter.fieldName, fieldWriterCreteFieldWriter);
            }
            if (fieldWriter == null || fieldWriter.compareTo(fieldWriterCreteFieldWriter) <= 0) {
                return;
            }
            map.put(fieldWriterCreteFieldWriter.fieldName, fieldWriterCreteFieldWriter);
        }
    }

    public final /* synthetic */ void lambda$createObjectWriter$2(FieldInfo fieldInfo, long j, BeanInfo beanInfo, ObjectWriterProvider objectWriterProvider, Class cls, Map map, Method method) {
        ObjectWriter objectWriter;
        String[] strArr;
        fieldInfo.init();
        fieldInfo.features = j;
        fieldInfo.format = beanInfo.format;
        objectWriterProvider.getFieldInfo(beanInfo, fieldInfo, cls, method);
        if (fieldInfo.ignore) {
            return;
        }
        String fieldName = getFieldName(cls, beanInfo, fieldInfo, method);
        String[] strArr2 = beanInfo.includes;
        if (strArr2 != null && strArr2.length > 0) {
            for (String str : strArr2) {
                if (!str.equals(fieldName)) {
                }
            }
            return;
        }
        if ((beanInfo.writerFeatures & JSONWriter.Feature.WriteClassName.mask) == 0 || !fieldName.equals(beanInfo.typeKey)) {
            if (beanInfo.orders != null) {
                int i = 0;
                boolean z = false;
                while (true) {
                    strArr = beanInfo.orders;
                    if (i >= strArr.length) {
                        break;
                    }
                    if (fieldName.equals(strArr[i])) {
                        fieldInfo.ordinal = i;
                        z = true;
                    }
                    i++;
                }
                if (!z && fieldInfo.ordinal == 0) {
                    fieldInfo.ordinal = strArr.length;
                }
            }
            Class<?> cls2 = fieldInfo.writeUsing;
            if (cls2 != null) {
                try {
                    Constructor<?> declaredConstructor = cls2.getDeclaredConstructor(new Class[0]);
                    declaredConstructor.setAccessible(true);
                    objectWriter = (ObjectWriter) declaredConstructor.newInstance(new Object[0]);
                } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                    throw new JSONException("create writeUsing Writer error", e);
                }
            } else {
                objectWriter = null;
            }
            if (objectWriter == null && fieldInfo.fieldClassMixIn) {
                objectWriter = ObjectWriterProvider.VoidObjectWriter.INSTANCE;
            }
            FieldWriter fieldWriterCreateFieldWriter = createFieldWriter(objectWriterProvider, cls, fieldName, fieldInfo.ordinal, fieldInfo.features, fieldInfo.format, fieldInfo.label, method, objectWriter);
            FieldWriter fieldWriter = (FieldWriter) map.get(fieldWriterCreateFieldWriter.fieldName);
            if (fieldWriter == null) {
                map.put(fieldWriterCreateFieldWriter.fieldName, fieldWriterCreateFieldWriter);
            }
            if (fieldWriter == null || fieldWriter.compareTo(fieldWriterCreateFieldWriter) <= 0) {
                return;
            }
            map.put(fieldName, fieldWriterCreateFieldWriter);
        }
    }

    public static String getFieldName(Class cls, BeanInfo beanInfo, FieldInfo fieldInfo, Method method) {
        char cCharAt;
        String str = fieldInfo.fieldName;
        if (str == null || str.isEmpty()) {
            String str2 = BeanUtils.getterName(method, beanInfo.f79101kotlin, beanInfo.namingStrategy);
            int length = str2.length();
            char cCharAt2 = length > 0 ? str2.charAt(0) : (char) 0;
            if ((length == 1 && cCharAt2 >= 'a' && cCharAt2 <= 'z') || (length > 2 && cCharAt2 >= 'A' && cCharAt2 <= 'Z' && (cCharAt = str2.charAt(1)) >= 'A' && cCharAt <= 'Z')) {
                char[] charArray = str2.toCharArray();
                if (cCharAt2 >= 'a' && cCharAt2 <= 'z') {
                    charArray[0] = (char) (charArray[0] - ' ');
                } else {
                    charArray[0] = (char) (charArray[0] + ' ');
                }
                Field declaredField = BeanUtils.getDeclaredField(cls, new String(charArray));
                if (declaredField != null && (length == 1 || Modifier.isPublic(declaredField.getModifiers()))) {
                    return declaredField.getName();
                }
            }
            return str2;
        }
        return fieldInfo.fieldName;
    }

    public static void configSerializeFilters(BeanInfo beanInfo, ObjectWriterAdapter objectWriterAdapter) {
        for (Class<? extends Filter> cls : beanInfo.serializeFilters) {
            if (Filter.class.isAssignableFrom(cls)) {
                try {
                    objectWriterAdapter.setFilter(cls.newInstance());
                } catch (IllegalAccessException | InstantiationException unused) {
                }
            }
        }
    }

    public void handleIgnores(BeanInfo beanInfo, List<FieldWriter> list) {
        String[] strArr = beanInfo.ignores;
        if (strArr == null || strArr.length == 0) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            FieldWriter fieldWriter = list.get(size);
            String[] strArr2 = beanInfo.ignores;
            int length = strArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (strArr2[i].equals(fieldWriter.fieldName)) {
                    list.remove(size);
                    break;
                }
                i++;
            }
        }
    }

    public <T> FieldWriter<T> createFieldWriter(ObjectWriterProvider objectWriterProvider, String str, int i, long j, String str2, String str3, Field field, ObjectWriter objectWriter) {
        ObjectWriter objectWriter2;
        Method method = (field.getDeclaringClass() == Throwable.class && field.getName().equals("stackTrace")) ? BeanUtils.getMethod(Throwable.class, "getStackTrace") : null;
        if (method != null) {
            return createFieldWriter(objectWriterProvider, Throwable.class, str, i, j, str2, str3, method, objectWriter);
        }
        Class<?> type = field.getType();
        Type genericType = field.getGenericType();
        if (objectWriter != null) {
            FieldWriterObject fieldWriterObject = new FieldWriterObject(str, i, j, str2, str3, genericType, type, field, null);
            fieldWriterObject.initValueClass = type;
            if (objectWriter != ObjectWriterProvider.VoidObjectWriter.INSTANCE) {
                fieldWriterObject.initObjectWriter = objectWriter;
            }
            return fieldWriterObject;
        }
        if (type == Boolean.TYPE) {
            return new FieldWriterBoolValField(str, i, j, str2, str3, field, type);
        }
        if (type == Byte.TYPE) {
            return new FieldWriterInt8ValField(str, i, j, str2, str3, field);
        }
        if (type == Short.TYPE) {
            return new FieldWriterInt16ValField(str, i, j, str2, str3, field);
        }
        if (type == Integer.TYPE) {
            return new FieldWriterInt32Val(str, i, j, str2, str3, field);
        }
        if (type == Long.TYPE) {
            if (str2 == null || str2.isEmpty() || "string".equals(str2)) {
                return new FieldWriterInt64ValField(str, i, j, str2, str3, field);
            }
            return new FieldWriterMillisField(str, i, j, str2, str3, field);
        }
        if (type == Float.TYPE) {
            return new FieldWriterFloatValField(str, i, j, str2, str3, field);
        }
        if (type == Float.class) {
            return new FieldWriterFloatField(str, i, j, str2, str3, field);
        }
        if (type == Double.TYPE) {
            return new FieldWriterDoubleValField(str, i, str2, str3, field);
        }
        if (type == Double.class) {
            return new FieldWriterDoubleField(str, i, j, str2, str3, field);
        }
        if (type == Character.TYPE) {
            return new FieldWriterCharValField(str, i, j, str2, str3, field);
        }
        if (type == BigInteger.class) {
            return new FieldWriterBigIntField(str, i, j, str2, str3, field);
        }
        if (type == BigDecimal.class) {
            return new FieldWriterBigDecimalField(str, i, j, str2, str3, field);
        }
        if (type == Date.class) {
            return new FieldWriterDateField(str, i, j, str2, str3, field);
        }
        if (type == String.class) {
            return new FieldWriterStringField(str, i, j, str2, str3, field);
        }
        if (type.isEnum()) {
            BeanInfo beanInfo = new BeanInfo();
            objectWriterProvider.getBeanInfo(beanInfo, type);
            boolean z = beanInfo.writeEnumAsJavaBean;
            if (!z && (objectWriter2 = objectWriterProvider.cache.get(type)) != null && !(objectWriter2 instanceof ObjectWriterImplEnum)) {
                z = true;
            }
            if (BeanUtils.getEnumValueField(type, objectWriterProvider) == null && !z && BeanUtils.getEnumAnnotationNames(type) == null) {
                return new FieldWriterEnum(str, i, j, str2, str3, genericType, type, field, null);
            }
        }
        if (type == List.class || type == ArrayList.class) {
            return new FieldWriterListField(str, genericType instanceof ParameterizedType ? ((ParameterizedType) genericType).getActualTypeArguments()[0] : null, i, j, str2, str3, genericType, type, field);
        }
        if (type.isArray() && !type.getComponentType().isPrimitive()) {
            Class<?> componentType = type.getComponentType();
            return new FieldWriterObjectArrayField(str, componentType, i, j, str2, str3, componentType, type, field);
        }
        return new FieldWriterObject(str, i, j, str2, str3, field.getGenericType(), type, field, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> FieldWriter<T> createFieldWriter(ObjectWriterProvider objectWriterProvider, Class<T> cls, String str, int i, long j, String str2, String str3, Method method, ObjectWriter objectWriter) {
        Method method2;
        Type type;
        String str4;
        Class<?> returnType = method.getReturnType();
        Type genericReturnType = method.getGenericReturnType();
        if (returnType == Object.class) {
            try {
                if (method.getDeclaringClass().getName().equals("java.util.HashMap$Node")) {
                    String name = method.getName();
                    method2 = (name.equals("getValue") || name.equals("getKey")) ? Map.Entry.class.getMethod(name, new Class[0]) : method;
                    try {
                        method2.setAccessible(true);
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
                method2 = method;
            }
        }
        Method method3 = method2;
        ObjectWriter initWriter = (objectWriter != null || objectWriterProvider == null) ? objectWriter : getInitWriter(objectWriterProvider, returnType);
        if (initWriter != null) {
            FieldWriterObjectMethod fieldWriterObjectMethod = new FieldWriterObjectMethod(str, i, j, str2, str3, genericReturnType, returnType, method3);
            fieldWriterObjectMethod.initValueClass = returnType;
            if (initWriter != ObjectWriterProvider.VoidObjectWriter.INSTANCE) {
                fieldWriterObjectMethod.initObjectWriter = initWriter;
            }
            return fieldWriterObjectMethod;
        }
        String str5 = str == null ? BeanUtils.getterName(method3, false, null) : str;
        if (returnType == Boolean.TYPE || returnType == Boolean.class) {
            return new FieldWriterBoolMethod(str5, i, j, str2, str3, method3, returnType);
        }
        if (returnType == Integer.TYPE || returnType == Integer.class) {
            return new FieldWriterInt32Method(str5, i, j, str2, str3, method3, returnType);
        }
        if (returnType == Float.TYPE || returnType == Float.class) {
            return new FieldWriterFloatMethod(str5, i, j, str2, str3, returnType, returnType, method3);
        }
        if (returnType == Double.TYPE || returnType == Double.class) {
            return new FieldWriterDoubleMethod(str5, i, j, str2, str3, returnType, returnType, method3);
        }
        if (returnType == Long.TYPE || returnType == Long.class) {
            if (str2 == null || str2.isEmpty() || "string".equals(str2)) {
                return new FieldWriterInt64Method(str5, i, j, str2, str3, method3, returnType);
            }
            return new FieldWriterMillisMethod(str5, i, j, str2, str3, returnType, method3);
        }
        if (returnType == Short.TYPE || returnType == Short.class) {
            return new FieldWriterInt16Method(str5, i, j, str2, str3, method3, returnType);
        }
        if (returnType == Byte.TYPE || returnType == Byte.class) {
            return new FieldWriterInt8Method(str5, i, j, str2, str3, method3, returnType);
        }
        if (returnType == Character.TYPE || returnType == Character.class) {
            return new FieldWriterCharMethod(str5, i, j, str2, str3, method3, returnType);
        }
        if (returnType == BigDecimal.class) {
            return new FieldWriterBigDecimalMethod(str5, i, j, str2, str3, method3);
        }
        if (returnType.isEnum() && BeanUtils.getEnumValueField(returnType, objectWriterProvider) == null && !BeanUtils.isWriteEnumAsJavaBean(returnType) && BeanUtils.getEnumAnnotationNames(returnType) == null) {
            return new FieldWriterEnumMethod(str5, i, j, str2, str3, returnType, method3);
        }
        if (returnType == Date.class) {
            if (str2 != null) {
                String strTrim = str2.trim();
                str4 = strTrim.isEmpty() ? null : strTrim;
            } else {
                str4 = str2;
            }
            return new FieldWriterDateMethod(str5, i, j, str4, str3, returnType, method3);
        }
        if (returnType == String.class) {
            return new FieldWriterStringMethod(str5, i, str2, str3, j, method3);
        }
        if (returnType == List.class) {
            if (!(genericReturnType instanceof ParameterizedType)) {
                type = Object.class;
            } else {
                type = ((ParameterizedType) genericReturnType).getActualTypeArguments()[0];
            }
            return new FieldWriterListMethod(str5, type, i, j, str2, str3, method3, genericReturnType, returnType);
        }
        if (returnType == Float[].class) {
            return new FieldWriterObjectArrayMethod(str5, Float.class, i, j, str2, str3, genericReturnType, returnType, method3);
        }
        if (returnType == Double[].class) {
            return new FieldWriterObjectArrayMethod(str5, Double.class, i, j, str2, str3, genericReturnType, returnType, method3);
        }
        if (returnType == BigDecimal[].class) {
            return new FieldWriterObjectArrayMethod(str5, BigDecimal.class, i, j, str2, str3, genericReturnType, returnType, method3);
        }
        return new FieldWriterObjectMethod(str5, i, j, str2, str3, genericReturnType, returnType, method3);
    }

    public <T> FieldWriter createFieldWriter(String str, ToIntFunction<T> toIntFunction) {
        return new FieldWriterInt32ValFunc(str, 0, 0L, null, null, null, toIntFunction);
    }

    public <T, V> FieldWriter createFieldWriter(String str, Class cls, Function<T, V> function) {
        return createFieldWriter(null, null, str, 0, 0L, null, null, cls, cls, null, function);
    }

    public <T, V> FieldWriter<T> createFieldWriter(ObjectWriterProvider objectWriterProvider, Class<T> cls, String str, int i, long j, String str2, String str3, Type type, Class<V> cls2, Method method, Function<T, V> function) {
        ObjectWriter objectWriter;
        if (cls2 == Byte.class) {
            return new FieldWriterInt8Func(str, i, j, str2, str3, method, function);
        }
        if (cls2 == Short.class) {
            return new FieldWriterInt16Func(str, i, j, str2, str3, method, function);
        }
        if (cls2 == Integer.class) {
            return new FieldWriterInt32Func(str, i, j, str2, str3, method, function);
        }
        if (cls2 == Long.class) {
            return new FieldWriterInt64Func(str, i, j, str2, str3, method, function);
        }
        if (cls2 == BigInteger.class) {
            return new FieldWriterBigIntFunc(str, i, j, str2, str3, method, function);
        }
        if (cls2 == BigDecimal.class) {
            return new FieldWriterBigDecimalFunc(str, i, j, str2, str3, method, function);
        }
        if (cls2 == String.class) {
            return new FieldWriterStringFunc(str, i, j, str2, str3, method, function);
        }
        if (cls2 == Date.class) {
            return new FieldWriterDateFunc(str, i, j, str2, str3, method, function);
        }
        if (cls2 == UUID.class) {
            return new FieldWriterUUIDFunc(str, i, j, str2, str3, type, cls2, method, function);
        }
        if (Calendar.class.isAssignableFrom(cls2)) {
            return new FieldWriterCalendarFunc(str, i, j, str2, str3, method, function);
        }
        if (cls2.isEnum()) {
            BeanInfo beanInfo = new BeanInfo();
            ObjectWriterProvider objectWriterProvider2 = objectWriterProvider == null ? JSONFactory.defaultObjectWriterProvider : objectWriterProvider;
            objectWriterProvider2.getBeanInfo(beanInfo, cls2);
            boolean z = beanInfo.writeEnumAsJavaBean;
            if ((z || (objectWriter = objectWriterProvider2.cache.get(cls2)) == null || (objectWriter instanceof ObjectWriterImplEnum)) && !z && BeanUtils.getEnumValueField(cls2, objectWriterProvider2) == null && BeanUtils.getEnumAnnotationNames(cls2) == null) {
                return new FieldWriterEnumFunc(str, i, j, str2, str3, type, cls2, method, function);
            }
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type rawType = parameterizedType.getRawType();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            if ((rawType == List.class || rawType == ArrayList.class) && actualTypeArguments.length == 1) {
                Type type2 = actualTypeArguments[0];
                if (type2 == String.class) {
                    return new FieldWriterListStrFunc(str, i, j, str2, str3, method, function, type, cls2);
                }
                return new FieldWriterListFunc(str, i, j, str2, str3, type2, method, function, type, cls2);
            }
        }
        if (Modifier.isFinal(cls2.getModifiers())) {
            return new FieldWriterObjectFuncFinal(str, i, j, str2, str3, type, cls2, method, function);
        }
        return new FieldWriterObjectFunc(str, i, j, str2, str3, type, cls2, method, function);
    }

    public ObjectWriter getInitWriter(ObjectWriterProvider objectWriterProvider, Class cls) {
        ObjectWriter objectWriter;
        ObjectWriter objectWriter2;
        ObjectWriter objectWriter3;
        if (cls == Date.class) {
            if ((objectWriterProvider.userDefineMask & 16) == 0 || (objectWriter3 = objectWriterProvider.cache.get(cls)) == ObjectWriterImplDate.INSTANCE) {
                return null;
            }
            return objectWriter3;
        }
        if (cls == Long.TYPE || cls == Long.class) {
            if ((objectWriterProvider.userDefineMask & 4) == 0 || (objectWriter = objectWriterProvider.cache.get(Long.class)) == ObjectWriterImplInt64.INSTANCE) {
                return null;
            }
            return objectWriter;
        }
        if (cls == BigDecimal.class) {
            if ((objectWriterProvider.userDefineMask & 8) == 0 || (objectWriter2 = objectWriterProvider.cache.get(cls)) == ObjectWriterImplBigDecimal.INSTANCE) {
                return null;
            }
            return objectWriter2;
        }
        if (!Enum.class.isAssignableFrom(cls)) {
            return null;
        }
        ObjectWriter objectWriter4 = objectWriterProvider.cache.get(cls);
        if (objectWriter4 instanceof ObjectWriterImplEnum) {
            return null;
        }
        return objectWriter4;
    }
}
