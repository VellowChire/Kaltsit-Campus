package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectWriterImplListEnum extends ObjectWriterPrimitiveImpl {
    public final Class defineClass;
    public final Class enumType;
    public final long features;

    public ObjectWriterImplListEnum(Class cls, Class cls2, long j) {
        this.defineClass = cls;
        this.enumType = cls2;
        this.features = j;
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void writeJSONB(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        String strName;
        if (obj == null) {
            jSONWriter.writeNull();
            return;
        }
        Class<?> cls = obj.getClass();
        if (jSONWriter.isWriteTypeInfo(obj) && this.defineClass != cls) {
            jSONWriter.writeTypeName(TypeUtils.getTypeName((Class) cls));
        }
        List list = (List) obj;
        int size = list.size();
        jSONWriter.startArray(size);
        boolean zIsEnabled = jSONWriter.isEnabled(JSONWriter.Feature.WriteEnumUsingToString);
        for (int i = 0; i < size; i++) {
            Enum r4 = (Enum) list.get(i);
            Class<?> cls2 = r4.getClass();
            if (cls2 != this.enumType) {
                jSONWriter.getObjectWriter(cls2).writeJSONB(jSONWriter, r4, null, this.enumType, this.features | j);
            } else {
                if (zIsEnabled) {
                    strName = r4.toString();
                } else {
                    strName = r4.name();
                }
                jSONWriter.writeString(strName);
            }
        }
        jSONWriter.endArray();
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void write(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            jSONWriter.writeNull();
            return;
        }
        List list = (List) obj;
        jSONWriter.startArray();
        for (int i = 0; i < list.size(); i++) {
            if (i != 0) {
                jSONWriter.writeComma();
            }
            String str = (String) list.get(i);
            if (str == null) {
                jSONWriter.writeNull();
            } else {
                jSONWriter.writeString(str);
            }
        }
        jSONWriter.endArray();
    }
}
