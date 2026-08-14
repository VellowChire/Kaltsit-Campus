package com.alibaba.fastjson2.time;

import com.alibaba.fastjson2.util.DateUtils;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public final class ZoneId {
    public static TimeZone DEFAULT_TIME_ZONE;
    public static ZoneId DEFAULT_ZONE_ID;
    public static final ZoneId OFFSET_8_ZONE_ID = m1931of("+08:00");
    public static final ZoneId SHANGHAI_ZONE_ID;
    public static ZoneId UTC;

    /* JADX INFO: renamed from: id */
    public final String f4409id;
    public final TimeZone timeZone;

    static {
        ZoneId zoneId;
        TimeZone timeZone = TimeZone.getDefault();
        DEFAULT_TIME_ZONE = timeZone;
        ZoneId zoneIdM1932of = m1932of(timeZone);
        DEFAULT_ZONE_ID = zoneIdM1932of;
        if ("Asia/Shanghai".equals(zoneIdM1932of.f4409id)) {
            zoneId = DEFAULT_ZONE_ID;
        } else {
            zoneId = new ZoneId(TimeZone.getTimeZone("Asia/Shanghai"));
        }
        SHANGHAI_ZONE_ID = zoneId;
        UTC = m1931of("Z");
    }

    public ZoneId(TimeZone timeZone) {
        this.timeZone = timeZone;
        this.f4409id = timeZone.getID();
    }

    public int getOffsetTotalSeconds(Instant instant) {
        ZoneId zoneId = SHANGHAI_ZONE_ID;
        if (this == zoneId || this.f4409id.equals(zoneId.f4409id)) {
            return DateUtils.getShanghaiZoneOffsetTotalSeconds(instant.epochSecond);
        }
        return this.timeZone.getOffset(instant.epochSecond * 1000) / 1000;
    }

    public int getOffsetTotalSeconds(LocalDateTime localDateTime) {
        TimeZone timeZone = this.timeZone;
        LocalDate localDate = localDateTime.date;
        return timeZone.getOffset(0, localDate.year, localDate.monthValue - 1, localDate.dayOfMonth, 1, localDateTime.time.second * 10000) / 1000;
    }

    /* JADX INFO: renamed from: of */
    public static ZoneId m1932of(TimeZone timeZone) {
        return new ZoneId(timeZone);
    }

    /* JADX INFO: renamed from: of */
    public static ZoneId m1931of(String str) {
        if (str.equals("Asia/Shanghai")) {
            return SHANGHAI_ZONE_ID;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == '+' || cCharAt == '-') {
            str = "GMT" + str;
        } else if (cCharAt == 'Z' && str.length() == 1) {
            str = AtomString.ATOM_EXT_UTC;
        }
        return m1932of(TimeZone.getTimeZone(str));
    }
}
