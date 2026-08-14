package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.Fnv;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectWriterImplInt64Array extends ObjectWriterPrimitiveImpl {
    public static final ObjectWriterImplInt64Array INSTANCE = new ObjectWriterImplInt64Array();
    public static final byte[] JSONB_TYPE_NAME_BYTES = JSONB.toBytes("[Long");
    public static final long JSONB_TYPE_HASH = Fnv.hashCode64("[Long");

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void write(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            if (jSONWriter.isEnabled(JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullListAsEmpty.mask)) {
                jSONWriter.startArray();
                jSONWriter.endArray();
                return;
            } else {
                jSONWriter.writeNull();
                return;
            }
        }
        Long[] lArr = (Long[]) obj;
        jSONWriter.startArray();
        for (int i = 0; i < lArr.length; i++) {
            if (i != 0) {
                jSONWriter.writeComma();
            }
            Long l = lArr[i];
            if (l == null) {
                jSONWriter.writeNull();
            } else {
                jSONWriter.writeInt64(l.longValue());
            }
        }
        jSONWriter.endArray();
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void writeJSONB(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            jSONWriter.writeNull();
            return;
        }
        if (jSONWriter.isWriteTypeInfo(obj, type)) {
            jSONWriter.writeTypeName(JSONB_TYPE_NAME_BYTES, JSONB_TYPE_HASH);
        }
        Long[] lArr = (Long[]) obj;
        jSONWriter.startArray(lArr.length);
        for (Long l : lArr) {
            if (l == null) {
                jSONWriter.writeNull();
            } else {
                jSONWriter.writeInt64(l.longValue());
            }
        }
    }
}
