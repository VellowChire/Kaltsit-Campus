package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectArrayTypedReader extends ObjectReaderPrimitive {
    public final Class componentClass;
    public final long componentClassHash;
    public final Class componentType;
    public final String typeName;
    public final long typeNameHashCode;

    public ObjectArrayTypedReader(Class cls) {
        super(cls);
        Class<?> componentType = cls.getComponentType();
        this.componentType = componentType;
        String typeName = TypeUtils.getTypeName((Class) componentType);
        this.componentClassHash = Fnv.hashCode64(typeName);
        String str = '[' + typeName;
        this.typeName = str;
        this.typeNameHashCode = Fnv.hashCode64(str);
        this.componentClass = TypeUtils.getClass(componentType);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        if (jSONReader.jsonb) {
            return readJSONBObject(jSONReader, type, obj, 0L);
        }
        if (jSONReader.readIfNull()) {
            return null;
        }
        if (jSONReader.nextIfArrayStart()) {
            Object[] objArrCopyOf = (Object[]) Array.newInstance((Class<?>) this.componentType, 16);
            int i = 0;
            while (!jSONReader.nextIfArrayEnd()) {
                int i2 = i + 1;
                if (i2 - objArrCopyOf.length > 0) {
                    int length = objArrCopyOf.length;
                    int i3 = length + (length >> 1);
                    if (i3 - i2 < 0) {
                        i3 = i2;
                    }
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                }
                objArrCopyOf[i] = jSONReader.read(this.componentType);
                jSONReader.nextIfComma();
                i = i2;
            }
            jSONReader.nextIfComma();
            return Arrays.copyOf(objArrCopyOf, i);
        }
        if (jSONReader.current() == '\"' && jSONReader.readString().isEmpty()) {
            return null;
        }
        throw new JSONException(jSONReader.info("TODO"));
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        Object jSONBObject;
        if (jSONReader.getType() == -110) {
            jSONReader.next();
            long typeHashCode = jSONReader.readTypeHashCode();
            if (typeHashCode != 20315 && typeHashCode != this.typeNameHashCode) {
                if (jSONReader.isSupportAutoType(j)) {
                    ObjectReader objectReaderAutoType = jSONReader.getObjectReaderAutoType(typeHashCode, this.objectClass, j);
                    if (objectReaderAutoType == null) {
                        throw new JSONException(jSONReader.info("auotype not support : " + jSONReader.getString()));
                    }
                    return objectReaderAutoType.readObject(jSONReader, type, obj, j);
                }
                throw new JSONException(jSONReader.info("not support autotype : " + jSONReader.getString()));
            }
        }
        int iStartArray = jSONReader.startArray();
        if (iStartArray == -1) {
            return null;
        }
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) this.componentClass, iStartArray);
        for (int i = 0; i < iStartArray; i++) {
            if (jSONReader.isReference()) {
                String reference = jSONReader.readReference();
                if ("..".equals(reference)) {
                    jSONBObject = objArr;
                } else {
                    jSONReader.addResolveTask(objArr, i, JSONPath.m1906of(reference));
                    jSONBObject = null;
                }
            } else {
                ObjectReader objectReaderCheckAutoType = jSONReader.checkAutoType(this.componentClass, this.componentClassHash, j);
                if (objectReaderCheckAutoType != null) {
                    jSONBObject = objectReaderCheckAutoType.readJSONBObject(jSONReader, null, null, j);
                } else {
                    jSONBObject = jSONReader.read((Class<Object>) this.componentType);
                }
            }
            objArr[i] = jSONBObject;
        }
        return objArr;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object createInstance(Collection collection) {
        Class<?> cls;
        Class<?> cls2;
        Function typeConvert;
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) this.componentClass, collection.size());
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            if (next != null && (cls = next.getClass()) != (cls2 = this.componentType) && (typeConvert = JSONFactory.defaultObjectReaderProvider.getTypeConvert(cls, cls2)) != null) {
                next = typeConvert.apply(next);
            }
            if (!this.componentType.isInstance(next)) {
                ObjectReader objectReader = JSONFactory.defaultObjectReaderProvider.getObjectReader(this.componentType);
                if (next instanceof Map) {
                    next = objectReader.createInstance((Map) next, new JSONReader.Feature[0]);
                } else if (next instanceof Collection) {
                    next = objectReader.createInstance((Collection) next);
                } else if (next instanceof Object[]) {
                    next = objectReader.createInstance(JSONArray.m1893of((Object[]) next));
                } else if (next != null) {
                    Class<?> cls3 = next.getClass();
                    if (cls3.isArray()) {
                        int length = Array.getLength(next);
                        JSONArray jSONArray = new JSONArray(length);
                        for (int i2 = 0; i2 < length; i2++) {
                            jSONArray.add(Array.get(next, i2));
                        }
                        next = objectReader.createInstance(jSONArray);
                    } else {
                        throw new JSONException("component type not match, expect " + this.componentType.getName() + ", but " + cls3);
                    }
                } else {
                    continue;
                }
            }
            objArr[i] = next;
            i++;
        }
        return objArr;
    }
}
