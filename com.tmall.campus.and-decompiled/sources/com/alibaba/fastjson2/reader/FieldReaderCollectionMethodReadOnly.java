package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class FieldReaderCollectionMethodReadOnly<T> extends FieldReaderObject<T> {
    @Override // com.alibaba.fastjson2.reader.FieldReader
    public boolean isReadOnly() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FieldReaderCollectionMethodReadOnly(String str, Type type, Class cls, int i, long j, String str2, Method method, Field field) {
        Type type2;
        super(str, type, cls, i, j, str2, null, null, method, field, null);
        if (type instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            type2 = actualTypeArguments.length > 0 ? actualTypeArguments[0] : null;
        }
        this.itemType = type2;
    }

    @Override // com.alibaba.fastjson2.reader.FieldReaderObject, com.alibaba.fastjson2.reader.FieldReader
    public void accept(T t, Object obj) {
        if (obj == null) {
            return;
        }
        try {
            Collection collection = (Collection) this.method.invoke(t, new Object[0]);
            if (collection == Collections.EMPTY_LIST || collection == Collections.EMPTY_SET || collection == null || collection.equals(obj)) {
                return;
            }
            String name = collection.getClass().getName();
            if ("java.util.Collections$UnmodifiableRandomAccessList".equals(name) || "java.util.Arrays$ArrayList".equals(name) || "java.util.Collections$SingletonList".equals(name) || obj == collection) {
                return;
            }
            for (Object objCreateInstance : (Collection) obj) {
                if (objCreateInstance == null) {
                    collection.add(objCreateInstance);
                } else {
                    if (objCreateInstance instanceof Map) {
                        Type type = this.itemType;
                        if ((type instanceof Class) && !((Class) type).isAssignableFrom(objCreateInstance.getClass())) {
                            if (this.itemReader == null) {
                                this.itemReader = JSONFactory.defaultObjectReaderProvider.getObjectReader(this.itemType);
                            }
                            objCreateInstance = this.itemReader.createInstance((Map) objCreateInstance, 0L);
                        }
                    }
                    collection.add(objCreateInstance);
                }
            }
        } catch (Exception e) {
            throw new JSONException("set " + this.fieldName + " error", e);
        }
    }

    @Override // com.alibaba.fastjson2.reader.FieldReaderObject, com.alibaba.fastjson2.reader.FieldReader
    public void readFieldValue(JSONReader jSONReader, T t) {
        Object object;
        if (this.initReader == null) {
            this.initReader = jSONReader.context.getObjectReader(this.fieldType);
        }
        if (jSONReader.jsonb) {
            object = this.initReader.readJSONBObject(jSONReader, this.fieldType, this.fieldName, 0L);
        } else {
            object = this.initReader.readObject(jSONReader, this.fieldType, this.fieldName, 0L);
        }
        accept(t, object);
    }
}
