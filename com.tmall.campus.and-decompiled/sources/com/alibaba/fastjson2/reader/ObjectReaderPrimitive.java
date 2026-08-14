package com.alibaba.fastjson2.reader;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ObjectReaderPrimitive<T> implements ObjectReader<T> {
    public final Class objectClass;

    public ObjectReaderPrimitive(Class cls) {
        this.objectClass = cls;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Class getObjectClass() {
        return this.objectClass;
    }
}
