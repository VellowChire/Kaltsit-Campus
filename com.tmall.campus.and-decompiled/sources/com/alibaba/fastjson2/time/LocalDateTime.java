package com.alibaba.fastjson2.time;

import com.alibaba.fastjson2.util.DateUtils;
import com.alibaba.fastjson2.util.IOUtils;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.sql.Timestamp;
import java.util.Arrays;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public final class LocalDateTime {
    public final LocalDate date;
    public final LocalTime time;

    public LocalDateTime(LocalDate localDate, LocalTime localTime) {
        this.date = localDate;
        this.time = localTime;
    }

    public static LocalDateTime ofEpochSecond(long j, int i, int i2) {
        long j2 = i;
        checkNanoOfSecond(j2);
        long j3 = j + ((long) i2);
        return new LocalDateTime(LocalDate.ofEpochDay(IOUtils.floorDiv(j3, 86400L)), LocalTime.ofNanoOfDay((((long) ((int) IOUtils.floorMod(j3, 86400L))) * C11367C.NANOS_PER_SECOND) + j2));
    }

    /* JADX INFO: renamed from: of */
    public static LocalDateTime m1928of(LocalDate localDate, LocalTime localTime) {
        if (localDate == null) {
            throw new NullPointerException(MUSConstants.DATE);
        }
        if (localTime == null) {
            throw new NullPointerException("time");
        }
        return new LocalDateTime(localDate, localTime);
    }

    /* JADX INFO: renamed from: of */
    public static LocalDateTime m1926of(int i, int i2, int i3, int i4, int i5, int i6) {
        return new LocalDateTime(LocalDate.m1925of(i, i2, i3), LocalTime.m1929of(i4, i5, i6));
    }

    /* JADX INFO: renamed from: of */
    public static LocalDateTime m1927of(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        return new LocalDateTime(LocalDate.m1925of(i, i2, i3), LocalTime.m1930of(i4, i5, i6, i7));
    }

    public Timestamp toTimestamp() {
        LocalDate localDate = this.date;
        int i = localDate.year - 1900;
        int i2 = localDate.monthValue - 1;
        short s = localDate.dayOfMonth;
        LocalTime localTime = this.time;
        return new Timestamp(i, i2, s, localTime.hour, localTime.minute, localTime.second, localTime.nano);
    }

    public Instant toInstant(ZoneId zoneId) {
        Calendar calendar = Calendar.getInstance(zoneId.timeZone);
        LocalDate localDate = this.date;
        int i = localDate.year;
        int i2 = localDate.monthValue - 1;
        short s = localDate.dayOfMonth;
        LocalTime localTime = this.time;
        calendar.set(i, i2, s, localTime.hour, localTime.minute, localTime.second);
        return Instant.ofEpochSecond(calendar.getTime().getTime() / 1000, this.time.nano);
    }

    public static LocalDateTime ofInstant(Instant instant, ZoneId zoneId) {
        if (instant == null) {
            throw new NullPointerException("instant");
        }
        if (zoneId == null) {
            throw new NullPointerException("zone");
        }
        return ofEpochSecond(instant.epochSecond, instant.nanos, zoneId.getOffsetTotalSeconds(instant));
    }

    public static int checkYear(long j) {
        if (j >= -999999999 && j <= 999999999) {
            return (int) j;
        }
        throw new DateTimeException("Invalid value for year (valid values [-999_999_999, 999_999_999]): " + j);
    }

    public static void checkSecondOfDay(long j) {
        if (j < 0 || j > 86399999999999L) {
            throw new DateTimeException("Invalid value for year (valid values [0, 86399999999999]): " + j);
        }
    }

    public static void checkNanoOfSecond(long j) {
        if (j < 0 || j > 999999999) {
            throw new DateTimeException("Invalid value for year (valid values [0, 999_999_999]): " + j);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || LocalDateTime.class != obj.getClass()) {
            return false;
        }
        LocalDateTime localDateTime = (LocalDateTime) obj;
        LocalDate localDate = this.date;
        LocalDate localDate2 = localDateTime.date;
        if (localDate == localDate2) {
            return true;
        }
        if (localDate != null && localDate.equals(localDate2) && this.time == localDateTime.time) {
            return true;
        }
        LocalTime localTime = this.time;
        return localTime != null && localTime.equals(localDateTime.time);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.date, this.time});
    }

    public String toString() {
        return DateUtils.format(this, "yyyy-MM-dd HH:mm:ss");
    }
}
