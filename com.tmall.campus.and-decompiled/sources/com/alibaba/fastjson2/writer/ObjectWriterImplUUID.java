package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectWriterImplUUID extends ObjectWriterPrimitiveImpl {
    public static final ObjectWriterImplUUID INSTANCE = new ObjectWriterImplUUID();

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void writeJSONB(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            jSONWriter.writeNull();
        } else {
            jSONWriter.writeUUID((UUID) obj);
        }
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void write(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            jSONWriter.writeNull();
        } else {
            jSONWriter.writeUUID((UUID) obj);
        }
    }
}
