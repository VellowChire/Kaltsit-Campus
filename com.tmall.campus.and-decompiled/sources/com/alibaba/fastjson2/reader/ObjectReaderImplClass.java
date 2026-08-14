package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectReaderImplClass extends ObjectReaderPrimitive {
    public static final ObjectReaderImplClass INSTANCE = new ObjectReaderImplClass();
    public static final long TYPE_HASH = Fnv.hashCode64("java.lang.Class");

    public ObjectReaderImplClass() {
        super(Class.class);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        if (jSONReader.nextIfMatch((byte) -110) && jSONReader.readTypeHashCode() != TYPE_HASH) {
            throw new JSONException(jSONReader.info("not support autoType : " + jSONReader.getString()));
        }
        return readObject(jSONReader, type, obj, j);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        long valueHashCode = jSONReader.readValueHashCode();
        JSONReader.Context context = jSONReader.context;
        JSONReader.AutoTypeBeforeHandler contextAutoTypeBeforeHandler = context.getContextAutoTypeBeforeHandler();
        if (contextAutoTypeBeforeHandler != null) {
            Class<?> clsApply = contextAutoTypeBeforeHandler.apply(valueHashCode, Class.class, j);
            if (clsApply == null) {
                clsApply = contextAutoTypeBeforeHandler.apply(jSONReader.getString(), Class.class, j);
            }
            if (clsApply != null) {
                return clsApply;
            }
        }
        String string = jSONReader.getString();
        if (((j | context.features) & JSONReader.Feature.SupportClassForName.mask) == 0) {
            throw new JSONException(jSONReader.info("not support ClassForName : " + string + ", you can config 'JSONReader.Feature.SupportClassForName'"));
        }
        Class mapping = TypeUtils.getMapping(string);
        if (mapping != null) {
            return mapping;
        }
        Class<?> clsCheckAutoType = context.provider.checkAutoType(string, null, JSONReader.Feature.SupportAutoType.mask);
        if (clsCheckAutoType != null) {
            return clsCheckAutoType;
        }
        throw new JSONException(jSONReader.info("class not found " + string));
    }
}
