package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.PropertyNamingStrategy;
import com.alibaba.fastjson2.TypeReference;
import com.alibaba.fastjson2.annotation.JSONField;
import com.alibaba.fastjson2.codec.BeanInfo;
import com.alibaba.fastjson2.codec.FieldInfo;
import com.alibaba.fastjson2.function.BiConsumer;
import com.alibaba.fastjson2.function.Consumer;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.function.Supplier;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.TypeUtils;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectReaderCreator {
    public static final ObjectReaderCreator INSTANCE = new ObjectReaderCreator();

    public <T> ObjectReader<T> createObjectReaderNoneDefaultConstructor(Constructor constructor, String... strArr) {
        Function<Map<Long, Object>, T> functionCreateFunction = createFunction(constructor, strArr);
        Class<T> declaringClass = constructor.getDeclaringClass();
        return createObjectReaderNoneDefaultConstructor(declaringClass, functionCreateFunction, createFieldReaders(JSONFactory.defaultObjectReaderProvider, declaringClass, declaringClass, constructor, constructor.getParameterTypes(), strArr));
    }

    public <T> ObjectReader<T> createObjectReaderNoneDefaultConstructor(Class cls, Function<Map<Long, Object>, T> function, FieldReader... fieldReaderArr) {
        return new ObjectReaderNoneDefaultConstructor(cls, null, null, 0L, function, null, fieldReaderArr, null, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FieldReader[] createFieldReaders(ObjectReaderProvider objectReaderProvider, Class cls, Type type, AccessibleObject accessibleObject, Class[] clsArr, String... strArr) {
        Annotation[][] annotationArr;
        Class<?> cls2;
        Type[] typeArr;
        Class<?> declaringClass;
        Type[] genericParameterTypes;
        Annotation[][] parameterAnnotations;
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Field declaredField;
        AccessibleObject accessibleObject2 = accessibleObject;
        String[] strArr2 = strArr;
        boolean z = accessibleObject2 instanceof Constructor;
        if (z) {
            Constructor constructor = (Constructor) accessibleObject2;
            declaringClass = constructor.getDeclaringClass();
            genericParameterTypes = constructor.getGenericParameterTypes();
            parameterAnnotations = constructor.getParameterAnnotations();
        } else if (accessibleObject2 instanceof Method) {
            Method method = (Method) accessibleObject2;
            declaringClass = method.getDeclaringClass();
            genericParameterTypes = method.getGenericParameterTypes();
            parameterAnnotations = method.getParameterAnnotations();
        } else {
            annotationArr = null;
            cls2 = null;
            typeArr = null;
            FieldReader[] fieldReaderArr = new FieldReader[clsArr.length];
            i = 0;
            while (i < clsArr.length) {
                FieldInfo fieldInfo = new FieldInfo();
                if (i < strArr2.length) {
                    str = strArr2[i];
                } else {
                    str = "arg" + i;
                }
                String str6 = str;
                if (z) {
                    Constructor constructor2 = (Constructor) accessibleObject2;
                    str2 = str6;
                    str3 = "arg";
                    objectReaderProvider.getFieldInfo(fieldInfo, cls2, constructor2, i, annotationArr);
                } else {
                    str2 = str6;
                    str3 = "arg";
                }
                if (z && (declaredField = BeanUtils.getDeclaredField(cls2, str2)) != null) {
                    objectReaderProvider.getFieldInfo(fieldInfo, cls2, declaredField);
                }
                String str7 = fieldInfo.fieldName;
                String str8 = (str7 == null || str7.isEmpty()) ? str2 : fieldInfo.fieldName;
                if (str8 == null) {
                    str4 = str3 + i;
                } else {
                    str4 = str8;
                }
                if (str2 == null) {
                    str5 = str3 + i;
                } else {
                    str5 = str2;
                }
                Type type2 = typeArr[i];
                int i2 = i;
                FieldReader[] fieldReaderArr2 = fieldReaderArr;
                Class<?> cls3 = cls2;
                fieldReaderArr2[i2] = createFieldReaderParam(null, null, str4, i2, fieldInfo.features, fieldInfo.format, fieldInfo.locale, fieldInfo.defaultValue, type2, clsArr[i], str5, cls3, getInitReader(objectReaderProvider, type2, clsArr[i], fieldInfo));
                i = i2 + 1;
                accessibleObject2 = accessibleObject;
                fieldReaderArr = fieldReaderArr2;
                cls2 = cls3;
                strArr2 = strArr;
            }
            return fieldReaderArr;
        }
        annotationArr = parameterAnnotations;
        cls2 = declaringClass;
        typeArr = genericParameterTypes;
        FieldReader[] fieldReaderArr3 = new FieldReader[clsArr.length];
        i = 0;
        while (i < clsArr.length) {
        }
        return fieldReaderArr3;
    }

    public <T> Function<Map<Long, Object>, T> createFactoryFunction(Method method, String... strArr) {
        method.setAccessible(true);
        return new FactoryFunction(method, strArr);
    }

    public <T> Function<Map<Long, Object>, T> createFunction(Constructor constructor, String... strArr) {
        constructor.setAccessible(true);
        return new ConstructorFunction(null, constructor, null, null, null, strArr);
    }

    public <T> Function<Map<Long, Object>, T> createFunction(Constructor constructor, Constructor constructor2, String... strArr) {
        if (constructor2 == null) {
            constructor.setAccessible(true);
        } else {
            constructor2.setAccessible(true);
        }
        return new ConstructorFunction(null, constructor, null, null, constructor2, strArr);
    }

    public <T> ObjectReader<T> createObjectReaderSeeAlso(Class<T> cls, String str, Class[] clsArr, String[] strArr, Class cls2, FieldReader... fieldReaderArr) {
        return new ObjectReaderSeeAlso(cls, createSupplier(cls), str, clsArr, strArr, cls2, fieldReaderArr);
    }

    public <T> ObjectReader<T> createObjectReaderWithBuilder(final Class<T> cls, final Type type, final ObjectReaderProvider objectReaderProvider, final BeanInfo beanInfo) {
        Method method = beanInfo.buildMethod;
        Function functionCreateBuildFunction = method != null ? createBuildFunction(method) : null;
        final Class<T> cls2 = beanInfo.builder;
        String str = beanInfo.builderWithPrefix;
        if (str == null || str.isEmpty()) {
            str = AtomString.ATOM_with;
        }
        final String str2 = str;
        final int length = str2.length();
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final FieldInfo fieldInfo = new FieldInfo();
        BeanUtils.setters(cls2, false, new Consumer() { // from class: com.alibaba.fastjson2.reader.ObjectReaderCreator$$ExternalSyntheticLambda2
            @Override // com.alibaba.fastjson2.function.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$createObjectReaderWithBuilder$0(fieldInfo, objectReaderProvider, cls, str2, cls2, beanInfo, length, linkedHashMap, type, (Method) obj);
            }
        });
        FieldReader[] fieldReaderArr = new FieldReader[linkedHashMap.size()];
        linkedHashMap.values().toArray(fieldReaderArr);
        Arrays.sort(fieldReaderArr);
        return createObjectReader(cls2, 0L, createSupplier(cls2), functionCreateBuildFunction, fieldReaderArr);
    }

    public final /* synthetic */ void lambda$createObjectReaderWithBuilder$0(FieldInfo fieldInfo, ObjectReaderProvider objectReaderProvider, Class cls, String str, Class cls2, BeanInfo beanInfo, int i, Map map, Type type, Method method) {
        int i2;
        String[] strArr;
        String str2;
        fieldInfo.init();
        objectReaderProvider.getFieldInfo(fieldInfo, cls, method);
        if (fieldInfo.ignore) {
            return;
        }
        String name = method.getName();
        String str3 = fieldInfo.fieldName;
        if (str3 == null || str3.isEmpty()) {
            if (name.length() <= str.length() || !name.startsWith(str, 0)) {
                if (method.getDeclaringClass() == Object.class || method.getReturnType() != cls2) {
                    return;
                }
                if (method.getAnnotation(JSONField.class) == null && (beanInfo.readerFeatures & JSONReader.Feature.SupportSmartMatch.mask) == 0) {
                    return;
                }
            } else {
                name = BeanUtils.setterName(name, i);
            }
        } else {
            name = fieldInfo.fieldName;
        }
        String str4 = name;
        if (method.getParameterTypes().length == 0) {
            FieldReader fieldReaderCreateFieldReaderMethod = createFieldReaderMethod(cls2, cls2, str4, fieldInfo.ordinal, fieldInfo.features, fieldInfo.format, fieldInfo.locale, fieldInfo.defaultValue, method.getGenericReturnType(), method.getReturnType(), method, null);
            FieldReader fieldReader = (FieldReader) map.get(str4);
            if (fieldReader == null) {
                map.put(str4, fieldReaderCreateFieldReaderMethod);
                return;
            } else {
                if (fieldReader.compareTo(fieldReaderCreateFieldReaderMethod) > 0) {
                    map.put(str4, fieldReaderCreateFieldReaderMethod);
                    return;
                }
                return;
            }
        }
        Type type2 = method.getGenericParameterTypes()[0];
        Class<?> cls3 = method.getParameterTypes()[0];
        method.setAccessible(true);
        FieldReader fieldReaderCreateFieldReaderMethod2 = createFieldReaderMethod(cls2, type, str4, fieldInfo.ordinal, fieldInfo.features, fieldInfo.format, fieldInfo.locale, fieldInfo.defaultValue, type2, cls3, method, null);
        String str5 = str4;
        FieldReader fieldReader2 = (FieldReader) map.get(str5);
        if (fieldReader2 == null || fieldReader2.compareTo(fieldReaderCreateFieldReaderMethod2) > 0) {
            map.put(str5, fieldReaderCreateFieldReaderMethod2);
        }
        String[] strArr2 = fieldInfo.alternateNames;
        if (strArr2 != null) {
            int i3 = 0;
            while (i3 < strArr2.length) {
                String str6 = strArr2[i3];
                if (!str5.equals(str6) && ((FieldReader) map.get(str6)) == null) {
                    i2 = i3;
                    strArr = strArr2;
                    str2 = str5;
                    map.put(str6, createFieldReaderMethod(cls2, type, str6, fieldInfo.ordinal, fieldInfo.features, fieldInfo.format, fieldInfo.locale, fieldInfo.defaultValue, type2, cls3, method, null));
                } else {
                    i2 = i3;
                    strArr = strArr2;
                    str2 = str5;
                }
                i3 = i2 + 1;
                strArr2 = strArr;
                str5 = str2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> ObjectReader<T> createObjectReaderWithCreator(final Class<T> cls, Type type, final ObjectReaderProvider objectReaderProvider, final BeanInfo beanInfo) {
        Class<?>[] parameterTypes;
        Class<?> declaringClass;
        String[] strArrLookupParameterNames;
        Type[] genericParameterTypes;
        Annotation[][] parameterAnnotations;
        boolean z;
        String[] strArr;
        LinkedHashMap linkedHashMap;
        FieldInfo fieldInfo;
        int i;
        Class<?>[] clsArr;
        String[] strArr2;
        Function<Map<Long, Object>, T> functionCreateFactoryFunction;
        FieldReader[] fieldReaderArr;
        Type type2;
        Class<?> cls2;
        FieldInfo fieldInfo2;
        int i2;
        String[] strArr3;
        String str;
        Class cls3 = cls;
        ObjectReaderProvider objectReaderProvider2 = objectReaderProvider;
        BeanInfo beanInfo2 = beanInfo;
        FieldInfo fieldInfo3 = new FieldInfo();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Constructor constructor = beanInfo2.creatorConstructor;
        if (constructor != null) {
            parameterTypes = constructor.getParameterTypes();
            declaringClass = beanInfo2.creatorConstructor.getDeclaringClass();
            strArrLookupParameterNames = BeanUtils.lookupParameterNames(beanInfo2.creatorConstructor);
            genericParameterTypes = beanInfo2.creatorConstructor.getGenericParameterTypes();
            parameterAnnotations = beanInfo2.creatorConstructor.getParameterAnnotations();
        } else {
            parameterTypes = beanInfo2.createMethod.getParameterTypes();
            declaringClass = beanInfo2.createMethod.getDeclaringClass();
            strArrLookupParameterNames = new String[parameterTypes.length];
            genericParameterTypes = beanInfo2.createMethod.getGenericParameterTypes();
            parameterAnnotations = beanInfo2.createMethod.getParameterAnnotations();
        }
        Class<?>[] clsArr2 = parameterTypes;
        Class<?> cls4 = declaringClass;
        String[] strArr4 = strArrLookupParameterNames;
        Type[] typeArr = genericParameterTypes;
        Annotation[][] annotationArr = parameterAnnotations;
        int i3 = 0;
        while (true) {
            if (i3 >= clsArr2.length) {
                z = true;
                strArr = strArr4;
                linkedHashMap = linkedHashMap2;
                fieldInfo = fieldInfo3;
                i = 0;
                clsArr = clsArr2;
                break;
            }
            fieldInfo3.init();
            Constructor constructor2 = beanInfo2.creatorConstructor;
            if (constructor2 != null) {
                z = true;
                objectReaderProvider.getFieldInfo(fieldInfo3, cls, constructor2, i3, annotationArr);
            } else {
                z = true;
                objectReaderProvider2.getFieldInfo(fieldInfo3, cls3, beanInfo2.createMethod, i3);
            }
            if (clsArr2.length == z && (fieldInfo3.features & 281474976710656L) != 0) {
                strArr = strArr4;
                clsArr = clsArr2;
                linkedHashMap = linkedHashMap2;
                fieldInfo = fieldInfo3;
                i = 0;
                break;
            }
            String str2 = fieldInfo3.fieldName;
            if (str2 == null || str2.isEmpty()) {
                String[] strArr5 = beanInfo2.createParameterNames;
                if (strArr5 != null && i3 < strArr5.length) {
                    str2 = strArr5[i3];
                }
                if (str2 == null || str2.isEmpty()) {
                    str2 = "arg" + i3;
                }
            }
            if (str2.startsWith("arg", 0)) {
                if (strArr4.length > i3) {
                    str2 = strArr4[i3];
                }
            } else {
                strArr4[i3] = str2;
            }
            final String str3 = str2;
            final Class<?> cls5 = clsArr2[i3];
            String[] strArr6 = strArr4;
            int i4 = i3;
            final FieldInfo fieldInfo4 = fieldInfo3;
            BeanUtils.getters(cls3, new Consumer() { // from class: com.alibaba.fastjson2.reader.ObjectReaderCreator$$ExternalSyntheticLambda1
                @Override // com.alibaba.fastjson2.function.Consumer
                public final void accept(Object obj) {
                    ObjectReaderCreator.lambda$createObjectReaderWithCreator$1(cls5, objectReaderProvider, cls, beanInfo, str3, fieldInfo4, (Method) obj);
                }
            });
            if (str3 == null || str3.isEmpty()) {
                str3 = "arg" + i4;
            }
            String str4 = str3;
            Type type3 = typeArr[i4];
            ObjectReader initReader = getInitReader(objectReaderProvider2, type3, cls5, fieldInfo3);
            Class<?>[] clsArr3 = clsArr2;
            LinkedHashMap linkedHashMap3 = linkedHashMap2;
            FieldInfo fieldInfo5 = fieldInfo3;
            FieldReader fieldReaderCreateFieldReaderParam = createFieldReaderParam(cls, type, str4, i4, fieldInfo3.features, fieldInfo3.format, type3, cls5, str4, cls4, initReader);
            String str5 = str4;
            linkedHashMap3.put(str5, fieldReaderCreateFieldReaderParam);
            String[] strArr7 = fieldInfo5.alternateNames;
            if (strArr7 != null) {
                int i5 = 0;
                while (i5 < strArr7.length) {
                    String str6 = strArr7[i5];
                    if (!str5.equals(str6) && ((FieldReader) linkedHashMap3.get(str6)) == null) {
                        fieldInfo2 = fieldInfo5;
                        i2 = i5;
                        strArr3 = strArr7;
                        str = str5;
                        linkedHashMap3.put(str6, createFieldReaderParam(cls, type, str6, i4, fieldInfo5.features, fieldInfo5.format, type3, cls5, str5, cls4, null));
                    } else {
                        i2 = i5;
                        strArr3 = strArr7;
                        str = str5;
                        fieldInfo2 = fieldInfo5;
                    }
                    i5 = i2 + 1;
                    fieldInfo5 = fieldInfo2;
                    strArr7 = strArr3;
                    str5 = str;
                }
            }
            FieldInfo fieldInfo6 = fieldInfo5;
            i3 = i4 + 1;
            objectReaderProvider2 = objectReaderProvider;
            beanInfo2 = beanInfo;
            linkedHashMap2 = linkedHashMap3;
            strArr4 = strArr6;
            clsArr2 = clsArr3;
            fieldInfo3 = fieldInfo6;
            cls3 = cls;
        }
        if (clsArr.length == z) {
            FieldInfo fieldInfo7 = fieldInfo;
            if ((fieldInfo7.features & 281474976710656L) != 0) {
                if (beanInfo.creatorConstructor == null) {
                    type2 = beanInfo.createMethod.getGenericParameterTypes()[i];
                } else {
                    type2 = typeArr[i];
                }
                Type type4 = type2;
                Constructor constructor3 = beanInfo.creatorConstructor;
                if (constructor3 == null) {
                    cls2 = beanInfo.createMethod.getParameterTypes()[i];
                } else {
                    cls2 = constructor3.getParameterTypes()[i];
                }
                Class<?> cls6 = cls2;
                Object objApply = fieldInfo7.defaultValue;
                if (objApply != null && objApply.getClass() != cls6) {
                    Function typeConvert = JSONFactory.getDefaultObjectReaderProvider().getTypeConvert(objApply.getClass(), type4);
                    if (typeConvert != 0) {
                        objApply = typeConvert.apply(objApply);
                    } else {
                        throw new JSONException("illegal defaultValue : " + objApply + ", class " + cls6.getName());
                    }
                }
                return new ObjectReaderImplValue(cls, type4, cls6, fieldInfo7.features, fieldInfo7.format, objApply, beanInfo.creatorConstructor, beanInfo.createMethod, null);
            }
        }
        Constructor constructor4 = beanInfo.creatorConstructor;
        if (constructor4 != null) {
            strArr2 = strArr;
            functionCreateFactoryFunction = createFunction(constructor4, beanInfo.markerConstructor, strArr2);
        } else {
            strArr2 = strArr;
            functionCreateFactoryFunction = createFactoryFunction(beanInfo.createMethod, strArr2);
        }
        Function<Map<Long, Object>, T> function = functionCreateFactoryFunction;
        FieldReader[] fieldReaderArr2 = new FieldReader[linkedHashMap.size()];
        linkedHashMap.values().toArray(fieldReaderArr2);
        Arrays.sort(fieldReaderArr2);
        FieldReader[] fieldReaderArrCreateFieldReaders = createFieldReaders(cls, type, null, false, objectReaderProvider);
        Arrays.sort(fieldReaderArrCreateFieldReaders);
        boolean[] zArr = null;
        int i6 = i;
        int i7 = i6;
        while (i6 < fieldReaderArrCreateFieldReaders.length) {
            if (linkedHashMap.containsKey(fieldReaderArrCreateFieldReaders[i6].fieldName)) {
                if (zArr == null) {
                    zArr = new boolean[fieldReaderArrCreateFieldReaders.length];
                }
                zArr[i6] = z;
                i7++;
            }
            i6++;
        }
        if (i7 > 0) {
            FieldReader[] fieldReaderArr3 = new FieldReader[fieldReaderArrCreateFieldReaders.length - i7];
            for (int i8 = i; i8 < fieldReaderArrCreateFieldReaders.length; i8++) {
                if (!zArr[i8]) {
                    fieldReaderArr3[i] = fieldReaderArrCreateFieldReaders[i8];
                    i++;
                }
            }
            fieldReaderArr = fieldReaderArr3;
        } else {
            fieldReaderArr = fieldReaderArrCreateFieldReaders;
        }
        return new ObjectReaderNoneDefaultConstructor(cls, beanInfo.typeKey, beanInfo.typeName, beanInfo.readerFeatures, function, strArr2, fieldReaderArr2, fieldReaderArr, beanInfo.seeAlso, beanInfo.seeAlsoNames);
    }

    public static /* synthetic */ void lambda$createObjectReaderWithCreator$1(Class cls, ObjectReaderProvider objectReaderProvider, Class cls2, BeanInfo beanInfo, String str, FieldInfo fieldInfo, Method method) {
        if (method.getReturnType() != cls) {
            return;
        }
        FieldInfo fieldInfo2 = new FieldInfo();
        objectReaderProvider.getFieldInfo(fieldInfo2, cls2, method);
        String str2 = fieldInfo2.fieldName;
        if (str2 == null) {
            str2 = BeanUtils.getterName(method, beanInfo.f79101kotlin, PropertyNamingStrategy.CamelCase.name());
        }
        if (fieldInfo2.readUsing == null || !str.equals(str2)) {
            return;
        }
        fieldInfo.readUsing = fieldInfo2.readUsing;
    }

    public <T> ObjectReader<T> createObjectReader(Class<T> cls, long j, Supplier<T> supplier, Function function, FieldReader... fieldReaderArr) {
        return createObjectReader(cls, null, j, supplier, function, fieldReaderArr);
    }

    public <T> ObjectReader<T> createObjectReader(Class<T> cls, String str, long j, Supplier<T> supplier, Function function, FieldReader... fieldReaderArr) {
        if (cls != null) {
            int modifiers = cls.getModifiers();
            if (Modifier.isAbstract(modifiers) || Modifier.isInterface(modifiers)) {
                return new ObjectReaderAdapter(cls, str, null, j, supplier, function, fieldReaderArr);
            }
        }
        switch (fieldReaderArr.length) {
        }
        return new ObjectReaderAdapter(cls, str, null, j, supplier, function, fieldReaderArr);
    }

    public <T> ObjectReader<T> createObjectReader(Class<T> cls) {
        return createObjectReader(cls, cls, false, JSONFactory.defaultObjectReaderProvider);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0329  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> ObjectReader<T> createObjectReader(Class<T> cls, Type type, boolean z, ObjectReaderProvider objectReaderProvider) {
        boolean z2;
        boolean z3;
        Constructor constructor;
        int i;
        int length;
        JSONReader.AutoTypeBeforeHandler autoTypeBeforeHandlerNewInstance;
        ArrayList arrayList;
        String[] strArr;
        int i2;
        Method method;
        BeanInfo beanInfo = new BeanInfo();
        if (z) {
            beanInfo.readerFeatures |= JSONReader.Feature.FieldBased.mask;
        }
        objectReaderProvider.getBeanInfo(beanInfo, cls);
        Class cls2 = beanInfo.deserializer;
        int i3 = 1;
        if (cls2 != null && ObjectReader.class.isAssignableFrom(cls2)) {
            try {
                Constructor<T> declaredConstructor = beanInfo.deserializer.getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                return (ObjectReader) declaredConstructor.newInstance(new Object[0]);
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                throw new JSONException("create deserializer error", e);
            }
        }
        if (z) {
            beanInfo.readerFeatures |= JSONReader.Feature.FieldBased.mask;
        }
        if (Enum.class.isAssignableFrom(cls) && ((method = beanInfo.createMethod) == null || method.getParameterTypes().length == 1)) {
            return createEnumReader(cls, beanInfo.createMethod, objectReaderProvider);
        }
        if (Throwable.class.isAssignableFrom(cls)) {
            beanInfo.readerFeatures |= JSONReader.Feature.IgnoreSetNullValue.mask;
            z2 = false;
        } else {
            z2 = z;
        }
        boolean z4 = (z2 && cls.isInterface()) ? false : z2;
        FieldReader[] fieldReaderArrCreateFieldReaders = createFieldReaders(cls, type, beanInfo, z4, objectReaderProvider);
        int i4 = 0;
        while (true) {
            if (i4 >= fieldReaderArrCreateFieldReaders.length) {
                z3 = true;
                break;
            }
            if (!fieldReaderArrCreateFieldReaders[i4].isReadOnly()) {
                z3 = false;
                break;
            }
            i4++;
        }
        if (beanInfo.creatorConstructor != null || beanInfo.createMethod != null) {
            Type type2 = type;
            return createObjectReaderWithCreator(cls, type2, objectReaderProvider, beanInfo);
        }
        if (beanInfo.builder != null) {
            return createObjectReaderWithBuilder(cls, type, objectReaderProvider, beanInfo);
        }
        final ArrayList arrayList2 = new ArrayList();
        BeanUtils.constructor(cls, new Consumer() { // from class: com.alibaba.fastjson2.reader.ObjectReaderCreator$$ExternalSyntheticLambda0
            @Override // com.alibaba.fastjson2.function.Consumer
            public final void accept(Object obj) {
                arrayList2.add((Constructor) obj);
            }
        });
        if (Throwable.class.isAssignableFrom(cls)) {
            return new ObjectReaderException(cls, arrayList2, fieldReaderArrCreateFieldReaders);
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        int i5 = 0;
        Constructor constructor2 = null;
        Constructor constructor3 = null;
        int i6 = -1;
        while (true) {
            if (i5 >= arrayList2.size()) {
                constructor = constructor2;
                i5 = i6;
                break;
            }
            Constructor constructor4 = (Constructor) arrayList2.get(i5);
            int length2 = constructor4.getParameterTypes().length;
            if (length2 == 0) {
                constructor3 = constructor4;
            }
            if (declaringClass != null && length2 == i3 && declaringClass.equals(constructor4.getParameterTypes()[0])) {
                constructor = constructor4;
                break;
            }
            if (constructor2 == null || length2 == 0 || constructor2.getParameterTypes().length < length2) {
                constructor2 = constructor4;
                i6 = i5;
            }
            i5++;
            i3 = 1;
        }
        if (constructor != null) {
            length = constructor.getParameterTypes().length;
            i = -1;
        } else {
            i = -1;
            length = -1;
        }
        if (i5 != i) {
            arrayList2.remove(i5);
        }
        if (constructor != null && length != 0 && beanInfo.seeAlso == null) {
            constructor.setAccessible(true);
            String[] strArr2 = beanInfo.createParameterNames;
            if (strArr2 == null || strArr2.length == 0) {
                String[] strArrLookupParameterNames = BeanUtils.lookupParameterNames(constructor);
                Class<?>[] parameterTypes = constructor.getParameterTypes();
                Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                FieldInfo fieldInfo = new FieldInfo();
                int i7 = 0;
                while (i7 < parameterTypes.length && i7 < strArrLookupParameterNames.length) {
                    fieldInfo.init();
                    int i8 = i7;
                    FieldInfo fieldInfo2 = fieldInfo;
                    Class<?>[] clsArr = parameterTypes;
                    String[] strArr3 = strArrLookupParameterNames;
                    ArrayList arrayList3 = arrayList2;
                    objectReaderProvider.getFieldInfo(fieldInfo, cls, constructor, i8, parameterAnnotations);
                    String str = fieldInfo2.fieldName;
                    if (str != null) {
                        strArr3[i8] = str;
                    }
                    i7 = i8 + 1;
                    fieldInfo = fieldInfo2;
                    parameterTypes = clsArr;
                    strArrLookupParameterNames = strArr3;
                    arrayList2 = arrayList3;
                }
                arrayList = arrayList2;
                strArr = strArrLookupParameterNames;
            } else {
                strArr = strArr2;
                arrayList = arrayList2;
            }
            if (constructor3 != null) {
                i2 = 0;
                for (String str2 : strArr) {
                    if (str2 != null) {
                        int i9 = 0;
                        while (true) {
                            if (i9 >= fieldReaderArrCreateFieldReaders.length) {
                                break;
                            }
                            FieldReader fieldReader = fieldReaderArrCreateFieldReaders[i9];
                            if (fieldReader != null && str2.equals(fieldReader.fieldName)) {
                                i2++;
                                break;
                            }
                            i9++;
                        }
                    }
                }
            } else {
                i2 = 0;
            }
            if (!z4 && !Throwable.class.isAssignableFrom(cls) && constructor3 == null && i2 != strArr.length) {
                if (length == 1) {
                    FieldInfo fieldInfo3 = new FieldInfo();
                    objectReaderProvider.getFieldInfo(fieldInfo3, cls, constructor, 0, null);
                    if ((fieldInfo3.features & 281474976710656L) != 0) {
                        Type type3 = constructor.getGenericParameterTypes()[0];
                        Class<?> cls3 = constructor.getParameterTypes()[0];
                        Object objApply = fieldInfo3.defaultValue;
                        if (objApply != null && objApply.getClass() != cls3) {
                            Function typeConvert = JSONFactory.getDefaultObjectReaderProvider().getTypeConvert(objApply.getClass(), type3);
                            if (typeConvert != 0) {
                                objApply = typeConvert.apply(objApply);
                            } else {
                                throw new JSONException("illegal defaultValue : " + objApply + ", class " + cls3.getName());
                            }
                        }
                        return new ObjectReaderImplValue(cls, type3, cls3, fieldInfo3.features, fieldInfo3.format, objApply, constructor, null, null);
                    }
                }
                Constructor constructor5 = constructor;
                if (z3 && fieldReaderArrCreateFieldReaders.length != 0 && arrayList.isEmpty()) {
                    for (int i10 = 0; i10 < strArr.length; i10++) {
                        String str3 = strArr[i10];
                        int length3 = fieldReaderArrCreateFieldReaders.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length3) {
                                break;
                            }
                            FieldReader fieldReader2 = fieldReaderArrCreateFieldReaders[i11];
                            Field field = fieldReader2.field;
                            if (field != null && field.getName().equals(str3) && !fieldReader2.fieldName.equals(str3)) {
                                strArr[i10] = fieldReader2.fieldName;
                                break;
                            }
                            i11++;
                        }
                    }
                }
                return new ObjectReaderNoneDefaultConstructor(cls, beanInfo.typeKey, beanInfo.typeName, beanInfo.readerFeatures, new ConstructorFunction(arrayList, constructor5, null, null, null, strArr), strArr, createFieldReaders(objectReaderProvider, cls, type, constructor5, constructor5.getParameterTypes(), strArr), fieldReaderArrCreateFieldReaders, null, null);
            }
        }
        Class[] clsArr2 = beanInfo.seeAlso;
        if (clsArr2 != null && clsArr2.length != 0) {
            return createObjectReaderSeeAlso(cls, beanInfo.typeKey, clsArr2, beanInfo.seeAlsoNames, beanInfo.seeAlsoDefault, fieldReaderArrCreateFieldReaders);
        }
        if (cls.isInterface()) {
            return new ObjectReaderInterface(cls, null, null, 0L, null, null, fieldReaderArrCreateFieldReaders);
        }
        ObjectReader<T> objectReaderCreateObjectReader = createObjectReader(cls, beanInfo.typeKey, beanInfo.readerFeatures, createSupplier(cls), null, fieldReaderArrCreateFieldReaders);
        if (objectReaderCreateObjectReader instanceof ObjectReaderBean) {
            Class<? extends JSONReader.AutoTypeBeforeHandler> cls4 = beanInfo.autoTypeBeforeHandler;
            if (cls4 != null) {
                try {
                    Constructor<? extends JSONReader.AutoTypeBeforeHandler> declaredConstructor2 = cls4.getDeclaredConstructor(new Class[0]);
                    declaredConstructor2.setAccessible(true);
                    autoTypeBeforeHandlerNewInstance = declaredConstructor2.newInstance(new Object[0]);
                } catch (Exception unused) {
                    autoTypeBeforeHandlerNewInstance = null;
                }
                if (autoTypeBeforeHandlerNewInstance != null) {
                    ((ObjectReaderBean) objectReaderCreateObjectReader).setAutoTypeBeforeHandler(autoTypeBeforeHandlerNewInstance);
                }
            } else {
                autoTypeBeforeHandlerNewInstance = null;
                if (autoTypeBeforeHandlerNewInstance != null) {
                }
            }
        }
        return objectReaderCreateObjectReader;
    }

    public final class FieldConsumer implements Consumer {
        public final BeanInfo beanInfo;
        public final boolean fieldBased;
        public final FieldInfo fieldInfo;
        public final Map<String, FieldReader> fieldReaders;
        public final String namingStrategy;
        public final Class objectClass;
        public final Type objectType;
        public final ObjectReaderProvider provider;

        public FieldConsumer(Class cls, Type type, String str, FieldInfo fieldInfo, Map<String, FieldReader> map, ObjectReaderProvider objectReaderProvider, BeanInfo beanInfo, boolean z) {
            this.objectClass = cls;
            this.objectType = type;
            this.namingStrategy = str;
            this.fieldInfo = fieldInfo;
            this.fieldReaders = map;
            this.provider = objectReaderProvider;
            this.beanInfo = beanInfo;
            this.fieldBased = z;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.alibaba.fastjson2.function.Consumer
        public void accept(Object obj) {
            String name;
            int i;
            int i2;
            String[] strArr;
            Field field = (Field) obj;
            this.fieldInfo.init();
            if (this.fieldBased) {
                this.fieldInfo.features |= JSONReader.Feature.FieldBased.mask;
            } else {
                this.fieldInfo.ignore = (field.getModifiers() & 1) == 0;
            }
            FieldInfo fieldInfo = this.fieldInfo;
            long j = fieldInfo.features;
            BeanInfo beanInfo = this.beanInfo;
            fieldInfo.features = j | beanInfo.readerFeatures;
            fieldInfo.format = beanInfo.format;
            this.provider.getFieldInfo(fieldInfo, this.objectClass, field);
            FieldInfo fieldInfo2 = this.fieldInfo;
            if (!fieldInfo2.ignore || ((fieldInfo2.features & 562949953421312L) != 0 && Map.class.isAssignableFrom(field.getType()))) {
                String str = this.fieldInfo.fieldName;
                if (str == null || str.isEmpty()) {
                    name = field.getName();
                    String str2 = this.namingStrategy;
                    if (str2 != null) {
                        name = BeanUtils.fieldName(name, str2);
                    }
                } else {
                    name = this.fieldInfo.fieldName;
                }
                String str3 = name;
                String[] strArr2 = this.beanInfo.orders;
                if (strArr2 != null && strArr2.length > 0) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < strArr2.length) {
                            if (str3.equals(strArr2[i3])) {
                                this.fieldInfo.ordinal = i3;
                                break;
                            }
                            i3++;
                        } else {
                            FieldInfo fieldInfo3 = this.fieldInfo;
                            if (fieldInfo3.ordinal == 0) {
                                fieldInfo3.ordinal = strArr2.length;
                            }
                        }
                    }
                }
                Class<?> type = field.getType();
                Type genericType = field.getGenericType();
                ObjectReader initReader = ObjectReaderCreator.getInitReader(this.provider, genericType, type, this.fieldInfo);
                ObjectReaderCreator objectReaderCreator = ObjectReaderCreator.this;
                Class cls = this.objectClass;
                Type type2 = this.objectType;
                FieldInfo fieldInfo4 = this.fieldInfo;
                FieldReader fieldReaderCreateFieldReader = objectReaderCreator.createFieldReader(cls, type2, str3, fieldInfo4.ordinal, fieldInfo4.features, fieldInfo4.format, fieldInfo4.locale, fieldInfo4.defaultValue, genericType, type, field, initReader);
                FieldReader fieldReader = this.fieldReaders.get(str3);
                if (fieldReader == null || fieldReaderCreateFieldReader.compareTo(fieldReader) > 0) {
                    this.fieldReaders.put(str3, fieldReaderCreateFieldReader);
                }
                String[] strArr3 = this.fieldInfo.alternateNames;
                if (strArr3 != null) {
                    int length = strArr3.length;
                    int i4 = 0;
                    while (i4 < length) {
                        String str4 = strArr3[i4];
                        if (str3.equals(str4)) {
                            i = i4;
                            i2 = length;
                            strArr = strArr3;
                        } else {
                            ObjectReaderCreator objectReaderCreator2 = ObjectReaderCreator.this;
                            Class cls2 = this.objectClass;
                            Type type3 = this.objectType;
                            FieldInfo fieldInfo5 = this.fieldInfo;
                            i = i4;
                            i2 = length;
                            strArr = strArr3;
                            FieldReader fieldReaderCreateFieldReader2 = objectReaderCreator2.createFieldReader(cls2, type3, str4, fieldInfo5.ordinal, fieldInfo5.features, null, fieldInfo5.locale, fieldInfo5.defaultValue, genericType, type, field, null);
                            if (this.fieldReaders.get(str4) == null) {
                                this.fieldReaders.put(str4, fieldReaderCreateFieldReader2);
                            }
                        }
                        i4 = i + 1;
                        length = i2;
                        strArr3 = strArr;
                    }
                }
            }
        }
    }

    public final class CreateFieldReaderConsumer implements Consumer {
        public final BeanInfo beanInfo;
        public final FieldInfo fieldInfo;
        public final Map<String, FieldReader> fieldReaders;
        public final String namingStrategy;
        public final Class objectClass;
        public final Type objectType;
        public final String[] orders;
        public final ObjectReaderProvider provider;

        public CreateFieldReaderConsumer(Class cls, Type type, String str, String[] strArr, BeanInfo beanInfo, FieldInfo fieldInfo, Map<String, FieldReader> map, ObjectReaderProvider objectReaderProvider) {
            this.objectClass = cls;
            this.objectType = type;
            this.namingStrategy = str;
            this.orders = strArr;
            this.beanInfo = beanInfo;
            this.fieldInfo = fieldInfo;
            this.fieldReaders = map;
            this.provider = objectReaderProvider;
        }

        /* JADX WARN: Removed duplicated region for block: B:43:0x00cf  */
        @Override // com.alibaba.fastjson2.function.Consumer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void accept(Object obj) {
            int i;
            int i2;
            String[] strArr;
            String str;
            String str2;
            char cCharAt;
            CreateFieldReaderConsumer createFieldReaderConsumer = this;
            Method method = (Method) obj;
            createFieldReaderConsumer.fieldInfo.init();
            FieldInfo fieldInfo = createFieldReaderConsumer.fieldInfo;
            long j = fieldInfo.features;
            BeanInfo beanInfo = createFieldReaderConsumer.beanInfo;
            fieldInfo.features = j | beanInfo.readerFeatures;
            fieldInfo.format = beanInfo.format;
            createFieldReaderConsumer.provider.getFieldInfo(fieldInfo, createFieldReaderConsumer.objectClass, method);
            FieldInfo fieldInfo2 = createFieldReaderConsumer.fieldInfo;
            if (fieldInfo2.ignore) {
                return;
            }
            String name = fieldInfo2.fieldName;
            if (name == null) {
                String name2 = method.getName();
                if (name2.startsWith("set", 0)) {
                    str2 = BeanUtils.setterName(name2, createFieldReaderConsumer.namingStrategy);
                    if (createFieldReaderConsumer.fieldInfo.alternateNames == null) {
                        String strSubstring = name2.substring(3);
                        if (BeanUtils.getDeclaredField(createFieldReaderConsumer.objectClass, strSubstring) != null) {
                            createFieldReaderConsumer.fieldInfo.alternateNames = new String[]{strSubstring};
                        }
                    }
                } else {
                    str2 = BeanUtils.getterName(method, createFieldReaderConsumer.beanInfo.f79101kotlin, createFieldReaderConsumer.namingStrategy);
                }
                int length = str2.length();
                char cCharAt2 = length > 0 ? str2.charAt(0) : (char) 0;
                if ((length != 1 || cCharAt2 < 'a' || cCharAt2 > 'z') && (length <= 2 || cCharAt2 < 'A' || cCharAt2 > 'Z' || (cCharAt = str2.charAt(1)) < 'A' || cCharAt > 'Z')) {
                    name = str2;
                } else {
                    char[] charArray = str2.toCharArray();
                    if (length == 1) {
                        charArray[0] = (char) (charArray[0] - ' ');
                    } else {
                        charArray[0] = (char) (charArray[0] + ' ');
                    }
                    Field declaredField = BeanUtils.getDeclaredField(createFieldReaderConsumer.objectClass, new String(charArray));
                    if (declaredField != null) {
                        if (Modifier.isPublic(declaredField.getModifiers())) {
                            name = declaredField.getName();
                        } else if (length == 1) {
                            createFieldReaderConsumer.fieldInfo.alternateNames = new String[]{str2};
                            name = declaredField.getName();
                        }
                    }
                }
            }
            String str3 = name;
            String[] strArr2 = createFieldReaderConsumer.orders;
            if (strArr2 != null && strArr2.length > 0) {
                int i3 = 0;
                while (true) {
                    String[] strArr3 = createFieldReaderConsumer.orders;
                    if (i3 < strArr3.length) {
                        if (str3.equals(strArr3[i3])) {
                            createFieldReaderConsumer.fieldInfo.ordinal = i3;
                            break;
                        }
                        i3++;
                    } else {
                        FieldInfo fieldInfo3 = createFieldReaderConsumer.fieldInfo;
                        if (fieldInfo3.ordinal == 0) {
                            fieldInfo3.ordinal = strArr3.length;
                        }
                    }
                }
            }
            Class<?>[] parameterTypes = method.getParameterTypes();
            int length2 = parameterTypes.length;
            if (length2 == 0) {
                ObjectReaderCreator objectReaderCreator = ObjectReaderCreator.this;
                Class cls = createFieldReaderConsumer.objectClass;
                Type type = createFieldReaderConsumer.objectType;
                FieldInfo fieldInfo4 = createFieldReaderConsumer.fieldInfo;
                FieldReader fieldReaderCreateFieldReaderMethod = objectReaderCreator.createFieldReaderMethod(cls, type, str3, fieldInfo4.ordinal, fieldInfo4.features | 72057594037927936L, fieldInfo4.format, fieldInfo4.locale, fieldInfo4.defaultValue, method.getGenericReturnType(), method.getReturnType(), method, createFieldReaderConsumer.fieldInfo.getInitReader());
                FieldReader fieldReader = createFieldReaderConsumer.fieldReaders.get(str3);
                if (fieldReader == null) {
                    createFieldReaderConsumer.fieldReaders.put(str3, fieldReaderCreateFieldReaderMethod);
                    return;
                } else {
                    if (fieldReader.compareTo(fieldReaderCreateFieldReaderMethod) > 0) {
                        createFieldReaderConsumer.fieldReaders.put(str3, fieldReaderCreateFieldReaderMethod);
                        return;
                    }
                    return;
                }
            }
            if (length2 == 2) {
                Class<?> cls2 = parameterTypes[1];
                Type type2 = method.getGenericParameterTypes()[1];
                method.setAccessible(true);
                FieldInfo fieldInfo5 = createFieldReaderConsumer.fieldInfo;
                FieldReaderAnySetter fieldReaderAnySetter = new FieldReaderAnySetter(type2, cls2, fieldInfo5.ordinal, fieldInfo5.features, fieldInfo5.format, method);
                createFieldReaderConsumer.fieldReaders.put(fieldReaderAnySetter.fieldName, fieldReaderAnySetter);
                return;
            }
            Class<?> cls3 = parameterTypes[0];
            Type type3 = (cls3.isPrimitive() || cls3 == String.class || cls3.isEnum()) ? cls3 : method.getGenericParameterTypes()[0];
            if ((type3 instanceof Class) && Collection.class.isAssignableFrom((Class) type3)) {
                for (Class<?> cls4 : createFieldReaderConsumer.objectClass.getInterfaces()) {
                    Method method2 = BeanUtils.getMethod(cls4, method);
                    if (method2 != null) {
                        Type[] genericParameterTypes = method2.getGenericParameterTypes();
                        if (genericParameterTypes.length == 1) {
                            Type type4 = genericParameterTypes[0];
                            if (type4 instanceof ParameterizedType) {
                                type3 = type4;
                            }
                        }
                    }
                }
            }
            Type type5 = type3;
            ObjectReader initReader = ObjectReaderCreator.getInitReader(createFieldReaderConsumer.provider, type5, cls3, createFieldReaderConsumer.fieldInfo);
            ObjectReaderCreator objectReaderCreator2 = ObjectReaderCreator.this;
            Class cls5 = createFieldReaderConsumer.objectClass;
            Type type6 = createFieldReaderConsumer.objectType;
            FieldInfo fieldInfo6 = createFieldReaderConsumer.fieldInfo;
            FieldReader fieldReaderCreateFieldReaderMethod2 = objectReaderCreator2.createFieldReaderMethod(cls5, type6, str3, fieldInfo6.ordinal, fieldInfo6.features, fieldInfo6.format, fieldInfo6.locale, fieldInfo6.defaultValue, type5, cls3, method, initReader);
            String str4 = str3;
            FieldReader fieldReader2 = createFieldReaderConsumer.fieldReaders.get(str4);
            if (fieldReader2 == null || fieldReader2.compareTo(fieldReaderCreateFieldReaderMethod2) > 0) {
                createFieldReaderConsumer.fieldReaders.put(str4, fieldReaderCreateFieldReaderMethod2);
            }
            String[] strArr4 = createFieldReaderConsumer.fieldInfo.alternateNames;
            if (strArr4 != null) {
                int length3 = strArr4.length;
                int i4 = 0;
                while (i4 < length3) {
                    String str5 = strArr4[i4];
                    if (!str4.equals(str5) && createFieldReaderConsumer.fieldReaders.get(str5) == null) {
                        Map<String, FieldReader> map = createFieldReaderConsumer.fieldReaders;
                        ObjectReaderCreator objectReaderCreator3 = ObjectReaderCreator.this;
                        Class cls6 = createFieldReaderConsumer.objectClass;
                        Type type7 = createFieldReaderConsumer.objectType;
                        FieldInfo fieldInfo7 = createFieldReaderConsumer.fieldInfo;
                        i = i4;
                        i2 = length3;
                        strArr = strArr4;
                        str = str4;
                        map.put(str5, objectReaderCreator3.createFieldReaderMethod(cls6, type7, str5, fieldInfo7.ordinal, fieldInfo7.features, fieldInfo7.format, fieldInfo7.locale, fieldInfo7.defaultValue, type5, cls3, method, initReader));
                    } else {
                        i = i4;
                        i2 = length3;
                        strArr = strArr4;
                        str = str4;
                    }
                    i4 = i + 1;
                    createFieldReaderConsumer = this;
                    length3 = i2;
                    strArr4 = strArr;
                    str4 = str;
                }
            }
        }
    }

    public <T> FieldReader[] createFieldReaders(Class<T> cls, Type type, BeanInfo beanInfo, boolean z, ObjectReaderProvider objectReaderProvider) {
        BeanInfo beanInfo2;
        if (beanInfo == null) {
            BeanInfo beanInfo3 = new BeanInfo();
            objectReaderProvider.getBeanInfo(beanInfo3, cls);
            beanInfo2 = beanInfo3;
        } else {
            beanInfo2 = beanInfo;
        }
        String str = beanInfo2.namingStrategy;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FieldInfo fieldInfo = new FieldInfo();
        String[] strArr = beanInfo2.orders;
        FieldConsumer fieldConsumer = new FieldConsumer(cls, type, str, fieldInfo, linkedHashMap, objectReaderProvider, beanInfo2, z);
        if (z) {
            BeanUtils.declaredFields(cls, fieldConsumer);
        } else {
            BeanUtils.declaredFields(cls, fieldConsumer);
            Class cls2 = objectReaderProvider.mixInCache.get(cls);
            CreateFieldReaderConsumer createFieldReaderConsumer = new CreateFieldReaderConsumer(cls, type, str, strArr, beanInfo2, fieldInfo, linkedHashMap, objectReaderProvider);
            BeanUtils.setters(cls, beanInfo2, cls2, createFieldReaderConsumer);
            if (cls.isInterface()) {
                BeanUtils.getters(cls, createFieldReaderConsumer);
            }
        }
        FieldReader[] fieldReaderArr = new FieldReader[linkedHashMap.size()];
        linkedHashMap.values().toArray(fieldReaderArr);
        Arrays.sort(fieldReaderArr);
        return fieldReaderArr;
    }

    public <T> Supplier<T> createSupplier(Class<T> cls) {
        if (!cls.isInterface() && !Modifier.isAbstract(cls.getModifiers())) {
            try {
                Constructor<T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                return new ConstructorSupplier(declaredConstructor);
            } catch (NoSuchMethodException unused) {
            } catch (Throwable th) {
                throw new JSONException("get constructor error, class " + cls.getName(), th);
            }
        }
        return null;
    }

    public <T, R> Function<T, R> createBuildFunction(final Method method) {
        method.setAccessible(true);
        return new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderCreator$$ExternalSyntheticLambda4
            @Override // com.alibaba.fastjson2.function.Function
            public final Object apply(Object obj) {
                return ObjectReaderCreator.lambda$createBuildFunction$3(method, obj);
            }
        };
    }

    public static /* synthetic */ Object lambda$createBuildFunction$3(Method method, Object obj) {
        try {
            return method.invoke(obj, new Object[0]);
        } catch (Throwable th) {
            throw new JSONException("create instance error", th);
        }
    }

    public <T> FieldReader createFieldReaderParam(Class<T> cls, Type type, String str, int i, long j, String str2, Type type2, Class cls2, String str3, Class cls3, ObjectReader objectReader) {
        return createFieldReaderParam(cls, type, str, i, j, str2, null, null, type2, cls2, str3, cls3, objectReader);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> FieldReader createFieldReaderParam(Class<T> cls, Type type, String str, int i, long j, String str2, Locale locale, Object obj, Type type2, Class cls2, String str3, Class cls3, ObjectReader objectReader) {
        Type mapping;
        if (objectReader != null) {
            FieldReaderObjectParam fieldReaderObjectParam = new FieldReaderObjectParam(str, type2, cls2, str3, i, j, str2, locale, obj);
            fieldReaderObjectParam.initReader = objectReader;
            return fieldReaderObjectParam;
        }
        if (type2 == Byte.TYPE || type2 == Byte.class) {
            return new FieldReaderInt8Param(str, cls2, str3, i, j, str2, locale, obj);
        }
        if (type2 == Short.TYPE || type2 == Short.class) {
            return new FieldReaderInt16Param(str, cls2, str3, i, j, str2, locale, obj);
        }
        if (type2 == Integer.TYPE || type2 == Integer.class) {
            return new FieldReaderInt32Param(str, cls2, str3, i, j, str2, locale, obj);
        }
        if (type2 == Long.TYPE || type2 == Long.class) {
            return new FieldReaderInt64Param(str, cls2, str3, i, j, str2, locale, obj);
        }
        if ((type2 instanceof Class) || type == null) {
            mapping = null;
        } else {
            Type paramType = BeanUtils.getParamType(TypeReference.get(type), cls, cls3, type2);
            type = paramType;
            mapping = paramType != null ? TypeUtils.getMapping(paramType) : null;
        }
        return new FieldReaderObjectParam(str, type == null ? type2 : type, mapping == null ? cls2 : mapping, str3, i, j, str2, locale, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0401  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> FieldReader createFieldReaderMethod(Class<T> cls, Type type, String str, int i, long j, String str2, Locale locale, Object obj, Type type2, Class cls2, Method method, ObjectReader objectReader) {
        Type fieldType;
        Class<?> mapping;
        Field field;
        Field declaredField;
        Field declaredField2;
        Object objApply = obj;
        Type type3 = type2;
        if (method != null) {
            method.setAccessible(true);
        }
        if ((objApply instanceof String) && cls2.isEnum()) {
            objApply = Enum.valueOf(cls2, (String) objApply);
        }
        if (objApply != null && objApply.getClass() != cls2) {
            Function typeConvert = JSONFactory.getDefaultObjectReaderProvider().getTypeConvert(objApply.getClass(), type3);
            if (typeConvert != 0) {
                objApply = typeConvert.apply(objApply);
            } else {
                throw new JSONException("illegal defaultValue : " + objApply + ", class " + cls2.getName());
            }
        }
        Object obj2 = objApply;
        if (objectReader != null) {
            FieldReaderObject fieldReaderObject = new FieldReaderObject(str, type2, cls2, i, j | 2251799813685248L, str2, locale, obj2, method, null, null);
            fieldReaderObject.initReader = objectReader;
            return fieldReaderObject;
        }
        if (type3 == Boolean.TYPE) {
            return new FieldReaderBoolValueMethod(str, i, j, str2, (Boolean) obj2, method);
        }
        if (type3 == Boolean.class) {
            return new FieldReaderBoolMethod(str, type2, cls2, i, j, str2, locale, (Boolean) obj2, method);
        }
        if (type3 == Byte.TYPE) {
            return new FieldReaderInt8ValueMethod(str, type2, cls2, i, j, str2, locale, (Byte) obj2, method);
        }
        if (type3 == Short.TYPE) {
            return new FieldReaderInt16ValueMethod(str, type2, cls2, i, j, str2, locale, (Short) obj2, method);
        }
        if (type3 == Integer.TYPE) {
            return new FieldReaderInt32ValueMethod(str, type2, cls2, i, j, str2, (Integer) obj2, method);
        }
        if (type3 == Long.TYPE) {
            return new FieldReaderInt64ValueMethod(str, type2, cls2, i, j, str2, locale, (Long) obj2, method);
        }
        if (type3 == Float.TYPE) {
            return new FieldReaderFloatValueMethod(str, type2, cls2, i, j, str2, locale, (Float) obj2, method);
        }
        if (type3 == Double.TYPE) {
            return new FieldReaderDoubleValueMethod(str, type2, cls2, i, j, str2, locale, (Double) obj2, method);
        }
        if (type3 == Byte.class) {
            return new FieldReaderInt8Method(str, type2, cls2, i, j, str2, locale, (Byte) obj2, method);
        }
        if (type3 == Short.class) {
            return new FieldReaderInt16Method(str, type2, cls2, i, j, str2, locale, (Short) obj2, method);
        }
        if (type3 == Integer.class) {
            return new FieldReaderInt32Method(str, i, j, str2, locale, (Integer) obj2, method);
        }
        if (type3 == Long.class) {
            return new FieldReaderInt64Method(str, i, j, str2, locale, (Long) obj2, method);
        }
        if (type3 == Float.class) {
            return new FieldReaderFloatMethod(str, i, j, str2, locale, (Float) obj2, method);
        }
        if (type3 == Double.class) {
            return new FieldReaderDoubleMethod(str, i, j, str2, (Double) obj2, method);
        }
        if (cls2 == BigDecimal.class) {
            return new FieldReaderBigDecimalMethod(str, type2, cls2, i, j, str2, locale, (BigDecimal) obj2, method);
        }
        if (cls2 == BigInteger.class) {
            return new FieldReaderBigIntegerMethod(str, type2, cls2, i, j, str2, locale, (BigInteger) obj2, method);
        }
        if (type3 == String.class) {
            return new FieldReaderStringMethod(str, type2, cls2, i, j, str2, locale, (String) obj2, method);
        }
        if (type3 == UUID.class) {
            return new FieldReaderUUID(str, type2, cls2, i, j, str2, locale, obj2, method, null, null);
        }
        if (type3 == String[].class) {
            return new FieldReaderStringArray(str, type2, cls2, i, j, str2, locale, obj2, method, null, null);
        }
        if (method.getParameterTypes().length == 0) {
            if (cls2 == AtomicInteger.class) {
                return new FieldReaderAtomicIntegerMethodReadOnly(str, cls2, i, method);
            }
            if (cls2 == AtomicLong.class) {
                return new FieldReaderAtomicLongReadOnly(str, cls2, i, method);
            }
            if (cls2 == AtomicIntegerArray.class) {
                return new FieldReaderAtomicIntegerArrayReadOnly(str, cls2, i, method);
            }
            if (cls2 == AtomicLongArray.class) {
                return new FieldReaderAtomicLongArrayReadOnly(str, cls2, i, method);
            }
            if (cls2 == AtomicBoolean.class) {
                return new FieldReaderAtomicBooleanMethodReadOnly(str, cls2, i, method);
            }
            if (cls2 == AtomicReference.class) {
                return new FieldReaderAtomicReferenceMethodReadOnly(str, type2, cls2, i, method);
            }
            if (Collection.class.isAssignableFrom(cls2)) {
                String name = method.getName();
                if (name.startsWith("get", 0)) {
                    declaredField2 = BeanUtils.getDeclaredField(method.getDeclaringClass(), BeanUtils.getterName(name, PropertyNamingStrategy.CamelCase.name()));
                } else {
                    declaredField2 = null;
                }
                return new FieldReaderCollectionMethodReadOnly(str, type2, cls2, i, j, str2, method, declaredField2);
            }
            if (Map.class.isAssignableFrom(cls2)) {
                String name2 = method.getName();
                if (name2.startsWith("get", 0)) {
                    declaredField = BeanUtils.getDeclaredField(method.getDeclaringClass(), BeanUtils.getterName(name2, PropertyNamingStrategy.CamelCase.name()));
                } else {
                    declaredField = null;
                }
                return new FieldReaderMapMethodReadOnly(str, type2, cls2, i, j, str2, method, declaredField);
            }
            if (!cls.isInterface()) {
                return null;
            }
        }
        if (type3 instanceof Class) {
            fieldType = null;
            mapping = null;
        } else {
            fieldType = BeanUtils.getFieldType(TypeReference.get(type), cls, method, type3);
            mapping = TypeUtils.getMapping(fieldType);
        }
        if (cls2 == List.class || cls2 == ArrayList.class) {
            if (fieldType instanceof ParameterizedType) {
                Type[] actualTypeArguments = ((ParameterizedType) fieldType).getActualTypeArguments();
                if (actualTypeArguments.length == 1) {
                    Type type4 = actualTypeArguments[0];
                    Class<?> mapping2 = TypeUtils.getMapping(type4);
                    if (mapping2 == String.class) {
                        return new FieldReaderList(str, fieldType, cls2, String.class, String.class, i, j, str2, locale, null, method, null, null);
                    }
                    return new FieldReaderList(str, fieldType, mapping, type4, mapping2, i, j, str2, locale, null, method, null, null);
                }
            }
            return new FieldReaderList(str, type2, cls2, Object.class, Object.class, i, j, str2, locale, null, method, null, null);
        }
        if (cls2 == Date.class) {
            return new FieldReaderDate(str, type2, cls2, i, j, str2, locale, obj2, null, method, null);
        }
        if (cls2 == StackTraceElement[].class && method.getDeclaringClass() == Throwable.class) {
            if (fieldType != null) {
                type3 = fieldType;
            }
            return new FieldReaderStackTrace(str, type3, cls2, i, j, str2, locale, obj2, method, null, new BiConsumer() { // from class: com.alibaba.fastjson2.reader.ObjectReaderCreator$$ExternalSyntheticLambda3
                @Override // com.alibaba.fastjson2.function.BiConsumer
                public final void accept(Object obj3, Object obj4) {
                    ((Throwable) obj3).setStackTrace((StackTraceElement[]) obj4);
                }
            });
        }
        if ((j & 562949953421312L) != 0) {
            String name3 = method.getName();
            if (name3.startsWith("set", 0)) {
                Field declaredField3 = BeanUtils.getDeclaredField(method.getDeclaringClass(), BeanUtils.setterName(name3, PropertyNamingStrategy.CamelCase.name()));
                try {
                    declaredField3.setAccessible(true);
                } catch (Throwable unused) {
                }
                field = declaredField3;
            } else {
                field = null;
            }
        }
        if (fieldType != null) {
            type3 = fieldType;
        }
        return new FieldReaderObject(str, type3, cls2, i, j, str2, locale, obj2, method, field, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> FieldReader<T> createFieldReader(Class cls, Type type, String str, int i, long j, String str2, Locale locale, Object obj, Type type2, Class cls2, Field field, ObjectReader objectReader) {
        Type fieldType;
        Class<?> mapping;
        Object objApply = obj;
        if ((objApply instanceof String) && cls2.isEnum()) {
            objApply = Enum.valueOf(cls2, (String) objApply);
        }
        if (objApply != null && objApply.getClass() != cls2) {
            Function typeConvert = JSONFactory.getDefaultObjectReaderProvider().getTypeConvert(objApply.getClass(), type2);
            if (typeConvert != 0) {
                objApply = typeConvert.apply(objApply);
            } else {
                throw new JSONException("illegal defaultValue : " + objApply + ", class " + cls2.getName());
            }
        }
        Object obj2 = objApply;
        if (field != null && !cls.getName().startsWith("java.lang", 0)) {
            field.setAccessible(true);
        }
        if (objectReader != null) {
            FieldReaderObjectField fieldReaderObjectField = new FieldReaderObjectField(str, type2, cls2, i, j | 2251799813685248L, str2, obj2, field);
            fieldReaderObjectField.initReader = objectReader;
            return fieldReaderObjectField;
        }
        if (cls2 == Integer.TYPE) {
            return new FieldReaderInt32ValueField(str, cls2, i, str2, (Integer) obj2, field);
        }
        if (cls2 == Integer.class) {
            return new FieldReaderInt32Field(str, cls2, i, j, str2, (Integer) obj2, field);
        }
        if (cls2 == Long.TYPE) {
            return new FieldReaderInt64ValueField(str, cls2, i, j, str2, (Long) obj2, field);
        }
        if (cls2 == Long.class) {
            return new FieldReaderInt64Field(str, cls2, i, j, str2, (Long) obj2, field);
        }
        if (cls2 == Short.TYPE) {
            return new FieldReaderInt16ValueField(str, cls2, i, j, str2, (Short) obj2, field);
        }
        if (cls2 == Short.class) {
            return new FieldReaderInt16Field(str, cls2, i, j, str2, (Short) obj2, field);
        }
        if (cls2 == Boolean.TYPE) {
            return new FieldReaderBoolValueField(str, i, j, str2, (Boolean) obj2, field);
        }
        if (cls2 == Boolean.class) {
            return new FieldReaderBoolField(str, cls2, i, j, str2, (Boolean) obj2, field);
        }
        if (cls2 == Byte.TYPE) {
            return new FieldReaderInt8ValueField(str, cls2, i, j, str2, (Byte) obj2, field);
        }
        if (cls2 == Byte.class) {
            return new FieldReaderInt8Field(str, cls2, i, j, str2, (Byte) obj2, field);
        }
        if (cls2 == Float.TYPE) {
            return new FieldReaderFloatValueField(str, cls2, i, j, str2, (Float) obj2, field);
        }
        if (cls2 == Float.class) {
            return new FieldReaderFloatField(str, cls2, i, j, str2, (Float) obj2, field);
        }
        if (cls2 == Double.TYPE) {
            return new FieldReaderDoubleValueField(str, cls2, i, j, str2, (Double) obj2, field);
        }
        if (cls2 == Double.class) {
            return new FieldReaderDoubleField(str, cls2, i, j, str2, (Double) obj2, field);
        }
        if (cls2 == Character.TYPE) {
            return new FieldReaderCharValueField(str, i, j, str2, (Character) obj2, field);
        }
        if (cls2 == BigDecimal.class) {
            return new FieldReaderBigDecimalField(str, cls2, i, j, str2, (BigDecimal) obj2, field);
        }
        if (cls2 == BigInteger.class) {
            return new FieldReaderBigIntegerField(str, cls2, i, j, str2, (BigInteger) obj2, field);
        }
        if (cls2 == String.class) {
            return new FieldReaderStringField(str, cls2, i, j, str2, (String) obj2, field);
        }
        if (cls2 == Date.class) {
            return new FieldReaderDate(str, type2, cls2, i, j, str2, locale, obj2, field, null, null);
        }
        if (cls2 == AtomicBoolean.class) {
            return new FieldReaderAtomicBooleanFieldReadOnly(str, cls2, i, str2, (AtomicBoolean) obj2, field);
        }
        if (cls2 == AtomicReference.class) {
            return new FieldReaderAtomicReferenceField(str, type2, cls2, i, str2, field);
        }
        Type type3 = null;
        if (type2 instanceof Class) {
            fieldType = null;
            mapping = null;
        } else {
            fieldType = BeanUtils.getFieldType(TypeReference.get(type), cls, field, type2);
            mapping = TypeUtils.getMapping(fieldType);
        }
        boolean zIsFinal = Modifier.isFinal(field.getModifiers());
        if (Collection.class.isAssignableFrom(cls2)) {
            if (fieldType instanceof ParameterizedType) {
                Type[] actualTypeArguments = ((ParameterizedType) fieldType).getActualTypeArguments();
                if (actualTypeArguments.length == 1) {
                    Type type4 = actualTypeArguments[0];
                    Class<?> mapping2 = TypeUtils.getMapping(type4);
                    if (mapping2 != String.class) {
                        return new FieldReaderListFieldUF(str, fieldType, mapping, type4, mapping2, i, j, str2, locale, (Collection) obj2, field);
                    }
                    if (!zIsFinal) {
                        return new FieldReaderListFieldUF(str, fieldType, mapping, String.class, String.class, i, j, str2, locale, null, field);
                    }
                    if ((j & JSONReader.Feature.FieldBased.mask) != 0) {
                        return new FieldReaderListFieldUF(str, fieldType, mapping, String.class, String.class, i, j, str2, locale, null, field);
                    }
                    return new FieldReaderCollectionFieldReadOnly(str, fieldType, mapping, i, j, str2, field);
                }
            }
            if (type2 instanceof ParameterizedType) {
                Type[] actualTypeArguments2 = ((ParameterizedType) type2).getActualTypeArguments();
                if (actualTypeArguments2.length > 0) {
                    type3 = actualTypeArguments2[0];
                }
            }
            Type type5 = type3 == null ? Object.class : type3;
            return new FieldReaderListFieldUF(str, type2, cls2, type5, TypeUtils.getClass(type5), i, j, str2, locale, (Collection) obj2, field);
        }
        if (Map.class.isAssignableFrom(cls2) && (fieldType instanceof ParameterizedType) && ((ParameterizedType) fieldType).getActualTypeArguments().length == 2 && zIsFinal && (j & JSONReader.Feature.FieldBased.mask) == 0) {
            return new FieldReaderMapFieldReadOnly(str, fieldType, mapping, i, j, str2, field);
        }
        if (zIsFinal) {
            if (cls2 == int[].class) {
                return new FieldReaderInt32ValueArrayFinalField(str, cls2, i, j, str2, (int[]) obj2, field);
            }
            if (cls2 == long[].class) {
                return new FieldReaderInt64ValueArrayFinalField(str, cls2, i, j, str2, (long[]) obj2, field);
            }
        }
        if (mapping != null) {
            if ((j & 562949953421312L) != 0 && Map.class.isAssignableFrom(mapping)) {
                return new FieldReaderMapFieldReadOnly(str, fieldType, cls2, i, j, str2, field);
            }
            return new FieldReaderObjectField(str, fieldType, cls2, i, j, str2, obj2, field);
        }
        return new FieldReaderObjectField(str, type2, cls2, i, j, str2, obj2, field);
    }

    public ObjectReader createEnumReader(Class cls, Method method, ObjectReaderProvider objectReaderProvider) throws NoSuchMethodException {
        Member member;
        Class cls2;
        Member field;
        FieldInfo fieldInfo = new FieldInfo();
        Enum[] enumArr = (Enum[]) cls.getEnumConstants();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i = 0; enumArr != null && i < enumArr.length; i++) {
            Enum r4 = enumArr[i];
            String strName = r4.name();
            linkedHashMap.put(Long.valueOf(Fnv.hashCode64(strName)), r4);
            try {
                fieldInfo.init();
                objectReaderProvider.getFieldInfo(fieldInfo, cls, BeanUtils.getField(cls, strName));
                String str = fieldInfo.fieldName;
                if (str != null && !str.isEmpty() && !str.equals(strName)) {
                    linkedHashMap.put(Long.valueOf(Fnv.hashCode64(str)), r4);
                }
                String[] strArr = fieldInfo.alternateNames;
                if (strArr != null) {
                    for (String str2 : strArr) {
                        if (str2 != null && !str2.isEmpty()) {
                            linkedHashMap.put(Long.valueOf(Fnv.hashCode64(str2)), r4);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        for (int i2 = 0; enumArr != null && i2 < enumArr.length; i2++) {
            Enum r3 = enumArr[i2];
            linkedHashMap.put(Long.valueOf(Fnv.hashCode64LCase(r3.name())), r3);
        }
        int size = linkedHashMap.size();
        long[] jArr = new long[size];
        Iterator it = linkedHashMap.keySet().iterator();
        int i3 = 0;
        while (it.hasNext()) {
            jArr[i3] = ((Long) it.next()).longValue();
            i3++;
        }
        Arrays.sort(jArr);
        Member enumValueField = BeanUtils.getEnumValueField(cls, objectReaderProvider);
        if (enumValueField != null || objectReaderProvider == null || (cls2 = objectReaderProvider.mixInCache.get(cls)) == null) {
            member = enumValueField;
        } else {
            Member enumValueField2 = BeanUtils.getEnumValueField(cls2, objectReaderProvider);
            if (enumValueField2 instanceof Field) {
                try {
                    field = cls.getField(enumValueField2.getName());
                    member = field;
                } catch (NoSuchFieldException | NoSuchMethodException unused2) {
                    member = enumValueField;
                }
            } else {
                if (enumValueField2 instanceof Method) {
                    field = cls.getMethod(enumValueField2.getName(), new Class[0]);
                    member = field;
                }
                member = enumValueField;
            }
        }
        Enum[] enumArr2 = new Enum[size];
        for (int i4 = 0; i4 < size; i4++) {
            enumArr2[i4] = (Enum) linkedHashMap.get(Long.valueOf(jArr[i4]));
        }
        if (method == null && member == null && enumArr != null && enumArr.length == 2) {
            Enum r14 = enumArr[0];
            int i5 = 0;
            for (int i6 = 0; i6 < size; i6++) {
                if (enumArr2[i6] == r14) {
                    i5++;
                }
            }
            if (i5 == 2) {
                return new ObjectReaderImplEnum2X4(cls, enumArr2, enumArr, jArr);
            }
        }
        return new ObjectReaderImplEnum(cls, method, member, enumArr2, enumArr, jArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0034 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ObjectReader getInitReader(ObjectReaderProvider objectReaderProvider, Type type, Class cls, FieldInfo fieldInfo) {
        ObjectReader objectReader;
        ObjectReader objectReader2;
        Class<?> cls2;
        ObjectReader objectReaderM1921of;
        ObjectReader initReader = fieldInfo.getInitReader();
        if (initReader == null && ((fieldInfo.keyUsing != null || fieldInfo.valueUsing != null) && Map.class.isAssignableFrom(cls))) {
            Class<?> cls3 = fieldInfo.keyUsing;
            ObjectReader objectReader3 = null;
            if (cls3 != null) {
                try {
                    Constructor<?> declaredConstructor = cls3.getDeclaredConstructor(new Class[0]);
                    declaredConstructor.setAccessible(true);
                    objectReader2 = (ObjectReader) declaredConstructor.newInstance(new Object[0]);
                } catch (Exception unused) {
                    objectReader2 = null;
                }
                cls2 = fieldInfo.valueUsing;
                if (cls2 != null) {
                    try {
                        Constructor<?> declaredConstructor2 = cls2.getDeclaredConstructor(new Class[0]);
                        declaredConstructor2.setAccessible(true);
                        objectReader3 = (ObjectReader) declaredConstructor2.newInstance(new Object[0]);
                    } catch (Exception unused2) {
                    }
                }
                if (objectReader2 == null || objectReader3 != null) {
                    objectReaderM1921of = ObjectReaderImplMap.m1921of(type, cls, fieldInfo.features);
                    if (objectReaderM1921of instanceof ObjectReaderImplMapTyped) {
                        ObjectReaderImplMapTyped objectReaderImplMapTyped = (ObjectReaderImplMapTyped) objectReaderM1921of;
                        if (objectReader2 != null) {
                            objectReaderImplMapTyped.keyObjectReader = objectReader2;
                        }
                        if (objectReader3 != null) {
                            objectReaderImplMapTyped.valueObjectReader = objectReader3;
                        }
                        return objectReaderImplMapTyped;
                    }
                }
            } else {
                objectReader2 = null;
                cls2 = fieldInfo.valueUsing;
                if (cls2 != null) {
                }
                if (objectReader2 == null) {
                    objectReaderM1921of = ObjectReaderImplMap.m1921of(type, cls, fieldInfo.features);
                    if (objectReaderM1921of instanceof ObjectReaderImplMapTyped) {
                    }
                }
            }
        }
        if (initReader != null) {
            return initReader;
        }
        if (cls == BigDecimal.class) {
            objectReader = objectReaderProvider.getObjectReader(BigDecimal.class, false);
            if (objectReader == ObjectReaderImplBigDecimal.INSTANCE) {
                return initReader;
            }
        } else if (cls == BigInteger.class) {
            objectReader = objectReaderProvider.getObjectReader(BigInteger.class, false);
            if (objectReader == ObjectReaderImplBigInteger.INSTANCE) {
                return initReader;
            }
        } else if (cls != Date.class || (objectReader = objectReaderProvider.getObjectReader(Date.class, false)) == ObjectReaderImplDate.INSTANCE) {
            return initReader;
        }
        return objectReader;
    }
}
