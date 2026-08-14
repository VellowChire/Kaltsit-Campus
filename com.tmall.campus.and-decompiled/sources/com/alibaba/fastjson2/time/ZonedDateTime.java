package com.alibaba.fastjson2.time;

import com.alibaba.fastjson2.util.DateUtils;
import java.util.Arrays;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public final class ZonedDateTime {
    public final LocalDateTime dateTime;
    public final int offsetSeconds;
    public final ZoneId zone;

    public ZonedDateTime(LocalDateTime localDateTime, int i, ZoneId zoneId) {
        this.dateTime = localDateTime;
        this.offsetSeconds = i;
        this.zone = zoneId;
    }

    public static ZonedDateTime ofInstant(Instant instant, ZoneId zoneId) {
        return create(instant.epochSecond, instant.nanos, zoneId);
    }

    /* JADX INFO: renamed from: of */
    public static ZonedDateTime m1934of(LocalDateTime localDateTime, ZoneId zoneId) {
        return ofLocal(localDateTime, zoneId);
    }

    /* JADX INFO: renamed from: of */
    public static ZonedDateTime m1933of(LocalDate localDate, LocalTime localTime, ZoneId zoneId) {
        return ofLocal(LocalDateTime.m1928of(localDate, localTime), zoneId);
    }

    public static ZonedDateTime ofLocal(LocalDateTime localDateTime, ZoneId zoneId) {
        return new ZonedDateTime(localDateTime, zoneId.getOffsetTotalSeconds(localDateTime.toInstant(zoneId)), zoneId);
    }

    public static ZonedDateTime create(long j, int i, ZoneId zoneId) {
        int offsetTotalSeconds = zoneId.getOffsetTotalSeconds(Instant.ofEpochSecond(j, i));
        return new ZonedDateTime(LocalDateTime.ofEpochSecond(j, i, offsetTotalSeconds), offsetTotalSeconds, zoneId);
    }

    public Instant toInstant() {
        return Instant.ofEpochSecond(toEpochMilli() / 1000, this.dateTime.time.nano);
    }

    public long toEpochSecond() {
        return toEpochMilli() / 1000;
    }

    public long toEpochMilli() {
        LocalDateTime localDateTime = this.dateTime;
        LocalDate localDate = localDateTime.date;
        LocalTime localTime = localDateTime.time;
        ZoneId zoneId = this.zone;
        if (zoneId == ZoneId.SHANGHAI_ZONE_ID || zoneId.f4409id.equals("Asia/Shanghai")) {
            long jUtcSeconds = DateUtils.utcSeconds(localDate.year, localDate.monthValue, localDate.dayOfMonth, localTime.hour, localTime.minute, localTime.second);
            return ((jUtcSeconds - ((long) (jUtcSeconds >= 684900000 ? 28800 : DateUtils.getShanghaiZoneOffsetTotalSeconds(jUtcSeconds)))) * 1000) + ((long) (localTime.nano / 1000000));
        }
        Calendar calendar = Calendar.getInstance(this.zone.timeZone);
        calendar.set(localDate.year, localDate.monthValue - 1, localDate.dayOfMonth, localTime.hour, localTime.minute, localTime.second);
        calendar.set(14, localTime.nano / 1000000);
        return calendar.getTimeInMillis();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ZonedDateTime.class != obj.getClass()) {
            return false;
        }
        ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
        LocalDateTime localDateTime = this.dateTime;
        LocalDateTime localDateTime2 = zonedDateTime.dateTime;
        if (localDateTime == localDateTime2) {
            return true;
        }
        if (localDateTime != null && localDateTime.equals(localDateTime2) && this.offsetSeconds == zonedDateTime.offsetSeconds && this.zone == zonedDateTime.zone) {
            return true;
        }
        ZoneId zoneId = this.zone;
        return zoneId != null && zoneId.equals(zonedDateTime.zone);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.dateTime, Integer.valueOf(this.offsetSeconds), this.zone});
    }
}
