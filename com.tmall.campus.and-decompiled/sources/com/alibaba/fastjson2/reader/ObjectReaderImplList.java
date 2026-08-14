package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.TypeUtils;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Queue;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectReaderImplList implements ObjectReader {
    public final Function builder;
    public volatile boolean instanceError;
    public final Class instanceType;
    public final long instanceTypeHash;
    public final Class itemClass;
    public final String itemClassName;
    public final long itemClassNameHash;
    public ObjectReader itemObjectReader;
    public final Type itemType;
    public final Class listClass;
    public Object listSingleton;
    public final Type listType;
    public static final Class CLASS_EMPTY_SET = Collections.emptySet().getClass();
    public static final Class CLASS_EMPTY_LIST = Collections.emptyList().getClass();
    public static final Class CLASS_SINGLETON = Collections.singleton(0).getClass();
    public static final Class CLASS_SINGLETON_LIST = Collections.singletonList(0).getClass();
    public static final Class CLASS_ARRAYS_LIST = Arrays.asList(0).getClass();
    public static final Class CLASS_UNMODIFIABLE_COLLECTION = Collections.unmodifiableCollection(Collections.emptyList()).getClass();
    public static final Class CLASS_UNMODIFIABLE_LIST = Collections.unmodifiableList(Collections.emptyList()).getClass();
    public static final Class CLASS_UNMODIFIABLE_SET = Collections.unmodifiableSet(Collections.emptySet()).getClass();
    public static ObjectReaderImplList INSTANCE = new ObjectReaderImplList(ArrayList.class, ArrayList.class, ArrayList.class, 65, Object.class, Object.class, null, AtomString.ATOM_Object, 127970252055119L);
    public static ObjectReaderImplList JSON_ARRAY_READER = new ObjectReaderImplList(JSONArray.class, JSONArray.class, JSONArray.class, 8893561198416334968L, Object.class, Object.class, null, AtomString.ATOM_Object, 127970252055119L);

    /* JADX WARN: Removed duplicated region for block: B:104:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x012c A[PHI: r6
  0x012c: PHI (r6v1 java.lang.Class) = 
  (r6v0 java.lang.Class)
  (r6v0 java.lang.Class)
  (r6v0 java.lang.Class)
  (r6v0 java.lang.Class)
  (r6v0 java.lang.Class)
  (r6v3 java.lang.Class)
  (r6v6 java.lang.Class)
 binds: [B:23:0x0060, B:25:0x0064, B:27:0x0068, B:29:0x006c, B:31:0x0070, B:101:0x014d, B:92:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: of */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ObjectReader m1920of(Type type, Class cls, long j) {
        Type type2;
        Type rawType;
        Class cls2;
        Class cls3;
        Function function;
        String typeName;
        if (cls == type && "".equals(cls.getSimpleName())) {
            type = cls.getGenericSuperclass();
            cls = cls.getSuperclass();
        }
        Type type3 = type;
        Type type4 = Object.class;
        if (type3 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type3;
            rawType = parameterizedType.getRawType();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            if (actualTypeArguments.length == 1) {
                type4 = actualTypeArguments[0];
            }
        } else {
            if (cls != null) {
                Type genericSuperclass = cls.getGenericSuperclass();
                if (genericSuperclass instanceof ParameterizedType) {
                    ParameterizedType parameterizedType2 = (ParameterizedType) genericSuperclass;
                    rawType = parameterizedType2.getRawType();
                    Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
                    if (actualTypeArguments2.length == 1) {
                        type2 = actualTypeArguments2[0];
                    }
                } else {
                    type2 = type4;
                    rawType = type3;
                }
            }
            cls2 = cls != null ? TypeUtils.getClass(rawType) : cls;
            cls3 = ArrayList.class;
            if (cls2 != Iterable.class || cls2 == Collection.class || cls2 == List.class || cls2 == AbstractCollection.class || cls2 == AbstractList.class) {
                function = null;
            } else {
                if (cls2 == Queue.class || cls2 == Deque.class || cls2 == AbstractSequentialList.class) {
                    cls3 = LinkedList.class;
                } else {
                    if (cls2 == Set.class || cls2 == AbstractSet.class) {
                        function = null;
                    } else if (cls2 == EnumSet.class) {
                        function = new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderImplList$$ExternalSyntheticLambda8
                            @Override // com.alibaba.fastjson2.function.Function
                            public final Object apply(Object obj) {
                                return ObjectReaderImplList.lambda$of$0(obj);
                            }
                        };
                    } else {
                        if (cls2 != NavigableSet.class && cls2 != SortedSet.class) {
                            if (cls2 == CLASS_SINGLETON) {
                                function = new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderImplList$$ExternalSyntheticLambda10
                                    @Override // com.alibaba.fastjson2.function.Function
                                    public final Object apply(Object obj) {
                                        return ObjectReaderImplList.lambda$of$1(obj);
                                    }
                                };
                            } else if (cls2 == CLASS_SINGLETON_LIST) {
                                function = new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderImplList$$ExternalSyntheticLambda11
                                    @Override // com.alibaba.fastjson2.function.Function
                                    public final Object apply(Object obj) {
                                        return ObjectReaderImplList.lambda$of$2(obj);
                                    }
                                };
                            } else {
                                Class cls4 = CLASS_ARRAYS_LIST;
                                if (cls2 == cls4) {
                                    cls3 = cls4;
                                    function = new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderImplList$$ExternalSyntheticLambda12
                                        @Override // com.alibaba.fastjson2.function.Function
                                        public final Object apply(Object obj) {
                                            return ObjectReaderImplList.lambda$of$3(obj);
                                        }
                                    };
                                } else if (cls2 == CLASS_UNMODIFIABLE_COLLECTION) {
                                    function = new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderImplList$$ExternalSyntheticLambda13
                                        @Override // com.alibaba.fastjson2.function.Function
                                        public final Object apply(Object obj) {
                                            return ObjectReaderImplList.lambda$of$4(obj);
                                        }
                                    };
                                } else if (cls2 == CLASS_UNMODIFIABLE_LIST) {
                                    function = new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderImplList$$ExternalSyntheticLambda14
                                        @Override // com.alibaba.fastjson2.function.Function
                                        public final Object apply(Object obj) {
                                            return ObjectReaderImplList.lambda$of$5(obj);
                                        }
                                    };
                                } else if (cls2 == CLASS_UNMODIFIABLE_SET) {
                                    function = new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderImplList$$ExternalSyntheticLambda15
                                        @Override // com.alibaba.fastjson2.function.Function
                                        public final Object apply(Object obj) {
                                            return ObjectReaderImplList.lambda$of$6(obj);
                                        }
                                    };
                                    cls3 = LinkedHashSet.class;
                                } else {
                                    String typeName2 = TypeUtils.getTypeName(cls2);
                                    typeName2.hashCode();
                                    switch (typeName2) {
                                        case "java.util.Collections$SynchronizedSortedSet":
                                            function = new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderImplList$$ExternalSyntheticLambda9
                                                @Override // com.alibaba.fastjson2.function.Function
                                                public final Object apply(Object obj) {
                                                    return Collections.synchronizedSortedSet((SortedSet) obj);
                                                }
                                            };
                                            break;
                                        case "java.util.Collections$SynchronizedSet":
                                            function = new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderImplList$$ExternalSyntheticLambda18
                                                @Override // com.alibaba.fastjson2.function.Function
                                                public final Object apply(Object obj) {
                                                    return Collections.synchronizedSet((Set) obj);
                                                }
                                            };
                                            break;
                                        case "java.util.Collections$SynchronizedCollection":
                                            function = new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderImplList$$ExternalSyntheticLambda17
                                                @Override // com.alibaba.fastjson2.function.Function
                                                public final Object apply(Object obj) {
                                                    return Collections.synchronizedCollection((Collection) obj);
                                                }
                                            };
                                            break;
                                        case "java.util.Collections$SynchronizedRandomAccessList":
                                            function = new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderImplList$$ExternalSyntheticLambda16
                                                @Override // com.alibaba.fastjson2.function.Function
                                                public final Object apply(Object obj) {
                                                    return Collections.synchronizedList((List) obj);
                                                }
                                            };
                                            break;
                                        default:
                                            cls3 = cls2;
                                            break;
                                    }
                                }
                            }
                        } else {
                            function = null;
                        }
                        cls3 = TreeSet.class;
                    }
                    cls3 = HashSet.class;
                }
                function = null;
            }
            typeName = TypeUtils.getTypeName(type3);
            typeName.hashCode();
            switch (typeName) {
                case "kotlin.collections.EmptyList":
                case "kotlin.collections.EmptySet":
                    Class cls5 = (Class) type3;
                    try {
                        Field field = cls5.getField("INSTANCE");
                        if (!field.isAccessible()) {
                            field.setAccessible(true);
                        }
                        return new ObjectReaderImplList(cls5, field.get(null));
                    } catch (IllegalAccessException e) {
                        e = e;
                        throw new IllegalStateException("Failed to get singleton of " + type3, e);
                    } catch (NoSuchFieldException e2) {
                        e = e2;
                        throw new IllegalStateException("Failed to get singleton of " + type3, e);
                    }
                case "java.util.Collections$EmptySet":
                    return new ObjectReaderImplList((Class) type3, Collections.emptySet());
                case "java.util.Collections$EmptyList":
                    return new ObjectReaderImplList((Class) type3, Collections.emptyList());
                default:
                    if (type3 == CLASS_EMPTY_SET || type3 == CLASS_EMPTY_LIST) {
                        Class cls6 = (Class) type3;
                        return new ObjectReaderImplList(type3, cls6, cls6, Object.class, null);
                    }
                    if (type2 == String.class && function == null) {
                        return new ObjectReaderImplListStr(cls2, cls3);
                    }
                    if (type2 == Long.class && function == null) {
                        return new ObjectReaderImplListInt64(cls2, cls3);
                    }
                    return new ObjectReaderImplList(type3, cls2, cls3, type2, function);
            }
        }
        type2 = type4;
        if (cls != null) {
        }
        cls3 = ArrayList.class;
        if (cls2 != Iterable.class) {
            function = null;
        }
        typeName = TypeUtils.getTypeName(type3);
        typeName.hashCode();
        switch (typeName) {
            case -1815537371:
                break;
            case -413656092:
                break;
            case 61358428:
                break;
            case 357082875:
                break;
        }
    }

    public static /* synthetic */ Object lambda$of$0(Object obj) {
        return EnumSet.copyOf((Collection) obj);
    }

    public static /* synthetic */ Object lambda$of$1(Object obj) {
        return Collections.singleton(((List) obj).get(0));
    }

    public static /* synthetic */ Object lambda$of$2(Object obj) {
        return Collections.singletonList(((List) obj).get(0));
    }

    public static /* synthetic */ Object lambda$of$3(Object obj) {
        return Arrays.asList(((List) obj).toArray());
    }

    public static /* synthetic */ Object lambda$of$4(Object obj) {
        return Collections.unmodifiableCollection((Collection) obj);
    }

    public static /* synthetic */ Object lambda$of$5(Object obj) {
        return Collections.unmodifiableList((List) obj);
    }

    public static /* synthetic */ Object lambda$of$6(Object obj) {
        return Collections.unmodifiableSet((Set) obj);
    }

    public ObjectReaderImplList(Class cls, Object obj) {
        this(cls, cls, cls, Object.class, null);
        this.listSingleton = obj;
    }

    public ObjectReaderImplList(Type type, Class cls, Class cls2, Type type2, Function function) {
        this.listType = type;
        this.listClass = cls;
        this.instanceType = cls2;
        this.instanceTypeHash = Fnv.hashCode64(TypeUtils.getTypeName(cls2));
        this.itemType = type2;
        Class<?> cls3 = TypeUtils.getClass(type2);
        this.itemClass = cls3;
        this.builder = function;
        String typeName = cls3 != null ? TypeUtils.getTypeName((Class) cls3) : null;
        this.itemClassName = typeName;
        this.itemClassNameHash = typeName != null ? Fnv.hashCode64(typeName) : 0L;
    }

    public ObjectReaderImplList(Type type, Class cls, Class cls2, long j, Type type2, Class cls3, Function function, String str, long j2) {
        this.listType = type;
        this.listClass = cls;
        this.instanceType = cls2;
        this.instanceTypeHash = j;
        this.itemType = type2;
        this.itemClass = cls3;
        this.builder = function;
        this.itemClassName = str;
        this.itemClassNameHash = j2;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Class getObjectClass() {
        return this.listClass;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Function getBuildFunction() {
        return this.builder;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object createInstance(Collection collection) {
        Collection arrayList;
        if (collection.size() == 0 && this.listClass == List.class) {
            ArrayList arrayList2 = new ArrayList();
            Function function = this.builder;
            return function != null ? function.apply(arrayList2) : arrayList2;
        }
        ObjectReaderProvider objectReaderProvider = JSONFactory.defaultObjectReaderProvider;
        if (this.instanceType == ArrayList.class) {
            arrayList = new ArrayList(collection.size());
        } else {
            arrayList = (Collection) createInstance(0L);
        }
        for (Object objCreateInstance : collection) {
            if (objCreateInstance == null) {
                arrayList.add(null);
            } else {
                Class<?> cls = objCreateInstance.getClass();
                if ((cls == JSONObject.class || cls == JSONFactory.getClassJSONObject1x()) && this.itemClass != cls) {
                    if (this.itemObjectReader == null) {
                        this.itemObjectReader = objectReaderProvider.getObjectReader(this.itemType);
                    }
                    objCreateInstance = this.itemObjectReader.createInstance((JSONObject) objCreateInstance, 0L);
                } else {
                    Type type = this.itemType;
                    if (cls != type) {
                        Function typeConvert = objectReaderProvider.getTypeConvert(cls, type);
                        if (typeConvert != null) {
                            objCreateInstance = typeConvert.apply(objCreateInstance);
                        } else if (objCreateInstance instanceof Map) {
                            Map map = (Map) objCreateInstance;
                            if (this.itemObjectReader == null) {
                                this.itemObjectReader = objectReaderProvider.getObjectReader(this.itemType);
                            }
                            objCreateInstance = this.itemObjectReader.createInstance(map, 0L);
                        } else if (objCreateInstance instanceof Collection) {
                            if (this.itemObjectReader == null) {
                                this.itemObjectReader = objectReaderProvider.getObjectReader(this.itemType);
                            }
                            objCreateInstance = this.itemObjectReader.createInstance((Collection) objCreateInstance);
                        } else if (!this.itemClass.isInstance(objCreateInstance)) {
                            if (Enum.class.isAssignableFrom(this.itemClass)) {
                                if (this.itemObjectReader == null) {
                                    this.itemObjectReader = objectReaderProvider.getObjectReader(this.itemType);
                                }
                                ObjectReader objectReader = this.itemObjectReader;
                                if (objectReader instanceof ObjectReaderImplEnum) {
                                    objCreateInstance = ((ObjectReaderImplEnum) objectReader).getEnum((String) objCreateInstance);
                                } else if (objectReader instanceof ObjectReaderImplEnum2X4) {
                                    objCreateInstance = ((ObjectReaderImplEnum2X4) objectReader).getEnum((String) objCreateInstance);
                                } else {
                                    throw new JSONException("can not convert from " + cls + " to " + this.itemType);
                                }
                            } else {
                                throw new JSONException("can not convert from " + cls + " to " + this.itemType);
                            }
                        }
                    }
                }
                arrayList.add(objCreateInstance);
            }
        }
        Function function2 = this.builder;
        return function2 != null ? function2.apply(arrayList) : arrayList;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object createInstance(long j) {
        JSONException jSONException;
        Class cls = this.instanceType;
        if (cls == ArrayList.class) {
            return new ArrayList();
        }
        if (cls == LinkedList.class) {
            return new LinkedList();
        }
        if (cls == HashSet.class) {
            return new HashSet();
        }
        if (cls == LinkedHashSet.class) {
            return new LinkedHashSet();
        }
        if (cls == TreeSet.class) {
            return new TreeSet();
        }
        Object obj = this.listSingleton;
        if (obj != null) {
            return obj;
        }
        if (cls != null) {
            if (this.instanceError) {
                jSONException = null;
            } else {
                try {
                    return this.instanceType.newInstance();
                } catch (IllegalAccessException | InstantiationException unused) {
                    this.instanceError = true;
                    jSONException = new JSONException("create list error, type " + this.instanceType);
                }
            }
            if (this.instanceError && List.class.isAssignableFrom(this.instanceType.getSuperclass())) {
                try {
                    return this.instanceType.getSuperclass().newInstance();
                } catch (IllegalAccessException | InstantiationException unused2) {
                    this.instanceError = true;
                    jSONException = new JSONException("create list error, type " + this.instanceType);
                }
            }
            if (jSONException != null) {
                throw jSONException;
            }
        }
        return new ArrayList();
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        JSONArray jSONArray;
        Collection collectionEmptyList;
        Object jSONBObject;
        ArrayList arrayList;
        Object jSONBObject2;
        if (jSONReader.nextIfNull()) {
            return null;
        }
        ObjectReader objectReaderCheckAutoType = jSONReader.checkAutoType(this.listClass, 0L, j);
        Function objectReaderImplList$$ExternalSyntheticLambda2 = this.builder;
        Class objectClass = this.instanceType;
        if (objectReaderCheckAutoType != null) {
            if (objectReaderCheckAutoType instanceof ObjectReaderImplList) {
                ObjectReaderImplList objectReaderImplList = (ObjectReaderImplList) objectReaderCheckAutoType;
                objectClass = objectReaderImplList.instanceType;
                objectReaderImplList$$ExternalSyntheticLambda2 = objectReaderImplList.builder;
            } else {
                objectClass = objectReaderCheckAutoType.getObjectClass();
            }
            if (objectClass == CLASS_UNMODIFIABLE_COLLECTION) {
                objectReaderImplList$$ExternalSyntheticLambda2 = new ObjectReaderImplList$$ExternalSyntheticLambda0();
            } else if (objectClass == CLASS_UNMODIFIABLE_LIST) {
                objectReaderImplList$$ExternalSyntheticLambda2 = new ObjectReaderImplList$$ExternalSyntheticLambda1();
            } else if (objectClass == CLASS_UNMODIFIABLE_SET) {
                objectReaderImplList$$ExternalSyntheticLambda2 = new ObjectReaderImplList$$ExternalSyntheticLambda2();
                objectClass = LinkedHashSet.class;
            } else if (objectClass == CLASS_SINGLETON) {
                objectReaderImplList$$ExternalSyntheticLambda2 = new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderImplList$$ExternalSyntheticLambda3
                    @Override // com.alibaba.fastjson2.function.Function
                    public final Object apply(Object obj2) {
                        return ObjectReaderImplList.lambda$readJSONBObject$7((Collection) obj2);
                    }
                };
            } else if (objectClass == CLASS_SINGLETON_LIST) {
                objectReaderImplList$$ExternalSyntheticLambda2 = new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderImplList$$ExternalSyntheticLambda4
                    @Override // com.alibaba.fastjson2.function.Function
                    public final Object apply(Object obj2) {
                        return ObjectReaderImplList.lambda$readJSONBObject$8((List) obj2);
                    }
                };
            }
            objectClass = ArrayList.class;
        }
        int iStartArray = jSONReader.startArray();
        if (iStartArray > 0 && this.itemObjectReader == null) {
            this.itemObjectReader = jSONReader.context.getObjectReader(this.itemType);
        }
        if (objectClass == CLASS_ARRAYS_LIST) {
            Object[] objArr = new Object[iStartArray];
            Collection collectionAsList = Arrays.asList(objArr);
            for (int i = 0; i < iStartArray; i++) {
                if (jSONReader.isReference()) {
                    String reference = jSONReader.readReference();
                    if ("..".equals(reference)) {
                        jSONBObject2 = collectionAsList;
                    } else {
                        jSONReader.addResolveTask(collectionAsList, i, JSONPath.m1906of(reference));
                        jSONBObject2 = null;
                    }
                } else {
                    jSONBObject2 = this.itemObjectReader.readJSONBObject(jSONReader, this.itemType, Integer.valueOf(i), j);
                }
                objArr[i] = jSONBObject2;
            }
            return collectionAsList;
        }
        if (objectClass == ArrayList.class) {
            if (iStartArray > 0) {
                collectionEmptyList = arrayList;
                arrayList = new ArrayList(iStartArray);
            } else {
                collectionEmptyList = arrayList;
                arrayList = new ArrayList();
            }
        } else if (objectClass == JSONArray.class) {
            if (iStartArray > 0) {
                collectionEmptyList = jSONArray;
                jSONArray = new JSONArray(iStartArray);
            } else {
                collectionEmptyList = jSONArray;
                jSONArray = new JSONArray();
            }
        } else if (objectClass != HashSet.class) {
            if (objectClass == LinkedHashSet.class) {
                collectionEmptyList = new LinkedHashSet();
            } else if (objectClass == TreeSet.class) {
                collectionEmptyList = new TreeSet();
            } else if (objectClass == CLASS_EMPTY_SET) {
                collectionEmptyList = Collections.emptySet();
            } else if (objectClass == CLASS_EMPTY_LIST) {
                collectionEmptyList = Collections.emptyList();
            } else if (objectClass == CLASS_SINGLETON_LIST) {
                Collection arrayList2 = new ArrayList();
                objectReaderImplList$$ExternalSyntheticLambda2 = new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderImplList$$ExternalSyntheticLambda5
                    @Override // com.alibaba.fastjson2.function.Function
                    public final Object apply(Object obj2) {
                        return ObjectReaderImplList.lambda$readJSONBObject$9((Collection) obj2);
                    }
                };
                collectionEmptyList = arrayList2;
            } else if (objectClass == CLASS_UNMODIFIABLE_LIST) {
                Collection arrayList3 = new ArrayList();
                objectReaderImplList$$ExternalSyntheticLambda2 = new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderImplList$$ExternalSyntheticLambda6
                    @Override // com.alibaba.fastjson2.function.Function
                    public final Object apply(Object obj2) {
                        return Collections.unmodifiableList((List) obj2);
                    }
                };
                collectionEmptyList = arrayList3;
            } else if (objectClass != null && EnumSet.class.isAssignableFrom(objectClass)) {
                Collection hashSet = new HashSet();
                objectReaderImplList$$ExternalSyntheticLambda2 = new Function() { // from class: com.alibaba.fastjson2.reader.ObjectReaderImplList$$ExternalSyntheticLambda7
                    @Override // com.alibaba.fastjson2.function.Function
                    public final Object apply(Object obj2) {
                        return ObjectReaderImplList.lambda$readJSONBObject$11(obj2);
                    }
                };
                collectionEmptyList = hashSet;
            } else if (objectClass != null && objectClass != this.listType) {
                try {
                    collectionEmptyList = (Collection) objectClass.newInstance();
                } catch (IllegalAccessException | InstantiationException e) {
                    throw new JSONException(jSONReader.info("create instance error " + objectClass), e);
                }
            } else {
                collectionEmptyList = (Collection) createInstance(jSONReader.context.features | j);
            }
        } else {
            collectionEmptyList = new HashSet();
        }
        Collection collection = collectionEmptyList;
        Function function = objectReaderImplList$$ExternalSyntheticLambda2;
        ObjectReader objectReader = this.itemObjectReader;
        Type type2 = this.itemType;
        if (type != null && type != objectClass && (type instanceof ParameterizedType)) {
            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            if (actualTypeArguments.length == 1 && (type2 = actualTypeArguments[0]) != this.itemType) {
                objectReader = jSONReader.getObjectReader(type2);
            }
        }
        ObjectReader objectReader2 = objectReader;
        Type type3 = type2;
        for (int i2 = 0; i2 < iStartArray; i2++) {
            if (jSONReader.isReference()) {
                String reference2 = jSONReader.readReference();
                if ("..".equals(reference2)) {
                    jSONBObject = collection;
                } else {
                    jSONReader.addResolveTask(collection, i2, JSONPath.m1906of(reference2));
                    if (collection instanceof List) {
                        jSONBObject = null;
                    }
                }
            } else {
                ObjectReader objectReaderCheckAutoType2 = jSONReader.checkAutoType(this.itemClass, this.itemClassNameHash, j);
                if (objectReaderCheckAutoType2 != null) {
                    jSONBObject = objectReaderCheckAutoType2.readJSONBObject(jSONReader, type3, Integer.valueOf(i2), j);
                } else {
                    jSONBObject = objectReader2.readJSONBObject(jSONReader, type3, Integer.valueOf(i2), j);
                }
            }
            collection.add(jSONBObject);
        }
        return function != null ? function.apply(collection) : collection;
    }

    public static /* synthetic */ Collection lambda$readJSONBObject$7(Collection collection) {
        return Collections.singleton(collection.iterator().next());
    }

    public static /* synthetic */ List lambda$readJSONBObject$8(List list) {
        return Collections.singletonList(list.get(0));
    }

    public static /* synthetic */ Collection lambda$readJSONBObject$9(Collection collection) {
        return Collections.singletonList(collection.iterator().next());
    }

    public static /* synthetic */ Object lambda$readJSONBObject$11(Object obj) {
        return EnumSet.copyOf((Collection) obj);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        Collection hashSet;
        Object object;
        JSONReader.Context context = jSONReader.context;
        if (this.itemObjectReader == null) {
            this.itemObjectReader = context.getObjectReader(this.itemType);
        }
        if (jSONReader.jsonb) {
            return readJSONBObject(jSONReader, type, obj, 0L);
        }
        if (jSONReader.readIfNull()) {
            return null;
        }
        if (jSONReader.nextIfSet()) {
            hashSet = new HashSet();
        } else {
            hashSet = (Collection) createInstance(context.features | j);
        }
        char cCurrent = jSONReader.current();
        if (cCurrent == '\"') {
            String string = jSONReader.readString();
            if (this.itemClass == String.class) {
                jSONReader.nextIfComma();
                hashSet.add(string);
                return hashSet;
            }
            if (!string.isEmpty()) {
                Function typeConvert = context.provider.getTypeConvert(String.class, this.itemType);
                if (typeConvert != null) {
                    Object objApply = typeConvert.apply(string);
                    jSONReader.nextIfComma();
                    hashSet.add(objApply);
                    return hashSet;
                }
                throw new JSONException(jSONReader.info());
            }
            jSONReader.nextIfComma();
            return null;
        }
        int i = 0;
        if (cCurrent == '[') {
            jSONReader.next();
            ObjectReader objectReader = this.itemObjectReader;
            Type type2 = this.itemType;
            if (type != null && type != this.listType && (type instanceof ParameterizedType)) {
                Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                if (actualTypeArguments.length == 1 && (type2 = actualTypeArguments[0]) != this.itemType) {
                    objectReader = jSONReader.getObjectReader(type2);
                }
            }
            while (!jSONReader.nextIfArrayEnd()) {
                if (jSONReader.current() != ',') {
                    if (type2 == String.class) {
                        object = jSONReader.readString();
                    } else if (objectReader != null) {
                        if (jSONReader.isReference()) {
                            String reference = jSONReader.readReference();
                            if ("..".equals(reference)) {
                                object = this;
                            } else {
                                jSONReader.addResolveTask(hashSet, i, JSONPath.m1906of(reference));
                                i++;
                            }
                        } else {
                            object = objectReader.readObject(jSONReader, type2, Integer.valueOf(i), 0L);
                        }
                    } else {
                        throw new JSONException(jSONReader.info("TODO : " + type2));
                    }
                    hashSet.add(object);
                    i++;
                } else {
                    throw new JSONException(jSONReader.info("illegal input error"));
                }
            }
            jSONReader.nextIfComma();
            Function function = this.builder;
            return function != null ? function.apply(hashSet) : hashSet;
        }
        Class cls = this.itemClass;
        if ((cls != Object.class && this.itemObjectReader != null) || (cls == Object.class && jSONReader.isObject())) {
            hashSet.add(this.itemObjectReader.readObject(jSONReader, this.itemType, 0, 0L));
            Function function2 = this.builder;
            return function2 != null ? (Collection) function2.apply(hashSet) : hashSet;
        }
        throw new JSONException(jSONReader.info());
    }
}
