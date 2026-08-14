package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.codec.FieldInfo;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.Fnv;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectReaderException<T> extends ObjectReaderAdapter<T> {
    public final Constructor constructorCause;
    public final Constructor constructorDefault;
    public final Constructor constructorMessage;
    public final Constructor constructorMessageCause;
    public final List<String[]> constructorParameters;
    public final List<Constructor> constructors;
    public final FieldReader fieldReaderStackTrace;
    public static final long HASH_TYPE = Fnv.hashCode64("@type");
    public static final long HASH_MESSAGE = Fnv.hashCode64("message");
    public static final long HASH_DETAIL_MESSAGE = Fnv.hashCode64("detailMessage");
    public static final long HASH_LOCALIZED_MESSAGE = Fnv.hashCode64("localizedMessage");
    public static final long HASH_CAUSE = Fnv.hashCode64("cause");
    public static final long HASH_STACKTRACE = Fnv.hashCode64("stackTrace");
    public static final long HASH_SUPPRESSED_EXCEPTIONS = Fnv.hashCode64("suppressedExceptions");

    public ObjectReaderException(Class<T> cls, List<Constructor> list, FieldReader... fieldReaderArr) {
        int i;
        String[] strArrLookupParameterNames;
        super(cls, null, cls.getName(), 0L, null, null, fieldReaderArr);
        this.constructors = list;
        Iterator<Constructor> it = list.iterator();
        Constructor constructor = null;
        Constructor constructor2 = null;
        Constructor constructor3 = null;
        Constructor constructor4 = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Constructor next = it.next();
            if (next != null && constructor3 == null) {
                int length = next.getParameterTypes().length;
                if (length == 0) {
                    constructor = next;
                } else {
                    Class<?>[] parameterTypes = next.getParameterTypes();
                    Class<?> cls2 = parameterTypes[0];
                    if (length == 1) {
                        if (cls2 == String.class) {
                            constructor2 = next;
                        } else if (Throwable.class.isAssignableFrom(cls2)) {
                            constructor4 = next;
                        }
                    }
                    if (length == 2 && cls2 == String.class && Throwable.class.isAssignableFrom(parameterTypes[1])) {
                        constructor3 = next;
                    }
                }
            }
        }
        this.constructorDefault = constructor;
        this.constructorMessage = constructor2;
        this.constructorMessageCause = constructor3;
        this.constructorCause = constructor4;
        Collections.sort(list, new Comparator() { // from class: com.alibaba.fastjson2.reader.ObjectReaderException$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ObjectReaderException.lambda$new$0((Constructor) obj, (Constructor) obj2);
            }
        });
        this.constructorParameters = new ArrayList(list.size());
        for (Constructor constructor5 : list) {
            Class<?>[] parameterTypes2 = constructor5.getParameterTypes();
            if (parameterTypes2.length > 0) {
                strArrLookupParameterNames = BeanUtils.lookupParameterNames(constructor5);
                FieldInfo fieldInfo = new FieldInfo();
                Annotation[][] parameterAnnotations = constructor5.getParameterAnnotations();
                for (int i2 = 0; i2 < parameterTypes2.length && i2 < strArrLookupParameterNames.length; i2++) {
                    fieldInfo.init();
                    JSONFactory.defaultObjectReaderProvider.getFieldInfo(fieldInfo, cls, constructor5, i2, parameterAnnotations);
                    String str = fieldInfo.fieldName;
                    if (str != null) {
                        strArrLookupParameterNames[i2] = str;
                    }
                }
            } else {
                strArrLookupParameterNames = null;
            }
            this.constructorParameters.add(strArrLookupParameterNames);
        }
        FieldReader fieldReader = null;
        for (FieldReader fieldReader2 : fieldReaderArr) {
            if ("stackTrace".equals(fieldReader2.fieldName) && fieldReader2.fieldClass == StackTraceElement[].class) {
                fieldReader = fieldReader2;
            }
        }
        this.fieldReaderStackTrace = fieldReader;
    }

    public static /* synthetic */ int lambda$new$0(Constructor constructor, Constructor constructor2) {
        int length = constructor.getParameterTypes().length;
        int length2 = constructor2.getParameterTypes().length;
        if (length < length2) {
            return 1;
        }
        return length > length2 ? -1 : 0;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReaderBean, com.alibaba.fastjson2.reader.ObjectReader
    public T readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        Object obj2;
        String fieldName;
        Object any;
        String string = null;
        if (!jSONReader.nextIfObjectStart() && jSONReader.nextIfNullOrEmptyString()) {
            return null;
        }
        Throwable th = null;
        HashMap map = null;
        HashMap map2 = null;
        StackTraceElement[] stackTraceElementArr = null;
        String reference = null;
        int i = 0;
        while (!jSONReader.nextIfObjectEnd()) {
            long fieldNameHashCode = jSONReader.readFieldNameHashCode();
            if (i == 0 && fieldNameHashCode == HASH_TYPE && jSONReader.isSupportAutoType(j)) {
                long typeHashCode = jSONReader.readTypeHashCode();
                JSONReader.Context context = jSONReader.context;
                ObjectReader objectReaderAutoType = autoType(context, typeHashCode);
                if (objectReaderAutoType == null) {
                    String string2 = jSONReader.getString();
                    ObjectReader objectReaderAutoType2 = context.getObjectReaderAutoType(string2, this.objectClass, j);
                    if (objectReaderAutoType2 == null) {
                        throw new JSONException(jSONReader.info("No suitable ObjectReader found for" + string2));
                    }
                    objectReaderAutoType = objectReaderAutoType2;
                }
                if (objectReaderAutoType != this) {
                    return (T) objectReaderAutoType.readObject(jSONReader);
                }
            } else if (fieldNameHashCode == HASH_MESSAGE || fieldNameHashCode == HASH_DETAIL_MESSAGE) {
                string = jSONReader.readString();
            } else if (fieldNameHashCode == HASH_LOCALIZED_MESSAGE) {
                jSONReader.readString();
            } else if (fieldNameHashCode == HASH_CAUSE) {
                if (jSONReader.isReference()) {
                    jSONReader.readReference();
                } else {
                    th = (Throwable) jSONReader.read((Class) Throwable.class);
                }
            } else if (fieldNameHashCode == HASH_STACKTRACE) {
                if (jSONReader.isReference()) {
                    reference = jSONReader.readReference();
                } else {
                    stackTraceElementArr = (StackTraceElement[]) jSONReader.read((Class) StackTraceElement[].class);
                }
            } else if (fieldNameHashCode == HASH_SUPPRESSED_EXCEPTIONS) {
                if (jSONReader.isReference()) {
                    jSONReader.readReference();
                } else if (jSONReader.getType() == -110) {
                } else {
                    jSONReader.readArray(Throwable.class);
                }
            } else {
                FieldReader fieldReader = getFieldReader(fieldNameHashCode);
                if (map == null) {
                    map = new HashMap();
                }
                if (fieldReader != null) {
                    fieldName = fieldReader.fieldName;
                } else {
                    fieldName = jSONReader.getFieldName();
                }
                if (jSONReader.isReference()) {
                    String reference2 = jSONReader.readReference();
                    if (map2 == null) {
                        map2 = new HashMap();
                    }
                    map2.put(fieldName, reference2);
                } else {
                    if (fieldReader != null) {
                        any = fieldReader.readFieldValue(jSONReader);
                    } else {
                        any = jSONReader.readAny();
                    }
                    map.put(fieldName, any);
                }
            }
            i++;
        }
        Object obj3 = (T) createObject(string, th);
        if (obj3 == null) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.constructors.size()) {
                    break;
                }
                String[] strArr = this.constructorParameters.get(i2);
                if (strArr != null && strArr.length != 0) {
                    boolean z = true;
                    int i3 = 0;
                    while (true) {
                        if (i3 < strArr.length) {
                            String str = strArr[i3];
                            if (str == null) {
                                break;
                            }
                            if (!str.equals("cause") && !str.equals("message") && !map.containsKey(str)) {
                                z = false;
                            }
                            i3++;
                        } else if (z) {
                            Object[] objArr = new Object[strArr.length];
                            for (int i4 = 0; i4 < strArr.length; i4++) {
                                String str2 = strArr[i4];
                                str2.hashCode();
                                if (str2.equals("cause")) {
                                    obj2 = th;
                                } else {
                                    obj2 = !str2.equals("message") ? map.get(str2) : string;
                                }
                                objArr[i4] = obj2;
                            }
                            Constructor constructor = this.constructors.get(i2);
                            try {
                                obj3 = (T) ((Throwable) constructor.newInstance(objArr));
                            } catch (Throwable th2) {
                                throw new JSONException("create error, objectClass " + constructor + ", " + th2.getMessage(), th2);
                            }
                        }
                    }
                }
                i2++;
            }
        }
        if (obj3 == null) {
            throw new JSONException(jSONReader.info(jSONReader.info("not support : " + this.objectClass.getName())));
        }
        if (stackTraceElementArr != null) {
            int i5 = 0;
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                if (stackTraceElement == null) {
                    i5++;
                }
            }
            if (stackTraceElementArr.length == 0 || i5 != stackTraceElementArr.length) {
                ((Throwable) obj3).setStackTrace(stackTraceElementArr);
            }
        }
        if (reference != null) {
            jSONReader.addResolveTask(this.fieldReaderStackTrace, obj3, JSONPath.m1906of(reference));
        }
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                FieldReader fieldReader2 = getFieldReader((String) entry.getKey());
                if (fieldReader2 != null) {
                    fieldReader2.accept(obj3, entry.getValue());
                }
            }
        }
        if (map2 != null) {
            for (Map.Entry entry2 : map2.entrySet()) {
                FieldReader fieldReader3 = getFieldReader((String) entry2.getKey());
                if (fieldReader3 != null) {
                    fieldReader3.addResolveTask(jSONReader, obj3, (String) entry2.getValue());
                }
            }
        }
        return (T) obj3;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReaderAdapter, com.alibaba.fastjson2.reader.ObjectReader
    public T readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        ObjectReader objectReader;
        if (jSONReader.getType() == -110) {
            JSONReader.Context context = jSONReader.context;
            if (jSONReader.isSupportAutoType(j) || context.getContextAutoTypeBeforeHandler() != null) {
                jSONReader.next();
                ObjectReader objectReaderAutoType = context.getObjectReaderAutoType(jSONReader.readTypeHashCode());
                if (objectReaderAutoType == null) {
                    String string = jSONReader.getString();
                    ObjectReader objectReaderAutoType2 = context.getObjectReaderAutoType(string, null);
                    if (objectReaderAutoType2 == null) {
                        throw new JSONException("auoType not support : " + string + ", offset " + jSONReader.getOffset());
                    }
                    objectReader = objectReaderAutoType2;
                } else {
                    objectReader = objectReaderAutoType;
                }
                return (T) objectReader.readJSONBObject(jSONReader, type, obj, 0L);
            }
        }
        return readObject(jSONReader, type, obj, j);
    }

    public final Throwable createObject(String str, Throwable th) {
        try {
            Constructor constructor = this.constructorMessageCause;
            if (constructor != null && th != null && str != null) {
                return (Throwable) constructor.newInstance(str, th);
            }
            Constructor constructor2 = this.constructorMessage;
            if (constructor2 != null && str != null) {
                return (Throwable) constructor2.newInstance(str);
            }
            Constructor constructor3 = this.constructorCause;
            if (constructor3 != null && th != null) {
                return (Throwable) constructor3.newInstance(th);
            }
            if (constructor != null && (th != null || str != null)) {
                return (Throwable) constructor.newInstance(str, th);
            }
            Constructor constructor4 = this.constructorDefault;
            if (constructor4 != null) {
                return (Throwable) constructor4.newInstance(new Object[0]);
            }
            if (constructor != null) {
                return (Throwable) constructor.newInstance(str, th);
            }
            if (constructor2 != null) {
                return (Throwable) constructor2.newInstance(str);
            }
            if (constructor3 != null) {
                return (Throwable) constructor3.newInstance(th);
            }
            return null;
        } catch (Throwable th2) {
            throw new JSONException("create Exception error, class " + this.objectClass.getName() + ", " + th2.getMessage(), th2);
        }
    }
}
