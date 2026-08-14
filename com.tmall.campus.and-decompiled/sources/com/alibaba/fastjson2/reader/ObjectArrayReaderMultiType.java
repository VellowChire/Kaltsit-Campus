package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.MultiType;
import java.lang.reflect.Type;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectArrayReaderMultiType implements ObjectReader {
    public final ObjectReader[] readers;
    public final Type[] types;

    public ObjectArrayReaderMultiType(MultiType multiType) {
        int size = multiType.size();
        Type[] typeArr = new Type[size];
        for (int i = 0; i < multiType.size(); i++) {
            typeArr[i] = multiType.getType(i);
        }
        this.types = typeArr;
        this.readers = new ObjectReader[size];
    }

    public ObjectReader getObjectReader(JSONReader jSONReader, int i) {
        ObjectReader objectReader = this.readers[i];
        if (objectReader != null) {
            return objectReader;
        }
        ObjectReader objectReader2 = jSONReader.getObjectReader(this.types[i]);
        this.readers[i] = objectReader2;
        return objectReader2;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        Object object;
        if (jSONReader.jsonb) {
            return readJSONBObject(jSONReader, type, obj, 0L);
        }
        if (jSONReader.nextIfNullOrEmptyString()) {
            return null;
        }
        Object[] objArr = new Object[this.types.length];
        if (jSONReader.nextIfArrayStart()) {
            int i = 0;
            while (!jSONReader.nextIfArrayEnd()) {
                if (jSONReader.isReference()) {
                    String reference = jSONReader.readReference();
                    if ("..".equals(reference)) {
                        object = objArr;
                    } else {
                        jSONReader.addResolveTask(objArr, i, JSONPath.m1906of(reference));
                        object = null;
                    }
                } else {
                    object = getObjectReader(jSONReader, i).readObject(jSONReader, this.types[i], Integer.valueOf(i), j);
                }
                objArr[i] = object;
                jSONReader.nextIfComma();
                i++;
            }
            jSONReader.nextIfComma();
            return objArr;
        }
        throw new JSONException(jSONReader.info("TODO"));
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        Object object;
        int iStartArray = jSONReader.startArray();
        if (iStartArray == -1) {
            return null;
        }
        Object[] objArr = new Object[this.types.length];
        for (int i = 0; i < iStartArray; i++) {
            if (jSONReader.isReference()) {
                String reference = jSONReader.readReference();
                if ("..".equals(reference)) {
                    object = objArr;
                } else {
                    jSONReader.addResolveTask(objArr, i, JSONPath.m1906of(reference));
                    object = null;
                }
            } else {
                object = getObjectReader(jSONReader, i).readObject(jSONReader, this.types[i], Integer.valueOf(i), j);
            }
            objArr[i] = object;
        }
        return objArr;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object createInstance(Collection collection) {
        return new Object[this.types.length];
    }
}
