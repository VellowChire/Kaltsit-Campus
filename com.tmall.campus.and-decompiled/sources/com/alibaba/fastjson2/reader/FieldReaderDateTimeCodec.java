package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.time.ZoneId;
import com.alibaba.fastjson2.util.DateUtils;
import com.alibaba.fastjson2.util.IOUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FieldReaderDateTimeCodec<T> extends FieldReader<T> {
    public final ObjectReader dateReader;
    public final boolean formatMillis;
    public final boolean formatUnixTime;

    public abstract void accept(T t, Date date);

    public abstract void acceptNull(T t);

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FieldReaderDateTimeCodec(String str, Type type, Class cls, int i, long j, String str2, Locale locale, Object obj, Method method, Field field, ObjectReader objectReader) {
        boolean z;
        super(str, type, cls, i, j, str2, locale, obj, method, field);
        this.dateReader = objectReader;
        boolean z2 = false;
        if (str2 != null) {
            z = true;
            if (!str2.equals("millis")) {
                if (str2.equals("unixtime")) {
                    z = false;
                    z2 = true;
                } else {
                    z = false;
                }
            }
        }
        this.formatUnixTime = z2;
        this.formatMillis = z;
    }

    @Override // com.alibaba.fastjson2.reader.FieldReader
    public final Object readFieldValue(JSONReader jSONReader) {
        return this.dateReader.readObject(jSONReader, this.fieldType, this.fieldName, this.features);
    }

    @Override // com.alibaba.fastjson2.reader.FieldReader
    public final ObjectReader getObjectReader(JSONReader jSONReader) {
        return this.dateReader;
    }

    @Override // com.alibaba.fastjson2.reader.FieldReader
    public final ObjectReader getObjectReader(JSONReader.Context context) {
        return this.dateReader;
    }

    @Override // com.alibaba.fastjson2.reader.FieldReader
    public void accept(T t, Object obj) {
        if (obj == null) {
            acceptNull(t);
            return;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                acceptNull(t);
                return;
            }
            if ((this.format == null || this.formatUnixTime || this.formatMillis) && IOUtils.isNumber(str)) {
                long j = Long.parseLong(str);
                if (this.formatUnixTime) {
                    j *= 1000;
                }
                accept(t, j);
                return;
            }
            obj = DateUtils.parseDate(str, this.format, ZoneId.DEFAULT_ZONE_ID);
        }
        if (obj instanceof Date) {
            accept((Object) t, (Date) obj);
        } else {
            if (obj instanceof Long) {
                accept(t, ((Long) obj).longValue());
                return;
            }
            throw new JSONException("not support value " + obj.getClass());
        }
    }

    @Override // com.alibaba.fastjson2.reader.FieldReader
    public boolean supportAcceptType(Class cls) {
        return cls == Date.class || cls == String.class;
    }
}
