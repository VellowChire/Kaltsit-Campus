package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.writer.ObjectWriterProvider;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.text.DecimalFormat;
import java.util.Collection;
import java.util.Currency;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public class FieldWriterObject<T> extends FieldWriter<T> {
    public static final AtomicReferenceFieldUpdater<FieldWriterObject, Class> initValueClassUpdater = AtomicReferenceFieldUpdater.newUpdater(FieldWriterObject.class, Class.class, "initValueClass");
    public final boolean array;
    public volatile Class initValueClass;
    public final boolean number;
    public final boolean unwrapped;

    public FieldWriterObject(String str, int i, long j, String str2, String str3, Type type, Class cls, Field field, Method method) {
        super(str, i, j, str2, str3, type, cls, field, method);
        boolean z = true;
        this.unwrapped = (562949953421312L & j) != 0;
        if (cls == Currency.class) {
            this.initValueClass = cls;
            this.initObjectWriter = ObjectWriterImplCurrency.INSTANCE_FOR_FIELD;
        }
        if (!cls.isArray() && !Collection.class.isAssignableFrom(cls) && cls != AtomicLongArray.class && cls != AtomicIntegerArray.class) {
            z = false;
        }
        this.array = z;
        this.number = Number.class.isAssignableFrom(cls);
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public ObjectWriter getInitWriter() {
        return this.initObjectWriter;
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public ObjectWriter getObjectWriter(JSONWriter jSONWriter, Class cls) {
        Class cls2 = this.initValueClass;
        if (cls2 == null || this.initObjectWriter == ObjectWriterProvider.VoidObjectWriter.INSTANCE) {
            return getObjectWriterVoid(jSONWriter, cls);
        }
        boolean zTypeMatch = cls2 == cls || (cls2 == Map.class && cls2.isAssignableFrom(cls)) || (cls2 == List.class && cls2.isAssignableFrom(cls));
        if (!zTypeMatch && cls2.isPrimitive()) {
            zTypeMatch = typeMatch(cls2, cls);
        }
        if (zTypeMatch) {
            if (this.initObjectWriter == null) {
                return getObjectWriterTypeMatch(jSONWriter, cls);
            }
            return this.initObjectWriter;
        }
        return getObjectWriterTypeNotMatch(jSONWriter, cls);
    }

    public final ObjectWriter getObjectWriterVoid(JSONWriter jSONWriter, Class cls) {
        ObjectWriter objectWriterImplDoubleValueArray;
        if (this.format == null) {
            JSONWriter.Context context = jSONWriter.context;
            objectWriterImplDoubleValueArray = context.provider.getObjectWriterFromCache(cls, cls, ((this.features | context.getFeatures()) & JSONWriter.Feature.FieldBased.mask) != 0);
        } else {
            objectWriterImplDoubleValueArray = null;
        }
        DecimalFormat decimalFormat = this.decimalFormat;
        if (cls == Float[].class) {
            if (decimalFormat != null) {
                objectWriterImplDoubleValueArray = new ObjectWriterArrayFinal(Float.class, decimalFormat);
            } else {
                objectWriterImplDoubleValueArray = ObjectWriterArrayFinal.FLOAT_ARRAY;
            }
        } else if (cls == Double[].class) {
            if (decimalFormat != null) {
                objectWriterImplDoubleValueArray = new ObjectWriterArrayFinal(Double.class, decimalFormat);
            } else {
                objectWriterImplDoubleValueArray = ObjectWriterArrayFinal.DOUBLE_ARRAY;
            }
        } else if (cls == float[].class) {
            if (decimalFormat != null) {
                objectWriterImplDoubleValueArray = new ObjectWriterImplFloatValueArray(decimalFormat);
            } else {
                objectWriterImplDoubleValueArray = ObjectWriterImplFloatValueArray.INSTANCE;
            }
        } else if (cls == double[].class) {
            if (decimalFormat != null) {
                objectWriterImplDoubleValueArray = new ObjectWriterImplDoubleValueArray(decimalFormat);
            } else {
                objectWriterImplDoubleValueArray = ObjectWriterImplDoubleValueArray.INSTANCE;
            }
        }
        if (objectWriterImplDoubleValueArray == null) {
            objectWriterImplDoubleValueArray = FieldWriter.getObjectWriter(this.fieldType, this.fieldClass, this.format, null, cls);
        }
        if (objectWriterImplDoubleValueArray == null) {
            boolean zM1936m = FieldWriterObject$$ExternalSyntheticBackportWithForwarding0.m1936m(initValueClassUpdater, this, null, cls);
            ObjectWriter objectWriter = jSONWriter.getObjectWriter(cls);
            if (zM1936m) {
                FieldWriterObject$$ExternalSyntheticBackportWithForwarding0.m1936m(FieldWriter.initObjectWriterUpdater, this, null, objectWriter);
            }
            return objectWriter;
        }
        if (this.initObjectWriter != null || !FieldWriterObject$$ExternalSyntheticBackportWithForwarding0.m1936m(initValueClassUpdater, this, null, cls)) {
            return objectWriterImplDoubleValueArray;
        }
        FieldWriterObject$$ExternalSyntheticBackportWithForwarding0.m1936m(FieldWriter.initObjectWriterUpdater, this, null, objectWriterImplDoubleValueArray);
        return objectWriterImplDoubleValueArray;
    }

    public static boolean typeMatch(Class cls, Class cls2) {
        return (cls == Integer.TYPE && cls2 == Integer.class) || (cls == Long.TYPE && cls2 == Long.class) || ((cls == Boolean.TYPE && cls2 == Boolean.class) || ((cls == Short.TYPE && cls2 == Short.class) || ((cls == Byte.TYPE && cls2 == Byte.class) || ((cls == Float.TYPE && cls2 == Float.class) || ((cls == Double.TYPE && cls2 == Double.class) || (cls == Character.TYPE && cls2 == Character.class))))));
    }

    public final ObjectWriter getObjectWriterTypeNotMatch(JSONWriter jSONWriter, Class cls) {
        if (Map.class.isAssignableFrom(cls)) {
            if (this.fieldClass.isAssignableFrom(cls)) {
                return ObjectWriterImplMap.m1938of(this.fieldType, cls);
            }
            return ObjectWriterImplMap.m1937of(cls);
        }
        String str = this.format;
        ObjectWriter objectWriter = str != null ? FieldWriter.getObjectWriter(this.fieldType, this.fieldClass, str, null, cls) : null;
        return objectWriter == null ? jSONWriter.getObjectWriter(cls) : objectWriter;
    }

    public final ObjectWriter getObjectWriterTypeMatch(JSONWriter jSONWriter, Class cls) {
        ObjectWriter objectWriter;
        if (Map.class.isAssignableFrom(cls)) {
            if (this.fieldClass.isAssignableFrom(cls)) {
                objectWriter = ObjectWriterImplMap.m1938of(this.fieldType, cls);
            } else {
                objectWriter = ObjectWriterImplMap.m1937of(cls);
            }
        } else {
            objectWriter = jSONWriter.getObjectWriter(cls);
        }
        FieldWriterObject$$ExternalSyntheticBackportWithForwarding0.m1936m(FieldWriter.initObjectWriterUpdater, this, null, objectWriter);
        return objectWriter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public boolean write(JSONWriter jSONWriter, T t) {
        Field field;
        Class cls;
        long features = this.features | jSONWriter.getFeatures();
        if (!this.fieldClassSerializable && (JSONWriter.Feature.IgnoreNoneSerializable.mask & features) != 0) {
            return false;
        }
        try {
            Object fieldValue = getFieldValue(t);
            if (fieldValue == null) {
                if ((JSONWriter.Feature.WriteNulls.mask & features) != 0 && (JSONWriter.Feature.NotWriteDefaultValue.mask & features) == 0) {
                    writeFieldName(jSONWriter);
                    if (this.array) {
                        jSONWriter.writeArrayNull();
                    } else if (this.number) {
                        jSONWriter.writeNumberNull();
                    } else {
                        Class cls2 = this.fieldClass;
                        if (cls2 == Appendable.class || cls2 == StringBuffer.class || cls2 == StringBuilder.class) {
                            jSONWriter.writeStringNull();
                        } else {
                            jSONWriter.writeNull();
                        }
                    }
                    return true;
                }
                long j = JSONWriter.Feature.WriteNullNumberAsZero.mask;
                long j2 = JSONWriter.Feature.NullAsDefaultValue.mask;
                if (((j | j2) & features) != 0 && this.number) {
                    writeFieldName(jSONWriter);
                    jSONWriter.writeInt32(0);
                    return true;
                }
                if ((features & (JSONWriter.Feature.WriteNullBooleanAsFalse.mask | j2)) == 0 || !((cls = this.fieldClass) == Boolean.class || cls == AtomicBoolean.class)) {
                    return false;
                }
                writeFieldName(jSONWriter);
                jSONWriter.writeBool(false);
                return true;
            }
            if (fieldValue == t && this.fieldClass == Throwable.class && (field = this.field) != null && field.getDeclaringClass() == Throwable.class) {
                return false;
            }
            if ((JSONWriter.Feature.IgnoreNoneSerializable.mask & features) != 0 && !(fieldValue instanceof Serializable)) {
                return false;
            }
            boolean zIsRefDetect = jSONWriter.isRefDetect(fieldValue);
            if (zIsRefDetect) {
                if (fieldValue == t) {
                    writeFieldName(jSONWriter);
                    jSONWriter.writeReference("..");
                    return true;
                }
                String path = jSONWriter.setPath(this, fieldValue);
                if (path != null) {
                    writeFieldName(jSONWriter);
                    jSONWriter.writeReference(path);
                    jSONWriter.popPath(fieldValue);
                    return true;
                }
            }
            Class<?> cls3 = fieldValue.getClass();
            if (cls3 == byte[].class) {
                writeBinary(jSONWriter, (byte[]) fieldValue);
                return true;
            }
            ObjectWriter objectWriter = getObjectWriter(jSONWriter, cls3);
            if (objectWriter == null) {
                throw new JSONException("get objectWriter error : " + cls3);
            }
            if (this.unwrapped) {
                if (fieldValue instanceof Map) {
                    boolean z = jSONWriter.jsonb;
                    for (Map.Entry entry : ((Map) fieldValue).entrySet()) {
                        String string = entry.getKey().toString();
                        Object value = entry.getValue();
                        if (value != null || (JSONWriter.Feature.WriteNulls.mask & features) != 0) {
                            jSONWriter.writeName(string);
                            if (!z) {
                                jSONWriter.writeColon();
                            }
                            if (value == null) {
                                jSONWriter.writeNull();
                            } else {
                                jSONWriter.getObjectWriter(value.getClass()).write(jSONWriter, value);
                            }
                        }
                    }
                    if (zIsRefDetect) {
                        jSONWriter.popPath(fieldValue);
                    }
                    return true;
                }
                if (objectWriter instanceof ObjectWriterAdapter) {
                    Iterator<FieldWriter> it = ((ObjectWriterAdapter) objectWriter).fieldWriters.iterator();
                    while (it.hasNext()) {
                        it.next().write(jSONWriter, fieldValue);
                    }
                    return true;
                }
            }
            writeFieldName(jSONWriter);
            boolean z2 = jSONWriter.jsonb;
            long j3 = this.features;
            if ((JSONWriter.Feature.BeanToArray.mask & j3) != 0) {
                if (z2) {
                    objectWriter.writeArrayMappingJSONB(jSONWriter, fieldValue, this.fieldName, this.fieldType, j3);
                } else {
                    objectWriter.writeArrayMapping(jSONWriter, fieldValue, this.fieldName, this.fieldType, j3);
                }
            } else if (z2) {
                objectWriter.writeJSONB(jSONWriter, fieldValue, this.fieldName, this.fieldType, j3);
            } else {
                objectWriter.write(jSONWriter, fieldValue, this.fieldName, this.fieldType, j3);
            }
            if (zIsRefDetect) {
                jSONWriter.popPath(fieldValue);
            }
            return true;
        } catch (RuntimeException e) {
            if (jSONWriter.isIgnoreErrorGetter()) {
                return false;
            }
            throw e;
        }
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public void writeValue(JSONWriter jSONWriter, T t) {
        ObjectWriter objectWriter;
        Object fieldValue = getFieldValue(t);
        if (fieldValue == null) {
            jSONWriter.writeNull();
            return;
        }
        Class<?> cls = fieldValue.getClass();
        if (this.initValueClass == null) {
            this.initValueClass = cls;
            objectWriter = getObjectWriter(jSONWriter, cls);
            FieldWriterObject$$ExternalSyntheticBackportWithForwarding0.m1936m(FieldWriter.initObjectWriterUpdater, this, null, objectWriter);
        } else if (this.initValueClass == cls) {
            objectWriter = this.initObjectWriter;
        } else {
            objectWriter = jSONWriter.getObjectWriter(cls);
        }
        if (objectWriter == null) {
            throw new JSONException("get value writer error, valueType : " + cls);
        }
        boolean z = jSONWriter.isRefDetect() && !ObjectWriterProvider.isNotReferenceDetect(cls);
        if (z) {
            if (fieldValue == t) {
                jSONWriter.writeReference("..");
                return;
            }
            String path = jSONWriter.setPath(this.fieldName, fieldValue);
            if (path != null) {
                jSONWriter.writeReference(path);
                jSONWriter.popPath(fieldValue);
                return;
            }
        }
        if (jSONWriter.jsonb) {
            if (jSONWriter.isBeanToArray()) {
                objectWriter.writeArrayMappingJSONB(jSONWriter, fieldValue, this.fieldName, this.fieldClass, this.features);
            } else {
                objectWriter.writeJSONB(jSONWriter, fieldValue, this.fieldName, this.fieldClass, this.features);
            }
        } else {
            objectWriter.write(jSONWriter, fieldValue, this.fieldName, this.fieldClass, this.features);
        }
        if (z) {
            jSONWriter.popPath(fieldValue);
        }
    }
}
