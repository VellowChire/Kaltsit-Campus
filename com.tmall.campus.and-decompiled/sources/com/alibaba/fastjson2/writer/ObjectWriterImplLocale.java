package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectWriterImplLocale extends ObjectWriterPrimitiveImpl {
    public static final ObjectWriterImplLocale INSTANCE = new ObjectWriterImplLocale();

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void write(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            jSONWriter.writeNull();
        } else {
            jSONWriter.writeString(((Locale) obj).toString());
        }
    }
}
