package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.util.Fnv;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectWriterImplInt32ValueArray extends ObjectWriterPrimitiveImpl {
    public final Function<Object, int[]> function;
    public static final ObjectWriterImplInt32ValueArray INSTANCE = new ObjectWriterImplInt32ValueArray(null);
    public static final byte[] JSONB_TYPE_NAME_BYTES = JSONB.toBytes("[I");
    public static final long JSONB_TYPE_HASH = Fnv.hashCode64("[I");

    public ObjectWriterImplInt32ValueArray(Function<Object, int[]> function) {
        this.function = function;
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void writeJSONB(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        int[] iArrApply;
        if (obj == null) {
            jSONWriter.writeNull();
            return;
        }
        if (jSONWriter.isWriteTypeInfo(obj, type)) {
            jSONWriter.writeTypeName(JSONB_TYPE_NAME_BYTES, JSONB_TYPE_HASH);
        }
        Function<Object, int[]> function = this.function;
        if (function != null) {
            iArrApply = function.apply(obj);
        } else {
            iArrApply = (int[]) obj;
        }
        jSONWriter.writeInt32(iArrApply);
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void write(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        int[] iArrApply;
        if (obj == null) {
            jSONWriter.writeNull();
            return;
        }
        Function<Object, int[]> function = this.function;
        if (function != null) {
            iArrApply = function.apply(obj);
        } else {
            iArrApply = (int[]) obj;
        }
        jSONWriter.writeInt32(iArrApply);
    }
}
