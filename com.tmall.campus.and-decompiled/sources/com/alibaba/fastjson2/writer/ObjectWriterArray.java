package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectWriterArray extends ObjectWriterPrimitiveImpl {
    public static final ObjectWriterArray INSTANCE = new ObjectWriterArray(Object.class);
    public final Type itemType;
    public final byte[] typeNameBytes;
    public final long typeNameHash;

    public ObjectWriterArray(Type type) {
        this.itemType = type;
        if (type == Object.class) {
            this.typeNameBytes = JSONB.toBytes("[O");
            this.typeNameHash = Fnv.hashCode64("[0");
            return;
        }
        String str = '[' + TypeUtils.getTypeName((Class) type);
        this.typeNameBytes = JSONB.toBytes(str);
        this.typeNameHash = Fnv.hashCode64(str);
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void write(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        boolean z;
        ObjectWriter objectWriter;
        Class<?> cls;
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
        Object[] objArr = (Object[]) obj;
        jSONWriter.startArray();
        Class<?> cls2 = null;
        ObjectWriter objectWriter2 = null;
        for (int i = 0; i < objArr.length; i++) {
            if (i != 0) {
                jSONWriter.writeComma();
            }
            Object obj3 = objArr[i];
            if (obj3 == null) {
                jSONWriter.writeNull();
            } else {
                Class<?> cls3 = obj3.getClass();
                if (cls3 == cls2) {
                    z = zIsRefDetect;
                    cls = cls2;
                    objectWriter = objectWriter2;
                } else {
                    boolean zIsRefDetect2 = jSONWriter.isRefDetect();
                    ObjectWriter objectWriter3 = jSONWriter.getObjectWriter(cls3);
                    if (zIsRefDetect2) {
                        zIsRefDetect2 = !ObjectWriterProvider.isNotReferenceDetect(cls3);
                    }
                    z = zIsRefDetect2;
                    objectWriter = objectWriter3;
                    cls = cls3;
                }
                if (z && (path = jSONWriter.setPath(i, obj3)) != null) {
                    jSONWriter.writeReference(path);
                    jSONWriter.popPath(obj3);
                } else {
                    objectWriter.write(jSONWriter, obj3, Integer.valueOf(i), this.itemType, j);
                    if (z) {
                        jSONWriter.popPath(obj3);
                    }
                }
                zIsRefDetect = z;
                cls2 = cls;
                objectWriter2 = objectWriter;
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
        Object[] objArr = (Object[]) obj;
        if (jSONWriter.isWriteTypeInfo(obj, type)) {
            jSONWriter.writeTypeName(this.typeNameBytes, this.typeNameHash);
        }
        jSONWriter.startArray(objArr.length);
        Class<?> cls = null;
        boolean zIsRefDetect2 = zIsRefDetect;
        ObjectWriter objectWriter = null;
        for (int i = 0; i < objArr.length; i++) {
            Object obj3 = objArr[i];
            if (obj3 == null) {
                jSONWriter.writeNull();
            } else {
                Class<?> cls2 = obj3.getClass();
                if (cls2 != cls) {
                    zIsRefDetect2 = jSONWriter.isRefDetect();
                    objectWriter = jSONWriter.getObjectWriter(cls2);
                    if (zIsRefDetect2) {
                        zIsRefDetect2 = !ObjectWriterProvider.isNotReferenceDetect(cls2);
                    }
                    cls = cls2;
                }
                if (zIsRefDetect2 && (path = jSONWriter.setPath(i, obj3)) != null) {
                    jSONWriter.writeReference(path);
                    jSONWriter.popPath(obj3);
                } else {
                    objectWriter.writeJSONB(jSONWriter, obj3, Integer.valueOf(i), this.itemType, 0L);
                    if (zIsRefDetect2) {
                        jSONWriter.popPath(obj3);
                    }
                }
            }
        }
    }
}
