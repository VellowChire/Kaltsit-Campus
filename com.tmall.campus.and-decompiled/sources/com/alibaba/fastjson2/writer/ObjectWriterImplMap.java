package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.filter.NameFilter;
import com.alibaba.fastjson2.filter.PropertyFilter;
import com.alibaba.fastjson2.filter.PropertyPreFilter;
import com.alibaba.fastjson2.filter.ValueFilter;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.JDKUtils;
import com.alibaba.fastjson2.util.TypeUtils;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectWriterImplMap extends ObjectWriterPrimitiveImpl {
    public static ObjectWriterImplMap INSTANCE_1x;
    public final long features;
    public final boolean jsonObject1;
    public final Field jsonObject1InnerMap;
    public long jsonObject1InnerMapOffset;
    public final byte[] jsonbTypeInfo;
    public final Type keyType;
    public volatile ObjectWriter keyWriter;
    public final Class objectClass;
    public final Type objectType;
    public final char[] typeInfoUTF16;
    public final byte[] typeInfoUTF8;
    public final long typeNameHash;
    public final Type valueType;
    public final boolean valueTypeRefDetect;
    public volatile ObjectWriter valueWriter;
    public static final byte[] TYPE_NAME_JSONObject1O = JSONB.toBytes("JO10");
    public static final long TYPE_HASH_JSONObject1O = Fnv.hashCode64("JO10");
    public static final ObjectWriterImplMap INSTANCE = new ObjectWriterImplMap(String.class, Object.class, JSONObject.class, JSONObject.class, 0);

    public ObjectWriterImplMap(Type type, Type type2, Class cls, Type type3, long j) {
        this.jsonObject1InnerMapOffset = -1L;
        this.keyType = type;
        this.valueType = type2;
        this.objectClass = cls;
        this.objectType = type3;
        this.features = j;
        if (type2 == null) {
            this.valueTypeRefDetect = true;
        } else {
            this.valueTypeRefDetect = !ObjectWriterProvider.isNotReferenceDetect(TypeUtils.getClass(type2));
        }
        String typeName = TypeUtils.getTypeName(cls);
        String str = "\"@type\":\"" + cls.getName() + "\"";
        this.typeInfoUTF16 = str.toCharArray();
        this.typeInfoUTF8 = str.getBytes(StandardCharsets.UTF_8);
        boolean zEquals = "JO1".equals(typeName);
        this.jsonObject1 = zEquals;
        this.jsonbTypeInfo = JSONB.toBytes(typeName);
        this.typeNameHash = Fnv.hashCode64(typeName);
        if (zEquals) {
            Field declaredField = BeanUtils.getDeclaredField(cls, AtomString.ATOM_EXT_map);
            this.jsonObject1InnerMap = declaredField;
            if (declaredField != null) {
                declaredField.setAccessible(true);
                this.jsonObject1InnerMapOffset = JDKUtils.UNSAFE.objectFieldOffset(declaredField);
                return;
            }
            return;
        }
        this.jsonObject1InnerMap = null;
    }

    public static ObjectWriterImplMap getINSTANCE1() {
        if (INSTANCE_1x == null) {
            Class classJSONObject1x = JSONFactory.getClassJSONObject1x();
            if (classJSONObject1x == null) {
                INSTANCE_1x = null;
            } else {
                INSTANCE_1x = new ObjectWriterImplMap(String.class, Object.class, classJSONObject1x, classJSONObject1x, 0L);
            }
        }
        return INSTANCE_1x;
    }

    /* JADX INFO: renamed from: of */
    public static ObjectWriterImplMap m1937of(Class cls) {
        if (cls == JSONObject.class) {
            return INSTANCE;
        }
        if (cls == JSONFactory.getClassJSONObject1x()) {
            return getINSTANCE1();
        }
        return new ObjectWriterImplMap(null, null, cls, cls, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX INFO: renamed from: of */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ObjectWriterImplMap m1938of(Type type, Class cls) {
        Type type2;
        Type type3;
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            parameterizedType.getRawType();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            if (actualTypeArguments.length == 2) {
                Type type4 = actualTypeArguments[0];
                type3 = actualTypeArguments[1];
                type2 = type4;
            } else {
                type2 = null;
                type3 = null;
            }
        }
        return new ObjectWriterImplMap(type2, type3, cls, type, 0L);
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriterPrimitiveImpl, com.alibaba.fastjson2.writer.ObjectWriter
    public void writeArrayMappingJSONB(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        jSONWriter.startObject();
        boolean zIsWriteNulls = jSONWriter.isWriteNulls();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                jSONWriter.writeString(str);
                Class<?> cls = value.getClass();
                if (cls == String.class) {
                    jSONWriter.writeString((String) value);
                } else {
                    jSONWriter.getObjectWriter(cls).writeJSONB(jSONWriter, value, str, this.valueType, this.features);
                }
            } else if (zIsWriteNulls) {
                jSONWriter.writeString(str);
                jSONWriter.writeNull();
            }
        }
        jSONWriter.endObject();
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writeJSONB(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        Class<?> cls;
        boolean z;
        ObjectWriterProvider objectWriterProvider;
        boolean z2;
        long j2;
        boolean z3;
        String string;
        Object obj3;
        int i;
        boolean z4;
        boolean z5;
        boolean z6;
        ObjectWriter objectWriter;
        ObjectWriter objectWriter2;
        boolean z7;
        int i2;
        boolean z8;
        String path;
        boolean z9;
        boolean z10;
        String path2;
        Object obj4;
        int i3;
        ObjectWriterProvider objectWriterProvider2;
        Object obj5;
        boolean z11;
        boolean z12;
        if ((type == this.objectType && jSONWriter.isWriteMapTypeInfo(obj, this.objectClass, j)) || jSONWriter.isWriteTypeInfo(obj, type, j)) {
            Field field = this.jsonObject1InnerMap;
            if (field != null) {
                long j3 = this.jsonObject1InnerMapOffset;
                if (j3 != -1) {
                    z12 = JDKUtils.UNSAFE.getObject(obj, j3) instanceof LinkedHashMap;
                } else {
                    try {
                        z12 = field.get(obj) instanceof LinkedHashMap;
                    } catch (IllegalAccessException unused) {
                    }
                }
                if (z12) {
                    jSONWriter.writeTypeName(TYPE_NAME_JSONObject1O, TYPE_HASH_JSONObject1O);
                } else {
                    jSONWriter.writeTypeName(this.jsonbTypeInfo, this.typeNameHash);
                }
            }
        }
        Map map = (Map) obj;
        JSONWriter.Context context = jSONWriter.context;
        jSONWriter.startObject();
        Type type2 = this.valueType;
        if (type != this.objectType && (type instanceof ParameterizedType)) {
            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            if (actualTypeArguments.length == 2) {
                type2 = actualTypeArguments[1];
            }
        }
        Type type3 = type2;
        long features = context.getFeatures();
        long j4 = 0;
        boolean z13 = ((JSONWriter.Feature.WriteNulls.mask | JSONWriter.Feature.NullAsDefaultValue.mask) & features) != 0;
        boolean z14 = (JSONWriter.Feature.FieldBased.mask & features) != 0;
        ObjectWriterProvider objectWriterProvider3 = context.provider;
        boolean z15 = (JSONWriter.Feature.ReferenceDetection.mask & features) != 0;
        Class<?> cls2 = null;
        ObjectWriter objectWriter3 = null;
        int i4 = 0;
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                cls = cls2;
                int i5 = i4;
                ObjectWriterProvider objectWriterProvider4 = objectWriterProvider3;
                boolean z16 = z14;
                boolean z17 = key instanceof String;
                if (z17 || (JSONWriter.Feature.WriteClassName.mask & features) == j4) {
                    z = z17;
                    objectWriterProvider = objectWriterProvider4;
                    z2 = z16;
                    j2 = features;
                    Object obj6 = key;
                    z3 = false;
                    if (z) {
                        string = (String) obj6;
                    } else {
                        string = obj6.toString();
                    }
                    jSONWriter.writeString(string);
                    obj3 = obj6;
                } else if (key == null) {
                    jSONWriter.writeNull();
                    z = z17;
                    objectWriterProvider = objectWriterProvider4;
                    z2 = z16;
                    j2 = features;
                    obj3 = key;
                    z3 = false;
                } else {
                    if (z15) {
                        jSONWriter.config(JSONWriter.Feature.ReferenceDetection, false);
                    }
                    Class<?> cls3 = key.getClass();
                    ObjectWriter objectWriter4 = objectWriterProvider4.getObjectWriter(cls3, cls3, z16);
                    objectWriterProvider = objectWriterProvider4;
                    z2 = z16;
                    z = z17;
                    j2 = features;
                    Object obj7 = key;
                    z3 = false;
                    objectWriter4.writeJSONB(jSONWriter, key, null, null, 0L);
                    obj3 = obj7;
                    if (z15) {
                        jSONWriter.config(JSONWriter.Feature.ReferenceDetection, true);
                        obj3 = obj7;
                    }
                }
                Class<?> cls4 = value.getClass();
                if (cls4 == String.class) {
                    jSONWriter.writeString((String) value);
                } else if (cls4 == Integer.class) {
                    jSONWriter.writeInt32(((Integer) value).intValue());
                } else if (cls4 == Long.class) {
                    jSONWriter.writeInt64(((Long) value).longValue());
                } else {
                    boolean z18 = (cls4 != this.valueType ? !z15 || ObjectWriterProvider.isNotReferenceDetect(cls4) : !(z15 && this.valueTypeRefDetect)) ? z3 : true;
                    if (!z18) {
                        i = i5;
                        z4 = z18;
                        z5 = z3;
                    } else if (value == obj) {
                        jSONWriter.writeReference("..");
                    } else {
                        if (z) {
                            path = jSONWriter.setPath((String) obj3, value);
                        } else if (ObjectWriterProvider.isPrimitiveOrEnum(obj3.getClass())) {
                            path = jSONWriter.setPath(obj3.toString(), value);
                        } else {
                            if (map.size() != 1 && !(map instanceof SortedMap) && !(map instanceof LinkedHashMap)) {
                                jSONWriter.config(JSONWriter.Feature.ReferenceDetection, z3);
                                z9 = z3;
                                path = null;
                                i = i5;
                                z10 = true;
                            } else {
                                i = i5;
                                path = jSONWriter.setPath(i, value);
                                z9 = z18;
                                z10 = z3;
                            }
                            if (path == null) {
                                jSONWriter.writeReference(path);
                                jSONWriter.popPath(value);
                            } else {
                                z4 = z9;
                                z5 = z10;
                            }
                        }
                        z9 = z18;
                        z10 = z3;
                        i = i5;
                        if (path == null) {
                        }
                    }
                    if (cls4 != this.valueType || this.valueWriter == null) {
                        Class<?> cls5 = cls;
                        if (cls5 == cls4) {
                            cls = cls5;
                            objectWriter2 = objectWriter3;
                        } else {
                            if (cls4 == JSONObject.class) {
                                objectWriter = INSTANCE;
                            } else if (cls4 == JSONFactory.getClassJSONObject1x()) {
                                objectWriter = getINSTANCE1();
                            } else if (cls4 == JSONArray.class || cls4 == JSONFactory.getClassJSONArray1x()) {
                                objectWriter = ObjectWriterImplList.INSTANCE;
                            } else {
                                z6 = z2;
                                objectWriter = objectWriterProvider.getObjectWriter(cls4, cls4, z6);
                                if (objectWriter3 == null) {
                                    objectWriter3 = objectWriter;
                                    cls5 = cls4;
                                }
                                if (cls4 == this.valueType) {
                                    this.valueWriter = objectWriter;
                                }
                                cls = cls5;
                                objectWriter2 = objectWriter;
                                Object obj8 = obj3;
                                z7 = z6;
                                i2 = i;
                                objectWriter2.writeJSONB(jSONWriter, value, obj8, type3, this.features);
                                if (z5) {
                                    z8 = true;
                                    jSONWriter.config(JSONWriter.Feature.ReferenceDetection, true);
                                } else {
                                    z8 = true;
                                    if (z4) {
                                        jSONWriter.popPath(value);
                                    }
                                }
                                cls2 = cls;
                                i4 = i2 + 1;
                                z14 = z7;
                                objectWriterProvider3 = objectWriterProvider;
                                features = j2;
                                j4 = 0;
                            }
                            z6 = z2;
                            if (objectWriter3 == null) {
                            }
                            if (cls4 == this.valueType) {
                            }
                            cls = cls5;
                            objectWriter2 = objectWriter;
                            Object obj82 = obj3;
                            z7 = z6;
                            i2 = i;
                            objectWriter2.writeJSONB(jSONWriter, value, obj82, type3, this.features);
                            if (z5) {
                            }
                            cls2 = cls;
                            i4 = i2 + 1;
                            z14 = z7;
                            objectWriterProvider3 = objectWriterProvider;
                            features = j2;
                            j4 = 0;
                        }
                    } else {
                        objectWriter2 = this.valueWriter;
                    }
                    z6 = z2;
                    Object obj822 = obj3;
                    z7 = z6;
                    i2 = i;
                    objectWriter2.writeJSONB(jSONWriter, value, obj822, type3, this.features);
                    if (z5) {
                    }
                    cls2 = cls;
                    i4 = i2 + 1;
                    z14 = z7;
                    objectWriterProvider3 = objectWriterProvider;
                    features = j2;
                    j4 = 0;
                }
                i = i5;
            } else if (z13) {
                if (key instanceof String) {
                    jSONWriter.writeString((String) key);
                    cls = cls2;
                    i3 = i4;
                    objectWriterProvider2 = objectWriterProvider3;
                    z11 = z14;
                } else {
                    Class<?> cls6 = key.getClass();
                    boolean z19 = z15 && !ObjectWriterProvider.isNotReferenceDetect(cls6);
                    if (z19) {
                        jSONWriter.setPath(i4, entry);
                        path2 = jSONWriter.setPath("key", key);
                    } else {
                        path2 = null;
                    }
                    if (path2 != null) {
                        jSONWriter.writeReference(path2);
                        obj4 = key;
                        obj5 = entry;
                        cls = cls2;
                        i3 = i4;
                        objectWriterProvider2 = objectWriterProvider3;
                        z11 = z14;
                    } else {
                        ObjectWriter objectWriter5 = objectWriterProvider3.getObjectWriter(cls6, cls6, z14);
                        obj4 = key;
                        cls = cls2;
                        i3 = i4;
                        objectWriterProvider2 = objectWriterProvider3;
                        obj5 = entry;
                        z11 = z14;
                        objectWriter5.writeJSONB(jSONWriter, obj4, null, null, 0L);
                    }
                    if (z19) {
                        jSONWriter.popPath(obj5);
                        jSONWriter.popPath(obj4);
                    }
                }
                jSONWriter.writeNull();
                i = i3;
                objectWriterProvider = objectWriterProvider2;
                z2 = z11;
                j2 = features;
            } else {
                cls = cls2;
                objectWriterProvider = objectWriterProvider3;
                z2 = z14;
                j2 = features;
                i = i4;
            }
            i2 = i;
            cls2 = cls;
            z7 = z2;
            z8 = true;
            i4 = i2 + 1;
            z14 = z7;
            objectWriterProvider3 = objectWriterProvider;
            features = j2;
            j4 = 0;
        }
        jSONWriter.endObject();
    }

    public boolean writeTypeInfo(JSONWriter jSONWriter) {
        if (jSONWriter.utf8) {
            jSONWriter.writeNameRaw(this.typeInfoUTF8);
            return true;
        }
        jSONWriter.writeNameRaw(this.typeInfoUTF16);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0176 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0182  */
    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void write(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        Object obj3;
        Object obj4;
        String str;
        Class<?> cls;
        long j2;
        ObjectWriter objectWriter;
        boolean zIsPrimitiveOrEnum;
        if (jSONWriter.jsonb) {
            writeJSONB(jSONWriter, obj, obj2, type, j);
            return;
        }
        if (hasFilter(jSONWriter)) {
            writeWithFilter(jSONWriter, obj, obj2, type, j);
            return;
        }
        boolean zIsRefDetect = jSONWriter.isRefDetect();
        jSONWriter.startObject();
        if ((type == this.objectType && jSONWriter.isWriteMapTypeInfo(obj, this.objectClass, j)) || jSONWriter.isWriteTypeInfo(obj, type, j)) {
            writeTypeInfo(jSONWriter);
        }
        Map treeMap = (Map) obj;
        long features = j | jSONWriter.getFeatures();
        long j3 = 0;
        if ((JSONWriter.Feature.MapSortField.mask & features) != 0 && !(treeMap instanceof SortedMap) && treeMap.getClass() != LinkedHashMap.class) {
            treeMap = new TreeMap(treeMap);
        }
        ObjectWriterProvider objectWriterProvider = jSONWriter.context.provider;
        for (Map.Entry entry : treeMap.entrySet()) {
            Object value = entry.getValue();
            Object key = entry.getKey();
            if (value != null) {
                if ((JSONWriter.Feature.NotWriteEmptyArray.mask & features) != j3) {
                    if (!(value instanceof Collection) || !((Collection) value).isEmpty()) {
                        if (!value.getClass().isArray() || Array.getLength(value) != 0) {
                        }
                    }
                }
                if (this.keyWriter != null) {
                    obj3 = value;
                    obj4 = key;
                    this.keyWriter.write(jSONWriter, key, null, null, 0L);
                } else {
                    obj3 = value;
                    obj4 = key;
                    if (obj4 == null) {
                        jSONWriter.writeName("null");
                    } else {
                        if (obj4 instanceof String) {
                            String str2 = (String) obj4;
                            jSONWriter.writeName(str2);
                            str = str2;
                        } else if (((JSONWriter.Feature.WriteNonStringKeyAsString.mask | JSONWriter.Feature.BrowserCompatible.mask) & features) != 0) {
                            String string = obj4.toString();
                            jSONWriter.writeName(string);
                            str = string;
                        } else if (obj4 instanceof Integer) {
                            jSONWriter.writeName(((Integer) obj4).intValue());
                        } else if (obj4 instanceof Long) {
                            jSONWriter.writeName(((Long) obj4).longValue());
                        } else {
                            jSONWriter.writeNameAny(obj4);
                        }
                        jSONWriter.writeColon();
                        cls = obj3.getClass();
                        if (cls != String.class) {
                            jSONWriter.writeString((String) obj3);
                        } else {
                            Object obj5 = obj3;
                            if (cls == Integer.class) {
                                jSONWriter.writeInt32(((Integer) obj5).intValue());
                            } else if (cls == Long.class) {
                                if ((objectWriterProvider.userDefineMask & 4) == 0) {
                                    jSONWriter.writeInt64(((Long) obj5).longValue());
                                } else {
                                    jSONWriter.getObjectWriter(cls).write(jSONWriter, obj5, str, Long.class, features);
                                }
                            } else if (cls == Boolean.class) {
                                jSONWriter.writeBool(((Boolean) obj5).booleanValue());
                            } else {
                                if (cls == BigDecimal.class) {
                                    j2 = 0;
                                    if ((objectWriterProvider.userDefineMask & 8) == 0) {
                                        jSONWriter.writeDecimal((BigDecimal) obj5, features, null);
                                    } else {
                                        jSONWriter.getObjectWriter(cls).write(jSONWriter, obj5, obj4, this.valueType, this.features);
                                    }
                                } else {
                                    j2 = 0;
                                    boolean z = false;
                                    if (cls == this.valueType) {
                                        if (this.valueWriter != null) {
                                            objectWriter = this.valueWriter;
                                        } else {
                                            objectWriter = jSONWriter.getObjectWriter(cls);
                                            this.valueWriter = objectWriter;
                                        }
                                        zIsPrimitiveOrEnum = ObjectWriterProvider.isPrimitiveOrEnum(obj5.getClass());
                                    } else {
                                        if (cls == JSONObject.class) {
                                            objectWriter = INSTANCE;
                                        } else if (cls == JSONFactory.getClassJSONObject1x()) {
                                            objectWriter = getINSTANCE1();
                                        } else if (cls == JSONArray.class || cls == JSONFactory.getClassJSONArray1x()) {
                                            objectWriter = ObjectWriterImplList.INSTANCE;
                                        } else {
                                            objectWriter = jSONWriter.getObjectWriter(cls);
                                            zIsPrimitiveOrEnum = ObjectWriterProvider.isPrimitiveOrEnum(obj5.getClass());
                                        }
                                        zIsPrimitiveOrEnum = false;
                                    }
                                    if (zIsRefDetect && str != null && !zIsPrimitiveOrEnum) {
                                        z = true;
                                    }
                                    boolean z2 = z;
                                    if (!z2) {
                                        objectWriter.write(jSONWriter, obj5, obj4, this.valueType, this.features);
                                        if (z2) {
                                            jSONWriter.popPath(obj5);
                                        }
                                    } else if (obj5 == obj) {
                                        jSONWriter.writeReference("..");
                                    } else {
                                        String path = jSONWriter.setPath(str, obj5);
                                        if (path != null) {
                                            jSONWriter.writeReference(path);
                                            jSONWriter.popPath(obj5);
                                        }
                                    }
                                }
                                j3 = j2;
                            }
                        }
                        j3 = 0;
                    }
                }
                str = null;
                jSONWriter.writeColon();
                cls = obj3.getClass();
                if (cls != String.class) {
                }
                j3 = 0;
            } else if ((JSONWriter.Feature.WriteNulls.mask & features) != j3) {
                if (key == null) {
                    jSONWriter.writeName("null");
                } else if (key instanceof String) {
                    jSONWriter.writeName((String) key);
                } else if (((JSONWriter.Feature.WriteNonStringKeyAsString.mask | JSONWriter.Feature.BrowserCompatible.mask) & features) != j3) {
                    jSONWriter.writeName(key.toString());
                } else if (key instanceof Integer) {
                    jSONWriter.writeName(((Integer) key).intValue());
                } else if (key instanceof Long) {
                    jSONWriter.writeName(((Long) key).longValue());
                } else {
                    jSONWriter.writeNameAny(key);
                }
                jSONWriter.writeColon();
                jSONWriter.writeNull();
            }
        }
        jSONWriter.endObject();
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void writeWithFilter(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        PropertyFilter propertyFilter;
        PropertyFilter propertyFilter2;
        if (obj == null) {
            jSONWriter.writeNull();
            return;
        }
        jSONWriter.startObject();
        Map treeMap = (Map) obj;
        long features = j | jSONWriter.getFeatures();
        if ((JSONWriter.Feature.MapSortField.mask & features) != 0 && !(treeMap instanceof SortedMap) && treeMap.getClass() != LinkedHashMap.class) {
            treeMap = new TreeMap(treeMap);
        }
        JSONWriter.Context context = jSONWriter.context;
        context.getBeforeFilter();
        PropertyPreFilter propertyPreFilter = context.getPropertyPreFilter();
        NameFilter nameFilter = context.getNameFilter();
        ValueFilter valueFilter = context.getValueFilter();
        PropertyFilter propertyFilter3 = context.getPropertyFilter();
        context.getAfterFilter();
        boolean zIsEnabled = context.isEnabled(JSONWriter.Feature.WriteNulls.mask);
        for (Map.Entry entry : treeMap.entrySet()) {
            Object value = entry.getValue();
            if (value != null || zIsEnabled) {
                Object key = entry.getKey();
                String string = key == null ? null : key.toString();
                if (propertyPreFilter == null || propertyPreFilter.process(jSONWriter, obj, string)) {
                    if (nameFilter != null) {
                        string = nameFilter.process(obj, string, value);
                    }
                    if (propertyFilter3 == null || propertyFilter3.apply(obj, string, value)) {
                        if (valueFilter != null) {
                            value = valueFilter.apply(obj, string, value);
                        }
                        Object obj3 = value;
                        if (obj3 == null) {
                            propertyFilter = propertyFilter3;
                            if ((jSONWriter.getFeatures(features) & JSONWriter.Feature.WriteNulls.mask) == 0) {
                                propertyFilter3 = propertyFilter;
                            }
                        } else {
                            propertyFilter = propertyFilter3;
                        }
                        jSONWriter.writeName(string);
                        jSONWriter.writeColon();
                        if (obj3 == null) {
                            jSONWriter.writeNull();
                            propertyFilter2 = propertyFilter;
                        } else {
                            propertyFilter2 = propertyFilter;
                            jSONWriter.getObjectWriter(obj3.getClass()).write(jSONWriter, obj3, obj2, type, this.features);
                        }
                        propertyFilter3 = propertyFilter2;
                    }
                }
            }
        }
        jSONWriter.endObject();
    }
}
