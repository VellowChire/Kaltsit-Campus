package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.function.BiFunction;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.util.Fnv;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class FactoryFunction<T> implements Function<Map<Long, Object>, T> {
    public final BiFunction biFunction;
    public final Method factoryMethod;
    public final Function function;
    public final long[] hashCodes;
    public final String[] paramNames;

    public FactoryFunction(Method method, String... strArr) {
        this.factoryMethod = method;
        Class<?>[] parameterTypes = method.getParameterTypes();
        this.paramNames = new String[parameterTypes.length];
        this.hashCodes = new long[parameterTypes.length];
        int i = 0;
        while (true) {
            if (i < parameterTypes.length) {
                String str = i < strArr.length ? strArr[i] : null;
                if (str == null) {
                    str = "arg" + i;
                }
                strArr[i] = str;
                this.hashCodes[i] = Fnv.hashCode64(str);
                i++;
            } else {
                this.function = null;
                this.biFunction = null;
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.alibaba.fastjson2.function.Function
    public T apply(Map<Long, Object> map) {
        if (this.function != null) {
            return (T) this.function.apply(map.get(Long.valueOf(this.hashCodes[0])));
        }
        if (this.biFunction != null) {
            return (T) this.biFunction.apply(map.get(Long.valueOf(this.hashCodes[0])), map.get(Long.valueOf(this.hashCodes[1])));
        }
        int length = this.hashCodes.length;
        Object[] objArr = new Object[length];
        for (int i = 0; i < length; i++) {
            objArr[i] = map.get(Long.valueOf(this.hashCodes[i]));
        }
        try {
            return (T) this.factoryMethod.invoke(null, objArr);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            throw new JSONException("invoke factoryMethod error", e);
        }
    }
}
