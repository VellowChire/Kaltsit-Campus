package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectReaderImplNumber extends ObjectReaderPrimitive {
    public static final ObjectReaderImplNumber INSTANCE = new ObjectReaderImplNumber();

    public ObjectReaderImplNumber() {
        super(Number.class);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        return jSONReader.readNumber();
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        return jSONReader.readNumber();
    }
}
