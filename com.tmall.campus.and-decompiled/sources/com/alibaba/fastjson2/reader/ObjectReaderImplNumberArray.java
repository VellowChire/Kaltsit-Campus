package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.function.Function;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectReaderImplNumberArray extends ObjectReaderPrimitive {
    public static final ObjectReaderImplNumberArray INSTANCE = new ObjectReaderImplNumberArray();

    public ObjectReaderImplNumberArray() {
        super(Number[].class);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        if (jSONReader.readIfNull()) {
            return null;
        }
        if (jSONReader.nextIfArrayStart()) {
            Number[] numberArr = new Number[16];
            int i = 0;
            while (!jSONReader.nextIfArrayEnd()) {
                int i2 = i + 1;
                if (i2 - numberArr.length > 0) {
                    int length = numberArr.length;
                    int i3 = length + (length >> 1);
                    if (i3 - i2 < 0) {
                        i3 = i2;
                    }
                    numberArr = (Number[]) Arrays.copyOf(numberArr, i3);
                }
                numberArr[i] = jSONReader.readNumber();
                i = i2;
            }
            jSONReader.nextIfComma();
            return Arrays.copyOf(numberArr, i);
        }
        throw new JSONException(jSONReader.info("TODO"));
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        int iStartArray = jSONReader.startArray();
        if (iStartArray == -1) {
            return null;
        }
        Number[] numberArr = new Number[iStartArray];
        for (int i = 0; i < iStartArray; i++) {
            numberArr[i] = jSONReader.readNumber();
        }
        return numberArr;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object createInstance(Collection collection) {
        Number[] numberArr = new Number[collection.size()];
        int i = 0;
        for (Object objApply : collection) {
            if (objApply != null && !(objApply instanceof Number)) {
                Function typeConvert = JSONFactory.defaultObjectReaderProvider.getTypeConvert(objApply.getClass(), Number.class);
                if (typeConvert == null) {
                    throw new JSONException("can not cast to Number " + objApply.getClass());
                }
                objApply = typeConvert.apply(objApply);
            }
            numberArr[i] = (Number) objApply;
            i++;
        }
        return numberArr;
    }
}
