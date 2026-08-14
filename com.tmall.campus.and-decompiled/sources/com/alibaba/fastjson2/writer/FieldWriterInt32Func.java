package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.function.Function;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public final class FieldWriterInt32Func<T> extends FieldWriterInt32<T> {
    public final Function<T, Integer> function;

    public FieldWriterInt32Func(String str, int i, long j, String str2, String str3, Method method, Function<T, Integer> function) {
        super(str, i, j, str2, str3, Integer.class, Integer.class, null, method);
        this.function = function;
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public Object getFieldValue(T t) {
        return this.function.apply(t);
    }
}
