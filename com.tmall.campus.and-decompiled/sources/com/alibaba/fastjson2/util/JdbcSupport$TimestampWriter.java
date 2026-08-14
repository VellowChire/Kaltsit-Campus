package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.codec.DateTimeCodec;
import com.alibaba.fastjson2.time.DateTimeFormatter;
import com.alibaba.fastjson2.time.Instant;
import com.alibaba.fastjson2.time.LocalDate;
import com.alibaba.fastjson2.time.LocalDateTime;
import com.alibaba.fastjson2.time.LocalTime;
import com.alibaba.fastjson2.time.ZoneId;
import com.alibaba.fastjson2.time.ZonedDateTime;
import com.alibaba.fastjson2.writer.ObjectWriter;
import java.lang.reflect.Type;
import java.sql.Timestamp;

/* JADX INFO: loaded from: classes2.dex */
public final class JdbcSupport$TimestampWriter extends DateTimeCodec implements ObjectWriter {
    public JdbcSupport$TimestampWriter(String str) {
        super(str);
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void writeJSONB(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            jSONWriter.writeNull();
            return;
        }
        Timestamp timestamp = (Timestamp) obj;
        long time = timestamp.getTime();
        int nanos = timestamp.getNanos();
        if (nanos == 0) {
            jSONWriter.writeMillis(time);
        } else {
            jSONWriter.writeInstant(time, nanos);
        }
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void write(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            jSONWriter.writeNull();
            return;
        }
        JSONWriter.Context context = jSONWriter.context;
        Timestamp timestamp = (Timestamp) obj;
        if (this.formatUnixTime || context.isDateFormatUnixTime()) {
            jSONWriter.writeInt64(timestamp.getTime() / 1000);
            return;
        }
        ZoneId zoneId = context.getZoneId();
        Instant instantM1923of = Instant.m1923of(timestamp);
        ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(instantM1923of, zoneId);
        int offsetTotalSeconds = zoneId.getOffsetTotalSeconds(instantM1923of);
        if (this.formatISO8601 || context.isDateFormatISO8601()) {
            LocalDateTime localDateTime = zonedDateTimeOfInstant.dateTime;
            LocalTime localTime = localDateTime.time;
            int i = localTime.nano;
            if (i % 1000000 == 0) {
                LocalDate localDate = localDateTime.date;
                jSONWriter.writeDateTimeISO8601(localDate.year, localDate.monthValue, localDate.dayOfMonth, localTime.hour, localTime.minute, localTime.second, i / 1000000, offsetTotalSeconds, true);
                return;
            }
        }
        DateTimeFormatter dateFormatter = getDateFormatter();
        if (dateFormatter == null) {
            dateFormatter = context.getDateFormatter();
        }
        if (dateFormatter == null) {
            if (this.formatMillis || context.isDateFormatMillis()) {
                jSONWriter.writeInt64(timestamp.getTime());
                return;
            }
            int nanos = timestamp.getNanos();
            if (nanos == 0) {
                jSONWriter.writeInt64(timestamp.getTime());
                return;
            }
            LocalDateTime localDateTime2 = zonedDateTimeOfInstant.dateTime;
            LocalDate localDate2 = localDateTime2.date;
            int i2 = localDate2.year;
            short s = localDate2.monthValue;
            short s2 = localDate2.dayOfMonth;
            LocalTime localTime2 = localDateTime2.time;
            byte b = localTime2.hour;
            byte b2 = localTime2.minute;
            byte b3 = localTime2.second;
            if (nanos % 1000000 == 0) {
                jSONWriter.writeDateTimeISO8601(i2, s, s2, b, b2, b3, nanos / 1000000, offsetTotalSeconds, false);
                return;
            } else {
                jSONWriter.writeLocalDateTime(localDateTime2);
                return;
            }
        }
        jSONWriter.writeString(dateFormatter.format(zonedDateTimeOfInstant));
    }
}
