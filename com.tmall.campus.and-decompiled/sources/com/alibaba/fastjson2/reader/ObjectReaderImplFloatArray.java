package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.util.Fnv;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectReaderImplFloatArray extends ObjectReaderPrimitive {
    public static final ObjectReaderImplFloatArray INSTANCE = new ObjectReaderImplFloatArray();
    public static final long HASH_TYPE = Fnv.hashCode64("[Float");

    public ObjectReaderImplFloatArray() {
        super(Float[].class);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        if (jSONReader.readIfNull()) {
            return null;
        }
        if (jSONReader.nextIfArrayStart()) {
            Float[] fArr = new Float[16];
            int i = 0;
            while (!jSONReader.nextIfArrayEnd()) {
                if (jSONReader.isEnd()) {
                    throw new JSONException(jSONReader.info("input end"));
                }
                int i2 = i + 1;
                if (i2 - fArr.length > 0) {
                    int length = fArr.length;
                    int i3 = length + (length >> 1);
                    if (i3 - i2 < 0) {
                        i3 = i2;
                    }
                    fArr = (Float[]) Arrays.copyOf(fArr, i3);
                }
                fArr[i] = jSONReader.readFloat();
                i = i2;
            }
            jSONReader.nextIfComma();
            return Arrays.copyOf(fArr, i);
        }
        if (jSONReader.isString()) {
            String string = jSONReader.readString();
            if (string.isEmpty()) {
                return null;
            }
            throw new JSONException(jSONReader.info("not support input " + string));
        }
        throw new JSONException(jSONReader.info("TODO"));
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        if (jSONReader.nextIfMatch((byte) -110) && jSONReader.readTypeHashCode() != HASH_TYPE) {
            throw new JSONException("not support autoType : " + jSONReader.getString());
        }
        int iStartArray = jSONReader.startArray();
        if (iStartArray == -1) {
            return null;
        }
        Float[] fArr = new Float[iStartArray];
        for (int i = 0; i < iStartArray; i++) {
            fArr[i] = jSONReader.readFloat();
        }
        return fArr;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object createInstance(Collection collection) {
        Float fValueOf;
        Float[] fArr = new Float[collection.size()];
        int i = 0;
        for (Object obj : collection) {
            if (obj == null) {
                fValueOf = null;
            } else if (obj instanceof Number) {
                fValueOf = Float.valueOf(((Number) obj).floatValue());
            } else {
                Function typeConvert = JSONFactory.defaultObjectReaderProvider.getTypeConvert(obj.getClass(), Float.class);
                if (typeConvert == null) {
                    throw new JSONException("can not cast to Float " + obj.getClass());
                }
                fValueOf = (Float) typeConvert.apply(obj);
            }
            fArr[i] = fValueOf;
            i++;
        }
        return fArr;
    }
}
