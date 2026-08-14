package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectReaderImplMapString extends ObjectReaderImplMapTyped {
    public ObjectReaderImplMapString(Class cls, Class cls2, long j) {
        super(cls, cls2, null, String.class, j, null);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReaderImplMapTyped, com.alibaba.fastjson2.reader.ObjectReader
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        Map map;
        Object objPut;
        if (jSONReader.jsonb) {
            return readJSONBObject(jSONReader, type, obj, j);
        }
        if (!jSONReader.nextIfObjectStart()) {
            if (jSONReader.current() == '[') {
                jSONReader.next();
                if (jSONReader.current() == '{') {
                    Object object = readObject(jSONReader, String.class, obj, j);
                    if (jSONReader.nextIfArrayEnd()) {
                        jSONReader.nextIfComma();
                        return object;
                    }
                }
                throw new JSONException(jSONReader.info("expect '{', but '['"));
            }
            if (jSONReader.nextIfNullOrEmptyString()) {
                return null;
            }
        }
        long j2 = jSONReader.context.features | j;
        if (this.instanceType == HashMap.class) {
            map = new HashMap();
        } else {
            map = (Map) createInstance(j2);
        }
        int i = 0;
        while (!jSONReader.nextIfObjectEnd()) {
            String fieldName = jSONReader.readFieldName();
            String string = jSONReader.readString();
            if ((i != 0 || (JSONReader.Feature.SupportAutoType.mask & j2) == 0 || !fieldName.equals(getTypeKey())) && ((string != null || (JSONReader.Feature.IgnoreNullPropertyValue.mask & j2) == 0) && (objPut = map.put(fieldName, string)) != null && (JSONReader.Feature.DuplicateKeyValueAsArray.mask & j2) != 0)) {
                if (objPut instanceof Collection) {
                    ((Collection) objPut).add(string);
                    map.put(fieldName, objPut);
                } else {
                    map.put(fieldName, JSONArray.m1891of(objPut, (Object) string));
                }
            }
            i++;
        }
        jSONReader.nextIfComma();
        return map;
    }
}
