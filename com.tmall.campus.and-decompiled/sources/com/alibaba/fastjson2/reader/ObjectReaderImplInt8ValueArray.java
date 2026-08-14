package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.IOUtils;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectReaderImplInt8ValueArray extends ObjectReaderPrimitive {
    public final Function<byte[], Object> builder;
    public final long features;
    public final String format;
    public static final ObjectReaderImplInt8ValueArray INSTANCE = new ObjectReaderImplInt8ValueArray(null);
    public static final long HASH_TYPE = Fnv.hashCode64("[B");

    public ObjectReaderImplInt8ValueArray(String str) {
        super(byte[].class);
        this.format = str;
        this.builder = null;
        this.features = 0L;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        byte[] binary;
        if (jSONReader.readIfNull()) {
            return null;
        }
        if (jSONReader.nextIfArrayStart()) {
            byte[] bArrCopyOf = new byte[16];
            int i = 0;
            while (!jSONReader.nextIfArrayEnd()) {
                if (jSONReader.isEnd()) {
                    throw new JSONException(jSONReader.info("input end"));
                }
                int i2 = i + 1;
                if (i2 - bArrCopyOf.length > 0) {
                    int length = bArrCopyOf.length;
                    int i3 = length + (length >> 1);
                    if (i3 - i2 < 0) {
                        i3 = i2;
                    }
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, i3);
                }
                bArrCopyOf[i] = (byte) jSONReader.readInt32Value();
                i = i2;
            }
            jSONReader.nextIfComma();
            byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, i);
            Function<byte[], Object> function = this.builder;
            return function != null ? function.apply(bArrCopyOf2) : bArrCopyOf2;
        }
        if (jSONReader.isString()) {
            if ((jSONReader.features(this.features | j) & JSONReader.Feature.Base64StringAsByteArray.mask) != 0) {
                binary = IOUtils.decodeBase64(jSONReader.readString());
            } else {
                binary = jSONReader.readBinary();
            }
            Function<byte[], Object> function2 = this.builder;
            return function2 != null ? function2.apply(binary) : binary;
        }
        throw new JSONException(jSONReader.info("TODO"));
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        byte[] bArrDecodeBase64;
        if (jSONReader.nextIfMatch((byte) -110)) {
            long typeHashCode = jSONReader.readTypeHashCode();
            if (typeHashCode != HASH_TYPE && typeHashCode != ObjectReaderImplInt8Array.HASH_TYPE) {
                throw new JSONException("not support autoType : " + jSONReader.getString());
            }
        }
        if (jSONReader.isBinary()) {
            bArrDecodeBase64 = jSONReader.readBinary();
        } else if (jSONReader.isString()) {
            bArrDecodeBase64 = IOUtils.decodeBase64(jSONReader.readString());
        } else {
            int iStartArray = jSONReader.startArray();
            if (iStartArray == -1) {
                return null;
            }
            byte[] bArr = new byte[iStartArray];
            for (int i = 0; i < iStartArray; i++) {
                bArr[i] = (byte) jSONReader.readInt32Value();
            }
            bArrDecodeBase64 = bArr;
        }
        Function<byte[], Object> function = this.builder;
        return function != null ? function.apply(bArrDecodeBase64) : bArrDecodeBase64;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object createInstance(Collection collection) {
        byte bByteValue;
        byte[] bArr = new byte[collection.size()];
        int i = 0;
        for (Object obj : collection) {
            if (obj == null) {
                bByteValue = 0;
            } else if (obj instanceof Number) {
                bByteValue = ((Number) obj).byteValue();
            } else {
                Function typeConvert = JSONFactory.defaultObjectReaderProvider.getTypeConvert(obj.getClass(), Byte.TYPE);
                if (typeConvert == null) {
                    throw new JSONException("can not cast to byte " + obj.getClass());
                }
                bByteValue = ((Byte) typeConvert.apply(obj)).byteValue();
            }
            bArr[i] = bByteValue;
            i++;
        }
        Function<byte[], Object> function = this.builder;
        return function != null ? function.apply(bArr) : bArr;
    }
}
