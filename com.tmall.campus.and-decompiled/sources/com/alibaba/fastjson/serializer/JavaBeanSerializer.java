package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class JavaBeanSerializer extends SerializeFilterable implements ObjectSerializer {
    protected SerializeBeanInfo beanInfo;
    protected final FieldSerializer[] getters;
    private volatile transient long[] hashArray;
    private volatile transient short[] hashArrayMapping;
    protected final FieldSerializer[] sortedGetters;

    public JavaBeanSerializer(Class<?> cls) {
        this(cls, (Map<String, String>) null);
    }

    public JavaBeanSerializer(Class<?> cls, String... strArr) {
        this(cls, createAliasMap(strArr));
    }

    public static Map<String, String> createAliasMap(String... strArr) {
        HashMap map = new HashMap();
        for (String str : strArr) {
            map.put(str, str);
        }
        return map;
    }

    public Class<?> getType() {
        return this.beanInfo.beanType;
    }

    public JavaBeanSerializer(Class<?> cls, Map<String, String> map) {
        this(TypeUtils.buildBeanInfo(cls, map, null));
    }

    public JavaBeanSerializer(SerializeBeanInfo serializeBeanInfo) {
        FieldSerializer[] fieldSerializerArr;
        this.beanInfo = serializeBeanInfo;
        this.sortedGetters = new FieldSerializer[serializeBeanInfo.sortedFields.length];
        int i = 0;
        while (true) {
            fieldSerializerArr = this.sortedGetters;
            if (i >= fieldSerializerArr.length) {
                break;
            }
            fieldSerializerArr[i] = new FieldSerializer(serializeBeanInfo.beanType, serializeBeanInfo.sortedFields[i]);
            i++;
        }
        FieldInfo[] fieldInfoArr = serializeBeanInfo.fields;
        if (fieldInfoArr == serializeBeanInfo.sortedFields) {
            this.getters = fieldSerializerArr;
        } else {
            this.getters = new FieldSerializer[fieldInfoArr.length];
            int i2 = 0;
            while (true) {
                if (i2 >= this.getters.length) {
                    break;
                }
                FieldSerializer fieldSerializer = getFieldSerializer(serializeBeanInfo.fields[i2].name);
                if (fieldSerializer != null) {
                    this.getters[i2] = fieldSerializer;
                    i2++;
                } else {
                    FieldSerializer[] fieldSerializerArr2 = this.sortedGetters;
                    System.arraycopy(fieldSerializerArr2, 0, this.getters, 0, fieldSerializerArr2.length);
                    break;
                }
            }
        }
        JSONType jSONType = serializeBeanInfo.jsonType;
        if (jSONType != null) {
            for (Class<? extends SerializeFilter> cls : jSONType.serialzeFilters()) {
                try {
                    addFilter(cls.getConstructor(new Class[0]).newInstance(new Object[0]));
                } catch (Exception unused) {
                }
            }
        }
    }

    public void writeDirectNonContext(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i);
    }

    public void writeAsArray(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i);
    }

    public void writeAsArrayNonContext(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i, false);
    }

    public void writeNoneASM(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02cb A[Catch: all -> 0x01c7, Exception -> 0x01ce, TryCatch #20 {Exception -> 0x01ce, all -> 0x01c7, blocks: (B:117:0x01a9, B:120:0x01b1, B:122:0x01bd, B:131:0x01db, B:133:0x01e5, B:136:0x01ef, B:138:0x01fb, B:140:0x01ff, B:143:0x020d, B:145:0x0211, B:146:0x0215, B:148:0x021a, B:150:0x021d, B:152:0x0223, B:154:0x022f, B:156:0x0233, B:159:0x0239, B:162:0x0240, B:164:0x0245, B:167:0x0249, B:169:0x0251, B:171:0x025d, B:173:0x0261, B:176:0x0267, B:178:0x026b, B:179:0x0270, B:181:0x0275, B:183:0x0278, B:184:0x027d, B:186:0x0285, B:188:0x0291, B:190:0x0295, B:193:0x029c, B:195:0x02a0, B:196:0x02a5, B:198:0x02aa, B:200:0x02ad, B:202:0x02b4, B:204:0x02b8, B:206:0x02c2, B:210:0x02cb, B:212:0x02cf, B:214:0x02d8, B:216:0x02df, B:218:0x02e5, B:220:0x02e9, B:223:0x02f4, B:225:0x02f8, B:227:0x02fc, B:230:0x0307, B:232:0x030b, B:234:0x030f, B:237:0x031a, B:239:0x031e, B:241:0x0322, B:244:0x0331, B:246:0x0335, B:248:0x0339, B:251:0x0347, B:253:0x034b, B:255:0x034f, B:258:0x035e, B:260:0x0362, B:262:0x0366, B:266:0x0373, B:268:0x0377, B:270:0x037b, B:273:0x0386, B:275:0x0393, B:279:0x039d), top: B:444:0x01a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02df A[Catch: all -> 0x01c7, Exception -> 0x01ce, TryCatch #20 {Exception -> 0x01ce, all -> 0x01c7, blocks: (B:117:0x01a9, B:120:0x01b1, B:122:0x01bd, B:131:0x01db, B:133:0x01e5, B:136:0x01ef, B:138:0x01fb, B:140:0x01ff, B:143:0x020d, B:145:0x0211, B:146:0x0215, B:148:0x021a, B:150:0x021d, B:152:0x0223, B:154:0x022f, B:156:0x0233, B:159:0x0239, B:162:0x0240, B:164:0x0245, B:167:0x0249, B:169:0x0251, B:171:0x025d, B:173:0x0261, B:176:0x0267, B:178:0x026b, B:179:0x0270, B:181:0x0275, B:183:0x0278, B:184:0x027d, B:186:0x0285, B:188:0x0291, B:190:0x0295, B:193:0x029c, B:195:0x02a0, B:196:0x02a5, B:198:0x02aa, B:200:0x02ad, B:202:0x02b4, B:204:0x02b8, B:206:0x02c2, B:210:0x02cb, B:212:0x02cf, B:214:0x02d8, B:216:0x02df, B:218:0x02e5, B:220:0x02e9, B:223:0x02f4, B:225:0x02f8, B:227:0x02fc, B:230:0x0307, B:232:0x030b, B:234:0x030f, B:237:0x031a, B:239:0x031e, B:241:0x0322, B:244:0x0331, B:246:0x0335, B:248:0x0339, B:251:0x0347, B:253:0x034b, B:255:0x034f, B:258:0x035e, B:260:0x0362, B:262:0x0366, B:266:0x0373, B:268:0x0377, B:270:0x037b, B:273:0x0386, B:275:0x0393, B:279:0x039d), top: B:444:0x01a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x049e A[EDGE_INSN: B:359:0x049e->B:342:0x0466 BREAK  A[LOOP:1: B:355:0x0492->B:454:?]] */
    /* JADX WARN: Removed duplicated region for block: B:397:0x053f A[Catch: all -> 0x0552, TRY_ENTER, TryCatch #10 {all -> 0x0552, blocks: (B:394:0x051b, B:397:0x053f, B:407:0x058f, B:409:0x0595, B:410:0x05ad, B:412:0x05b1, B:416:0x05ba, B:417:0x05bf, B:401:0x0556, B:403:0x055a, B:405:0x055e, B:406:0x0579), top: B:432:0x051b }] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0595 A[Catch: all -> 0x0552, TryCatch #10 {all -> 0x0552, blocks: (B:394:0x051b, B:397:0x053f, B:407:0x058f, B:409:0x0595, B:410:0x05ad, B:412:0x05b1, B:416:0x05ba, B:417:0x05bf, B:401:0x0556, B:403:0x055a, B:405:0x055e, B:406:0x0579), top: B:432:0x051b }] */
    /* JADX WARN: Removed duplicated region for block: B:412:0x05b1 A[Catch: all -> 0x0552, TryCatch #10 {all -> 0x0552, blocks: (B:394:0x051b, B:397:0x053f, B:407:0x058f, B:409:0x0595, B:410:0x05ad, B:412:0x05b1, B:416:0x05ba, B:417:0x05bf, B:401:0x0556, B:403:0x055a, B:405:0x055e, B:406:0x0579), top: B:432:0x051b }] */
    /* JADX WARN: Removed duplicated region for block: B:414:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i, boolean z) throws Throwable {
        FieldSerializer[] fieldSerializerArr;
        SerialContext serialContext;
        JSONSerializer jSONSerializer2;
        FieldSerializer fieldSerializer;
        FieldInfo fieldInfo;
        Throwable cause;
        char c;
        SerialContext serialContext2;
        char c2;
        int i2;
        char c3;
        boolean z2;
        FieldSerializer fieldSerializer2;
        Object propertyValueDirect;
        char c4;
        char c5;
        JSONSerializer jSONSerializer3 = jSONSerializer;
        Object obj3 = obj;
        Type type2 = type;
        SerializeWriter serializeWriter = jSONSerializer3.out;
        if (obj3 == null) {
            serializeWriter.writeNull();
            return;
        }
        if (writeReference(jSONSerializer3, obj3, i)) {
            return;
        }
        if (serializeWriter.sortField) {
            fieldSerializerArr = this.sortedGetters;
        } else {
            fieldSerializerArr = this.getters;
        }
        FieldSerializer[] fieldSerializerArr2 = fieldSerializerArr;
        SerialContext serialContext3 = jSONSerializer3.context;
        if (!this.beanInfo.beanType.isEnum()) {
            jSONSerializer.setContext(serialContext3, obj, obj2, this.beanInfo.features, i);
        }
        boolean zIsWriteAsArray = isWriteAsArray(jSONSerializer3, i);
        char c6 = zIsWriteAsArray ? '[' : DinamicTokenizer.TokenLBR;
        char c7 = zIsWriteAsArray ? ']' : DinamicTokenizer.TokenRBR;
        if (!z) {
            try {
                try {
                    serializeWriter.append(c6);
                } catch (Exception e) {
                    e = e;
                    serialContext = serialContext3;
                    jSONSerializer2 = jSONSerializer3;
                    fieldSerializer = null;
                    try {
                        String str = "write javaBean error, fastjson version 1.2.68, class " + obj.getClass().getName();
                        if (obj2 != null) {
                        }
                        if (e.getMessage() != null) {
                        }
                        if (e instanceof InvocationTargetException) {
                        }
                        if (cause != null) {
                        }
                        throw new JSONException(str, e);
                    } catch (Throwable th) {
                        th = th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                serialContext = serialContext3;
                jSONSerializer2 = jSONSerializer3;
            }
        }
        if (fieldSerializerArr2.length > 0 && serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
            jSONSerializer.incrementIndent();
            jSONSerializer.println();
        }
        int i3 = this.beanInfo.features;
        SerializerFeature serializerFeature = SerializerFeature.WriteClassName;
        int i4 = serializerFeature.mask;
        int i5 = i3 & i4;
        char c8 = DinamicTokenizer.TokenCMA;
        if (i5 != 0 || (i & i4) != 0 || jSONSerializer3.isWriteClassName(type2, obj3)) {
            Class<?> cls = obj.getClass();
            if (cls != ((cls == type2 || !(type2 instanceof WildcardType)) ? type2 : TypeUtils.getClass(type))) {
                writeClassName(jSONSerializer3, this.beanInfo.typeKey, obj3);
                c = ',';
            } else {
                c = 0;
            }
            boolean zIsEnabled = serializeWriter.isEnabled(serializerFeature);
            char c9 = writeBefore(jSONSerializer3, obj3, c) == ',' ? (char) 1 : (char) 0;
            boolean zIsEnabled2 = serializeWriter.isEnabled(SerializerFeature.SkipTransientField);
            boolean zIsEnabled3 = serializeWriter.isEnabled(SerializerFeature.IgnoreNonFieldGetter);
            char c10 = c9;
            fieldSerializer = null;
            int i6 = 0;
            while (i6 < fieldSerializerArr2.length) {
                try {
                    try {
                        FieldSerializer fieldSerializer3 = fieldSerializerArr2[i6];
                        FieldInfo fieldInfo2 = fieldSerializer3.fieldInfo;
                        Field field = fieldInfo2.field;
                        FieldSerializer[] fieldSerializerArr3 = fieldSerializerArr2;
                        String str2 = fieldInfo2.name;
                        SerialContext serialContext4 = serialContext3;
                        try {
                            try {
                                Class<?> cls2 = fieldInfo2.fieldClass;
                                boolean zIsEnabled4 = SerializerFeature.isEnabled(serializeWriter.features, fieldInfo2.serialzeFeatures, SerializerFeature.UseSingleQuotes);
                                boolean z3 = serializeWriter.quoteFieldNames && !zIsEnabled4;
                                if (zIsEnabled2) {
                                    try {
                                        try {
                                            if (fieldInfo2.fieldTransient) {
                                                i2 = i6;
                                                c2 = c7;
                                                jSONSerializer2 = jSONSerializer3;
                                                serialContext2 = serialContext4;
                                                c3 = DinamicTokenizer.TokenCMA;
                                            } else if (!zIsEnabled3 || field != null) {
                                                if (!applyName(jSONSerializer3, obj3, str2) || !applyLabel(jSONSerializer3, fieldInfo2.label)) {
                                                    z2 = zIsWriteAsArray;
                                                    i2 = i6;
                                                    c2 = c7;
                                                    jSONSerializer2 = jSONSerializer3;
                                                    serialContext2 = serialContext4;
                                                    c3 = DinamicTokenizer.TokenCMA;
                                                }
                                                String str3 = this.beanInfo.typeKey;
                                                if (str3 == null || !str2.equals(str3) || !jSONSerializer3.isWriteClassName(type2, obj3)) {
                                                    try {
                                                        if (z2) {
                                                            fieldSerializer2 = fieldSerializer;
                                                        } else {
                                                            try {
                                                                propertyValueDirect = fieldSerializer3.getPropertyValueDirect(obj3);
                                                                fieldSerializer2 = fieldSerializer;
                                                            } catch (InvocationTargetException e2) {
                                                                try {
                                                                    if (!serializeWriter.isEnabled(SerializerFeature.IgnoreErrorGetter)) {
                                                                        jSONSerializer2 = jSONSerializer3;
                                                                        serialContext2 = serialContext4;
                                                                        try {
                                                                            throw e2;
                                                                        } catch (Exception e3) {
                                                                            e = e3;
                                                                            fieldSerializer = fieldSerializer3;
                                                                            serialContext = serialContext2;
                                                                            String str4 = "write javaBean error, fastjson version 1.2.68, class " + obj.getClass().getName();
                                                                            if (obj2 != null) {
                                                                            }
                                                                            if (e.getMessage() != null) {
                                                                            }
                                                                            if (e instanceof InvocationTargetException) {
                                                                            }
                                                                            if (cause != null) {
                                                                            }
                                                                            throw new JSONException(str4, e);
                                                                        }
                                                                    }
                                                                    fieldSerializer2 = fieldSerializer3;
                                                                    propertyValueDirect = null;
                                                                } catch (Exception e4) {
                                                                    e = e4;
                                                                    jSONSerializer2 = jSONSerializer3;
                                                                    serialContext2 = serialContext4;
                                                                }
                                                            }
                                                            if (apply(jSONSerializer3, obj3, str2, propertyValueDirect)) {
                                                                i2 = i6;
                                                                c2 = c7;
                                                                jSONSerializer2 = jSONSerializer3;
                                                                serialContext2 = serialContext4;
                                                                c3 = DinamicTokenizer.TokenCMA;
                                                            } else {
                                                                if (cls2 == String.class) {
                                                                    try {
                                                                        if ("trim".equals(fieldInfo2.format) && propertyValueDirect != null) {
                                                                            propertyValueDirect = ((String) propertyValueDirect).trim();
                                                                        }
                                                                    } catch (Exception e5) {
                                                                        e = e5;
                                                                        jSONSerializer2 = jSONSerializer3;
                                                                        serialContext = serialContext4;
                                                                        fieldSerializer = fieldSerializer2;
                                                                        String str42 = "write javaBean error, fastjson version 1.2.68, class " + obj.getClass().getName();
                                                                        if (obj2 != null) {
                                                                        }
                                                                        if (e.getMessage() != null) {
                                                                        }
                                                                        if (e instanceof InvocationTargetException) {
                                                                        }
                                                                        if (cause != null) {
                                                                        }
                                                                        throw new JSONException(str42, e);
                                                                    }
                                                                }
                                                                String strProcessKey = processKey(jSONSerializer3, obj3, str2, propertyValueDirect);
                                                                i2 = i6;
                                                                c2 = c7;
                                                                serialContext2 = serialContext4;
                                                                try {
                                                                    Object objProcessValue = processValue(jSONSerializer, fieldSerializer3.fieldContext, obj, str2, propertyValueDirect, i);
                                                                    if (objProcessValue == null) {
                                                                        int iM1889of = fieldInfo2.serialzeFeatures;
                                                                        JSONField annotation = fieldInfo2.getAnnotation();
                                                                        JSONType jSONType = this.beanInfo.jsonType;
                                                                        if (jSONType != null) {
                                                                            iM1889of |= SerializerFeature.m1889of(jSONType.serialzeFeatures());
                                                                        }
                                                                        if (annotation != null && !"".equals(annotation.defaultValue())) {
                                                                            objProcessValue = annotation.defaultValue();
                                                                        } else if (cls2 != Boolean.class) {
                                                                            if (cls2 == String.class) {
                                                                                int i7 = SerializerFeature.WriteNullStringAsEmpty.mask;
                                                                                int i8 = SerializerFeature.WriteMapNullValue.mask;
                                                                                int i9 = i7 | i8;
                                                                                if (!zIsWriteAsArray && (iM1889of & i9) == 0 && (i9 & serializeWriter.features) == 0) {
                                                                                    jSONSerializer2 = jSONSerializer;
                                                                                    c3 = DinamicTokenizer.TokenCMA;
                                                                                } else if ((iM1889of & i7) != 0 || ((i7 & serializeWriter.features) != 0 && (iM1889of & i8) == 0)) {
                                                                                    objProcessValue = "";
                                                                                }
                                                                            } else if (Number.class.isAssignableFrom(cls2)) {
                                                                                int i10 = SerializerFeature.WriteNullNumberAsZero.mask;
                                                                                int i11 = SerializerFeature.WriteMapNullValue.mask;
                                                                                int i12 = i10 | i11;
                                                                                if (!zIsWriteAsArray && (iM1889of & i12) == 0 && (i12 & serializeWriter.features) == 0) {
                                                                                    jSONSerializer2 = jSONSerializer;
                                                                                    c3 = DinamicTokenizer.TokenCMA;
                                                                                } else if ((iM1889of & i10) != 0) {
                                                                                    objProcessValue = 0;
                                                                                } else if ((i10 & serializeWriter.features) != 0 && (iM1889of & i11) == 0) {
                                                                                    objProcessValue = 0;
                                                                                }
                                                                            } else if (Collection.class.isAssignableFrom(cls2)) {
                                                                                int i13 = SerializerFeature.WriteNullListAsEmpty.mask;
                                                                                int i14 = SerializerFeature.WriteMapNullValue.mask;
                                                                                int i15 = i13 | i14;
                                                                                if (!zIsWriteAsArray && (iM1889of & i15) == 0 && (i15 & serializeWriter.features) == 0) {
                                                                                    jSONSerializer2 = jSONSerializer;
                                                                                    c3 = DinamicTokenizer.TokenCMA;
                                                                                } else if ((iM1889of & i13) != 0) {
                                                                                    objProcessValue = Collections.emptyList();
                                                                                } else if ((i13 & serializeWriter.features) != 0 && (iM1889of & i14) == 0) {
                                                                                    objProcessValue = Collections.emptyList();
                                                                                }
                                                                            } else if (!zIsWriteAsArray && !fieldSerializer3.writeNull) {
                                                                                SerializerFeature serializerFeature2 = SerializerFeature.WriteMapNullValue;
                                                                                if (serializeWriter.isEnabled(serializerFeature2.mask) || (iM1889of & serializerFeature2.mask) != 0) {
                                                                                }
                                                                                jSONSerializer2 = jSONSerializer;
                                                                                c3 = DinamicTokenizer.TokenCMA;
                                                                            }
                                                                        } else {
                                                                            int i16 = SerializerFeature.WriteNullBooleanAsFalse.mask;
                                                                            int i17 = SerializerFeature.WriteMapNullValue.mask;
                                                                            int i18 = i16 | i17;
                                                                            if (zIsWriteAsArray || (iM1889of & i18) != 0 || (i18 & serializeWriter.features) != 0) {
                                                                                if ((iM1889of & i16) != 0) {
                                                                                    objProcessValue = Boolean.FALSE;
                                                                                } else if ((i16 & serializeWriter.features) != 0 && (iM1889of & i17) == 0) {
                                                                                    objProcessValue = Boolean.FALSE;
                                                                                }
                                                                            }
                                                                            jSONSerializer2 = jSONSerializer;
                                                                            c3 = DinamicTokenizer.TokenCMA;
                                                                        }
                                                                        if (objProcessValue != null) {
                                                                            if (!serializeWriter.notWriteDefaultValue) {
                                                                                int i19 = fieldInfo2.serialzeFeatures;
                                                                                int i20 = SerializerFeature.NotWriteDefaultValue.mask;
                                                                                if ((i19 & i20) != 0 || (this.beanInfo.features & i20) != 0) {
                                                                                    Class<?> cls3 = fieldInfo2.fieldClass;
                                                                                    if ((cls3 != Byte.TYPE || !(objProcessValue instanceof Byte) || ((Byte) objProcessValue).byteValue() != 0) && ((cls3 != Short.TYPE || !(objProcessValue instanceof Short) || ((Short) objProcessValue).shortValue() != 0) && ((cls3 != Integer.TYPE || !(objProcessValue instanceof Integer) || ((Integer) objProcessValue).intValue() != 0) && ((cls3 != Long.TYPE || !(objProcessValue instanceof Long) || ((Long) objProcessValue).longValue() != 0) && ((cls3 != Float.TYPE || !(objProcessValue instanceof Float) || ((Float) objProcessValue).floatValue() != 0.0f) && ((cls3 != Double.TYPE || !(objProcessValue instanceof Double) || ((Double) objProcessValue).doubleValue() != 0.0d) && (cls3 != Boolean.TYPE || !(objProcessValue instanceof Boolean) || ((Boolean) objProcessValue).booleanValue()))))))) {
                                                                                    }
                                                                                    jSONSerializer2 = jSONSerializer;
                                                                                    c3 = DinamicTokenizer.TokenCMA;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            if (c10 == 0) {
                                                                                c3 = DinamicTokenizer.TokenCMA;
                                                                            } else if (fieldInfo2.unwrapped && (objProcessValue instanceof Map) && ((Map) objProcessValue).size() == 0) {
                                                                                jSONSerializer2 = jSONSerializer;
                                                                                c3 = DinamicTokenizer.TokenCMA;
                                                                            } else {
                                                                                c3 = DinamicTokenizer.TokenCMA;
                                                                                serializeWriter.write(44);
                                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                                    jSONSerializer.println();
                                                                                }
                                                                            }
                                                                            if (strProcessKey != str2) {
                                                                                if (zIsWriteAsArray) {
                                                                                    c4 = 1;
                                                                                } else {
                                                                                    c4 = 1;
                                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                                }
                                                                                jSONSerializer2 = jSONSerializer;
                                                                                try {
                                                                                    try {
                                                                                        jSONSerializer2.write(objProcessValue);
                                                                                    } catch (Exception e6) {
                                                                                        e = e6;
                                                                                        fieldSerializer = fieldSerializer2;
                                                                                        serialContext = serialContext2;
                                                                                        String str422 = "write javaBean error, fastjson version 1.2.68, class " + obj.getClass().getName();
                                                                                        if (obj2 != null) {
                                                                                            str422 = str422 + ", fieldName : " + obj2;
                                                                                        } else if (fieldSerializer != null && (fieldInfo = fieldSerializer.fieldInfo) != null) {
                                                                                            if (fieldInfo.method != null) {
                                                                                                str422 = str422 + ", method : " + fieldInfo.method.getName();
                                                                                            } else {
                                                                                                str422 = str422 + ", fieldName : " + fieldSerializer.fieldInfo.name;
                                                                                            }
                                                                                        }
                                                                                        if (e.getMessage() != null) {
                                                                                            str422 = str422 + ", " + e.getMessage();
                                                                                        }
                                                                                        cause = e instanceof InvocationTargetException ? e.getCause() : null;
                                                                                        if (cause != null) {
                                                                                            e = cause;
                                                                                        }
                                                                                        throw new JSONException(str422, e);
                                                                                    }
                                                                                } catch (Throwable th3) {
                                                                                    th = th3;
                                                                                    serialContext = serialContext2;
                                                                                    jSONSerializer2.context = serialContext;
                                                                                    throw th;
                                                                                }
                                                                            } else {
                                                                                jSONSerializer2 = jSONSerializer;
                                                                                c4 = 1;
                                                                                if (propertyValueDirect != objProcessValue) {
                                                                                    if (!zIsWriteAsArray) {
                                                                                        fieldSerializer3.writePrefix(jSONSerializer2);
                                                                                    }
                                                                                    jSONSerializer2.write(objProcessValue);
                                                                                } else if (!zIsWriteAsArray) {
                                                                                    boolean zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                                    boolean z4 = !(cls2.isPrimitive() || cls2.getName().startsWith("java.")) || cls2 == Object.class;
                                                                                    if (!zIsEnabled && fieldInfo2.unwrapped && (zIsAssignableFrom || z4)) {
                                                                                        c5 = 0;
                                                                                    } else if (z3) {
                                                                                        char[] cArr = fieldInfo2.name_chars;
                                                                                        c5 = 0;
                                                                                        serializeWriter.write(cArr, 0, cArr.length);
                                                                                    } else {
                                                                                        c5 = 0;
                                                                                        fieldSerializer3.writePrefix(jSONSerializer2);
                                                                                    }
                                                                                    if (!zIsWriteAsArray) {
                                                                                        JSONField annotation2 = fieldInfo2.getAnnotation();
                                                                                        if (cls2 == String.class && (annotation2 == null || annotation2.serializeUsing() == Void.class)) {
                                                                                            if (objProcessValue == null) {
                                                                                                int iM1889of2 = fieldSerializer3.features;
                                                                                                JSONType jSONType2 = this.beanInfo.jsonType;
                                                                                                if (jSONType2 != null) {
                                                                                                    iM1889of2 |= SerializerFeature.m1889of(jSONType2.serialzeFeatures());
                                                                                                }
                                                                                                int i21 = serializeWriter.features;
                                                                                                int i22 = SerializerFeature.WriteNullStringAsEmpty.mask;
                                                                                                if (((i21 & i22) != 0 && (SerializerFeature.WriteMapNullValue.mask & iM1889of2) == 0) || (iM1889of2 & i22) != 0) {
                                                                                                    serializeWriter.writeString("");
                                                                                                } else {
                                                                                                    serializeWriter.writeNull();
                                                                                                }
                                                                                            } else {
                                                                                                String str5 = (String) objProcessValue;
                                                                                                if (zIsEnabled4) {
                                                                                                    serializeWriter.writeStringWithSingleQuote(str5);
                                                                                                } else {
                                                                                                    serializeWriter.writeStringWithDoubleQuote(str5, c5);
                                                                                                }
                                                                                            }
                                                                                        } else if (fieldInfo2.unwrapped && (objProcessValue instanceof Map) && ((Map) objProcessValue).size() == 0) {
                                                                                            c10 = c5;
                                                                                        } else {
                                                                                            fieldSerializer3.writeValue(jSONSerializer2, objProcessValue);
                                                                                        }
                                                                                    } else {
                                                                                        fieldSerializer3.writeValue(jSONSerializer2, objProcessValue);
                                                                                    }
                                                                                    if (fieldInfo2.unwrapped || !(objProcessValue instanceof Map)) {
                                                                                        c10 = c4;
                                                                                        break;
                                                                                    }
                                                                                    Map map = (Map) objProcessValue;
                                                                                    if (map.size() != 0) {
                                                                                        if (!jSONSerializer2.isEnabled(SerializerFeature.WriteMapNullValue)) {
                                                                                            Iterator it = map.values().iterator();
                                                                                            while (it.hasNext()) {
                                                                                                if (it.next() != null) {
                                                                                                    c10 = c4;
                                                                                                    break;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (fieldInfo2.unwrapped) {
                                                                                c10 = c4;
                                                                                break;
                                                                            }
                                                                        }
                                                                    } else if (objProcessValue != null) {
                                                                    }
                                                                } catch (Exception e7) {
                                                                    e = e7;
                                                                    jSONSerializer2 = jSONSerializer;
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    jSONSerializer2 = jSONSerializer;
                                                                }
                                                            }
                                                            fieldSerializer = fieldSerializer2;
                                                        }
                                                        if (apply(jSONSerializer3, obj3, str2, propertyValueDirect)) {
                                                        }
                                                        fieldSerializer = fieldSerializer2;
                                                    } catch (Exception e8) {
                                                        e = e8;
                                                        jSONSerializer2 = jSONSerializer3;
                                                        serialContext2 = serialContext4;
                                                    }
                                                    propertyValueDirect = null;
                                                }
                                            }
                                            i6 = i2 + 1;
                                            obj3 = obj;
                                            type2 = type;
                                            jSONSerializer3 = jSONSerializer2;
                                            fieldSerializerArr2 = fieldSerializerArr3;
                                            c7 = c2;
                                            serialContext3 = serialContext2;
                                            c8 = c3;
                                        } catch (Exception e9) {
                                            e = e9;
                                            jSONSerializer2 = jSONSerializer3;
                                            serialContext = serialContext4;
                                            String str4222 = "write javaBean error, fastjson version 1.2.68, class " + obj.getClass().getName();
                                            if (obj2 != null) {
                                            }
                                            if (e.getMessage() != null) {
                                            }
                                            if (e instanceof InvocationTargetException) {
                                            }
                                            if (cause != null) {
                                            }
                                            throw new JSONException(str4222, e);
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        jSONSerializer2 = jSONSerializer3;
                                        serialContext = serialContext4;
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                jSONSerializer2 = jSONSerializer3;
                                serialContext2 = serialContext4;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            jSONSerializer2 = jSONSerializer3;
                            serialContext2 = serialContext4;
                            serialContext = serialContext2;
                            String str42222 = "write javaBean error, fastjson version 1.2.68, class " + obj.getClass().getName();
                            if (obj2 != null) {
                            }
                            if (e.getMessage() != null) {
                            }
                            if (e instanceof InvocationTargetException) {
                            }
                            if (cause != null) {
                            }
                            throw new JSONException(str42222, e);
                        }
                    } catch (Exception e11) {
                        e = e11;
                        serialContext2 = serialContext3;
                        jSONSerializer2 = jSONSerializer3;
                    } catch (Throwable th7) {
                        th = th7;
                        serialContext2 = serialContext3;
                        jSONSerializer2 = jSONSerializer3;
                    }
                } catch (Exception e12) {
                    e = e12;
                    serialContext = serialContext3;
                    jSONSerializer2 = jSONSerializer3;
                }
            }
            char c11 = c8;
            char c12 = c7;
            serialContext2 = serialContext3;
            jSONSerializer2 = jSONSerializer3;
            FieldSerializer[] fieldSerializerArr4 = fieldSerializerArr2;
            try {
                writeAfter(jSONSerializer2, obj, c10 != 0 ? c11 : (char) 0);
                if (fieldSerializerArr4.length > 0 && serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                    jSONSerializer.decrementIdent();
                    jSONSerializer.println();
                }
                if (!z) {
                    serializeWriter.append(c12);
                }
                jSONSerializer2.context = serialContext2;
                return;
            } catch (Exception e13) {
                e = e13;
                serialContext = serialContext2;
                String str422222 = "write javaBean error, fastjson version 1.2.68, class " + obj.getClass().getName();
                if (obj2 != null) {
                }
                if (e.getMessage() != null) {
                }
                if (e instanceof InvocationTargetException) {
                }
                if (cause != null) {
                }
                throw new JSONException(str422222, e);
            }
        }
        jSONSerializer2.context = serialContext;
        throw th;
    }

    public void writeClassName(JSONSerializer jSONSerializer, String str, Object obj) {
        if (str == null) {
            str = jSONSerializer.config.typeKey;
        }
        jSONSerializer.out.writeFieldName(str, false);
        String name = this.beanInfo.typeName;
        if (name == null) {
            Class<?> superclass = obj.getClass();
            if (TypeUtils.isProxy(superclass)) {
                superclass = superclass.getSuperclass();
            }
            name = superclass.getName();
        }
        jSONSerializer.write(name);
    }

    public boolean writeReference(JSONSerializer jSONSerializer, Object obj, int i) {
        IdentityHashMap<Object, SerialContext> identityHashMap;
        SerialContext serialContext = jSONSerializer.context;
        int i2 = SerializerFeature.DisableCircularReferenceDetect.mask;
        if (serialContext == null || (serialContext.features & i2) != 0 || (i & i2) != 0 || (identityHashMap = jSONSerializer.references) == null || !identityHashMap.containsKey(obj)) {
            return false;
        }
        jSONSerializer.writeReference(obj);
        return true;
    }

    public boolean isWriteAsArray(JSONSerializer jSONSerializer) {
        return isWriteAsArray(jSONSerializer, 0);
    }

    public boolean isWriteAsArray(JSONSerializer jSONSerializer, int i) {
        int i2 = SerializerFeature.BeanToArray.mask;
        return ((this.beanInfo.features & i2) == 0 && !jSONSerializer.out.beanToArray && (i & i2) == 0) ? false : true;
    }

    public Object getFieldValue(Object obj, String str) {
        FieldSerializer fieldSerializer = getFieldSerializer(str);
        if (fieldSerializer == null) {
            throw new JSONException("field not found. " + str);
        }
        try {
            return fieldSerializer.getPropertyValue(obj);
        } catch (IllegalAccessException e) {
            throw new JSONException("getFieldValue error." + str, e);
        } catch (InvocationTargetException e2) {
            throw new JSONException("getFieldValue error." + str, e2);
        }
    }

    public Object getFieldValue(Object obj, String str, long j, boolean z) {
        FieldSerializer fieldSerializer = getFieldSerializer(j);
        if (fieldSerializer == null) {
            if (!z) {
                return null;
            }
            throw new JSONException("field not found. " + str);
        }
        try {
            return fieldSerializer.getPropertyValue(obj);
        } catch (IllegalAccessException e) {
            throw new JSONException("getFieldValue error." + str, e);
        } catch (InvocationTargetException e2) {
            throw new JSONException("getFieldValue error." + str, e2);
        }
    }

    public FieldSerializer getFieldSerializer(String str) {
        if (str == null) {
            return null;
        }
        int length = this.sortedGetters.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            int iCompareTo = this.sortedGetters[i2].fieldInfo.name.compareTo(str);
            if (iCompareTo < 0) {
                i = i2 + 1;
            } else {
                if (iCompareTo <= 0) {
                    return this.sortedGetters[i2];
                }
                length = i2 - 1;
            }
        }
        return null;
    }

    public FieldSerializer getFieldSerializer(long j) {
        PropertyNamingStrategy[] propertyNamingStrategyArrValues;
        int iBinarySearch;
        if (this.hashArray == null) {
            propertyNamingStrategyArrValues = PropertyNamingStrategy.values();
            long[] jArr = new long[this.sortedGetters.length * propertyNamingStrategyArrValues.length];
            int i = 0;
            int i2 = 0;
            while (true) {
                FieldSerializer[] fieldSerializerArr = this.sortedGetters;
                if (i >= fieldSerializerArr.length) {
                    break;
                }
                String str = fieldSerializerArr[i].fieldInfo.name;
                jArr[i2] = TypeUtils.fnv1a_64(str);
                i2++;
                for (PropertyNamingStrategy propertyNamingStrategy : propertyNamingStrategyArrValues) {
                    String strTranslate = propertyNamingStrategy.translate(str);
                    if (!str.equals(strTranslate)) {
                        jArr[i2] = TypeUtils.fnv1a_64(strTranslate);
                        i2++;
                    }
                }
                i++;
            }
            Arrays.sort(jArr, 0, i2);
            this.hashArray = new long[i2];
            System.arraycopy(jArr, 0, this.hashArray, 0, i2);
        } else {
            propertyNamingStrategyArrValues = null;
        }
        int iBinarySearch2 = Arrays.binarySearch(this.hashArray, j);
        if (iBinarySearch2 < 0) {
            return null;
        }
        if (this.hashArrayMapping == null) {
            if (propertyNamingStrategyArrValues == null) {
                propertyNamingStrategyArrValues = PropertyNamingStrategy.values();
            }
            short[] sArr = new short[this.hashArray.length];
            Arrays.fill(sArr, (short) -1);
            int i3 = 0;
            while (true) {
                FieldSerializer[] fieldSerializerArr2 = this.sortedGetters;
                if (i3 >= fieldSerializerArr2.length) {
                    break;
                }
                String str2 = fieldSerializerArr2[i3].fieldInfo.name;
                int iBinarySearch3 = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(str2));
                if (iBinarySearch3 >= 0) {
                    sArr[iBinarySearch3] = (short) i3;
                }
                for (PropertyNamingStrategy propertyNamingStrategy2 : propertyNamingStrategyArrValues) {
                    String strTranslate2 = propertyNamingStrategy2.translate(str2);
                    if (!str2.equals(strTranslate2) && (iBinarySearch = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(strTranslate2))) >= 0) {
                        sArr[iBinarySearch] = (short) i3;
                    }
                }
                i3++;
            }
            this.hashArrayMapping = sArr;
        }
        short s = this.hashArrayMapping[iBinarySearch2];
        if (s != -1) {
            return this.sortedGetters[s];
        }
        return null;
    }

    public List<Object> getFieldValues(Object obj) throws Exception {
        ArrayList arrayList = new ArrayList(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            arrayList.add(fieldSerializer.getPropertyValue(obj));
        }
        return arrayList;
    }

    public List<Object> getObjectFieldValues(Object obj) throws Exception {
        ArrayList arrayList = new ArrayList(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            Class<?> cls = fieldSerializer.fieldInfo.fieldClass;
            if (!cls.isPrimitive() && !cls.getName().startsWith("java.lang.")) {
                arrayList.add(fieldSerializer.getPropertyValue(obj));
            }
        }
        return arrayList;
    }

    public int getSize(Object obj) throws Exception {
        int i = 0;
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            if (fieldSerializer.getPropertyValueDirect(obj) != null) {
                i++;
            }
        }
        return i;
    }

    public Set<String> getFieldNames(Object obj) throws Exception {
        HashSet hashSet = new HashSet();
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            if (fieldSerializer.getPropertyValueDirect(obj) != null) {
                hashSet.add(fieldSerializer.fieldInfo.name);
            }
        }
        return hashSet;
    }

    public Map<String, Object> getFieldValuesMap(Object obj) throws Exception {
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            boolean zIsEnabled = SerializerFeature.isEnabled(fieldSerializer.features, SerializerFeature.SkipTransientField);
            FieldInfo fieldInfo = fieldSerializer.fieldInfo;
            if (!zIsEnabled || fieldInfo == null || !fieldInfo.fieldTransient) {
                if (fieldInfo.unwrapped) {
                    Object json = JSON.toJSON(fieldSerializer.getPropertyValue(obj));
                    if (json instanceof Map) {
                        linkedHashMap.putAll((Map) json);
                    } else {
                        linkedHashMap.put(fieldSerializer.fieldInfo.name, fieldSerializer.getPropertyValue(obj));
                    }
                } else {
                    linkedHashMap.put(fieldInfo.name, fieldSerializer.getPropertyValue(obj));
                }
            }
        }
        return linkedHashMap;
    }

    public BeanContext getBeanContext(int i) {
        return this.sortedGetters[i].fieldContext;
    }

    public Type getFieldType(int i) {
        return this.sortedGetters[i].fieldInfo.fieldType;
    }

    public char writeBefore(JSONSerializer jSONSerializer, Object obj, char c) {
        List<BeforeFilter> list = jSONSerializer.beforeFilters;
        if (list != null) {
            Iterator<BeforeFilter> it = list.iterator();
            while (it.hasNext()) {
                c = it.next().writeBefore(jSONSerializer, obj, c);
            }
        }
        List<BeforeFilter> list2 = this.beforeFilters;
        if (list2 != null) {
            Iterator<BeforeFilter> it2 = list2.iterator();
            while (it2.hasNext()) {
                c = it2.next().writeBefore(jSONSerializer, obj, c);
            }
        }
        return c;
    }

    public char writeAfter(JSONSerializer jSONSerializer, Object obj, char c) {
        List<AfterFilter> list = jSONSerializer.afterFilters;
        if (list != null) {
            Iterator<AfterFilter> it = list.iterator();
            while (it.hasNext()) {
                c = it.next().writeAfter(jSONSerializer, obj, c);
            }
        }
        List<AfterFilter> list2 = this.afterFilters;
        if (list2 != null) {
            Iterator<AfterFilter> it2 = list2.iterator();
            while (it2.hasNext()) {
                c = it2.next().writeAfter(jSONSerializer, obj, c);
            }
        }
        return c;
    }

    public boolean applyLabel(JSONSerializer jSONSerializer, String str) {
        List<LabelFilter> list = jSONSerializer.labelFilters;
        if (list != null) {
            Iterator<LabelFilter> it = list.iterator();
            while (it.hasNext()) {
                if (!it.next().apply(str)) {
                    return false;
                }
            }
        }
        List<LabelFilter> list2 = this.labelFilters;
        if (list2 == null) {
            return true;
        }
        Iterator<LabelFilter> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (!it2.next().apply(str)) {
                return false;
            }
        }
        return true;
    }
}
