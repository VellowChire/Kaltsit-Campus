package com.alibaba.fastjson.util;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONPOJOBuilder;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public class JavaBeanInfo {
    public final Method buildMethod;
    public final Class<?> builderClass;
    public final Class<?> clazz;
    public final Constructor<?> creatorConstructor;
    public Type[] creatorConstructorParameterTypes;
    public String[] creatorConstructorParameters;
    public final Constructor<?> defaultConstructor;
    public final int defaultConstructorParameterSize;
    public final Method factoryMethod;
    public final FieldInfo[] fields;
    public final JSONType jsonType;

    /* JADX INFO: renamed from: kotlin, reason: collision with root package name */
    public boolean f79100kotlin;
    public Constructor<?> kotlinDefaultConstructor;
    public String[] orders;
    public final int parserFeatures;
    public final FieldInfo[] sortedFields;
    public final String typeKey;
    public final String typeName;

    public JavaBeanInfo(Class<?> cls, Class<?> cls2, Constructor<?> constructor, Constructor<?> constructor2, Method method, Method method2, JSONType jSONType, List<FieldInfo> list) {
        JSONField jSONField;
        this.clazz = cls;
        this.builderClass = cls2;
        this.defaultConstructor = constructor;
        this.creatorConstructor = constructor2;
        this.factoryMethod = method;
        this.parserFeatures = TypeUtils.getParserFeatures(cls);
        this.buildMethod = method2;
        this.jsonType = jSONType;
        if (jSONType != null) {
            String strTypeName = jSONType.typeName();
            String strTypeKey = jSONType.typeKey();
            this.typeKey = strTypeKey.length() <= 0 ? null : strTypeKey;
            if (strTypeName.length() != 0) {
                this.typeName = strTypeName;
            } else {
                this.typeName = cls.getName();
            }
            String[] strArrOrders = jSONType.orders();
            this.orders = strArrOrders.length == 0 ? null : strArrOrders;
        } else {
            this.typeName = cls.getName();
            this.typeKey = null;
            this.orders = null;
        }
        FieldInfo[] fieldInfoArr = new FieldInfo[list.size()];
        this.fields = fieldInfoArr;
        list.toArray(fieldInfoArr);
        FieldInfo[] fieldInfoArr2 = new FieldInfo[fieldInfoArr.length];
        int i = 0;
        if (this.orders != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(list.size());
            for (FieldInfo fieldInfo : fieldInfoArr) {
                linkedHashMap.put(fieldInfo.name, fieldInfo);
            }
            int i2 = 0;
            for (String str : this.orders) {
                FieldInfo fieldInfo2 = (FieldInfo) linkedHashMap.get(str);
                if (fieldInfo2 != null) {
                    fieldInfoArr2[i2] = fieldInfo2;
                    linkedHashMap.remove(str);
                    i2++;
                }
            }
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                fieldInfoArr2[i2] = (FieldInfo) it.next();
                i2++;
            }
        } else {
            System.arraycopy(fieldInfoArr, 0, fieldInfoArr2, 0, fieldInfoArr.length);
            Arrays.sort(fieldInfoArr2);
        }
        this.sortedFields = Arrays.equals(this.fields, fieldInfoArr2) ? this.fields : fieldInfoArr2;
        if (constructor != null) {
            this.defaultConstructorParameterSize = constructor.getParameterTypes().length;
        } else if (method != null) {
            this.defaultConstructorParameterSize = method.getParameterTypes().length;
        } else {
            this.defaultConstructorParameterSize = 0;
        }
        if (constructor2 != null) {
            this.creatorConstructorParameterTypes = constructor2.getParameterTypes();
            boolean zIsKotlin = TypeUtils.isKotlin(cls);
            this.f79100kotlin = zIsKotlin;
            if (zIsKotlin) {
                this.creatorConstructorParameters = TypeUtils.getKoltinConstructorParameters(cls);
                try {
                    this.kotlinDefaultConstructor = cls.getConstructor(new Class[0]);
                } catch (Throwable unused) {
                }
                Annotation[][] parameterAnnotations = TypeUtils.getParameterAnnotations(constructor2);
                for (int i3 = 0; i3 < this.creatorConstructorParameters.length && i3 < parameterAnnotations.length; i3++) {
                    Annotation[] annotationArr = parameterAnnotations[i3];
                    int length = annotationArr.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length) {
                            jSONField = null;
                            break;
                        }
                        Annotation annotation = annotationArr[i4];
                        if (annotation instanceof JSONField) {
                            jSONField = (JSONField) annotation;
                            break;
                        }
                        i4++;
                    }
                    if (jSONField != null) {
                        String strName = jSONField.name();
                        if (strName.length() > 0) {
                            this.creatorConstructorParameters[i3] = strName;
                        }
                    }
                }
                return;
            }
            if (this.creatorConstructorParameterTypes.length == this.fields.length) {
                while (true) {
                    Type[] typeArr = this.creatorConstructorParameterTypes;
                    if (i >= typeArr.length) {
                        return;
                    }
                    if (typeArr[i] != this.fields[i].fieldClass) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            this.creatorConstructorParameters = ASMUtils.lookupParameterNames(constructor2);
        }
    }

    private static FieldInfo getField(List<FieldInfo> list, String str) {
        for (FieldInfo fieldInfo : list) {
            if (fieldInfo.name.equals(str)) {
                return fieldInfo;
            }
            Field field = fieldInfo.field;
            if (field != null && fieldInfo.getAnnotation() != null && field.getName().equals(str)) {
                return fieldInfo;
            }
        }
        return null;
    }

    public static boolean add(List<FieldInfo> list, FieldInfo fieldInfo) {
        for (int size = list.size() - 1; size >= 0; size--) {
            FieldInfo fieldInfo2 = list.get(size);
            if (fieldInfo2.name.equals(fieldInfo.name) && (!fieldInfo2.getOnly || fieldInfo.getOnly)) {
                if (fieldInfo2.fieldClass.isAssignableFrom(fieldInfo.fieldClass)) {
                    list.set(size, fieldInfo);
                    return true;
                }
                if (fieldInfo2.compareTo(fieldInfo) >= 0) {
                    return false;
                }
                list.set(size, fieldInfo);
                return true;
            }
        }
        list.add(fieldInfo);
        return true;
    }

    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy) {
        return build(cls, type, propertyNamingStrategy, false, TypeUtils.compatibleWithJavaBean, false);
    }

    private static Map<TypeVariable, Type> buildGenericInfo(Class<?> cls) {
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = null;
        if (superclass == null) {
            return null;
        }
        while (true) {
            Class<? super Object> cls2 = superclass;
            Class<?> cls3 = cls;
            cls = cls2;
            if (cls == null || cls == Object.class) {
                break;
            }
            if (cls3.getGenericSuperclass() instanceof ParameterizedType) {
                Type[] actualTypeArguments = ((ParameterizedType) cls3.getGenericSuperclass()).getActualTypeArguments();
                TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
                for (int i = 0; i < actualTypeArguments.length; i++) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    if (map.containsKey(actualTypeArguments[i])) {
                        map.put(typeParameters[i], map.get(actualTypeArguments[i]));
                    } else {
                        map.put(typeParameters[i], actualTypeArguments[i]);
                    }
                }
            }
            superclass = cls.getSuperclass();
        }
        return map;
    }

    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, boolean z, boolean z2) {
        return build(cls, type, propertyNamingStrategy, z, z2, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x02c7, code lost:
    
        r24 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:176:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x08c0  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x08c6  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x08f6  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x08fb  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0983  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0995  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x099b  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0ad8 A[PHI: r4 r5
  0x0ad8: PHI (r4v3 java.lang.reflect.Field[]) = (r4v2 java.lang.reflect.Field[]), (r4v4 java.lang.reflect.Field[]) binds: [B:452:0x0ad6, B:457:0x0af6] A[DONT_GENERATE, DONT_INLINE]
  0x0ad8: PHI (r5v2 char) = (r5v1 char), (r5v3 char) binds: [B:452:0x0ad6, B:457:0x0af6] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, boolean z, boolean z2, boolean z3) {
        Constructor<?> defaultConstructor;
        Constructor<?> constructor;
        Class<String> cls2;
        Class<?> cls3;
        Class<Collection> cls4;
        Method[] methodArr;
        Field[] fieldArr;
        Class<JSONField> cls5;
        int i;
        ArrayList arrayList;
        Constructor<?> creatorConstructor;
        Class<JSONField> cls6;
        String str;
        Field[] fieldArr2;
        Class<?> cls7;
        JSONType jSONType;
        Method[] methodArr2;
        int i2;
        char c;
        String string;
        Field[] fieldArr3;
        JSONField jSONField;
        Field[] fieldArr4;
        Class<JSONField> cls8;
        Class<Collection> cls9;
        int i3;
        int i4;
        int i5;
        Method[] methodArr3;
        PropertyNamingStrategy propertyNamingStrategy2;
        Class<JSONField> cls10;
        Class<?> cls11;
        int i6;
        int i7;
        Class<?> cls12;
        Class<String> cls13;
        Method[] methodArr4;
        Class<?> cls14;
        Field[] fieldArr5;
        String strDecapitalize;
        Field field;
        boolean z4;
        boolean z5;
        Field field2;
        String str2;
        Class<JSONField> cls15;
        Field[] fieldArr6;
        JSONField jSONField2;
        int iOrdinal;
        int iM1889of;
        int iM1888of;
        PropertyNamingStrategy propertyNamingStrategy3;
        String strSubstring;
        int i8;
        int i9;
        Method[] methodArr5;
        String str3;
        Class<JSONPOJOBuilder> cls16;
        Class<JSONField> cls17;
        Class<?> cls18;
        String str4;
        Field[] fieldArr7;
        JSONType jSONType2;
        Method[] methodArr6;
        int i10;
        int i11;
        int i12;
        String str5;
        StringBuilder sb;
        String str6;
        char cCharAt;
        Class<String> cls19;
        Class<?> cls20;
        Class<Collection> cls21;
        Method[] methodArr7;
        Class<JSONField> cls22;
        Class<String> cls23;
        Class<?> cls24;
        Class<Collection> cls25;
        String[] strArr;
        Constructor<?>[] constructorArr;
        String[] strArrLookupParameterNames;
        String[] strArrLookupParameterNames2;
        Class<Collection> cls26;
        JSONField jSONField3;
        Field[] fieldArr8;
        Class<JSONField> cls27;
        int iOrdinal2;
        int iM1889of2;
        int iM1888of2;
        JSONField jSONField4;
        String strName;
        int i13;
        int i14;
        int iM1888of3;
        Annotation[][] annotationArr;
        Class<String> cls28;
        JSONField jSONField5;
        String strName2;
        Field field3;
        int iOrdinal3;
        int iM1889of3;
        int iM1888of4;
        Field field4;
        Class<?> cls29;
        PropertyNamingStrategy propertyNamingStrategyNaming;
        Class<?> cls30 = cls;
        boolean z6 = z3;
        JSONType jSONType3 = (JSONType) TypeUtils.getAnnotation(cls30, JSONType.class);
        PropertyNamingStrategy propertyNamingStrategy4 = (jSONType3 == null || (propertyNamingStrategyNaming = jSONType3.naming()) == null || propertyNamingStrategyNaming == PropertyNamingStrategy.CamelCase) ? propertyNamingStrategy : propertyNamingStrategyNaming;
        Class<?> builderClass = getBuilderClass(cls30, jSONType3);
        Field[] declaredFields = cls.getDeclaredFields();
        Method[] methods = cls.getMethods();
        Map<TypeVariable, Type> mapBuildGenericInfo = buildGenericInfo(cls);
        boolean zIsKotlin = TypeUtils.isKotlin(cls);
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        if (!zIsKotlin || declaredConstructors.length == 1) {
            if (builderClass == null) {
                defaultConstructor = getDefaultConstructor(cls30, declaredConstructors);
            } else {
                defaultConstructor = getDefaultConstructor(builderClass, builderClass.getDeclaredConstructors());
            }
            constructor = defaultConstructor;
        } else {
            constructor = null;
        }
        ArrayList arrayList2 = new ArrayList();
        Method method = null;
        Method factoryMethod = null;
        if (z) {
            for (Class<?> superclass = cls30; superclass != null; superclass = superclass.getSuperclass()) {
                computeFields(cls30, type, propertyNamingStrategy4, arrayList2, superclass.getDeclaredFields());
            }
            if (constructor != null) {
                TypeUtils.setAccessible(constructor);
            }
            return new JavaBeanInfo(cls, builderClass, constructor, null, null, null, jSONType3, arrayList2);
        }
        boolean z7 = cls.isInterface() || Modifier.isAbstract(cls.getModifiers());
        Class<Collection> cls31 = Collection.class;
        Class<?> cls32 = Object.class;
        Class<String> cls33 = String.class;
        Class<JSONField> cls34 = JSONField.class;
        PropertyNamingStrategy propertyNamingStrategy5 = propertyNamingStrategy4;
        if ((constructor == null && builderClass == null) || z7) {
            creatorConstructor = getCreatorConstructor(declaredConstructors);
            if (creatorConstructor != null && !z7) {
                TypeUtils.setAccessible(creatorConstructor);
                Class<?>[] parameterTypes = creatorConstructor.getParameterTypes();
                if (parameterTypes.length > 0) {
                    Annotation[][] parameterAnnotations = TypeUtils.getParameterAnnotations(creatorConstructor);
                    String[] strArrLookupParameterNames3 = null;
                    int i15 = 0;
                    while (i15 < parameterTypes.length && i15 < parameterAnnotations.length) {
                        Annotation[] annotationArr2 = parameterAnnotations[i15];
                        int length = annotationArr2.length;
                        int i16 = 0;
                        while (true) {
                            annotationArr = parameterAnnotations;
                            if (i16 >= length) {
                                cls28 = cls33;
                                jSONField5 = null;
                                break;
                            }
                            Annotation annotation = annotationArr2[i16];
                            cls28 = cls33;
                            if (annotation instanceof JSONField) {
                                jSONField5 = (JSONField) annotation;
                                break;
                            }
                            i16++;
                            parameterAnnotations = annotationArr;
                            cls33 = cls28;
                        }
                        Class<?> cls35 = parameterTypes[i15];
                        Type type2 = creatorConstructor.getGenericParameterTypes()[i15];
                        if (jSONField5 != null) {
                            field3 = TypeUtils.getField(cls30, jSONField5.name(), declaredFields);
                            iOrdinal3 = jSONField5.ordinal();
                            iM1889of3 = SerializerFeature.m1889of(jSONField5.serialzeFeatures());
                            iM1888of4 = Feature.m1888of(jSONField5.parseFeatures());
                            strName2 = jSONField5.name();
                        } else {
                            strName2 = null;
                            field3 = null;
                            iOrdinal3 = 0;
                            iM1889of3 = 0;
                            iM1888of4 = 0;
                        }
                        if (strName2 == null || strName2.length() == 0) {
                            if (strArrLookupParameterNames3 == null) {
                                strArrLookupParameterNames3 = ASMUtils.lookupParameterNames(creatorConstructor);
                            }
                            strName2 = strArrLookupParameterNames3[i15];
                        }
                        if (field3 == null) {
                            if (strArrLookupParameterNames3 == null) {
                                if (zIsKotlin) {
                                    strArrLookupParameterNames3 = TypeUtils.getKoltinConstructorParameters(cls);
                                } else {
                                    strArrLookupParameterNames3 = ASMUtils.lookupParameterNames(creatorConstructor);
                                }
                            }
                            field4 = field3;
                            cls29 = cls32;
                            String[] strArr2 = strArrLookupParameterNames3;
                            if (strArr2.length > i15) {
                                strArrLookupParameterNames3 = strArr2;
                                field4 = TypeUtils.getField(cls30, strArr2[i15], declaredFields);
                            } else {
                                strArrLookupParameterNames3 = strArr2;
                            }
                        } else {
                            field4 = field3;
                            cls29 = cls32;
                        }
                        Class<JSONField> cls36 = cls34;
                        ArrayList arrayList3 = arrayList2;
                        add(arrayList3, new FieldInfo(strName2, cls, cls35, type2, field4, iOrdinal3, iM1889of3, iM1888of4));
                        i15++;
                        parameterTypes = parameterTypes;
                        methods = methods;
                        arrayList2 = arrayList3;
                        cls33 = cls28;
                        parameterAnnotations = annotationArr;
                        cls34 = cls36;
                        cls32 = cls29;
                        cls31 = cls31;
                    }
                }
                cls19 = cls33;
                cls20 = cls32;
                cls21 = cls31;
                methodArr7 = methods;
                cls22 = cls34;
                arrayList = arrayList2;
            } else {
                cls19 = cls33;
                cls20 = cls32;
                cls21 = cls31;
                methodArr7 = methods;
                cls22 = cls34;
                arrayList = arrayList2;
                factoryMethod = getFactoryMethod(cls30, methodArr7, z6);
                if (factoryMethod != null) {
                    TypeUtils.setAccessible(factoryMethod);
                    Class<?>[] parameterTypes2 = factoryMethod.getParameterTypes();
                    if (parameterTypes2.length > 0) {
                        Annotation[][] parameterAnnotations2 = TypeUtils.getParameterAnnotations(factoryMethod);
                        String[] strArrLookupParameterNames4 = null;
                        int i17 = 0;
                        while (i17 < parameterTypes2.length) {
                            Annotation[] annotationArr3 = parameterAnnotations2[i17];
                            int length2 = annotationArr3.length;
                            int i18 = 0;
                            while (true) {
                                if (i18 >= length2) {
                                    jSONField4 = null;
                                    break;
                                }
                                Annotation annotation2 = annotationArr3[i18];
                                if (annotation2 instanceof JSONField) {
                                    jSONField4 = (JSONField) annotation2;
                                    break;
                                }
                                i18++;
                            }
                            if (jSONField4 == null && (!z6 || !TypeUtils.isJacksonCreator(factoryMethod))) {
                                throw new JSONException("illegal json creator");
                            }
                            if (jSONField4 != null) {
                                strName = jSONField4.name();
                                int iOrdinal4 = jSONField4.ordinal();
                                int iM1889of4 = SerializerFeature.m1889of(jSONField4.serialzeFeatures());
                                i13 = iOrdinal4;
                                iM1888of3 = Feature.m1888of(jSONField4.parseFeatures());
                                i14 = iM1889of4;
                            } else {
                                strName = null;
                                i13 = 0;
                                i14 = 0;
                                iM1888of3 = 0;
                            }
                            if (strName == null || strName.length() == 0) {
                                if (strArrLookupParameterNames4 == null) {
                                    strArrLookupParameterNames4 = ASMUtils.lookupParameterNames(factoryMethod);
                                }
                                strName = strArrLookupParameterNames4[i17];
                            }
                            String[] strArr3 = strArrLookupParameterNames4;
                            add(arrayList, new FieldInfo(strName, cls, parameterTypes2[i17], factoryMethod.getGenericParameterTypes()[i17], TypeUtils.getField(cls30, strName, declaredFields), i13, i14, iM1888of3));
                            i17++;
                            z6 = z3;
                            parameterTypes2 = parameterTypes2;
                            strArrLookupParameterNames4 = strArr3;
                        }
                        return new JavaBeanInfo(cls, builderClass, null, null, factoryMethod, null, jSONType3, arrayList);
                    }
                } else if (!z7) {
                    String name = cls.getName();
                    if (zIsKotlin && declaredConstructors.length > 0) {
                        strArrLookupParameterNames2 = TypeUtils.getKoltinConstructorParameters(cls);
                        Constructor<?> koltinConstructor = TypeUtils.getKoltinConstructor(declaredConstructors, strArrLookupParameterNames2);
                        TypeUtils.setAccessible(koltinConstructor);
                        creatorConstructor = koltinConstructor;
                        cls23 = cls19;
                        cls24 = cls20;
                        cls25 = cls21;
                        i = 0;
                        methodArr = methodArr7;
                    } else {
                        int length3 = declaredConstructors.length;
                        String[] strArr4 = null;
                        int i19 = 0;
                        while (true) {
                            if (i19 >= length3) {
                                cls23 = cls19;
                                cls24 = cls20;
                                cls25 = cls21;
                                i = 0;
                                methodArr = methodArr7;
                                strArr = strArr4;
                                break;
                            }
                            Constructor<?> constructor2 = declaredConstructors[i19];
                            Class<?>[] parameterTypes3 = constructor2.getParameterTypes();
                            if (name.equals("org.springframework.security.web.authentication.WebAuthenticationDetails")) {
                                if (parameterTypes3.length == 2) {
                                    cls23 = cls19;
                                    if (parameterTypes3[0] == cls23 && parameterTypes3[1] == cls23) {
                                        constructor2.setAccessible(true);
                                        strArrLookupParameterNames2 = ASMUtils.lookupParameterNames(constructor2);
                                        creatorConstructor = constructor2;
                                        methodArr = methodArr7;
                                        cls24 = cls20;
                                        cls25 = cls21;
                                        break;
                                    }
                                } else {
                                    cls23 = cls19;
                                }
                                constructorArr = declaredConstructors;
                                methodArr = methodArr7;
                                cls24 = cls20;
                                cls25 = cls21;
                                i19++;
                                cls21 = cls25;
                                cls20 = cls24;
                                declaredConstructors = constructorArr;
                                methodArr7 = methodArr;
                                cls19 = cls23;
                            } else {
                                cls23 = cls19;
                                if (name.equals("org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken")) {
                                    if (parameterTypes3.length == 3) {
                                        cls24 = cls20;
                                        constructorArr = declaredConstructors;
                                        if (parameterTypes3[0] == cls24 && parameterTypes3[1] == cls24) {
                                            cls25 = cls21;
                                            if (parameterTypes3[2] == cls25) {
                                                constructor2.setAccessible(true);
                                                strArrLookupParameterNames2 = new String[]{"principal", "credentials", "authorities"};
                                                creatorConstructor = constructor2;
                                                methodArr = methodArr7;
                                                break;
                                            }
                                        }
                                        methodArr = methodArr7;
                                        i19++;
                                        cls21 = cls25;
                                        cls20 = cls24;
                                        declaredConstructors = constructorArr;
                                        methodArr7 = methodArr;
                                        cls19 = cls23;
                                    } else {
                                        constructorArr = declaredConstructors;
                                        cls24 = cls20;
                                    }
                                    cls25 = cls21;
                                    methodArr = methodArr7;
                                    i19++;
                                    cls21 = cls25;
                                    cls20 = cls24;
                                    declaredConstructors = constructorArr;
                                    methodArr7 = methodArr;
                                    cls19 = cls23;
                                } else {
                                    constructorArr = declaredConstructors;
                                    cls24 = cls20;
                                    cls25 = cls21;
                                    if (name.equals("org.springframework.security.core.authority.SimpleGrantedAuthority")) {
                                        methodArr = methodArr7;
                                        i = 0;
                                        if (parameterTypes3.length == 1 && parameterTypes3[0] == cls23) {
                                            strArr = new String[]{"authority"};
                                            creatorConstructor = constructor2;
                                            break;
                                        }
                                    } else {
                                        methodArr = methodArr7;
                                        if ((constructor2.getModifiers() & 1) != 0 && (strArrLookupParameterNames = ASMUtils.lookupParameterNames(constructor2)) != null && strArrLookupParameterNames.length != 0 && (creatorConstructor == null || strArr4 == null || strArrLookupParameterNames.length > strArr4.length)) {
                                            creatorConstructor = constructor2;
                                            strArr4 = strArrLookupParameterNames;
                                        }
                                    }
                                    i19++;
                                    cls21 = cls25;
                                    cls20 = cls24;
                                    declaredConstructors = constructorArr;
                                    methodArr7 = methodArr;
                                    cls19 = cls23;
                                }
                            }
                        }
                        Class<?>[] parameterTypes4 = strArr == null ? creatorConstructor.getParameterTypes() : null;
                        if (strArr == null && parameterTypes4.length == strArr.length) {
                            Annotation[][] parameterAnnotations3 = TypeUtils.getParameterAnnotations(creatorConstructor);
                            int i20 = i;
                            while (i20 < parameterTypes4.length) {
                                Annotation[] annotationArr4 = parameterAnnotations3[i20];
                                String str7 = strArr[i20];
                                int length4 = annotationArr4.length;
                                int i21 = i;
                                while (true) {
                                    cls26 = cls25;
                                    if (i21 >= length4) {
                                        jSONField3 = null;
                                        break;
                                    }
                                    Annotation annotation3 = annotationArr4[i21];
                                    Annotation[] annotationArr5 = annotationArr4;
                                    if (annotation3 instanceof JSONField) {
                                        jSONField3 = (JSONField) annotation3;
                                        break;
                                    }
                                    i21++;
                                    annotationArr4 = annotationArr5;
                                    cls25 = cls26;
                                }
                                Class<?> cls37 = parameterTypes4[i20];
                                Type type3 = creatorConstructor.getGenericParameterTypes()[i20];
                                Field field5 = TypeUtils.getField(cls30, str7, declaredFields);
                                if (field5 == null || jSONField3 != null) {
                                    fieldArr8 = declaredFields;
                                    cls27 = cls22;
                                } else {
                                    fieldArr8 = declaredFields;
                                    cls27 = cls22;
                                    jSONField3 = (JSONField) TypeUtils.getAnnotation(field5, cls27);
                                }
                                if (jSONField3 == null) {
                                    if ("org.springframework.security.core.userdetails.User".equals(name) && MUSConstants.PASSWORD.equals(str7)) {
                                        iM1888of2 = Feature.InitStringFieldAsEmpty.mask;
                                        iOrdinal2 = i;
                                        iM1889of2 = iOrdinal2;
                                    } else {
                                        iOrdinal2 = i;
                                        iM1889of2 = iOrdinal2;
                                        iM1888of2 = iM1889of2;
                                    }
                                } else {
                                    String strName3 = jSONField3.name();
                                    if (strName3.length() != 0) {
                                        str7 = strName3;
                                    }
                                    iOrdinal2 = jSONField3.ordinal();
                                    iM1889of2 = SerializerFeature.m1889of(jSONField3.serialzeFeatures());
                                    iM1888of2 = Feature.m1888of(jSONField3.parseFeatures());
                                }
                                add(arrayList, new FieldInfo(str7, cls, cls37, type3, field5, iOrdinal2, iM1889of2, iM1888of2));
                                i20++;
                                cls22 = cls27;
                                declaredFields = fieldArr8;
                                parameterTypes4 = parameterTypes4;
                                cls25 = cls26;
                                cls24 = cls24;
                                cls23 = cls23;
                            }
                            cls4 = cls25;
                            cls3 = cls24;
                            cls2 = cls23;
                            fieldArr = declaredFields;
                            cls5 = cls22;
                            if (!zIsKotlin && !cls.getName().equals("javax.servlet.http.Cookie")) {
                                return new JavaBeanInfo(cls, builderClass, null, creatorConstructor, null, null, jSONType3, arrayList);
                            }
                        } else {
                            throw new JSONException("default constructor not found. " + cls30);
                        }
                    }
                    strArr = strArrLookupParameterNames2;
                    if (strArr == null) {
                    }
                    if (strArr == null) {
                    }
                    throw new JSONException("default constructor not found. " + cls30);
                }
            }
            fieldArr = declaredFields;
            cls2 = cls19;
            cls5 = cls22;
            cls3 = cls20;
            cls4 = cls21;
            i = 0;
            methodArr = methodArr7;
        } else {
            cls2 = cls33;
            cls3 = cls32;
            cls4 = cls31;
            methodArr = methods;
            fieldArr = declaredFields;
            cls5 = cls34;
            i = 0;
            arrayList = arrayList2;
            creatorConstructor = null;
        }
        if (constructor != null) {
            TypeUtils.setAccessible(constructor);
        }
        String str8 = "set";
        if (builderClass == null) {
            cls6 = cls5;
            str = "set";
            fieldArr2 = fieldArr;
            cls7 = builderClass;
            jSONType = jSONType3;
            methodArr2 = methodArr;
        } else {
            Class<JSONPOJOBuilder> cls38 = JSONPOJOBuilder.class;
            JSONPOJOBuilder jSONPOJOBuilder = (JSONPOJOBuilder) TypeUtils.getAnnotation(builderClass, cls38);
            String strWithPrefix = jSONPOJOBuilder != null ? jSONPOJOBuilder.withPrefix() : null;
            if (strWithPrefix == null) {
                strWithPrefix = AtomString.ATOM_with;
            }
            String str9 = strWithPrefix;
            Method[] methods2 = builderClass.getMethods();
            int length5 = methods2.length;
            int i22 = i;
            while (i22 < length5) {
                Method method2 = methods2[i22];
                if (!Modifier.isStatic(method2.getModifiers()) && method2.getReturnType().equals(builderClass)) {
                    JSONField superMethodAnnotation = (JSONField) TypeUtils.getAnnotation(method2, cls5);
                    if (superMethodAnnotation == null) {
                        superMethodAnnotation = TypeUtils.getSuperMethodAnnotation(cls30, method2);
                    }
                    JSONField jSONField6 = superMethodAnnotation;
                    if (jSONField6 == null) {
                        i8 = i22;
                        i9 = length5;
                        methodArr5 = methods2;
                        str3 = str9;
                        cls16 = cls38;
                        cls17 = cls5;
                        cls18 = builderClass;
                        str4 = str8;
                        fieldArr7 = fieldArr;
                        jSONType2 = jSONType3;
                        methodArr6 = methodArr;
                        i10 = 0;
                        i11 = 0;
                        i12 = 0;
                    } else if (jSONField6.deserialize()) {
                        int iOrdinal5 = jSONField6.ordinal();
                        int iM1889of5 = SerializerFeature.m1889of(jSONField6.serialzeFeatures());
                        int iM1888of5 = Feature.m1888of(jSONField6.parseFeatures());
                        if (jSONField6.name().length() != 0) {
                            i8 = i22;
                            i9 = length5;
                            methodArr5 = methods2;
                            cls16 = cls38;
                            cls17 = cls5;
                            fieldArr7 = fieldArr;
                            cls18 = builderClass;
                            str4 = str8;
                            jSONType2 = jSONType3;
                            methodArr6 = methodArr;
                            add(arrayList, new FieldInfo(jSONField6.name(), method2, null, cls, type, iOrdinal5, iM1889of5, iM1888of5, jSONField6, null, null, mapBuildGenericInfo));
                            str6 = str9;
                        } else {
                            i8 = i22;
                            i9 = length5;
                            methodArr5 = methods2;
                            str3 = str9;
                            cls16 = cls38;
                            cls17 = cls5;
                            cls18 = builderClass;
                            str4 = str8;
                            fieldArr7 = fieldArr;
                            jSONType2 = jSONType3;
                            methodArr6 = methodArr;
                            i10 = iOrdinal5;
                            i11 = iM1889of5;
                            i12 = iM1888of5;
                        }
                    } else {
                        i8 = i22;
                        i9 = length5;
                        methodArr5 = methods2;
                        str6 = str9;
                        cls16 = cls38;
                        cls17 = cls5;
                        cls18 = builderClass;
                        str4 = str8;
                        fieldArr7 = fieldArr;
                        jSONType2 = jSONType3;
                        methodArr6 = methodArr;
                    }
                    String name2 = method2.getName();
                    if (name2.startsWith(str4) && name2.length() > 3) {
                        sb = new StringBuilder(name2.substring(3));
                    } else if (str3.length() == 0) {
                        sb = new StringBuilder(name2);
                    } else {
                        str5 = str3;
                        if (name2.startsWith(str5) && name2.length() > str5.length()) {
                            sb = new StringBuilder(name2.substring(str5.length()));
                            cCharAt = sb.charAt(0);
                            if (str5.length() != 0 || Character.isUpperCase(cCharAt)) {
                                sb.setCharAt(0, Character.toLowerCase(cCharAt));
                                str6 = str5;
                                add(arrayList, new FieldInfo(sb.toString(), method2, null, cls, type, i10, i11, i12, jSONField6, null, null, mapBuildGenericInfo));
                            }
                        }
                        str6 = str5;
                    }
                    str5 = str3;
                    cCharAt = sb.charAt(0);
                    if (str5.length() != 0) {
                    }
                    sb.setCharAt(0, Character.toLowerCase(cCharAt));
                    str6 = str5;
                    add(arrayList, new FieldInfo(sb.toString(), method2, null, cls, type, i10, i11, i12, jSONField6, null, null, mapBuildGenericInfo));
                }
                i22 = i8 + 1;
                str8 = str4;
                methodArr = methodArr6;
                str9 = str6;
                jSONType3 = jSONType2;
                length5 = i9;
                methods2 = methodArr5;
                cls38 = cls16;
                fieldArr = fieldArr7;
                cls5 = cls17;
                builderClass = cls18;
                cls30 = cls;
            }
            cls6 = cls5;
            str = str8;
            fieldArr2 = fieldArr;
            cls7 = builderClass;
            jSONType = jSONType3;
            methodArr2 = methodArr;
            JSONPOJOBuilder jSONPOJOBuilder2 = (JSONPOJOBuilder) TypeUtils.getAnnotation(cls7, cls38);
            String strBuildMethod = jSONPOJOBuilder2 != null ? jSONPOJOBuilder2.buildMethod() : null;
            if (strBuildMethod == null || strBuildMethod.length() == 0) {
                strBuildMethod = "build";
            }
            try {
                method = cls7.getMethod(strBuildMethod, new Class[0]);
            } catch (NoSuchMethodException | SecurityException unused) {
            }
            if (method == null) {
                try {
                    method = cls7.getMethod(AtomString.ATOM_EXT_create, new Class[0]);
                } catch (NoSuchMethodException | SecurityException unused2) {
                }
            }
            if (method == null) {
                throw new JSONException("buildMethod not found.");
            }
            TypeUtils.setAccessible(method);
        }
        int length6 = methodArr2.length;
        int i23 = 0;
        while (true) {
            i2 = 4;
            if (i23 >= length6) {
                break;
            }
            Method method3 = methodArr2[i23];
            String name3 = method3.getName();
            if (Modifier.isStatic(method3.getModifiers())) {
                propertyNamingStrategy3 = propertyNamingStrategy5;
                i6 = i23;
                i7 = length6;
                cls12 = cls7;
                methodArr4 = methodArr2;
                cls11 = cls3;
                cls13 = cls2;
                cls15 = cls6;
                str2 = str;
            } else {
                Class<?> returnType = method3.getReturnType();
                if (returnType.equals(Void.TYPE) || returnType.equals(method3.getDeclaringClass())) {
                    Class<?> cls39 = cls3;
                    if (method3.getDeclaringClass() != cls39) {
                        Class<?>[] parameterTypes5 = method3.getParameterTypes();
                        if (parameterTypes5.length != 0) {
                            if (parameterTypes5.length > 2) {
                                propertyNamingStrategy3 = propertyNamingStrategy5;
                                cls11 = cls39;
                                i6 = i23;
                                i7 = length6;
                                cls12 = cls7;
                                methodArr4 = methodArr2;
                                cls13 = cls2;
                                cls15 = cls6;
                                str2 = str;
                            } else {
                                Class<JSONField> cls40 = cls6;
                                JSONField superMethodAnnotation2 = (JSONField) TypeUtils.getAnnotation(method3, cls40);
                                int i24 = 0;
                                int i25 = 0;
                                int i26 = 0;
                                if (superMethodAnnotation2 == null || parameterTypes5.length != 2) {
                                    cls10 = cls40;
                                    cls11 = cls39;
                                    i6 = i23;
                                    i7 = length6;
                                    cls12 = cls7;
                                    cls13 = cls2;
                                } else {
                                    Class<String> cls41 = cls2;
                                    if (parameterTypes5[0] == cls41 && parameterTypes5[1] == cls39) {
                                        cls13 = cls41;
                                        cls11 = cls39;
                                        i6 = i23;
                                        i7 = length6;
                                        cls12 = cls7;
                                        add(arrayList, new FieldInfo("", method3, null, cls, type, 0, 0, 0, superMethodAnnotation2, null, null, mapBuildGenericInfo));
                                        propertyNamingStrategy3 = propertyNamingStrategy5;
                                        str2 = str;
                                        methodArr4 = methodArr2;
                                        cls15 = cls40;
                                    } else {
                                        cls13 = cls41;
                                        cls10 = cls40;
                                        cls11 = cls39;
                                        i6 = i23;
                                        i7 = length6;
                                        cls12 = cls7;
                                    }
                                }
                                if (parameterTypes5.length != 1) {
                                    propertyNamingStrategy3 = propertyNamingStrategy5;
                                    str2 = str;
                                    methodArr4 = methodArr2;
                                    cls15 = cls10;
                                } else {
                                    if (superMethodAnnotation2 == null) {
                                        superMethodAnnotation2 = TypeUtils.getSuperMethodAnnotation(cls, method3);
                                    }
                                    if (superMethodAnnotation2 != null || name3.length() >= 4) {
                                        if (superMethodAnnotation2 != null) {
                                            if (superMethodAnnotation2.deserialize()) {
                                                int iOrdinal6 = superMethodAnnotation2.ordinal();
                                                int iM1889of6 = SerializerFeature.m1889of(superMethodAnnotation2.serialzeFeatures());
                                                int iM1888of6 = Feature.m1888of(superMethodAnnotation2.parseFeatures());
                                                if (superMethodAnnotation2.name().length() != 0) {
                                                    methodArr4 = methodArr2;
                                                    add(arrayList, new FieldInfo(superMethodAnnotation2.name(), method3, null, cls, type, iOrdinal6, iM1889of6, iM1888of6, superMethodAnnotation2, null, null, mapBuildGenericInfo));
                                                    propertyNamingStrategy3 = propertyNamingStrategy5;
                                                    str2 = str;
                                                    cls15 = cls10;
                                                } else {
                                                    methodArr4 = methodArr2;
                                                    cls14 = cls;
                                                    i24 = iOrdinal6;
                                                    i25 = iM1889of6;
                                                    i26 = iM1888of6;
                                                }
                                            }
                                            propertyNamingStrategy3 = propertyNamingStrategy5;
                                            str2 = str;
                                            methodArr4 = methodArr2;
                                            cls15 = cls10;
                                        } else {
                                            methodArr4 = methodArr2;
                                            cls14 = cls;
                                        }
                                        if ((superMethodAnnotation2 != null || name3.startsWith(str)) && cls12 == null) {
                                            char cCharAt2 = name3.charAt(3);
                                            if (Character.isUpperCase(cCharAt2) || cCharAt2 > 512) {
                                                fieldArr5 = fieldArr2;
                                                strDecapitalize = TypeUtils.compatibleWithJavaBean ? TypeUtils.decapitalize(name3.substring(3)) : Character.toLowerCase(name3.charAt(3)) + name3.substring(4);
                                            } else {
                                                if (cCharAt2 == '_') {
                                                    strDecapitalize = name3.substring(4);
                                                    fieldArr5 = fieldArr2;
                                                    field = TypeUtils.getField(cls14, strDecapitalize, fieldArr5);
                                                    if (field == null && (field = TypeUtils.getField(cls14, (strSubstring = name3.substring(3)), fieldArr5)) != null) {
                                                        strDecapitalize = strSubstring;
                                                    }
                                                } else {
                                                    fieldArr5 = fieldArr2;
                                                    if (cCharAt2 == 'f') {
                                                        strDecapitalize = name3.substring(3);
                                                    } else if (name3.length() >= 5 && Character.isUpperCase(name3.charAt(4))) {
                                                        strDecapitalize = TypeUtils.decapitalize(name3.substring(3));
                                                    } else {
                                                        strDecapitalize = name3.substring(3);
                                                        field = TypeUtils.getField(cls14, strDecapitalize, fieldArr5);
                                                        if (field == null) {
                                                            propertyNamingStrategy3 = propertyNamingStrategy5;
                                                            fieldArr2 = fieldArr5;
                                                        }
                                                    }
                                                }
                                                if (field == null) {
                                                    field = TypeUtils.getField(cls14, strDecapitalize, fieldArr5);
                                                }
                                                if (field != null) {
                                                    z5 = false;
                                                    if (parameterTypes5[0] == Boolean.TYPE) {
                                                        StringBuilder sb2 = new StringBuilder();
                                                        sb2.append("is");
                                                        sb2.append(Character.toUpperCase(strDecapitalize.charAt(0)));
                                                        z4 = true;
                                                        sb2.append(strDecapitalize.substring(1));
                                                        field2 = TypeUtils.getField(cls14, sb2.toString(), fieldArr5);
                                                        if (field2 != null) {
                                                            Class<JSONField> cls42 = cls10;
                                                            JSONField jSONField7 = (JSONField) TypeUtils.getAnnotation(field2, cls42);
                                                            if (jSONField7 == null) {
                                                                cls15 = cls42;
                                                                str2 = str;
                                                                fieldArr6 = fieldArr5;
                                                                iOrdinal = i24;
                                                                jSONField2 = jSONField7;
                                                            } else if (jSONField7.deserialize()) {
                                                                iOrdinal = jSONField7.ordinal();
                                                                iM1889of = SerializerFeature.m1889of(jSONField7.serialzeFeatures());
                                                                iM1888of = Feature.m1888of(jSONField7.parseFeatures());
                                                                if (jSONField7.name().length() != 0) {
                                                                    cls15 = cls42;
                                                                    str2 = str;
                                                                    add(arrayList, new FieldInfo(jSONField7.name(), method3, field2, cls, type, iOrdinal, iM1889of, iM1888of, superMethodAnnotation2, jSONField7, null, mapBuildGenericInfo));
                                                                    propertyNamingStrategy3 = propertyNamingStrategy5;
                                                                    fieldArr2 = fieldArr5;
                                                                } else {
                                                                    cls15 = cls42;
                                                                    str2 = str;
                                                                    fieldArr6 = fieldArr5;
                                                                    jSONField2 = jSONField7;
                                                                    PropertyNamingStrategy propertyNamingStrategy6 = propertyNamingStrategy5;
                                                                    fieldArr2 = fieldArr6;
                                                                    propertyNamingStrategy3 = propertyNamingStrategy6;
                                                                    add(arrayList, new FieldInfo(propertyNamingStrategy5 == null ? propertyNamingStrategy6.translate(strDecapitalize) : strDecapitalize, method3, field2, cls, type, iOrdinal, iM1889of, iM1888of, superMethodAnnotation2, jSONField2, null, mapBuildGenericInfo));
                                                                }
                                                            } else {
                                                                propertyNamingStrategy3 = propertyNamingStrategy5;
                                                                cls15 = cls42;
                                                                fieldArr2 = fieldArr5;
                                                                str2 = str;
                                                            }
                                                        } else {
                                                            str2 = str;
                                                            cls15 = cls10;
                                                            fieldArr6 = fieldArr5;
                                                            jSONField2 = null;
                                                            iOrdinal = i24;
                                                        }
                                                        iM1889of = i25;
                                                        iM1888of = i26;
                                                        PropertyNamingStrategy propertyNamingStrategy62 = propertyNamingStrategy5;
                                                        fieldArr2 = fieldArr6;
                                                        propertyNamingStrategy3 = propertyNamingStrategy62;
                                                        add(arrayList, new FieldInfo(propertyNamingStrategy5 == null ? propertyNamingStrategy62.translate(strDecapitalize) : strDecapitalize, method3, field2, cls, type, iOrdinal, iM1889of, iM1888of, superMethodAnnotation2, jSONField2, null, mapBuildGenericInfo));
                                                    } else {
                                                        z4 = true;
                                                    }
                                                } else {
                                                    z4 = true;
                                                    z5 = false;
                                                }
                                                field2 = field;
                                                if (field2 != null) {
                                                }
                                                iM1889of = i25;
                                                iM1888of = i26;
                                                PropertyNamingStrategy propertyNamingStrategy622 = propertyNamingStrategy5;
                                                fieldArr2 = fieldArr6;
                                                propertyNamingStrategy3 = propertyNamingStrategy622;
                                                add(arrayList, new FieldInfo(propertyNamingStrategy5 == null ? propertyNamingStrategy622.translate(strDecapitalize) : strDecapitalize, method3, field2, cls, type, iOrdinal, iM1889of, iM1888of, superMethodAnnotation2, jSONField2, null, mapBuildGenericInfo));
                                            }
                                            field = null;
                                            if (field == null) {
                                            }
                                            if (field != null) {
                                            }
                                            field2 = field;
                                            if (field2 != null) {
                                            }
                                            iM1889of = i25;
                                            iM1888of = i26;
                                            PropertyNamingStrategy propertyNamingStrategy6222 = propertyNamingStrategy5;
                                            fieldArr2 = fieldArr6;
                                            propertyNamingStrategy3 = propertyNamingStrategy6222;
                                            add(arrayList, new FieldInfo(propertyNamingStrategy5 == null ? propertyNamingStrategy6222.translate(strDecapitalize) : strDecapitalize, method3, field2, cls, type, iOrdinal, iM1889of, iM1888of, superMethodAnnotation2, jSONField2, null, mapBuildGenericInfo));
                                        } else {
                                            propertyNamingStrategy3 = propertyNamingStrategy5;
                                        }
                                        str2 = str;
                                        cls15 = cls10;
                                    } else {
                                        propertyNamingStrategy3 = propertyNamingStrategy5;
                                        str2 = str;
                                        methodArr4 = methodArr2;
                                        cls15 = cls10;
                                    }
                                }
                            }
                        }
                    }
                    propertyNamingStrategy3 = propertyNamingStrategy5;
                    cls11 = cls39;
                    i6 = i23;
                    i7 = length6;
                    cls12 = cls7;
                    methodArr4 = methodArr2;
                }
                cls13 = cls2;
                cls15 = cls6;
                str2 = str;
            }
            i23 = i6 + 1;
            methodArr2 = methodArr4;
            length6 = i7;
            cls7 = cls12;
            cls3 = cls11;
            str = str2;
            cls6 = cls15;
            propertyNamingStrategy5 = propertyNamingStrategy3;
            cls2 = cls13;
        }
        Class<?> cls43 = cls7;
        Class<JSONField> cls44 = cls6;
        PropertyNamingStrategy propertyNamingStrategy7 = propertyNamingStrategy5;
        computeFields(cls, type, propertyNamingStrategy7, arrayList, cls.getFields());
        Method[] methods3 = cls.getMethods();
        int length7 = methods3.length;
        int i27 = 0;
        while (i27 < length7) {
            Method method4 = methods3[i27];
            String name4 = method4.getName();
            if (name4.length() >= i2 && !Modifier.isStatic(method4.getModifiers()) && cls43 == null && name4.startsWith("get") && Character.isUpperCase(name4.charAt(3)) && method4.getParameterTypes().length == 0) {
                Class<Collection> cls45 = cls4;
                if (cls45.isAssignableFrom(method4.getReturnType()) || Map.class.isAssignableFrom(method4.getReturnType()) || AtomicBoolean.class == method4.getReturnType() || AtomicInteger.class == method4.getReturnType() || AtomicLong.class == method4.getReturnType()) {
                    Class<JSONField> cls46 = cls44;
                    JSONField jSONField8 = (JSONField) TypeUtils.getAnnotation(method4, cls46);
                    if (jSONField8 == null || !jSONField8.deserialize()) {
                        if (jSONField8 != null && jSONField8.name().length() > 0) {
                            string = jSONField8.name();
                            fieldArr3 = fieldArr2;
                            c = 3;
                        } else {
                            StringBuilder sb3 = new StringBuilder();
                            c = 3;
                            sb3.append(Character.toLowerCase(name4.charAt(3)));
                            sb3.append(name4.substring(i2));
                            string = sb3.toString();
                            fieldArr3 = fieldArr2;
                            Field field6 = TypeUtils.getField(cls, string, fieldArr3);
                            if (field6 != null && (jSONField = (JSONField) TypeUtils.getAnnotation(field6, cls46)) != null && !jSONField.deserialize()) {
                                fieldArr4 = fieldArr3;
                                cls8 = cls46;
                                cls9 = cls45;
                                i3 = i27;
                                i4 = i2;
                                i5 = length7;
                                methodArr3 = methods3;
                                propertyNamingStrategy2 = propertyNamingStrategy7;
                            }
                            i27 = i3 + 1;
                            length7 = i5;
                            methods3 = methodArr3;
                            cls4 = cls9;
                            i2 = i4;
                            cls44 = cls8;
                            fieldArr2 = fieldArr4;
                            propertyNamingStrategy7 = propertyNamingStrategy2;
                        }
                        if (propertyNamingStrategy7 != null) {
                            string = propertyNamingStrategy7.translate(string);
                        }
                        String str10 = string;
                        if (getField(arrayList, str10) == null) {
                            fieldArr4 = fieldArr3;
                            cls8 = cls46;
                            cls9 = cls45;
                            i3 = i27;
                            i4 = i2;
                            i5 = length7;
                            methodArr3 = methods3;
                            propertyNamingStrategy2 = propertyNamingStrategy7;
                            add(arrayList, new FieldInfo(str10, method4, null, cls, type, 0, 0, 0, jSONField8, null, null, mapBuildGenericInfo));
                        }
                        i27 = i3 + 1;
                        length7 = i5;
                        methods3 = methodArr3;
                        cls4 = cls9;
                        i2 = i4;
                        cls44 = cls8;
                        fieldArr2 = fieldArr4;
                        propertyNamingStrategy7 = propertyNamingStrategy2;
                    } else {
                        cls8 = cls46;
                        cls9 = cls45;
                        i3 = i27;
                        i4 = i2;
                        i5 = length7;
                        methodArr3 = methods3;
                        propertyNamingStrategy2 = propertyNamingStrategy7;
                        fieldArr4 = fieldArr2;
                        i27 = i3 + 1;
                        length7 = i5;
                        methods3 = methodArr3;
                        cls4 = cls9;
                        i2 = i4;
                        cls44 = cls8;
                        fieldArr2 = fieldArr4;
                        propertyNamingStrategy7 = propertyNamingStrategy2;
                    }
                } else {
                    cls9 = cls45;
                    i3 = i27;
                    i4 = i2;
                    i5 = length7;
                    methodArr3 = methods3;
                    propertyNamingStrategy2 = propertyNamingStrategy7;
                }
            } else {
                i3 = i27;
                i4 = i2;
                i5 = length7;
                methodArr3 = methods3;
                propertyNamingStrategy2 = propertyNamingStrategy7;
                cls9 = cls4;
            }
            fieldArr4 = fieldArr2;
            cls8 = cls44;
            i27 = i3 + 1;
            length7 = i5;
            methods3 = methodArr3;
            cls4 = cls9;
            i2 = i4;
            cls44 = cls8;
            fieldArr2 = fieldArr4;
            propertyNamingStrategy7 = propertyNamingStrategy2;
        }
        PropertyNamingStrategy propertyNamingStrategy8 = propertyNamingStrategy7;
        Field[] fieldArr9 = fieldArr2;
        if (arrayList.size() == 0 && (TypeUtils.isXmlField(cls) || z)) {
            for (Class<?> superclass2 = cls; superclass2 != null; superclass2 = superclass2.getSuperclass()) {
                computeFields(cls, type, propertyNamingStrategy8, arrayList, fieldArr9);
            }
        }
        return new JavaBeanInfo(cls, cls43, constructor, creatorConstructor, factoryMethod, method, jSONType, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0019 A[EDGE_INSN: B:44:0x0019->B:6:0x0019 BREAK  A[LOOP:1: B:20:0x0055->B:45:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void computeFields(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, List<FieldInfo> list, Field[] fieldArr) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        Map<TypeVariable, Type> mapBuildGenericInfo = buildGenericInfo(cls);
        int length = fieldArr.length;
        int i6 = 0;
        while (i6 < length) {
            Field field = fieldArr[i6];
            int modifiers = field.getModifiers();
            if ((modifiers & 8) == 0) {
                if ((modifiers & 16) != 0) {
                    Class<?> type2 = field.getType();
                    if (Map.class.isAssignableFrom(type2) || Collection.class.isAssignableFrom(type2) || AtomicLong.class.equals(type2) || AtomicInteger.class.equals(type2) || AtomicBoolean.class.equals(type2)) {
                        Iterator<FieldInfo> it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (it.next().name.equals(field.getName())) {
                                    break;
                                }
                            } else {
                                String name = field.getName();
                                JSONField jSONField = (JSONField) TypeUtils.getAnnotation(field, JSONField.class);
                                if (jSONField == null) {
                                    i = 0;
                                    i2 = 0;
                                    i3 = 0;
                                } else if (jSONField.deserialize()) {
                                    int iOrdinal = jSONField.ordinal();
                                    int iM1889of = SerializerFeature.m1889of(jSONField.serialzeFeatures());
                                    int iM1888of = Feature.m1888of(jSONField.parseFeatures());
                                    if (jSONField.name().length() != 0) {
                                        name = jSONField.name();
                                    }
                                    i = iOrdinal;
                                    i2 = iM1889of;
                                    i3 = iM1888of;
                                }
                                if (propertyNamingStrategy != null) {
                                    name = propertyNamingStrategy.translate(name);
                                }
                                i4 = i6;
                                i5 = length;
                                add(list, new FieldInfo(name, null, field, cls, type, i, i2, i3, null, jSONField, null, mapBuildGenericInfo));
                            }
                        }
                        i4 = i6;
                        i5 = length;
                    } else {
                        i4 = i6;
                        i5 = length;
                    }
                }
            }
            i6 = i4 + 1;
            length = i5;
        }
    }

    public static Constructor<?> getDefaultConstructor(Class<?> cls, Constructor<?>[] constructorArr) {
        Constructor<?> constructor = null;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        int length = constructorArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Constructor<?> constructor2 = constructorArr[i];
            if (constructor2.getParameterTypes().length == 0) {
                constructor = constructor2;
                break;
            }
            i++;
        }
        if (constructor != null || !cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) {
            return constructor;
        }
        for (Constructor<?> constructor3 : constructorArr) {
            Class<?>[] parameterTypes = constructor3.getParameterTypes();
            if (parameterTypes.length == 1 && parameterTypes[0].equals(cls.getDeclaringClass())) {
                return constructor3;
            }
        }
        return constructor;
    }

    public static Constructor<?> getCreatorConstructor(Constructor[] constructorArr) {
        Constructor constructor = null;
        for (Constructor constructor2 : constructorArr) {
            if (((JSONCreator) constructor2.getAnnotation(JSONCreator.class)) != null) {
                if (constructor != null) {
                    throw new JSONException("multi-JSONCreator");
                }
                constructor = constructor2;
            }
        }
        if (constructor != null) {
            return constructor;
        }
        for (Constructor constructor3 : constructorArr) {
            Annotation[][] parameterAnnotations = TypeUtils.getParameterAnnotations(constructor3);
            if (parameterAnnotations.length != 0) {
                int length = parameterAnnotations.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        for (Annotation annotation : parameterAnnotations[i]) {
                            if (annotation instanceof JSONField) {
                                break;
                            }
                        }
                    } else {
                        if (constructor != null) {
                            throw new JSONException("multi-JSONCreator");
                        }
                        constructor = constructor3;
                    }
                    i++;
                }
            }
        }
        return constructor;
    }

    private static Method getFactoryMethod(Class<?> cls, Method[] methodArr, boolean z) {
        Method method = null;
        for (Method method2 : methodArr) {
            if (Modifier.isStatic(method2.getModifiers()) && cls.isAssignableFrom(method2.getReturnType()) && ((JSONCreator) TypeUtils.getAnnotation(method2, JSONCreator.class)) != null) {
                if (method != null) {
                    throw new JSONException("multi-JSONCreator");
                }
                method = method2;
            }
        }
        if (method != null || !z) {
            return method;
        }
        for (Method method3 : methodArr) {
            if (TypeUtils.isJacksonCreator(method3)) {
                return method3;
            }
        }
        return method;
    }

    public static Class<?> getBuilderClass(JSONType jSONType) {
        return getBuilderClass(null, jSONType);
    }

    public static Class<?> getBuilderClass(Class<?> cls, JSONType jSONType) {
        Class<?> clsBuilder;
        if (cls != null && cls.getName().equals("org.springframework.security.web.savedrequest.DefaultSavedRequest")) {
            return TypeUtils.loadClass("org.springframework.security.web.savedrequest.DefaultSavedRequest$Builder");
        }
        if (jSONType == null || (clsBuilder = jSONType.builder()) == Void.class) {
            return null;
        }
        return clsBuilder;
    }
}
