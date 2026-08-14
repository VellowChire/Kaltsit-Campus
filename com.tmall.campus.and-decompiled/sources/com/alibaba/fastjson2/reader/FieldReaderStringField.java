package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.JDKUtils;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class FieldReaderStringField<T> extends FieldReader<T> {
    public final long fieldOffset;
    public final boolean trim;

    @Override // com.alibaba.fastjson2.reader.FieldReader
    public boolean supportAcceptType(Class cls) {
        return true;
    }

    public FieldReaderStringField(String str, Class cls, int i, long j, String str2, String str3, Field field) {
        super(str, cls, cls, i, j, str2, null, str3, null, field);
        this.trim = "trim".equals(str2) || (j & JSONReader.Feature.TrimString.mask) != 0;
        this.fieldOffset = JDKUtils.UNSAFE.objectFieldOffset(field);
    }

    @Override // com.alibaba.fastjson2.reader.FieldReader
    public void readFieldValue(JSONReader jSONReader, T t) {
        String string = jSONReader.readString();
        if (this.trim && string != null) {
            string = string.trim();
        }
        JDKUtils.UNSAFE.putObject(t, this.fieldOffset, string);
    }

    @Override // com.alibaba.fastjson2.reader.FieldReader
    public void readFieldValueJSONB(JSONReader jSONReader, T t) {
        String string = jSONReader.readString();
        if (this.trim && string != null) {
            string = string.trim();
        }
        accept(t, string);
    }

    @Override // com.alibaba.fastjson2.reader.FieldReader
    public String readFieldValue(JSONReader jSONReader) {
        String string = jSONReader.readString();
        return (!this.trim || string == null) ? string : string.trim();
    }

    @Override // com.alibaba.fastjson2.reader.FieldReader
    public void accept(T t, Object obj) {
        String strTrim;
        if (obj != null && !(obj instanceof String)) {
            strTrim = obj.toString();
        } else {
            strTrim = (String) obj;
        }
        if (this.trim && strTrim != null) {
            strTrim = strTrim.trim();
        }
        JDKUtils.UNSAFE.putObject(t, this.fieldOffset, strTrim);
    }
}
