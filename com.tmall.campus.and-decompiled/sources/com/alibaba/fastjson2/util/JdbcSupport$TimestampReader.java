package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.ObjectReaderImplDate;
import com.alibaba.fastjson2.time.DateTimeFormatter;
import com.alibaba.fastjson2.time.Instant;
import com.alibaba.fastjson2.time.LocalDateTime;
import com.alibaba.fastjson2.time.LocalTime;
import com.alibaba.fastjson2.time.ZonedDateTime;
import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class JdbcSupport$TimestampReader extends ObjectReaderImplDate {
    public JdbcSupport$TimestampReader(String str, Locale locale) {
        super(str, locale);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReaderImplDate, com.alibaba.fastjson2.reader.ObjectReader
    public Object readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        if (jSONReader.isInt()) {
            long int64Value = jSONReader.readInt64Value();
            if (this.formatUnixTime) {
                int64Value *= 1000;
            }
            return createTimestamp(int64Value, 0);
        }
        if (jSONReader.readIfNull()) {
            return null;
        }
        return readObject(jSONReader, type, obj, j);
    }

    public Object createTimestamp(long j, int i) {
        Timestamp timestamp = new Timestamp(j);
        if (i != 0) {
            timestamp.setNanos(i);
        }
        return timestamp;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReaderImplDate, com.alibaba.fastjson2.reader.ObjectReader
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        Instant instant;
        if (jSONReader.isInt()) {
            long int64Value = jSONReader.readInt64Value();
            if (this.formatUnixTime) {
                int64Value *= 1000;
            }
            return createTimestamp(int64Value, 0);
        }
        if (jSONReader.nextIfNullOrEmptyString()) {
            return null;
        }
        if (this.format == null || this.formatISO8601 || this.formatMillis) {
            LocalDateTime localDateTime = jSONReader.readLocalDateTime();
            if (localDateTime != null) {
                return localDateTime.toTimestamp();
            }
            if (jSONReader.wasNull()) {
                return null;
            }
            long millisFromString = jSONReader.readMillisFromString();
            if (millisFromString == 0 && jSONReader.wasNull()) {
                return null;
            }
            return new Timestamp(millisFromString);
        }
        String string = jSONReader.readString();
        if (string.isEmpty()) {
            return null;
        }
        DateTimeFormatter dateFormatter = getDateFormatter();
        if (!this.formatHasHour) {
            instant = ZonedDateTime.m1934of(LocalDateTime.m1928of(dateFormatter.parseLocalDate(string), LocalTime.MIN), jSONReader.context.getZoneId()).toInstant();
        } else {
            instant = DateUtils.parseLocalDateTime(string, 0, string.length()).toInstant(jSONReader.context.getZoneId());
        }
        return createTimestamp(instant.toEpochMilli(), instant.nanos);
    }
}
