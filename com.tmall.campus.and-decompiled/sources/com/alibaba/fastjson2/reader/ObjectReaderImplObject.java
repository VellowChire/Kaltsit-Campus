package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.function.Supplier;
import com.alibaba.fastjson2.util.Fnv;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectReaderImplObject extends ObjectReaderPrimitive {
    public static final ObjectReaderImplObject INSTANCE = new ObjectReaderImplObject();

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object createInstance(Collection collection) {
        return collection;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReaderPrimitive, com.alibaba.fastjson2.reader.ObjectReader
    public /* bridge */ /* synthetic */ Class getObjectClass() {
        return super.getObjectClass();
    }

    public ObjectReaderImplObject() {
        super(Object.class);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object createInstance(long j) {
        return new JSONObject();
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object createInstance(Map map, long j) {
        ObjectReaderProvider objectReaderProvider = JSONFactory.defaultObjectReaderProvider;
        Object obj = map.get(getTypeKey());
        if (!(obj instanceof String)) {
            return map;
        }
        String str = (String) obj;
        ObjectReader objectReaderAutoType = (JSONReader.Feature.SupportAutoType.mask & j) != 0 ? autoType(objectReaderProvider, Fnv.hashCode64(str)) : null;
        if (objectReaderAutoType != null || (objectReaderAutoType = objectReaderProvider.getObjectReader(str, getObjectClass(), getFeatures() | j)) != null) {
            return objectReaderAutoType != this ? objectReaderAutoType.createInstance(map, j) : map;
        }
        throw new JSONException("No suitable ObjectReader found for" + str);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0075  */
    @Override // com.alibaba.fastjson2.reader.ObjectReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        long fieldNameHashCode;
        Map map;
        Object fieldName;
        Object string;
        Object objPut;
        String string2;
        ObjectReader objectReaderAutoType;
        Class objectClass;
        Class<?> clsLoadClass;
        if (jSONReader.jsonb) {
            return jSONReader.readAny();
        }
        JSONReader.Context context = jSONReader.context;
        long j2 = context.features | j;
        if (jSONReader.isObject()) {
            jSONReader.nextIfObjectStart();
            String str = null;
            if (jSONReader.isString()) {
                fieldNameHashCode = jSONReader.readFieldNameHashCode();
                if (fieldNameHashCode == 435678704704L) {
                    if (context.isEnabled(JSONReader.Feature.SupportAutoType)) {
                        ObjectReader objectReaderAutoType2 = context.getObjectReaderAutoType(jSONReader.readTypeHashCode());
                        if (objectReaderAutoType2 == null || (objectClass = objectReaderAutoType2.getObjectClass()) == null) {
                            string2 = null;
                            if (objectReaderAutoType2 == null) {
                                string2 = jSONReader.getString();
                                objectReaderAutoType2 = context.getObjectReaderAutoType(string2, null);
                            }
                            objectReaderAutoType = objectReaderAutoType2;
                        } else {
                            ClassLoader classLoader = objectClass.getClassLoader();
                            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
                            if (classLoader != contextClassLoader) {
                                string2 = jSONReader.getString();
                                try {
                                    clsLoadClass = contextClassLoader.loadClass(string2);
                                } catch (ClassNotFoundException unused) {
                                    clsLoadClass = null;
                                }
                                if (!objectClass.equals(clsLoadClass)) {
                                    objectReaderAutoType2 = context.getObjectReader(clsLoadClass);
                                }
                            }
                            if (objectReaderAutoType2 == null) {
                            }
                            objectReaderAutoType = objectReaderAutoType2;
                        }
                    } else {
                        string2 = jSONReader.readString();
                        objectReaderAutoType = context.getObjectReaderAutoType(string2, null);
                        if (objectReaderAutoType == null && jSONReader.context.isEnabled(JSONReader.Feature.ErrorOnNotSupportAutoType)) {
                            throw new JSONException(jSONReader.info("autoType not support : " + string2));
                        }
                    }
                    if (objectReaderAutoType != null) {
                        jSONReader.setTypeRedirect(true);
                        return objectReaderAutoType.readObject(jSONReader, type, obj, j);
                    }
                    str = string2;
                }
            } else {
                fieldNameHashCode = 0;
            }
            Supplier<Map> objectSupplier = jSONReader.context.getObjectSupplier();
            if (objectSupplier != null) {
                map = objectSupplier.get();
            } else if (((context.features | j) & JSONReader.Feature.UseNativeObject.mask) != 0) {
                map = new HashMap();
            } else {
                map = (Map) ObjectReaderImplMap.INSTANCE_OBJECT.createInstance(jSONReader.features(j));
            }
            if (str != null) {
                if (!str.equals("java.util.ImmutableCollections$Map1") && !str.equals("java.util.ImmutableCollections$MapN")) {
                    map.put("@type", str);
                }
                fieldNameHashCode = 0;
            }
            int i = 0;
            while (!jSONReader.nextIfObjectEnd()) {
                if (i == 0 && str == null && fieldNameHashCode != 0) {
                    fieldName = jSONReader.getFieldName();
                } else if (jSONReader.isNumber()) {
                    fieldName = jSONReader.readNumber();
                    jSONReader.nextIfMatch(':');
                } else {
                    fieldName = jSONReader.readFieldName();
                }
                if (fieldName == null) {
                    char cCurrent = jSONReader.current();
                    if (cCurrent == '{' || cCurrent == '[') {
                        fieldName = jSONReader.readAny();
                        if (!jSONReader.nextIfMatch(':')) {
                            throw new JSONException(jSONReader.info("illegal input"));
                        }
                    } else {
                        fieldName = jSONReader.readFieldNameUnquote();
                        if (jSONReader.current() == ':') {
                            jSONReader.next();
                        }
                    }
                }
                Object obj2 = fieldName;
                char cCurrent2 = jSONReader.current();
                if (cCurrent2 == '\"' || cCurrent2 == '\'') {
                    string = jSONReader.readString();
                } else if (cCurrent2 == '+') {
                    string = jSONReader.readNumber();
                } else if (cCurrent2 != 'S') {
                    if (cCurrent2 == '[') {
                        string = jSONReader.readArray();
                    } else if (cCurrent2 == 'f') {
                        string = Boolean.valueOf(jSONReader.readBoolValue());
                    } else if (cCurrent2 == 'n') {
                        string = jSONReader.readNullOrNewDate();
                    } else if (cCurrent2 != 't') {
                        if (cCurrent2 != '{') {
                            if (cCurrent2 != '-' && cCurrent2 != '.') {
                                switch (cCurrent2) {
                                    case '0':
                                    case '1':
                                    case '2':
                                    case '3':
                                    case '4':
                                    case '5':
                                    case '6':
                                    case '7':
                                    case '8':
                                    case '9':
                                        break;
                                    default:
                                        throw new JSONException(jSONReader.info());
                                }
                            }
                            string = jSONReader.readNumber();
                        } else {
                            string = jSONReader.readObject();
                        }
                    }
                } else if (jSONReader.nextIfSet()) {
                    string = jSONReader.read((Class<Object>) HashSet.class);
                } else {
                    throw new JSONException(jSONReader.info());
                }
                if ((string != null || (JSONReader.Feature.IgnoreNullPropertyValue.mask & j2) == 0) && (objPut = map.put(obj2, string)) != null && (JSONReader.Feature.DuplicateKeyValueAsArray.mask & j2) != 0) {
                    if (objPut instanceof Collection) {
                        ((Collection) objPut).add(string);
                        map.put(obj2, objPut);
                    } else {
                        map.put(obj2, JSONArray.m1891of(objPut, string));
                    }
                }
                i++;
            }
            jSONReader.nextIfComma();
            return map;
        }
        char cCurrent3 = jSONReader.current();
        if (cCurrent3 == '/') {
            jSONReader.skipComment();
            cCurrent3 = jSONReader.current();
        }
        if (cCurrent3 != '\"' && cCurrent3 != '\'') {
            if (cCurrent3 != '+') {
                if (cCurrent3 == 'S') {
                    if (jSONReader.nextIfSet()) {
                        HashSet hashSet = new HashSet();
                        jSONReader.read(hashSet);
                        return hashSet;
                    }
                    throw new JSONException(jSONReader.info());
                }
                if (cCurrent3 == '[') {
                    return jSONReader.readArray();
                }
                if (cCurrent3 != 'f') {
                    if (cCurrent3 == 'n') {
                        return jSONReader.readNullOrNewDate();
                    }
                    if (cCurrent3 != 't') {
                        if (cCurrent3 != '-' && cCurrent3 != '.') {
                            switch (cCurrent3) {
                                case '0':
                                case '1':
                                case '2':
                                case '3':
                                case '4':
                                case '5':
                                case '6':
                                case '7':
                                case '8':
                                case '9':
                                    break;
                                default:
                                    throw new JSONException(jSONReader.info());
                            }
                        }
                    }
                }
                return Boolean.valueOf(jSONReader.readBoolValue());
            }
            return jSONReader.readNumber();
        }
        return jSONReader.readString();
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        ObjectReader objectReaderCheckAutoType;
        byte type2 = jSONReader.getType();
        if (type2 >= 73 && type2 <= 125) {
            return jSONReader.readString();
        }
        if (type2 == -110 && (objectReaderCheckAutoType = jSONReader.checkAutoType(Object.class, 0L, j)) != null) {
            return objectReaderCheckAutoType.readJSONBObject(jSONReader, type, obj, j);
        }
        if (type2 == -81) {
            jSONReader.next();
            return null;
        }
        return jSONReader.readAny();
    }
}
