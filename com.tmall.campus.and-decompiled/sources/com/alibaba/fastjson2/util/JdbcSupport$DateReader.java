package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.ObjectReaderImplDate;
import com.alibaba.fastjson2.time.DateTimeFormatter;
import com.alibaba.fastjson2.time.Instant;
import com.alibaba.fastjson2.time.LocalDateTime;
import com.alibaba.fastjson2.time.LocalTime;
import com.alibaba.fastjson2.time.ZonedDateTime;
import java.lang.reflect.Type;
import java.sql.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class JdbcSupport$DateReader extends ObjectReaderImplDate {
    public JdbcSupport$DateReader(String str, Locale locale) {
        super(str, locale);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReaderImplDate, com.alibaba.fastjson2.reader.ObjectReader
    public Object readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        return readObject(jSONReader, type, obj, j);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReaderImplDate, com.alibaba.fastjson2.reader.ObjectReader
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        Instant instant;
        if (jSONReader.isInt()) {
            long int64Value = jSONReader.readInt64Value();
            if (this.formatUnixTime) {
                int64Value *= 1000;
            }
            return new Date(int64Value);
        }
        if (jSONReader.readIfNull()) {
            return null;
        }
        if (this.formatUnixTime && jSONReader.isString()) {
            return new Date(Long.parseLong(jSONReader.readString()) * 1000);
        }
        if (this.format == null || this.formatISO8601 || this.formatMillis) {
            LocalDateTime localDateTime = jSONReader.readLocalDateTime();
            if (localDateTime != null) {
                return new Date(localDateTime.toInstant(jSONReader.getZoneId()).toEpochMilli());
            }
            if (jSONReader.wasNull()) {
                return null;
            }
            long millisFromString = jSONReader.readMillisFromString();
            if (millisFromString == 0 && jSONReader.wasNull()) {
                return null;
            }
            return new Date(millisFromString);
        }
        String string = jSONReader.readString();
        if (string.isEmpty()) {
            return null;
        }
        DateTimeFormatter dateFormatter = getDateFormatter();
        if (!this.formatHasHour) {
            instant = ZonedDateTime.m1934of(LocalDateTime.m1928of(dateFormatter.parseLocalDate(string), LocalTime.MIN), jSONReader.context.getZoneId()).toInstant();
        } else {
            instant = ZonedDateTime.m1934of(dateFormatter.parseLocalDateTime(string), jSONReader.context.getZoneId()).toInstant();
        }
        return new Date(instant.toEpochMilli());
    }
}
