package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.function.Function;
import java.lang.reflect.Method;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes2.dex */
public final class FieldWriterBigDecimalFunc<T> extends FieldWriter<T> {
    public final Function<T, BigDecimal> function;

    public FieldWriterBigDecimalFunc(String str, int i, long j, String str2, String str3, Method method, Function<T, BigDecimal> function) {
        super(str, i, j, str2, str3, BigDecimal.class, BigDecimal.class, null, method);
        this.function = function;
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public Object getFieldValue(T t) {
        return this.function.apply(t);
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public void writeValue(JSONWriter jSONWriter, T t) {
        jSONWriter.writeDecimal(this.function.apply(t), this.features, this.decimalFormat);
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public boolean write(JSONWriter jSONWriter, T t) {
        try {
            BigDecimal bigDecimalApply = this.function.apply(t);
            if (bigDecimalApply == null && ((this.features | jSONWriter.getFeatures()) & JSONWriter.Feature.WriteNulls.mask) == 0) {
                return false;
            }
            writeFieldName(jSONWriter);
            jSONWriter.writeDecimal(bigDecimalApply, this.features, this.decimalFormat);
            return true;
        } catch (RuntimeException e) {
            if (jSONWriter.isIgnoreErrorGetter()) {
                return false;
            }
            throw e;
        }
    }
}
