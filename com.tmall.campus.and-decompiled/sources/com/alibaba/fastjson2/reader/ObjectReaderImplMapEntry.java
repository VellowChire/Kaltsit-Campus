package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectReaderImplMapEntry extends ObjectReaderPrimitive {
    public volatile ObjectReader keyReader;
    public final Type keyType;
    public volatile ObjectReader valueReader;
    public final Type valueType;

    public ObjectReaderImplMapEntry(Type type, Type type2) {
        super(Map.Entry.class);
        this.keyType = type;
        this.valueType = type2;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        Object object;
        Object object2;
        int iStartArray = jSONReader.startArray();
        if (iStartArray != 2) {
            throw new JSONException(jSONReader.info("entryCnt must be 2, but " + iStartArray));
        }
        if (this.keyType == null) {
            object = jSONReader.readAny();
        } else {
            if (this.keyReader == null) {
                this.keyReader = jSONReader.getObjectReader(this.keyType);
            }
            object = this.keyReader.readObject(jSONReader, type, obj, j);
        }
        if (this.valueType == null) {
            object2 = jSONReader.readAny();
        } else {
            if (this.valueReader == null) {
                this.valueReader = jSONReader.getObjectReader(this.valueType);
            }
            object2 = this.valueReader.readObject(jSONReader, type, obj, j);
        }
        return new AbstractMap.SimpleEntry(object, object2);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        Object object;
        jSONReader.nextIfObjectStart();
        Object any = jSONReader.readAny();
        jSONReader.nextIfMatch(':');
        if (this.valueType == null) {
            object = jSONReader.readAny();
        } else {
            if (this.valueReader == null) {
                this.valueReader = jSONReader.getObjectReader(this.valueType);
            }
            object = this.valueReader.readObject(jSONReader, type, obj, j);
        }
        jSONReader.nextIfObjectEnd();
        jSONReader.nextIfComma();
        return new AbstractMap.SimpleEntry(any, object);
    }
}
