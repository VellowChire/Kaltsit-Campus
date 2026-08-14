package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.function.Function;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class FieldWriterEnumFunc extends FieldWriterEnum {
    public final Function function;

    public FieldWriterEnumFunc(String str, int i, long j, String str2, String str3, Type type, Class cls, Method method, Function function) {
        super(str, i, j, str2, str3, type, cls, null, method);
        this.function = function;
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public Object getFieldValue(Object obj) {
        return this.function.apply(obj);
    }
}
