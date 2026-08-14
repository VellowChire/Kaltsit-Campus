package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.JDKUtils;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public final class FieldWriterCharValField<T> extends FieldWriter<T> {
    /* JADX WARN: Illegal instructions before constructor call */
    public FieldWriterCharValField(String str, int i, long j, String str2, String str3, Field field) {
        Class cls = Character.TYPE;
        super(str, i, j, str2, str3, cls, cls, field, null);
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public Object getFieldValue(Object obj) {
        return Character.valueOf(getFieldValueChar(obj));
    }

    public char getFieldValueChar(Object obj) {
        if (obj == null) {
            throw new JSONException("field.get error, " + this.fieldName);
        }
        try {
            long j = this.fieldOffset;
            if (j != -1) {
                return JDKUtils.UNSAFE.getChar(obj, j);
            }
            return this.field.getChar(obj);
        } catch (IllegalAccessException e) {
            e = e;
            throw new JSONException("field.get error, " + this.fieldName, e);
        } catch (IllegalArgumentException e2) {
            e = e2;
            throw new JSONException("field.get error, " + this.fieldName, e);
        }
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public boolean write(JSONWriter jSONWriter, T t) {
        char fieldValueChar = getFieldValueChar(t);
        writeFieldName(jSONWriter);
        jSONWriter.writeChar(fieldValueChar);
        return true;
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public void writeValue(JSONWriter jSONWriter, Object obj) {
        jSONWriter.writeChar(getFieldValueChar(obj));
    }
}
