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
import java.sql.Time;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public final class JdbcSupport$TimeWriter extends DateTimeCodec implements ObjectWriter {
    public static final JdbcSupport$TimeWriter INSTANCE = new JdbcSupport$TimeWriter(null);

    public JdbcSupport$TimeWriter(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: of */
    public static JdbcSupport$TimeWriter m1935of(String str) {
        if (str == null) {
            return INSTANCE;
        }
        return new JdbcSupport$TimeWriter(str);
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void write(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        String dateFormat;
        if (obj == null) {
            jSONWriter.writeNull();
            return;
        }
        JSONWriter.Context context = jSONWriter.context;
        if (this.formatUnixTime || context.isDateFormatUnixTime()) {
            jSONWriter.writeInt64(((Date) obj).getTime() / 1000);
            return;
        }
        if (this.formatMillis || context.isDateFormatMillis()) {
            jSONWriter.writeInt64(((Time) obj).getTime());
            return;
        }
        if (this.formatISO8601 || context.isDateFormatISO8601()) {
            ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(Instant.ofEpochMilli(((Time) obj).getTime()), ZoneId.UTC);
            int i = zonedDateTimeOfInstant.offsetSeconds;
            LocalDateTime localDateTime = zonedDateTimeOfInstant.dateTime;
            LocalDate localDate = localDateTime.date;
            int i2 = localDate.year;
            short s = localDate.monthValue;
            short s2 = localDate.dayOfMonth;
            LocalTime localTime = localDateTime.time;
            jSONWriter.writeDateTimeISO8601(i2, s, s2, localTime.hour, localTime.minute, localTime.second, 0, i, true);
            return;
        }
        String str = this.format;
        DateTimeFormatter dateFormatter = (str == null || str.contains("dd")) ? null : getDateFormatter();
        if (dateFormatter == null && (dateFormat = context.getDateFormat()) != null && !dateFormat.contains("dd")) {
            dateFormatter = context.getDateFormatter();
        }
        if (dateFormatter == null) {
            jSONWriter.writeString(obj.toString());
        } else {
            jSONWriter.writeString(dateFormatter.format(ZonedDateTime.ofInstant(Instant.ofEpochMilli(((Date) obj).getTime()), context.getZoneId())));
        }
    }
}
