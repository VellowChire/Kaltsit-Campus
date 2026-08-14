package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.IOUtils;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectReaderImplGenericArray implements ObjectReader {
    public final Class arrayClass;
    public final String arrayClassName;
    public final long arrayClassNameHash;
    public final Type arrayType;
    public final Class<?> componentClass;
    public ObjectReader itemObjectReader;
    public final Type itemType;

    public ObjectReaderImplGenericArray(GenericArrayType genericArrayType) {
        this.arrayType = genericArrayType;
        this.arrayClass = TypeUtils.getClass(genericArrayType);
        Type genericComponentType = genericArrayType.getGenericComponentType();
        this.itemType = genericComponentType;
        Class<?> mapping = TypeUtils.getMapping(genericComponentType);
        this.componentClass = mapping;
        String str = "[" + TypeUtils.getTypeName((Class) mapping);
        this.arrayClassName = str;
        this.arrayClassNameHash = Fnv.hashCode64(str);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        if (jSONReader.nextIfMatch((byte) -110) && jSONReader.readTypeHashCode() != this.arrayClassNameHash) {
            throw new JSONException("not support input typeName " + jSONReader.getString());
        }
        int iStartArray = jSONReader.startArray();
        if (iStartArray > 0 && this.itemObjectReader == null) {
            this.itemObjectReader = jSONReader.context.getObjectReader(this.itemType);
        }
        Object objNewInstance = Array.newInstance(this.componentClass, iStartArray);
        for (int i = 0; i < iStartArray; i++) {
            Array.set(objNewInstance, i, this.itemObjectReader.readJSONBObject(jSONReader, this.itemType, null, 0L));
        }
        return objNewInstance;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        Object string;
        if (this.itemObjectReader == null) {
            this.itemObjectReader = jSONReader.context.getObjectReader(this.itemType);
        }
        if (jSONReader.jsonb) {
            return readJSONBObject(jSONReader, type, obj, 0L);
        }
        if (jSONReader.readIfNull()) {
            return null;
        }
        char cCurrent = jSONReader.current();
        if (cCurrent == '\"') {
            if ((type instanceof GenericArrayType) && ((GenericArrayType) type).getGenericComponentType() == Byte.TYPE) {
                if ((jSONReader.features(j) & JSONReader.Feature.Base64StringAsByteArray.mask) != 0) {
                    return IOUtils.decodeBase64(jSONReader.readString());
                }
                return jSONReader.readBinary();
            }
            if (jSONReader.readString().isEmpty()) {
                return null;
            }
            throw new JSONException(jSONReader.info());
        }
        ArrayList arrayList = new ArrayList();
        if (cCurrent != '[') {
            throw new JSONException(jSONReader.info());
        }
        jSONReader.next();
        while (!jSONReader.nextIfArrayEnd()) {
            ObjectReader objectReader = this.itemObjectReader;
            if (objectReader != null) {
                string = objectReader.readObject(jSONReader, this.itemType, null, 0L);
            } else if (this.itemType == String.class) {
                string = jSONReader.readString();
            } else {
                throw new JSONException(jSONReader.info("TODO : " + this.itemType));
            }
            arrayList.add(string);
            jSONReader.nextIfComma();
        }
        jSONReader.nextIfComma();
        Object objNewInstance = Array.newInstance(this.componentClass, arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            Array.set(objNewInstance, i, arrayList.get(i));
        }
        return objNewInstance;
    }
}
