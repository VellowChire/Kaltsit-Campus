package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.JDKUtils;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class FieldReaderBoolValueField<T> extends FieldReader<T> {
    /* JADX WARN: Illegal instructions before constructor call */
    public FieldReaderBoolValueField(String str, int i, long j, String str2, Boolean bool, Field field) {
        Class cls = Boolean.TYPE;
        super(str, cls, cls, i, j, str2, null, bool, null, field);
    }

    @Override // com.alibaba.fastjson2.reader.FieldReader
    public void readFieldValue(JSONReader jSONReader, T t) {
        try {
            this.field.setBoolean(t, jSONReader.readBoolValue());
        } catch (Exception e) {
            throw new JSONException(jSONReader.info("set " + this.fieldName + " error"), e);
        }
    }

    @Override // com.alibaba.fastjson2.reader.FieldReader
    public void accept(T t, Object obj) {
        if (obj == null) {
            if ((this.features & JSONReader.Feature.IgnoreSetNullValue.mask) != 0) {
                return;
            }
            accept((Object) t, false);
        } else {
            if (obj instanceof Boolean) {
                accept(t, ((Boolean) obj).booleanValue());
                return;
            }
            throw new JSONException("set " + this.fieldName + " error, type not support " + obj.getClass());
        }
    }

    public void accept(T t, boolean z) {
        long j = this.fieldOffset;
        if (j != -1) {
            JDKUtils.UNSAFE.putBoolean(t, j, z);
            return;
        }
        try {
            this.field.setBoolean(t, z);
        } catch (Exception e) {
            throw new JSONException("set " + this.fieldName + " error", e);
        }
    }

    @Override // com.alibaba.fastjson2.reader.FieldReader
    public Object readFieldValue(JSONReader jSONReader) {
        return Boolean.valueOf(jSONReader.readBoolValue());
    }
}
