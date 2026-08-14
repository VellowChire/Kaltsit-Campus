package com.alibaba.fastjson2.time;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.util.DateUtils;
import com.ubixnow.ooooo.oOO000o;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class DateTimeFormatter {
    public final Locale locale;
    public final String pattern;
    public final PatternType type;

    public DateTimeFormatter(String str, Locale locale) {
        this(str, locale, null);
    }

    public DateTimeFormatter(String str, Locale locale, ZoneId zoneId) {
        PatternType patternType;
        if (str == null) {
            throw new IllegalArgumentException("pattern is null");
        }
        this.pattern = str;
        this.locale = locale;
        switch (str) {
            case "HH:mm:ss":
                patternType = PatternType.P8_2;
                break;
            case "d.M.yyyy":
                patternType = PatternType.P8_4;
                break;
            case "yyyy-MM-dd HH:mm:ss.SSSSSSSSS":
                patternType = PatternType.P29;
                break;
            case "yyyy-MMM-dd":
                patternType = PatternType.P11;
                break;
            case "yyyy-M-d":
                patternType = PatternType.P8_1;
                break;
            case "yyyy/M/d":
                patternType = PatternType.P8_5;
                break;
            case "yyyyMMdd":
                patternType = PatternType.P8;
                break;
            case "yyyy-MM-dd":
                patternType = PatternType.P10;
                break;
            case "yyyy/MM/dd":
                patternType = PatternType.P10_1;
                break;
            case "yyyy-M-dd":
                patternType = PatternType.P9;
                break;
            case "yyyy-MM-d":
                patternType = PatternType.P9_1;
                break;
            case "yyyy/MM/dd HH:mm:ss":
                patternType = PatternType.P19_1;
                break;
            case "yyyy-MM-dd HH:mm:ss":
                patternType = PatternType.P19;
                break;
            case "yyyyMMddHHmmss":
                patternType = PatternType.P14;
                break;
            case "dd.MM.yyyy HH:mm:ss":
                patternType = PatternType.P19_3;
                break;
            case "yyyyMMddHHmm":
                patternType = PatternType.P12;
                break;
            case "d-M-yyyy":
                patternType = PatternType.P8_3;
                break;
            case "yyyy-MM-dd'T'HH:mm:ss":
            case "yyyy-MM-ddTHH:mm:ss":
                patternType = PatternType.P19_2;
                break;
            case "HHmmss":
                patternType = PatternType.P6;
                break;
            default:
                patternType = PatternType.OTHER;
                break;
        }
        this.type = patternType;
    }

    public String format(LocalDateTime localDateTime) {
        throw new JSONException("TODO : " + this.pattern);
    }

    /* JADX INFO: renamed from: com.alibaba.fastjson2.time.DateTimeFormatter$1 */
    public static /* synthetic */ class C34051 {

        /* JADX INFO: renamed from: $SwitchMap$com$alibaba$fastjson2$time$DateTimeFormatter$PatternType */
        public static final /* synthetic */ int[] f4405xa9fcdabf;

        static {
            int[] iArr = new int[PatternType.values().length];
            f4405xa9fcdabf = iArr;
            try {
                iArr[PatternType.P8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4405xa9fcdabf[PatternType.P9.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4405xa9fcdabf[PatternType.P10.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4405xa9fcdabf[PatternType.P19.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4405xa9fcdabf[PatternType.P6.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4405xa9fcdabf[PatternType.P8_2.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4405xa9fcdabf[PatternType.P29.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f4405xa9fcdabf[PatternType.P8_1.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f4405xa9fcdabf[PatternType.P8_3.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f4405xa9fcdabf[PatternType.P8_4.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f4405xa9fcdabf[PatternType.P8_5.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f4405xa9fcdabf[PatternType.P9_1.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f4405xa9fcdabf[PatternType.P10_1.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f4405xa9fcdabf[PatternType.P12.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f4405xa9fcdabf[PatternType.P14.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f4405xa9fcdabf[PatternType.P19_1.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f4405xa9fcdabf[PatternType.P19_2.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f4405xa9fcdabf[PatternType.P19_3.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    public String format(ZonedDateTime zonedDateTime) {
        switch (C34051.f4405xa9fcdabf[this.type.ordinal()]) {
            case 2:
                LocalDate localDate = zonedDateTime.dateTime.date;
                return DateUtils.formatYMD9(localDate.year, localDate.monthValue, localDate.dayOfMonth);
            case 3:
                return DateUtils.formatYMD10(zonedDateTime.dateTime.date);
            case 4:
                return DateUtils.formatYMDHMS19(zonedDateTime.dateTime);
            case 5:
                return DateUtils.formatHMS6(zonedDateTime.dateTime.time);
            case 6:
                return DateUtils.formatHMS8(zonedDateTime.dateTime.time);
            case 7:
                return DateUtils.formatYMDHMS29(zonedDateTime.dateTime);
            default:
                return getFormat(ZoneId.DEFAULT_ZONE_ID).format(new Date(zonedDateTime.toEpochMilli()));
        }
    }

    public String format(Date date) {
        SimpleDateFormat simpleDateFormat;
        int i = C34051.f4405xa9fcdabf[this.type.ordinal()];
        if (i == 3) {
            return DateUtils.formatYMD10(date.getTime(), ZoneId.DEFAULT_ZONE_ID);
        }
        if (i == 4) {
            return DateUtils.formatYMDHMS19(date, ZoneId.DEFAULT_ZONE_ID);
        }
        if (this.locale == null) {
            simpleDateFormat = new SimpleDateFormat(this.pattern);
        } else {
            simpleDateFormat = new SimpleDateFormat(this.pattern, this.locale);
        }
        return simpleDateFormat.format(date);
    }

    public Date parseDate(String str, ZoneId zoneId) {
        try {
            return getFormat(zoneId).parse(str);
        } catch (ParseException e) {
            throw new JSONException("parse error, format " + this.pattern, e);
        }
    }

    public final SimpleDateFormat getFormat(ZoneId zoneId) {
        SimpleDateFormat simpleDateFormat;
        if (this.locale == null) {
            simpleDateFormat = new SimpleDateFormat(this.pattern);
        } else {
            simpleDateFormat = new SimpleDateFormat(this.pattern, this.locale);
        }
        simpleDateFormat.setTimeZone(zoneId.timeZone);
        return simpleDateFormat;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public LocalDate parseLocalDate(String str) {
        byte[] bytes = str.getBytes();
        int i = C34051.f4405xa9fcdabf[this.type.ordinal()];
        if (i == 1) {
            if (bytes.length == 8) {
                return DateUtils.parseLocalDate8(bytes, 0);
            }
            if (bytes.length == 9) {
                return DateUtils.parseLocalDate9(bytes, 0);
            }
            if (bytes.length == 10) {
                return DateUtils.parseLocalDate10(bytes, 0);
            }
        } else if (i == 2) {
            if (bytes.length == 9) {
                return DateUtils.parseLocalDate9(bytes, 0);
            }
            if (bytes.length == 10) {
                return DateUtils.parseLocalDate10(bytes, 0);
            }
        } else {
            if (i != 3) {
                switch (i) {
                }
            }
            return DateUtils.parseLocalDate10(bytes, 0);
        }
        throw new JSONException("TODO : " + this.pattern);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public LocalDateTime parseLocalDateTime(String str) {
        LocalDateTime localDateTime19;
        byte[] bytes = str.getBytes();
        int i = C34051.f4405xa9fcdabf[this.type.ordinal()];
        if (i != 4) {
            switch (i) {
                case 14:
                    localDateTime19 = DateUtils.parseLocalDateTime12(bytes, 0);
                    break;
                case 15:
                    localDateTime19 = DateUtils.parseLocalDateTime14(bytes, 0);
                    break;
                case 16:
                case 17:
                case 18:
                    localDateTime19 = DateUtils.parseLocalDateTime19(bytes, 0);
                    break;
                default:
                    localDateTime19 = null;
                    break;
            }
        }
        if (localDateTime19 != null) {
            return localDateTime19;
        }
        try {
            return ZonedDateTime.ofInstant(Instant.m1924of(getFormat(ZoneId.DEFAULT_ZONE_ID).parse(str)), ZoneId.DEFAULT_ZONE_ID).dateTime;
        } catch (ParseException unused) {
            throw new JSONException("parse error, format " + this.pattern + ", input " + str);
        }
    }

    public ZonedDateTime parseZonedDateTime(String str) {
        try {
            return ZonedDateTime.ofInstant(Instant.m1924of(getFormat(ZoneId.DEFAULT_ZONE_ID).parse(str)), ZoneId.DEFAULT_ZONE_ID);
        } catch (ParseException unused) {
            throw new JSONException("parse error, format " + this.pattern + ", input " + str);
        }
    }

    public LocalTime parseLocalTime(String str) {
        int i = C34051.f4405xa9fcdabf[this.type.ordinal()];
        if (i != 1) {
            if (i == 5) {
                return DateUtils.parseLocalTime6(str, 0);
            }
            if (i != 6) {
                throw new JSONException("TODO " + this.pattern);
            }
        }
        return DateUtils.parseLocalTime8(str.getBytes(), 0);
    }

    public static DateTimeFormatter ofPattern(String str) {
        return new DateTimeFormatter(str, null);
    }

    public static DateTimeFormatter ofPattern(String str, Locale locale) {
        return new DateTimeFormatter(str, locale);
    }

    public enum PatternType {
        P6("HHmmss"),
        P8("yyyyMMdd"),
        P8_1("yyyy-M-d"),
        P8_2("HH:mm:ss"),
        P8_3("d-M-yyyy"),
        P8_4("d.M.yyyy"),
        P8_5("yyyy/M/d"),
        P9("yyyy-M-dd"),
        P9_1("yyyy-MM-d"),
        P10(oOO000o.OooO00o),
        P10_1("yyyy/MM/dd"),
        P11("yyyy-MMM-dd"),
        P12("yyyyMMddHHmm"),
        P14("yyyyMMddHHmmss"),
        P19("yyyy-MM-dd HH:mm:ss"),
        P19_1("yyyy/MM/dd HH:mm:ss"),
        P19_2("yyyy-MM-dd'T'HH:mm:ss"),
        P19_3("dd.MM.yyyy HH:mm:ss"),
        P29("yyyy-MM-dd HH:mm:ss.SSSSSSSSS"),
        OTHER("");

        final String pattern;

        PatternType(String str) {
            this.pattern = str;
        }
    }
}
