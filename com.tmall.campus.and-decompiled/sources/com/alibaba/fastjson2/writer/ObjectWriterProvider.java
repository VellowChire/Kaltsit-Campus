package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.PropertyNamingStrategy;
import com.alibaba.fastjson2.annotation.JSONField;
import com.alibaba.fastjson2.annotation.JSONType;
import com.alibaba.fastjson2.codec.BeanInfo;
import com.alibaba.fastjson2.codec.FieldInfo;
import com.alibaba.fastjson2.filter.Filter;
import com.alibaba.fastjson2.function.Consumer;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.function.ToIntFunction;
import com.alibaba.fastjson2.time.ZoneId;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.JdbcSupport$TimeWriter;
import com.alibaba.fastjson2.util.JdbcSupport$TimestampWriter;
import com.alibaba.fastjson2.util.TypeUtils;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.File;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.sql.Clob;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectWriterProvider {
    public static final int[] NOT_REFERENCES_TYPE_HASH_CODES;
    public static final int[] PRIMITIVE_HASH_CODES;
    public static ObjectWriterAdapter STACK_TRACE_ELEMENT_WRITER;
    public volatile long userDefineMask;
    public final ConcurrentMap<Type, ObjectWriter> cache = new ConcurrentHashMap();
    public final ConcurrentMap<Type, ObjectWriter> cacheFieldBased = new ConcurrentHashMap();
    public final ConcurrentMap<Class, Class> mixInCache = new ConcurrentHashMap();
    public final PropertyNamingStrategy namingStrategy = null;
    public final ObjectWriterCreator creator = ObjectWriterCreator.INSTANCE;

    public static class VoidObjectWriter implements ObjectWriter {
        public static final VoidObjectWriter INSTANCE = new VoidObjectWriter();

        @Override // com.alibaba.fastjson2.writer.ObjectWriter
        public void write(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        }
    }

    public Class getMixIn(Class cls) {
        return this.mixInCache.get(cls);
    }

    public ObjectWriter getObjectWriter(Class cls) {
        return getObjectWriter(cls, cls, false);
    }

    public ObjectWriter getObjectWriterFromCache(Type type, Class cls, boolean z) {
        if (z) {
            return this.cacheFieldBased.get(type);
        }
        return this.cache.get(type);
    }

    public ObjectWriter getObjectWriter(Type type, Class cls, boolean z) {
        ObjectWriter objectWriterModule;
        ObjectWriter objectWriterPut;
        ObjectWriter objectWriterPut2;
        Class superclass = cls.getSuperclass();
        if (!cls.isEnum() && superclass != null && superclass.isEnum()) {
            return getObjectWriter(superclass, superclass, z);
        }
        if (z && superclass != null && superclass != Object.class && superclass.getName().equals("com.google.protobuf.GeneratedMessageV3")) {
            z = false;
        }
        if (z) {
            objectWriterModule = this.cacheFieldBased.get(type);
        } else {
            objectWriterModule = this.cache.get(type);
        }
        if (objectWriterModule != null) {
            return objectWriterModule;
        }
        if ((!z || !Iterable.class.isAssignableFrom(cls) || Collection.class.isAssignableFrom(cls)) && (objectWriterModule = getObjectWriterModule(type, cls)) != null) {
            if (z) {
                objectWriterPut = this.cacheFieldBased.put(type, objectWriterModule);
            } else {
                objectWriterPut = this.cache.put(type, objectWriterModule);
            }
            return objectWriterPut != null ? objectWriterPut : objectWriterModule;
        }
        switch (cls.getName()) {
            case "android.net.Uri$HierarchicalUri":
            case "android.net.Uri$StringUri":
            case "android.net.Uri$OpaqueUri":
                objectWriterModule = ObjectWriterImplToString.INSTANCE;
                break;
            case "com.alibaba.fastjson.JSONObject":
                objectWriterModule = ObjectWriterImplMap.m1937of(cls);
                break;
        }
        if (objectWriterModule != null) {
            return objectWriterModule;
        }
        ObjectWriter objectWriterCreateObjectWriter = this.creator.createObjectWriter(cls, z ? JSONWriter.Feature.FieldBased.mask : 0L, this);
        if (z) {
            objectWriterPut2 = this.cacheFieldBased.put(type, objectWriterCreateObjectWriter);
        } else {
            objectWriterPut2 = this.cache.put(type, objectWriterCreateObjectWriter);
        }
        return objectWriterPut2 != null ? objectWriterPut2 : objectWriterCreateObjectWriter;
    }

    static {
        Class[] clsArr = {Boolean.TYPE, Boolean.class, Character.class, Character.TYPE, Byte.class, Byte.TYPE, Short.class, Short.TYPE, Integer.class, Integer.TYPE, Long.class, Long.TYPE, Float.class, Float.TYPE, Double.class, Double.TYPE, BigInteger.class, BigDecimal.class, String.class, Currency.class, Date.class, UUID.class, Locale.class, String.class, StackTraceElement.class, Collections.emptyList().getClass(), Collections.emptyMap().getClass(), Collections.emptySet().getClass()};
        int[] iArr = new int[28];
        for (int i = 0; i < 28; i++) {
            iArr[i] = System.identityHashCode(clsArr[i]);
        }
        Arrays.sort(iArr);
        PRIMITIVE_HASH_CODES = iArr;
        int[] iArrCopyOf = Arrays.copyOf(iArr, 31);
        iArrCopyOf[iArrCopyOf.length - 1] = System.identityHashCode(Class.class);
        iArrCopyOf[iArrCopyOf.length - 2] = System.identityHashCode(int[].class);
        iArrCopyOf[iArrCopyOf.length - 3] = System.identityHashCode(long[].class);
        Arrays.sort(iArrCopyOf);
        NOT_REFERENCES_TYPE_HASH_CODES = iArrCopyOf;
    }

    public static boolean isPrimitiveOrEnum(Class<?> cls) {
        return Arrays.binarySearch(PRIMITIVE_HASH_CODES, System.identityHashCode(cls)) >= 0 || ((cls.getModifiers() & 16384) != 0 && cls.getSuperclass() == Enum.class);
    }

    public static boolean isNotReferenceDetect(Class<?> cls) {
        return Arrays.binarySearch(NOT_REFERENCES_TYPE_HASH_CODES, System.identityHashCode(cls)) >= 0 || ((cls.getModifiers() & 16384) != 0 && cls.getSuperclass() == Enum.class);
    }

    public void getBeanInfo(final BeanInfo beanInfo, Class cls) {
        Class cls2;
        Class superclass;
        String str;
        PropertyNamingStrategy propertyNamingStrategy = this.namingStrategy;
        if (propertyNamingStrategy != null && propertyNamingStrategy != PropertyNamingStrategy.NeverUseThisValueExceptDefaultValue) {
            beanInfo.namingStrategy = propertyNamingStrategy.name();
        }
        if (cls != null && (superclass = cls.getSuperclass()) != Object.class && superclass != null && superclass != Enum.class) {
            getBeanInfo(beanInfo, superclass);
            if (beanInfo.seeAlso != null && beanInfo.seeAlsoNames != null) {
                int i = 0;
                while (true) {
                    Class[] clsArr = beanInfo.seeAlso;
                    if (i >= clsArr.length) {
                        break;
                    }
                    if (clsArr[i] == cls) {
                        String[] strArr = beanInfo.seeAlsoNames;
                        if (i < strArr.length && (str = strArr[i]) != null && str.length() != 0) {
                            beanInfo.typeName = str;
                            break;
                        }
                    }
                    i++;
                }
            }
        }
        Annotation[] declaredAnnotations = cls.getDeclaredAnnotations();
        JSONType jSONType = null;
        int i2 = 0;
        final Annotation annotation = null;
        while (i2 < declaredAnnotations.length) {
            Annotation annotation2 = declaredAnnotations[i2];
            Class<? extends Annotation> clsAnnotationType = annotation2.annotationType();
            JSONType jSONType2 = (JSONType) BeanUtils.findAnnotation(annotation2, JSONType.class);
            if (jSONType2 != annotation2) {
                String name = clsAnnotationType.getName();
                if (name.equals("kotlin.Metadata")) {
                    beanInfo.f79101kotlin = true;
                    BeanUtils.getKotlinConstructor(cls, beanInfo);
                    beanInfo.createParameterNames = BeanUtils.getKotlinConstructorParameters(cls);
                } else if (name.equals("com.alibaba.fastjson.annotation.JSONType")) {
                    annotation = annotation2;
                }
            }
            i2++;
            jSONType = jSONType2;
        }
        if (jSONType == null && (cls2 = this.mixInCache.get(cls)) != null) {
            beanInfo.mixIn = true;
            Annotation[] declaredAnnotations2 = cls2.getDeclaredAnnotations();
            int i3 = 0;
            while (i3 < declaredAnnotations2.length) {
                Annotation annotation3 = declaredAnnotations2[i3];
                Class<? extends Annotation> clsAnnotationType2 = annotation3.annotationType();
                JSONType jSONType3 = (JSONType) BeanUtils.findAnnotation(annotation3, JSONType.class);
                if (jSONType3 != annotation3 && clsAnnotationType2.getName().equals("com.alibaba.fastjson.annotation.JSONType")) {
                    annotation = annotation3;
                }
                i3++;
                jSONType = jSONType3;
            }
        }
        if (jSONType != null) {
            Class<?>[] clsArrSeeAlso = jSONType.seeAlso();
            if (clsArrSeeAlso.length != 0) {
                beanInfo.seeAlso = clsArrSeeAlso;
            }
            String strTypeKey = jSONType.typeKey();
            if (!strTypeKey.isEmpty()) {
                beanInfo.typeKey = strTypeKey;
            }
            String strTypeName = jSONType.typeName();
            if (!strTypeName.isEmpty()) {
                beanInfo.typeName = strTypeName;
            }
            for (JSONWriter.Feature feature : jSONType.serializeFeatures()) {
                beanInfo.writerFeatures |= feature.mask;
            }
            beanInfo.namingStrategy = jSONType.naming().name();
            String[] strArrIgnores = jSONType.ignores();
            if (strArrIgnores.length > 0) {
                beanInfo.ignores = strArrIgnores;
            }
            String[] strArrIncludes = jSONType.includes();
            if (strArrIncludes.length > 0) {
                beanInfo.includes = strArrIncludes;
            }
            String[] strArrOrders = jSONType.orders();
            if (strArrOrders.length > 0) {
                beanInfo.orders = strArrOrders;
            }
            Class<?> clsSerializer = jSONType.serializer();
            if (ObjectWriter.class.isAssignableFrom(clsSerializer)) {
                beanInfo.serializer = clsSerializer;
            }
            Class<? extends Filter>[] clsArrSerializeFilters = jSONType.serializeFilters();
            if (clsArrSerializeFilters.length != 0) {
                beanInfo.serializeFilters = clsArrSerializeFilters;
            }
            String str2 = jSONType.format();
            if (!str2.isEmpty()) {
                beanInfo.format = str2;
            }
            String strLocale = jSONType.locale();
            if (!strLocale.isEmpty()) {
                String[] strArrSplit = strLocale.split("_");
                if (strArrSplit.length == 2) {
                    beanInfo.locale = new Locale(strArrSplit[0], strArrSplit[1]);
                }
            }
            if (!jSONType.alphabetic()) {
                beanInfo.alphabetic = false;
            }
            if (jSONType.writeEnumAsJavaBean()) {
                beanInfo.writeEnumAsJavaBean = true;
            }
        } else if (annotation != null) {
            BeanUtils.annotationMethods(annotation.annotationType(), new Consumer() { // from class: com.alibaba.fastjson2.writer.ObjectWriterProvider$$ExternalSyntheticLambda12
                @Override // com.alibaba.fastjson2.function.Consumer
                public final void accept(Object obj) {
                    BeanUtils.processJSONType1x(beanInfo, annotation, (Method) obj);
                }
            });
        }
        Class[] clsArr2 = beanInfo.seeAlso;
        if (clsArr2 == null || clsArr2.length == 0) {
            return;
        }
        String str3 = beanInfo.typeName;
        if (str3 == null || str3.length() == 0) {
            for (Class cls3 : beanInfo.seeAlso) {
                if (cls3 == cls) {
                    beanInfo.typeName = cls.getSimpleName();
                    return;
                }
            }
        }
    }

    public void getFieldInfo(BeanInfo beanInfo, FieldInfo fieldInfo, Class cls, Field field) {
        Class cls2;
        Field declaredField;
        JSONField jSONField = null;
        if (cls != null && (cls2 = this.mixInCache.get(cls)) != null && cls2 != cls) {
            try {
                declaredField = cls2.getDeclaredField(field.getName());
            } catch (Exception unused) {
                declaredField = null;
            }
            if (declaredField != null) {
                getFieldInfo(beanInfo, fieldInfo, cls2, declaredField);
            }
        }
        if (this.mixInCache.get(field.getType()) != null) {
            fieldInfo.fieldClassMixIn = true;
        }
        if (Modifier.isTransient(field.getModifiers())) {
            fieldInfo.ignore = true;
        }
        for (Annotation annotation : field.getDeclaredAnnotations()) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            if ((jSONField != null || (jSONField = (JSONField) BeanUtils.findAnnotation(annotation, JSONField.class)) != annotation) && clsAnnotationType.getName().equals("com.alibaba.fastjson.annotation.JSONField")) {
                processJSONField1x(fieldInfo, annotation);
            }
        }
        if (jSONField == null) {
            return;
        }
        loadFieldInfo(fieldInfo, jSONField);
        Class<?> clsWriteUsing = jSONField.writeUsing();
        if (ObjectWriter.class.isAssignableFrom(clsWriteUsing)) {
            fieldInfo.writeUsing = clsWriteUsing;
        }
        Class<?> clsSerializeUsing = jSONField.serializeUsing();
        if (ObjectWriter.class.isAssignableFrom(clsSerializeUsing)) {
            fieldInfo.writeUsing = clsSerializeUsing;
        }
        if (jSONField.jsonDirect()) {
            fieldInfo.features |= 1125899906842624L;
        }
        if ((fieldInfo.features & JSONWriter.Feature.WriteNonStringValueAsString.mask) == 0 || String.class.equals(field.getType()) || fieldInfo.writeUsing != null) {
            return;
        }
        fieldInfo.writeUsing = ObjectWriterImplToString.class;
    }

    public final void processJSONField1x(final FieldInfo fieldInfo, final Annotation annotation) {
        BeanUtils.annotationMethods(annotation.getClass(), new Consumer() { // from class: com.alibaba.fastjson2.writer.ObjectWriterProvider$$ExternalSyntheticLambda13
            @Override // com.alibaba.fastjson2.function.Consumer
            public final void accept(Object obj) {
                this.f$0.lambda$processJSONField1x$1(annotation, fieldInfo, (Method) obj);
            }
        });
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void lambda$processJSONField1x$1(Annotation annotation, FieldInfo fieldInfo, Method method) {
        String name = method.getName();
        byte b = 0;
        try {
            Object objInvoke = method.invoke(annotation, new Object[0]);
            switch (name.hashCode()) {
                case -1371565692:
                    b = !name.equals("serializeUsing") ? (byte) -1 : (byte) 8;
                    break;
                case -1268779017:
                    if (name.equals("format")) {
                        b = 1;
                        break;
                    }
                    break;
                case -1206994319:
                    if (name.equals("ordinal")) {
                        b = 4;
                        break;
                    }
                    break;
                case -987658292:
                    if (name.equals("unwrapped")) {
                        b = 6;
                        break;
                    }
                    break;
                case -940893828:
                    if (name.equals("serialzeFeatures")) {
                        b = 7;
                        break;
                    }
                    break;
                case -659125328:
                    if (name.equals("defaultValue")) {
                        b = 3;
                        break;
                    }
                    break;
                case -573479200:
                    if (name.equals("serialize")) {
                        b = 5;
                        break;
                    }
                    break;
                case 3373707:
                    if (name.equals("name")) {
                        break;
                    }
                    break;
                case 12396273:
                    if (name.equals("jsonDirect")) {
                        b = 9;
                        break;
                    }
                    break;
                case 102727412:
                    if (name.equals("label")) {
                        b = 2;
                        break;
                    }
                    break;
                default:
                    break;
            }
            switch (b) {
                case 0:
                    String str = (String) objInvoke;
                    if (!str.isEmpty()) {
                        fieldInfo.fieldName = str;
                    }
                    break;
                case 1:
                    loadJsonFieldFormat(fieldInfo, (String) objInvoke);
                    break;
                case 2:
                    String str2 = (String) objInvoke;
                    if (!str2.isEmpty()) {
                        fieldInfo.label = str2;
                    }
                    break;
                case 3:
                    String str3 = (String) objInvoke;
                    if (!str3.isEmpty()) {
                        fieldInfo.defaultValue = str3;
                    }
                    break;
                case 4:
                    Integer num = (Integer) objInvoke;
                    if (num.intValue() != 0) {
                        fieldInfo.ordinal = num.intValue();
                    }
                    break;
                case 5:
                    if (!((Boolean) objInvoke).booleanValue()) {
                        fieldInfo.ignore = true;
                    }
                    break;
                case 6:
                    if (((Boolean) objInvoke).booleanValue()) {
                        fieldInfo.features |= 562949953421312L;
                    }
                    break;
                case 7:
                    applyFeatures(fieldInfo, (Enum[]) objInvoke);
                    break;
                case 8:
                    Class<?> cls = (Class) objInvoke;
                    if (ObjectWriter.class.isAssignableFrom(cls)) {
                        fieldInfo.writeUsing = cls;
                    }
                    break;
                case 9:
                    if (((Boolean) objInvoke).booleanValue()) {
                        fieldInfo.features |= 1125899906842624L;
                    }
                    break;
            }
        } catch (Throwable unused) {
        }
    }

    public final void applyFeatures(FieldInfo fieldInfo, Enum[] enumArr) {
        for (Enum r0 : enumArr) {
            String strName = r0.name();
            strName.hashCode();
            switch (strName) {
                case "WriteNullNumberAsZero":
                    fieldInfo.features |= JSONWriter.Feature.WriteNullNumberAsZero.mask;
                    break;
                case "IgnoreErrorGetter":
                    fieldInfo.features |= JSONWriter.Feature.IgnoreErrorGetter.mask;
                    break;
                case "UseISO8601DateFormat":
                    fieldInfo.format = "iso8601";
                    break;
                case "WriteBigDecimalAsPlain":
                    fieldInfo.features |= JSONWriter.Feature.WriteBigDecimalAsPlain.mask;
                    break;
                case "WriteEnumUsingToString":
                    fieldInfo.features |= JSONWriter.Feature.WriteEnumUsingToString.mask;
                    break;
                case "BrowserCompatible":
                    fieldInfo.features |= JSONWriter.Feature.BrowserCompatible.mask;
                    break;
                case "WriteNullStringAsEmpty":
                    fieldInfo.features |= JSONWriter.Feature.WriteNullStringAsEmpty.mask;
                    break;
                case "NotWriteRootClassName":
                    fieldInfo.features |= JSONWriter.Feature.NotWriteRootClassName.mask;
                    break;
                case "WriteNullListAsEmpty":
                    fieldInfo.features |= JSONWriter.Feature.WriteNullListAsEmpty.mask;
                    break;
                case "WriteNonStringValueAsString":
                    fieldInfo.features |= JSONWriter.Feature.WriteNonStringValueAsString.mask;
                    break;
                case "WriteNullBooleanAsFalse":
                    fieldInfo.features |= JSONWriter.Feature.WriteNullBooleanAsFalse.mask;
                    break;
                case "WriteClassName":
                    fieldInfo.features |= JSONWriter.Feature.WriteClassName.mask;
                    break;
                case "WriteMapNullValue":
                    fieldInfo.features |= JSONWriter.Feature.WriteNulls.mask;
                    break;
            }
        }
    }

    public void getFieldInfo(BeanInfo beanInfo, FieldInfo fieldInfo, Class cls, Method method) {
        Field field;
        Method declaredMethod;
        Class cls2 = this.mixInCache.get(cls);
        String name = method.getName();
        if (cls2 != null && cls2 != cls) {
            try {
                declaredMethod = cls2.getDeclaredMethod(name, method.getParameterTypes());
            } catch (Exception unused) {
                declaredMethod = null;
            }
            if (declaredMethod != null) {
                getFieldInfo(beanInfo, fieldInfo, cls2, declaredMethod);
            }
        }
        if (this.mixInCache.get(method.getReturnType()) != null) {
            fieldInfo.fieldClassMixIn = true;
        }
        int i = 0;
        if (cls != null) {
            Class superclass = cls.getSuperclass();
            Method method2 = BeanUtils.getMethod(superclass, method);
            if (method2 != null) {
                getFieldInfo(beanInfo, fieldInfo, superclass, method2);
            }
            for (Class<?> cls3 : cls.getInterfaces()) {
                Method method3 = BeanUtils.getMethod(cls3, method);
                if (method3 != null) {
                    getFieldInfo(beanInfo, fieldInfo, superclass, method3);
                }
            }
        }
        processAnnotations(fieldInfo, method.getDeclaredAnnotations());
        if (!cls.getName().startsWith("java.lang", 0) && (field = BeanUtils.getField(cls, method)) != null) {
            fieldInfo.features |= 4503599627370496L;
            getFieldInfo(beanInfo, fieldInfo, cls, field);
        }
        boolean z = beanInfo.f79101kotlin;
        if (!z || beanInfo.creatorConstructor == null || beanInfo.createParameterNames == null) {
            return;
        }
        String str = BeanUtils.getterName(method, z, null);
        while (true) {
            String[] strArr = beanInfo.createParameterNames;
            if (i >= strArr.length) {
                return;
            }
            if (str.equals(strArr[i])) {
                Annotation[][] parameterAnnotations = beanInfo.creatorConstructor.getParameterAnnotations();
                if (i < parameterAnnotations.length) {
                    processAnnotations(fieldInfo, parameterAnnotations[i]);
                    return;
                }
            }
            i++;
        }
    }

    public final void processAnnotations(FieldInfo fieldInfo, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            JSONField jSONField = (JSONField) BeanUtils.findAnnotation(annotation, JSONField.class);
            if (jSONField != null) {
                loadFieldInfo(fieldInfo, jSONField);
            } else {
                String name = clsAnnotationType.getName();
                if (name.equals("java.beans.Transient")) {
                    fieldInfo.ignore = true;
                    fieldInfo.isTransient = true;
                } else if (name.equals("com.alibaba.fastjson.annotation.JSONField")) {
                    processJSONField1x(fieldInfo, annotation);
                }
            }
        }
    }

    public final void loadFieldInfo(FieldInfo fieldInfo, JSONField jSONField) {
        String strName = jSONField.name();
        if (!strName.isEmpty()) {
            fieldInfo.fieldName = strName;
        }
        String strDefaultValue = jSONField.defaultValue();
        if (!strDefaultValue.isEmpty()) {
            fieldInfo.defaultValue = strDefaultValue;
        }
        loadJsonFieldFormat(fieldInfo, jSONField.format());
        String strLabel = jSONField.label();
        if (!strLabel.isEmpty()) {
            fieldInfo.label = strLabel;
        }
        if (!fieldInfo.ignore) {
            fieldInfo.ignore = !jSONField.serialize();
        }
        if (jSONField.unwrapped()) {
            fieldInfo.features |= 562949953421312L;
        }
        for (JSONWriter.Feature feature : jSONField.serializeFeatures()) {
            fieldInfo.features |= feature.mask;
        }
        int iOrdinal = jSONField.ordinal();
        if (iOrdinal != 0) {
            fieldInfo.ordinal = iOrdinal;
        }
        if (jSONField.value()) {
            fieldInfo.features |= 281474976710656L;
        }
        if (jSONField.jsonDirect()) {
            fieldInfo.features |= 1125899906842624L;
        }
        Class<?> clsSerializeUsing = jSONField.serializeUsing();
        if (ObjectWriter.class.isAssignableFrom(clsSerializeUsing)) {
            fieldInfo.writeUsing = clsSerializeUsing;
        }
    }

    public final void loadJsonFieldFormat(FieldInfo fieldInfo, String str) {
        if (str.isEmpty()) {
            return;
        }
        String strTrim = str.trim();
        if (strTrim.indexOf(84) != -1 && !strTrim.contains("'T'")) {
            strTrim = strTrim.replaceAll("T", "'T'");
        }
        if (strTrim.isEmpty()) {
            return;
        }
        fieldInfo.format = strTrim;
    }

    public ObjectWriter getExternalObjectWriter(String str, Class cls) {
        str.hashCode();
        if (str.equals("java.sql.Time")) {
            return JdbcSupport$TimeWriter.m1935of(null);
        }
        if (str.equals("java.sql.Timestamp")) {
            return new JdbcSupport$TimestampWriter(null);
        }
        if (Clob.class.isAssignableFrom(cls)) {
            return new ObjectWriter() { // from class: com.alibaba.fastjson2.util.JdbcSupport$ClobWriter
                @Override // com.alibaba.fastjson2.writer.ObjectWriter
                public void write(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
                    try {
                        jSONWriter.writeString(((Clob) obj).getCharacterStream());
                    } catch (SQLException e) {
                        throw new JSONException("get getCharacterStream error", e);
                    }
                }
            };
        }
        return null;
    }

    public ObjectWriter getObjectWriterModule(Type type, Class cls) {
        ObjectWriter objectWriterCreateEnumWriter;
        if (type == String.class) {
            return ObjectWriterImplString.INSTANCE;
        }
        if (cls == null) {
            if (type instanceof Class) {
                cls = (Class) type;
            } else {
                cls = TypeUtils.getMapping(type);
            }
        }
        String name = cls.getName();
        ObjectWriter externalObjectWriter = getExternalObjectWriter(name, cls);
        if (externalObjectWriter != null) {
            return externalObjectWriter;
        }
        switch (name) {
            case "java.util.regex.Pattern":
            case "net.sf.json.JSONNull":
            case "java.net.Inet6Address":
            case "java.net.Inet4Address":
            case "java.text.SimpleDateFormat":
            case "java.net.InetSocketAddress":
                return ObjectWriterMisc.INSTANCE;
            default:
                if (type instanceof ParameterizedType) {
                    ParameterizedType parameterizedType = (ParameterizedType) type;
                    Type rawType = parameterizedType.getRawType();
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    if (rawType == List.class || rawType == ArrayList.class) {
                        if (actualTypeArguments.length == 1 && actualTypeArguments[0] == String.class) {
                            return ObjectWriterImplListStr.INSTANCE;
                        }
                        type = rawType;
                    }
                    if (Map.class.isAssignableFrom(cls)) {
                        return ObjectWriterImplMap.m1938of(type, cls);
                    }
                }
                if (type == LinkedList.class) {
                    return ObjectWriterImplList.INSTANCE;
                }
                if (type == ArrayList.class || type == List.class || List.class.isAssignableFrom(cls)) {
                    return ObjectWriterImplList.INSTANCE;
                }
                if (Collection.class.isAssignableFrom(cls)) {
                    return ObjectWriterImplCollection.INSTANCE;
                }
                if (Map.class.isAssignableFrom(cls)) {
                    return ObjectWriterImplMap.m1937of(cls);
                }
                if (type == Integer.class) {
                    return ObjectWriterImplInt32.INSTANCE;
                }
                if (type == AtomicInteger.class) {
                    return ObjectWriterImplAtomicInteger.INSTANCE;
                }
                if (type == Byte.class) {
                    return ObjectWriterImplInt8.INSTANCE;
                }
                if (type == Short.class) {
                    return ObjectWriterImplInt16.INSTANCE;
                }
                if (type == Long.class) {
                    return ObjectWriterImplInt64.INSTANCE;
                }
                if (type == AtomicLong.class) {
                    return ObjectWriterImplAtomicLong.INSTANCE;
                }
                if (type == AtomicReference.class) {
                    return ObjectWriterImplAtomicReference.INSTANCE;
                }
                if (type == Float.class) {
                    return ObjectWriterImplFloat.INSTANCE;
                }
                if (type == Double.class) {
                    return ObjectWriterImplDouble.INSTANCE;
                }
                if (type == BigInteger.class) {
                    return ObjectWriterBigInteger.INSTANCE;
                }
                if (type == BigDecimal.class) {
                    return ObjectWriterImplBigDecimal.INSTANCE;
                }
                if (type == Boolean.class) {
                    return ObjectWriterImplBoolean.INSTANCE;
                }
                if (type == AtomicBoolean.class) {
                    return ObjectWriterImplAtomicBoolean.INSTANCE;
                }
                if (type == AtomicIntegerArray.class) {
                    return ObjectWriterImplAtomicIntegerArray.INSTANCE;
                }
                if (type == AtomicLongArray.class) {
                    return ObjectWriterImplAtomicLongArray.INSTANCE;
                }
                if (type == Character.class) {
                    return ObjectWriterImplCharacter.INSTANCE;
                }
                if (type instanceof Class) {
                    Class cls2 = (Class) type;
                    if (TimeUnit.class.isAssignableFrom(cls2)) {
                        return new ObjectWriterImplEnum(null, TimeUnit.class, null, null, 0L);
                    }
                    if (Enum.class.isAssignableFrom(cls2) && (objectWriterCreateEnumWriter = createEnumWriter(cls2)) != null) {
                        return objectWriterCreateEnumWriter;
                    }
                    if (JSONPath.class.isAssignableFrom(cls2)) {
                        return ObjectWriterImplToString.INSTANCE;
                    }
                    if (cls2 == boolean[].class) {
                        return ObjectWriterImplBoolValueArray.INSTANCE;
                    }
                    if (cls2 == char[].class) {
                        return ObjectWriterImplCharValueArray.INSTANCE;
                    }
                    if (cls2 == StringBuffer.class || cls2 == StringBuilder.class) {
                        return ObjectWriterImplToString.INSTANCE;
                    }
                    if (cls2 == byte[].class) {
                        return ObjectWriterImplInt8ValueArray.INSTANCE;
                    }
                    if (cls2 == short[].class) {
                        return ObjectWriterImplInt16ValueArray.INSTANCE;
                    }
                    if (cls2 == int[].class) {
                        return ObjectWriterImplInt32ValueArray.INSTANCE;
                    }
                    if (cls2 == long[].class) {
                        return ObjectWriterImplInt64ValueArray.INSTANCE;
                    }
                    if (cls2 == float[].class) {
                        return ObjectWriterImplFloatValueArray.INSTANCE;
                    }
                    if (cls2 == double[].class) {
                        return ObjectWriterImplDoubleValueArray.INSTANCE;
                    }
                    if (cls2 == Byte[].class) {
                        return ObjectWriterImplInt8Array.INSTANCE;
                    }
                    if (cls2 == Integer[].class) {
                        return ObjectWriterImplInt32Array.INSTANCE;
                    }
                    if (cls2 == Long[].class) {
                        return ObjectWriterImplInt64Array.INSTANCE;
                    }
                    if (String[].class == cls2) {
                        return ObjectWriterImplStringArray.INSTANCE;
                    }
                    if (BigDecimal[].class == cls2) {
                        return ObjectWriterImpDecimalArray.INSTANCE;
                    }
                    if (Object[].class.isAssignableFrom(cls2)) {
                        if (cls2 == Object[].class) {
                            return ObjectWriterArray.INSTANCE;
                        }
                        Class<?> componentType = cls2.getComponentType();
                        if (Modifier.isFinal(componentType.getModifiers())) {
                            return new ObjectWriterArrayFinal(componentType, null);
                        }
                        return new ObjectWriterArray(componentType);
                    }
                    if (cls2 == UUID.class) {
                        return ObjectWriterImplUUID.INSTANCE;
                    }
                    if (cls2 == Locale.class) {
                        return ObjectWriterImplLocale.INSTANCE;
                    }
                    if (cls2 == Currency.class) {
                        return ObjectWriterImplCurrency.INSTANCE;
                    }
                    if (TimeZone.class.isAssignableFrom(cls2)) {
                        return ObjectWriterImplTimeZone.INSTANCE;
                    }
                    if (cls2 == URI.class || cls2 == URL.class || cls2 == File.class || ZoneId.class.isAssignableFrom(cls2) || Charset.class.isAssignableFrom(cls2)) {
                        return ObjectWriterImplToString.INSTANCE;
                    }
                    ObjectWriter externalObjectWriter2 = getExternalObjectWriter(cls2.getName(), cls2);
                    if (externalObjectWriter2 != null) {
                        return externalObjectWriter2;
                    }
                    BeanInfo beanInfo = new BeanInfo();
                    Class mixIn = getMixIn(cls2);
                    if (mixIn != null) {
                        getBeanInfo(beanInfo, mixIn);
                    }
                    if (Date.class.isAssignableFrom(cls2)) {
                        if (beanInfo.format != null || beanInfo.locale != null) {
                            return new ObjectWriterImplDate(beanInfo.format, beanInfo.locale);
                        }
                        return ObjectWriterImplDate.INSTANCE;
                    }
                    if (Calendar.class.isAssignableFrom(cls2)) {
                        if (beanInfo.format != null || beanInfo.locale != null) {
                            return new ObjectWriterImplCalendar(beanInfo.format, beanInfo.locale);
                        }
                        return ObjectWriterImplCalendar.INSTANCE;
                    }
                    if (StackTraceElement.class == cls2) {
                        if (STACK_TRACE_ELEMENT_WRITER == null) {
                            STACK_TRACE_ELEMENT_WRITER = new ObjectWriterAdapter(StackTraceElement.class, null, null, 0L, Arrays.asList(ObjectWriters.fieldWriter("fileName", String.class, new Function() { // from class: com.alibaba.fastjson2.writer.ObjectWriterProvider$$ExternalSyntheticLambda0
                                @Override // com.alibaba.fastjson2.function.Function
                                public final Object apply(Object obj) {
                                    return ((StackTraceElement) obj).getFileName();
                                }
                            }), ObjectWriters.fieldWriter(AtomString.ATOM_lineNumber, new ToIntFunction() { // from class: com.alibaba.fastjson2.writer.ObjectWriterProvider$$ExternalSyntheticLambda3
                                @Override // com.alibaba.fastjson2.function.ToIntFunction
                                public final int applyAsInt(Object obj) {
                                    return ((StackTraceElement) obj).getLineNumber();
                                }
                            }), ObjectWriters.fieldWriter("className", String.class, new Function() { // from class: com.alibaba.fastjson2.writer.ObjectWriterProvider$$ExternalSyntheticLambda4
                                @Override // com.alibaba.fastjson2.function.Function
                                public final Object apply(Object obj) {
                                    return ((StackTraceElement) obj).getClassName();
                                }
                            }), ObjectWriters.fieldWriter("methodName", String.class, new Function() { // from class: com.alibaba.fastjson2.writer.ObjectWriterProvider$$ExternalSyntheticLambda5
                                @Override // com.alibaba.fastjson2.function.Function
                                public final Object apply(Object obj) {
                                    return ((StackTraceElement) obj).getMethodName();
                                }
                            })));
                        }
                        return STACK_TRACE_ELEMENT_WRITER;
                    }
                    if (Class.class == cls2) {
                        return ObjectWriterImplClass.INSTANCE;
                    }
                    if (Method.class == cls2) {
                        return new ObjectWriterAdapter(Method.class, null, null, 0L, Arrays.asList(ObjectWriters.fieldWriter("declaringClass", Class.class, new Function() { // from class: com.alibaba.fastjson2.writer.ObjectWriterProvider$$ExternalSyntheticLambda6
                            @Override // com.alibaba.fastjson2.function.Function
                            public final Object apply(Object obj) {
                                return ((Method) obj).getDeclaringClass();
                            }
                        }), ObjectWriters.fieldWriter("name", String.class, new Function() { // from class: com.alibaba.fastjson2.writer.ObjectWriterProvider$$ExternalSyntheticLambda7
                            @Override // com.alibaba.fastjson2.function.Function
                            public final Object apply(Object obj) {
                                return ((Method) obj).getName();
                            }
                        }), ObjectWriters.fieldWriter("parameterTypes", Class[].class, new Function() { // from class: com.alibaba.fastjson2.writer.ObjectWriterProvider$$ExternalSyntheticLambda8
                            @Override // com.alibaba.fastjson2.function.Function
                            public final Object apply(Object obj) {
                                return ((Method) obj).getParameterTypes();
                            }
                        })));
                    }
                    if (Field.class == cls2) {
                        return new ObjectWriterAdapter(Method.class, null, null, 0L, Arrays.asList(ObjectWriters.fieldWriter("declaringClass", Class.class, new Function() { // from class: com.alibaba.fastjson2.writer.ObjectWriterProvider$$ExternalSyntheticLambda9
                            @Override // com.alibaba.fastjson2.function.Function
                            public final Object apply(Object obj) {
                                return ((Field) obj).getDeclaringClass();
                            }
                        }), ObjectWriters.fieldWriter("name", String.class, new Function() { // from class: com.alibaba.fastjson2.writer.ObjectWriterProvider$$ExternalSyntheticLambda10
                            @Override // com.alibaba.fastjson2.function.Function
                            public final Object apply(Object obj) {
                                return ((Field) obj).getName();
                            }
                        })));
                    }
                    if (ParameterizedType.class.isAssignableFrom(cls2)) {
                        return ObjectWriters.objectWriter(ParameterizedType.class, ObjectWriters.fieldWriter("actualTypeArguments", Type[].class, new Function() { // from class: com.alibaba.fastjson2.writer.ObjectWriterProvider$$ExternalSyntheticLambda11
                            @Override // com.alibaba.fastjson2.function.Function
                            public final Object apply(Object obj) {
                                return ((ParameterizedType) obj).getActualTypeArguments();
                            }
                        }), ObjectWriters.fieldWriter("ownerType", Type.class, new Function() { // from class: com.alibaba.fastjson2.writer.ObjectWriterProvider$$ExternalSyntheticLambda1
                            @Override // com.alibaba.fastjson2.function.Function
                            public final Object apply(Object obj) {
                                return ((ParameterizedType) obj).getOwnerType();
                            }
                        }), ObjectWriters.fieldWriter("rawType", Type.class, new Function() { // from class: com.alibaba.fastjson2.writer.ObjectWriterProvider$$ExternalSyntheticLambda2
                            @Override // com.alibaba.fastjson2.function.Function
                            public final Object apply(Object obj) {
                                return ((ParameterizedType) obj).getRawType();
                            }
                        }));
                    }
                }
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ObjectWriter createEnumWriter(Class cls) throws NoSuchMethodException {
        Class cls2;
        if (!cls.isEnum()) {
            Class superclass = cls.getSuperclass();
            cls2 = superclass.isEnum() ? superclass : cls;
        }
        Member enumValueField = BeanUtils.getEnumValueField(cls2, this);
        if (enumValueField == null) {
            Member enumValueField2 = BeanUtils.getEnumValueField(this.mixInCache.get(cls2), this);
            if (enumValueField2 instanceof Field) {
                try {
                    enumValueField = cls2.getField(enumValueField2.getName());
                } catch (NoSuchFieldException | NoSuchMethodException unused) {
                }
            } else if (enumValueField2 instanceof Method) {
                enumValueField = cls2.getMethod(enumValueField2.getName(), new Class[0]);
            }
        }
        Member member = enumValueField;
        BeanInfo beanInfo = new BeanInfo();
        getBeanInfo(beanInfo, cls2);
        if (beanInfo.writeEnumAsJavaBean) {
            return null;
        }
        return new ObjectWriterImplEnum(null, cls2, member, BeanUtils.getEnumAnnotationNames(cls2), 0L);
    }
}
