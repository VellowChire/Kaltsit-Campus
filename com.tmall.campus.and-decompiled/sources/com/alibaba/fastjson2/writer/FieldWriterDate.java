package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.time.DateTimeException;
import com.alibaba.fastjson2.time.DateTimeFormatter;
import com.alibaba.fastjson2.time.Instant;
import com.alibaba.fastjson2.time.LocalDate;
import com.alibaba.fastjson2.time.LocalDateTime;
import com.alibaba.fastjson2.time.LocalTime;
import com.alibaba.fastjson2.time.ZoneId;
import com.alibaba.fastjson2.time.ZonedDateTime;
import com.alibaba.fastjson2.util.DateUtils;
import com.alibaba.fastjson2.util.IOUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Date;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FieldWriterDate<T> extends FieldWriter<T> {
    public volatile char[] cacheFormat19UTF16;
    public volatile byte[] cacheFormat19UTF8;
    public ObjectWriter dateWriter;
    public final boolean formatISO8601;
    public final boolean formatMillis;
    public final boolean formatUnixTime;
    public DateTimeFormatter formatter;
    public final boolean formatyyyyMMdd8;
    public final boolean formatyyyyMMddhhmmss14;
    public final boolean formatyyyyMMddhhmmss19;
    public static AtomicReferenceFieldUpdater<FieldWriterDate, byte[]> CACHE_UTF8_UPDATER = AtomicReferenceFieldUpdater.newUpdater(FieldWriterDate.class, byte[].class, "cacheFormat19UTF8");
    public static AtomicReferenceFieldUpdater<FieldWriterDate, char[]> CACHE_UTF16_UPDATER = AtomicReferenceFieldUpdater.newUpdater(FieldWriterDate.class, char[].class, "cacheFormat19UTF16");

    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FieldWriterDate(String str, int i, long j, String str2, String str3, Type type, Class cls, Field field, Method method) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        super(str, i, j, str2, str3, type, cls, field, method);
        boolean z6 = false;
        if (str2 != null) {
            z2 = true;
            switch (str2) {
                case "millis":
                    z = false;
                    z3 = false;
                    z5 = false;
                    z4 = false;
                    z6 = true;
                    z2 = z4;
                    break;
                case "unixtime":
                    z3 = false;
                    z5 = false;
                    z4 = false;
                    z = true;
                    z2 = z4;
                    break;
                case "yyyyMMdd":
                    z = false;
                    z5 = false;
                    z4 = false;
                    z3 = true;
                    z2 = z4;
                    break;
                case "yyyy-MM-dd HH:mm:ss":
                    z = false;
                    z3 = false;
                    z5 = false;
                    z4 = true;
                    z2 = false;
                    break;
                case "yyyyMMddHHmmss":
                    z = false;
                    z3 = false;
                    z4 = false;
                    z5 = true;
                    z2 = z4;
                    break;
                case "iso8601":
                    z = false;
                    z3 = false;
                    z5 = z3;
                    z4 = z5;
                    break;
                default:
                    z = false;
                    z2 = false;
                    z3 = false;
                    z5 = z3;
                    z4 = z5;
                    break;
            }
        }
        this.formatMillis = z6;
        this.formatISO8601 = z2;
        this.formatUnixTime = z;
        this.formatyyyyMMdd8 = z3;
        this.formatyyyyMMddhhmmss14 = z5;
        this.formatyyyyMMddhhmmss19 = z4;
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public boolean isDateFormatMillis() {
        return this.formatMillis;
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public boolean isDateFormatISO8601() {
        return this.formatISO8601;
    }

    public DateTimeFormatter getFormatter() {
        String str;
        if (this.formatter == null && (str = this.format) != null && !this.formatMillis && !this.formatISO8601 && !this.formatUnixTime) {
            this.formatter = DateTimeFormatter.ofPattern(str);
        }
        return this.formatter;
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public ObjectWriter getObjectWriter(JSONWriter jSONWriter, Class cls) {
        if (cls == this.fieldClass) {
            ObjectWriterProvider objectWriterProvider = jSONWriter.context.provider;
            if (this.dateWriter == null) {
                if ((objectWriterProvider.userDefineMask & 16) != 0) {
                    this.dateWriter = objectWriterProvider.getObjectWriter(cls, cls, false);
                } else {
                    if (this.format == null) {
                        ObjectWriterImplDate objectWriterImplDate = ObjectWriterImplDate.INSTANCE;
                        this.dateWriter = objectWriterImplDate;
                        return objectWriterImplDate;
                    }
                    ObjectWriterImplDate objectWriterImplDate2 = new ObjectWriterImplDate(this.format, null);
                    this.dateWriter = objectWriterImplDate2;
                    return objectWriterImplDate2;
                }
            }
            return this.dateWriter;
        }
        return jSONWriter.getObjectWriter(cls);
    }

    public void writeDate(JSONWriter jSONWriter, long j) {
        int offsetTotalSeconds;
        long j2;
        LocalDateTime localDateTime;
        LocalDate localDate;
        int i;
        String ymdhms19;
        LocalDate localDate2;
        int i2;
        if (jSONWriter.jsonb) {
            writeFieldName(jSONWriter);
            jSONWriter.writeMillis(j);
            return;
        }
        JSONWriter.Context context = jSONWriter.context;
        if (this.formatUnixTime || (this.format == null && context.isDateFormatUnixTime())) {
            writeFieldName(jSONWriter);
            jSONWriter.writeInt64(j / 1000);
            return;
        }
        if (this.formatMillis || (this.format == null && context.isDateFormatMillis())) {
            writeFieldName(jSONWriter);
            jSONWriter.writeInt64(j);
            return;
        }
        ZoneId zoneId = context.getZoneId();
        String dateFormat = this.format;
        if (dateFormat == null) {
            dateFormat = context.getDateFormat();
        }
        boolean z = this.formatyyyyMMddhhmmss19 || (context.isFormatyyyyMMddhhmmss19() && this.format == null);
        if (dateFormat == null || this.formatyyyyMMddhhmmss14 || z) {
            long jFloorDiv = IOUtils.floorDiv(j, 1000L);
            if (ZoneId.SHANGHAI_ZONE_ID.equals(zoneId)) {
                offsetTotalSeconds = DateUtils.getShanghaiZoneOffsetTotalSeconds(jFloorDiv);
            } else {
                offsetTotalSeconds = zoneId.getOffsetTotalSeconds(Instant.ofEpochMilli(j));
            }
            long j3 = jFloorDiv + ((long) offsetTotalSeconds);
            long jFloorDiv2 = IOUtils.floorDiv(j3, 86400L);
            int iFloorMod = (int) IOUtils.floorMod(j3, 86400L);
            long j4 = jFloorDiv2 + 719468;
            if (j4 < 0) {
                long j5 = ((jFloorDiv2 + 719469) / 146097) - 1;
                j2 = j5 * 400;
                j4 += (-j5) * 146097;
            } else {
                j2 = 0;
            }
            long j6 = ((j4 * 400) + 591) / 146097;
            long j7 = j4 - ((((j6 * 365) + (j6 / 4)) - (j6 / 100)) + (j6 / 400));
            if (j7 < 0) {
                j6--;
                j7 = j4 - ((((365 * j6) + (j6 / 4)) - (j6 / 100)) + (j6 / 400));
            }
            long j8 = j6 + j2;
            int i3 = (int) j7;
            int i4 = ((i3 * 5) + 2) / 153;
            int i5 = ((i4 + 2) % 12) + 1;
            int i6 = 1 + (i3 - (((i4 * 306) + 5) / 10));
            int iCheckYear = LocalDateTime.checkYear(j8 + ((long) (i4 / 10)));
            long j9 = iFloorMod;
            if (j9 < 0 || j9 > 86399) {
                throw new DateTimeException("Invalid secondOfDay " + j9);
            }
            int i7 = (int) (j9 / 3600);
            long j10 = j9 - ((long) (i7 * 3600));
            int i8 = (int) (j10 / 60);
            int i9 = (int) (j10 - ((long) (i8 * 60)));
            if (iCheckYear >= 0 && iCheckYear <= 9999) {
                if (this.formatyyyyMMddhhmmss14) {
                    writeFieldName(jSONWriter);
                    jSONWriter.writeDateTime14(iCheckYear, i5, i6, i7, i8, i9);
                    return;
                }
                if (z) {
                    writeFieldName(jSONWriter);
                    jSONWriter.writeDateTime19(iCheckYear, i5, i6, i7, i8, i9);
                    return;
                }
                int iFloorMod2 = (int) IOUtils.floorMod(j, 1000L);
                if (iFloorMod2 != 0) {
                    int offsetTotalSeconds2 = context.getZoneId().getOffsetTotalSeconds(Instant.ofEpochMilli(j));
                    writeFieldName(jSONWriter);
                    jSONWriter.writeDateTimeISO8601(iCheckYear, i5, i6, i7, i8, i9, iFloorMod2, offsetTotalSeconds2, false);
                    return;
                } else {
                    writeFieldName(jSONWriter);
                    jSONWriter.writeDateTime19(iCheckYear, i5, i6, i7, i8, i9);
                    return;
                }
            }
        }
        writeFieldName(jSONWriter);
        ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(Instant.ofEpochMilli(j), zoneId);
        if ((this.formatISO8601 || (context.isDateFormatISO8601() && this.format == null)) && (i = (localDate = (localDateTime = zonedDateTimeOfInstant.dateTime).date).year) >= 0 && i <= 9999) {
            short s = localDate.monthValue;
            short s2 = localDate.dayOfMonth;
            LocalTime localTime = localDateTime.time;
            jSONWriter.writeDateTimeISO8601(i, s, s2, localTime.hour, localTime.minute, localTime.second, localTime.nano / 1000000, zonedDateTimeOfInstant.offsetSeconds, true);
            return;
        }
        if (this.formatyyyyMMdd8 && (i2 = (localDate2 = zonedDateTimeOfInstant.dateTime.date).year) >= 0 && i2 <= 9999) {
            jSONWriter.writeDateYYYMMDD8(i2, localDate2.monthValue, localDate2.dayOfMonth);
            return;
        }
        DateTimeFormatter formatter = getFormatter();
        if (formatter == null) {
            formatter = context.getDateFormatter();
        }
        Date date = new Date(j);
        if (formatter != null) {
            ymdhms19 = formatter.format(date);
        } else {
            ymdhms19 = DateUtils.formatYMDHMS19(date, jSONWriter.context.getZoneId());
        }
        jSONWriter.writeString(ymdhms19);
    }
}
