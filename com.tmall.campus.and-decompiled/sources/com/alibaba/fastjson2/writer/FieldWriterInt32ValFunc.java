package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.function.ToIntFunction;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public final class FieldWriterInt32ValFunc extends FieldWriterInt32 {
    public final ToIntFunction function;

    /* JADX WARN: Illegal instructions before constructor call */
    public FieldWriterInt32ValFunc(String str, int i, long j, String str2, String str3, Method method, ToIntFunction toIntFunction) {
        Class cls = Integer.TYPE;
        super(str, i, j, str2, str3, cls, cls, null, method);
        this.function = toIntFunction;
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public Object getFieldValue(Object obj) {
        return Integer.valueOf(this.function.applyAsInt(obj));
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriterInt32, com.alibaba.fastjson2.writer.FieldWriter
    public boolean write(JSONWriter jSONWriter, Object obj) {
        try {
            writeInt32(jSONWriter, this.function.applyAsInt(obj));
            return true;
        } catch (RuntimeException e) {
            if (jSONWriter.isIgnoreErrorGetter()) {
                return false;
            }
            throw e;
        }
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriterInt32, com.alibaba.fastjson2.writer.FieldWriter
    public void writeValue(JSONWriter jSONWriter, Object obj) {
        jSONWriter.writeInt32(this.function.applyAsInt(obj));
    }
}
