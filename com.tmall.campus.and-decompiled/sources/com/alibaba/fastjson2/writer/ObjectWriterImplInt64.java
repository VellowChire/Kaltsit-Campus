package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectWriterImplInt64 extends ObjectWriterPrimitiveImpl {
    public static final ObjectWriterImplInt64 INSTANCE = new ObjectWriterImplInt64(null);
    public final Class defineClass;

    public ObjectWriterImplInt64(Class cls) {
        this.defineClass = cls;
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void writeJSONB(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            jSONWriter.writeNumberNull();
        } else {
            jSONWriter.writeInt64(((Long) obj).longValue());
        }
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void write(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            jSONWriter.writeNumberNull();
            return;
        }
        long jLongValue = ((Number) obj).longValue();
        jSONWriter.writeInt64(jLongValue);
        if (jLongValue < -2147483648L || jLongValue > 2147483647L) {
            return;
        }
        JSONWriter.Feature feature = JSONWriter.Feature.WriteClassName;
        if ((feature.mask & j) != 0) {
            long features = jSONWriter.getFeatures();
            if ((feature.mask & features) == 0 && (features & (JSONWriter.Feature.WriteNonStringValueAsString.mask | JSONWriter.Feature.WriteLongAsString.mask)) == 0) {
                jSONWriter.writeRaw('L');
            }
        }
    }
}
