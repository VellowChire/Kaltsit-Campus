package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.ObjectReaderImplDate;
import com.alibaba.fastjson2.time.DateTimeFormatter;
import com.alibaba.fastjson2.time.LocalDate;
import com.alibaba.fastjson2.time.LocalDateTime;
import com.alibaba.fastjson2.time.LocalTime;
import com.alibaba.fastjson2.time.ZonedDateTime;
import java.lang.reflect.Type;
import java.sql.Time;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class JdbcSupport$TimeReader extends ObjectReaderImplDate {
    public JdbcSupport$TimeReader(String str, Locale locale) {
        super(str, locale);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReaderImplDate, com.alibaba.fastjson2.reader.ObjectReader
    public Object readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        return readObject(jSONReader, type, obj, j);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReaderImplDate, com.alibaba.fastjson2.reader.ObjectReader
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        ZonedDateTime zonedDateTime;
        LocalDateTime localDateTime;
        if (jSONReader.isInt()) {
            long int64Value = jSONReader.readInt64Value();
            if (this.formatUnixTime) {
                int64Value *= 1000;
            }
            return new Time(int64Value);
        }
        if (jSONReader.readIfNull()) {
            return null;
        }
        if (this.formatISO8601 || this.formatMillis) {
            return new Time(jSONReader.readMillisFromString());
        }
        if (this.formatUnixTime) {
            return new Time(jSONReader.readInt64().longValue() * 1000);
        }
        if (this.format != null) {
            DateTimeFormatter dateFormatter = getDateFormatter(jSONReader.getLocale());
            if (dateFormatter != null) {
                String string = jSONReader.readString();
                if (string.isEmpty()) {
                    return null;
                }
                if (!this.formatHasHour) {
                    localDateTime = LocalDateTime.m1928of(dateFormatter.parseLocalDate(string), LocalTime.MIN);
                } else if (!this.formatHasDay) {
                    localDateTime = LocalDateTime.m1928of(LocalDate.m1925of(1970, 1, 1), dateFormatter.parseLocalTime(string));
                } else {
                    localDateTime = dateFormatter.parseLocalDateTime(string);
                }
                zonedDateTime = ZonedDateTime.m1934of(localDateTime, jSONReader.context.getZoneId());
            } else {
                zonedDateTime = jSONReader.readZonedDateTime();
            }
            return new Time(zonedDateTime.toInstant().toEpochMilli());
        }
        String string2 = jSONReader.readString();
        if ("0000-00-00".equals(string2) || "0000-00-00 00:00:00".equals(string2)) {
            return new Time(0L);
        }
        if (string2.isEmpty() || "null".equals(string2)) {
            return null;
        }
        return Time.valueOf(string2);
    }
}
