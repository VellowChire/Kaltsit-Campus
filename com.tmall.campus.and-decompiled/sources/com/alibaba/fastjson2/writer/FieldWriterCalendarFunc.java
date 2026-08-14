package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.function.Function;
import java.lang.reflect.Method;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public final class FieldWriterCalendarFunc<T> extends FieldWriterDate<T> {
    public final Function<T, Calendar> function;

    public FieldWriterCalendarFunc(String str, int i, long j, String str2, String str3, Method method, Function<T, Calendar> function) {
        super(str, i, j, str2, str3, Calendar.class, Calendar.class, null, method);
        this.function = function;
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public Object getFieldValue(T t) {
        return this.function.apply(t);
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public void writeValue(JSONWriter jSONWriter, T t) {
        Calendar calendarApply = this.function.apply(t);
        if (calendarApply == null) {
            jSONWriter.writeNull();
        } else {
            writeDate(jSONWriter, false, calendarApply.getTimeInMillis());
        }
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public boolean write(JSONWriter jSONWriter, T t) {
        Calendar calendarApply = this.function.apply(t);
        if (calendarApply != null) {
            writeDate(jSONWriter, calendarApply.getTimeInMillis());
            return true;
        }
        if (((this.features | jSONWriter.getFeatures()) & JSONWriter.Feature.WriteNulls.mask) == 0) {
            return false;
        }
        writeFieldName(jSONWriter);
        jSONWriter.writeNull();
        return true;
    }
}
