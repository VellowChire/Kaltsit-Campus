package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.Fnv;
import java.lang.reflect.Type;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class FieldReaderObjectParam<T> extends FieldReaderObject<T> {
    public final String paramName;
    public final long paramNameHash;

    @Override // com.alibaba.fastjson2.reader.FieldReaderObject, com.alibaba.fastjson2.reader.FieldReader
    public void accept(T t, Object obj) {
    }

    public FieldReaderObjectParam(String str, Type type, Class cls, String str2, int i, long j, String str3, Locale locale, Object obj) {
        super(str, type, cls, i, j, str3, locale, obj, null, null, null);
        this.paramName = str2;
        this.paramNameHash = Fnv.hashCode64(str2);
    }

    @Override // com.alibaba.fastjson2.reader.FieldReaderObject, com.alibaba.fastjson2.reader.FieldReader
    public void readFieldValue(JSONReader jSONReader, T t) {
        throw new JSONException("UnsupportedOperationException");
    }
}
