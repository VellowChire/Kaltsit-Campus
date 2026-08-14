package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectWriterImplToString extends ObjectWriterPrimitiveImpl {
    public final boolean direct;
    public static final ObjectWriterImplToString INSTANCE = new ObjectWriterImplToString(false);
    public static final ObjectWriterImplToString DIRECT = new ObjectWriterImplToString(true);

    public ObjectWriterImplToString() {
        this(false);
    }

    public ObjectWriterImplToString(boolean z) {
        this.direct = z;
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void write(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            jSONWriter.writeNull();
            return;
        }
        String string = obj.toString();
        if (this.direct) {
            jSONWriter.writeRaw(string);
        } else {
            jSONWriter.writeString(string);
        }
    }
}
