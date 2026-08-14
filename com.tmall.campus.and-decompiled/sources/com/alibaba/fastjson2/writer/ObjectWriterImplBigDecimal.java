package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.function.Function;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectWriterImplBigDecimal extends ObjectWriterPrimitiveImpl {
    public static final ObjectWriterImplBigDecimal INSTANCE = new ObjectWriterImplBigDecimal(null, null);
    public final DecimalFormat format;
    public final Function<Object, BigDecimal> function;

    public ObjectWriterImplBigDecimal(DecimalFormat decimalFormat, Function<Object, BigDecimal> function) {
        this.format = decimalFormat;
        this.function = function;
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void writeJSONB(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        BigDecimal bigDecimalApply;
        Function<Object, BigDecimal> function = this.function;
        if (function != null && obj != null) {
            bigDecimalApply = function.apply(obj);
        } else {
            bigDecimalApply = (BigDecimal) obj;
        }
        jSONWriter.writeDecimal(bigDecimalApply, j, this.format);
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void write(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        BigDecimal bigDecimalApply;
        Function<Object, BigDecimal> function = this.function;
        if (function != null && obj != null) {
            bigDecimalApply = function.apply(obj);
        } else {
            bigDecimalApply = (BigDecimal) obj;
        }
        jSONWriter.writeDecimal(bigDecimalApply, j, this.format);
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriterPrimitiveImpl
    public Function getFunction() {
        return this.function;
    }
}
