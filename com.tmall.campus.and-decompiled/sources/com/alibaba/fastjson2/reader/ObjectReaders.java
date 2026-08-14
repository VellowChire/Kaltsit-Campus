package com.alibaba.fastjson2.reader;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectReaders {
    public static <T> ObjectReader<T> ofReflect(Class<T> cls) {
        return ObjectReaderCreator.INSTANCE.createObjectReader(cls);
    }
}
