package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.util.Fnv;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectWriterImplInt16ValueArray extends ObjectWriterPrimitiveImpl {
    public final Function<Object, short[]> function;
    public static final ObjectWriterImplInt16ValueArray INSTANCE = new ObjectWriterImplInt16ValueArray(null);
    public static final byte[] JSONB_TYPE_NAME_BYTES = JSONB.toBytes("[S");
    public static final long JSONB_TYPE_HASH = Fnv.hashCode64("[S");

    public ObjectWriterImplInt16ValueArray(Function<Object, short[]> function) {
        this.function = function;
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void writeJSONB(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        short[] sArrApply;
        if (jSONWriter.isWriteTypeInfo(obj, type)) {
            jSONWriter.writeTypeName(JSONB_TYPE_NAME_BYTES, JSONB_TYPE_HASH);
        }
        Function<Object, short[]> function = this.function;
        if (function != null && obj != null) {
            sArrApply = function.apply(obj);
        } else {
            sArrApply = (short[]) obj;
        }
        jSONWriter.startArray(sArrApply.length);
        for (short s : sArrApply) {
            jSONWriter.writeInt32(s);
        }
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void write(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        short[] sArrApply;
        if (obj == null) {
            jSONWriter.writeNull();
            return;
        }
        Function<Object, short[]> function = this.function;
        if (function != null) {
            sArrApply = function.apply(obj);
        } else {
            sArrApply = (short[]) obj;
        }
        jSONWriter.startArray();
        for (int i = 0; i < sArrApply.length; i++) {
            if (i != 0) {
                jSONWriter.writeComma();
            }
            jSONWriter.writeInt32(sArrApply[i]);
        }
        jSONWriter.endArray();
    }
}
