package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.function.Function;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public final class FieldWriterStringFunc<T> extends FieldWriter<T> {
    public final Function<T, String> function;
    public final boolean raw;
    public final boolean symbol;
    public final boolean trim;

    public FieldWriterStringFunc(String str, int i, long j, String str2, String str3, Method method, Function<T, String> function) {
        super(str, i, j, str2, str3, String.class, String.class, null, method);
        this.function = function;
        this.symbol = AtomString.ATOM_symbol.equals(str2);
        this.trim = "trim".equals(str2);
        this.raw = (j & 1125899906842624L) != 0;
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public Object getFieldValue(T t) {
        return this.function.apply(t);
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public boolean write(JSONWriter jSONWriter, T t) {
        try {
            String strApply = this.function.apply(t);
            if (strApply == null && ((this.features | jSONWriter.getFeatures()) & (JSONWriter.Feature.WriteNulls.mask | JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullStringAsEmpty.mask)) == 0) {
                return false;
            }
            writeFieldName(jSONWriter);
            if (strApply == null && (this.features & (JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullStringAsEmpty.mask)) != 0) {
                jSONWriter.writeString("");
                return true;
            }
            if (this.trim && strApply != null) {
                strApply = strApply.trim();
            }
            if (this.symbol && jSONWriter.jsonb) {
                jSONWriter.writeSymbol(strApply);
            } else if (this.raw) {
                jSONWriter.writeRaw(strApply);
            } else {
                jSONWriter.writeString(strApply);
            }
            return true;
        } catch (RuntimeException e) {
            if ((jSONWriter.getFeatures(this.features) | JSONWriter.Feature.IgnoreNonFieldGetter.mask) != 0) {
                return false;
            }
            throw e;
        }
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public void writeValue(JSONWriter jSONWriter, T t) {
        String strApply = this.function.apply(t);
        if (this.trim && strApply != null) {
            strApply = strApply.trim();
        }
        if (this.symbol && jSONWriter.jsonb) {
            jSONWriter.writeSymbol(strApply);
        } else if (this.raw) {
            jSONWriter.writeRaw(strApply);
        } else {
            jSONWriter.writeString(strApply);
        }
    }
}
