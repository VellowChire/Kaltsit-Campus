package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.function.Function;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectReaderImplListStr implements ObjectReader {
    public final Class instanceType;
    public final Class listType;

    public ObjectReaderImplListStr(Class cls, Class cls2) {
        this.listType = cls;
        this.instanceType = cls2;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object createInstance(long j) {
        Class cls = this.instanceType;
        if (cls == ArrayList.class) {
            return new ArrayList();
        }
        if (cls == LinkedList.class) {
            return new LinkedList();
        }
        try {
            return cls.newInstance();
        } catch (IllegalAccessException | InstantiationException unused) {
            throw new JSONException("create list error, type " + this.instanceType);
        }
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object createInstance(Collection collection) {
        if (this.listType.isInstance(collection)) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof String)) {
                }
            }
            return collection;
        }
        Collection collection2 = (Collection) createInstance(0L);
        for (Object obj : collection) {
            if (obj == null || (obj instanceof String)) {
                collection2.add(obj);
            } else {
                collection2.add(JSON.toJSONString(obj));
            }
        }
        return collection2;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Class getObjectClass() {
        return this.listType;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        Collection collection;
        JSONArray jSONArray;
        ArrayList arrayList;
        Class objectClass = this.instanceType;
        Function objectReaderImplList$$ExternalSyntheticLambda2 = null;
        if (jSONReader.nextIfNull()) {
            return null;
        }
        ObjectReader objectReaderCheckAutoType = jSONReader.checkAutoType(this.listType, 0L, j);
        if (objectReaderCheckAutoType != null) {
            objectClass = objectReaderCheckAutoType.getObjectClass();
        }
        int i = 0;
        if (objectClass == ObjectReaderImplList.CLASS_ARRAYS_LIST) {
            int iStartArray = jSONReader.startArray();
            String[] strArr = new String[iStartArray];
            while (i < iStartArray) {
                strArr[i] = jSONReader.readString();
                i++;
            }
            return Arrays.asList(strArr);
        }
        int iStartArray2 = jSONReader.startArray();
        if (objectClass == ArrayList.class) {
            if (iStartArray2 > 0) {
                collection = arrayList;
                arrayList = new ArrayList(iStartArray2);
            } else {
                collection = arrayList;
                arrayList = new ArrayList();
            }
        } else if (objectClass == JSONArray.class) {
            if (iStartArray2 > 0) {
                collection = jSONArray;
                jSONArray = new JSONArray(iStartArray2);
            } else {
                collection = jSONArray;
                jSONArray = new JSONArray();
            }
        } else if (objectClass == ObjectReaderImplList.CLASS_UNMODIFIABLE_COLLECTION) {
            ArrayList arrayList2 = new ArrayList();
            objectReaderImplList$$ExternalSyntheticLambda2 = new ObjectReaderImplList$$ExternalSyntheticLambda0();
            collection = arrayList2;
        } else if (objectClass == ObjectReaderImplList.CLASS_UNMODIFIABLE_LIST) {
            ArrayList arrayList3 = new ArrayList();
            objectReaderImplList$$ExternalSyntheticLambda2 = new ObjectReaderImplList$$ExternalSyntheticLambda1();
            collection = arrayList3;
        } else if (objectClass == ObjectReaderImplList.CLASS_UNMODIFIABLE_SET) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            objectReaderImplList$$ExternalSyntheticLambda2 = new ObjectReaderImplList$$ExternalSyntheticLambda2();
            collection = linkedHashSet;
        } else if (objectClass == ObjectReaderImplList.CLASS_SINGLETON) {
            ArrayList arrayList4 = new ArrayList();
            objectReaderImplList$$ExternalSyntheticLambda2 = new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderImplListStr$$ExternalSyntheticLambda0
                @Override // com.alibaba.fastjson2.function.Function
                public final Object apply(Object obj2) {
                    return ObjectReaderImplListStr.lambda$readJSONBObject$0((Collection) obj2);
                }
            };
            collection = arrayList4;
        } else if (objectClass == ObjectReaderImplList.CLASS_SINGLETON_LIST) {
            ArrayList arrayList5 = new ArrayList();
            objectReaderImplList$$ExternalSyntheticLambda2 = new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderImplListStr$$ExternalSyntheticLambda1
                @Override // com.alibaba.fastjson2.function.Function
                public final Object apply(Object obj2) {
                    return ObjectReaderImplListStr.lambda$readJSONBObject$1((Collection) obj2);
                }
            };
            collection = arrayList5;
        } else if (objectClass != null && objectClass != this.listType) {
            try {
                collection = (Collection) objectClass.newInstance();
            } catch (IllegalAccessException | InstantiationException e) {
                throw new JSONException(jSONReader.info("create instance error " + objectClass), e);
            }
        } else {
            collection = (Collection) createInstance(j | jSONReader.context.features);
        }
        while (i < iStartArray2) {
            collection.add(jSONReader.readString());
            i++;
        }
        return objectReaderImplList$$ExternalSyntheticLambda2 != null ? (Collection) objectReaderImplList$$ExternalSyntheticLambda2.apply(collection) : collection;
    }

    public static /* synthetic */ Collection lambda$readJSONBObject$0(Collection collection) {
        return Collections.singleton(collection.iterator().next());
    }

    public static /* synthetic */ Collection lambda$readJSONBObject$1(Collection collection) {
        return Collections.singletonList(collection.iterator().next());
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        Collection hashSet;
        if (jSONReader.jsonb) {
            return readJSONBObject(jSONReader, type, obj, 0L);
        }
        if (jSONReader.readIfNull()) {
            return null;
        }
        if (jSONReader.nextIfSet()) {
            hashSet = new HashSet();
        } else {
            hashSet = (Collection) createInstance(jSONReader.context.features | j);
        }
        char cCurrent = jSONReader.current();
        if (cCurrent == '[') {
            jSONReader.next();
            while (!jSONReader.nextIfArrayEnd()) {
                hashSet.add(jSONReader.readString());
            }
        } else if (cCurrent == '\"' || cCurrent == '\'' || cCurrent == '{') {
            String string = jSONReader.readString();
            if (!string.isEmpty()) {
                hashSet.add(string);
            }
        } else {
            throw new JSONException(jSONReader.info());
        }
        jSONReader.nextIfComma();
        return hashSet;
    }
}
