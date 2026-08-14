package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectWriterArrayFinal extends ObjectWriterPrimitiveImpl {
    public final DecimalFormat format;
    public final Class itemClass;
    public volatile ObjectWriter itemObjectWriter;
    public boolean refDetect;
    public final byte[] typeNameBytes;
    public final long typeNameHash;
    public static final ObjectWriterArrayFinal FLOAT_ARRAY = new ObjectWriterArrayFinal(Float.class, null);
    public static final ObjectWriterArrayFinal DOUBLE_ARRAY = new ObjectWriterArrayFinal(Double.class, null);
    public static final ObjectWriterArrayFinal DECIMAL_ARRAY = new ObjectWriterArrayFinal(BigDecimal.class, null);

    public ObjectWriterArrayFinal(Class cls, DecimalFormat decimalFormat) {
        this.itemClass = cls;
        this.format = decimalFormat;
        String str = '[' + TypeUtils.getTypeName(cls);
        this.typeNameBytes = JSONB.toBytes(str);
        this.typeNameHash = Fnv.hashCode64(str);
        this.refDetect = !ObjectWriterProvider.isNotReferenceDetect(cls);
    }

    public ObjectWriter getItemObjectWriter(JSONWriter jSONWriter) {
        ObjectWriter objectWriter;
        ObjectWriter objectWriter2 = this.itemObjectWriter;
        if (objectWriter2 == null) {
            Class cls = this.itemClass;
            if (cls == Float.class) {
                if (this.format != null) {
                    objectWriter = new ObjectWriterImplFloat(this.format);
                } else {
                    objectWriter = ObjectWriterImplFloat.INSTANCE;
                }
            } else if (cls == Double.class) {
                if (this.format != null) {
                    objectWriter = new ObjectWriterImplDouble(this.format);
                } else {
                    objectWriter = ObjectWriterImplDouble.INSTANCE;
                }
            } else if (cls == BigDecimal.class) {
                if (this.format != null) {
                    objectWriter = new ObjectWriterImplBigDecimal(this.format, null);
                } else {
                    objectWriter = ObjectWriterImplBigDecimal.INSTANCE;
                }
            } else {
                objectWriter = jSONWriter.getObjectWriter(cls);
            }
            objectWriter2 = objectWriter;
            this.itemObjectWriter = objectWriter2;
        }
        return objectWriter2;
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void write(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        String path;
        if (jSONWriter.jsonb) {
            writeJSONB(jSONWriter, obj, obj2, type, j);
            return;
        }
        if (obj == null) {
            jSONWriter.writeArrayNull();
            return;
        }
        boolean zIsRefDetect = jSONWriter.isRefDetect();
        if (zIsRefDetect) {
            zIsRefDetect = this.refDetect;
        }
        Object[] objArr = (Object[]) obj;
        jSONWriter.startArray();
        for (int i = 0; i < objArr.length; i++) {
            if (i != 0) {
                jSONWriter.writeComma();
            }
            Object obj3 = objArr[i];
            if (obj3 == null) {
                jSONWriter.writeNull();
            } else {
                ObjectWriter itemObjectWriter = getItemObjectWriter(jSONWriter);
                if (zIsRefDetect && (path = jSONWriter.setPath(i, obj3)) != null) {
                    jSONWriter.writeReference(path);
                    jSONWriter.popPath(obj3);
                } else {
                    itemObjectWriter.write(jSONWriter, obj3, Integer.valueOf(i), this.itemClass, j);
                    if (zIsRefDetect) {
                        jSONWriter.popPath(obj3);
                    }
                }
            }
        }
        jSONWriter.endArray();
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void writeJSONB(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        String path;
        if (obj == null) {
            jSONWriter.writeArrayNull();
            return;
        }
        boolean zIsRefDetect = jSONWriter.isRefDetect();
        if (zIsRefDetect) {
            zIsRefDetect = this.refDetect;
        }
        Object[] objArr = (Object[]) obj;
        if (jSONWriter.isWriteTypeInfo(obj, type)) {
            jSONWriter.writeTypeName(this.typeNameBytes, this.typeNameHash);
        }
        jSONWriter.startArray(objArr.length);
        for (int i = 0; i < objArr.length; i++) {
            Object obj3 = objArr[i];
            if (obj3 == null) {
                jSONWriter.writeNull();
            } else {
                ObjectWriter itemObjectWriter = getItemObjectWriter(jSONWriter);
                if (zIsRefDetect && (path = jSONWriter.setPath(i, obj3)) != null) {
                    jSONWriter.writeReference(path);
                    jSONWriter.popPath(obj3);
                } else {
                    itemObjectWriter.writeJSONB(jSONWriter, obj3, Integer.valueOf(i), this.itemClass, 0L);
                    if (zIsRefDetect) {
                        jSONWriter.popPath(obj3);
                    }
                }
            }
        }
    }
}
