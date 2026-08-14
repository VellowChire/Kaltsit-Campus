package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.JSONLexerBase;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.fastjson.parser.ParseContext;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.JavaBeanInfo;
import com.alibaba.fastjson.util.TypeUtils;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public class JavaBeanDeserializer implements ObjectDeserializer {
    private final Map<String, FieldDeserializer> alterNameFieldDeserializers;
    public final JavaBeanInfo beanInfo;
    protected final Class<?> clazz;
    private ConcurrentMap<String, Object> extraFieldDeserializers;
    private Map<String, FieldDeserializer> fieldDeserializerMap;
    private final FieldDeserializer[] fieldDeserializers;
    private transient long[] hashArray;
    private transient short[] hashArrayMapping;
    private transient long[] smartMatchHashArray;
    private transient short[] smartMatchHashArrayMapping;
    protected final FieldDeserializer[] sortedFieldDeserializers;

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 12;
    }

    public JavaBeanDeserializer(ParserConfig parserConfig, Class<?> cls) {
        this(parserConfig, cls, cls);
    }

    public JavaBeanDeserializer(ParserConfig parserConfig, Class<?> cls, Type type) {
        this(parserConfig, JavaBeanInfo.build(cls, type, parserConfig.propertyNamingStrategy, parserConfig.fieldBased, parserConfig.compatibleWithJavaBean, parserConfig.isJacksonCompatible()));
    }

    public JavaBeanDeserializer(ParserConfig parserConfig, JavaBeanInfo javaBeanInfo) {
        this.clazz = javaBeanInfo.clazz;
        this.beanInfo = javaBeanInfo;
        FieldInfo[] fieldInfoArr = javaBeanInfo.sortedFields;
        this.sortedFieldDeserializers = new FieldDeserializer[fieldInfoArr.length];
        int length = fieldInfoArr.length;
        HashMap map = null;
        for (int i = 0; i < length; i++) {
            FieldInfo fieldInfo = javaBeanInfo.sortedFields[i];
            FieldDeserializer fieldDeserializerCreateFieldDeserializer = parserConfig.createFieldDeserializer(parserConfig, javaBeanInfo, fieldInfo);
            this.sortedFieldDeserializers[i] = fieldDeserializerCreateFieldDeserializer;
            if (length > 128) {
                if (this.fieldDeserializerMap == null) {
                    this.fieldDeserializerMap = new HashMap();
                }
                this.fieldDeserializerMap.put(fieldInfo.name, fieldDeserializerCreateFieldDeserializer);
            }
            for (String str : fieldInfo.alternateNames) {
                if (map == null) {
                    map = new HashMap();
                }
                map.put(str, fieldDeserializerCreateFieldDeserializer);
            }
        }
        this.alterNameFieldDeserializers = map;
        FieldInfo[] fieldInfoArr2 = javaBeanInfo.fields;
        this.fieldDeserializers = new FieldDeserializer[fieldInfoArr2.length];
        int length2 = fieldInfoArr2.length;
        for (int i2 = 0; i2 < length2; i2++) {
            this.fieldDeserializers[i2] = getFieldDeserializer(javaBeanInfo.fields[i2].name);
        }
    }

    public FieldDeserializer getFieldDeserializer(String str) {
        return getFieldDeserializer(str, null);
    }

    public FieldDeserializer getFieldDeserializer(String str, int[] iArr) {
        FieldDeserializer fieldDeserializer;
        if (str == null) {
            return null;
        }
        Map<String, FieldDeserializer> map = this.fieldDeserializerMap;
        if (map != null && (fieldDeserializer = map.get(str)) != null) {
            return fieldDeserializer;
        }
        int length = this.sortedFieldDeserializers.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            int iCompareTo = this.sortedFieldDeserializers[i2].fieldInfo.name.compareTo(str);
            if (iCompareTo < 0) {
                i = i2 + 1;
            } else {
                if (iCompareTo <= 0) {
                    if (isSetFlag(i2, iArr)) {
                        return null;
                    }
                    return this.sortedFieldDeserializers[i2];
                }
                length = i2 - 1;
            }
        }
        Map<String, FieldDeserializer> map2 = this.alterNameFieldDeserializers;
        if (map2 != null) {
            return map2.get(str);
        }
        return null;
    }

    public FieldDeserializer getFieldDeserializer(long j) {
        int i = 0;
        if (this.hashArray == null) {
            long[] jArr = new long[this.sortedFieldDeserializers.length];
            int i2 = 0;
            while (true) {
                FieldDeserializer[] fieldDeserializerArr = this.sortedFieldDeserializers;
                if (i2 >= fieldDeserializerArr.length) {
                    break;
                }
                jArr[i2] = TypeUtils.fnv1a_64(fieldDeserializerArr[i2].fieldInfo.name);
                i2++;
            }
            Arrays.sort(jArr);
            this.hashArray = jArr;
        }
        int iBinarySearch = Arrays.binarySearch(this.hashArray, j);
        if (iBinarySearch < 0) {
            return null;
        }
        if (this.hashArrayMapping == null) {
            short[] sArr = new short[this.hashArray.length];
            Arrays.fill(sArr, (short) -1);
            while (true) {
                FieldDeserializer[] fieldDeserializerArr2 = this.sortedFieldDeserializers;
                if (i >= fieldDeserializerArr2.length) {
                    break;
                }
                int iBinarySearch2 = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(fieldDeserializerArr2[i].fieldInfo.name));
                if (iBinarySearch2 >= 0) {
                    sArr[iBinarySearch2] = (short) i;
                }
                i++;
            }
            this.hashArrayMapping = sArr;
        }
        short s = this.hashArrayMapping[iBinarySearch];
        if (s != -1) {
            return this.sortedFieldDeserializers[s];
        }
        return null;
    }

    public static boolean isSetFlag(int i, int[] iArr) {
        if (iArr == null) {
            return false;
        }
        int i2 = i / 32;
        int i3 = i % 32;
        if (i2 < iArr.length) {
            if (((1 << i3) & iArr[i2]) != 0) {
                return true;
            }
        }
        return false;
    }

    public Object createInstance(DefaultJSONParser defaultJSONParser, Type type) {
        Object objNewInstance;
        if ((type instanceof Class) && this.clazz.isInterface()) {
            return Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{(Class) type}, new JSONObject());
        }
        JavaBeanInfo javaBeanInfo = this.beanInfo;
        Constructor<?> constructor = javaBeanInfo.defaultConstructor;
        Object obj = null;
        if (constructor == null && javaBeanInfo.factoryMethod == null) {
            return null;
        }
        Method method = javaBeanInfo.factoryMethod;
        if (method != null && javaBeanInfo.defaultConstructorParameterSize > 0) {
            return null;
        }
        try {
            if (javaBeanInfo.defaultConstructorParameterSize != 0) {
                ParseContext context = defaultJSONParser.getContext();
                if (context == null || context.object == null) {
                    throw new JSONException("can't create non-static inner class instance.");
                }
                if (type instanceof Class) {
                    String name = ((Class) type).getName();
                    String strSubstring = name.substring(0, name.lastIndexOf(36));
                    Object obj2 = context.object;
                    String name2 = obj2.getClass().getName();
                    if (!name2.equals(strSubstring)) {
                        ParseContext parseContext = context.parent;
                        if (parseContext == null || parseContext.object == null || !("java.util.ArrayList".equals(name2) || "java.util.List".equals(name2) || "java.util.Collection".equals(name2) || "java.util.Map".equals(name2) || "java.util.HashMap".equals(name2))) {
                            obj = obj2;
                        } else if (parseContext.object.getClass().getName().equals(strSubstring)) {
                            obj = parseContext.object;
                        }
                        obj2 = obj;
                    }
                    if (obj2 == null || ((obj2 instanceof Collection) && ((Collection) obj2).isEmpty())) {
                        throw new JSONException("can't create non-static inner class instance.");
                    }
                    objNewInstance = constructor.newInstance(obj2);
                } else {
                    throw new JSONException("can't create non-static inner class instance.");
                }
            } else if (constructor != null) {
                objNewInstance = constructor.newInstance(new Object[0]);
            } else {
                objNewInstance = method.invoke(null, new Object[0]);
            }
            if (defaultJSONParser != null && defaultJSONParser.lexer.isEnabled(Feature.InitStringFieldAsEmpty)) {
                for (FieldInfo fieldInfo : this.beanInfo.fields) {
                    if (fieldInfo.fieldClass == String.class) {
                        try {
                            fieldInfo.set(objNewInstance, "");
                        } catch (Exception e) {
                            throw new JSONException("create instance error, class " + this.clazz.getName(), e);
                        }
                    }
                }
            }
            return objNewInstance;
        } catch (JSONException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new JSONException("create instance error, class " + this.clazz.getName(), e3);
        }
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        return (T) deserialze(defaultJSONParser, type, obj, 0);
    }

    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj, int i) {
        return (T) deserialze(defaultJSONParser, type, obj, null, i, null);
    }

    public <T> T deserialzeArrayMapping(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2) {
        Enum<?> enumScanEnum;
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        if (jSONLexer.token() != 14) {
            throw new JSONException("error");
        }
        String strScanTypeName = jSONLexer.scanTypeName(defaultJSONParser.symbolTable);
        if (strScanTypeName != null) {
            ObjectDeserializer seeAlso = getSeeAlso(defaultJSONParser.getConfig(), this.beanInfo, strScanTypeName);
            if (seeAlso == null) {
                seeAlso = defaultJSONParser.getConfig().getDeserializer(defaultJSONParser.getConfig().checkAutoType(strScanTypeName, TypeUtils.getClass(type), jSONLexer.getFeatures()));
            }
            if (seeAlso instanceof JavaBeanDeserializer) {
                return (T) ((JavaBeanDeserializer) seeAlso).deserialzeArrayMapping(defaultJSONParser, type, obj, obj2);
            }
        }
        T t = (T) createInstance(defaultJSONParser, type);
        int length = this.sortedFieldDeserializers.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            char c = i == length + (-1) ? ']' : DinamicTokenizer.TokenCMA;
            FieldDeserializer fieldDeserializer = this.sortedFieldDeserializers[i];
            Class<?> cls = fieldDeserializer.fieldInfo.fieldClass;
            if (cls == Integer.TYPE) {
                fieldDeserializer.setValue((Object) t, jSONLexer.scanInt(c));
            } else if (cls == String.class) {
                fieldDeserializer.setValue((Object) t, jSONLexer.scanString(c));
            } else if (cls == Long.TYPE) {
                fieldDeserializer.setValue(t, jSONLexer.scanLong(c));
            } else if (cls.isEnum()) {
                char current = jSONLexer.getCurrent();
                if (current == '\"' || current == 'n') {
                    enumScanEnum = jSONLexer.scanEnum(cls, defaultJSONParser.getSymbolTable(), c);
                } else if (current >= '0' && current <= '9') {
                    enumScanEnum = ((EnumDeserializer) ((DefaultFieldDeserializer) fieldDeserializer).getFieldValueDeserilizer(defaultJSONParser.getConfig())).valueOf(jSONLexer.scanInt(c));
                } else {
                    enumScanEnum = scanEnum(jSONLexer, c);
                }
                fieldDeserializer.setValue(t, enumScanEnum);
            } else if (cls == Boolean.TYPE) {
                fieldDeserializer.setValue(t, jSONLexer.scanBoolean(c));
            } else if (cls == Float.TYPE) {
                fieldDeserializer.setValue(t, Float.valueOf(jSONLexer.scanFloat(c)));
            } else if (cls == Double.TYPE) {
                fieldDeserializer.setValue(t, Double.valueOf(jSONLexer.scanDouble(c)));
            } else if (cls == Date.class && jSONLexer.getCurrent() == '1') {
                fieldDeserializer.setValue(t, new Date(jSONLexer.scanLong(c)));
            } else if (cls == BigDecimal.class) {
                fieldDeserializer.setValue(t, jSONLexer.scanDecimal(c));
            } else {
                jSONLexer.nextToken(14);
                FieldInfo fieldInfo = fieldDeserializer.fieldInfo;
                fieldDeserializer.setValue(t, defaultJSONParser.parseObject(fieldInfo.fieldType, fieldInfo.name));
                if (jSONLexer.token() == 15) {
                    break;
                }
                check(jSONLexer, c == ']' ? 15 : 16);
            }
            i++;
        }
        jSONLexer.nextToken(16);
        return t;
    }

    public void check(JSONLexer jSONLexer, int i) {
        if (jSONLexer.token() != i) {
            throw new JSONException("syntax error");
        }
    }

    public Enum<?> scanEnum(JSONLexer jSONLexer, char c) {
        throw new JSONException("illegal enum. " + jSONLexer.info());
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x01f2, code lost:
    
        if (r7 == (-2)) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x0377, code lost:
    
        if (r7 == (-2)) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x04cf, code lost:
    
        r6 = r26;
        r1 = getSeeAlso(r6, r31.beanInfo, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x04d7, code lost:
    
        if (r1 != null) goto L381;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x04d9, code lost:
    
        r1 = r6.checkAutoType(r0, com.alibaba.fastjson.util.TypeUtils.getClass(r33), r11.getFeatures());
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x04ed, code lost:
    
        r2 = r1;
        r1 = r32.getConfig().getDeserializer(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x04f3, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x04f4, code lost:
    
        r2 = (T) r1.deserialze(r32, r2, r34);
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x04fa, code lost:
    
        if ((r1 instanceof com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer) == false) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x04fc, code lost:
    
        r1 = (com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x04fe, code lost:
    
        if (r14 == null) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x0500, code lost:
    
        r1 = r1.getFieldDeserializer(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x0504, code lost:
    
        if (r1 == null) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x0506, code lost:
    
        r1.setValue((java.lang.Object) r2, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x0509, code lost:
    
        if (r3 == null) goto L391;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x050b, code lost:
    
        r3.object = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x050f, code lost:
    
        r32.setContext(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x0512, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x0525, code lost:
    
        r29 = r5;
        r7 = r25;
        r13 = r27;
        r36 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:586:0x07d4, code lost:
    
        if (r5[r4].fieldClass != r13) goto L609;
     */
    /* JADX WARN: Code restructure failed: missing block: B:587:0x07d6, code lost:
    
        r2 = r2.kotlinDefaultConstructor;
     */
    /* JADX WARN: Code restructure failed: missing block: B:588:0x07d8, code lost:
    
        if (r2 == null) goto L609;
     */
    /* JADX WARN: Code restructure failed: missing block: B:589:0x07da, code lost:
    
        r2 = (T) r2.newInstance(new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:590:0x07e1, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:592:0x07e3, code lost:
    
        if (r4 >= r0.length) goto L729;
     */
    /* JADX WARN: Code restructure failed: missing block: B:593:0x07e5, code lost:
    
        r5 = r0[r4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:594:0x07e7, code lost:
    
        if (r5 == null) goto L730;
     */
    /* JADX WARN: Code restructure failed: missing block: B:595:0x07e9, code lost:
    
        r6 = r31.beanInfo.fields;
     */
    /* JADX WARN: Code restructure failed: missing block: B:596:0x07ed, code lost:
    
        if (r6 == null) goto L731;
     */
    /* JADX WARN: Code restructure failed: missing block: B:598:0x07f0, code lost:
    
        if (r4 >= r6.length) goto L732;
     */
    /* JADX WARN: Code restructure failed: missing block: B:599:0x07f2, code lost:
    
        r6[r4].set(r2, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:601:0x07f8, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:603:0x07fb, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:605:0x07fd, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:606:0x0800, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:619:0x0860, code lost:
    
        throw new com.alibaba.fastjson.JSONException("create instance error, " + r1 + ", " + r31.beanInfo.creatorConstructor.toGenericString(), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:656:0x0903, code lost:
    
        throw new com.alibaba.fastjson.JSONException("syntax error, unexpect token " + com.alibaba.fastjson.parser.JSONToken.name(r11.token()));
     */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0562 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:424:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x067b A[Catch: all -> 0x0659, TryCatch #16 {all -> 0x0659, blocks: (B:654:0x08d4, B:473:0x0670, B:476:0x067b, B:478:0x0681, B:649:0x08bf, B:651:0x08c7, B:655:0x08e5, B:656:0x0903, B:461:0x0649, B:463:0x064f, B:465:0x0655, B:471:0x0668, B:657:0x0904, B:658:0x090b), top: B:695:0x08d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:612:0x0812 A[Catch: all -> 0x07f8, TRY_ENTER, TryCatch #14 {all -> 0x07f8, blocks: (B:591:0x07e2, B:593:0x07e5, B:595:0x07e9, B:597:0x07ef, B:599:0x07f2, B:612:0x0812, B:613:0x081a, B:615:0x0820, B:617:0x0832, B:631:0x0891, B:633:0x0896, B:640:0x08a5, B:646:0x08b4, B:647:0x08bb, B:618:0x083a, B:619:0x0860), top: B:690:0x07e2, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:664:0x0917  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2, int i, int[] iArr) throws Throwable {
        Object objInvoke;
        int i2;
        String str;
        Object obj3;
        int[] iArr2;
        int i3;
        ParseContext context;
        HashMap map;
        Object objCreateInstance;
        ParseContext parseContext;
        FieldDeserializer[] fieldDeserializerArr;
        int[] iArr3;
        int i4;
        FieldDeserializer fieldDeserializer;
        FieldInfo fieldInfo;
        Class<?> cls;
        JSONField annotation;
        boolean z;
        Object obj4;
        HashMap map2;
        ParserConfig parserConfig;
        Object objValueOf;
        boolean z2;
        Object obj5;
        Class<Integer> cls2;
        ParseContext parseContext2;
        int i5;
        Class<String> cls3;
        int[] iArr4;
        Class<String> cls4;
        int i6;
        ParserConfig parserConfig2;
        Object obj6;
        char c;
        boolean z3;
        ParserConfig parserConfig3;
        int i7;
        String strScanSymbol;
        Object obj7;
        HashMap map3;
        int[] iArr5;
        HashMap map4;
        byte b;
        int i8;
        Object[] objArr;
        FieldInfo[] fieldInfoArr;
        byte b2;
        Object obj8;
        Object obj9;
        char[] cArr;
        FieldInfo fieldInfo2;
        FieldInfo fieldInfo3;
        if (type == JSON.class || type == JSONObject.class) {
            return (T) defaultJSONParser.parse();
        }
        JSONLexerBase jSONLexerBase = (JSONLexerBase) defaultJSONParser.lexer;
        ParserConfig config = defaultJSONParser.getConfig();
        int i9 = jSONLexerBase.token();
        ParseContext parseContext3 = null;
        if (i9 == 8) {
            jSONLexerBase.nextToken(16);
            return null;
        }
        ParseContext context2 = defaultJSONParser.getContext();
        if (obj2 != null && context2 != null) {
            context2 = context2.parent;
        }
        ParseContext parseContext4 = context2;
        try {
        } catch (Throwable th) {
            th = th;
            objInvoke = obj2;
        }
        if (i9 == 13) {
            jSONLexerBase.nextToken(16);
            T t = obj2 == null ? (T) createInstance(defaultJSONParser, type) : (T) obj2;
            defaultJSONParser.setContext(parseContext4);
            return t;
        }
        if (i9 == 14) {
            Feature feature = Feature.SupportArrayToBean;
            int i10 = feature.mask;
            if ((this.beanInfo.parserFeatures & i10) != 0 || jSONLexerBase.isEnabled(feature) || (i & i10) != 0) {
                T t2 = (T) deserialzeArrayMapping(defaultJSONParser, type, obj, obj2);
                defaultJSONParser.setContext(parseContext4);
                return t2;
            }
        }
        Class<Integer> cls5 = Integer.class;
        Class<String> cls6 = String.class;
        try {
        } catch (Throwable th2) {
            th = th2;
            objInvoke = obj2;
            parseContext3 = null;
        }
        if (i9 != 12 && i9 != 16) {
            if (jSONLexerBase.isBlankInput()) {
                defaultJSONParser.setContext(parseContext4);
                return null;
            }
            if (i9 == 4) {
                String strStringVal = jSONLexerBase.stringVal();
                if (strStringVal.length() == 0) {
                    jSONLexerBase.nextToken();
                    defaultJSONParser.setContext(parseContext4);
                    return null;
                }
                JSONType jSONType = this.beanInfo.jsonType;
                if (jSONType != null) {
                    for (Class<?> cls7 : jSONType.seeAlso()) {
                        if (Enum.class.isAssignableFrom(cls7)) {
                            try {
                                T t3 = (T) Enum.valueOf(cls7, strStringVal);
                                defaultJSONParser.setContext(parseContext4);
                                return t3;
                            } catch (IllegalArgumentException unused) {
                                continue;
                            }
                        }
                    }
                }
            }
            if (i9 == 14 && jSONLexerBase.getCurrent() == ']') {
                jSONLexerBase.next();
                jSONLexerBase.nextToken();
                defaultJSONParser.setContext(parseContext4);
                return null;
            }
            JavaBeanInfo javaBeanInfo = this.beanInfo;
            if (javaBeanInfo.factoryMethod != null) {
                FieldInfo[] fieldInfoArr2 = javaBeanInfo.fields;
                if (fieldInfoArr2.length == 1) {
                    try {
                        Class<?> cls8 = fieldInfoArr2[0].fieldClass;
                        if (cls8 == cls5) {
                            if (i9 == 2) {
                                int iIntValue = jSONLexerBase.intValue();
                                jSONLexerBase.nextToken();
                                T t4 = (T) createFactoryInstance(config, Integer.valueOf(iIntValue));
                                defaultJSONParser.setContext(parseContext4);
                                return t4;
                            }
                        } else if (cls8 == cls6 && i9 == 4) {
                            String strStringVal2 = jSONLexerBase.stringVal();
                            jSONLexerBase.nextToken();
                            T t5 = (T) createFactoryInstance(config, strStringVal2);
                            defaultJSONParser.setContext(parseContext4);
                            return t5;
                        }
                    } catch (Exception e) {
                        throw new JSONException(e.getMessage(), e);
                    }
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("syntax error, expect {, actual ");
            sb.append(jSONLexerBase.tokenName());
            sb.append(", pos ");
            sb.append(jSONLexerBase.pos());
            if (obj instanceof String) {
                sb.append(", fieldName ");
                sb.append(obj);
            }
            sb.append(", fastjson-version ");
            sb.append(JSON.VERSION);
            throw new JSONException(sb.toString());
        }
        try {
            if (defaultJSONParser.resolveStatus == 2) {
                i2 = 0;
                defaultJSONParser.resolveStatus = 0;
            } else {
                i2 = 0;
            }
            str = this.beanInfo.typeKey;
            obj3 = obj2;
            iArr2 = iArr;
            i3 = i2;
            context = null;
            map = null;
        } catch (Throwable th3) {
            th = th3;
            objInvoke = obj2;
            parseContext3 = null;
        }
        while (true) {
            try {
                fieldDeserializerArr = this.sortedFieldDeserializers;
                iArr3 = iArr2;
            } catch (Throwable th4) {
                th = th4;
                objCreateInstance = obj3;
            }
            if (i3 >= fieldDeserializerArr.length || i2 >= 16) {
                i4 = i3;
                fieldDeserializer = null;
                fieldInfo = null;
                cls = null;
                annotation = null;
            } else {
                try {
                    fieldDeserializer = fieldDeserializerArr[i3];
                    fieldInfo2 = fieldDeserializer.fieldInfo;
                    i4 = i3;
                    cls = fieldInfo2.fieldClass;
                    annotation = fieldInfo2.getAnnotation();
                } catch (Throwable th5) {
                    th = th5;
                    objInvoke = obj3;
                    parseContext3 = context;
                    if (parseContext3 != null) {
                    }
                    defaultJSONParser.setContext(parseContext4);
                    throw th;
                }
                if (annotation != null) {
                    fieldInfo3 = fieldInfo2;
                    if (fieldDeserializer instanceof DefaultFieldDeserializer) {
                        z = ((DefaultFieldDeserializer) fieldDeserializer).customDeserilizer;
                        fieldInfo = fieldInfo3;
                        if (fieldDeserializer == null) {
                            map2 = map;
                            try {
                                cArr = fieldInfo.name_chars;
                            } catch (Throwable th6) {
                                th = th6;
                                obj4 = obj3;
                                parseContext3 = context;
                                objInvoke = obj4;
                                if (parseContext3 != null) {
                                }
                                defaultJSONParser.setContext(parseContext4);
                                throw th;
                            }
                            if (!z || !jSONLexerBase.matchField(cArr)) {
                                obj4 = obj3;
                                parserConfig = config;
                                if (cls == Integer.TYPE || cls == cls5) {
                                    int iScanFieldInt = jSONLexerBase.scanFieldInt(cArr);
                                    objValueOf = (iScanFieldInt == 0 && jSONLexerBase.matchStat == 5) ? null : Integer.valueOf(iScanFieldInt);
                                    int i11 = jSONLexerBase.matchStat;
                                    if (i11 <= 0) {
                                    }
                                    z2 = true;
                                    z3 = true;
                                    if (z2) {
                                        i6 = i2;
                                        cls4 = cls6;
                                        cls2 = cls5;
                                        objCreateInstance = obj4;
                                        parserConfig3 = parserConfig;
                                        i7 = 13;
                                        strScanSymbol = null;
                                    } else {
                                        i6 = i2;
                                        try {
                                            strScanSymbol = jSONLexerBase.scanSymbol(defaultJSONParser.symbolTable);
                                            if (strScanSymbol == null) {
                                                cls4 = cls6;
                                                try {
                                                    int i12 = jSONLexerBase.token();
                                                    cls2 = cls5;
                                                    if (i12 == 13) {
                                                        jSONLexerBase.nextToken(16);
                                                        obj6 = obj4;
                                                        break;
                                                    }
                                                    if (i12 == 16 && jSONLexerBase.isEnabled(Feature.AllowArbitraryCommas)) {
                                                        obj6 = obj4;
                                                        parserConfig2 = parserConfig;
                                                        c = '\r';
                                                    }
                                                    obj4 = obj6;
                                                    parserConfig = parserConfig2;
                                                    i5 = i6;
                                                    map = map2;
                                                    cls3 = cls4;
                                                    parseContext2 = context;
                                                    iArr4 = iArr3;
                                                    try {
                                                        iArr2 = iArr4;
                                                        cls6 = cls3;
                                                        i2 = i5;
                                                        obj3 = obj4;
                                                        context = parseContext2;
                                                        config = parserConfig;
                                                        i3 = i4 + 1;
                                                        cls5 = cls2;
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        parseContext3 = parseContext2;
                                                        objInvoke = obj5;
                                                        if (parseContext3 != null) {
                                                        }
                                                        defaultJSONParser.setContext(parseContext4);
                                                        throw th;
                                                    }
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    parseContext3 = context;
                                                    objInvoke = obj4;
                                                }
                                            } else {
                                                cls4 = cls6;
                                                cls2 = cls5;
                                            }
                                            if ("$ref" == strScanSymbol && parseContext4 != null) {
                                                jSONLexerBase.nextTokenWithColon(4);
                                                int i13 = jSONLexerBase.token();
                                                if (i13 != 4) {
                                                    throw new JSONException("illegal ref, " + JSONToken.name(i13));
                                                }
                                                String strStringVal3 = jSONLexerBase.stringVal();
                                                if (DinamicConstant.DINAMIC_PREFIX_AT.equals(strStringVal3)) {
                                                    obj8 = (T) parseContext4.object;
                                                } else if ("..".equals(strStringVal3)) {
                                                    ParseContext parseContext5 = parseContext4.parent;
                                                    obj9 = parseContext5.object;
                                                    if (obj9 == null) {
                                                        defaultJSONParser.addResolveTask(new DefaultJSONParser.ResolveTask(parseContext5, strStringVal3));
                                                        defaultJSONParser.resolveStatus = 1;
                                                        obj8 = (T) obj4;
                                                    }
                                                    obj8 = (T) obj9;
                                                } else {
                                                    if ("$".equals(strStringVal3)) {
                                                        ParseContext parseContext6 = parseContext4;
                                                        while (true) {
                                                            ParseContext parseContext7 = parseContext6.parent;
                                                            if (parseContext7 == null) {
                                                                break;
                                                            }
                                                            parseContext6 = parseContext7;
                                                        }
                                                        obj9 = parseContext6.object;
                                                        if (obj9 != null) {
                                                            obj8 = (T) obj9;
                                                        } else {
                                                            defaultJSONParser.addResolveTask(new DefaultJSONParser.ResolveTask(parseContext6, strStringVal3));
                                                            defaultJSONParser.resolveStatus = 1;
                                                        }
                                                    } else {
                                                        if (strStringVal3.indexOf(92) > 0) {
                                                            StringBuilder sb2 = new StringBuilder();
                                                            int i14 = 0;
                                                            while (i14 < strStringVal3.length()) {
                                                                char cCharAt = strStringVal3.charAt(i14);
                                                                if (cCharAt == '\\') {
                                                                    i14++;
                                                                    cCharAt = strStringVal3.charAt(i14);
                                                                }
                                                                sb2.append(cCharAt);
                                                                i14++;
                                                            }
                                                            strStringVal3 = sb2.toString();
                                                        }
                                                        obj8 = (T) defaultJSONParser.resolveReference(strStringVal3);
                                                        if (obj8 == null) {
                                                            defaultJSONParser.addResolveTask(new DefaultJSONParser.ResolveTask(parseContext4, strStringVal3));
                                                            defaultJSONParser.resolveStatus = 1;
                                                        }
                                                    }
                                                    obj8 = (T) obj4;
                                                }
                                                jSONLexerBase.nextToken(13);
                                                if (jSONLexerBase.token() != 13) {
                                                    throw new JSONException("illegal ref");
                                                }
                                                jSONLexerBase.nextToken(16);
                                                defaultJSONParser.setContext(parseContext4, obj8, obj);
                                                if (context != null) {
                                                    context.object = obj8;
                                                }
                                                defaultJSONParser.setContext(parseContext4);
                                                return (T) obj8;
                                            }
                                            if ((str == null || !str.equals(strScanSymbol)) && JSON.DEFAULT_TYPE_KEY != strScanSymbol) {
                                                objCreateInstance = obj4;
                                                parserConfig3 = parserConfig;
                                                i7 = 13;
                                            }
                                            jSONLexerBase.nextTokenWithColon(4);
                                            if (jSONLexerBase.token() != 4) {
                                                throw new JSONException("syntax error");
                                            }
                                            String strStringVal4 = jSONLexerBase.stringVal();
                                            jSONLexerBase.nextToken(16);
                                            if (!strStringVal4.equals(this.beanInfo.typeName) && !defaultJSONParser.isEnabled(Feature.IgnoreAutoType)) {
                                                break;
                                            }
                                            obj6 = obj4;
                                            parserConfig2 = parserConfig;
                                            try {
                                                c = '\r';
                                                if (jSONLexerBase.token() == 13) {
                                                    jSONLexerBase.nextToken();
                                                    break;
                                                }
                                                obj4 = obj6;
                                                parserConfig = parserConfig2;
                                                i5 = i6;
                                                map = map2;
                                                cls3 = cls4;
                                                parseContext2 = context;
                                                iArr4 = iArr3;
                                                iArr2 = iArr4;
                                                cls6 = cls3;
                                                i2 = i5;
                                                obj3 = obj4;
                                                context = parseContext2;
                                                config = parserConfig;
                                                i3 = i4 + 1;
                                                cls5 = cls2;
                                            } catch (Throwable th9) {
                                                th = th9;
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            obj6 = obj4;
                                        }
                                        parseContext3 = context;
                                        objInvoke = obj6;
                                    }
                                    if (objCreateInstance == null && map2 == null) {
                                        try {
                                            objCreateInstance = createInstance(defaultJSONParser, type);
                                            if (objCreateInstance == null) {
                                                parseContext = context;
                                                try {
                                                    parserConfig = parserConfig3;
                                                    map2 = new HashMap(this.fieldDeserializers.length);
                                                } catch (Throwable th11) {
                                                    th = th11;
                                                    objInvoke = objCreateInstance;
                                                    parseContext3 = parseContext;
                                                }
                                            } else {
                                                parseContext = context;
                                                parserConfig = parserConfig3;
                                            }
                                            ParseContext context3 = defaultJSONParser.setContext(parseContext4, objCreateInstance, obj);
                                            iArr5 = iArr3 == null ? new int[(this.fieldDeserializers.length / 32) + 1] : iArr3;
                                            obj7 = objCreateInstance;
                                            map3 = map2;
                                            parseContext2 = context3;
                                        } catch (Throwable th12) {
                                            th = th12;
                                            parseContext = context;
                                            objInvoke = objCreateInstance;
                                            parseContext3 = parseContext;
                                            if (parseContext3 != null) {
                                            }
                                            defaultJSONParser.setContext(parseContext4);
                                            throw th;
                                        }
                                    } else {
                                        parserConfig = parserConfig3;
                                        obj7 = objCreateInstance;
                                        map3 = map2;
                                        parseContext2 = context;
                                        iArr5 = iArr3;
                                    }
                                    if (z2) {
                                        i5 = i6;
                                        cls3 = cls4;
                                        map4 = map3;
                                        obj5 = obj7;
                                        b = 0;
                                        i8 = i7;
                                        if (parseField(defaultJSONParser, strScanSymbol, obj7, type, map3 == null ? new HashMap(this.fieldDeserializers.length) : map3, iArr5)) {
                                            if (jSONLexerBase.token() == 17) {
                                                throw new JSONException("syntax error, unexpect token ':'");
                                            }
                                            if (jSONLexerBase.token() != 16) {
                                            }
                                        } else {
                                            if (jSONLexerBase.token() == i8) {
                                                jSONLexerBase.nextToken();
                                                break;
                                            }
                                            iArr4 = iArr5;
                                            map = map4;
                                            obj4 = obj5;
                                            iArr2 = iArr4;
                                            cls6 = cls3;
                                            i2 = i5;
                                            obj3 = obj4;
                                            context = parseContext2;
                                            config = parserConfig;
                                            i3 = i4 + 1;
                                            cls5 = cls2;
                                        }
                                    } else {
                                        if (z3) {
                                            if (obj7 == null) {
                                                map3.put(fieldInfo.name, objValueOf);
                                            } else if (objValueOf != null) {
                                                fieldDeserializer.setValue(obj7, objValueOf);
                                            } else if (cls != Integer.TYPE && cls != Long.TYPE && cls != Float.TYPE && cls != Double.TYPE && cls != Boolean.TYPE) {
                                                fieldDeserializer.setValue(obj7, objValueOf);
                                            }
                                            if (iArr5 != null) {
                                                int i15 = i4 / 32;
                                                iArr5[i15] = (1 << (i4 % 32)) | iArr5[i15];
                                            }
                                            obj5 = obj7;
                                            if (jSONLexerBase.matchStat == 4) {
                                                cls3 = cls4;
                                                b = 0;
                                                map4 = map3;
                                                break;
                                            }
                                            i8 = i7;
                                            i5 = i6;
                                            b = 0;
                                            cls3 = cls4;
                                        } else {
                                            try {
                                                fieldDeserializer.parseField(defaultJSONParser, obj7, type, map3);
                                                obj5 = obj7;
                                                i8 = i7;
                                                i5 = i6;
                                                cls3 = cls4;
                                                b = 0;
                                            } catch (Throwable th13) {
                                                th = th13;
                                                objInvoke = obj7;
                                                parseContext3 = parseContext2;
                                            }
                                        }
                                        map4 = map3;
                                        if (jSONLexerBase.token() != 16) {
                                            iArr4 = iArr5;
                                            map = map4;
                                            obj4 = obj5;
                                            iArr2 = iArr4;
                                            cls6 = cls3;
                                            i2 = i5;
                                            obj3 = obj4;
                                            context = parseContext2;
                                            config = parserConfig;
                                            i3 = i4 + 1;
                                            cls5 = cls2;
                                        } else {
                                            if (jSONLexerBase.token() == i8) {
                                                jSONLexerBase.nextToken(16);
                                                break;
                                            }
                                            if (jSONLexerBase.token() == 18 || jSONLexerBase.token() == 1) {
                                                break;
                                            }
                                            iArr4 = iArr5;
                                            map = map4;
                                            obj4 = obj5;
                                            iArr2 = iArr4;
                                            cls6 = cls3;
                                            i2 = i5;
                                            obj3 = obj4;
                                            context = parseContext2;
                                            config = parserConfig;
                                            i3 = i4 + 1;
                                            cls5 = cls2;
                                        }
                                    }
                                } else if (cls == Long.TYPE || cls == Long.class) {
                                    long jScanFieldLong = jSONLexerBase.scanFieldLong(cArr);
                                    objValueOf = (jScanFieldLong == 0 && jSONLexerBase.matchStat == 5) ? null : Long.valueOf(jScanFieldLong);
                                    int i16 = jSONLexerBase.matchStat;
                                    if (i16 > 0) {
                                        z2 = true;
                                        z3 = true;
                                        if (z2) {
                                        }
                                        if (objCreateInstance == null) {
                                            parserConfig = parserConfig3;
                                            obj7 = objCreateInstance;
                                            map3 = map2;
                                            parseContext2 = context;
                                            iArr5 = iArr3;
                                            if (z2) {
                                            }
                                        }
                                    } else {
                                        if (i16 == -2) {
                                            i5 = i2 + 1;
                                            cls3 = cls6;
                                            cls2 = cls5;
                                            map = map2;
                                            parseContext2 = context;
                                            iArr4 = iArr3;
                                            iArr2 = iArr4;
                                            cls6 = cls3;
                                            i2 = i5;
                                            obj3 = obj4;
                                            context = parseContext2;
                                            config = parserConfig;
                                            i3 = i4 + 1;
                                            cls5 = cls2;
                                        }
                                        z2 = false;
                                        z3 = false;
                                        if (z2) {
                                        }
                                        if (objCreateInstance == null) {
                                        }
                                    }
                                } else if (cls == cls6) {
                                    objValueOf = jSONLexerBase.scanFieldString(cArr);
                                    int i17 = jSONLexerBase.matchStat;
                                    if (i17 <= 0) {
                                    }
                                    z2 = true;
                                    z3 = true;
                                    if (z2) {
                                    }
                                    if (objCreateInstance == null) {
                                    }
                                } else if (cls == Date.class && fieldInfo.format == null) {
                                    objValueOf = jSONLexerBase.scanFieldDate(cArr);
                                    int i18 = jSONLexerBase.matchStat;
                                    if (i18 > 0) {
                                        z2 = true;
                                        z3 = true;
                                        if (z2) {
                                        }
                                        if (objCreateInstance == null) {
                                        }
                                    } else {
                                        if (i18 == -2) {
                                            i5 = i2 + 1;
                                            cls3 = cls6;
                                            cls2 = cls5;
                                            map = map2;
                                            parseContext2 = context;
                                            iArr4 = iArr3;
                                            iArr2 = iArr4;
                                            cls6 = cls3;
                                            i2 = i5;
                                            obj3 = obj4;
                                            context = parseContext2;
                                            config = parserConfig;
                                            i3 = i4 + 1;
                                            cls5 = cls2;
                                        }
                                        z2 = false;
                                        z3 = false;
                                        if (z2) {
                                        }
                                        if (objCreateInstance == null) {
                                        }
                                    }
                                } else if (cls == BigDecimal.class) {
                                    objValueOf = jSONLexerBase.scanFieldDecimal(cArr);
                                    int i19 = jSONLexerBase.matchStat;
                                    if (i19 > 0) {
                                        z2 = true;
                                        z3 = true;
                                        if (z2) {
                                        }
                                        if (objCreateInstance == null) {
                                        }
                                    } else {
                                        if (i19 == -2) {
                                            i5 = i2 + 1;
                                            cls3 = cls6;
                                            cls2 = cls5;
                                            map = map2;
                                            parseContext2 = context;
                                            iArr4 = iArr3;
                                            iArr2 = iArr4;
                                            cls6 = cls3;
                                            i2 = i5;
                                            obj3 = obj4;
                                            context = parseContext2;
                                            config = parserConfig;
                                            i3 = i4 + 1;
                                            cls5 = cls2;
                                        }
                                        z2 = false;
                                        z3 = false;
                                        if (z2) {
                                        }
                                        if (objCreateInstance == null) {
                                        }
                                    }
                                } else if (cls == BigInteger.class) {
                                    objValueOf = jSONLexerBase.scanFieldBigInteger(cArr);
                                    int i20 = jSONLexerBase.matchStat;
                                    if (i20 > 0) {
                                        z2 = true;
                                        z3 = true;
                                        if (z2) {
                                        }
                                        if (objCreateInstance == null) {
                                        }
                                    } else {
                                        if (i20 == -2) {
                                            i5 = i2 + 1;
                                            cls3 = cls6;
                                            cls2 = cls5;
                                            map = map2;
                                            parseContext2 = context;
                                            iArr4 = iArr3;
                                            iArr2 = iArr4;
                                            cls6 = cls3;
                                            i2 = i5;
                                            obj3 = obj4;
                                            context = parseContext2;
                                            config = parserConfig;
                                            i3 = i4 + 1;
                                            cls5 = cls2;
                                        }
                                        z2 = false;
                                        z3 = false;
                                        if (z2) {
                                        }
                                        if (objCreateInstance == null) {
                                        }
                                    }
                                } else if (cls == Boolean.TYPE || cls == Boolean.class) {
                                    objValueOf = jSONLexerBase.matchStat == 5 ? null : Boolean.valueOf(jSONLexerBase.scanFieldBoolean(cArr));
                                    int i21 = jSONLexerBase.matchStat;
                                    if (i21 > 0) {
                                        z2 = true;
                                        z3 = true;
                                        if (z2) {
                                        }
                                        if (objCreateInstance == null) {
                                        }
                                    } else {
                                        if (i21 == -2) {
                                            i5 = i2 + 1;
                                            cls3 = cls6;
                                            cls2 = cls5;
                                            map = map2;
                                            parseContext2 = context;
                                            iArr4 = iArr3;
                                            iArr2 = iArr4;
                                            cls6 = cls3;
                                            i2 = i5;
                                            obj3 = obj4;
                                            context = parseContext2;
                                            config = parserConfig;
                                            i3 = i4 + 1;
                                            cls5 = cls2;
                                        }
                                        z2 = false;
                                        z3 = false;
                                        if (z2) {
                                        }
                                        if (objCreateInstance == null) {
                                        }
                                    }
                                } else if (cls == Float.TYPE || cls == Float.class) {
                                    float fScanFieldFloat = jSONLexerBase.scanFieldFloat(cArr);
                                    objValueOf = (fScanFieldFloat == 0.0f && jSONLexerBase.matchStat == 5) ? null : Float.valueOf(fScanFieldFloat);
                                    int i22 = jSONLexerBase.matchStat;
                                    if (i22 > 0) {
                                        z2 = true;
                                        z3 = true;
                                        if (z2) {
                                        }
                                        if (objCreateInstance == null) {
                                        }
                                    } else {
                                        if (i22 == -2) {
                                            i5 = i2 + 1;
                                            cls3 = cls6;
                                            cls2 = cls5;
                                            map = map2;
                                            parseContext2 = context;
                                            iArr4 = iArr3;
                                            iArr2 = iArr4;
                                            cls6 = cls3;
                                            i2 = i5;
                                            obj3 = obj4;
                                            context = parseContext2;
                                            config = parserConfig;
                                            i3 = i4 + 1;
                                            cls5 = cls2;
                                        }
                                        z2 = false;
                                        z3 = false;
                                        if (z2) {
                                        }
                                        if (objCreateInstance == null) {
                                        }
                                    }
                                } else if (cls == Double.TYPE || cls == Double.class) {
                                    double dScanFieldDouble = jSONLexerBase.scanFieldDouble(cArr);
                                    objValueOf = (dScanFieldDouble == 0.0d && jSONLexerBase.matchStat == 5) ? null : Double.valueOf(dScanFieldDouble);
                                    int i23 = jSONLexerBase.matchStat;
                                    if (i23 > 0) {
                                        z2 = true;
                                        z3 = true;
                                        if (z2) {
                                        }
                                        if (objCreateInstance == null) {
                                        }
                                    } else {
                                        if (i23 == -2) {
                                            i5 = i2 + 1;
                                            cls3 = cls6;
                                            cls2 = cls5;
                                            map = map2;
                                            parseContext2 = context;
                                            iArr4 = iArr3;
                                            iArr2 = iArr4;
                                            cls6 = cls3;
                                            i2 = i5;
                                            obj3 = obj4;
                                            context = parseContext2;
                                            config = parserConfig;
                                            i3 = i4 + 1;
                                            cls5 = cls2;
                                        }
                                        z2 = false;
                                        z3 = false;
                                        if (z2) {
                                        }
                                        if (objCreateInstance == null) {
                                        }
                                    }
                                } else if (cls.isEnum() && (defaultJSONParser.getConfig().getDeserializer(cls) instanceof EnumDeserializer) && (annotation == null || annotation.deserializeUsing() == Void.class)) {
                                    if (fieldDeserializer instanceof DefaultFieldDeserializer) {
                                        objValueOf = scanEnum(jSONLexerBase, cArr, ((DefaultFieldDeserializer) fieldDeserializer).fieldValueDeserilizer);
                                        int i24 = jSONLexerBase.matchStat;
                                        if (i24 > 0) {
                                            z2 = true;
                                            z3 = true;
                                            if (z2) {
                                            }
                                            if (objCreateInstance == null) {
                                            }
                                        } else if (i24 == -2) {
                                            i5 = i2 + 1;
                                            cls3 = cls6;
                                            cls2 = cls5;
                                            map = map2;
                                            parseContext2 = context;
                                            iArr4 = iArr3;
                                            iArr2 = iArr4;
                                            cls6 = cls3;
                                            i2 = i5;
                                            obj3 = obj4;
                                            context = parseContext2;
                                            config = parserConfig;
                                            i3 = i4 + 1;
                                            cls5 = cls2;
                                        }
                                    }
                                    z2 = false;
                                    z3 = false;
                                    if (z2) {
                                    }
                                    if (objCreateInstance == null) {
                                    }
                                } else if (cls == int[].class) {
                                    objValueOf = jSONLexerBase.scanFieldIntArray(cArr);
                                    int i25 = jSONLexerBase.matchStat;
                                    if (i25 > 0) {
                                        z2 = true;
                                        z3 = true;
                                        if (z2) {
                                        }
                                        if (objCreateInstance == null) {
                                        }
                                    } else {
                                        if (i25 == -2) {
                                            i5 = i2 + 1;
                                            cls3 = cls6;
                                            cls2 = cls5;
                                            map = map2;
                                            parseContext2 = context;
                                            iArr4 = iArr3;
                                            iArr2 = iArr4;
                                            cls6 = cls3;
                                            i2 = i5;
                                            obj3 = obj4;
                                            context = parseContext2;
                                            config = parserConfig;
                                            i3 = i4 + 1;
                                            cls5 = cls2;
                                        }
                                        z2 = false;
                                        z3 = false;
                                        if (z2) {
                                        }
                                        if (objCreateInstance == null) {
                                        }
                                    }
                                } else if (cls == float[].class) {
                                    objValueOf = jSONLexerBase.scanFieldFloatArray(cArr);
                                    int i26 = jSONLexerBase.matchStat;
                                    if (i26 > 0) {
                                        z2 = true;
                                        z3 = true;
                                        if (z2) {
                                        }
                                        if (objCreateInstance == null) {
                                        }
                                    } else {
                                        if (i26 == -2) {
                                            i5 = i2 + 1;
                                            cls3 = cls6;
                                            cls2 = cls5;
                                            map = map2;
                                            parseContext2 = context;
                                            iArr4 = iArr3;
                                            iArr2 = iArr4;
                                            cls6 = cls3;
                                            i2 = i5;
                                            obj3 = obj4;
                                            context = parseContext2;
                                            config = parserConfig;
                                            i3 = i4 + 1;
                                            cls5 = cls2;
                                        }
                                        z2 = false;
                                        z3 = false;
                                        if (z2) {
                                        }
                                        if (objCreateInstance == null) {
                                        }
                                    }
                                } else if (cls == float[][].class) {
                                    objValueOf = jSONLexerBase.scanFieldFloatArray2(cArr);
                                    int i27 = jSONLexerBase.matchStat;
                                    if (i27 > 0) {
                                        z2 = true;
                                        z3 = true;
                                        if (z2) {
                                        }
                                        if (objCreateInstance == null) {
                                        }
                                    } else {
                                        if (i27 == -2) {
                                            i5 = i2 + 1;
                                            cls3 = cls6;
                                            cls2 = cls5;
                                            map = map2;
                                            parseContext2 = context;
                                            iArr4 = iArr3;
                                            iArr2 = iArr4;
                                            cls6 = cls3;
                                            i2 = i5;
                                            obj3 = obj4;
                                            context = parseContext2;
                                            config = parserConfig;
                                            i3 = i4 + 1;
                                            cls5 = cls2;
                                        }
                                        z2 = false;
                                        z3 = false;
                                        if (z2) {
                                        }
                                        if (objCreateInstance == null) {
                                        }
                                    }
                                } else if (!jSONLexerBase.matchField(cArr)) {
                                    i6 = i2;
                                    cls4 = cls6;
                                    cls2 = cls5;
                                    obj6 = obj4;
                                    parserConfig2 = parserConfig;
                                    c = '\r';
                                    obj4 = obj6;
                                    parserConfig = parserConfig2;
                                    i5 = i6;
                                    map = map2;
                                    cls3 = cls4;
                                    parseContext2 = context;
                                    iArr4 = iArr3;
                                    iArr2 = iArr4;
                                    cls6 = cls3;
                                    i2 = i5;
                                    obj3 = obj4;
                                    context = parseContext2;
                                    config = parserConfig;
                                    i3 = i4 + 1;
                                    cls5 = cls2;
                                }
                                if (parseContext3 != null) {
                                    parseContext3.object = objInvoke;
                                }
                                defaultJSONParser.setContext(parseContext4);
                                throw th;
                            }
                            obj4 = obj3;
                            parserConfig = config;
                            objValueOf = null;
                            z2 = true;
                            z3 = false;
                            if (z2) {
                            }
                            if (objCreateInstance == null) {
                            }
                            if (parseContext3 != null) {
                            }
                            defaultJSONParser.setContext(parseContext4);
                            throw th;
                        }
                        obj4 = obj3;
                        map2 = map;
                        parserConfig = config;
                        objValueOf = null;
                        z2 = false;
                        z3 = false;
                        if (z2) {
                        }
                        if (objCreateInstance == null) {
                        }
                        if (parseContext3 != null) {
                        }
                        defaultJSONParser.setContext(parseContext4);
                        throw th;
                    }
                } else {
                    fieldInfo3 = fieldInfo2;
                }
                fieldInfo = fieldInfo3;
            }
            z = false;
            if (fieldDeserializer == null) {
            }
            objValueOf = null;
            z2 = false;
            z3 = false;
            if (z2) {
            }
            if (objCreateInstance == null) {
            }
            if (parseContext3 != null) {
            }
            defaultJSONParser.setContext(parseContext4);
            throw th;
        }
        context = parseContext2;
        HashMap map5 = map4;
        if (obj5 == null) {
            try {
                if (map5 == null) {
                    T t6 = (T) createInstance(defaultJSONParser, type);
                    if (context == null) {
                        context = defaultJSONParser.setContext(parseContext4, t6, obj);
                    }
                    if (context != null) {
                        context.object = t6;
                    }
                    defaultJSONParser.setContext(parseContext4);
                    return t6;
                }
                JavaBeanInfo javaBeanInfo2 = this.beanInfo;
                String[] strArr = javaBeanInfo2.creatorConstructorParameters;
                if (strArr != null) {
                    objArr = new Object[strArr.length];
                    int i28 = b;
                    while (i28 < strArr.length) {
                        Object objRemove = map5.remove(strArr[i28]);
                        if (objRemove == null) {
                            JavaBeanInfo javaBeanInfo3 = this.beanInfo;
                            Type type2 = javaBeanInfo3.creatorConstructorParameterTypes[i28];
                            FieldInfo fieldInfo4 = javaBeanInfo3.fields[i28];
                            if (type2 == Byte.TYPE) {
                                objRemove = Byte.valueOf(b);
                            } else if (type2 == Short.TYPE) {
                                objRemove = Short.valueOf(b);
                            } else if (type2 == Integer.TYPE) {
                                objRemove = Integer.valueOf(b);
                            } else if (type2 == Long.TYPE) {
                                objRemove = 0L;
                            } else if (type2 == Float.TYPE) {
                                objRemove = Float.valueOf(0.0f);
                            } else if (type2 == Double.TYPE) {
                                objRemove = Double.valueOf(0.0d);
                            } else if (type2 == Boolean.TYPE) {
                                objRemove = Boolean.FALSE;
                            } else if (type2 == cls3 && (fieldInfo4.parserFeatures & Feature.InitStringFieldAsEmpty.mask) != 0) {
                                objRemove = "";
                            }
                        } else {
                            Type[] typeArr = this.beanInfo.creatorConstructorParameterTypes;
                            if (typeArr != null && i28 < typeArr.length) {
                                Type type3 = typeArr[i28];
                                if (type3 instanceof Class) {
                                    Class cls9 = (Class) type3;
                                    if (!cls9.isInstance(objRemove) && (objRemove instanceof List)) {
                                        List list = (List) objRemove;
                                        if (list.size() == 1) {
                                            b2 = b;
                                            if (cls9.isInstance(list.get(b2))) {
                                                objRemove = list.get(b2);
                                            }
                                        }
                                    }
                                }
                            }
                            objArr[i28] = objRemove;
                            i28++;
                            b = b2;
                        }
                        b2 = b;
                        objArr[i28] = objRemove;
                        i28++;
                        b = b2;
                    }
                } else {
                    FieldInfo[] fieldInfoArr3 = javaBeanInfo2.fields;
                    int length = fieldInfoArr3.length;
                    Object[] objArr2 = new Object[length];
                    for (int i29 = b; i29 < length; i29++) {
                        FieldInfo fieldInfo5 = fieldInfoArr3[i29];
                        Object objValueOf2 = map5.get(fieldInfo5.name);
                        if (objValueOf2 == null) {
                            Type type4 = fieldInfo5.fieldType;
                            if (type4 == Byte.TYPE) {
                                objValueOf2 = (byte) 0;
                            } else if (type4 == Short.TYPE) {
                                objValueOf2 = (short) 0;
                            } else if (type4 == Integer.TYPE) {
                                objValueOf2 = 0;
                            } else if (type4 == Long.TYPE) {
                                objValueOf2 = 0L;
                            } else if (type4 == Float.TYPE) {
                                objValueOf2 = Float.valueOf(0.0f);
                            } else if (type4 == Double.TYPE) {
                                objValueOf2 = Double.valueOf(0.0d);
                            } else if (type4 == Boolean.TYPE) {
                                objValueOf2 = Boolean.FALSE;
                            } else if (type4 == cls3 && (fieldInfo5.parserFeatures & Feature.InitStringFieldAsEmpty.mask) != 0) {
                                objValueOf2 = "";
                            }
                        }
                        objArr2[i29] = objValueOf2;
                    }
                    objArr = objArr2;
                }
                JavaBeanInfo javaBeanInfo4 = this.beanInfo;
                if (javaBeanInfo4.creatorConstructor == null) {
                    Method method = javaBeanInfo4.factoryMethod;
                    if (method != null) {
                        try {
                            objInvoke = method.invoke(null, objArr);
                        } catch (Exception e2) {
                            throw new JSONException("create factory method error, " + this.beanInfo.factoryMethod.toString(), e2);
                        }
                    } else {
                        objInvoke = obj5;
                    }
                } else if (javaBeanInfo4.f79100kotlin) {
                    int i30 = 0;
                    while (true) {
                        if (i30 >= objArr.length) {
                            break;
                        }
                        if (objArr[i30] == null && (fieldInfoArr = (r2 = this.beanInfo).fields) != null && i30 < fieldInfoArr.length) {
                            break;
                        }
                        i30++;
                    }
                    objInvoke = this.beanInfo.creatorConstructor.newInstance(objArr);
                    if (strArr != null) {
                        for (Map.Entry<String, Object> entry : map5.entrySet()) {
                            FieldDeserializer fieldDeserializer2 = getFieldDeserializer(entry.getKey());
                            if (fieldDeserializer2 != null) {
                                fieldDeserializer2.setValue(objInvoke, entry.getValue());
                            }
                        }
                    }
                } else {
                    objInvoke = this.beanInfo.creatorConstructor.newInstance(objArr);
                    if (strArr != null) {
                    }
                }
                if (context != null) {
                    context.object = objInvoke;
                }
            } catch (Throwable th14) {
                th = th14;
                parseContext3 = context;
                objInvoke = obj5;
                if (parseContext3 != null) {
                }
                defaultJSONParser.setContext(parseContext4);
                throw th;
            }
        } else {
            objInvoke = (T) obj5;
        }
        Method method2 = this.beanInfo.buildMethod;
        if (method2 == null) {
            if (context != null) {
                context.object = objInvoke;
            }
            defaultJSONParser.setContext(parseContext4);
            return (T) objInvoke;
        }
        try {
            T t7 = (T) method2.invoke(objInvoke, new Object[0]);
            if (context != null) {
                context.object = objInvoke;
            }
            defaultJSONParser.setContext(parseContext4);
            return t7;
        } catch (Exception e3) {
            throw new JSONException("build object error", e3);
        }
    }

    public Enum scanEnum(JSONLexerBase jSONLexerBase, char[] cArr, ObjectDeserializer objectDeserializer) {
        EnumDeserializer enumDeserializer = objectDeserializer instanceof EnumDeserializer ? (EnumDeserializer) objectDeserializer : null;
        if (enumDeserializer == null) {
            jSONLexerBase.matchStat = -1;
            return null;
        }
        long jScanEnumSymbol = jSONLexerBase.scanEnumSymbol(cArr);
        if (jSONLexerBase.matchStat <= 0) {
            return null;
        }
        Enum enumByHashCode = enumDeserializer.getEnumByHashCode(jScanEnumSymbol);
        if (enumByHashCode == null) {
            if (jScanEnumSymbol == -3750763034362895579L) {
                return null;
            }
            if (jSONLexerBase.isEnabled(Feature.ErrorOnEnumNotMatch)) {
                throw new JSONException("not match enum value, " + enumDeserializer.enumClass);
            }
        }
        return enumByHashCode;
    }

    public boolean parseField(DefaultJSONParser defaultJSONParser, String str, Object obj, Type type, Map<String, Object> map) {
        return parseField(defaultJSONParser, str, obj, type, map, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0114  */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean parseField(DefaultJSONParser defaultJSONParser, String str, Object obj, Type type, Map<String, Object> map, int[] iArr) {
        FieldDeserializer fieldDeserializer;
        FieldDeserializer fieldDeserializer2;
        boolean z;
        JSONLexer jSONLexer;
        FieldDeserializer defaultFieldDeserializer;
        ?? r19;
        FieldDeserializer fieldDeserializer3;
        Field[] fieldArr;
        JSONLexer jSONLexer2 = defaultJSONParser.lexer;
        int i = Feature.DisableFieldSmartMatch.mask;
        if (jSONLexer2.isEnabled(i) || (i & this.beanInfo.parserFeatures) != 0) {
            fieldDeserializer = getFieldDeserializer(str);
        } else {
            fieldDeserializer = smartMatch(str, iArr);
        }
        int i2 = Feature.SupportNonPublicField.mask;
        if (fieldDeserializer != null || (!jSONLexer2.isEnabled(i2) && (i2 & this.beanInfo.parserFeatures) == 0)) {
            fieldDeserializer2 = fieldDeserializer;
            z = true;
            jSONLexer = jSONLexer2;
        } else {
            if (this.extraFieldDeserializers == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(1, 0.75f, 1);
                for (Class<?> superclass = this.clazz; superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                    Field[] declaredFields = superclass.getDeclaredFields();
                    int length = declaredFields.length;
                    int i3 = 0;
                    while (i3 < length) {
                        Field field = declaredFields[i3];
                        String name = field.getName();
                        if (getFieldDeserializer(name) != null) {
                            fieldDeserializer3 = fieldDeserializer;
                            fieldArr = declaredFields;
                        } else {
                            int modifiers = field.getModifiers();
                            if ((modifiers & 16) == 0 && (modifiers & 8) == 0) {
                                fieldDeserializer3 = fieldDeserializer;
                                JSONField jSONField = (JSONField) TypeUtils.getAnnotation(field, JSONField.class);
                                if (jSONField != null) {
                                    String strName = jSONField.name();
                                    fieldArr = declaredFields;
                                    if (!"".equals(strName)) {
                                        name = strName;
                                    }
                                } else {
                                    fieldArr = declaredFields;
                                }
                                concurrentHashMap.put(name, field);
                            }
                        }
                        i3++;
                        fieldDeserializer = fieldDeserializer3;
                        declaredFields = fieldArr;
                    }
                }
                fieldDeserializer2 = fieldDeserializer;
                this.extraFieldDeserializers = concurrentHashMap;
            } else {
                fieldDeserializer2 = fieldDeserializer;
            }
            Object obj2 = this.extraFieldDeserializers.get(str);
            if (obj2 != null) {
                if (obj2 instanceof FieldDeserializer) {
                    defaultFieldDeserializer = (FieldDeserializer) obj2;
                    jSONLexer = jSONLexer2;
                    r19 = 1;
                } else {
                    Field field2 = (Field) obj2;
                    field2.setAccessible(true);
                    r19 = 1;
                    jSONLexer = jSONLexer2;
                    defaultFieldDeserializer = new DefaultFieldDeserializer(defaultJSONParser.getConfig(), this.clazz, new FieldInfo(str, field2.getDeclaringClass(), field2.getType(), field2.getGenericType(), field2, 0, 0, 0));
                    this.extraFieldDeserializers.put(str, defaultFieldDeserializer);
                }
                if (defaultFieldDeserializer != null) {
                    if (!jSONLexer.isEnabled(Feature.IgnoreNotMatch)) {
                        throw new JSONException("setter not found, class " + this.clazz.getName() + ", property " + str);
                    }
                    int i4 = -1;
                    int i5 = 0;
                    while (true) {
                        FieldDeserializer[] fieldDeserializerArr = this.sortedFieldDeserializers;
                        if (i5 >= fieldDeserializerArr.length) {
                            break;
                        }
                        FieldDeserializer fieldDeserializer4 = fieldDeserializerArr[i5];
                        FieldInfo fieldInfo = fieldDeserializer4.fieldInfo;
                        if (fieldInfo.unwrapped && (fieldDeserializer4 instanceof DefaultFieldDeserializer)) {
                            if (fieldInfo.field != null) {
                                DefaultFieldDeserializer defaultFieldDeserializer2 = (DefaultFieldDeserializer) fieldDeserializer4;
                                ObjectDeserializer fieldValueDeserilizer = defaultFieldDeserializer2.getFieldValueDeserilizer(defaultJSONParser.getConfig());
                                if (fieldValueDeserilizer instanceof JavaBeanDeserializer) {
                                    FieldDeserializer fieldDeserializer5 = ((JavaBeanDeserializer) fieldValueDeserilizer).getFieldDeserializer(str);
                                    if (fieldDeserializer5 != null) {
                                        try {
                                            Object objCreateInstance = fieldInfo.field.get(obj);
                                            if (objCreateInstance == null) {
                                                objCreateInstance = ((JavaBeanDeserializer) fieldValueDeserilizer).createInstance(defaultJSONParser, fieldInfo.fieldType);
                                                fieldDeserializer4.setValue(obj, objCreateInstance);
                                            }
                                            jSONLexer.nextTokenWithColon(defaultFieldDeserializer2.getFastMatchToken());
                                            fieldDeserializer5.parseField(defaultJSONParser, objCreateInstance, type, map);
                                            i4 = i5;
                                        } catch (Exception e) {
                                            throw new JSONException("parse unwrapped field error.", e);
                                        }
                                    } else {
                                        continue;
                                    }
                                } else if (fieldValueDeserilizer instanceof MapDeserializer) {
                                    MapDeserializer mapDeserializer = (MapDeserializer) fieldValueDeserilizer;
                                    try {
                                        Map<Object, Object> mapCreateMap = (Map) fieldInfo.field.get(obj);
                                        if (mapCreateMap == null) {
                                            mapCreateMap = mapDeserializer.createMap(fieldInfo.fieldType);
                                            fieldDeserializer4.setValue(obj, mapCreateMap);
                                        }
                                        jSONLexer.nextTokenWithColon();
                                        mapCreateMap.put(str, defaultJSONParser.parse(str));
                                        i4 = i5;
                                    } catch (Exception e2) {
                                        throw new JSONException("parse unwrapped field error.", e2);
                                    }
                                } else {
                                    continue;
                                }
                            } else if (fieldInfo.method.getParameterTypes().length == 2) {
                                jSONLexer.nextTokenWithColon();
                                try {
                                    fieldInfo.method.invoke(obj, str, defaultJSONParser.parse(str));
                                    i4 = i5;
                                } catch (Exception e3) {
                                    throw new JSONException("parse unwrapped field error.", e3);
                                }
                            } else {
                                continue;
                            }
                        }
                        i5++;
                    }
                    if (i4 == -1) {
                        defaultJSONParser.parseExtra(obj, str);
                        return false;
                    }
                    if (iArr != null) {
                        int i6 = i4 / 32;
                        iArr[i6] = iArr[i6] | (r19 << (i4 % 32));
                    }
                    return r19;
                }
                JSONLexer jSONLexer3 = jSONLexer;
                int i7 = 0;
                while (true) {
                    FieldDeserializer[] fieldDeserializerArr2 = this.sortedFieldDeserializers;
                    if (i7 >= fieldDeserializerArr2.length) {
                        i7 = -1;
                        break;
                    }
                    if (fieldDeserializerArr2[i7] == defaultFieldDeserializer) {
                        break;
                    }
                    i7++;
                }
                if (i7 != -1 && iArr != null && str.startsWith("_") && isSetFlag(i7, iArr)) {
                    defaultJSONParser.parseExtra(obj, str);
                    return false;
                }
                jSONLexer3.nextTokenWithColon(defaultFieldDeserializer.getFastMatchToken());
                defaultFieldDeserializer.parseField(defaultJSONParser, obj, type, map);
                if (iArr != null) {
                    int i8 = i7 / 32;
                    iArr[i8] = iArr[i8] | (r19 << (i7 % 32));
                }
                return r19;
            }
            jSONLexer = jSONLexer2;
            z = true;
        }
        defaultFieldDeserializer = fieldDeserializer2;
        r19 = z;
        if (defaultFieldDeserializer != null) {
        }
    }

    public FieldDeserializer smartMatch(String str) {
        return smartMatch(str, null);
    }

    public FieldDeserializer smartMatch(String str, int[] iArr) {
        boolean zStartsWith;
        if (str == null) {
            return null;
        }
        FieldDeserializer fieldDeserializer = getFieldDeserializer(str, iArr);
        if (fieldDeserializer == null) {
            long jFnv1a_64_lower = TypeUtils.fnv1a_64_lower(str);
            int i = 0;
            if (this.smartMatchHashArray == null) {
                long[] jArr = new long[this.sortedFieldDeserializers.length];
                int i2 = 0;
                while (true) {
                    FieldDeserializer[] fieldDeserializerArr = this.sortedFieldDeserializers;
                    if (i2 >= fieldDeserializerArr.length) {
                        break;
                    }
                    jArr[i2] = TypeUtils.fnv1a_64_lower(fieldDeserializerArr[i2].fieldInfo.name);
                    i2++;
                }
                Arrays.sort(jArr);
                this.smartMatchHashArray = jArr;
            }
            int iBinarySearch = Arrays.binarySearch(this.smartMatchHashArray, jFnv1a_64_lower);
            if (iBinarySearch < 0) {
                zStartsWith = str.startsWith("is");
                if (zStartsWith) {
                    iBinarySearch = Arrays.binarySearch(this.smartMatchHashArray, TypeUtils.fnv1a_64_lower(str.substring(2)));
                }
            } else {
                zStartsWith = false;
            }
            if (iBinarySearch >= 0) {
                if (this.smartMatchHashArrayMapping == null) {
                    short[] sArr = new short[this.smartMatchHashArray.length];
                    Arrays.fill(sArr, (short) -1);
                    while (true) {
                        FieldDeserializer[] fieldDeserializerArr2 = this.sortedFieldDeserializers;
                        if (i >= fieldDeserializerArr2.length) {
                            break;
                        }
                        int iBinarySearch2 = Arrays.binarySearch(this.smartMatchHashArray, TypeUtils.fnv1a_64_lower(fieldDeserializerArr2[i].fieldInfo.name));
                        if (iBinarySearch2 >= 0) {
                            sArr[iBinarySearch2] = (short) i;
                        }
                        i++;
                    }
                    this.smartMatchHashArrayMapping = sArr;
                }
                short s = this.smartMatchHashArrayMapping[iBinarySearch];
                if (s != -1 && !isSetFlag(s, iArr)) {
                    fieldDeserializer = this.sortedFieldDeserializers[s];
                }
            }
            if (fieldDeserializer != null) {
                FieldInfo fieldInfo = fieldDeserializer.fieldInfo;
                if ((fieldInfo.parserFeatures & Feature.DisableFieldSmartMatch.mask) != 0) {
                    return null;
                }
                Class<?> cls = fieldInfo.fieldClass;
                if (zStartsWith && cls != Boolean.TYPE && cls != Boolean.class) {
                    return null;
                }
            }
        }
        return fieldDeserializer;
    }

    private Object createFactoryInstance(ParserConfig parserConfig, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        return this.beanInfo.factoryMethod.invoke(null, obj);
    }

    public Object createInstance(Map<String, Object> map, ParserConfig parserConfig) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objNewInstance;
        JavaBeanInfo javaBeanInfo;
        FieldInfo[] fieldInfoArr;
        Constructor<?> constructor;
        FieldInfo[] fieldInfoArr2;
        Integer num;
        Object objCast;
        float f;
        double d;
        JavaBeanInfo javaBeanInfo2 = this.beanInfo;
        if (javaBeanInfo2.creatorConstructor == null && javaBeanInfo2.factoryMethod == null) {
            Object objCreateInstance = createInstance((DefaultJSONParser) null, this.clazz);
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                FieldDeserializer fieldDeserializerSmartMatch = smartMatch(key);
                if (fieldDeserializerSmartMatch != null) {
                    FieldInfo fieldInfo = fieldDeserializerSmartMatch.fieldInfo;
                    Field field = fieldInfo.field;
                    Type type = fieldInfo.fieldType;
                    if (fieldInfo.declaringClass != null && fieldInfo.getAnnotation() != null && fieldInfo.getAnnotation().deserializeUsing() != Void.class && fieldInfo.fieldClass.isInstance(value)) {
                        fieldDeserializerSmartMatch.parseField(new DefaultJSONParser(JSON.toJSONString(value)), objCreateInstance, type, null);
                    } else {
                        if (field != null) {
                            Class<?> type2 = field.getType();
                            if (type2 == Boolean.TYPE) {
                                if (value == Boolean.FALSE) {
                                    field.setBoolean(objCreateInstance, false);
                                } else if (value == Boolean.TRUE) {
                                    field.setBoolean(objCreateInstance, true);
                                }
                            } else if (type2 == Integer.TYPE) {
                                if (value instanceof Number) {
                                    field.setInt(objCreateInstance, ((Number) value).intValue());
                                }
                            } else if (type2 == Long.TYPE) {
                                if (value instanceof Number) {
                                    field.setLong(objCreateInstance, ((Number) value).longValue());
                                }
                            } else if (type2 == Float.TYPE) {
                                if (value instanceof Number) {
                                    field.setFloat(objCreateInstance, ((Number) value).floatValue());
                                } else if (value instanceof String) {
                                    String str = (String) value;
                                    if (str.length() <= 10) {
                                        f = TypeUtils.parseFloat(str);
                                    } else {
                                        f = Float.parseFloat(str);
                                    }
                                    field.setFloat(objCreateInstance, f);
                                }
                            } else if (type2 == Double.TYPE) {
                                if (value instanceof Number) {
                                    field.setDouble(objCreateInstance, ((Number) value).doubleValue());
                                } else if (value instanceof String) {
                                    String str2 = (String) value;
                                    if (str2.length() <= 10) {
                                        d = TypeUtils.parseDouble(str2);
                                    } else {
                                        d = Double.parseDouble(str2);
                                    }
                                    field.setDouble(objCreateInstance, d);
                                }
                            } else if (value != null && type == value.getClass()) {
                                field.set(objCreateInstance, value);
                            }
                        }
                        String str3 = fieldInfo.format;
                        if (str3 != null && type == Date.class) {
                            objCast = TypeUtils.castToDate(value, str3);
                        } else if (str3 != null && (type instanceof Class) && ((Class) type).getName().equals("java.time.LocalDateTime")) {
                            objCast = TypeUtils.castToLocalDateTime(value, str3);
                        } else if (type instanceof ParameterizedType) {
                            objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                        } else {
                            objCast = TypeUtils.cast(value, type, parserConfig);
                        }
                        fieldDeserializerSmartMatch.setValue(objCreateInstance, objCast);
                    }
                }
            }
            Method method = this.beanInfo.buildMethod;
            if (method == null) {
                return objCreateInstance;
            }
            try {
                return method.invoke(objCreateInstance, new Object[0]);
            } catch (Exception e) {
                throw new JSONException("build object error", e);
            }
        }
        FieldInfo[] fieldInfoArr3 = javaBeanInfo2.fields;
        int length = fieldInfoArr3.length;
        Object[] objArr = new Object[length];
        HashMap map2 = null;
        for (int i = 0; i < length; i++) {
            FieldInfo fieldInfo2 = fieldInfoArr3[i];
            Object objValueOf = map.get(fieldInfo2.name);
            if (objValueOf == null) {
                Class<?> cls = fieldInfo2.fieldClass;
                if (cls == Integer.TYPE) {
                    objValueOf = 0;
                } else if (cls == Long.TYPE) {
                    objValueOf = 0L;
                } else if (cls == Short.TYPE) {
                    objValueOf = (short) 0;
                } else if (cls == Byte.TYPE) {
                    objValueOf = (byte) 0;
                } else if (cls == Float.TYPE) {
                    objValueOf = Float.valueOf(0.0f);
                } else if (cls == Double.TYPE) {
                    objValueOf = Double.valueOf(0.0d);
                } else if (cls == Character.TYPE) {
                    objValueOf = '0';
                } else if (cls == Boolean.TYPE) {
                    objValueOf = Boolean.FALSE;
                }
                if (map2 == null) {
                    map2 = new HashMap();
                }
                map2.put(fieldInfo2.name, Integer.valueOf(i));
            }
            objArr[i] = objValueOf;
        }
        if (map2 != null) {
            for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                String key2 = entry2.getKey();
                Object value2 = entry2.getValue();
                FieldDeserializer fieldDeserializerSmartMatch2 = smartMatch(key2);
                if (fieldDeserializerSmartMatch2 != null && (num = (Integer) map2.get(fieldDeserializerSmartMatch2.fieldInfo.name)) != null) {
                    objArr[num.intValue()] = value2;
                }
            }
        }
        JavaBeanInfo javaBeanInfo3 = this.beanInfo;
        if (javaBeanInfo3.creatorConstructor != null) {
            if (!javaBeanInfo3.f79100kotlin) {
                try {
                    objNewInstance = this.beanInfo.creatorConstructor.newInstance(objArr);
                    break;
                } catch (Exception e2) {
                    throw new JSONException("create instance error, " + this.beanInfo.creatorConstructor.toGenericString(), e2);
                }
            }
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    if (objArr[i2] != null || (fieldInfoArr = (javaBeanInfo = this.beanInfo).fields) == null || i2 >= fieldInfoArr.length) {
                        i2++;
                    } else if (fieldInfoArr[i2].fieldClass == String.class && (constructor = javaBeanInfo.kotlinDefaultConstructor) != null) {
                        try {
                            objNewInstance = constructor.newInstance(new Object[0]);
                            for (int i3 = 0; i3 < length; i3++) {
                                Object obj = objArr[i3];
                                if (obj != null && (fieldInfoArr2 = this.beanInfo.fields) != null && i3 < fieldInfoArr2.length) {
                                    fieldInfoArr2[i3].set(objNewInstance, obj);
                                }
                            }
                        } catch (Exception e3) {
                            throw new JSONException("create instance error, " + this.beanInfo.creatorConstructor.toGenericString(), e3);
                        }
                    }
                }
            }
            return objNewInstance;
        }
        Method method2 = javaBeanInfo3.factoryMethod;
        if (method2 == null) {
            return null;
        }
        try {
            return method2.invoke(null, objArr);
        } catch (Exception e4) {
            throw new JSONException("create factory method error, " + this.beanInfo.factoryMethod.toString(), e4);
        }
    }

    public Type getFieldType(int i) {
        return this.sortedFieldDeserializers[i].fieldInfo.fieldType;
    }

    public Object parseRest(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2, int i) {
        return parseRest(defaultJSONParser, type, obj, obj2, i, new int[0]);
    }

    public Object parseRest(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2, int i, int[] iArr) {
        return deserialze(defaultJSONParser, type, obj, obj2, i, iArr);
    }

    public static JavaBeanDeserializer getSeeAlso(ParserConfig parserConfig, JavaBeanInfo javaBeanInfo, String str) {
        JSONType jSONType = javaBeanInfo.jsonType;
        if (jSONType == null) {
            return null;
        }
        for (Class<?> cls : jSONType.seeAlso()) {
            ObjectDeserializer deserializer = parserConfig.getDeserializer(cls);
            if (deserializer instanceof JavaBeanDeserializer) {
                JavaBeanDeserializer javaBeanDeserializer = (JavaBeanDeserializer) deserializer;
                JavaBeanInfo javaBeanInfo2 = javaBeanDeserializer.beanInfo;
                if (javaBeanInfo2.typeName.equals(str)) {
                    return javaBeanDeserializer;
                }
                JavaBeanDeserializer seeAlso = getSeeAlso(parserConfig, javaBeanInfo2, str);
                if (seeAlso != null) {
                    return seeAlso;
                }
            }
        }
        return null;
    }

    public static void parseArray(Collection collection, ObjectDeserializer objectDeserializer, DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        JSONLexerBase jSONLexerBase = (JSONLexerBase) defaultJSONParser.lexer;
        int i = jSONLexerBase.token();
        if (i == 8) {
            jSONLexerBase.nextToken(16);
            jSONLexerBase.token();
            return;
        }
        if (i != 14) {
            defaultJSONParser.throwException(i);
        }
        if (jSONLexerBase.getCurrent() == '[') {
            jSONLexerBase.next();
            jSONLexerBase.setToken(14);
        } else {
            jSONLexerBase.nextToken(14);
        }
        if (jSONLexerBase.token() == 15) {
            jSONLexerBase.nextToken();
            return;
        }
        int i2 = 0;
        while (true) {
            collection.add(objectDeserializer.deserialze(defaultJSONParser, type, Integer.valueOf(i2)));
            i2++;
            if (jSONLexerBase.token() != 16) {
                break;
            }
            if (jSONLexerBase.getCurrent() == '[') {
                jSONLexerBase.next();
                jSONLexerBase.setToken(14);
            } else {
                jSONLexerBase.nextToken(14);
            }
        }
        int i3 = jSONLexerBase.token();
        if (i3 != 15) {
            defaultJSONParser.throwException(i3);
        }
        if (jSONLexerBase.getCurrent() == ',') {
            jSONLexerBase.next();
            jSONLexerBase.setToken(16);
        } else {
            jSONLexerBase.nextToken(16);
        }
    }
}
