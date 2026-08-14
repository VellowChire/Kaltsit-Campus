package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.Fnv;
import java.lang.reflect.Type;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectReaderImplBoolValueArray extends ObjectReaderPrimitive {
    public static final ObjectReaderImplBoolValueArray INSTANCE = new ObjectReaderImplBoolValueArray();
    public static final long TYPE_HASH = Fnv.hashCode64("[Z");

    public ObjectReaderImplBoolValueArray() {
        super(boolean[].class);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        if (jSONReader.readIfNull()) {
            return null;
        }
        if (jSONReader.nextIfArrayStart()) {
            boolean[] zArrCopyOf = new boolean[16];
            int i = 0;
            while (!jSONReader.nextIfArrayEnd()) {
                int i2 = i + 1;
                if (i2 - zArrCopyOf.length > 0) {
                    int length = zArrCopyOf.length;
                    int i3 = length + (length >> 1);
                    if (i3 - i2 < 0) {
                        i3 = i2;
                    }
                    zArrCopyOf = Arrays.copyOf(zArrCopyOf, i3);
                }
                zArrCopyOf[i] = jSONReader.readBoolValue();
                i = i2;
            }
            jSONReader.nextIfComma();
            return Arrays.copyOf(zArrCopyOf, i);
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
        if (jSONReader.nextIfMatch((byte) -110) && jSONReader.readTypeHashCode() != TYPE_HASH) {
            throw new JSONException("not support autoType : " + jSONReader.getString());
        }
        int iStartArray = jSONReader.startArray();
        if (iStartArray == -1) {
            return null;
        }
        boolean[] zArr = new boolean[iStartArray];
        for (int i = 0; i < iStartArray; i++) {
            zArr[i] = jSONReader.readBoolValue();
        }
        return zArr;
    }
}
