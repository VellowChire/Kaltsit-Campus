package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.function.Function;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectReaderImplValue<I, T> implements ObjectReader<T> {
    public final Constructor<T> constructor;
    public final Object emptyVariantArgs;
    public final Method factoryMethod;
    public final long features;
    public final Function<I, T> function;
    public final Class<I> valueClass;
    public ObjectReader valueReader;
    public final Type valueType;

    public ObjectReaderImplValue(Class<T> cls, Type type, Class<I> cls2, long j, String str, Object obj, Constructor<T> constructor, Method method, Function<I, T> function) {
        this.valueType = type;
        this.valueClass = cls2;
        this.features = j;
        this.constructor = constructor;
        this.factoryMethod = method;
        this.function = function;
        if (method != null) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (parameterTypes.length == 2) {
                this.emptyVariantArgs = Array.newInstance(parameterTypes[1].getComponentType(), 0);
                return;
            }
        }
        this.emptyVariantArgs = null;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public T readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        return readObject(jSONReader, type, obj, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public T readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        if (this.valueReader == null) {
            this.valueReader = jSONReader.getObjectReader(this.valueType);
        }
        Object object = this.valueReader.readObject(jSONReader, type, obj, j | this.features);
        if (object == null) {
            return null;
        }
        Function<I, T> function = this.function;
        if (function != null) {
            try {
                return function.apply((I) object);
            } catch (Exception e) {
                throw new JSONException(jSONReader.info("create object error"), e);
            }
        }
        Constructor<T> constructor = this.constructor;
        if (constructor != null) {
            try {
                return constructor.newInstance(object);
            } catch (Exception e2) {
                throw new JSONException(jSONReader.info("create object error"), e2);
            }
        }
        Method method = this.factoryMethod;
        if (method != null) {
            try {
                Object obj2 = this.emptyVariantArgs;
                jSONReader = obj2 != null ? (T) method.invoke(null, object, obj2) : (T) method.invoke(null, object);
                return (T) jSONReader;
            } catch (Exception e3) {
                throw new JSONException(jSONReader.info("create object error"), e3);
            }
        }
        throw new JSONException(jSONReader.info("create object error"));
    }

    /* JADX INFO: renamed from: of */
    public static <I, T> ObjectReaderImplValue<I, T> m1922of(Class<T> cls, Class<I> cls2, Function<I, T> function) {
        return new ObjectReaderImplValue<>(cls, cls2, cls2, 0L, null, null, null, null, function);
    }
}
