package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class FieldWriterStringField<T> extends FieldWriter<T> {
    public FieldWriterStringField(String str, int i, long j, String str2, String str3, Field field) {
        super(str, i, j, str2, str3, String.class, String.class, field, null);
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public boolean write(JSONWriter jSONWriter, T t) {
        String strTrim = (String) getFieldValue(t);
        if (strTrim == null) {
            long features = this.features | jSONWriter.getFeatures();
            long j = JSONWriter.Feature.WriteNulls.mask;
            long j2 = JSONWriter.Feature.NullAsDefaultValue.mask;
            long j3 = JSONWriter.Feature.WriteNullStringAsEmpty.mask;
            if (((j | j2 | j3) & features) == 0 || (JSONWriter.Feature.NotWriteDefaultValue.mask & features) != 0) {
                return false;
            }
            if ((features & (j2 | j3)) != 0) {
                writeFieldName(jSONWriter);
                jSONWriter.writeString("");
                return true;
            }
        }
        if (this.trim && strTrim != null) {
            strTrim = strTrim.trim();
        }
        writeFieldName(jSONWriter);
        if (this.symbol && jSONWriter.jsonb) {
            jSONWriter.writeSymbol(strTrim);
        } else if (this.raw) {
            jSONWriter.writeRaw(strTrim);
        } else {
            jSONWriter.writeString(strTrim);
        }
        return true;
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public void writeValue(JSONWriter jSONWriter, T t) {
        String strTrim = (String) getFieldValue(t);
        if (strTrim == null) {
            jSONWriter.writeNull();
            return;
        }
        if (this.trim) {
            strTrim = strTrim.trim();
        }
        if (this.raw) {
            jSONWriter.writeRaw(strTrim);
        } else {
            jSONWriter.writeString(strTrim);
        }
    }
}
