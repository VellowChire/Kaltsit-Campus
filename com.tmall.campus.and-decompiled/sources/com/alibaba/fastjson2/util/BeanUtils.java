package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.TypeReference;
import com.alibaba.fastjson2.annotation.JSONField;
import com.alibaba.fastjson2.annotation.JSONType;
import com.alibaba.fastjson2.codec.BeanInfo;
import com.alibaba.fastjson2.codec.FieldInfo;
import com.alibaba.fastjson2.function.Consumer;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.writer.ObjectWriterProvider;
import com.anythink.core.common.p183r.C5084g;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.jvm.internal.KClassImpl;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BeanUtils {
    public static volatile boolean kotlinClassKlassError;
    public static volatile boolean kotlinError;
    public static volatile Constructor<?> kotlinKClassConstructor;
    public static volatile Method kotlinKClassGetConstructors;
    public static volatile Method kotlinKFunctionGetParameters;
    public static volatile Method kotlinKParameterGetName;
    public static final AtomicReference<char[]> charsCache = new AtomicReference<>();
    public static final NameCacheEntry[] NAME_CACHE = new NameCacheEntry[2048];
    public static final Type[] EMPTY_TYPE_ARRAY = new Type[0];
    public static final ConcurrentMap<Class, Field[]> fieldCache = new ConcurrentHashMap();
    public static final ConcurrentMap<Class, Map<String, Field>> fieldMapCache = new ConcurrentHashMap();
    public static final ConcurrentMap<Class, Field[]> declaredFieldCache = new ConcurrentHashMap();
    public static final ConcurrentMap<Class, Method[]> methodCache = new ConcurrentHashMap();
    public static final ConcurrentMap<Class, Constructor[]> constructorCache = new ConcurrentHashMap();

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void getKotlinConstructor(Class<?> cls, BeanInfo beanInfo) {
        ConcurrentMap<Class, Constructor[]> concurrentMap = constructorCache;
        Constructor[] declaredConstructors = concurrentMap.get(cls);
        if (declaredConstructors == null) {
            declaredConstructors = cls.getDeclaredConstructors();
            concurrentMap.put(cls, declaredConstructors);
        }
        String[] strArr = beanInfo.createParameterNames;
        Constructor<?> constructor = null;
        for (Constructor<?> constructor2 : declaredConstructors) {
            int length = constructor2.getParameterTypes().length;
            if (strArr == null || length == strArr.length) {
                if (length > 2) {
                    Class<?>[] parameterTypes = constructor2.getParameterTypes();
                    if (parameterTypes[length - 2] == Integer.TYPE && "kotlin.jvm.internal.DefaultConstructorMarker".equals(parameterTypes[length - 1].getName())) {
                        beanInfo.markerConstructor = constructor2;
                    } else if (constructor == null || constructor.getParameterTypes().length < length) {
                        constructor = constructor2;
                    }
                }
            }
        }
        beanInfo.creatorConstructor = constructor;
    }

    public static String[] getKotlinConstructorParameters(Class<?> cls) {
        if (kotlinKClassConstructor == null && !kotlinClassKlassError) {
            try {
                int i = KClassImpl.$r8$clinit;
                kotlinKClassConstructor = KClassImpl.class.getConstructor(Class.class);
            } catch (Throwable unused) {
                kotlinClassKlassError = true;
            }
        }
        if (kotlinKClassConstructor == null) {
            return null;
        }
        if (kotlinKClassGetConstructors == null && !kotlinClassKlassError) {
            try {
                int i2 = KClassImpl.$r8$clinit;
                kotlinKClassGetConstructors = KClassImpl.class.getMethod("getConstructors", new Class[0]);
            } catch (Throwable unused2) {
                kotlinClassKlassError = true;
            }
        }
        if (kotlinKFunctionGetParameters == null && !kotlinClassKlassError) {
            try {
                kotlinKFunctionGetParameters = KFunction.class.getMethod("getParameters", new Class[0]);
            } catch (Throwable unused3) {
                kotlinClassKlassError = true;
            }
        }
        if (kotlinKParameterGetName == null && !kotlinClassKlassError) {
            try {
                kotlinKParameterGetName = KParameter.class.getMethod("getName", new Class[0]);
            } catch (Throwable unused4) {
                kotlinClassKlassError = true;
            }
        }
        if (kotlinError) {
            return null;
        }
        try {
            Iterator it = ((Iterable) kotlinKClassGetConstructors.invoke(kotlinKClassConstructor.newInstance(cls), new Object[0])).iterator();
            Object obj = null;
            while (it.hasNext()) {
                Object next = it.next();
                List list = (List) kotlinKFunctionGetParameters.invoke(next, new Object[0]);
                if (obj == null || list.size() != 0) {
                    obj = next;
                }
                it.hasNext();
            }
            if (obj == null) {
                return null;
            }
            List list2 = (List) kotlinKFunctionGetParameters.invoke(obj, new Object[0]);
            String[] strArr = new String[list2.size()];
            for (int i3 = 0; i3 < list2.size(); i3++) {
                strArr[i3] = (String) kotlinKParameterGetName.invoke(list2.get(i3), new Object[0]);
            }
            return strArr;
        } catch (Throwable unused5) {
            kotlinError = true;
            return null;
        }
    }

    public static Method getMethod(Class cls, String str) {
        ConcurrentMap<Class, Method[]> concurrentMap = methodCache;
        Method[] methods = concurrentMap.get(cls);
        if (methods == null) {
            methods = cls.getMethods();
            concurrentMap.put(cls, methods);
        }
        for (Method method : methods) {
            if (method.getName().equals(str)) {
                return method;
            }
        }
        return null;
    }

    public static Method getMethod(Class cls, Method method) {
        if (cls != null && cls != Object.class && cls != Serializable.class) {
            ConcurrentMap<Class, Method[]> concurrentMap = methodCache;
            Method[] methods = concurrentMap.get(cls);
            if (methods == null) {
                methods = cls.getMethods();
                concurrentMap.put(cls, methods);
            }
            for (Method method2 : methods) {
                if (method2.getName().equals(method.getName()) && method2.getParameterTypes().length == method.getParameterTypes().length) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    Class<?>[] parameterTypes2 = method.getParameterTypes();
                    for (int i = 0; i < parameterTypes.length; i++) {
                        if (!parameterTypes[i].equals(parameterTypes2[i])) {
                            break;
                        }
                    }
                    return method2;
                }
            }
        }
        return null;
    }

    public static Field getDeclaredField(Class cls, String str) {
        Map<String, Field> map = fieldMapCache.get(cls);
        if (map == null) {
            HashMap map2 = new HashMap();
            ConcurrentMap<Class, Field[]> concurrentMap = declaredFieldCache;
            Field[] declaredFields = concurrentMap.get(cls);
            if (declaredFields == null) {
                try {
                    declaredFields = cls.getDeclaredFields();
                    concurrentMap.put(cls, declaredFields);
                } catch (Throwable unused) {
                    declaredFields = new Field[0];
                }
                int length = declaredFields.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    if (Modifier.isStatic(declaredFields[i].getModifiers())) {
                        ArrayList arrayList = new ArrayList(declaredFields.length);
                        for (Field field : declaredFields) {
                            if (!Modifier.isStatic(field.getModifiers())) {
                                arrayList.add(field);
                            }
                        }
                        declaredFields = (Field[]) arrayList.toArray(new Field[arrayList.size()]);
                    } else {
                        i++;
                    }
                }
                fieldCache.put(cls, declaredFields);
            }
            for (Field field2 : declaredFields) {
                map2.put(field2.getName(), field2);
            }
            ConcurrentMap<Class, Map<String, Field>> concurrentMap2 = fieldMapCache;
            concurrentMap2.put(cls, map2);
            map = concurrentMap2.get(cls);
        }
        return map.get(str);
    }

    public static Field getField(Class cls, String str) {
        ConcurrentMap<Class, Field[]> concurrentMap = fieldCache;
        Field[] fields = concurrentMap.get(cls);
        if (fields == null) {
            fields = cls.getFields();
            concurrentMap.put(cls, fields);
        }
        for (Field field : fields) {
            if (field.getName().equals(str)) {
                return field;
            }
        }
        return null;
    }

    public static void getFieldInfo(Class cls, FieldInfo fieldInfo, ObjectReaderProvider objectReaderProvider, String str, String str2, String str3) {
        ConcurrentMap<Class, Field[]> concurrentMap = declaredFieldCache;
        Field[] declaredFields = concurrentMap.get(cls);
        if (declaredFields == null) {
            declaredFields = cls.getDeclaredFields();
            concurrentMap.put(cls, declaredFields);
        }
        for (Field field : declaredFields) {
            int modifiers = field.getModifiers();
            if ((modifiers & 8) == 0) {
                boolean z = (modifiers & 1) == 0;
                String name = field.getName();
                if (name.equals(str)) {
                    if (z) {
                        objectReaderProvider.getFieldInfo(fieldInfo, cls, field);
                    }
                    fieldInfo.features |= 4503599627370496L;
                } else if (name.equals(str2)) {
                    if (z) {
                        objectReaderProvider.getFieldInfo(fieldInfo, cls, field);
                    }
                    fieldInfo.features |= 4503599627370496L;
                } else if (name.equals(str3)) {
                    if (z) {
                        objectReaderProvider.getFieldInfo(fieldInfo, cls, field);
                    }
                    fieldInfo.features |= 4503599627370496L;
                }
            }
        }
    }

    public static void declaredFields(Class cls, Consumer<Field> consumer) {
        boolean zEquals;
        if (cls == null || consumer == null) {
            return;
        }
        Class superclass = cls.getSuperclass();
        if (superclass == null || superclass == Object.class) {
            zEquals = false;
        } else {
            zEquals = superclass.getName().equals("com.google.protobuf.GeneratedMessageV3");
            if (!zEquals) {
                declaredFields(superclass, consumer);
            }
        }
        ConcurrentMap<Class, Field[]> concurrentMap = declaredFieldCache;
        Field[] declaredFields = concurrentMap.get(cls);
        if (declaredFields == null) {
            try {
                declaredFields = cls.getDeclaredFields();
                concurrentMap.put(cls, declaredFields);
            } catch (Throwable unused) {
                declaredFields = new Field[0];
            }
            int length = declaredFields.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (Modifier.isStatic(declaredFields[i].getModifiers())) {
                    ArrayList arrayList = new ArrayList(declaredFields.length);
                    for (Field field : declaredFields) {
                        if (!Modifier.isStatic(field.getModifiers())) {
                            arrayList.add(field);
                        }
                    }
                    declaredFields = (Field[]) arrayList.toArray(new Field[arrayList.size()]);
                } else {
                    i++;
                }
            }
            fieldCache.put(cls, declaredFields);
        }
        for (Field field2 : declaredFields) {
            if ((field2.getModifiers() & 8) == 0) {
                if (zEquals) {
                    String name = field2.getName();
                    Class<?> type = field2.getType();
                    if ("cardsmap_".equals(name) && type.getName().equals("com.google.protobuf.MapField")) {
                        return;
                    }
                }
                Class<?> declaringClass = field2.getDeclaringClass();
                if (declaringClass != AbstractMap.class && declaringClass != HashMap.class && declaringClass != LinkedHashMap.class && declaringClass != TreeMap.class && declaringClass != ConcurrentHashMap.class) {
                    consumer.accept(field2);
                }
            }
        }
    }

    public static void staticMethod(Class cls, Consumer<Method> consumer) {
        ConcurrentMap<Class, Method[]> concurrentMap = methodCache;
        Method[] methods = concurrentMap.get(cls);
        if (methods == null) {
            methods = cls.getMethods();
            concurrentMap.put(cls, methods);
        }
        for (Method method : methods) {
            if (Modifier.isStatic(method.getModifiers())) {
                consumer.accept(method);
            }
        }
    }

    public static Method buildMethod(Class cls, String str) {
        ConcurrentMap<Class, Method[]> concurrentMap = methodCache;
        Method[] methods = concurrentMap.get(cls);
        if (methods == null) {
            methods = cls.getMethods();
            concurrentMap.put(cls, methods);
        }
        for (Method method : methods) {
            if (!Modifier.isStatic(method.getModifiers()) && method.getParameterTypes().length == 0 && method.getName().equals(str)) {
                return method;
            }
        }
        return null;
    }

    public static void constructor(Class cls, Consumer<Constructor> consumer) {
        ConcurrentMap<Class, Constructor[]> concurrentMap = constructorCache;
        Constructor<?>[] declaredConstructors = concurrentMap.get(cls);
        if (declaredConstructors == null) {
            declaredConstructors = cls.getDeclaredConstructors();
            concurrentMap.put(cls, declaredConstructors);
        }
        for (Constructor<?> constructor : declaredConstructors) {
            consumer.accept(constructor);
        }
    }

    public static Constructor getDefaultConstructor(Class cls, boolean z) {
        Class<?> declaringClass;
        if (cls == StackTraceElement.class) {
            return null;
        }
        ConcurrentMap<Class, Constructor[]> concurrentMap = constructorCache;
        Constructor[] declaredConstructors = concurrentMap.get(cls);
        if (declaredConstructors == null) {
            declaredConstructors = cls.getDeclaredConstructors();
            concurrentMap.put(cls, declaredConstructors);
        }
        for (Constructor<?> constructor : declaredConstructors) {
            if (constructor.getParameterTypes().length == 0) {
                return constructor;
            }
        }
        if (z && (declaringClass = cls.getDeclaringClass()) != null) {
            for (Constructor<?> constructor2 : declaredConstructors) {
                if (constructor2.getParameterTypes().length == 1 && declaringClass.equals(constructor2.getParameterTypes()[0])) {
                    return constructor2;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void setters(Class cls, BeanInfo beanInfo, Class cls2, Consumer<Method> consumer) {
        String name;
        boolean z;
        Method method;
        ConcurrentMap<Class, Method[]> concurrentMap = methodCache;
        Method[] methods = concurrentMap.get(cls);
        if (methods == null) {
            methods = cls.getMethods();
            concurrentMap.put(cls, methods);
        }
        for (Method method2 : methods) {
            if (!Modifier.isStatic(method2.getModifiers()) && method2.getDeclaringClass() != Object.class) {
                name = method2.getName();
                name.hashCode();
                z = true;
                switch (name) {
                    case "toString":
                    case "equals":
                    case "hashCode":
                        break;
                    case "copy":
                        if (beanInfo != null && beanInfo.f79101kotlin) {
                            break;
                        }
                    default:
                        Class<?>[] parameterTypes = method2.getParameterTypes();
                        int length = parameterTypes.length;
                        if (length == 0) {
                            if (name.length() <= 3 || !name.startsWith("get", 0)) {
                                break;
                            } else {
                                Class<?> returnType = method2.getReturnType();
                                if (returnType == AtomicInteger.class || returnType == AtomicLong.class || returnType == AtomicBoolean.class || returnType == AtomicIntegerArray.class || returnType == AtomicLongArray.class || returnType == AtomicReference.class || Collection.class.isAssignableFrom(returnType) || Map.class.isAssignableFrom(returnType)) {
                                    consumer.accept(method2);
                                    break;
                                }
                            }
                        } else if (length == 2 && method2.getReturnType() == Void.TYPE && parameterTypes[0] == String.class) {
                            Annotation[] declaredAnnotations = method2.getDeclaredAnnotations();
                            int length2 = declaredAnnotations.length;
                            int i = 0;
                            while (true) {
                                if (i >= length2) {
                                }
                                JSONField jSONField = (JSONField) findAnnotation(declaredAnnotations[i], JSONField.class);
                                if (jSONField != null && jSONField.unwrapped()) {
                                    consumer.accept(method2);
                                } else {
                                    i++;
                                }
                                break;
                                break;
                            }
                        } else if (length != 1) {
                            break;
                        } else {
                            boolean z2 = name.length() > 3 && name.startsWith("set", 0);
                            if (z2 || cls2 == null || (method = getMethod(cls2, method2)) == null) {
                                z = z2;
                                if (z) {
                                    Annotation[] declaredAnnotations2 = method2.getDeclaredAnnotations();
                                    int length3 = declaredAnnotations2.length;
                                    int i2 = 0;
                                    while (true) {
                                        if (i2 < length3) {
                                            Annotation annotation = declaredAnnotations2[i2];
                                            if (annotation.annotationType() != JSONField.class) {
                                                i2++;
                                            } else if (!((JSONField) annotation).unwrapped()) {
                                            }
                                        }
                                    }
                                    if (!z) {
                                        consumer.accept(method2);
                                    }
                                    break;
                                } else if (!z) {
                                }
                            } else {
                                Annotation[] declaredAnnotations3 = method.getDeclaredAnnotations();
                                int length4 = declaredAnnotations3.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 < length4) {
                                        Annotation annotation2 = declaredAnnotations3[i3];
                                        if (annotation2.annotationType() != JSONField.class) {
                                            i3++;
                                        } else if (((JSONField) annotation2).unwrapped()) {
                                        }
                                    }
                                }
                                z = z2;
                                if (z) {
                                }
                            }
                        }
                        break;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void setters(Class cls, boolean z, Consumer<Method> consumer) {
        ConcurrentMap<Class, Method[]> concurrentMap = methodCache;
        Method[] methods = concurrentMap.get(cls);
        if (methods == null) {
            methods = cls.getMethods();
            concurrentMap.put(cls, methods);
        }
        for (Method method : methods) {
            int length = method.getParameterTypes().length;
            if (length == 0) {
                String name = method.getName();
                if (!z || (name.length() > 3 && name.startsWith("get", 0))) {
                    Class<?> returnType = method.getReturnType();
                    if (returnType == AtomicInteger.class || returnType == AtomicLong.class || returnType == AtomicBoolean.class || returnType == AtomicIntegerArray.class || returnType == AtomicLongArray.class || Collection.class.isAssignableFrom(returnType)) {
                        consumer.accept(method);
                    } else if (length == 1 && !Modifier.isStatic(method.getModifiers())) {
                        String name2 = method.getName();
                        int length2 = name2.length();
                        if (!z || (length2 > 3 && name2.startsWith("set", 0))) {
                            consumer.accept(method);
                        }
                    }
                }
            }
        }
    }

    public static void annotationMethods(Class cls, Consumer<Method> consumer) {
        ConcurrentMap<Class, Method[]> concurrentMap = methodCache;
        Method[] methods = concurrentMap.get(cls);
        if (methods == null) {
            methods = cls.getMethods();
            concurrentMap.put(cls, methods);
        }
        for (Method method : methods) {
            if (method.getParameterTypes().length == 0 && method.getDeclaringClass() != Object.class) {
                String name = method.getName();
                name.hashCode();
                switch (name) {
                    case "toString":
                    case "hashCode":
                    case "annotationType":
                        break;
                    default:
                        consumer.accept(method);
                        break;
                }
            }
        }
    }

    public static boolean isWriteEnumAsJavaBean(Class cls) {
        for (final Annotation annotation : cls.getDeclaredAnnotations()) {
            JSONType jSONType = (JSONType) findAnnotation(annotation, JSONType.class);
            if (jSONType != null) {
                return jSONType.writeEnumAsJavaBean();
            }
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            if ("com.alibaba.fastjson.annotation.JSONType".equals(clsAnnotationType.getName())) {
                final BeanInfo beanInfo = new BeanInfo();
                annotationMethods(clsAnnotationType, new Consumer() { // from class: com.alibaba.fastjson2.util.BeanUtils$$ExternalSyntheticLambda0
                    @Override // com.alibaba.fastjson2.function.Consumer
                    public final void accept(Object obj) {
                        BeanUtils.processJSONType1x(beanInfo, annotation, (Method) obj);
                    }
                });
                if (beanInfo.writeEnumAsJavaBean) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String[] getEnumAnnotationNames(Class cls) {
        Enum[] enumArr = (Enum[]) cls.getEnumConstants();
        int length = enumArr.length;
        String[] strArr = new String[length];
        ConcurrentMap<Class, Field[]> concurrentMap = fieldCache;
        Field[] fields = concurrentMap.get(cls);
        if (fields == null) {
            fields = cls.getFields();
            concurrentMap.put(cls, fields);
        }
        for (Field field : fields) {
            String name = field.getName();
            int i = 0;
            while (true) {
                if (i < enumArr.length) {
                    String strName = enumArr[i].name();
                    if (name.equals(strName)) {
                        JSONField jSONField = (JSONField) field.getAnnotation(JSONField.class);
                        if (jSONField != null) {
                            String strName2 = jSONField.name();
                            if (strName2.length() != 0 && !strName2.equals(strName)) {
                                strArr[i] = strName2;
                            }
                        }
                    } else {
                        i++;
                    }
                }
            }
        }
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            if (strArr[i3] == null) {
                i2++;
            }
        }
        if (i2 == length) {
            return null;
        }
        return strArr;
    }

    public static Member getEnumValueField(Class cls, Object obj) {
        boolean z;
        Class<?> declaringClass;
        Class mixIn;
        Field declaredField;
        if (cls == null) {
            return null;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        ConcurrentMap<Class, Method[]> concurrentMap = methodCache;
        Method[] methods = concurrentMap.get(cls);
        if (methods == null) {
            methods = cls.getMethods();
            concurrentMap.put(cls, methods);
        }
        for (final Method method : methods) {
            if (method.getReturnType() != Void.class && (declaringClass = method.getDeclaringClass()) != Enum.class && declaringClass != Object.class) {
                final String name = method.getName();
                if (!name.equals(AtomString.ATOM_values) && method.getParameterTypes().length == 0) {
                    if (isJSONField(method)) {
                        return method;
                    }
                    if (name.startsWith("get", 0) && (declaredField = getDeclaredField(cls, getterName(name, null))) != null && isJSONField(declaredField)) {
                        return method;
                    }
                    final AtomicReference atomicReference = new AtomicReference();
                    for (Class<?> cls2 : interfaces) {
                        getters(cls2, new Consumer() { // from class: com.alibaba.fastjson2.util.BeanUtils$$ExternalSyntheticLambda2
                            @Override // com.alibaba.fastjson2.function.Consumer
                            public final void accept(Object obj2) {
                                BeanUtils.lambda$getEnumValueField$2(name, atomicReference, method, (Method) obj2);
                            }
                        });
                        if (obj instanceof ObjectReaderProvider) {
                            mixIn = ((ObjectReaderProvider) obj).getMixIn(cls2);
                        } else if (obj instanceof ObjectWriterProvider) {
                            mixIn = ((ObjectWriterProvider) obj).getMixIn(cls2);
                        } else {
                            mixIn = JSONFactory.defaultObjectWriterProvider.getMixIn(cls2);
                        }
                        if (mixIn != null) {
                            getters(mixIn, new Consumer() { // from class: com.alibaba.fastjson2.util.BeanUtils$$ExternalSyntheticLambda3
                                @Override // com.alibaba.fastjson2.function.Consumer
                                public final void accept(Object obj2) {
                                    BeanUtils.lambda$getEnumValueField$3(name, atomicReference, method, (Method) obj2);
                                }
                            });
                        }
                    }
                    Member member = (Member) atomicReference.get();
                    if (member != null) {
                        return member;
                    }
                }
            }
        }
        ConcurrentMap<Class, Field[]> concurrentMap2 = fieldCache;
        Field[] fields = concurrentMap2.get(cls);
        if (fields == null) {
            fields = cls.getFields();
            concurrentMap2.put(cls, fields);
        }
        Enum[] enumArr = (Enum[]) cls.getEnumConstants();
        for (Field field : fields) {
            if (enumArr != null) {
                String name2 = field.getName();
                for (Enum r0 : enumArr) {
                    if (name2.equals(r0.name())) {
                        z = true;
                        break;
                    }
                }
                z = false;
            } else {
                z = false;
            }
            if (isJSONField(field) && !z) {
                return field;
            }
        }
        return null;
    }

    public static /* synthetic */ void lambda$getEnumValueField$2(String str, AtomicReference atomicReference, Method method, Method method2) {
        if (method2.getName().equals(str) && isJSONField(method2)) {
            atomicReference.set(method);
        }
    }

    public static /* synthetic */ void lambda$getEnumValueField$3(String str, AtomicReference atomicReference, Method method, Method method2) {
        if (method2.getName().equals(str) && isJSONField(method2)) {
            atomicReference.set(method);
        }
    }

    public static void getters(Class cls, Consumer<Method> consumer) {
        getters(cls, null, consumer);
    }

    public static void getters(Class cls, Class cls2, Consumer<Method> consumer) {
        getters(cls, cls2, false, consumer);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:102:0x018a A[PHI: r20 r21
  0x018a: PHI (r20v2 java.lang.reflect.Method[]) = (r20v1 java.lang.reflect.Method[]), (r20v1 java.lang.reflect.Method[]), (r20v3 java.lang.reflect.Method[]) binds: [B:150:0x0200, B:154:0x0209, B:101:0x0188] A[DONT_GENERATE, DONT_INLINE]
  0x018a: PHI (r21v2 int) = (r21v1 int), (r21v1 int), (r21v3 int) binds: [B:150:0x0200, B:154:0x0209, B:101:0x0188] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0200 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void getters(Class cls, Class cls2, boolean z, Consumer<Method> consumer) {
        Class<?> returnType;
        Class<?> declaringClass;
        int i;
        Method[] methodArr;
        int i2;
        char c;
        char c2;
        boolean z2;
        char cCharAt;
        char c3;
        int i3;
        byte b;
        Method method;
        int i4;
        if (cls == null) {
            return;
        }
        Class<?> superclass = cls.getSuperclass();
        ConcurrentMap<Class, Method[]> concurrentMap = methodCache;
        Method[] methods = concurrentMap.get(cls);
        if (methods == null) {
            methods = cls.getMethods();
            concurrentMap.put(cls, methods);
        }
        int i5 = 1;
        int i6 = 0;
        boolean z3 = superclass != null && superclass.getName().equals("com.google.protobuf.GeneratedMessageV3");
        int length = methods.length;
        int i7 = 0;
        while (i7 < length) {
            Method method2 = methods[i7];
            if ((method2.getModifiers() & 8) == 0 && (returnType = method2.getReturnType()) != Void.class && (declaringClass = method2.getDeclaringClass()) != Enum.class && declaringClass != Object.class && method2.getParameterTypes().length == 0) {
                String name = method2.getName();
                name.hashCode();
                switch (name.hashCode()) {
                    case -1776922004:
                        i = !name.equals(AtomString.ATOM_toString) ? -1 : i6;
                        break;
                    case -1650707301:
                        if (name.equals("getSerializedSize")) {
                            i = i5;
                            break;
                        }
                        break;
                    case -1295482945:
                        if (name.equals("equals")) {
                            i = 2;
                            break;
                        }
                        break;
                    case -176012470:
                        if (name.equals("isInitialized")) {
                            i = 3;
                            break;
                        }
                        break;
                    case 147696667:
                        if (name.equals("hashCode")) {
                            i = 4;
                            break;
                        }
                        break;
                    case 598581443:
                        if (name.equals("getInitializationErrorString")) {
                            i = 5;
                            break;
                        }
                        break;
                }
                switch (i) {
                    case 0:
                    case 2:
                    case 4:
                        methodArr = methods;
                        i2 = length;
                        i3 = i6;
                        break;
                    case 1:
                    case 3:
                    case 5:
                        if (!z3) {
                            if (!z3 || ((!name.endsWith("Type") && !name.endsWith("Bytes")) || !returnType.getName().equals("com.google.protobuf.ByteString"))) {
                                if (name.startsWith("isSet", i6) && returnType == Boolean.TYPE) {
                                    String str = getterName(name, null);
                                    String str2 = C5084g.f16817a + str.substring(i5);
                                    String str3 = "un" + str;
                                    int length2 = methods.length;
                                    int i8 = 0;
                                    boolean z4 = false;
                                    boolean z5 = false;
                                    boolean z6 = false;
                                    while (i8 < length2) {
                                        Method method3 = methods[i8];
                                        Method[] methodArr2 = methods;
                                        if (method3.getName().equals(str)) {
                                            i4 = length;
                                            if (method3.getParameterTypes().length == 1 && method3.getReturnType() == Void.TYPE) {
                                                z4 = true;
                                            }
                                            i8++;
                                            methods = methodArr2;
                                            length = i4;
                                        } else {
                                            i4 = length;
                                        }
                                        if (method3.getName().equals(str2) && method3.getParameterTypes().length == 0) {
                                            z6 = true;
                                        } else if (method3.getName().equals(str3) && method3.getParameterTypes().length == 0 && method3.getReturnType() == Void.TYPE) {
                                            z5 = true;
                                        }
                                        i8++;
                                        methods = methodArr2;
                                        length = i4;
                                    }
                                    methodArr = methods;
                                    i2 = length;
                                    if (z4 && z5 && z6 && findAnnotation(method2, JSONField.class) == null) {
                                        break;
                                    }
                                } else {
                                    methodArr = methods;
                                    i2 = length;
                                }
                                int length3 = name.length();
                                boolean z7 = length3 > 3 && name.startsWith("get", 0);
                                if (z7) {
                                    char cCharAt2 = name.charAt(3);
                                    if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                                        c = 4;
                                    } else {
                                        c = 4;
                                        if (length3 == 4) {
                                            z7 = false;
                                        }
                                    }
                                } else {
                                    c = 4;
                                    if (returnType == Boolean.TYPE || returnType == Boolean.class || z) {
                                        c2 = 2;
                                        z2 = length3 > 2 && name.startsWith("is", 0);
                                        if (z2 && (cCharAt = name.charAt(2)) >= 'a' && cCharAt <= 'z') {
                                            c3 = 3;
                                            if (length3 == 3) {
                                                z2 = false;
                                            }
                                        }
                                        if (!z2 && isJSONField(method2)) {
                                            z2 = true;
                                        }
                                        if ((!z2 && cls2 != null && (method = getMethod(cls2, method2)) != null && isJSONField(method)) || z2) {
                                            if (z3) {
                                                if (method2.getDeclaringClass() != superclass) {
                                                    Class<?> returnType2 = method2.getReturnType();
                                                    switch (name.hashCode()) {
                                                        case -1650707301:
                                                            b = !name.equals("getSerializedSize") ? (byte) -1 : (byte) 0;
                                                            break;
                                                        case 132778702:
                                                            if (name.equals("getParserForType")) {
                                                                b = 1;
                                                                break;
                                                            }
                                                            break;
                                                        case 208401389:
                                                            if (name.equals("getUnknownFields")) {
                                                                b = c2;
                                                                break;
                                                            }
                                                            break;
                                                        case 313806618:
                                                            if (name.equals("getMessageBytes")) {
                                                                b = c3;
                                                                break;
                                                            }
                                                            break;
                                                        case 2019988419:
                                                            if (name.equals("getDefaultInstanceForType")) {
                                                                b = c;
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                    switch (b) {
                                                        case 0:
                                                        case 1:
                                                        case 2:
                                                        case 3:
                                                        case 4:
                                                            i3 = 0;
                                                            if (!returnType2.getName().startsWith("com.google.protobuf.", 0) && returnType2 != cls) {
                                                                consumer.accept(method2);
                                                            }
                                                            break;
                                                    }
                                                }
                                            } else {
                                                i3 = 0;
                                                consumer.accept(method2);
                                                break;
                                            }
                                        }
                                    }
                                    c3 = 3;
                                    if (!z2) {
                                        z2 = true;
                                    }
                                    i3 = !z2 ? 0 : 0;
                                    break;
                                }
                                z2 = z7;
                                c2 = 2;
                                c3 = 3;
                                if (!z2) {
                                }
                                if (!z2) {
                                }
                            }
                        }
                        break;
                }
            }
            i7++;
            i6 = i3;
            methods = methodArr;
            length = i2;
            i5 = 1;
        }
    }

    public static boolean isJSONField(AnnotatedElement annotatedElement) {
        for (Annotation annotation : annotatedElement.getAnnotations()) {
            String name = annotation.annotationType().getName();
            if (name.equals("com.alibaba.fastjson.annotation.JSONField") || name.equals("com.alibaba.fastjson2.annotation.JSONField")) {
                return true;
            }
        }
        return false;
    }

    public static String setterName(String str, String str2) {
        int i;
        int i2;
        char c;
        if (str2 == null) {
            str2 = "CamelCase";
        }
        int length = str.length();
        if (length <= 3) {
            return str;
        }
        i2 = str.startsWith("set", 0) ? 3 : 0;
        switch (str2) {
            case "UpperCase":
                int i3 = length - i2;
                char[] cArr = new char[i3];
                str.getChars(i2, length, cArr, 0);
                char c2 = cArr[0];
                for (i = 0; i < i3; i++) {
                    char c3 = cArr[i];
                    if (c3 >= 'a' && c2 <= 'z') {
                        cArr[i] = (char) (c3 - ' ');
                    }
                }
                return new String(cArr);
            case "NeverUseThisValueExceptDefaultValue":
            case "CamelCase":
                int i4 = length - i2;
                char[] cArr2 = new char[i4];
                str.getChars(i2, length, cArr2, 0);
                char c4 = cArr2[0];
                boolean z = i4 > 1 && (c = cArr2[1]) >= 'A' && c <= 'Z';
                if (c4 >= 'A' && c4 <= 'Z' && !z) {
                    cArr2[0] = (char) (c4 + ' ');
                }
                return new String(cArr2);
            case "PascalCase":
                return pascal(str, length, i2);
            case "UpperCaseWithUnderScores":
                return underScores(str, i2, true);
            case "SnakeCase":
                return snakeCase(str, i2);
            default:
                throw new JSONException("TODO : " + str2);
        }
    }

    public static String setterName(String str, int i) {
        char c;
        int length = str.length();
        int i2 = length - i;
        char[] cArr = new char[i2];
        str.getChars(i, length, cArr, 0);
        char c2 = cArr[0];
        boolean z = i2 > 1 && (c = cArr[1]) >= 'A' && c <= 'Z';
        if (c2 >= 'A' && c2 <= 'Z' && !z) {
            cArr[0] = (char) (c2 + ' ');
        }
        return new String(cArr);
    }

    public static String getterName(Method method, boolean z, String str) {
        Class<?> returnType;
        String name = method.getName();
        if (name.startsWith("is") && (((returnType = method.getReturnType()) != Boolean.class && returnType != Boolean.TYPE) || z)) {
            return name;
        }
        String str2 = getterName(name, str);
        if (str2.length() <= 2 || str2.charAt(0) < 'A' || str2.charAt(0) > 'Z' || str2.charAt(1) < 'A' || str2.charAt(1) > 'Z') {
            return str2;
        }
        char[] charArray = str2.toCharArray();
        charArray[0] = (char) (charArray[0] + ' ');
        Field declaredField = getDeclaredField(method.getDeclaringClass(), new String(charArray));
        return (declaredField == null || !Modifier.isPublic(declaredField.getModifiers())) ? str2 : declaredField.getName();
    }

    public static Field getField(Class cls, Method method) {
        boolean z;
        boolean z2;
        boolean z3;
        final String name = method.getName();
        final int length = name.length();
        Class<?> returnType = method.getReturnType();
        if (length > 2) {
            char cCharAt = name.charAt(0);
            char cCharAt2 = name.charAt(1);
            char cCharAt3 = name.charAt(2);
            if (cCharAt == 'i' && cCharAt2 == 's') {
                z = returnType == Boolean.class || returnType == Boolean.TYPE;
                z2 = false;
                z3 = z2;
            } else if (cCharAt == 'g' && cCharAt2 == 'e' && cCharAt3 == 't') {
                z2 = length > 3;
                z = false;
                z3 = false;
            } else {
                if (cCharAt == 's' && cCharAt2 == 'e' && cCharAt3 == 't') {
                    z3 = length > 3 && method.getParameterTypes().length == 1;
                    z = false;
                    z2 = false;
                }
                z = false;
                z2 = false;
                z3 = z2;
            }
        } else {
            z = false;
            z2 = false;
            z3 = z2;
        }
        final Field[] fieldArr = new Field[2];
        if (z || z2 || z3) {
            Class<?> cls2 = (z || z2) ? returnType : method.getParameterTypes()[0];
            final int i = z ? 2 : 3;
            char[] cArr = new char[length - i];
            name.getChars(i, length, cArr, 0);
            final char c = cArr[0];
            final Class<?> cls3 = cls2;
            declaredFields(cls, new Consumer() { // from class: com.alibaba.fastjson2.util.BeanUtils$$ExternalSyntheticLambda1
                @Override // com.alibaba.fastjson2.function.Consumer
                public final void accept(Object obj) {
                    BeanUtils.lambda$getField$4(length, i, cls3, c, name, fieldArr, (Field) obj);
                }
            });
        }
        Field field = fieldArr[0];
        return field != null ? field : fieldArr[1];
    }

    public static /* synthetic */ void lambda$getField$4(int i, int i2, Class cls, char c, String str, Field[] fieldArr, Field field) {
        String name = field.getName();
        int length = name.length();
        if (length == i - i2) {
            if (field.getType() == cls || cls.isAssignableFrom(field.getType())) {
                if (c >= 'A' && c <= 'Z' && c + ' ' == name.charAt(0) && name.regionMatches(1, str, i2 + 1, length - 1)) {
                    fieldArr[0] = field;
                } else if (name.regionMatches(0, str, i2, length)) {
                    fieldArr[1] = field;
                }
            }
        }
    }

    public static String getterName(String str, String str2) {
        char c;
        if (str2 == null) {
            str2 = "CamelCase";
        }
        int length = str.length();
        int i = 0;
        boolean zStartsWith = str.startsWith("is", 0);
        boolean zStartsWith2 = str.startsWith("get", 0);
        int i2 = zStartsWith ? 2 : zStartsWith2 ? 3 : 0;
        if (length == i2) {
            return str;
        }
        switch (str2) {
            case "UpperCase":
                return str.substring(i2).toUpperCase();
            case "UpperCaseWithDots":
                return dots(str, i2, true);
            case "NeverUseThisValueExceptDefaultValue":
            case "CamelCase":
                int i3 = length - i2;
                char[] andSet = charsCache.getAndSet(null);
                if (andSet == null || andSet.length < i3) {
                    andSet = new char[Math.max(32, i3)];
                }
                try {
                    str.getChars(i2, length, andSet, 0);
                    char c2 = andSet[0];
                    boolean z = andSet.length > 1 && (c = andSet[1]) >= 'A' && c <= 'Z';
                    if (c2 >= 'A' && c2 <= 'Z' && !z) {
                        andSet[0] = (char) (c2 + ' ');
                    }
                    if (i3 <= 8) {
                        long j = 0;
                        int i4 = 0;
                        while (true) {
                            if (i4 < i3) {
                                char c3 = andSet[i4];
                                if (c3 > 128) {
                                    j = 0;
                                } else {
                                    j = (j << 8) + ((long) c3);
                                    i4++;
                                }
                            }
                        }
                        if (j != 0) {
                            NameCacheEntry[] nameCacheEntryArr = NAME_CACHE;
                            int length2 = ((int) j) & (nameCacheEntryArr.length - 1);
                            NameCacheEntry nameCacheEntry = nameCacheEntryArr[length2];
                            if (nameCacheEntry == null) {
                                String str3 = new String(andSet, 0, i3);
                                nameCacheEntryArr[length2] = new NameCacheEntry(str3, j);
                                charsCache.set(andSet);
                                return str3;
                            }
                            if (nameCacheEntry.value == j) {
                                String str4 = nameCacheEntry.name;
                                charsCache.set(andSet);
                                return str4;
                            }
                        }
                    }
                    String str5 = new String(andSet, 0, i3);
                    charsCache.set(andSet);
                    return str5;
                } catch (Throwable th) {
                    charsCache.set(andSet);
                    throw th;
                }
            case "UpperCaseWithDashes":
                return dashes(str, i2, true);
            case "PascalCase":
                return pascal(str, length, i2);
            case "UpperCamelCaseWithSpaces":
                return upperCamelWith(str, i2, ' ');
            case "KebabCase":
                if (zStartsWith) {
                    i = 2;
                } else if (zStartsWith2) {
                    i = 3;
                }
                StringBuilder sb = new StringBuilder();
                for (int i5 = i; i5 < str.length(); i5++) {
                    char cCharAt = str.charAt(i5);
                    if (cCharAt >= 'A' && cCharAt <= 'Z') {
                        cCharAt = (char) (cCharAt + ' ');
                        if (i5 > i) {
                            sb.append('-');
                        }
                    }
                    sb.append(cCharAt);
                }
                return sb.toString();
            case "CamelCase1x":
                char[] cArr = new char[length - i2];
                str.getChars(i2, length, cArr, 0);
                char c4 = cArr[0];
                if (c4 >= 'A' && c4 <= 'Z') {
                    cArr[0] = (char) (c4 + ' ');
                }
                return new String(cArr);
            case "UpperCaseWithUnderScores":
                return underScores(str, i2, true);
            case "SnakeCase":
                return snakeCase(str, i2);
            default:
                throw new JSONException("TODO : " + str2);
        }
    }

    public static String pascal(String str, int i, int i2) {
        char c;
        char c2;
        int i3 = i - i2;
        char[] cArr = new char[i3];
        str.getChars(i2, i, cArr, 0);
        char c3 = cArr[0];
        if (c3 >= 'a' && c3 <= 'z' && i3 > 1) {
            cArr[0] = (char) (c3 - ' ');
        } else if (c3 == '_' && i3 > 2 && (c = cArr[1]) >= 'a' && c <= 'z' && (c2 = cArr[2]) >= 'a' && c2 <= 'z') {
            cArr[1] = (char) (c - ' ');
        }
        return new String(cArr);
    }

    public static String fieldName(String str, String str2) {
        int i;
        char cCharAt;
        char cCharAt2;
        if (str2 == null) {
            str2 = "CamelCase";
        }
        if (str == null || str.isEmpty()) {
            return str;
        }
        switch (str2) {
            case "UpperCase":
                return str.toUpperCase();
            case "UpperCaseWithDots":
                return dots(str, 0, true);
            case "NeverUseThisValueExceptDefaultValue":
            case "NoChange":
            case "CamelCase":
                char cCharAt3 = str.charAt(0);
                char cCharAt4 = str.length() > 1 ? str.charAt(1) : (char) 0;
                if (cCharAt3 < 'A' || cCharAt3 > 'Z' || str.length() <= 1 || (cCharAt4 >= 'A' && cCharAt4 <= 'Z')) {
                    return str;
                }
                char[] charArray = str.toCharArray();
                charArray[0] = (char) (cCharAt3 + ' ');
                return new String(charArray);
            case "LowerCaseWithUnderScores":
                return underScores(str, 0, false);
            case "UpperCamelCaseWithUnderScores":
                return upperCamelWith(str, 0, '_');
            case "UpperCaseWithDashes":
                return dashes(str, 0, true);
            case "UpperCamelCaseWithDashes":
                return upperCamelWith(str, 0, '-');
            case "UpperCamelCaseWithDots":
                return upperCamelWith(str, 0, '.');
            case "LowerCaseWithDots":
                return dots(str, 0, false);
            case "PascalCase":
                char cCharAt5 = str.charAt(0);
                if (cCharAt5 >= 'a' && cCharAt5 <= 'z' && str.length() > 1 && (cCharAt2 = str.charAt(1)) >= 'a' && cCharAt2 <= 'z') {
                    char[] charArray2 = str.toCharArray();
                    charArray2[0] = (char) (cCharAt5 - ' ');
                    return new String(charArray2);
                }
                if (cCharAt5 != '_' || str.length() <= 1 || (cCharAt = str.charAt(1)) < 'a' || cCharAt > 'z') {
                    return str;
                }
                char[] charArray3 = str.toCharArray();
                charArray3[1] = (char) (cCharAt - ' ');
                return new String(charArray3);
            case "UpperCamelCaseWithSpaces":
                return upperCamelWith(str, 0, ' ');
            case "KebabCase":
                StringBuilder sb = new StringBuilder();
                for (i = 0; i < str.length(); i++) {
                    char cCharAt6 = str.charAt(i);
                    if (cCharAt6 >= 'A' && cCharAt6 <= 'Z') {
                        cCharAt6 = (char) (cCharAt6 + ' ');
                        if (i > 0) {
                            sb.append('-');
                        }
                    }
                    sb.append(cCharAt6);
                }
                return sb.toString();
            case "LowerCase":
                return str.toLowerCase();
            case "LowerCaseWithDashes":
                return dashes(str, 0, false);
            case "CamelCase1x":
                char cCharAt7 = str.charAt(0);
                if (cCharAt7 < 'A' || cCharAt7 > 'Z' || str.length() <= 1) {
                    return str;
                }
                char[] charArray4 = str.toCharArray();
                charArray4[0] = (char) (cCharAt7 + ' ');
                return new String(charArray4);
            case "UpperCaseWithUnderScores":
                return underScores(str, 0, true);
            case "SnakeCase":
                return snakeCase(str, 0);
            default:
                throw new JSONException("TODO : " + str2);
        }
    }

    public static String snakeCase(String str, int i) {
        int length = str.length();
        char[] andSet = TypeUtils.CHARS_UPDATER.getAndSet(TypeUtils.CACHE, null);
        if (andSet == null) {
            andSet = new char[128];
        }
        int i2 = i;
        int i3 = 0;
        while (i2 < length) {
            try {
                char cCharAt = str.charAt(i2);
                if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    cCharAt = (char) (cCharAt + ' ');
                    if (i2 > i) {
                        andSet[i3] = '_';
                        i3++;
                    }
                }
                andSet[i3] = cCharAt;
                i2++;
                i3++;
            } catch (Throwable th) {
                TypeUtils.CHARS_UPDATER.set(TypeUtils.CACHE, andSet);
                throw th;
            }
        }
        String str2 = new String(andSet, 0, i3);
        TypeUtils.CHARS_UPDATER.set(TypeUtils.CACHE, andSet);
        return str2;
    }

    public static String upperCamelWith(String str, int i, char c) {
        int i2;
        char cCharAt;
        char cCharAt2;
        int i3;
        int i4;
        char cCharAt3;
        int i5;
        char cCharAt4;
        int i6;
        char cCharAt5;
        int length = str.length();
        char[] andSet = TypeUtils.CHARS_UPDATER.getAndSet(TypeUtils.CACHE, null);
        if (andSet == null) {
            andSet = new char[128];
        }
        int i7 = i;
        int i8 = 0;
        while (i7 < length) {
            try {
                char cCharAt6 = str.charAt(i7);
                if (i7 == i) {
                    if (cCharAt6 >= 'a' && cCharAt6 <= 'z' && (i6 = i7 + 1) < length && (cCharAt5 = str.charAt(i6)) >= 'a' && cCharAt5 <= 'z') {
                        cCharAt6 = (char) (cCharAt6 - ' ');
                    } else if (cCharAt6 == '_' && (i5 = i7 + 1) < length && (cCharAt4 = str.charAt(i5)) >= 'a' && cCharAt4 <= 'z') {
                        andSet[i8] = cCharAt6;
                        cCharAt6 = (char) (cCharAt4 - ' ');
                        i8++;
                        i7 = i5;
                    }
                } else if (cCharAt6 < 'A' || cCharAt6 > 'Z' || (i4 = i7 + 1) >= length || ((cCharAt3 = str.charAt(i4)) >= 'A' && cCharAt3 <= 'Z')) {
                    if (cCharAt6 >= 'A' && cCharAt6 <= 'Z' && i7 > i && (i2 = i7 + 1) < length && (cCharAt = str.charAt(i2)) >= 'A' && cCharAt <= 'Z' && (cCharAt2 = str.charAt(i7 - 1)) >= 'a' && cCharAt2 <= 'z') {
                        i3 = i8 + 1;
                        andSet[i8] = c;
                        i8 = i3;
                    }
                } else if (i7 > i) {
                    i3 = i8 + 1;
                    andSet[i8] = c;
                    i8 = i3;
                }
                andSet[i8] = cCharAt6;
                i7++;
                i8++;
            } catch (Throwable th) {
                TypeUtils.CHARS_UPDATER.set(TypeUtils.CACHE, andSet);
                throw th;
            }
        }
        String str2 = new String(andSet, 0, i8);
        TypeUtils.CHARS_UPDATER.set(TypeUtils.CACHE, andSet);
        return str2;
    }

    public static String underScores(String str, int i, boolean z) {
        int i2;
        int length = str.length();
        char[] andSet = TypeUtils.CHARS_UPDATER.getAndSet(TypeUtils.CACHE, null);
        if (andSet == null) {
            andSet = new char[128];
        }
        int i3 = i;
        int i4 = 0;
        while (i3 < length) {
            try {
                char cCharAt = str.charAt(i3);
                if (z) {
                    if (cCharAt < 'A' || cCharAt > 'Z') {
                        if (cCharAt >= 'a' && cCharAt <= 'z') {
                            i2 = cCharAt - ' ';
                            cCharAt = (char) i2;
                        }
                    } else if (i3 > i) {
                        andSet[i4] = '_';
                        i4++;
                    }
                } else if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    if (i3 > i) {
                        andSet[i4] = '_';
                        i4++;
                    }
                    i2 = cCharAt + ' ';
                    cCharAt = (char) i2;
                }
                andSet[i4] = cCharAt;
                i3++;
                i4++;
            } catch (Throwable th) {
                TypeUtils.CHARS_UPDATER.set(TypeUtils.CACHE, andSet);
                throw th;
            }
        }
        String str2 = new String(andSet, 0, i4);
        TypeUtils.CHARS_UPDATER.set(TypeUtils.CACHE, andSet);
        return str2;
    }

    public static String dashes(String str, int i, boolean z) {
        int i2;
        int length = str.length();
        char[] andSet = TypeUtils.CHARS_UPDATER.getAndSet(TypeUtils.CACHE, null);
        if (andSet == null) {
            andSet = new char[128];
        }
        int i3 = i;
        int i4 = 0;
        while (i3 < length) {
            try {
                char cCharAt = str.charAt(i3);
                if (z) {
                    if (cCharAt < 'A' || cCharAt > 'Z') {
                        if (cCharAt >= 'a' && cCharAt <= 'z') {
                            i2 = cCharAt - ' ';
                            cCharAt = (char) i2;
                        }
                    } else if (i3 > i) {
                        andSet[i4] = '-';
                        i4++;
                    }
                } else if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    if (i3 > i) {
                        andSet[i4] = '-';
                        i4++;
                    }
                    i2 = cCharAt + ' ';
                    cCharAt = (char) i2;
                }
                andSet[i4] = cCharAt;
                i3++;
                i4++;
            } catch (Throwable th) {
                TypeUtils.CHARS_UPDATER.set(TypeUtils.CACHE, andSet);
                throw th;
            }
        }
        String str2 = new String(andSet, 0, i4);
        TypeUtils.CHARS_UPDATER.set(TypeUtils.CACHE, andSet);
        return str2;
    }

    public static String dots(String str, int i, boolean z) {
        int i2;
        int length = str.length();
        char[] andSet = TypeUtils.CHARS_UPDATER.getAndSet(TypeUtils.CACHE, null);
        if (andSet == null) {
            andSet = new char[128];
        }
        int i3 = i;
        int i4 = 0;
        while (i3 < length) {
            try {
                char cCharAt = str.charAt(i3);
                if (z) {
                    if (cCharAt < 'A' || cCharAt > 'Z') {
                        if (cCharAt >= 'a' && cCharAt <= 'z') {
                            i2 = cCharAt - ' ';
                            cCharAt = (char) i2;
                        }
                    } else if (i3 > i) {
                        andSet[i4] = '.';
                        i4++;
                    }
                } else if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    if (i3 > i) {
                        andSet[i4] = '.';
                        i4++;
                    }
                    i2 = cCharAt + ' ';
                    cCharAt = (char) i2;
                }
                andSet[i4] = cCharAt;
                i3++;
                i4++;
            } catch (Throwable th) {
                TypeUtils.CHARS_UPDATER.set(TypeUtils.CACHE, andSet);
                throw th;
            }
        }
        String str2 = new String(andSet, 0, i4);
        TypeUtils.CHARS_UPDATER.set(TypeUtils.CACHE, andSet);
        return str2;
    }

    public static Type getFieldType(TypeReference typeReference, Class<?> cls, Member member, Type type) {
        Class<?> declaringClass = member == null ? null : member.getDeclaringClass();
        while (cls != Object.class) {
            Type type2 = typeReference == null ? null : typeReference.getType();
            if (declaringClass == cls) {
                return resolve(type2, declaringClass, type, new HashMap());
            }
            Type genericSuperclass = cls.getGenericSuperclass();
            if (genericSuperclass == null) {
                break;
            }
            typeReference = TypeReference.get(resolve(type2, cls, genericSuperclass, new HashMap()));
            cls = typeReference.getRawType();
        }
        return null;
    }

    public static Type getParamType(TypeReference typeReference, Class<?> cls, Class cls2, Type type) {
        while (cls != Object.class) {
            if (cls2 == cls) {
                return resolve(typeReference.getType(), cls2, type, new HashMap());
            }
            typeReference = TypeReference.get(resolve(typeReference.getType(), cls, cls.getGenericSuperclass(), new HashMap()));
            cls = typeReference.getRawType();
        }
        return null;
    }

    public static ParameterizedType newParameterizedTypeWithOwner(Type type, Type type2, Type... typeArr) {
        return new ParameterizedTypeImpl(type, type2, typeArr);
    }

    public static GenericArrayType arrayOf(Type type) {
        return new GenericArrayTypeImpl(type);
    }

    public static WildcardType subtypeOf(Type type) {
        Type[] upperBounds;
        if (type instanceof WildcardType) {
            upperBounds = ((WildcardType) type).getUpperBounds();
        } else {
            upperBounds = new Type[]{type};
        }
        return new WildcardTypeImpl(upperBounds, EMPTY_TYPE_ARRAY);
    }

    public static WildcardType supertypeOf(Type type) {
        Type[] lowerBounds;
        Type[] typeArr = {Object.class};
        if (type instanceof WildcardType) {
            lowerBounds = ((WildcardType) type).getLowerBounds();
        } else {
            lowerBounds = new Type[]{type};
        }
        return new WildcardTypeImpl(typeArr, lowerBounds);
    }

    public static Type canonicalize(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new GenericArrayTypeImpl(canonicalize(cls.getComponentType())) : cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new ParameterizedTypeImpl(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new GenericArrayTypeImpl(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new WildcardTypeImpl(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    public static Class<?> getRawType(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            checkArgument(rawType instanceof Class);
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance(getRawType(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return getRawType(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    public static boolean equal(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static boolean equals(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            return equal(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return equals(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    public static int hashCodeOrZero(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public static String typeToString(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    public static Type getGenericSupertype(Type type, Class<?> cls, Class<?> cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i = 0; i < length; i++) {
                Class<?> cls3 = interfaces[i];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return getGenericSupertype(cls.getGenericInterfaces()[i], interfaces[i], cls2);
                }
            }
        }
        if (cls != null && !cls.isInterface()) {
            while (cls != Object.class) {
                Class<? super Object> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return getGenericSupertype(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x00e0, code lost:
    
        if (r0 == null) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00e2, code lost:
    
        r12.put(r0, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e5, code lost:
    
        return r11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.Map, java.util.Map<java.lang.reflect.TypeVariable<?>, java.lang.reflect.Type>] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Type resolve(Type type, Class<?> cls, Type type2, Map<TypeVariable<?>, Type> map) {
        Type typeResolve;
        Type typeNewParameterizedTypeWithOwner;
        TypeVariable typeVariable = null;
        while (true) {
            if (type2 instanceof TypeVariable) {
                TypeVariable typeVariable2 = (TypeVariable) type2;
                Type type3 = (Type) map.get(typeVariable2);
                if (type3 != null) {
                    return type3 == Void.TYPE ? type2 : type3;
                }
                map.put(typeVariable2, Void.TYPE);
                if (typeVariable == null) {
                    typeVariable = typeVariable2;
                }
                type2 = resolveTypeVariable(type, cls, typeVariable2);
                if (type2 == typeVariable2) {
                    break;
                }
            } else if (type2 instanceof Class) {
                Class cls2 = (Class) type2;
                if (cls2.isArray()) {
                    Class<?> componentType = cls2.getComponentType();
                    Type typeResolve2 = resolve(type, cls, componentType, map);
                    if (equal(componentType, typeResolve2)) {
                        type2 = cls2;
                    } else {
                        typeNewParameterizedTypeWithOwner = arrayOf(typeResolve2);
                        type2 = typeNewParameterizedTypeWithOwner;
                    }
                } else if (type2 instanceof GenericArrayType) {
                    type2 = (GenericArrayType) type2;
                    Type genericComponentType = type2.getGenericComponentType();
                    Type typeResolve3 = resolve(type, cls, genericComponentType, map);
                    if (!equal(genericComponentType, typeResolve3)) {
                        typeNewParameterizedTypeWithOwner = arrayOf(typeResolve3);
                        type2 = typeNewParameterizedTypeWithOwner;
                    }
                } else {
                    if (type2 instanceof ParameterizedType) {
                        type2 = (ParameterizedType) type2;
                        Type ownerType = type2.getOwnerType();
                        Type typeResolve4 = resolve(type, cls, ownerType, map);
                        boolean z = !equal(typeResolve4, ownerType);
                        Type[] actualTypeArguments = type2.getActualTypeArguments();
                        int length = actualTypeArguments.length;
                        for (int i = 0; i < length; i++) {
                            Type type4 = actualTypeArguments[i];
                            if (type4 != String.class) {
                                Type typeResolve5 = resolve(type, cls, type4, map);
                                if (!equal(typeResolve5, type4)) {
                                    if (!z) {
                                        actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                        z = true;
                                    }
                                    actualTypeArguments[i] = typeResolve5;
                                }
                            }
                        }
                        if (z) {
                            typeNewParameterizedTypeWithOwner = newParameterizedTypeWithOwner(typeResolve4, type2.getRawType(), actualTypeArguments);
                            type2 = typeNewParameterizedTypeWithOwner;
                        }
                    } else if (type2 instanceof WildcardType) {
                        WildcardType wildcardType = (WildcardType) type2;
                        Type[] lowerBounds = wildcardType.getLowerBounds();
                        Type[] upperBounds = wildcardType.getUpperBounds();
                        if (lowerBounds.length == 1) {
                            Type typeResolve6 = resolve(type, cls, lowerBounds[0], map);
                            if (typeResolve6 != lowerBounds[0]) {
                                type2 = supertypeOf(typeResolve6);
                            }
                        } else if (upperBounds.length == 1 && (typeResolve = resolve(type, cls, upperBounds[0], map)) != upperBounds[0]) {
                            type2 = subtypeOf(typeResolve);
                        }
                    }
                }
            }
        }
    }

    public static Type resolveTypeVariable(Type type, Class<?> cls, TypeVariable<?> typeVariable) {
        Class<?> clsDeclaringClassOf = declaringClassOf(typeVariable);
        if (clsDeclaringClassOf == null) {
            return typeVariable;
        }
        Type genericSupertype = getGenericSupertype(type, cls, clsDeclaringClassOf);
        if (!(genericSupertype instanceof ParameterizedType)) {
            return typeVariable;
        }
        return ((ParameterizedType) genericSupertype).getActualTypeArguments()[indexOf(clsDeclaringClassOf.getTypeParameters(), typeVariable)];
    }

    public static int indexOf(Object[] objArr, Object obj) {
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            if (obj.equals(objArr[i])) {
                return i;
            }
        }
        throw new NoSuchElementException();
    }

    public static Class<?> declaringClassOf(TypeVariable<?> typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    public static void checkNotPrimitive(Type type) {
        checkArgument(((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true);
    }

    public static <A extends Annotation> A findAnnotation(AnnotatedElement annotatedElement, Class<A> cls) {
        if (cls == null) {
            throw new NullPointerException("annotationType must not be null");
        }
        return (A) annotatedElement.getAnnotation(cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <A extends Annotation> A findAnnotation(Annotation annotation, Class<A> cls) {
        if (annotation == 0) {
            throw new NullPointerException("annotation must not be null");
        }
        if (cls == null) {
            throw new NullPointerException("annotationType must not be null");
        }
        if (annotation.annotationType() == cls) {
            return annotation;
        }
        return null;
    }

    public static String[] lookupParameterNames(Constructor constructor) {
        Class declaringClass = constructor.getDeclaringClass();
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        if (Throwable.class.isAssignableFrom(declaringClass)) {
            int length = parameterTypes.length;
            if (length == 1) {
                Class<?> cls = parameterTypes[0];
                if (cls == String.class) {
                    return new String[]{"message"};
                }
                if (Throwable.class.isAssignableFrom(cls)) {
                    return new String[]{"cause"};
                }
            } else if (length == 2 && parameterTypes[0] == String.class && Throwable.class.isAssignableFrom(parameterTypes[1])) {
                return new String[]{"message", "cause"};
            }
        }
        int length2 = parameterTypes.length;
        String[] strArr = new String[length2];
        if (length2 > 0 && parameterTypes[0] == declaringClass.getDeclaringClass() && !Modifier.isStatic(declaringClass.getModifiers())) {
            strArr[0] = "this.$0";
        }
        return strArr;
    }

    public static final class ParameterizedTypeImpl implements ParameterizedType, Serializable {
        private static final long serialVersionUID = 0;
        private final Type ownerType;
        private final Type rawType;
        private final Type[] typeArguments;

        public ParameterizedTypeImpl(Type type, Type type2, Type... typeArr) {
            if (type2 instanceof Class) {
                Class cls = (Class) type2;
                boolean z = true;
                boolean z2 = Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() == null;
                if (type == null && !z2) {
                    z = false;
                }
                BeanUtils.checkArgument(z);
            }
            this.ownerType = type == null ? null : BeanUtils.canonicalize(type);
            this.rawType = BeanUtils.canonicalize(type2);
            Type[] typeArr2 = (Type[]) typeArr.clone();
            this.typeArguments = typeArr2;
            int length = typeArr2.length;
            for (int i = 0; i < length; i++) {
                BeanUtils.checkNotNull(this.typeArguments[i]);
                BeanUtils.checkNotPrimitive(this.typeArguments[i]);
                Type[] typeArr3 = this.typeArguments;
                typeArr3[i] = BeanUtils.canonicalize(typeArr3[i]);
            }
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.typeArguments.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.rawType;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.ownerType;
        }

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && BeanUtils.equals(this, (ParameterizedType) obj);
        }

        public int hashCode() {
            return (Arrays.hashCode(this.typeArguments) ^ this.rawType.hashCode()) ^ BeanUtils.hashCodeOrZero(this.ownerType);
        }

        public String toString() {
            int length = this.typeArguments.length;
            if (length == 0) {
                return BeanUtils.typeToString(this.rawType);
            }
            StringBuilder sb = new StringBuilder((length + 1) * 30);
            sb.append(BeanUtils.typeToString(this.rawType));
            sb.append("<");
            sb.append(BeanUtils.typeToString(this.typeArguments[0]));
            for (int i = 1; i < length; i++) {
                sb.append(", ");
                sb.append(BeanUtils.typeToString(this.typeArguments[i]));
            }
            sb.append(">");
            return sb.toString();
        }
    }

    public static final class GenericArrayTypeImpl implements GenericArrayType, Serializable {
        private static final long serialVersionUID = 0;
        private final Type componentType;

        public GenericArrayTypeImpl(Type type) {
            this.componentType = BeanUtils.canonicalize(type);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.componentType;
        }

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && BeanUtils.equals(this, (GenericArrayType) obj);
        }

        public int hashCode() {
            return this.componentType.hashCode();
        }

        public String toString() {
            return BeanUtils.typeToString(this.componentType) + "[]";
        }
    }

    public static final class WildcardTypeImpl implements WildcardType, Serializable {
        private static final long serialVersionUID = 0;
        private final Type lowerBound;
        private final Type upperBound;

        public WildcardTypeImpl(Type[] typeArr, Type[] typeArr2) {
            BeanUtils.checkArgument(typeArr2.length <= 1);
            BeanUtils.checkArgument(typeArr.length == 1);
            if (typeArr2.length == 1) {
                BeanUtils.checkNotNull(typeArr2[0]);
                BeanUtils.checkNotPrimitive(typeArr2[0]);
                BeanUtils.checkArgument(typeArr[0] == Object.class);
                this.lowerBound = BeanUtils.canonicalize(typeArr2[0]);
                this.upperBound = Object.class;
                return;
            }
            BeanUtils.checkNotNull(typeArr[0]);
            BeanUtils.checkNotPrimitive(typeArr[0]);
            this.lowerBound = null;
            this.upperBound = BeanUtils.canonicalize(typeArr[0]);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.upperBound};
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.lowerBound;
            return type != null ? new Type[]{type} : BeanUtils.EMPTY_TYPE_ARRAY;
        }

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && BeanUtils.equals(this, (WildcardType) obj);
        }

        public int hashCode() {
            Type type = this.lowerBound;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.upperBound.hashCode() + 31);
        }

        public String toString() {
            if (this.lowerBound != null) {
                return "? super " + BeanUtils.typeToString(this.lowerBound);
            }
            if (this.upperBound == Object.class) {
                return "?";
            }
            return "? extends " + BeanUtils.typeToString(this.upperBound);
        }
    }

    public static void checkArgument(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static <T> T checkNotNull(T t) {
        t.getClass();
        return t;
    }

    public static boolean isNoneStaticMemberClass(Class cls, Class cls2) {
        Class<?> enclosingClass = cls2.getEnclosingClass();
        if (enclosingClass == null || !(cls == null || cls.equals(enclosingClass))) {
            return false;
        }
        ConcurrentMap<Class, Constructor[]> concurrentMap = constructorCache;
        Constructor[] declaredConstructors = concurrentMap.get(cls2);
        if (declaredConstructors == null) {
            declaredConstructors = cls2.getDeclaredConstructors();
            concurrentMap.put(cls2, declaredConstructors);
        }
        if (declaredConstructors.length == 0) {
            return false;
        }
        Class<?>[] parameterTypes = declaredConstructors[0].getParameterTypes();
        if (parameterTypes.length == 0) {
            return false;
        }
        return enclosingClass.equals(parameterTypes[0]);
    }

    public static void setNoneStaticMemberClassParent(Object obj, Object obj2) {
        if (obj == null) {
            return;
        }
        Class<?> cls = obj.getClass();
        Field[] declaredFields = declaredFieldCache.get(cls);
        if (declaredFields == null) {
            declaredFields = cls.getDeclaredFields();
            int length = declaredFields.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (Modifier.isStatic(declaredFields[i].getModifiers())) {
                    ArrayList arrayList = new ArrayList(declaredFields.length);
                    for (Field field : declaredFields) {
                        if (!Modifier.isStatic(field.getModifiers())) {
                            arrayList.add(field);
                        }
                    }
                    declaredFields = (Field[]) arrayList.toArray(new Field[arrayList.size()]);
                } else {
                    i++;
                }
            }
            fieldCache.put(cls, declaredFields);
        }
        Field field2 = null;
        for (Field field3 : declaredFields) {
            if ("this$0".equals(field3.getName())) {
                field2 = field3;
            }
        }
        if (field2 != null) {
            field2.setAccessible(true);
            try {
                field2.set(obj, obj2);
            } catch (IllegalAccessException unused) {
                throw new JSONException("setNoneStaticMemberClassParent error, class " + cls);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void processJSONType1x(BeanInfo beanInfo, Annotation annotation, Method method) {
        Object objInvoke;
        try {
            objInvoke = method.invoke(annotation, new Object[0]);
            switch (method.getName()) {
                case "seeAlso":
                    Class[] clsArr = (Class[]) objInvoke;
                    if (clsArr.length != 0) {
                        beanInfo.seeAlso = clsArr;
                        break;
                    }
                    break;
                case "typeName":
                    String str = (String) objInvoke;
                    if (!str.isEmpty()) {
                        beanInfo.typeName = str;
                        break;
                    }
                    break;
                case "typeKey":
                    String str2 = (String) objInvoke;
                    if (!str2.isEmpty()) {
                        beanInfo.typeKey = str2;
                        break;
                    }
                    break;
                case "alphabetic":
                    if (!((Boolean) objInvoke).booleanValue()) {
                        beanInfo.alphabetic = false;
                        break;
                    }
                    break;
                case "serializeFeatures":
                case "serialzeFeatures":
                    for (Enum r0 : (Enum[]) objInvoke) {
                        switch (r0.name()) {
                            case "WriteMapNullValue":
                                beanInfo.writerFeatures |= JSONWriter.Feature.WriteNulls.mask;
                                break;
                            case "WriteNullListAsEmpty":
                                beanInfo.writerFeatures |= JSONWriter.Feature.WriteNullListAsEmpty.mask;
                                break;
                            case "WriteNullStringAsEmpty":
                                beanInfo.writerFeatures |= JSONWriter.Feature.WriteNullStringAsEmpty.mask;
                                break;
                            case "WriteNullNumberAsZero":
                                beanInfo.writerFeatures |= JSONWriter.Feature.WriteNullNumberAsZero.mask;
                                break;
                            case "WriteNullBooleanAsFalse":
                                beanInfo.writerFeatures |= JSONWriter.Feature.WriteNullBooleanAsFalse.mask;
                                break;
                            case "BrowserCompatible":
                                beanInfo.writerFeatures |= JSONWriter.Feature.BrowserCompatible.mask;
                                break;
                            case "WriteClassName":
                                beanInfo.writerFeatures |= JSONWriter.Feature.WriteClassName.mask;
                                break;
                            case "WriteNonStringValueAsString":
                                beanInfo.writerFeatures |= JSONWriter.Feature.WriteNonStringValueAsString.mask;
                                break;
                            case "WriteEnumUsingToString":
                                beanInfo.writerFeatures |= JSONWriter.Feature.WriteEnumUsingToString.mask;
                                break;
                            case "NotWriteRootClassName":
                                beanInfo.writerFeatures |= JSONWriter.Feature.NotWriteRootClassName.mask;
                                break;
                            case "IgnoreErrorGetter":
                                beanInfo.writerFeatures |= JSONWriter.Feature.IgnoreErrorGetter.mask;
                                break;
                        }
                    }
                    break;
                case "serializeEnumAsJavaBean":
                    if (((Boolean) objInvoke).booleanValue()) {
                        beanInfo.writeEnumAsJavaBean = true;
                        break;
                    }
                    break;
                case "naming":
                    beanInfo.namingStrategy = ((Enum) objInvoke).name();
                    break;
                case "ignores":
                    String[] strArr = (String[]) objInvoke;
                    if (strArr.length != 0) {
                        if (beanInfo.ignores == null) {
                            beanInfo.ignores = strArr;
                        } else {
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            for (String str3 : beanInfo.ignores) {
                                linkedHashSet.add(str3);
                            }
                            Collections.addAll(linkedHashSet, strArr);
                            beanInfo.ignores = (String[]) linkedHashSet.toArray(new String[linkedHashSet.size()]);
                        }
                        break;
                    }
                    break;
                case "includes":
                    String[] strArr2 = (String[]) objInvoke;
                    if (strArr2.length != 0) {
                        beanInfo.includes = strArr2;
                        break;
                    }
                    break;
                case "orders":
                    String[] strArr3 = (String[]) objInvoke;
                    if (strArr3.length != 0) {
                        beanInfo.orders = strArr3;
                        break;
                    }
                    break;
            }
        } catch (Throwable unused) {
        }
    }
}
