package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.function.BiConsumer;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class FieldReaderList<T, V> extends FieldReaderObject<T> {
    public final long fieldClassHash;
    public final long itemClassHash;

    public FieldReaderList(String str, Type type, Class cls, Type type2, Class cls2, int i, long j, String str2, Locale locale, Object obj, Method method, Field field, BiConsumer biConsumer) {
        super(str, type, cls, i, j, str2, locale, obj, method, field, biConsumer);
        this.itemType = type2;
        this.itemClass = cls2;
        this.itemClassHash = cls2 == null ? 0L : Fnv.hashCode64(cls2.getName());
        this.fieldClassHash = cls != null ? Fnv.hashCode64(TypeUtils.getTypeName(cls)) : 0L;
        if (str2 == null || type2 != Date.class) {
            return;
        }
        this.itemReader = new ObjectReaderImplDate(str2, locale);
    }

    public Collection<V> createList(JSONReader.Context context) {
        Class cls = this.fieldClass;
        if (cls == List.class || cls == Collection.class || cls == ArrayList.class) {
            return new ArrayList();
        }
        return (Collection) getObjectReader(context).createInstance();
    }

    @Override // com.alibaba.fastjson2.reader.FieldReaderObject, com.alibaba.fastjson2.reader.FieldReader
    public void readFieldValue(JSONReader jSONReader, T t) {
        Object object;
        if (jSONReader.jsonb) {
            readFieldValueJSONB(jSONReader, t);
            return;
        }
        Function buildFunction = null;
        if (jSONReader.nextIfNull()) {
            accept((Object) t, (JSONArray) null);
            return;
        }
        JSONReader.Context context = jSONReader.context;
        ObjectReader objectReader = getObjectReader(context);
        ObjectReader objectReader2 = this.initReader;
        if (objectReader2 != null) {
            buildFunction = objectReader2.getBuildFunction();
        } else if (objectReader instanceof ObjectReaderImplList) {
            buildFunction = objectReader.getBuildFunction();
        }
        char cCurrent = jSONReader.current();
        if (cCurrent == '[') {
            ObjectReader itemObjectReader = getItemObjectReader(context);
            Collection<V> collectionCreateList = createList(context);
            jSONReader.next();
            int i = 0;
            while (!jSONReader.nextIfArrayEnd()) {
                if (jSONReader.isReference()) {
                    String reference = jSONReader.readReference();
                    if ("..".equals(reference)) {
                        object = collectionCreateList;
                    } else {
                        addResolveTask(jSONReader, (List) collectionCreateList, i, reference);
                        i++;
                    }
                } else {
                    object = itemObjectReader.readObject(jSONReader, null, null, 0L);
                }
                collectionCreateList.add(object);
                jSONReader.nextIfComma();
                i++;
            }
            if (buildFunction != null) {
                collectionCreateList = (Collection<V>) ((Collection) buildFunction.apply(collectionCreateList));
            }
            accept(t, collectionCreateList);
            jSONReader.nextIfComma();
            return;
        }
        if (cCurrent == '{' && (getItemObjectReader(context) instanceof ObjectReaderBean)) {
            Object object2 = this.itemReader.readObject(jSONReader, null, null, this.features);
            Collection collection = (Collection) objectReader.createInstance(this.features);
            collection.add(object2);
            if (buildFunction != null) {
                collection = (Collection) buildFunction.apply(collection);
            }
            accept(t, collection);
            jSONReader.nextIfComma();
            return;
        }
        accept(t, objectReader.readObject(jSONReader, null, null, this.features));
    }

    @Override // com.alibaba.fastjson2.reader.FieldReaderObject, com.alibaba.fastjson2.reader.FieldReader
    public Object readFieldValue(JSONReader jSONReader) {
        Function typeConvert;
        int i = 0;
        if (jSONReader.jsonb) {
            int iStartArray = jSONReader.startArray();
            Object[] objArr = new Object[iStartArray];
            ObjectReader itemObjectReader = getItemObjectReader(jSONReader.context);
            while (i < iStartArray) {
                objArr[i] = itemObjectReader.readObject(jSONReader, null, null, 0L);
                i++;
            }
            return Arrays.asList(objArr);
        }
        if (jSONReader.current() == '[') {
            JSONReader.Context context = jSONReader.context;
            ObjectReader itemObjectReader2 = getItemObjectReader(context);
            Collection<V> collectionCreateList = createList(context);
            jSONReader.next();
            while (!jSONReader.nextIfArrayEnd()) {
                collectionCreateList.add(itemObjectReader2.readObject(jSONReader, null, null, 0L));
                jSONReader.nextIfComma();
            }
            jSONReader.nextIfComma();
            return collectionCreateList;
        }
        if (jSONReader.isString()) {
            String string = jSONReader.readString();
            Type type = this.itemType;
            if ((type instanceof Class) && Number.class.isAssignableFrom((Class) type) && (typeConvert = jSONReader.context.provider.getTypeConvert(String.class, this.itemType)) != null) {
                Collection<V> collectionCreateList2 = createList(jSONReader.context);
                if (string.indexOf(44) != -1) {
                    String[] strArrSplit = string.split(SymbolExpUtil.SYMBOL_COMMA);
                    int length = strArrSplit.length;
                    while (i < length) {
                        collectionCreateList2.add(typeConvert.apply(strArrSplit[i]));
                        i++;
                    }
                }
                return collectionCreateList2;
            }
        }
        throw new JSONException(jSONReader.info("TODO : " + getClass()));
    }

    public void accept(T t, JSONArray jSONArray) {
        accept((Object) t, (Object) jSONArray);
    }
}
