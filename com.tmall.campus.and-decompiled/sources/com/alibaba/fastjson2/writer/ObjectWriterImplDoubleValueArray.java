package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.util.Fnv;
import java.lang.reflect.Type;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectWriterImplDoubleValueArray extends ObjectWriterPrimitiveImpl {
    public final DecimalFormat format;
    public final Function<Object, double[]> function = null;
    public static final ObjectWriterImplDoubleValueArray INSTANCE = new ObjectWriterImplDoubleValueArray(null);
    public static final byte[] JSONB_TYPE_NAME_BYTES = JSONB.toBytes("[D");
    public static final long JSONB_TYPE_HASH = Fnv.hashCode64("[D");

    public ObjectWriterImplDoubleValueArray(DecimalFormat decimalFormat) {
        this.format = decimalFormat;
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void writeJSONB(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        double[] dArrApply;
        if (jSONWriter.isWriteTypeInfo(obj, type)) {
            jSONWriter.writeTypeName(JSONB_TYPE_NAME_BYTES, JSONB_TYPE_HASH);
        }
        Function<Object, double[]> function = this.function;
        if (function != null && obj != null) {
            dArrApply = function.apply(obj);
        } else {
            dArrApply = (double[]) obj;
        }
        jSONWriter.writeDouble(dArrApply);
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void write(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        double[] dArrApply;
        Function<Object, double[]> function = this.function;
        if (function != null && obj != null) {
            dArrApply = function.apply(obj);
        } else {
            dArrApply = (double[]) obj;
        }
        DecimalFormat decimalFormat = this.format;
        if (decimalFormat == null) {
            jSONWriter.writeDouble(dArrApply);
        } else {
            jSONWriter.writeDouble(dArrApply, decimalFormat);
        }
    }
}
