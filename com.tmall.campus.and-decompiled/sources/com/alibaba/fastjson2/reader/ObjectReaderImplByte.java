package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.Fnv;
import com.varbto.utils.api.UtilConst;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectReaderImplByte extends ObjectReaderPrimitive<Byte> {
    public static final ObjectReaderImplByte INSTANCE = new ObjectReaderImplByte();
    public static final long HASH_TYPE = Fnv.hashCode64(UtilConst.CRASH_CAT_B);

    @Override // com.alibaba.fastjson2.reader.ObjectReaderPrimitive, com.alibaba.fastjson2.reader.ObjectReader
    public /* bridge */ /* synthetic */ Class getObjectClass() {
        return super.getObjectClass();
    }

    public ObjectReaderImplByte() {
        super(Byte.class);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Byte readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        Integer int32 = jSONReader.readInt32();
        if (int32 == null) {
            return null;
        }
        return Byte.valueOf(int32.byteValue());
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Byte readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        Integer int32 = jSONReader.readInt32();
        if (int32 == null) {
            return null;
        }
        return Byte.valueOf(int32.byteValue());
    }
}
