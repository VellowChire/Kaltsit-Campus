package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.util.Fnv;
import java.lang.reflect.Type;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectWriterImplFloatValueArray extends ObjectWriterPrimitiveImpl {
    public final DecimalFormat format;
    public final Function<Object, float[]> function;
    public static final ObjectWriterImplFloatValueArray INSTANCE = new ObjectWriterImplFloatValueArray(null, null);
    public static final byte[] JSONB_TYPE_NAME_BYTES = JSONB.toBytes("[F");
    public static final long JSONB_TYPE_HASH = Fnv.hashCode64("[F");

    public ObjectWriterImplFloatValueArray(DecimalFormat decimalFormat) {
        this.format = decimalFormat;
        this.function = null;
    }

    public ObjectWriterImplFloatValueArray(Function<Object, float[]> function, DecimalFormat decimalFormat) {
        this.function = function;
        this.format = decimalFormat;
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void writeJSONB(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        float[] fArrApply;
        if (jSONWriter.isWriteTypeInfo(obj, type)) {
            jSONWriter.writeTypeName(JSONB_TYPE_NAME_BYTES, JSONB_TYPE_HASH);
        }
        Function<Object, float[]> function = this.function;
        if (function != null && obj != null) {
            fArrApply = function.apply(obj);
        } else {
            fArrApply = (float[]) obj;
        }
        jSONWriter.writeFloat(fArrApply);
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void write(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        float[] fArrApply;
        Function<Object, float[]> function = this.function;
        if (function != null && obj != null) {
            fArrApply = function.apply(obj);
        } else {
            fArrApply = (float[]) obj;
        }
        DecimalFormat decimalFormat = this.format;
        if (decimalFormat == null) {
            jSONWriter.writeFloat(fArrApply);
        } else {
            jSONWriter.writeFloat(fArrApply, decimalFormat);
        }
    }
}
