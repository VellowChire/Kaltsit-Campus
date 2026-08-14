package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectWriterImplList extends ObjectWriterPrimitiveImpl {
    public static final Class CLASS_SUBLIST;
    public static final ObjectWriterImplList INSTANCE = new ObjectWriterImplList(null, null, null, null, 0);
    public static final ObjectWriterImplList INSTANCE_JSON_ARRAY = new ObjectWriterImplList(JSONArray.class, null, null, null, 0);
    public static final ObjectWriterImplList INSTANCE_JSON_ARRAY_1x;
    public static final String TYPE_NAME_ARRAY_LIST;
    public static final long TYPE_NAME_HASH_ARRAY_LIST;
    public static final byte[] TYPE_NAME_JSONB_ARRAY_LIST;
    public final Class defineClass;
    public final Type defineType;
    public final long features;
    public final Class itemClass;
    public final boolean itemClassRefDetect;
    public volatile ObjectWriter itemClassWriter;
    public final Type itemType;

    static {
        Class classJSONArray1x = JSONFactory.getClassJSONArray1x();
        if (classJSONArray1x == null) {
            INSTANCE_JSON_ARRAY_1x = null;
        } else {
            INSTANCE_JSON_ARRAY_1x = new ObjectWriterImplList(classJSONArray1x, null, null, null, 0L);
        }
        CLASS_SUBLIST = new ArrayList().subList(0, 0).getClass();
        String typeName = TypeUtils.getTypeName(ArrayList.class);
        TYPE_NAME_ARRAY_LIST = typeName;
        TYPE_NAME_JSONB_ARRAY_LIST = JSONB.toBytes(typeName);
        TYPE_NAME_HASH_ARRAY_LIST = Fnv.hashCode64(typeName);
    }

    public ObjectWriterImplList(Class cls, Type type, Class cls2, Type type2, long j) {
        this.defineClass = cls;
        this.defineType = type;
        this.itemClass = cls2;
        this.itemType = type2;
        this.features = j;
        this.itemClassRefDetect = (cls2 == null || ObjectWriterProvider.isNotReferenceDetect(cls2)) ? false : true;
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriterPrimitiveImpl, com.alibaba.fastjson2.writer.ObjectWriter
    public void writeArrayMappingJSONB(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            jSONWriter.writeArrayNull();
            return;
        }
        List list = (List) obj;
        jSONWriter.startArray(list.size());
        Class<?> cls = null;
        ObjectWriter objectWriter = null;
        for (int i = 0; i < list.size(); i++) {
            Object obj3 = list.get(i);
            if (obj3 == null) {
                jSONWriter.writeNull();
            } else {
                Class<?> cls2 = obj3.getClass();
                if (cls2 != cls) {
                    objectWriter = jSONWriter.getObjectWriter(cls2);
                    cls = cls2;
                }
                objectWriter.writeArrayMappingJSONB(jSONWriter, obj3, Integer.valueOf(i), this.itemType, this.features | j);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007b  */
    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writeJSONB(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        Class cls;
        Class cls2;
        int size;
        boolean zIsRefDetect;
        ObjectWriter objectWriter;
        Class<?> cls3;
        boolean z;
        String path;
        ObjectWriter objectWriter2;
        Class<?> cls4;
        if (obj == null) {
            jSONWriter.writeArrayNull();
            return;
        }
        Class<?> cls5 = null;
        if (type instanceof Class) {
            cls = (Class) type;
        } else if (type == this.defineType) {
            cls = this.itemClass;
        } else {
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                if (actualTypeArguments.length == 1) {
                    Type type2 = actualTypeArguments[0];
                    Class cls6 = type2 instanceof Class ? (Class) type2 : null;
                    Type rawType = parameterizedType.getRawType();
                    if (rawType instanceof Class) {
                        cls = (Class) rawType;
                        cls2 = cls6;
                    } else {
                        cls2 = cls6;
                        cls = null;
                    }
                }
            } else {
                cls = null;
                cls2 = null;
            }
            Class<?> cls7 = obj.getClass();
            if (jSONWriter.isWriteTypeInfo(obj, cls, j)) {
                if (cls7 == CLASS_SUBLIST || cls7 == ArrayList.class) {
                    jSONWriter.writeTypeName(TYPE_NAME_JSONB_ARRAY_LIST, TYPE_NAME_HASH_ARRAY_LIST);
                } else {
                    jSONWriter.writeTypeName(TypeUtils.getTypeName((Class) cls7));
                }
            }
            List list = (List) obj;
            size = list.size();
            if (size != 0) {
                jSONWriter.writeRaw((byte) -108);
                return;
            }
            if (jSONWriter.isBeanToArray()) {
                jSONWriter.startArray(size);
                ObjectWriter objectWriter3 = null;
                for (int i = 0; i < size; i++) {
                    Object obj3 = list.get(i);
                    if (obj3 == null) {
                        jSONWriter.writeNull();
                    } else {
                        Class<?> cls8 = obj3.getClass();
                        if (cls8 == cls5) {
                            objectWriter2 = objectWriter3;
                            cls4 = cls5;
                        } else {
                            objectWriter2 = jSONWriter.getObjectWriter(cls8);
                            cls4 = cls8;
                        }
                        objectWriter3 = objectWriter2;
                        objectWriter3.writeArrayMappingJSONB(jSONWriter, obj3, Integer.valueOf(i), cls2, j);
                        cls5 = cls4;
                    }
                }
                jSONWriter.endArray();
                return;
            }
            JSONWriter.Context context = jSONWriter.context;
            jSONWriter.startArray(size);
            ObjectWriter objectWriter4 = null;
            for (int i2 = 0; i2 < size; i2++) {
                Object obj4 = list.get(i2);
                if (obj4 == null) {
                    jSONWriter.writeNull();
                } else {
                    Class<?> cls9 = obj4.getClass();
                    if (cls9 == String.class) {
                        jSONWriter.writeString((String) obj4);
                    } else {
                        if (cls9 == this.itemClass) {
                            zIsRefDetect = this.itemClassRefDetect && jSONWriter.isRefDetect();
                        } else {
                            zIsRefDetect = jSONWriter.isRefDetect(obj4);
                        }
                        if (cls9 == this.itemClass && this.itemClassWriter != null) {
                            objectWriter = objectWriter4;
                            objectWriter4 = this.itemClassWriter;
                        } else if (cls9 == cls5) {
                            objectWriter = objectWriter4;
                        } else {
                            boolean zIsRefDetect2 = jSONWriter.isRefDetect();
                            if (cls9 == JSONObject.class) {
                                objectWriter4 = ObjectWriterImplMap.INSTANCE;
                            } else if (cls9 == JSONFactory.getClassJSONObject1x()) {
                                objectWriter4 = ObjectWriterImplMap.getINSTANCE1();
                            } else if (cls9 == JSONArray.class) {
                                objectWriter4 = INSTANCE_JSON_ARRAY;
                            } else if (cls9 == JSONFactory.getClassJSONArray1x()) {
                                objectWriter4 = INSTANCE_JSON_ARRAY_1x;
                            } else {
                                objectWriter4 = context.getObjectWriter(cls9);
                            }
                            if (cls9 == this.itemClass) {
                                this.itemClassWriter = objectWriter4;
                            }
                            objectWriter = objectWriter4;
                            cls3 = cls9;
                            z = zIsRefDetect2;
                            if (!z && (path = jSONWriter.setPath(i2, obj4)) != null) {
                                jSONWriter.writeReference(path);
                                jSONWriter.popPath(obj4);
                            } else {
                                objectWriter4.writeJSONB(jSONWriter, obj4, Integer.valueOf(i2), this.itemType, this.features);
                                if (z) {
                                    jSONWriter.popPath(obj4);
                                }
                            }
                            objectWriter4 = objectWriter;
                            cls5 = cls3;
                        }
                        z = zIsRefDetect;
                        cls3 = cls5;
                        if (!z) {
                            objectWriter4.writeJSONB(jSONWriter, obj4, Integer.valueOf(i2), this.itemType, this.features);
                            if (z) {
                            }
                            objectWriter4 = objectWriter;
                            cls5 = cls3;
                        }
                    }
                }
            }
            jSONWriter.endArray();
            return;
        }
        cls2 = null;
        Class<?> cls72 = obj.getClass();
        if (jSONWriter.isWriteTypeInfo(obj, cls, j)) {
        }
        List list2 = (List) obj;
        size = list2.size();
        if (size != 0) {
        }
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void write(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        Class<?> cls;
        int i;
        ObjectWriter objectWriter;
        boolean zIsRefDetect;
        ObjectWriter objectWriter2;
        boolean z;
        int i2;
        String path;
        ObjectWriter objectWriter3;
        Class<?> cls2;
        if (obj == null) {
            jSONWriter.writeArrayNull();
            return;
        }
        List list = (List) obj;
        DecimalFormat decimalFormat = null;
        Class<?> cls3 = null;
        if (jSONWriter.jsonb) {
            jSONWriter.startArray(list.size());
            ObjectWriter objectWriter4 = null;
            for (int i3 = 0; i3 < list.size(); i3++) {
                Object obj3 = list.get(i3);
                if (obj3 == null) {
                    jSONWriter.writeNull();
                } else {
                    Class<?> cls4 = obj3.getClass();
                    if (cls4 == cls3) {
                        cls2 = cls3;
                        objectWriter3 = objectWriter4;
                    } else {
                        objectWriter3 = jSONWriter.getObjectWriter(cls4);
                        cls2 = cls4;
                    }
                    objectWriter4 = objectWriter3;
                    objectWriter4.writeJSONB(jSONWriter, obj3, Integer.valueOf(i3), this.itemType, j);
                    cls3 = cls2;
                }
            }
            return;
        }
        JSONWriter.Context context = jSONWriter.context;
        ObjectWriterProvider objectWriterProvider = context.provider;
        jSONWriter.startArray();
        Class<?> cls5 = null;
        ObjectWriter objectWriter5 = null;
        int i4 = 0;
        boolean z2 = true;
        while (i4 < list.size()) {
            if (i4 != 0) {
                jSONWriter.writeComma();
            }
            Object obj4 = list.get(i4);
            if (obj4 == null) {
                jSONWriter.writeNull();
            } else {
                Class<?> cls6 = obj4.getClass();
                if (cls6 == String.class) {
                    jSONWriter.writeString((String) obj4);
                } else {
                    if (cls6 == Integer.class) {
                        i = i4;
                        if ((objectWriterProvider.userDefineMask & 2) == 0) {
                            jSONWriter.writeInt32(((Integer) obj4).intValue());
                            cls = cls5;
                        } else {
                            cls = cls5;
                            objectWriterProvider.getObjectWriter(cls6, cls6, false).write(jSONWriter, obj4, Integer.valueOf(i), Integer.class, j);
                        }
                    } else {
                        cls = cls5;
                        i = i4;
                        if (cls6 == Long.class) {
                            if ((objectWriterProvider.userDefineMask & 4) == 0) {
                                jSONWriter.writeInt64(((Long) obj4).longValue());
                            } else {
                                objectWriterProvider.getObjectWriter(cls6, cls6, false).write(jSONWriter, obj4, Integer.valueOf(i), Long.class, j);
                            }
                        } else if (cls6 == Boolean.class) {
                            if ((objectWriterProvider.userDefineMask & 2) == 0) {
                                jSONWriter.writeBool(((Boolean) obj4).booleanValue());
                            } else {
                                objectWriterProvider.getObjectWriter(cls6, cls6, false).write(jSONWriter, obj4, Integer.valueOf(i), Boolean.class, j);
                            }
                        } else if (cls6 != BigDecimal.class) {
                            if (cls6 != this.itemClass || this.itemClassWriter == null) {
                                if (cls6 == cls) {
                                    objectWriter2 = objectWriter5;
                                } else {
                                    if (cls6 == JSONObject.class) {
                                        objectWriter = ObjectWriterImplMap.INSTANCE;
                                        zIsRefDetect = jSONWriter.isRefDetect();
                                    } else if (cls6 == JSONFactory.getClassJSONObject1x()) {
                                        objectWriter = ObjectWriterImplMap.getINSTANCE1();
                                        zIsRefDetect = jSONWriter.isRefDetect();
                                    } else if (cls6 == JSONArray.class) {
                                        objectWriter = INSTANCE_JSON_ARRAY;
                                        zIsRefDetect = jSONWriter.isRefDetect();
                                    } else if (cls6 == JSONFactory.getClassJSONArray1x()) {
                                        objectWriter = INSTANCE_JSON_ARRAY_1x;
                                        zIsRefDetect = jSONWriter.isRefDetect();
                                    } else {
                                        objectWriter = context.getObjectWriter(cls6);
                                        zIsRefDetect = jSONWriter.isRefDetect(obj4);
                                    }
                                    z2 = zIsRefDetect;
                                    if (cls6 == this.itemClass) {
                                        this.itemClassWriter = objectWriter;
                                    }
                                    cls = cls6;
                                    objectWriter2 = objectWriter;
                                    objectWriter5 = objectWriter2;
                                }
                                z = z2;
                            } else {
                                objectWriter2 = this.itemClassWriter;
                                z = z2;
                                z2 = this.itemClassRefDetect && jSONWriter.isRefDetect();
                            }
                            if (z2 && (path = jSONWriter.setPath(i, obj4)) != null) {
                                jSONWriter.writeReference(path);
                                jSONWriter.popPath(obj4);
                                i2 = i;
                            } else {
                                i2 = i;
                                objectWriter2.write(jSONWriter, obj4, Integer.valueOf(i), this.itemType, this.features);
                                if (z2) {
                                    jSONWriter.popPath(obj4);
                                }
                            }
                            cls5 = cls;
                            z2 = z;
                            i4 = i2 + 1;
                            decimalFormat = null;
                        } else if ((objectWriterProvider.userDefineMask & 8) == 0) {
                            jSONWriter.writeDecimal((BigDecimal) obj4, j, decimalFormat);
                        } else {
                            objectWriterProvider.getObjectWriter(cls6, cls6, false).write(jSONWriter, obj4, Integer.valueOf(i), BigDecimal.class, j);
                        }
                    }
                    i2 = i;
                    cls5 = cls;
                    i4 = i2 + 1;
                    decimalFormat = null;
                }
            }
            cls = cls5;
            i = i4;
            i2 = i;
            cls5 = cls;
            i4 = i2 + 1;
            decimalFormat = null;
        }
        jSONWriter.endArray();
    }
}
