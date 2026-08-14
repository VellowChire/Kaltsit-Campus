package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.JDKUtils;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public class FieldReaderInt32ValueField<T> extends FieldReader<T> {
    public final long fieldOffset;

    public FieldReaderInt32ValueField(String str, Class cls, int i, String str2, Integer num, Field field) {
        super(str, cls, cls, i, 0L, str2, null, num, null, field);
        this.fieldOffset = JDKUtils.UNSAFE.objectFieldOffset(field);
    }

    @Override // com.alibaba.fastjson2.reader.FieldReader
    public void readFieldValue(JSONReader jSONReader, T t) {
        JDKUtils.UNSAFE.putInt(t, this.fieldOffset, jSONReader.readInt32Value());
    }

    @Override // com.alibaba.fastjson2.reader.FieldReader
    public void readFieldValueJSONB(JSONReader jSONReader, T t) {
        accept((Object) t, jSONReader.readInt32Value());
    }

    @Override // com.alibaba.fastjson2.reader.FieldReader
    public void accept(T t, Object obj) {
        JDKUtils.UNSAFE.putInt(t, this.fieldOffset, TypeUtils.toIntValue(obj));
    }

    @Override // com.alibaba.fastjson2.reader.FieldReader
    public Object readFieldValue(JSONReader jSONReader) {
        return Integer.valueOf(jSONReader.readInt32Value());
    }
}
