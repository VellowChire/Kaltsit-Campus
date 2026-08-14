package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.codec.DateTimeCodec;
import com.alibaba.fastjson2.time.Instant;
import com.alibaba.fastjson2.time.LocalDate;
import com.alibaba.fastjson2.time.LocalDateTime;
import com.alibaba.fastjson2.time.LocalTime;
import com.alibaba.fastjson2.time.ZonedDateTime;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectWriterImplCalendar extends DateTimeCodec implements ObjectWriter {
    public static final ObjectWriterImplCalendar INSTANCE = new ObjectWriterImplCalendar(null, null);

    public ObjectWriterImplCalendar(String str, Locale locale) {
        super(str, locale);
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void writeJSONB(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            jSONWriter.writeNull();
        } else {
            jSONWriter.writeMillis(((Calendar) obj).getTimeInMillis());
        }
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void write(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            jSONWriter.writeNull();
            return;
        }
        JSONWriter.Context context = jSONWriter.context;
        Calendar calendar = (Calendar) obj;
        long timeInMillis = calendar.getTimeInMillis();
        if (this.formatUnixTime || (this.format == null && context.isDateFormatUnixTime())) {
            jSONWriter.writeInt64(timeInMillis / 1000);
            return;
        }
        if (this.format == null && context.isDateFormatMillis()) {
            jSONWriter.writeInt64(timeInMillis);
            return;
        }
        ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(Instant.ofEpochMilli(timeInMillis), context.getZoneId());
        int i = zonedDateTimeOfInstant.offsetSeconds;
        int i2 = zonedDateTimeOfInstant.dateTime.date.year;
        if (i2 >= 0 && i2 <= 9999) {
            if (this.format == null && context.isDateFormatISO8601()) {
                LocalDateTime localDateTime = zonedDateTimeOfInstant.dateTime;
                LocalDate localDate = localDateTime.date;
                short s = localDate.monthValue;
                short s2 = localDate.dayOfMonth;
                LocalTime localTime = localDateTime.time;
                jSONWriter.writeDateTimeISO8601(i2, s, s2, localTime.hour, localTime.minute, localTime.second, localTime.nano / 1000000, i, true);
                return;
            }
            String dateFormat = this.format;
            if (dateFormat == null) {
                dateFormat = context.getDateFormat();
            }
            if (dateFormat == null) {
                LocalDateTime localDateTime2 = zonedDateTimeOfInstant.dateTime;
                LocalDate localDate2 = localDateTime2.date;
                short s3 = localDate2.monthValue;
                short s4 = localDate2.dayOfMonth;
                LocalTime localTime2 = localDateTime2.time;
                byte b = localTime2.hour;
                byte b2 = localTime2.minute;
                byte b3 = localTime2.second;
                int i3 = localTime2.nano;
                if (i3 == 0) {
                    jSONWriter.writeDateTime19(i2, s3, s4, b, b2, b3);
                    return;
                } else {
                    jSONWriter.writeDateTimeISO8601(i2, s3, s4, b, b2, b3, i3 / 1000000, i, false);
                    return;
                }
            }
        }
        String dateFormat2 = this.format;
        if (dateFormat2 == null) {
            dateFormat2 = jSONWriter.context.getDateFormat();
        }
        jSONWriter.writeString(new SimpleDateFormat(dateFormat2).format(calendar.getTime()));
    }
}
