package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.ObjectReaderImplDate;
import com.alibaba.fastjson2.time.DateTimeException;
import com.alibaba.fastjson2.time.DateTimeFormatter;
import com.alibaba.fastjson2.time.Instant;
import com.alibaba.fastjson2.time.LocalDate;
import com.alibaba.fastjson2.time.LocalDateTime;
import com.alibaba.fastjson2.time.LocalTime;
import com.alibaba.fastjson2.time.ZoneId;
import com.alibaba.fastjson2.time.ZonedDateTime;
import com.alibaba.wireless.security.SecExceptionCode;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubixnow.ooooo.oOO000o;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public class DateUtils {
    public static DateTimeFormatter DATE_TIME_FORMATTER_34;
    public static DateTimeFormatter DATE_TIME_FORMATTER_COOKIE;
    public static DateTimeFormatter DATE_TIME_FORMATTER_COOKIE_LOCAL;
    public static DateTimeFormatter DATE_TIME_FORMATTER_RFC_2822;
    public static final int LOCAL_EPOCH_DAY;

    public static class CacheDate10 {
        public static final String[] CACHE = new String[1024];
    }

    public static int getShanghaiZoneOffsetTotalSeconds(long j) {
        if (j >= 684900000) {
            return 28800;
        }
        if (j < 671598000) {
            if (j >= 653450400) {
                return 28800;
            }
            if (j < 640148400) {
                if (j >= 622000800) {
                    return 28800;
                }
                if (j < 608698800) {
                    if (j >= 589946400) {
                        return 28800;
                    }
                    if (j < 577249200) {
                        if (j >= 558496800) {
                            return 28800;
                        }
                        if (j < 545194800) {
                            if (j >= 527047200) {
                                return 28800;
                            }
                            if (j < 515559600) {
                                if (j >= -649987200) {
                                    return 28800;
                                }
                                if (j < -652316400) {
                                    if (j >= -670636800) {
                                        return 28800;
                                    }
                                    if (j < -683852400) {
                                        if (j >= -699580800) {
                                            return 28800;
                                        }
                                        if (j < -716857200) {
                                            if (j >= -733795200) {
                                                return 28800;
                                            }
                                            if (j < -745801200) {
                                                if (j >= -767836800) {
                                                    return 28800;
                                                }
                                                if (j < -881017200) {
                                                    if (j >= -888796800) {
                                                        return 28800;
                                                    }
                                                    if (j < -908838000) {
                                                        if (j >= -922060800) {
                                                            return 28800;
                                                        }
                                                        if (j < -933634800) {
                                                            if (j >= -1585872000) {
                                                                return 28800;
                                                            }
                                                            if (j < -1600642800) {
                                                                return j >= -2177452800L ? 28800 : 29143;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return 32400;
    }

    public static int hourAfterNoon(char c, char c2) {
        if (c != '0') {
            if (c == '1') {
                switch (c2) {
                    case '0':
                        c = '2';
                        c2 = '2';
                        break;
                    case '1':
                        c2 = '3';
                        c = '2';
                        break;
                    case '2':
                        c2 = '4';
                        c = '2';
                        break;
                }
            }
        } else {
            switch (c2) {
                case '0':
                    c2 = '2';
                    c = '1';
                    break;
                case '1':
                    c2 = '3';
                    c = '1';
                    break;
                case '2':
                    c2 = '4';
                    c = '1';
                    break;
                case '3':
                    c2 = '5';
                    c = '1';
                    break;
                case '4':
                    c2 = '6';
                    c = '1';
                    break;
                case '5':
                    c2 = '7';
                    c = '1';
                    break;
                case '6':
                    c2 = '8';
                    c = '1';
                    break;
                case '7':
                    c2 = '9';
                    c = '1';
                    break;
                case '8':
                    c = '2';
                    c2 = '0';
                    break;
                case '9':
                    c = '2';
                    c2 = '1';
                    break;
            }
        }
        return (c << 16) | c2;
    }

    public static int month(char c, char c2, char c3) {
        if (c == 'A') {
            if (c2 == 'p' && c3 == 'r') {
                return 4;
            }
            return (c2 == 'u' && c3 == 'g') ? 8 : 0;
        }
        if (c == 'D') {
            return (c2 == 'e' && c3 == 'c') ? 12 : 0;
        }
        if (c == 'F') {
            return (c2 == 'e' && c3 == 'b') ? 2 : 0;
        }
        if (c == 'J') {
            if (c2 == 'a' && c3 == 'n') {
                return 1;
            }
            if (c2 != 'u') {
                return 0;
            }
            if (c3 == 'n') {
                return 6;
            }
            return c3 == 'l' ? 7 : 0;
        }
        if (c == 'S') {
            return (c2 == 'e' && c3 == 'p') ? 9 : 0;
        }
        switch (c) {
            case 'M':
                if (c2 != 'a') {
                    return 0;
                }
                if (c3 == 'r') {
                    return 3;
                }
                return c3 == 'y' ? 5 : 0;
            case 'N':
                return (c2 == 'o' && c3 == 'v') ? 11 : 0;
            case 'O':
                return (c2 == 'c' && c3 == 't') ? 10 : 0;
            default:
                return 0;
        }
    }

    static {
        int offsetTotalSeconds;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ZoneId zoneId = ZoneId.DEFAULT_ZONE_ID;
        long jFloorDiv = IOUtils.floorDiv(jCurrentTimeMillis, 1000L);
        if (zoneId.equals(ZoneId.SHANGHAI_ZONE_ID)) {
            offsetTotalSeconds = getShanghaiZoneOffsetTotalSeconds(jFloorDiv);
        } else {
            offsetTotalSeconds = zoneId.getOffsetTotalSeconds(Instant.ofEpochMilli(jCurrentTimeMillis));
        }
        LOCAL_EPOCH_DAY = (int) IOUtils.floorDiv(jFloorDiv + ((long) offsetTotalSeconds), 86400L);
    }

    public static Date parseDate(String str, String str2, ZoneId zoneId) {
        if (str == null || str.isEmpty() || "null".equals(str)) {
            return null;
        }
        if (str2 == null || str2.isEmpty()) {
            long millis = parseMillis(str, zoneId);
            if (millis == 0) {
                return null;
            }
            return new Date(millis);
        }
        switch (str2) {
            case "millis":
                return new Date(Long.parseLong(str));
            case "yyyyMMddHHmmssSSSZ":
            case "iso8601":
                long millis2 = parseMillis(str, ZoneId.DEFAULT_ZONE_ID);
                if (millis2 == 0) {
                    return null;
                }
                return new Date(millis2);
            case "unixtime":
                return new Date(Long.parseLong(str) * 1000);
            case "yyyyMMdd":
                return new Date(parseMillis8(str, zoneId));
            case "yyyy-MM-dd":
                return new Date(parseMillis10(str, zoneId, DateTimeFormatPattern.DATE_FORMAT_10_DASH));
            case "yyyy/MM/dd":
                return new Date(parseMillis10(str, zoneId, DateTimeFormatPattern.DATE_FORMAT_10_SLASH));
            case "yyyy/MM/dd HH:mm:ss":
                return new Date(parseMillis19(str, zoneId, DateTimeFormatPattern.DATE_TIME_FORMAT_19_SLASH));
            case "yyyy-MM-dd HH:mm:ss":
                return new Date(parseMillisYMDHMS19(str, zoneId));
            case "dd.MM.yyyy HH:mm:ss":
                return new Date(parseMillis19(str, zoneId, DateTimeFormatPattern.DATE_TIME_FORMAT_19_DOT));
            case "yyyy-MM-dd'T'HH:mm:ss":
                return new Date(parseMillis19(str, zoneId, DateTimeFormatPattern.DATE_TIME_FORMAT_19_DASH_T));
            default:
                if (zoneId == null) {
                    zoneId = ZoneId.DEFAULT_ZONE_ID;
                }
                return new Date(millis(DateTimeFormatter.ofPattern(str2).parseLocalDateTime(str), zoneId));
        }
    }

    public static long parseMillis(String str, ZoneId zoneId) {
        if (str == null) {
            return 0L;
        }
        char[] charArray = str.toCharArray();
        return parseMillis(charArray, 0, charArray.length, zoneId);
    }

    public static LocalDateTime parseLocalDateTime(String str, int i, int i2) {
        if (str == null || i2 == 0) {
            return null;
        }
        char[] cArr = new char[i2];
        str.getChars(i, i + i2, cArr, 0);
        LocalDateTime localDateTime = parseLocalDateTime(cArr, i, i2);
        if (localDateTime != null) {
            return localDateTime;
        }
        switch (str) {
            case "0000-0-00":
            case "0000-00-0":
            case "000000000000":
            case "00000000":
            case "":
            case "null":
            case "0000年00月00日":
            case "0000-00-00":
                return null;
            default:
                throw new DateTimeException(str, str, i);
        }
    }

    public static LocalDateTime parseLocalDateTime(char[] cArr, int i, int i2) {
        if (cArr == null || i2 == 0) {
            return null;
        }
        switch (i2) {
            case 4:
                if (cArr[i] == 'n' && cArr[i + 1] == 'u' && cArr[i + 2] == 'l' && cArr[i + 3] == 'l') {
                    return null;
                }
                String str = new String(cArr, i, i2);
                throw new DateTimeException("illegal input " + str, str, 0);
            case 5:
            case 6:
            case 7:
            case 13:
            case 15:
            default:
                return parseLocalDateTimeX(cArr, i, i2);
            case 8:
                LocalDate localDate8 = parseLocalDate8(cArr, i);
                if (localDate8 == null) {
                    return null;
                }
                return LocalDateTime.m1928of(localDate8, LocalTime.MIN);
            case 9:
                LocalDate localDate9 = parseLocalDate9(cArr, i);
                if (localDate9 == null) {
                    return null;
                }
                return LocalDateTime.m1928of(localDate9, LocalTime.MIN);
            case 10:
                LocalDate localDate10 = parseLocalDate10(cArr, i);
                if (localDate10 == null) {
                    return null;
                }
                return LocalDateTime.m1928of(localDate10, LocalTime.MIN);
            case 11:
                LocalDate localDate11 = parseLocalDate11(cArr, i);
                if (localDate11 == null) {
                    return null;
                }
                return LocalDateTime.m1928of(localDate11, LocalTime.MIN);
            case 12:
                return parseLocalDateTime12(cArr, i);
            case 14:
                return parseLocalDateTime14(cArr, i);
            case 16:
                return parseLocalDateTime16(cArr, i);
            case 17:
                return parseLocalDateTime17(cArr, i);
            case 18:
                return parseLocalDateTime18(cArr, i);
            case 19:
                return parseLocalDateTime19(cArr, i);
            case 20:
                return parseLocalDateTime20(cArr, i);
        }
    }

    public static LocalTime parseLocalTime6(String str, int i) {
        if (i + 6 > str.length()) {
            return null;
        }
        char cCharAt = str.charAt(i);
        char cCharAt2 = str.charAt(i + 1);
        char cCharAt3 = str.charAt(i + 2);
        char cCharAt4 = str.charAt(i + 3);
        char cCharAt5 = str.charAt(i + 4);
        char cCharAt6 = str.charAt(i + 5);
        if (cCharAt >= '0' && cCharAt <= '9' && cCharAt2 >= '0' && cCharAt2 <= '9') {
            int i2 = ((cCharAt - '0') * 10) + (cCharAt2 - '0');
            if (cCharAt3 >= '0' && cCharAt3 <= '9' && cCharAt4 >= '0' && cCharAt4 <= '9') {
                int i3 = ((cCharAt3 - '0') * 10) + (cCharAt4 - '0');
                if (cCharAt5 >= '0' && cCharAt5 <= '9' && cCharAt6 >= '0' && cCharAt6 <= '9') {
                    return LocalTime.m1929of(i2, i3, ((cCharAt5 - '0') * 10) + (cCharAt6 - '0'));
                }
            }
        }
        return null;
    }

    public static LocalTime parseLocalTime8(byte[] bArr, int i) {
        if (i + 8 > bArr.length) {
            return null;
        }
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        byte b3 = bArr[i + 2];
        byte b4 = bArr[i + 3];
        byte b5 = bArr[i + 4];
        byte b6 = bArr[i + 5];
        byte b7 = bArr[i + 6];
        byte b8 = bArr[i + 7];
        if (b3 == 58 && b6 == 58 && b >= 48 && b <= 57 && b2 >= 48 && b2 <= 57) {
            int i2 = ((b - 48) * 10) + (b2 - 48);
            if (b4 >= 48 && b4 <= 57 && b5 >= 48 && b5 <= 57) {
                int i3 = ((b4 - 48) * 10) + (b5 - 48);
                if (b7 >= 48 && b7 <= 57 && b8 >= 48 && b8 <= 57) {
                    return LocalTime.m1929of(i2, i3, ((b7 - 48) * 10) + (b8 - 48));
                }
            }
        }
        return null;
    }

    public static long parseMillis(char[] cArr, int i, int i2, ZoneId zoneId) {
        char c;
        ZoneId zoneId2 = zoneId;
        if (cArr == null || i2 == 0) {
            return 0L;
        }
        if (i2 == 4 && cArr[i] == 'n' && cArr[i + 1] == 'u' && cArr[i + 2] == 'l' && cArr[i + 3] == 'l') {
            return 0L;
        }
        char c2 = cArr[i];
        if (c2 != '\"' || cArr[i2 - 1] != '\"') {
            if (i2 == 19) {
                return parseMillis19(cArr, i, zoneId2);
            }
            if (i2 > 19 || (i2 == 16 && ((c = cArr[i + 10]) == '+' || c == '-'))) {
                ZonedDateTime zonedDateTime = parseZonedDateTime(cArr, i, i2, zoneId);
                if (zonedDateTime == null) {
                    String str = new String(cArr, i, i2 - i);
                    throw new DateTimeException("illegal input " + str, str, 0);
                }
                return zonedDateTime.toEpochMilli();
            }
            if ((c2 == '-' || (c2 >= '0' && c2 <= '9')) && IOUtils.isNumber(cArr, i, i2)) {
                long j = TypeUtils.parseLong(cArr, i, i2);
                if (i2 == 8 && j >= 19700101 && j <= 21000101) {
                    return ZonedDateTime.ofLocal(LocalDateTime.m1928of(parseLocalDate8(cArr, 0), LocalTime.MIN), zoneId2).toEpochMilli();
                }
                if (i2 != 12 || j < 197001010000L || j > 210001010000L) {
                    return (i2 != 14 || j < 19700101000000L || j > 21000101000000L) ? j : ZonedDateTime.ofLocal(parseLocalDateTime14(cArr, 0), zoneId2).toEpochMilli();
                }
                return ZonedDateTime.ofLocal(parseLocalDateTime12(cArr, 0), zoneId2).toEpochMilli();
            }
            if (cArr[i2 - 1] == 'Z') {
                zoneId2 = ZoneId.UTC;
            }
            LocalDateTime localDateTime = parseLocalDateTime(cArr, i, i2);
            if (localDateTime == null && cArr[i] == '0' && cArr[i + 1] == '0' && cArr[i + 2] == '0' && cArr[i + 3] == '0' && cArr[i + 4] == '-' && cArr[i + 5] == '0' && cArr[i + 6] == '0' && cArr[i + 7] == '-' && cArr[i + 8] == '0' && cArr[i + 9] == '0') {
                localDateTime = LocalDateTime.m1926of(1970, 1, 1, 0, 0, 0);
            }
            if (localDateTime == null) {
                String str2 = new String(cArr, i, i2 - i);
                throw new DateTimeException("illegal input " + str2, str2, 0);
            }
            long epochSecond = ZonedDateTime.ofLocal(localDateTime, zoneId2).toEpochSecond();
            int i3 = localDateTime.time.nano;
            return (epochSecond >= 0 || i3 <= 0) ? ((long) (i3 / 1000000)) + (epochSecond * 1000) : (((epochSecond + 1) * 1000) + ((long) (i3 / 1000000))) - 1000;
        }
        JSONReader jSONReaderM1910of = JSONReader.m1910of(cArr, i, i2);
        try {
            long time = ((Date) ObjectReaderImplDate.INSTANCE.readObject(jSONReaderM1910of, null, null, 0L)).getTime();
            if (jSONReaderM1910of == null) {
                return time;
            }
            jSONReaderM1910of.close();
            return time;
        } finally {
        }
    }

    public static LocalDate parseLocalDate8(byte[] bArr, int i) {
        if (i + 8 > bArr.length) {
            return null;
        }
        char c = (char) bArr[i];
        char c2 = (char) bArr[i + 1];
        char c3 = (char) bArr[i + 2];
        char c4 = (char) bArr[i + 3];
        char c5 = (char) bArr[i + 4];
        char c6 = (char) bArr[i + 5];
        char c7 = (char) bArr[i + 6];
        char c8 = (char) bArr[i + 7];
        if (c5 == '-' && c7 == '-') {
            c5 = '0';
            c7 = '0';
        } else if (c2 == '/' && c4 == '/') {
            c4 = c8;
            c8 = c3;
            c2 = c6;
            c3 = c7;
            c7 = '0';
            c6 = c;
            c = c5;
            c5 = '0';
        } else if (c2 == '-' && c6 == '-') {
            int iMonth = month(c3, c4, c5);
            if (iMonth <= 0) {
                return null;
            }
            c5 = (char) ((iMonth / 10) + 48);
            c4 = c8;
            c6 = (char) ((iMonth % 10) + 48);
            c8 = c;
            c = '2';
            c3 = c7;
            c2 = '0';
            c7 = '0';
        }
        if (c >= '0' && c <= '9' && c2 >= '0' && c2 <= '9' && c3 >= '0' && c3 <= '9' && c4 >= '0' && c4 <= '9') {
            int i2 = ((c - '0') * 1000) + ((c2 - '0') * 100) + ((c3 - '0') * 10) + (c4 - '0');
            if (c5 >= '0' && c5 <= '9' && c6 >= '0' && c6 <= '9') {
                int i3 = ((c5 - '0') * 10) + (c6 - '0');
                if (c7 >= '0' && c7 <= '9' && c8 >= '0' && c8 <= '9') {
                    int i4 = ((c7 - '0') * 10) + (c8 - '0');
                    if (i2 == 0 && i3 == 0 && i4 == 0) {
                        return null;
                    }
                    return LocalDate.m1925of(i2, i3, i4);
                }
            }
        }
        return null;
    }

    public static LocalDate parseLocalDate8(char[] cArr, int i) {
        if (i + 8 > cArr.length) {
            return null;
        }
        char c = cArr[i];
        char c2 = cArr[i + 1];
        char c3 = cArr[i + 2];
        char c4 = cArr[i + 3];
        char c5 = cArr[i + 4];
        char c6 = cArr[i + 5];
        char c7 = cArr[i + 6];
        char c8 = cArr[i + 7];
        if (c5 == '-' && c7 == '-') {
            c5 = '0';
            c7 = '0';
        } else if (c2 == '/' && c4 == '/') {
            c4 = c8;
            c8 = c3;
            c2 = c6;
            c3 = c7;
            c7 = '0';
            c6 = c;
            c = c5;
            c5 = '0';
        } else if (c2 == '-' && c6 == '-') {
            int iMonth = month(c3, c4, c5);
            if (iMonth <= 0) {
                return null;
            }
            c5 = (char) ((iMonth / 10) + 48);
            c4 = c8;
            c6 = (char) ((iMonth % 10) + 48);
            c8 = c;
            c = '2';
            c3 = c7;
            c2 = '0';
            c7 = '0';
        }
        if (c >= '0' && c <= '9' && c2 >= '0' && c2 <= '9' && c3 >= '0' && c3 <= '9' && c4 >= '0' && c4 <= '9') {
            int i2 = ((c - '0') * 1000) + ((c2 - '0') * 100) + ((c3 - '0') * 10) + (c4 - '0');
            if (c5 >= '0' && c5 <= '9' && c6 >= '0' && c6 <= '9') {
                int i3 = ((c5 - '0') * 10) + (c6 - '0');
                if (c7 >= '0' && c7 <= '9' && c8 >= '0' && c8 <= '9') {
                    int i4 = ((c7 - '0') * 10) + (c8 - '0');
                    if (i2 == 0 && i3 == 0 && i4 == 0) {
                        return null;
                    }
                    return LocalDate.m1925of(i2, i3, i4);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LocalDate parseLocalDate9(byte[] bArr, int i) {
        char c;
        char c2;
        int i2;
        int i3;
        int i4;
        if (i + 9 > bArr.length) {
            return null;
        }
        char c3 = (char) bArr[i];
        char c4 = (char) bArr[i + 1];
        char c5 = (char) bArr[i + 2];
        char c6 = (char) bArr[i + 3];
        char c7 = (char) bArr[i + 4];
        char c8 = (char) bArr[i + 5];
        char c9 = (char) bArr[i + 6];
        char c10 = (char) bArr[i + 7];
        char c11 = (char) bArr[i + 8];
        if (c7 != '-' || c10 != '-') {
            if (c7 != '-' || c9 != '-') {
                if (c7 == '/' && c10 == '/') {
                    c2 = c5;
                    c = c6;
                    c5 = c8;
                    c6 = c9;
                } else {
                    if (c7 == '/' && c9 == '/') {
                        c2 = c5;
                        c = c6;
                        c6 = c8;
                    } else {
                        if (c4 != '.' || c7 != '.') {
                            if (c5 != '.' || c7 != '.') {
                                if (c4 != '-' || c7 != '-') {
                                    if (c5 == '-' && c7 == '-') {
                                        c = c11;
                                        c11 = c4;
                                        c4 = c9;
                                        c2 = c10;
                                        c5 = '0';
                                        c10 = c3;
                                        c3 = c8;
                                    } else if (c5 == '-' && c9 == '-') {
                                        int iMonth = month(c6, c7, c8);
                                        if (iMonth <= 0) {
                                            return null;
                                        }
                                        c5 = (char) ((iMonth / 10) + 48);
                                        c = c11;
                                        c11 = c4;
                                        c4 = '0';
                                        c6 = (char) ((iMonth % 10) + 48);
                                        c2 = c10;
                                        c10 = c3;
                                        c3 = '2';
                                    } else if (c4 == '/' && c7 == '/') {
                                        c = c11;
                                        c11 = c6;
                                        c4 = c9;
                                        c2 = c10;
                                        c6 = c3;
                                        c10 = c5;
                                        c3 = c8;
                                    } else if (c5 == '/' && c7 == '/') {
                                        c = c11;
                                        c5 = c3;
                                        c11 = c6;
                                        c3 = c8;
                                        c2 = c10;
                                        c10 = '0';
                                        c6 = c4;
                                        c4 = c9;
                                    }
                                    if (c3 >= '0' && c3 <= '9' && c4 >= '0' && c4 <= '9' && c2 >= '0' && c2 <= '9' && c >= '0' && c <= '9') {
                                        i2 = ((c3 - '0') * 1000) + ((c4 - '0') * 100) + ((c2 - '0') * 10) + (c - '0');
                                        if (c5 >= '0' && c5 <= '9' && c6 >= '0' && c6 <= '9') {
                                            i3 = ((c5 - '0') * 10) + (c6 - '0');
                                            if (c10 >= '0' && c10 <= '9' && c11 >= '0' && c11 <= '9') {
                                                i4 = ((c10 - '0') * 10) + (c11 - '0');
                                                if (i2 != 0 && i3 == 0 && i4 == 0) {
                                                    return null;
                                                }
                                                return LocalDate.m1925of(i2, i3, i4);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        c = c11;
                        c11 = c3;
                        c3 = c8;
                        c4 = c9;
                        c2 = c10;
                    }
                    c5 = '0';
                    if (c3 >= '0') {
                        i2 = ((c3 - '0') * 1000) + ((c4 - '0') * 100) + ((c2 - '0') * 10) + (c - '0');
                        if (c5 >= '0') {
                            i3 = ((c5 - '0') * 10) + (c6 - '0');
                            if (c10 >= '0') {
                                i4 = ((c10 - '0') * 10) + (c11 - '0');
                                if (i2 != 0) {
                                }
                                return LocalDate.m1925of(i2, i3, i4);
                            }
                        }
                    }
                }
                c10 = '0';
                if (c3 >= '0') {
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LocalDate parseLocalDate9(char[] cArr, int i) {
        char c;
        char c2;
        int i2;
        int i3;
        int i4;
        if (i + 9 > cArr.length) {
            return null;
        }
        char c3 = cArr[i];
        char c4 = cArr[i + 1];
        char c5 = cArr[i + 2];
        char c6 = cArr[i + 3];
        char c7 = cArr[i + 4];
        char c8 = cArr[i + 5];
        char c9 = cArr[i + 6];
        char c10 = cArr[i + 7];
        char c11 = cArr[i + 8];
        if (c7 != '-' || c10 != '-') {
            if (c7 != '-' || c9 != '-') {
                if (c7 == '/' && c10 == '/') {
                    c2 = c5;
                    c = c6;
                    c5 = c8;
                    c6 = c9;
                } else {
                    if (c7 == '/' && c9 == '/') {
                        c2 = c5;
                        c = c6;
                        c6 = c8;
                    } else {
                        if (c4 != '.' || c7 != '.') {
                            if (c5 != '.' || c7 != '.') {
                                if (c4 != '-' || c7 != '-') {
                                    if (c5 == '-' && c7 == '-') {
                                        c = c11;
                                        c11 = c4;
                                        c4 = c9;
                                        c2 = c10;
                                        c5 = '0';
                                        c10 = c3;
                                        c3 = c8;
                                    } else if ((c7 == 24180 && c9 == 26376 && c11 == 26085) || (c7 == 45380 && c9 == 50900 && c11 == 51068)) {
                                        c2 = c5;
                                        c = c6;
                                        c6 = c8;
                                        c11 = c10;
                                        c5 = '0';
                                        c10 = '0';
                                    } else if (c5 == '-' && c9 == '-') {
                                        int iMonth = month(c6, c7, c8);
                                        if (iMonth <= 0) {
                                            return null;
                                        }
                                        c5 = (char) ((iMonth / 10) + 48);
                                        c = c11;
                                        c11 = c4;
                                        c4 = '0';
                                        c6 = (char) ((iMonth % 10) + 48);
                                        c2 = c10;
                                        c10 = c3;
                                        c3 = '2';
                                    } else if (c4 == '/' && c7 == '/') {
                                        c = c11;
                                        c11 = c6;
                                        c4 = c9;
                                        c2 = c10;
                                        c6 = c3;
                                        c10 = c5;
                                        c3 = c8;
                                    } else if (c5 == '/' && c7 == '/') {
                                        c = c11;
                                        c5 = c3;
                                        c11 = c6;
                                        c3 = c8;
                                        c2 = c10;
                                        c10 = '0';
                                        c6 = c4;
                                        c4 = c9;
                                    }
                                    if (c3 >= '0' && c3 <= '9' && c4 >= '0' && c4 <= '9' && c2 >= '0' && c2 <= '9' && c >= '0' && c <= '9') {
                                        i2 = ((c3 - '0') * 1000) + ((c4 - '0') * 100) + ((c2 - '0') * 10) + (c - '0');
                                        if (c5 >= '0' && c5 <= '9' && c6 >= '0' && c6 <= '9') {
                                            i3 = ((c5 - '0') * 10) + (c6 - '0');
                                            if (c10 >= '0' && c10 <= '9' && c11 >= '0' && c11 <= '9') {
                                                i4 = ((c10 - '0') * 10) + (c11 - '0');
                                                if (i2 != 0 && i3 == 0 && i4 == 0) {
                                                    return null;
                                                }
                                                return LocalDate.m1925of(i2, i3, i4);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        c = c11;
                        c11 = c3;
                        c3 = c8;
                        c4 = c9;
                        c2 = c10;
                    }
                    c5 = '0';
                    if (c3 >= '0') {
                        i2 = ((c3 - '0') * 1000) + ((c4 - '0') * 100) + ((c2 - '0') * 10) + (c - '0');
                        if (c5 >= '0') {
                            i3 = ((c5 - '0') * 10) + (c6 - '0');
                            if (c10 >= '0') {
                                i4 = ((c10 - '0') * 10) + (c11 - '0');
                                if (i2 != 0) {
                                }
                                return LocalDate.m1925of(i2, i3, i4);
                            }
                        }
                    }
                }
                c10 = '0';
                if (c3 >= '0') {
                }
            }
        }
        return null;
    }

    public static LocalDate parseLocalDate10(byte[] bArr, int i) {
        int iMonth;
        char c;
        char c2;
        char c3;
        if (i + 10 > bArr.length) {
            return null;
        }
        char c4 = (char) bArr[i];
        char c5 = (char) bArr[i + 1];
        char c6 = (char) bArr[i + 2];
        char c7 = (char) bArr[i + 3];
        char c8 = (char) bArr[i + 4];
        char c9 = (char) bArr[i + 5];
        char c10 = (char) bArr[i + 6];
        char c11 = (char) bArr[i + 7];
        char c12 = (char) bArr[i + 8];
        char c13 = (char) bArr[i + 9];
        if ((c8 == '-' && c11 == '-') || (c8 == '/' && c11 == '/')) {
            c11 = c5;
            c3 = c7;
            c = c9;
            c2 = c10;
            c7 = c12;
        } else if ((c6 == '.' && c9 == '.') || (c6 == '-' && c9 == '-')) {
            c2 = c8;
            c6 = c12;
            c3 = c13;
            c13 = c5;
            c = c7;
            c7 = c4;
            c4 = c10;
        } else {
            if (c6 != '/' || c9 != '/') {
                if (c5 == ' ' && c9 == ' ' && (iMonth = month(c6, c7, c8)) > 0) {
                    c = (char) ((iMonth / 10) + 48);
                    c2 = (char) ((iMonth % 10) + 48);
                    c3 = c13;
                    c13 = c4;
                    c4 = c10;
                    c6 = c12;
                    c7 = '0';
                }
                return null;
            }
            c2 = c5;
            c6 = c12;
            c = c4;
            c4 = c10;
            c3 = c13;
            c13 = c8;
        }
        if (c4 >= '0' && c4 <= '9' && c11 >= '0' && c11 <= '9' && c6 >= '0' && c6 <= '9' && c3 >= '0' && c3 <= '9') {
            int i2 = ((c4 - '0') * 1000) + ((c11 - '0') * 100) + ((c6 - '0') * 10) + (c3 - '0');
            if (c >= '0' && c <= '9' && c2 >= '0' && c2 <= '9') {
                int i3 = ((c - '0') * 10) + (c2 - '0');
                if (c7 >= '0' && c7 <= '9' && c13 >= '0' && c13 <= '9') {
                    int i4 = ((c7 - '0') * 10) + (c13 - '0');
                    if (i2 == 0 && i3 == 0 && i4 == 0) {
                        return null;
                    }
                    return LocalDate.m1925of(i2, i3, i4);
                }
            }
        }
        return null;
    }

    public static LocalDate parseLocalDate10(char[] cArr, int i) {
        int iMonth;
        char c;
        char c2;
        if (i + 10 > cArr.length) {
            return null;
        }
        char c3 = cArr[i];
        char c4 = cArr[i + 1];
        char c5 = cArr[i + 2];
        char c6 = cArr[i + 3];
        char c7 = cArr[i + 4];
        char c8 = cArr[i + 5];
        char c9 = cArr[i + 6];
        char c10 = cArr[i + 7];
        char c11 = cArr[i + 8];
        char c12 = cArr[i + 9];
        if ((c7 == '-' && c10 == '-') || (c7 == '/' && c10 == '/')) {
            c10 = c11;
            c11 = c12;
            c2 = c5;
            c = '0';
        } else if ((c5 == '.' && c8 == '.') || (c5 == '-' && c8 == '-')) {
            c8 = c6;
            c = '0';
            c6 = c12;
            c2 = c11;
            c11 = c4;
            c4 = c10;
            c10 = c3;
            c3 = c9;
            c9 = c7;
        } else if (c5 == '/' && c8 == '/') {
            c8 = c3;
            c3 = c9;
            c = '0';
            c9 = c4;
            c4 = c10;
            c10 = c6;
            c6 = c12;
            c2 = c11;
            c11 = c7;
        } else if ((c7 == 24180 && c9 == 26376 && c12 == 26085) || (c7 == 45380 && c9 == 50900 && c12 == 51068)) {
            c2 = c5;
            c9 = c8;
            c = '0';
            c8 = '0';
        } else if ((c7 == 24180 && c10 == 26376 && c12 == 26085) || (c7 == 45380 && c10 == 50900 && c12 == 51068)) {
            c2 = c5;
            c = '0';
            c10 = '0';
        } else {
            if (c4 != ' ' || c8 != ' ' || (iMonth = month(c5, c6, c7)) <= 0) {
                return null;
            }
            c = '0';
            c6 = c12;
            c8 = (char) ((iMonth / 10) + 48);
            c2 = c11;
            c11 = c3;
            c3 = c9;
            c9 = (char) ((iMonth % 10) + 48);
            c4 = c10;
            c10 = '0';
        }
        if (c3 < c || c3 > '9' || c4 < c || c4 > '9' || c2 < c || c2 > '9' || c6 < c || c6 > '9') {
            return null;
        }
        int i2 = ((c3 - c) * 1000) + ((c4 - c) * 100) + ((c2 - c) * 10) + (c6 - c);
        if (c8 < c || c8 > '9' || c9 < c || c9 > '9') {
            return null;
        }
        int i3 = ((c8 - c) * 10) + (c9 - c);
        if (c10 < c || c10 > '9' || c11 < c || c11 > '9') {
            return null;
        }
        int i4 = ((c10 - c) * 10) + (c11 - c);
        if (i2 == 0 && i3 == 0 && i4 == 0) {
            return null;
        }
        return LocalDate.m1925of(i2, i3, i4);
    }

    public static LocalDate parseLocalDate11(char[] cArr, int i) {
        int iMonth;
        int i2;
        int i3;
        int i4;
        if (i + 11 > cArr.length) {
            return null;
        }
        char c = cArr[i];
        char c2 = cArr[i + 1];
        char c3 = cArr[i + 2];
        char c4 = cArr[i + 3];
        char c5 = cArr[i + 4];
        char c6 = cArr[i + 5];
        char c7 = cArr[i + 6];
        char c8 = cArr[i + 7];
        char c9 = cArr[i + 8];
        char c10 = cArr[i + 9];
        char c11 = cArr[i + 10];
        if ((c5 == 24180 && c8 == 26376 && c11 == 26085) || ((c5 == '-' && c8 == '-' && c11 == 'Z') || (c5 == 45380 && c8 == 50900 && c11 == 51068))) {
            if (c >= '0') {
                i2 = ((c - '0') * 1000) + ((c2 - '0') * 100) + ((c3 - '0') * 10) + (c4 - '0');
                if (c6 >= '0') {
                    i3 = ((c6 - '0') * 10) + (c7 - '0');
                    if (c9 >= '0') {
                        i4 = ((c9 - '0') * 10) + (c10 - '0');
                        if (i2 != 0) {
                        }
                        return LocalDate.m1925of(i2, i3, i4);
                    }
                }
            }
        } else if (c3 == ' ' && c7 == ' ' && (iMonth = month(c4, c5, c6)) > 0) {
            c6 = (char) ((iMonth / 10) + 48);
            c7 = (char) ((iMonth % 10) + 48);
            c4 = c11;
            c3 = c10;
            c10 = c2;
            c2 = c9;
            c9 = c;
            c = c8;
            if (c >= '0' && c <= '9' && c2 >= '0' && c2 <= '9' && c3 >= '0' && c3 <= '9' && c4 >= '0' && c4 <= '9') {
                i2 = ((c - '0') * 1000) + ((c2 - '0') * 100) + ((c3 - '0') * 10) + (c4 - '0');
                if (c6 >= '0' && c6 <= '9' && c7 >= '0' && c7 <= '9') {
                    i3 = ((c6 - '0') * 10) + (c7 - '0');
                    if (c9 >= '0' && c9 <= '9' && c10 >= '0' && c10 <= '9') {
                        i4 = ((c9 - '0') * 10) + (c10 - '0');
                        if (i2 != 0 && i3 == 0 && i4 == 0) {
                            return null;
                        }
                        return LocalDate.m1925of(i2, i3, i4);
                    }
                }
            }
        }
        return null;
    }

    public static LocalDate parseLocalDate11(byte[] bArr, int i) {
        int iMonth;
        int i2;
        int i3;
        int i4;
        if (i + 11 > bArr.length) {
            return null;
        }
        char c = (char) bArr[i];
        char c2 = (char) bArr[i + 1];
        char c3 = (char) bArr[i + 2];
        char c4 = (char) bArr[i + 3];
        char c5 = (char) bArr[i + 4];
        char c6 = (char) bArr[i + 5];
        char c7 = (char) bArr[i + 6];
        char c8 = (char) bArr[i + 7];
        char c9 = (char) bArr[i + 8];
        char c10 = (char) bArr[i + 9];
        char c11 = (char) bArr[i + 10];
        if (c5 == '-' && c8 == '-' && c11 == 'Z') {
            if (c >= '0') {
                i2 = ((c - '0') * 1000) + ((c2 - '0') * 100) + ((c3 - '0') * 10) + (c4 - '0');
                if (c6 >= '0') {
                    i3 = ((c6 - '0') * 10) + (c7 - '0');
                    if (c9 >= '0') {
                        i4 = ((c9 - '0') * 10) + (c10 - '0');
                        if (i2 != 0) {
                        }
                        return LocalDate.m1925of(i2, i3, i4);
                    }
                }
            }
        } else if (c3 == ' ' && c7 == ' ' && (iMonth = month(c4, c5, c6)) > 0) {
            c6 = (char) ((iMonth / 10) + 48);
            c7 = (char) ((iMonth % 10) + 48);
            c4 = c11;
            c3 = c10;
            c10 = c2;
            c2 = c9;
            c9 = c;
            c = c8;
            if (c >= '0' && c <= '9' && c2 >= '0' && c2 <= '9' && c3 >= '0' && c3 <= '9' && c4 >= '0' && c4 <= '9') {
                i2 = ((c - '0') * 1000) + ((c2 - '0') * 100) + ((c3 - '0') * 10) + (c4 - '0');
                if (c6 >= '0' && c6 <= '9' && c7 >= '0' && c7 <= '9') {
                    i3 = ((c6 - '0') * 10) + (c7 - '0');
                    if (c9 >= '0' && c9 <= '9' && c10 >= '0' && c10 <= '9') {
                        i4 = ((c9 - '0') * 10) + (c10 - '0');
                        if (i2 != 0 && i3 == 0 && i4 == 0) {
                            return null;
                        }
                        return LocalDate.m1925of(i2, i3, i4);
                    }
                }
            }
        }
        return null;
    }

    public static LocalDateTime parseLocalDateTime12(char[] cArr, int i) {
        int i2 = i + 12;
        if (i2 > cArr.length) {
            String str = new String(cArr, i, cArr.length - i);
            throw new DateTimeException("illegal input " + str, str, 0);
        }
        char c = cArr[i];
        char c2 = cArr[i + 1];
        char c3 = cArr[i + 2];
        char c4 = cArr[i + 3];
        char c5 = cArr[i + 4];
        char c6 = cArr[i + 5];
        char c7 = cArr[i + 6];
        char c8 = cArr[i + 7];
        char c9 = cArr[i + 8];
        char c10 = cArr[i + 9];
        char c11 = cArr[i + 10];
        char c12 = cArr[i + 11];
        if (c < '0' || c > '9' || c2 < '0' || c2 > '9' || c3 < '0' || c3 > '9' || c4 < '0' || c4 > '9') {
            char[] cArr2 = cArr;
            String str2 = new String(cArr2, i, i2);
            throw new DateTimeException("illegal input " + str2, str2, 0);
        }
        int i3 = ((c - '0') * 1000) + ((c2 - '0') * 100) + ((c3 - '0') * 10) + (c4 - '0');
        if (c5 < '0' || c5 > '9' || c6 < '0' || c6 > '9') {
            String str3 = new String(cArr, i, i2);
            throw new DateTimeException("illegal input " + str3, str3, 0);
        }
        int i4 = ((c5 - '0') * 10) + (c6 - '0');
        if (c7 < '0' || c7 > '9' || c8 < '0' || c8 > '9') {
            String str4 = new String(cArr, i, i2);
            throw new DateTimeException("illegal input " + str4, str4, 0);
        }
        int i5 = ((c7 - '0') * 10) + (c8 - '0');
        if (c9 < '0' || c9 > '9' || c10 < '0' || c10 > '9') {
            String str5 = new String(cArr, i, i2);
            throw new DateTimeException("illegal input " + str5, str5, 0);
        }
        int i6 = ((c9 - '0') * 10) + (c10 - '0');
        if (c11 < '0' || c11 > '9' || c12 < '0' || c12 > '9') {
            String str6 = new String(cArr, i, i2);
            throw new DateTimeException("illegal input " + str6, str6, 0);
        }
        int i7 = ((c11 - '0') * 10) + (c12 - '0');
        if (i3 == 0 && i4 == 0 && i5 == 0 && i6 == 0 && i7 == 0) {
            return null;
        }
        return LocalDateTime.m1926of(i3, i4, i5, i6, i7, 0);
    }

    public static LocalDateTime parseLocalDateTime12(byte[] bArr, int i) {
        int i2 = i + 12;
        if (i2 > bArr.length) {
            String str = new String(bArr, i, bArr.length - i);
            throw new DateTimeException("illegal input " + str, str, 0);
        }
        char c = (char) bArr[i];
        char c2 = (char) bArr[i + 1];
        char c3 = (char) bArr[i + 2];
        char c4 = (char) bArr[i + 3];
        char c5 = (char) bArr[i + 4];
        char c6 = (char) bArr[i + 5];
        char c7 = (char) bArr[i + 6];
        char c8 = (char) bArr[i + 7];
        char c9 = (char) bArr[i + 8];
        char c10 = (char) bArr[i + 9];
        char c11 = (char) bArr[i + 10];
        char c12 = (char) bArr[i + 11];
        if (c < '0' || c > '9' || c2 < '0' || c2 > '9' || c3 < '0' || c3 > '9' || c4 < '0' || c4 > '9') {
            byte[] bArr2 = bArr;
            String str2 = new String(bArr2, i, i2);
            throw new DateTimeException("illegal input " + str2, str2, 0);
        }
        int i3 = ((c - '0') * 1000) + ((c2 - '0') * 100) + ((c3 - '0') * 10) + (c4 - '0');
        if (c5 < '0' || c5 > '9' || c6 < '0' || c6 > '9') {
            String str3 = new String(bArr, i, i2);
            throw new DateTimeException("illegal input " + str3, str3, 0);
        }
        int i4 = ((c5 - '0') * 10) + (c6 - '0');
        if (c7 < '0' || c7 > '9' || c8 < '0' || c8 > '9') {
            String str4 = new String(bArr, i, i2);
            throw new DateTimeException("illegal input " + str4, str4, 0);
        }
        int i5 = ((c7 - '0') * 10) + (c8 - '0');
        if (c9 < '0' || c9 > '9' || c10 < '0' || c10 > '9') {
            String str5 = new String(bArr, i, i2);
            throw new DateTimeException("illegal input " + str5, str5, 0);
        }
        int i6 = ((c9 - '0') * 10) + (c10 - '0');
        if (c11 < '0' || c11 > '9' || c12 < '0' || c12 > '9') {
            String str6 = new String(bArr, i, i2);
            throw new DateTimeException("illegal input " + str6, str6, 0);
        }
        int i7 = ((c11 - '0') * 10) + (c12 - '0');
        if (i3 == 0 && i4 == 0 && i5 == 0 && i6 == 0 && i7 == 0) {
            return null;
        }
        return LocalDateTime.m1926of(i3, i4, i5, i6, i7, 0);
    }

    public static LocalDateTime parseLocalDateTime14(char[] cArr, int i) {
        if (i + 14 > cArr.length) {
            return null;
        }
        char c = cArr[i];
        char c2 = cArr[i + 1];
        char c3 = cArr[i + 2];
        char c4 = cArr[i + 3];
        char c5 = cArr[i + 4];
        char c6 = cArr[i + 5];
        char c7 = cArr[i + 6];
        char c8 = cArr[i + 7];
        char c9 = cArr[i + 8];
        char c10 = cArr[i + 9];
        char c11 = cArr[i + 10];
        char c12 = cArr[i + 11];
        char c13 = cArr[i + 12];
        char c14 = cArr[i + 13];
        if (c < '0' || c > '9' || c2 < '0' || c2 > '9' || c3 < '0' || c3 > '9' || c4 < '0' || c4 > '9') {
            return null;
        }
        int i2 = ((c - '0') * 1000) + ((c2 - '0') * 100) + ((c3 - '0') * 10) + (c4 - '0');
        if (c5 < '0' || c5 > '9' || c6 < '0' || c6 > '9') {
            return null;
        }
        int i3 = ((c5 - '0') * 10) + (c6 - '0');
        if (c7 < '0' || c7 > '9' || c8 < '0' || c8 > '9') {
            return null;
        }
        int i4 = ((c7 - '0') * 10) + (c8 - '0');
        if (c9 < '0' || c9 > '9' || c10 < '0' || c10 > '9') {
            return null;
        }
        int i5 = ((c9 - '0') * 10) + (c10 - '0');
        if (c11 < '0' || c11 > '9' || c12 < '0' || c12 > '9') {
            return null;
        }
        int i6 = ((c11 - '0') * 10) + (c12 - '0');
        if (c13 < '0' || c13 > '9' || c14 < '0' || c14 > '9') {
            return null;
        }
        return LocalDateTime.m1926of(i2, i3, i4, i5, i6, ((c13 - '0') * 10) + (c14 - '0'));
    }

    public static LocalDateTime parseLocalDateTime14(byte[] bArr, int i) {
        if (i + 14 > bArr.length) {
            return null;
        }
        char c = (char) bArr[i];
        char c2 = (char) bArr[i + 1];
        char c3 = (char) bArr[i + 2];
        char c4 = (char) bArr[i + 3];
        char c5 = (char) bArr[i + 4];
        char c6 = (char) bArr[i + 5];
        char c7 = (char) bArr[i + 6];
        char c8 = (char) bArr[i + 7];
        char c9 = (char) bArr[i + 8];
        char c10 = (char) bArr[i + 9];
        char c11 = (char) bArr[i + 10];
        char c12 = (char) bArr[i + 11];
        char c13 = (char) bArr[i + 12];
        char c14 = (char) bArr[i + 13];
        if (c < '0' || c > '9' || c2 < '0' || c2 > '9' || c3 < '0' || c3 > '9' || c4 < '0' || c4 > '9') {
            return null;
        }
        int i2 = ((c - '0') * 1000) + ((c2 - '0') * 100) + ((c3 - '0') * 10) + (c4 - '0');
        if (c5 < '0' || c5 > '9' || c6 < '0' || c6 > '9') {
            return null;
        }
        int i3 = ((c5 - '0') * 10) + (c6 - '0');
        if (c7 < '0' || c7 > '9' || c8 < '0' || c8 > '9') {
            return null;
        }
        int i4 = ((c7 - '0') * 10) + (c8 - '0');
        if (c9 < '0' || c9 > '9' || c10 < '0' || c10 > '9') {
            return null;
        }
        int i5 = ((c9 - '0') * 10) + (c10 - '0');
        if (c11 < '0' || c11 > '9' || c12 < '0' || c12 > '9') {
            return null;
        }
        int i6 = ((c11 - '0') * 10) + (c12 - '0');
        if (c13 < '0' || c13 > '9' || c14 < '0' || c14 > '9') {
            return null;
        }
        return LocalDateTime.m1926of(i2, i3, i4, i5, i6, ((c13 - '0') * 10) + (c14 - '0'));
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x017a A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ab A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d9 A[PHI: r1
  0x00d9: PHI (r1v7 char) = (r1v6 char), (r1v6 char), (r1v6 char), (r1v14 char) binds: [B:32:0x00a9, B:33:0x00ab, B:34:0x00ad, B:42:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00db A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LocalDateTime parseLocalDateTime16(char[] cArr, int i) {
        char c;
        int iMonth;
        char c2;
        char c3;
        char c4;
        if (i + 16 > cArr.length) {
            return null;
        }
        char c5 = cArr[i];
        char c6 = cArr[i + 1];
        char c7 = cArr[i + 2];
        char c8 = cArr[i + 3];
        char c9 = cArr[i + 4];
        char c10 = cArr[i + 5];
        char c11 = cArr[i + 6];
        char c12 = cArr[i + 7];
        char c13 = cArr[i + 8];
        char c14 = cArr[i + 9];
        char c15 = cArr[i + 10];
        char c16 = cArr[i + 11];
        char c17 = cArr[i + 12];
        char c18 = cArr[i + 13];
        char c19 = cArr[i + 14];
        char c20 = cArr[i + 15];
        if (c9 == '-' && c12 == '-' && ((c15 == 'T' || c15 == ' ') && c18 == ':')) {
            c4 = c19;
            c9 = c10;
            c10 = c11;
            c11 = c13;
            c15 = c17;
            c3 = c5;
            c2 = '0';
            c18 = '0';
            c17 = c20;
            c20 = '0';
        } else if (c13 == 'T' && c20 == 'Z') {
            c20 = c19;
            c3 = c5;
            c2 = '0';
            c14 = c12;
            c4 = c16;
            c16 = c14;
        } else if (c9 == '-' && c12 == '-') {
            if (c15 != 'T') {
                c = ' ';
                if (c15 != ' ') {
                    if (c6 == c) {
                        if (c6 != c) {
                        }
                    }
                }
            }
            if (c17 == ':' && c19 == ':') {
                c9 = c10;
                c10 = c11;
                c11 = c13;
                c15 = c16;
                c17 = c18;
                c3 = c5;
                c2 = '0';
                c4 = '0';
                c16 = '0';
                c18 = '0';
            }
            c = ' ';
            if (c6 == c) {
            }
        } else {
            c = ' ';
            if (c6 == c && c10 == c && c15 == c) {
                if (c18 != ':') {
                    c = ' ';
                    return c6 != c ? null : null;
                }
                int iMonth2 = month(c7, c8, c9);
                if (iMonth2 <= 0) {
                    return null;
                }
                c9 = (char) ((iMonth2 / 10) + 48);
                c10 = (char) ((iMonth2 % 10) + 48);
                c3 = c11;
                c6 = c12;
                c7 = c13;
                c8 = c14;
                c15 = c17;
                c14 = c5;
                c11 = '0';
                c18 = '0';
                c17 = c20;
                c4 = c19;
                c20 = '0';
                c2 = '0';
            } else {
                if (c6 != c || c10 != c || c15 != c || c17 != ':' || c19 != ':' || (iMonth = month(c7, c8, c9)) <= 0) {
                    return null;
                }
                c2 = '0';
                c9 = (char) ((iMonth / 10) + 48);
                c10 = (char) ((iMonth % 10) + 48);
                c3 = c11;
                c6 = c12;
                c7 = c13;
                c8 = c14;
                c15 = c16;
                c17 = c18;
                c14 = c5;
                c11 = '0';
                c4 = '0';
                c16 = '0';
                c18 = '0';
            }
        }
        if (c3 < c2 || c3 > '9' || c6 < c2 || c6 > '9' || c7 < c2 || c7 > '9' || c8 < c2 || c8 > '9') {
            return null;
        }
        int i2 = ((c3 - c2) * 1000) + ((c6 - c2) * 100) + ((c7 - c2) * 10) + (c8 - c2);
        if (c9 < c2 || c9 > '9' || c10 < c2 || c10 > '9') {
            return null;
        }
        int i3 = ((c9 - c2) * 10) + (c10 - c2);
        if (c11 < c2 || c11 > '9' || c14 < c2 || c14 > '9') {
            return null;
        }
        int i4 = ((c11 - c2) * 10) + (c14 - c2);
        if (c16 < c2 || c16 > '9' || c15 < c2 || c15 > '9') {
            return null;
        }
        int i5 = ((c16 - c2) * 10) + (c15 - c2);
        if (c4 < c2 || c4 > '9' || c17 < c2 || c17 > '9') {
            return null;
        }
        int i6 = ((c4 - c2) * 10) + (c17 - c2);
        if (c18 < c2 || c18 > '9' || c20 < c2 || c20 > '9') {
            return null;
        }
        return LocalDateTime.m1926of(i2, i3, i4, i5, i6, ((c18 - c2) * 10) + (c20 - c2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x013a, code lost:
    
        if (r12 == 32) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0242 A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LocalDateTime parseLocalDateTime16(byte[] bArr, int i) {
        byte b;
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        char c6;
        char c7;
        char c8;
        char c9;
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        if (i + 16 > bArr.length) {
            return null;
        }
        byte b2 = bArr[i];
        byte b3 = bArr[i + 1];
        byte b4 = bArr[i + 2];
        byte b5 = bArr[i + 3];
        byte b6 = bArr[i + 4];
        byte b7 = bArr[i + 5];
        byte b8 = bArr[i + 6];
        byte b9 = bArr[i + 7];
        byte b10 = bArr[i + 8];
        byte b11 = bArr[i + 9];
        byte b12 = bArr[i + 10];
        byte b13 = bArr[i + 11];
        byte b14 = bArr[i + 12];
        byte b15 = bArr[i + 13];
        byte b16 = bArr[i + 14];
        byte b17 = bArr[i + 15];
        if (b6 == 45 && b9 == 45 && ((b12 == 84 || b12 == 32) && b15 == 58)) {
            c6 = (char) b2;
            c7 = (char) b3;
            c8 = (char) b4;
            c4 = (char) b5;
            c2 = (char) b7;
            c3 = (char) b8;
            char c16 = (char) b10;
            char c17 = (char) b11;
            char c18 = (char) b13;
            char c19 = (char) b14;
            c9 = (char) b16;
            c11 = (char) b17;
            c13 = '0';
            c12 = '0';
            c14 = c19;
            c15 = c18;
            c5 = c17;
            c10 = c16;
        } else {
            if (b10 != 84 || b17 != 90) {
                if (b6 != -27 || b7 != -71 || b8 != -76 || b10 != -26 || b11 != -100 || b12 != -120 || b15 != -26 || b16 != -105 || b17 != -91) {
                    if (b6 == -27 && b7 == -71 && b8 == -76 && b11 == -26 && b12 == -100 && b13 == -120 && b15 == -26 && b16 == -105 && b17 == -91) {
                        c6 = (char) b2;
                        c7 = (char) b3;
                        c8 = (char) b4;
                        c4 = (char) b5;
                        c3 = (char) b10;
                        c2 = (char) b9;
                        c5 = (char) b14;
                        c9 = '0';
                        c = '0';
                        c10 = '0';
                        c15 = '0';
                        c14 = '0';
                        c11 = '0';
                        c13 = '0';
                        c12 = '0';
                    } else {
                        if (b6 == 45 && b9 == 45) {
                            b = b12 != 84 ? (byte) 32 : (byte) 32;
                            if (b14 == 58 && b16 == 58) {
                                c6 = (char) b2;
                                c7 = (char) b3;
                                c8 = (char) b4;
                                c4 = (char) b5;
                                char c20 = (char) b7;
                                c3 = (char) b8;
                                char c21 = (char) b10;
                                char c22 = (char) b11;
                                c14 = (char) b13;
                                c11 = (char) b15;
                                c12 = (char) b17;
                                c = '0';
                                c15 = '0';
                                c13 = '0';
                                c5 = c22;
                                c10 = c21;
                                c2 = c20;
                            }
                            if (b3 == b) {
                                if (b15 != 58) {
                                }
                            }
                            return b3 == b ? null : null;
                        }
                        if (b3 == b && b7 == b && b12 == b) {
                            if (b15 != 58) {
                                c6 = (char) b8;
                                char c23 = (char) b9;
                                char c24 = (char) b10;
                                char c25 = (char) b11;
                                int iMonth = month((char) b4, (char) b5, (char) b6);
                                if (iMonth <= 0) {
                                    return null;
                                }
                                c2 = (char) ((iMonth / 10) + 48);
                                c3 = (char) ((iMonth % 10) + 48);
                                char c26 = (char) b13;
                                char c27 = (char) b14;
                                c9 = (char) b16;
                                c4 = c25;
                                c11 = (char) b17;
                                c10 = '0';
                                c13 = '0';
                                c12 = '0';
                                c14 = c27;
                                c15 = c26;
                                c5 = (char) b2;
                                c7 = c23;
                                c8 = c24;
                            } else {
                                b = 32;
                            }
                        }
                        if (b3 == b || b7 != b || b12 != b || b14 != 58 || b16 != 58) {
                            return null;
                        }
                        char c28 = (char) b2;
                        int iMonth2 = month((char) b4, (char) b5, (char) b6);
                        if (iMonth2 <= 0) {
                            return null;
                        }
                        c = '0';
                        c2 = (char) ((iMonth2 / 10) + 48);
                        c3 = (char) ((iMonth2 % 10) + 48);
                        char c29 = (char) b9;
                        char c30 = (char) b10;
                        c4 = (char) b11;
                        char c31 = (char) b13;
                        char c32 = (char) b17;
                        c5 = c28;
                        c6 = (char) b8;
                        c7 = c29;
                        c8 = c30;
                        c9 = '0';
                        c10 = '0';
                        c11 = (char) b15;
                        c12 = c32;
                        c13 = '0';
                        c14 = c31;
                        c15 = '0';
                    }
                    if (c6 < c || c6 > '9' || c7 < c || c7 > '9' || c8 < c || c8 > '9' || c4 < c || c4 > '9') {
                        return null;
                    }
                    int i2 = ((c6 - c) * 1000) + ((c7 - c) * 100) + ((c8 - c) * 10) + (c4 - c);
                    if (c2 < c || c2 > '9' || c3 < c || c3 > '9') {
                        return null;
                    }
                    int i3 = ((c2 - c) * 10) + (c3 - c);
                    if (c10 < c || c10 > '9' || c5 < c || c5 > '9') {
                        return null;
                    }
                    int i4 = ((c10 - c) * 10) + (c5 - c);
                    if (c15 < c || c15 > '9' || c14 < c || c14 > '9') {
                        return null;
                    }
                    int i5 = ((c15 - c) * 10) + (c14 - c);
                    if (c9 < c || c9 > '9' || c11 < c || c11 > '9') {
                        return null;
                    }
                    int i6 = ((c9 - c) * 10) + (c11 - c);
                    if (c13 < c || c13 > '9' || c12 < c || c12 > '9') {
                        return null;
                    }
                    return LocalDateTime.m1926of(i2, i3, i4, i5, i6, ((c13 - c) * 10) + (c12 - c));
                }
                c6 = (char) b2;
                c7 = (char) b3;
                c8 = (char) b4;
                c4 = (char) b5;
                c3 = (char) b9;
                char c33 = (char) b13;
                c5 = (char) b14;
                c2 = '0';
                c = '0';
                c15 = '0';
                c14 = '0';
                c11 = '0';
                c13 = '0';
                c12 = '0';
                c10 = c33;
                c9 = '0';
                return c6 < c ? null : null;
            }
            c6 = (char) b2;
            c7 = (char) b3;
            c8 = (char) b4;
            c4 = (char) b5;
            char c34 = (char) b6;
            c3 = (char) b7;
            char c35 = (char) b8;
            char c36 = (char) b9;
            char c37 = (char) b11;
            char c38 = (char) b12;
            char c39 = (char) b13;
            char c40 = (char) b14;
            c12 = (char) b16;
            c13 = (char) b15;
            c11 = c40;
            c14 = c38;
            c5 = c36;
            c10 = c35;
            c2 = c34;
            c9 = c39;
            c15 = c37;
        }
        c = '0';
        if (c6 < c) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e4 A[PHI: r1
  0x00e4: PHI (r1v7 char) = (r1v6 char), (r1v6 char), (r1v6 char), (r1v32 char) binds: [B:28:0x00b2, B:29:0x00b4, B:30:0x00b6, B:37:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0119 A[PHI: r1
  0x0119: PHI (r1v8 char) = (r1v7 char), (r1v7 char), (r1v7 char), (r1v27 char) binds: [B:38:0x00e4, B:39:0x00e6, B:40:0x00e8, B:49:0x0117] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014e A[PHI: r1
  0x014e: PHI (r1v9 char) = (r1v8 char), (r1v8 char), (r1v8 char), (r1v22 char) binds: [B:50:0x0119, B:51:0x011b, B:52:0x011d, B:61:0x014c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0150 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0182 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LocalDateTime parseLocalDateTime17(char[] cArr, int i) {
        char c;
        int i2;
        char c2;
        char c3;
        char c4;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (i + 17 > cArr.length) {
            String str = new String(cArr, i, cArr.length - i);
            throw new DateTimeException("illegal input " + str, str, 0);
        }
        char c5 = cArr[i];
        char c6 = cArr[i + 1];
        char c7 = cArr[i + 2];
        char c8 = cArr[i + 3];
        char c9 = cArr[i + 4];
        char c10 = cArr[i + 5];
        char c11 = cArr[i + 6];
        char c12 = cArr[i + 7];
        char c13 = cArr[i + 8];
        char c14 = cArr[i + 9];
        char c15 = cArr[i + 10];
        char c16 = cArr[i + 11];
        char c17 = cArr[i + 12];
        char c18 = cArr[i + 13];
        char c19 = cArr[i + 14];
        char c20 = cArr[i + 15];
        char c21 = cArr[i + 16];
        char c22 = '-';
        if (c9 != '-' || c12 != '-') {
            if (c9 != c22 && c11 == c22 && ((c13 == ' ' || c13 == 'T') && c16 == ':' && c19 == ':')) {
                c16 = c18;
                c2 = c5;
                c13 = c14;
                c9 = '0';
                c11 = '0';
                i2 = 0;
                c18 = c21;
                c4 = '0';
                c12 = c6;
                c6 = c12;
                c17 = c20;
                c3 = c15;
                c15 = c17;
            } else {
                c = ' ';
                if (c7 != ' ' && c11 == ' ' && c16 == ' ') {
                    if (c19 == ':') {
                        int iMonth = month(c8, c9, c10);
                        if (iMonth <= 0) {
                            return null;
                        }
                        c9 = (char) ((iMonth / 10) + 48);
                        c10 = (char) ((iMonth % 10) + 48);
                        c16 = c21;
                        c2 = c12;
                        c12 = c13;
                        c8 = c15;
                        c13 = c17;
                        c11 = c5;
                        c7 = c14;
                        c4 = '0';
                        c17 = '0';
                        i2 = 0;
                        c15 = c20;
                        c3 = c18;
                        c18 = '0';
                    } else {
                        c = ' ';
                        if (c6 == c) {
                            if (c6 != c) {
                            }
                        }
                    }
                } else if (c6 == c && c10 == c && c15 == c) {
                    if (c17 == ':' && c19 == ':') {
                        int iMonth2 = month(c7, c8, c9);
                        if (iMonth2 <= 0) {
                            return null;
                        }
                        c9 = (char) ((iMonth2 / 10) + 48);
                        c10 = (char) ((iMonth2 % 10) + 48);
                        c2 = c11;
                        c7 = c13;
                        c17 = c20;
                        c3 = c16;
                        c6 = c5;
                        c8 = c14;
                        c11 = '0';
                        c13 = '0';
                        c15 = '0';
                        i2 = 0;
                        c16 = c18;
                        c18 = c21;
                        c4 = '0';
                    } else {
                        c = ' ';
                        if (c6 != c) {
                            if (c6 == c) {
                            }
                            if (c7 != c) {
                            }
                            if (c19 >= '0') {
                            }
                        }
                    }
                } else if (c6 != c || c10 != c || c15 != c) {
                    if (c6 == c && c10 == c && c15 == c) {
                        if (c18 == ':' || c20 != ':') {
                            c = ' ';
                        } else {
                            int iMonth3 = month(c7, c8, c9);
                            if (iMonth3 <= 0) {
                                return null;
                            }
                            c9 = (char) ((iMonth3 / 10) + 48);
                            c10 = (char) ((iMonth3 % 10) + 48);
                            c18 = c21;
                            c7 = c13;
                            c13 = c16;
                            c3 = c17;
                            c6 = c5;
                            c8 = c14;
                            c4 = '0';
                            c15 = '0';
                            c17 = '0';
                            i2 = 0;
                            c16 = c19;
                            c2 = c11;
                            c11 = '0';
                        }
                    }
                    if (c7 != c && c11 == c && c16 == c && c18 == ':' && c20 == ':') {
                        int iMonth4 = month(c8, c9, c10);
                        if (iMonth4 <= 0) {
                            return null;
                        }
                        c9 = (char) ((iMonth4 / 10) + 48);
                        c10 = (char) ((iMonth4 % 10) + 48);
                        c18 = c21;
                        c16 = c19;
                        c4 = '0';
                        c2 = c12;
                        c12 = c13;
                        c8 = c15;
                        c3 = c17;
                        c11 = c5;
                        i2 = 0;
                        c13 = '0';
                        c15 = '0';
                        c17 = '0';
                        c7 = c14;
                    } else if (c19 >= '0' && c19 <= '9' && c20 >= '0' && c20 <= '9' && c21 >= '0' && c21 <= '9') {
                        i2 = 1000000 * (((c19 - '0') * 100) + ((c20 - '0') * 10) + (c21 - '0'));
                        c6 = c12;
                        c2 = c5;
                        c3 = c14;
                        c12 = c6;
                        c4 = '0';
                    }
                } else if (c17 == ':' && c20 == ':') {
                    int iMonth5 = month(c7, c8, c9);
                    if (iMonth5 <= 0) {
                        return null;
                    }
                    c9 = (char) ((iMonth5 / 10) + 48);
                    c10 = (char) ((iMonth5 % 10) + 48);
                    c15 = c18;
                    c7 = c13;
                    c3 = c16;
                    c6 = c5;
                    c8 = c14;
                    c13 = '0';
                    c17 = '0';
                    i2 = 0;
                    c18 = c21;
                    c16 = c19;
                    c2 = c11;
                    c4 = '0';
                    c11 = '0';
                } else {
                    c = ' ';
                    if (c6 == c) {
                        if (c18 == ':') {
                        }
                        c = ' ';
                    }
                    if (c7 != c) {
                    }
                    if (c19 >= '0') {
                        i2 = 1000000 * (((c19 - '0') * 100) + ((c20 - '0') * 10) + (c21 - '0'));
                        c6 = c12;
                        c2 = c5;
                        c3 = c14;
                        c12 = c6;
                        c4 = '0';
                    }
                }
            }
            if (c2 >= c4 && c2 <= '9' && c12 >= c4 && c12 <= '9' && c7 >= c4 && c7 <= '9' && c8 >= c4 && c8 <= '9') {
                i3 = ((c2 - c4) * 1000) + ((c12 - c4) * 100) + ((c7 - c4) * 10) + (c8 - c4);
                if (c9 >= c4 && c9 <= '9' && c10 >= c4 && c10 <= '9') {
                    i4 = ((c9 - c4) * 10) + (c10 - c4);
                    if (c11 >= c4 && c11 <= '9' && c6 >= c4 && c6 <= '9') {
                        i5 = ((c11 - c4) * 10) + (c6 - c4);
                        if (c13 >= c4 && c13 <= '9' && c3 >= c4 && c3 <= '9') {
                            i6 = ((c13 - c4) * 10) + (c3 - c4);
                            if (c15 >= c4 && c15 <= '9' && c16 >= c4 && c16 <= '9') {
                                i7 = ((c15 - c4) * 10) + (c16 - c4);
                                if (c17 >= c4 && c17 <= '9' && c18 >= c4 && c18 <= '9') {
                                    return LocalDateTime.m1927of(i3, i4, i5, i6, i7, ((c17 - c4) * 10) + (c18 - c4), i2);
                                }
                            }
                        }
                    }
                }
            }
        } else if ((c15 == 'T' || c15 == ' ') && c18 == ':' && c21 == 'Z') {
            c15 = c19;
            c12 = c6;
            c9 = c10;
            c10 = c11;
            c11 = c13;
            c13 = c16;
            c2 = c5;
            c6 = c14;
            c4 = '0';
            c18 = '0';
            i2 = 0;
            c16 = c20;
            c3 = c17;
            c17 = '0';
            if (c2 >= c4) {
                i3 = ((c2 - c4) * 1000) + ((c12 - c4) * 100) + ((c7 - c4) * 10) + (c8 - c4);
                if (c9 >= c4) {
                    i4 = ((c9 - c4) * 10) + (c10 - c4);
                    if (c11 >= c4) {
                        i5 = ((c11 - c4) * 10) + (c6 - c4);
                        if (c13 >= c4) {
                            i6 = ((c13 - c4) * 10) + (c3 - c4);
                            if (c15 >= c4) {
                                i7 = ((c15 - c4) * 10) + (c16 - c4);
                                if (c17 >= c4) {
                                    return LocalDateTime.m1927of(i3, i4, i5, i6, i7, ((c17 - c4) * 10) + (c18 - c4), i2);
                                }
                            }
                        }
                    }
                }
            }
        } else {
            c22 = '-';
            if (c9 != c22) {
                c = ' ';
                if (c7 != ' ') {
                    if (c6 == c) {
                    }
                }
            }
        }
        return null;
    }

    public static LocalDateTime parseLocalDateTime17(byte[] bArr, int i) {
        String str;
        byte b;
        String str2;
        byte b2;
        String str3;
        byte b3;
        String str4;
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        int i2;
        char c6;
        char c7;
        char c8;
        char c9;
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        char c16;
        char c17;
        char c18;
        if (i + 17 > bArr.length) {
            String str5 = new String(bArr, i, bArr.length - i);
            throw new DateTimeException("illegal input " + str5, str5, 0);
        }
        byte b4 = bArr[i];
        byte b5 = bArr[i + 1];
        byte b6 = bArr[i + 2];
        byte b7 = bArr[i + 3];
        byte b8 = bArr[i + 4];
        byte b9 = bArr[i + 5];
        byte b10 = bArr[i + 6];
        byte b11 = bArr[i + 7];
        byte b12 = bArr[i + 8];
        byte b13 = bArr[i + 9];
        byte b14 = bArr[i + 10];
        byte b15 = bArr[i + 11];
        byte b16 = bArr[i + 12];
        byte b17 = bArr[i + 13];
        byte b18 = bArr[i + 14];
        byte b19 = bArr[i + 15];
        byte b20 = bArr[i + 16];
        if (b8 != 45 || b11 != 45 || ((b14 != 84 && b14 != 32) || b17 != 58 || b20 != 90)) {
            if (b8 == 45 && b10 == 45 && ((b12 == 32 || b12 == 84) && b15 == 58 && b18 == 58)) {
                c10 = (char) b4;
                char c19 = (char) b5;
                char c20 = (char) b6;
                char c21 = (char) b7;
                c7 = (char) b9;
                c14 = (char) b11;
                char c22 = (char) b13;
                char c23 = (char) b14;
                c4 = (char) b16;
                c3 = c23;
                c12 = (char) b20;
                str4 = "illegal input ";
                c5 = '0';
                i2 = 0;
                c8 = c22;
                c15 = (char) b19;
                c2 = '0';
                c = c21;
                c9 = (char) b17;
                c13 = '0';
                c11 = c19;
                c6 = c20;
            } else if (b8 == -27 && b9 == -71 && b10 == -76 && b13 == -26 && b14 == -100 && b15 == -120 && b18 == -26 && b19 == -105 && b20 == -91) {
                c17 = (char) b4;
                c18 = (char) b5;
                c6 = (char) b6;
                c13 = (char) b11;
                c7 = (char) b12;
                c14 = (char) b17;
                c = (char) b7;
                c2 = (char) b16;
                str4 = "illegal input ";
                c9 = '0';
                c8 = '0';
                c15 = '0';
                c12 = '0';
                c3 = '0';
                c4 = '0';
                i2 = 0;
            } else {
                byte b21 = 32;
                if (b6 != 32 || b10 != 32 || b15 != 32) {
                    str = "illegal input ";
                    b = b20;
                } else if (b18 == 58) {
                    c10 = (char) b11;
                    char c24 = (char) b12;
                    char c25 = (char) b13;
                    char c26 = (char) b14;
                    int iMonth = month((char) b7, (char) b8, (char) b9);
                    if (iMonth > 0) {
                        c3 = (char) b17;
                        c13 = (char) ((iMonth / 10) + 48);
                        c4 = (char) b19;
                        str4 = "illegal input ";
                        c12 = '0';
                        i2 = 0;
                        c8 = (char) b16;
                        c14 = (char) b5;
                        c11 = c24;
                        c9 = (char) b20;
                        c5 = '0';
                        c15 = '0';
                        c16 = c26;
                        c2 = (char) b4;
                        c6 = c25;
                        c7 = (char) ((iMonth % 10) + 48);
                        c = c16;
                    } else {
                        String str6 = new String(bArr, i, 17);
                        throw new DateTimeException("illegal input " + str6, str6, 0);
                    }
                } else {
                    str = "illegal input ";
                    b = b20;
                    b21 = 32;
                }
                if (b5 == b21 && b9 == b21 && b14 == b21 && b16 == 58 && b18 == 58) {
                    char c27 = (char) b4;
                    int iMonth2 = month((char) b6, (char) b7, (char) b8);
                    if (iMonth2 > 0) {
                        char c28 = (char) ((iMonth2 / 10) + 48);
                        c7 = (char) ((iMonth2 % 10) + 48);
                        c10 = (char) b10;
                        c11 = (char) b11;
                        char c29 = (char) b12;
                        c = (char) b13;
                        char c30 = (char) b17;
                        c3 = (char) b15;
                        c15 = (char) b19;
                        c12 = (char) b;
                        str4 = str;
                        c8 = '0';
                        c2 = '0';
                        c4 = '0';
                        i2 = 0;
                        c14 = c27;
                        c5 = '0';
                        c13 = c28;
                        c6 = c29;
                        c9 = c30;
                    } else {
                        String str7 = new String(bArr, i, 17);
                        throw new DateTimeException(str + str7, str7, 0);
                    }
                } else {
                    String str8 = str;
                    byte b22 = b;
                    byte b23 = 32;
                    if (b5 != 32 || b9 != 32 || b14 != 32) {
                        str2 = str8;
                        b2 = b22;
                    } else if (b16 == 58 && b19 == 58) {
                        char c31 = (char) b4;
                        int iMonth3 = month((char) b6, (char) b7, (char) b8);
                        if (iMonth3 > 0) {
                            char c32 = (char) ((iMonth3 / 10) + 48);
                            c7 = (char) ((iMonth3 % 10) + 48);
                            c10 = (char) b10;
                            c11 = (char) b11;
                            char c33 = (char) b12;
                            c = (char) b13;
                            c4 = (char) b17;
                            c3 = (char) b15;
                            c12 = (char) b22;
                            str4 = str8;
                            c2 = '0';
                            c15 = '0';
                            i2 = 0;
                            c14 = c31;
                            c13 = c32;
                            c6 = c33;
                            c9 = (char) b18;
                            c5 = '0';
                            c8 = '0';
                        } else {
                            String str9 = new String(bArr, i, 17);
                            throw new DateTimeException(str8 + str9, str9, 0);
                        }
                    } else {
                        str2 = str8;
                        b2 = b22;
                        b23 = 32;
                    }
                    if (b5 != b23 || b9 != b23 || b14 != b23) {
                        str3 = str2;
                        b3 = b2;
                    } else if (b17 == 58 && b19 == 58) {
                        char c34 = (char) b4;
                        int iMonth4 = month((char) b6, (char) b7, (char) b8);
                        if (iMonth4 > 0) {
                            char c35 = (char) ((iMonth4 / 10) + 48);
                            c7 = (char) ((iMonth4 % 10) + 48);
                            char c36 = (char) b10;
                            char c37 = (char) b11;
                            char c38 = (char) b12;
                            c = (char) b13;
                            c3 = (char) b16;
                            c12 = (char) b2;
                            str4 = str2;
                            c5 = '0';
                            c2 = '0';
                            c15 = '0';
                            c4 = '0';
                            i2 = 0;
                            c14 = c34;
                            c10 = c36;
                            c6 = c38;
                            c9 = (char) b18;
                            c8 = (char) b15;
                            c13 = c35;
                            c11 = c37;
                        } else {
                            String str10 = new String(bArr, i, 17);
                            throw new DateTimeException(str2 + str10, str10, 0);
                        }
                    } else {
                        str3 = str2;
                        b3 = b2;
                        b23 = 32;
                    }
                    if (b6 == b23 && b10 == b23 && b15 == b23 && b17 == 58 && b19 == 58) {
                        char c39 = (char) b4;
                        char c40 = (char) b5;
                        int iMonth5 = month((char) b7, (char) b8, (char) b9);
                        if (iMonth5 > 0) {
                            c13 = (char) ((iMonth5 / 10) + 48);
                            c7 = (char) ((iMonth5 % 10) + 48);
                            char c41 = (char) b11;
                            char c42 = (char) b12;
                            char c43 = (char) b13;
                            char c44 = (char) b14;
                            c3 = (char) b16;
                            c12 = (char) b3;
                            str4 = str3;
                            c8 = '0';
                            c15 = '0';
                            c4 = '0';
                            i2 = 0;
                            c2 = c39;
                            c10 = c41;
                            c11 = c42;
                            c9 = (char) b18;
                            c5 = '0';
                            c16 = c44;
                            c14 = c40;
                            c6 = c43;
                            c = c16;
                        } else {
                            String str11 = new String(bArr, i, 17);
                            throw new DateTimeException(str3 + str11, str11, 0);
                        }
                    } else {
                        str4 = str3;
                        byte b24 = b3;
                        char c45 = (char) b4;
                        char c46 = (char) b5;
                        char c47 = (char) b6;
                        c = (char) b7;
                        char c48 = (char) b8;
                        char c49 = (char) b9;
                        c2 = (char) b10;
                        char c50 = (char) b11;
                        char c51 = (char) b12;
                        c3 = (char) b13;
                        c4 = (char) b14;
                        char c52 = (char) b15;
                        char c53 = (char) b16;
                        char c54 = (char) b17;
                        c5 = '0';
                        if (b18 < 48 || b18 > 57 || b19 < 48 || b19 > 57 || b24 < 48 || b24 > 57) {
                            return null;
                        }
                        i2 = (((b18 - 48) * 100) + ((b19 - 48) * 10) + (b24 - 48)) * 1000000;
                        c6 = c47;
                        c7 = c49;
                        c8 = c51;
                        c9 = c52;
                        c10 = c45;
                        c11 = c46;
                        c12 = c54;
                        c13 = c48;
                        c14 = c50;
                        c15 = c53;
                    }
                }
            }
            if (c10 >= c5 || c10 > '9' || c11 < c5 || c11 > '9' || c6 < c5 || c6 > '9' || c < c5 || c > '9') {
                String str12 = new String(bArr, i, 17);
                throw new DateTimeException(str4 + str12, str12, 0);
            }
            int i3 = ((c10 - c5) * 1000) + ((c11 - c5) * 100) + ((c6 - c5) * 10) + (c - c5);
            if (c13 < c5 || c13 > '9' || c7 < c5 || c7 > '9') {
                String str13 = new String(bArr, i, 17);
                throw new DateTimeException(str4 + str13, str13, 0);
            }
            int i4 = ((c13 - c5) * 10) + (c7 - c5);
            if (c2 < c5 || c2 > '9' || c14 < c5 || c14 > '9') {
                String str14 = new String(bArr, i, 17);
                throw new DateTimeException(str4 + str14, str14, 0);
            }
            int i5 = ((c2 - c5) * 10) + (c14 - c5);
            if (c8 < c5 || c8 > '9' || c3 < c5 || c3 > '9') {
                String str15 = new String(bArr, i, 17);
                throw new DateTimeException(str4 + str15, str15, 0);
            }
            int i6 = ((c8 - c5) * 10) + (c3 - c5);
            if (c4 < c5 || c4 > '9' || c9 < c5 || c9 > '9') {
                String str16 = new String(bArr, i, 17);
                throw new DateTimeException(str4 + str16, str16, 0);
            }
            int i7 = ((c4 - c5) * 10) + (c9 - c5);
            if (c15 < c5 || c15 > '9' || c12 < c5 || c12 > '9') {
                String str17 = new String(bArr, i, 17);
                throw new DateTimeException(str4 + str17, str17, 0);
            }
            return LocalDateTime.m1927of(i3, i4, i5, i6, i7, ((c15 - c5) * 10) + (c12 - c5), i2);
        }
        c17 = (char) b4;
        c18 = (char) b5;
        c6 = (char) b6;
        char c55 = (char) b7;
        c13 = (char) b9;
        c7 = (char) b10;
        char c56 = (char) b12;
        c14 = (char) b13;
        c8 = (char) b15;
        char c57 = (char) b16;
        char c58 = (char) b18;
        c9 = (char) b19;
        c3 = c57;
        c4 = c58;
        str4 = "illegal input ";
        c15 = '0';
        c12 = '0';
        i2 = 0;
        c2 = c56;
        c = c55;
        c11 = c18;
        c10 = c17;
        c5 = '0';
        if (c10 >= c5) {
        }
        String str122 = new String(bArr, i, 17);
        throw new DateTimeException(str4 + str122, str122, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0222 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0289 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d1 A[PHI: r5
  0x00d1: PHI (r5v5 char) = (r5v4 char), (r5v4 char), (r5v30 char) binds: [B:30:0x00ad, B:31:0x00af, B:37:0x00bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ca A[PHI: r4
  0x01ca: PHI (r4v4 char) = (r4v3 char), (r4v3 char), (r4v3 char), (r4v23 char) binds: [B:75:0x0171, B:76:0x0173, B:77:0x0175, B:86:0x01c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01cc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0220 A[PHI: r4
  0x0220: PHI (r4v5 char) = (r4v4 char), (r4v4 char), (r4v4 char), (r4v19 char) binds: [B:87:0x01ca, B:88:0x01cc, B:89:0x01ce, B:98:0x021e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LocalDateTime parseLocalDateTime18(char[] cArr, int i) {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        char c6;
        char c7;
        char c8;
        char c9;
        char c10;
        char c11;
        char c12;
        if (i + 18 > cArr.length) {
            String str = new String(cArr, i, cArr.length - i);
            throw new DateTimeException("illegal input " + str, str, 0);
        }
        char c13 = cArr[i];
        char c14 = cArr[i + 1];
        char c15 = cArr[i + 2];
        char c16 = cArr[i + 3];
        char c17 = cArr[i + 4];
        char c18 = cArr[i + 5];
        char c19 = cArr[i + 6];
        char c20 = cArr[i + 7];
        char c21 = cArr[i + 8];
        char c22 = cArr[i + 9];
        char c23 = cArr[i + 10];
        char c24 = cArr[i + 11];
        char c25 = cArr[i + 12];
        char c26 = cArr[i + 13];
        char c27 = cArr[i + 14];
        char c28 = cArr[i + 15];
        char c29 = cArr[i + 16];
        String str2 = "illegal input ";
        char c30 = cArr[i + 17];
        char c31 = '-';
        if (c17 != '-' || c19 != '-') {
            if (c17 == c31 && c20 == c31) {
                if ((c22 != ' ' || c22 == 'T') && c25 == ':' && c28 == ':') {
                    c3 = c26;
                    c8 = c23;
                    c11 = c29;
                    c10 = c13;
                    c22 = c21;
                    c28 = c27;
                    c12 = c24;
                    c20 = '0';
                    c23 = c16;
                    c9 = c15;
                    c7 = '0';
                } else {
                    c31 = '-';
                }
            }
            if (c17 == c31 || c20 != c31) {
                if (c17 == c31 && c20 == c31) {
                    if ((c23 != ' ' || c23 == 'T') && c26 == ':' && c28 == ':') {
                        c23 = c16;
                        c11 = c29;
                        c10 = c13;
                        c20 = c21;
                        c28 = c27;
                        c8 = c24;
                        c12 = c25;
                        c9 = c15;
                        c3 = '0';
                        c7 = '0';
                    } else {
                        c31 = '-';
                    }
                }
                if (c17 != c31 && c20 == c31 && ((c23 == ' ' || c23 == 'T') && c26 == ':' && c29 == ':')) {
                    c12 = c25;
                    c23 = c16;
                    c10 = c13;
                    c20 = c21;
                    c3 = c27;
                    c8 = c24;
                    c11 = '0';
                    c9 = c15;
                    c7 = '0';
                } else if (c14 == ' ' && c18 == ' ' && c23 == ' ' && c25 == ':' && c28 == ':') {
                    int iMonth = month(c15, c16, c17);
                    if (iMonth > 0) {
                        c18 = (char) ((iMonth / 10) + 48);
                        c3 = c26;
                        c10 = c19;
                        c23 = c22;
                        c11 = c29;
                        c22 = c13;
                        c9 = c21;
                        c28 = c27;
                        c12 = c24;
                        c7 = '0';
                        c8 = '0';
                        c19 = (char) ((iMonth % 10) + 48);
                        c14 = c20;
                        c20 = '0';
                    } else {
                        String str3 = new String(cArr, i, 18);
                        throw new DateTimeException(str2 + str3, str3, 0);
                    }
                } else {
                    c = ' ';
                    if (c14 != ' ' && c18 == ' ' && c23 == ' ') {
                        if (c26 == ':' && c28 == ':') {
                            int iMonth2 = month(c15, c16, c17);
                            if (iMonth2 > 0) {
                                c18 = (char) ((iMonth2 / 10) + 48);
                                c14 = c20;
                                c23 = c22;
                                c22 = c13;
                                c9 = c21;
                                c28 = c27;
                                c8 = c24;
                                c3 = '0';
                                c7 = '0';
                                c20 = '0';
                                c19 = (char) ((iMonth2 % 10) + 48);
                                c10 = c19;
                                str2 = str2;
                                c11 = c29;
                                c12 = c25;
                            } else {
                                String str4 = new String(cArr, i, 18);
                                throw new DateTimeException(str2 + str4, str4, 0);
                            }
                        } else {
                            c = ' ';
                            if (c14 != c) {
                                if (c15 == c) {
                                }
                            }
                        }
                    } else {
                        if (c14 != c || c18 != c || c23 != c) {
                            if (c15 == c && c19 == c) {
                                c2 = c14;
                                c4 = c24;
                                if (c4 == c) {
                                    c3 = c27;
                                    c5 = c20;
                                    if (c3 == ':' && c29 == ':') {
                                        int iMonth3 = month(c16, c17, c18);
                                        if (iMonth3 > 0) {
                                            c18 = (char) ((iMonth3 / 10) + 48);
                                            c12 = c26;
                                            c19 = (char) ((iMonth3 % 10) + 48);
                                            c9 = c22;
                                            c20 = c13;
                                            c14 = c21;
                                            c10 = c5;
                                            c8 = c25;
                                            c22 = c2;
                                            c3 = '0';
                                            c7 = '0';
                                        } else {
                                            String str5 = new String(cArr, i, 18);
                                            throw new DateTimeException(str2 + str5, str5, 0);
                                        }
                                    } else {
                                        c6 = ' ';
                                        if (c15 == ' ' && c19 == ' ' && c4 == ' ') {
                                            if (c26 == ':' || c29 != ':') {
                                                c6 = ' ';
                                            } else {
                                                int iMonth4 = month(c16, c17, c18);
                                                if (iMonth4 > 0) {
                                                    c18 = (char) ((iMonth4 / 10) + 48);
                                                    c19 = (char) ((iMonth4 % 10) + 48);
                                                    c9 = c22;
                                                    c20 = c13;
                                                    c14 = c21;
                                                    c10 = c5;
                                                    c12 = c25;
                                                    c22 = c2;
                                                    c7 = '0';
                                                    c8 = '0';
                                                } else {
                                                    String str6 = new String(cArr, i, 18);
                                                    throw new DateTimeException(str2 + str6, str6, 0);
                                                }
                                            }
                                        }
                                        if (c15 != c6 && c19 == c6 && c4 == c6 && c26 == ':' && c28 == ':') {
                                            int iMonth5 = month(c16, c17, c18);
                                            if (iMonth5 > 0) {
                                                c7 = '0';
                                                c18 = (char) ((iMonth5 / 10) + 48);
                                                c19 = (char) ((iMonth5 % 10) + 48);
                                                c28 = c3;
                                                c3 = '0';
                                                c8 = '0';
                                                c9 = c22;
                                                c20 = c13;
                                                c14 = c21;
                                                c10 = c5;
                                                c22 = c2;
                                                str2 = str2;
                                                c11 = c29;
                                                c12 = c25;
                                            } else {
                                                String str7 = new String(cArr, i, 18);
                                                throw new DateTimeException(str2 + str7, str7, 0);
                                            }
                                        } else {
                                            String str8 = new String(cArr, i, 18);
                                            throw new DateTimeException(str2 + str8, str8, 0);
                                        }
                                    }
                                    str2 = str2;
                                    c11 = '0';
                                } else {
                                    c3 = c27;
                                }
                            } else {
                                c2 = c14;
                                c3 = c27;
                                c4 = c24;
                            }
                            c5 = c20;
                            c6 = ' ';
                            if (c15 == ' ') {
                                if (c26 == ':') {
                                }
                                c6 = ' ';
                            }
                            if (c15 != c6) {
                            }
                            String str82 = new String(cArr, i, 18);
                            throw new DateTimeException(str2 + str82, str82, 0);
                        }
                        if (c26 == ':' && c29 == ':') {
                            int iMonth6 = month(c15, c16, c17);
                            if (iMonth6 > 0) {
                                c18 = (char) ((iMonth6 / 10) + 48);
                                c14 = c20;
                                c23 = c22;
                                c22 = c13;
                                c9 = c21;
                                c3 = c27;
                                c8 = c24;
                                c12 = c25;
                                c7 = '0';
                                c20 = '0';
                                str2 = str2;
                                c11 = '0';
                                c19 = (char) ((iMonth6 % 10) + 48);
                                c10 = c19;
                            } else {
                                String str9 = new String(cArr, i, 18);
                                throw new DateTimeException(str2 + str9, str9, 0);
                            }
                        } else {
                            c = ' ';
                            if (c15 == c) {
                                c2 = c14;
                                c3 = c27;
                                c4 = c24;
                                c5 = c20;
                                c6 = ' ';
                                if (c15 == ' ') {
                                }
                                if (c15 != c6) {
                                }
                                String str822 = new String(cArr, i, 18);
                                throw new DateTimeException(str2 + str822, str822, 0);
                            }
                        }
                    }
                }
            } else if ((c23 == ' ' || c23 == 'T') && c25 == ':' && c28 == ':') {
                c3 = c26;
                c23 = c16;
                c11 = c29;
                c10 = c13;
                c20 = c21;
                c28 = c27;
                c12 = c24;
                c8 = '0';
                c9 = c15;
                c7 = '0';
            } else {
                c31 = '-';
                if (c17 == c31) {
                    if (c23 != ' ') {
                        c23 = c16;
                        c11 = c29;
                        c10 = c13;
                        c20 = c21;
                        c28 = c27;
                        c8 = c24;
                        c12 = c25;
                        c9 = c15;
                        c3 = '0';
                        c7 = '0';
                    } else {
                        c23 = c16;
                        c11 = c29;
                        c10 = c13;
                        c20 = c21;
                        c28 = c27;
                        c8 = c24;
                        c12 = c25;
                        c9 = c15;
                        c3 = '0';
                        c7 = '0';
                    }
                }
                if (c17 != c31) {
                }
                if (c14 == ' ') {
                    c = ' ';
                    if (c14 != ' ') {
                        if (c14 != c) {
                        }
                    }
                }
            }
        } else if ((c22 == ' ' || c22 == 'T') && c25 == ':' && c28 == ':') {
            c3 = c26;
            c19 = c18;
            c8 = c23;
            c11 = c29;
            c10 = c13;
            c22 = c21;
            c28 = c27;
            c12 = c24;
            c18 = '0';
            c23 = c16;
            c9 = c15;
            c7 = '0';
        } else {
            c31 = '-';
            if (c17 == c31) {
                if (c22 != ' ') {
                    c3 = c26;
                    c8 = c23;
                    c11 = c29;
                    c10 = c13;
                    c22 = c21;
                    c28 = c27;
                    c12 = c24;
                    c20 = '0';
                    c23 = c16;
                    c9 = c15;
                    c7 = '0';
                } else {
                    c3 = c26;
                    c8 = c23;
                    c11 = c29;
                    c10 = c13;
                    c22 = c21;
                    c28 = c27;
                    c12 = c24;
                    c20 = '0';
                    c23 = c16;
                    c9 = c15;
                    c7 = '0';
                }
            }
            if (c17 == c31) {
                if (c17 == c31) {
                }
                if (c17 != c31) {
                }
                if (c14 == ' ') {
                }
            }
        }
        if (c10 < c7 || c10 > '9' || c14 < c7 || c14 > '9' || c9 < c7 || c9 > '9' || c23 < c7 || c23 > '9') {
            char[] cArr2 = cArr;
            String str10 = str2;
            String str11 = new String(cArr2, i, 18);
            throw new DateTimeException(str10 + str11, str11, 0);
        }
        int i2 = ((c10 - c7) * 1000) + ((c14 - c7) * 100) + ((c9 - c7) * 10) + (c23 - c7);
        if (c18 < c7 || c18 > '9' || c19 < c7 || c19 > '9') {
            String str12 = new String(cArr, i, 18);
            throw new DateTimeException(str2 + str12, str12, 0);
        }
        int i3 = ((c18 - c7) * 10) + (c19 - c7);
        if (c20 < c7 || c20 > '9' || c22 < c7 || c22 > '9') {
            String str13 = new String(cArr, i, 18);
            throw new DateTimeException(str2 + str13, str13, 0);
        }
        int i4 = ((c20 - c7) * 10) + (c22 - c7);
        if (c8 < c7 || c8 > '9' || c12 < c7 || c12 > '9') {
            String str14 = new String(cArr, i, 18);
            throw new DateTimeException(str2 + str14, str14, 0);
        }
        int i5 = ((c8 - c7) * 10) + (c12 - c7);
        if (c3 < c7 || c3 > '9' || c28 < c7 || c28 > '9') {
            String str15 = new String(cArr, i, 18);
            throw new DateTimeException(str2 + str15, str15, 0);
        }
        int i6 = ((c3 - c7) * 10) + (c28 - c7);
        if (c11 < c7 || c11 > '9' || c30 < c7 || c30 > '9') {
            String str16 = new String(cArr, i, 18);
            throw new DateTimeException(str2 + str16, str16, 0);
        }
        return LocalDateTime.m1926of(i2, i3, i4, i5, i6, ((c11 - c7) * 10) + (c30 - '0'));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0234 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x029b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e3 A[PHI: r5
  0x00e3: PHI (r5v6 char) = (r5v5 char), (r5v5 char), (r5v31 char) binds: [B:30:0x00bf, B:31:0x00c1, B:37:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01dc A[PHI: r4
  0x01dc: PHI (r4v5 char) = (r4v4 char), (r4v4 char), (r4v4 char), (r4v24 char) binds: [B:75:0x0183, B:76:0x0185, B:77:0x0187, B:86:0x01da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01de A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0232 A[PHI: r4
  0x0232: PHI (r4v6 char) = (r4v5 char), (r4v5 char), (r4v5 char), (r4v20 char) binds: [B:87:0x01dc, B:88:0x01de, B:89:0x01e0, B:98:0x0230] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LocalDateTime parseLocalDateTime18(byte[] bArr, int i) {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        char c6;
        char c7;
        char c8;
        char c9;
        char c10;
        char c11;
        char c12;
        if (i + 18 > bArr.length) {
            String str = new String(bArr, i, bArr.length - i);
            throw new DateTimeException("illegal input " + str, str, 0);
        }
        char c13 = (char) bArr[i];
        char c14 = (char) bArr[i + 1];
        char c15 = (char) bArr[i + 2];
        char c16 = (char) bArr[i + 3];
        char c17 = (char) bArr[i + 4];
        char c18 = (char) bArr[i + 5];
        char c19 = (char) bArr[i + 6];
        char c20 = (char) bArr[i + 7];
        char c21 = (char) bArr[i + 8];
        char c22 = (char) bArr[i + 9];
        char c23 = (char) bArr[i + 10];
        char c24 = (char) bArr[i + 11];
        char c25 = (char) bArr[i + 12];
        char c26 = (char) bArr[i + 13];
        char c27 = (char) bArr[i + 14];
        char c28 = (char) bArr[i + 15];
        char c29 = (char) bArr[i + 16];
        String str2 = "illegal input ";
        char c30 = (char) bArr[i + 17];
        char c31 = '-';
        if (c17 != '-' || c19 != '-') {
            if (c17 == c31 && c20 == c31) {
                if ((c22 != ' ' || c22 == 'T') && c25 == ':' && c28 == ':') {
                    c3 = c26;
                    c8 = c23;
                    c11 = c29;
                    c10 = c13;
                    c22 = c21;
                    c28 = c27;
                    c12 = c24;
                    c20 = '0';
                    c23 = c16;
                    c9 = c15;
                    c7 = '0';
                } else {
                    c31 = '-';
                }
            }
            if (c17 == c31 || c20 != c31) {
                if (c17 == c31 && c20 == c31) {
                    if ((c23 != ' ' || c23 == 'T') && c26 == ':' && c28 == ':') {
                        c23 = c16;
                        c11 = c29;
                        c10 = c13;
                        c20 = c21;
                        c28 = c27;
                        c8 = c24;
                        c12 = c25;
                        c9 = c15;
                        c3 = '0';
                        c7 = '0';
                    } else {
                        c31 = '-';
                    }
                }
                if (c17 != c31 && c20 == c31 && ((c23 == ' ' || c23 == 'T') && c26 == ':' && c29 == ':')) {
                    c12 = c25;
                    c23 = c16;
                    c10 = c13;
                    c20 = c21;
                    c3 = c27;
                    c8 = c24;
                    c11 = '0';
                    c9 = c15;
                    c7 = '0';
                } else if (c14 == ' ' && c18 == ' ' && c23 == ' ' && c25 == ':' && c28 == ':') {
                    int iMonth = month(c15, c16, c17);
                    if (iMonth > 0) {
                        c18 = (char) ((iMonth / 10) + 48);
                        c3 = c26;
                        c10 = c19;
                        c23 = c22;
                        c11 = c29;
                        c22 = c13;
                        c9 = c21;
                        c28 = c27;
                        c12 = c24;
                        c7 = '0';
                        c8 = '0';
                        c19 = (char) ((iMonth % 10) + 48);
                        c14 = c20;
                        c20 = '0';
                    } else {
                        String str3 = new String(bArr, i, 18);
                        throw new DateTimeException(str2 + str3, str3, 0);
                    }
                } else {
                    c = ' ';
                    if (c14 != ' ' && c18 == ' ' && c23 == ' ') {
                        if (c26 == ':' && c28 == ':') {
                            int iMonth2 = month(c15, c16, c17);
                            if (iMonth2 > 0) {
                                c18 = (char) ((iMonth2 / 10) + 48);
                                c14 = c20;
                                c23 = c22;
                                c22 = c13;
                                c9 = c21;
                                c28 = c27;
                                c8 = c24;
                                c3 = '0';
                                c7 = '0';
                                c20 = '0';
                                c19 = (char) ((iMonth2 % 10) + 48);
                                c10 = c19;
                                str2 = str2;
                                c11 = c29;
                                c12 = c25;
                            } else {
                                String str4 = new String(bArr, i, 18);
                                throw new DateTimeException(str2 + str4, str4, 0);
                            }
                        } else {
                            c = ' ';
                            if (c14 != c) {
                                if (c15 == c) {
                                }
                            }
                        }
                    } else {
                        if (c14 != c || c18 != c || c23 != c) {
                            if (c15 == c && c19 == c) {
                                c2 = c14;
                                c4 = c24;
                                if (c4 == c) {
                                    c3 = c27;
                                    c5 = c20;
                                    if (c3 == ':' && c29 == ':') {
                                        int iMonth3 = month(c16, c17, c18);
                                        if (iMonth3 > 0) {
                                            c18 = (char) ((iMonth3 / 10) + 48);
                                            c12 = c26;
                                            c19 = (char) ((iMonth3 % 10) + 48);
                                            c9 = c22;
                                            c20 = c13;
                                            c14 = c21;
                                            c10 = c5;
                                            c8 = c25;
                                            c22 = c2;
                                            c3 = '0';
                                            c7 = '0';
                                        } else {
                                            String str5 = new String(bArr, i, 18);
                                            throw new DateTimeException(str2 + str5, str5, 0);
                                        }
                                    } else {
                                        c6 = ' ';
                                        if (c15 == ' ' && c19 == ' ' && c4 == ' ') {
                                            if (c26 == ':' || c29 != ':') {
                                                c6 = ' ';
                                            } else {
                                                int iMonth4 = month(c16, c17, c18);
                                                if (iMonth4 > 0) {
                                                    c18 = (char) ((iMonth4 / 10) + 48);
                                                    c19 = (char) ((iMonth4 % 10) + 48);
                                                    c9 = c22;
                                                    c20 = c13;
                                                    c14 = c21;
                                                    c10 = c5;
                                                    c12 = c25;
                                                    c22 = c2;
                                                    c7 = '0';
                                                    c8 = '0';
                                                } else {
                                                    String str6 = new String(bArr, i, 18);
                                                    throw new DateTimeException(str2 + str6, str6, 0);
                                                }
                                            }
                                        }
                                        if (c15 != c6 && c19 == c6 && c4 == c6 && c26 == ':' && c28 == ':') {
                                            int iMonth5 = month(c16, c17, c18);
                                            if (iMonth5 > 0) {
                                                c7 = '0';
                                                c18 = (char) ((iMonth5 / 10) + 48);
                                                c19 = (char) ((iMonth5 % 10) + 48);
                                                c28 = c3;
                                                c3 = '0';
                                                c8 = '0';
                                                c9 = c22;
                                                c20 = c13;
                                                c14 = c21;
                                                c10 = c5;
                                                c22 = c2;
                                                str2 = str2;
                                                c11 = c29;
                                                c12 = c25;
                                            } else {
                                                String str7 = new String(bArr, i, 18);
                                                throw new DateTimeException(str2 + str7, str7, 0);
                                            }
                                        } else {
                                            String str8 = new String(bArr, i, 18);
                                            throw new DateTimeException(str2 + str8, str8, 0);
                                        }
                                    }
                                    str2 = str2;
                                    c11 = '0';
                                } else {
                                    c3 = c27;
                                }
                            } else {
                                c2 = c14;
                                c3 = c27;
                                c4 = c24;
                            }
                            c5 = c20;
                            c6 = ' ';
                            if (c15 == ' ') {
                                if (c26 == ':') {
                                }
                                c6 = ' ';
                            }
                            if (c15 != c6) {
                            }
                            String str82 = new String(bArr, i, 18);
                            throw new DateTimeException(str2 + str82, str82, 0);
                        }
                        if (c26 == ':' && c29 == ':') {
                            int iMonth6 = month(c15, c16, c17);
                            if (iMonth6 > 0) {
                                c18 = (char) ((iMonth6 / 10) + 48);
                                c14 = c20;
                                c23 = c22;
                                c22 = c13;
                                c9 = c21;
                                c3 = c27;
                                c8 = c24;
                                c12 = c25;
                                c7 = '0';
                                c20 = '0';
                                str2 = str2;
                                c11 = '0';
                                c19 = (char) ((iMonth6 % 10) + 48);
                                c10 = c19;
                            } else {
                                String str9 = new String(bArr, i, 18);
                                throw new DateTimeException(str2 + str9, str9, 0);
                            }
                        } else {
                            c = ' ';
                            if (c15 == c) {
                                c2 = c14;
                                c3 = c27;
                                c4 = c24;
                                c5 = c20;
                                c6 = ' ';
                                if (c15 == ' ') {
                                }
                                if (c15 != c6) {
                                }
                                String str822 = new String(bArr, i, 18);
                                throw new DateTimeException(str2 + str822, str822, 0);
                            }
                        }
                    }
                }
            } else if ((c23 == ' ' || c23 == 'T') && c25 == ':' && c28 == ':') {
                c3 = c26;
                c23 = c16;
                c11 = c29;
                c10 = c13;
                c20 = c21;
                c28 = c27;
                c12 = c24;
                c8 = '0';
                c9 = c15;
                c7 = '0';
            } else {
                c31 = '-';
                if (c17 == c31) {
                    if (c23 != ' ') {
                        c23 = c16;
                        c11 = c29;
                        c10 = c13;
                        c20 = c21;
                        c28 = c27;
                        c8 = c24;
                        c12 = c25;
                        c9 = c15;
                        c3 = '0';
                        c7 = '0';
                    } else {
                        c23 = c16;
                        c11 = c29;
                        c10 = c13;
                        c20 = c21;
                        c28 = c27;
                        c8 = c24;
                        c12 = c25;
                        c9 = c15;
                        c3 = '0';
                        c7 = '0';
                    }
                }
                if (c17 != c31) {
                }
                if (c14 == ' ') {
                    c = ' ';
                    if (c14 != ' ') {
                        if (c14 != c) {
                        }
                    }
                }
            }
        } else if ((c22 == ' ' || c22 == 'T') && c25 == ':' && c28 == ':') {
            c3 = c26;
            c19 = c18;
            c8 = c23;
            c11 = c29;
            c10 = c13;
            c22 = c21;
            c28 = c27;
            c12 = c24;
            c18 = '0';
            c23 = c16;
            c9 = c15;
            c7 = '0';
        } else {
            c31 = '-';
            if (c17 == c31) {
                if (c22 != ' ') {
                    c3 = c26;
                    c8 = c23;
                    c11 = c29;
                    c10 = c13;
                    c22 = c21;
                    c28 = c27;
                    c12 = c24;
                    c20 = '0';
                    c23 = c16;
                    c9 = c15;
                    c7 = '0';
                } else {
                    c3 = c26;
                    c8 = c23;
                    c11 = c29;
                    c10 = c13;
                    c22 = c21;
                    c28 = c27;
                    c12 = c24;
                    c20 = '0';
                    c23 = c16;
                    c9 = c15;
                    c7 = '0';
                }
            }
            if (c17 == c31) {
                if (c17 == c31) {
                }
                if (c17 != c31) {
                }
                if (c14 == ' ') {
                }
            }
        }
        if (c10 < c7 || c10 > '9' || c14 < c7 || c14 > '9' || c9 < c7 || c9 > '9' || c23 < c7 || c23 > '9') {
            byte[] bArr2 = bArr;
            String str10 = str2;
            String str11 = new String(bArr2, i, 18);
            throw new DateTimeException(str10 + str11, str11, 0);
        }
        int i2 = ((c10 - c7) * 1000) + ((c14 - c7) * 100) + ((c9 - c7) * 10) + (c23 - c7);
        if (c18 < c7 || c18 > '9' || c19 < c7 || c19 > '9') {
            String str12 = new String(bArr, i, 18);
            throw new DateTimeException(str2 + str12, str12, 0);
        }
        int i3 = ((c18 - c7) * 10) + (c19 - c7);
        if (c20 < c7 || c20 > '9' || c22 < c7 || c22 > '9') {
            String str13 = new String(bArr, i, 18);
            throw new DateTimeException(str2 + str13, str13, 0);
        }
        int i4 = ((c20 - c7) * 10) + (c22 - c7);
        if (c8 < c7 || c8 > '9' || c12 < c7 || c12 > '9') {
            String str14 = new String(bArr, i, 18);
            throw new DateTimeException(str2 + str14, str14, 0);
        }
        int i5 = ((c8 - c7) * 10) + (c12 - c7);
        if (c3 < c7 || c3 > '9' || c28 < c7 || c28 > '9') {
            String str15 = new String(bArr, i, 18);
            throw new DateTimeException(str2 + str15, str15, 0);
        }
        int i6 = ((c3 - c7) * 10) + (c28 - c7);
        if (c11 < c7 || c11 > '9' || c30 < c7 || c30 > '9') {
            String str16 = new String(bArr, i, 18);
            throw new DateTimeException(str2 + str16, str16, 0);
        }
        return LocalDateTime.m1926of(i2, i3, i4, i5, i6, ((c11 - c7) * 10) + (c30 - '0'));
    }

    public static LocalDateTime parseLocalDateTime19(char[] cArr, int i) {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        char c6;
        char c7;
        char c8;
        if (i + 19 > cArr.length) {
            return null;
        }
        char c9 = cArr[i];
        char c10 = cArr[i + 1];
        char c11 = cArr[i + 2];
        char c12 = cArr[i + 3];
        char c13 = cArr[i + 4];
        char c14 = cArr[i + 5];
        char c15 = cArr[i + 6];
        char c16 = cArr[i + 7];
        char c17 = cArr[i + 8];
        char c18 = cArr[i + 9];
        char c19 = cArr[i + 10];
        char c20 = cArr[i + 11];
        char c21 = cArr[i + 12];
        char c22 = cArr[i + 13];
        char c23 = cArr[i + 14];
        char c24 = cArr[i + 15];
        char c25 = cArr[i + 16];
        char c26 = cArr[i + 17];
        char c27 = cArr[i + 18];
        if ((c13 == '-' && c16 == '-' && ((c19 == ' ' || c19 == 'T') && c22 == ':' && c25 == ':')) || (c13 == '/' && c16 == '/' && ((c19 == ' ' || c19 == 'T') && c22 == ':' && c25 == ':'))) {
            c5 = c9;
            c6 = c10;
            c7 = c11;
            c8 = c12;
            c3 = c14;
            c4 = c15;
            c2 = c17;
            c = c18;
        } else {
            if (c11 == '/' && c14 == '/' && ((c19 == ' ' || c19 == 'T') && c22 == ':' && c25 == ':')) {
                c2 = c9;
                c = c10;
            } else {
                if (c10 != ' ' || c14 != ' ' || c19 != ' ' || c22 != ':' || c25 != ':') {
                    return null;
                }
                int iMonth = month(c11, c12, c13);
                if (iMonth > 0) {
                    c13 = (char) ((iMonth % 10) + 48);
                    c12 = (char) ((iMonth / 10) + 48);
                } else {
                    c12 = '0';
                    c13 = '0';
                }
                c = c9;
                c2 = '0';
            }
            c3 = c12;
            c4 = c13;
            c5 = c15;
            c6 = c16;
            c7 = c17;
            c8 = c18;
        }
        return localDateTime(c5, c6, c7, c8, c3, c4, c2, c, c20, c21, c23, c24, c26, c27);
    }

    public static LocalDateTime parseLocalDateTime19(byte[] bArr, int i) {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        char c6;
        char c7;
        if (i + 19 > bArr.length) {
            return null;
        }
        char c8 = (char) bArr[i];
        char c9 = (char) bArr[i + 1];
        char c10 = (char) bArr[i + 2];
        char c11 = (char) bArr[i + 3];
        char c12 = (char) bArr[i + 4];
        char c13 = (char) bArr[i + 5];
        char c14 = (char) bArr[i + 6];
        char c15 = (char) bArr[i + 7];
        char c16 = (char) bArr[i + 8];
        char c17 = (char) bArr[i + 9];
        char c18 = (char) bArr[i + 10];
        char c19 = (char) bArr[i + 11];
        char c20 = (char) bArr[i + 12];
        char c21 = (char) bArr[i + 13];
        char c22 = (char) bArr[i + 14];
        char c23 = (char) bArr[i + 15];
        char c24 = c14;
        char c25 = (char) bArr[i + 16];
        char c26 = c16;
        char c27 = (char) bArr[i + 17];
        char c28 = (char) bArr[i + 18];
        if (c12 == '-' && c15 == '-' && ((c18 == ' ' || c18 == 'T') && c21 == ':' && c25 == ':')) {
            c15 = c9;
            c3 = c11;
            c4 = c17;
            c5 = c8;
            c6 = c10;
            c7 = c13;
        } else {
            char c29 = DXTemplateNamePathUtil.DIR;
            if (c12 == '/' && c15 == '/') {
                if ((c18 != ' ' && c18 != 'T') || c21 != ':' || c25 != ':') {
                    c29 = DXTemplateNamePathUtil.DIR;
                }
                c15 = c9;
                c3 = c11;
                c4 = c17;
                c5 = c8;
                c6 = c10;
                c7 = c13;
            }
            if (c10 == c29 && c13 == c29 && ((c18 == ' ' || c18 == 'T') && c21 == ':' && c25 == ':')) {
                c4 = c9;
                c3 = c17;
                c5 = c24;
                c6 = c26;
                c24 = c12;
                c26 = c8;
                c7 = c11;
            } else {
                if (c9 != ' ' || c13 != ' ' || c18 != ' ' || c21 != ':' || c25 != ':') {
                    return null;
                }
                int iMonth = month(c10, c11, c12);
                if (iMonth > 0) {
                    c = (char) ((iMonth / 10) + 48);
                    c2 = (char) ((iMonth % 10) + 48);
                } else {
                    c = '0';
                    c2 = '0';
                }
                c3 = c17;
                c4 = c8;
                c5 = c24;
                c6 = c26;
                c26 = '0';
                c7 = c;
                c24 = c2;
            }
        }
        return localDateTime(c5, c15, c6, c3, c7, c24, c26, c4, c19, c20, c22, c23, c27, c28);
    }

    public static LocalDateTime parseLocalDateTime20(char[] cArr, int i) {
        char c;
        int i2 = i + 19;
        if (i2 > cArr.length) {
            return null;
        }
        char c2 = cArr[i];
        char c3 = cArr[i + 1];
        char c4 = cArr[i + 2];
        char c5 = cArr[i + 3];
        char c6 = cArr[i + 4];
        char c7 = cArr[i + 5];
        char c8 = cArr[i + 6];
        char c9 = cArr[i + 7];
        char c10 = cArr[i + 8];
        char c11 = cArr[i + 9];
        char c12 = cArr[i + 10];
        char c13 = cArr[i + 11];
        char c14 = cArr[i + 12];
        char c15 = cArr[i + 13];
        char c16 = cArr[i + 14];
        char c17 = cArr[i + 15];
        char c18 = cArr[i + 16];
        char c19 = cArr[i + 17];
        char c20 = cArr[i + 18];
        char c21 = cArr[i2];
        if (c4 != ' ' || c8 != ' ' || c13 != ' ' || c16 != ':' || c19 != ':') {
            return null;
        }
        int iMonth = month(c5, c6, c7);
        char c22 = '0';
        if (iMonth > 0) {
            char c23 = (char) ((iMonth / 10) + 48);
            c = (char) ((iMonth % 10) + 48);
            c22 = c23;
        } else {
            c = '0';
        }
        return localDateTime(c9, c10, c11, c12, c22, c, c2, c3, c14, c15, c17, c18, c20, c21);
    }

    public static LocalDateTime parseLocalDateTime20(byte[] bArr, int i) {
        char c;
        int i2 = i + 19;
        if (i2 > bArr.length) {
            return null;
        }
        char c2 = (char) bArr[i];
        char c3 = (char) bArr[i + 1];
        char c4 = (char) bArr[i + 2];
        char c5 = (char) bArr[i + 3];
        char c6 = (char) bArr[i + 4];
        char c7 = (char) bArr[i + 5];
        char c8 = (char) bArr[i + 6];
        char c9 = (char) bArr[i + 7];
        char c10 = (char) bArr[i + 8];
        char c11 = (char) bArr[i + 9];
        char c12 = (char) bArr[i + 10];
        char c13 = (char) bArr[i + 11];
        char c14 = (char) bArr[i + 12];
        char c15 = (char) bArr[i + 13];
        char c16 = (char) bArr[i + 14];
        char c17 = (char) bArr[i + 15];
        char c18 = (char) bArr[i + 16];
        char c19 = (char) bArr[i + 17];
        char c20 = (char) bArr[i + 18];
        char c21 = (char) bArr[i2];
        if (c4 != ' ' || c8 != ' ' || c13 != ' ' || c16 != ':' || c19 != ':') {
            return null;
        }
        int iMonth = month(c5, c6, c7);
        char c22 = '0';
        if (iMonth > 0) {
            char c23 = (char) ((iMonth / 10) + 48);
            c = (char) ((iMonth % 10) + 48);
            c22 = c23;
        } else {
            c = '0';
        }
        return localDateTime(c9, c10, c11, c12, c22, c, c2, c3, c14, c15, c17, c18, c20, c21);
    }

    public static LocalDateTime parseLocalDateTime26(byte[] bArr, int i) {
        if (i + 26 > bArr.length) {
            return null;
        }
        char c = (char) bArr[i];
        char c2 = (char) bArr[i + 1];
        char c3 = (char) bArr[i + 2];
        char c4 = (char) bArr[i + 3];
        char c5 = (char) bArr[i + 4];
        char c6 = (char) bArr[i + 5];
        char c7 = (char) bArr[i + 6];
        char c8 = (char) bArr[i + 7];
        char c9 = (char) bArr[i + 8];
        char c10 = (char) bArr[i + 9];
        char c11 = (char) bArr[i + 10];
        char c12 = (char) bArr[i + 11];
        char c13 = (char) bArr[i + 12];
        char c14 = (char) bArr[i + 13];
        char c15 = (char) bArr[i + 14];
        char c16 = (char) bArr[i + 15];
        char c17 = (char) bArr[i + 16];
        char c18 = (char) bArr[i + 17];
        char c19 = (char) bArr[i + 18];
        char c20 = (char) bArr[i + 19];
        char c21 = (char) bArr[i + 20];
        char c22 = (char) bArr[i + 21];
        char c23 = (char) bArr[i + 22];
        char c24 = (char) bArr[i + 23];
        char c25 = (char) bArr[i + 24];
        char c26 = (char) bArr[i + 25];
        if (c5 == '-' && c8 == '-' && ((c11 == ' ' || c11 == 'T') && c14 == ':' && c17 == ':' && c20 == '.')) {
            return localDateTime(c, c2, c3, c4, c6, c7, c9, c10, c12, c13, c15, c16, c18, c19, c21, c22, c23, c24, c25, c26, '0', '0', '0');
        }
        return null;
    }

    public static LocalDateTime parseLocalDateTime26(char[] cArr, int i) {
        if (i + 26 > cArr.length) {
            return null;
        }
        char c = cArr[i];
        char c2 = cArr[i + 1];
        char c3 = cArr[i + 2];
        char c4 = cArr[i + 3];
        char c5 = cArr[i + 4];
        char c6 = cArr[i + 5];
        char c7 = cArr[i + 6];
        char c8 = cArr[i + 7];
        char c9 = cArr[i + 8];
        char c10 = cArr[i + 9];
        char c11 = cArr[i + 10];
        char c12 = cArr[i + 11];
        char c13 = cArr[i + 12];
        char c14 = cArr[i + 13];
        char c15 = cArr[i + 14];
        char c16 = cArr[i + 15];
        char c17 = cArr[i + 16];
        char c18 = cArr[i + 17];
        char c19 = cArr[i + 18];
        char c20 = cArr[i + 19];
        char c21 = cArr[i + 20];
        char c22 = cArr[i + 21];
        char c23 = cArr[i + 22];
        char c24 = cArr[i + 23];
        char c25 = cArr[i + 24];
        char c26 = cArr[i + 25];
        if (c5 == '-' && c8 == '-' && ((c11 == ' ' || c11 == 'T') && c14 == ':' && c17 == ':' && c20 == '.')) {
            return localDateTime(c, c2, c3, c4, c6, c7, c9, c10, c12, c13, c15, c16, c18, c19, c21, c22, c23, c24, c25, c26, '0', '0', '0');
        }
        return null;
    }

    public static LocalDateTime parseLocalDateTime27(byte[] bArr, int i) {
        if (i + 27 > bArr.length) {
            return null;
        }
        char c = (char) bArr[i];
        char c2 = (char) bArr[i + 1];
        char c3 = (char) bArr[i + 2];
        char c4 = (char) bArr[i + 3];
        char c5 = (char) bArr[i + 4];
        char c6 = (char) bArr[i + 5];
        char c7 = (char) bArr[i + 6];
        char c8 = (char) bArr[i + 7];
        char c9 = (char) bArr[i + 8];
        char c10 = (char) bArr[i + 9];
        char c11 = (char) bArr[i + 10];
        char c12 = (char) bArr[i + 11];
        char c13 = (char) bArr[i + 12];
        char c14 = (char) bArr[i + 13];
        char c15 = (char) bArr[i + 14];
        char c16 = (char) bArr[i + 15];
        char c17 = (char) bArr[i + 16];
        char c18 = (char) bArr[i + 17];
        char c19 = (char) bArr[i + 18];
        char c20 = (char) bArr[i + 19];
        char c21 = (char) bArr[i + 20];
        char c22 = (char) bArr[i + 21];
        char c23 = (char) bArr[i + 22];
        char c24 = (char) bArr[i + 23];
        char c25 = (char) bArr[i + 24];
        char c26 = (char) bArr[i + 25];
        char c27 = (char) bArr[i + 26];
        if (c5 == '-' && c8 == '-' && ((c11 == ' ' || c11 == 'T') && c14 == ':' && c17 == ':' && c20 == '.')) {
            return localDateTime(c, c2, c3, c4, c6, c7, c9, c10, c12, c13, c15, c16, c18, c19, c21, c22, c23, c24, c25, c26, c27, '0', '0');
        }
        return null;
    }

    public static LocalDateTime parseLocalDateTime27(char[] cArr, int i) {
        if (i + 27 > cArr.length) {
            return null;
        }
        char c = cArr[i];
        char c2 = cArr[i + 1];
        char c3 = cArr[i + 2];
        char c4 = cArr[i + 3];
        char c5 = cArr[i + 4];
        char c6 = cArr[i + 5];
        char c7 = cArr[i + 6];
        char c8 = cArr[i + 7];
        char c9 = cArr[i + 8];
        char c10 = cArr[i + 9];
        char c11 = cArr[i + 10];
        char c12 = cArr[i + 11];
        char c13 = cArr[i + 12];
        char c14 = cArr[i + 13];
        char c15 = cArr[i + 14];
        char c16 = cArr[i + 15];
        char c17 = cArr[i + 16];
        char c18 = cArr[i + 17];
        char c19 = cArr[i + 18];
        char c20 = cArr[i + 19];
        char c21 = cArr[i + 20];
        char c22 = cArr[i + 21];
        char c23 = cArr[i + 22];
        char c24 = cArr[i + 23];
        char c25 = cArr[i + 24];
        char c26 = cArr[i + 25];
        char c27 = cArr[i + 26];
        if (c5 == '-' && c8 == '-' && ((c11 == ' ' || c11 == 'T') && c14 == ':' && c17 == ':' && c20 == '.')) {
            return localDateTime(c, c2, c3, c4, c6, c7, c9, c10, c12, c13, c15, c16, c18, c19, c21, c22, c23, c24, c25, c26, c27, '0', '0');
        }
        return null;
    }

    public static LocalDateTime parseLocalDateTime28(char[] cArr, int i) {
        if (i + 28 > cArr.length) {
            return null;
        }
        char c = cArr[i];
        char c2 = cArr[i + 1];
        char c3 = cArr[i + 2];
        char c4 = cArr[i + 3];
        char c5 = cArr[i + 4];
        char c6 = cArr[i + 5];
        char c7 = cArr[i + 6];
        char c8 = cArr[i + 7];
        char c9 = cArr[i + 8];
        char c10 = cArr[i + 9];
        char c11 = cArr[i + 10];
        char c12 = cArr[i + 11];
        char c13 = cArr[i + 12];
        char c14 = cArr[i + 13];
        char c15 = cArr[i + 14];
        char c16 = cArr[i + 15];
        char c17 = cArr[i + 16];
        char c18 = cArr[i + 17];
        char c19 = cArr[i + 18];
        char c20 = cArr[i + 19];
        char c21 = cArr[i + 20];
        char c22 = cArr[i + 21];
        char c23 = cArr[i + 22];
        char c24 = cArr[i + 23];
        char c25 = cArr[i + 24];
        char c26 = cArr[i + 25];
        char c27 = cArr[i + 26];
        char c28 = cArr[i + 27];
        if (c5 == '-' && c8 == '-' && ((c11 == ' ' || c11 == 'T') && c14 == ':' && c17 == ':' && c20 == '.')) {
            return localDateTime(c, c2, c3, c4, c6, c7, c9, c10, c12, c13, c15, c16, c18, c19, c21, c22, c23, c24, c25, c26, c27, c28, '0');
        }
        return null;
    }

    public static LocalDateTime parseLocalDateTime28(byte[] bArr, int i) {
        if (i + 28 > bArr.length) {
            return null;
        }
        char c = (char) bArr[i];
        char c2 = (char) bArr[i + 1];
        char c3 = (char) bArr[i + 2];
        char c4 = (char) bArr[i + 3];
        char c5 = (char) bArr[i + 4];
        char c6 = (char) bArr[i + 5];
        char c7 = (char) bArr[i + 6];
        char c8 = (char) bArr[i + 7];
        char c9 = (char) bArr[i + 8];
        char c10 = (char) bArr[i + 9];
        char c11 = (char) bArr[i + 10];
        char c12 = (char) bArr[i + 11];
        char c13 = (char) bArr[i + 12];
        char c14 = (char) bArr[i + 13];
        char c15 = (char) bArr[i + 14];
        char c16 = (char) bArr[i + 15];
        char c17 = (char) bArr[i + 16];
        char c18 = (char) bArr[i + 17];
        char c19 = (char) bArr[i + 18];
        char c20 = (char) bArr[i + 19];
        char c21 = (char) bArr[i + 20];
        char c22 = (char) bArr[i + 21];
        char c23 = (char) bArr[i + 22];
        char c24 = (char) bArr[i + 23];
        char c25 = (char) bArr[i + 24];
        char c26 = (char) bArr[i + 25];
        char c27 = (char) bArr[i + 26];
        char c28 = (char) bArr[i + 27];
        if (c5 == '-' && c8 == '-' && ((c11 == ' ' || c11 == 'T') && c14 == ':' && c17 == ':' && c20 == '.')) {
            return localDateTime(c, c2, c3, c4, c6, c7, c9, c10, c12, c13, c15, c16, c18, c19, c21, c22, c23, c24, c25, c26, c27, c28, '0');
        }
        return null;
    }

    public static LocalDateTime parseLocalDateTime29(byte[] bArr, int i) {
        if (i + 29 > bArr.length) {
            return null;
        }
        char c = (char) bArr[i];
        char c2 = (char) bArr[i + 1];
        char c3 = (char) bArr[i + 2];
        char c4 = (char) bArr[i + 3];
        char c5 = (char) bArr[i + 4];
        char c6 = (char) bArr[i + 5];
        char c7 = (char) bArr[i + 6];
        char c8 = (char) bArr[i + 7];
        char c9 = (char) bArr[i + 8];
        char c10 = (char) bArr[i + 9];
        char c11 = (char) bArr[i + 10];
        char c12 = (char) bArr[i + 11];
        char c13 = (char) bArr[i + 12];
        char c14 = (char) bArr[i + 13];
        char c15 = (char) bArr[i + 14];
        char c16 = (char) bArr[i + 15];
        char c17 = (char) bArr[i + 16];
        char c18 = (char) bArr[i + 17];
        char c19 = (char) bArr[i + 18];
        char c20 = (char) bArr[i + 19];
        char c21 = (char) bArr[i + 20];
        char c22 = (char) bArr[i + 21];
        char c23 = (char) bArr[i + 22];
        char c24 = (char) bArr[i + 23];
        char c25 = (char) bArr[i + 24];
        char c26 = (char) bArr[i + 25];
        char c27 = (char) bArr[i + 26];
        char c28 = (char) bArr[i + 27];
        char c29 = (char) bArr[i + 28];
        if (c5 == '-' && c8 == '-' && ((c11 == ' ' || c11 == 'T') && c14 == ':' && c17 == ':' && c20 == '.')) {
            return localDateTime(c, c2, c3, c4, c6, c7, c9, c10, c12, c13, c15, c16, c18, c19, c21, c22, c23, c24, c25, c26, c27, c28, c29);
        }
        return null;
    }

    public static LocalDateTime parseLocalDateTime29(char[] cArr, int i) {
        if (i + 29 > cArr.length) {
            return null;
        }
        char c = cArr[i];
        char c2 = cArr[i + 1];
        char c3 = cArr[i + 2];
        char c4 = cArr[i + 3];
        char c5 = cArr[i + 4];
        char c6 = cArr[i + 5];
        char c7 = cArr[i + 6];
        char c8 = cArr[i + 7];
        char c9 = cArr[i + 8];
        char c10 = cArr[i + 9];
        char c11 = cArr[i + 10];
        char c12 = cArr[i + 11];
        char c13 = cArr[i + 12];
        char c14 = cArr[i + 13];
        char c15 = cArr[i + 14];
        char c16 = cArr[i + 15];
        char c17 = cArr[i + 16];
        char c18 = cArr[i + 17];
        char c19 = cArr[i + 18];
        char c20 = cArr[i + 19];
        char c21 = cArr[i + 20];
        char c22 = cArr[i + 21];
        char c23 = cArr[i + 22];
        char c24 = cArr[i + 23];
        char c25 = cArr[i + 24];
        char c26 = cArr[i + 25];
        char c27 = cArr[i + 26];
        char c28 = cArr[i + 27];
        char c29 = cArr[i + 28];
        if (c5 == '-' && c8 == '-' && ((c11 == ' ' || c11 == 'T') && c14 == ':' && c17 == ':' && c20 == '.')) {
            return localDateTime(c, c2, c3, c4, c6, c7, c9, c10, c12, c13, c15, c16, c18, c19, c21, c22, c23, c24, c25, c26, c27, c28, c29);
        }
        return null;
    }

    public static LocalDateTime parseLocalDateTimeX(char[] cArr, int i, int i2) {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        char c6;
        char c7;
        char c8;
        char c9;
        if (cArr == null || i2 == 0 || i2 < 21 || i2 > 29) {
            return null;
        }
        char c10 = cArr[i];
        char c11 = cArr[i + 1];
        char c12 = cArr[i + 2];
        char c13 = cArr[i + 3];
        char c14 = cArr[i + 4];
        char c15 = cArr[i + 5];
        char c16 = cArr[i + 6];
        char c17 = cArr[i + 7];
        char c18 = cArr[i + 8];
        char c19 = cArr[i + 9];
        char c20 = cArr[i + 10];
        char c21 = cArr[i + 11];
        char c22 = cArr[i + 12];
        char c23 = cArr[i + 13];
        char c24 = cArr[i + 14];
        char c25 = cArr[i + 15];
        char c26 = cArr[i + 16];
        char c27 = cArr[i + 17];
        char c28 = cArr[i + 18];
        char c29 = cArr[i + 19];
        char c30 = '0';
        switch (i2) {
            case 21:
                c = cArr[i + 20];
                c2 = '0';
                c3 = '0';
                c4 = c3;
                c5 = c4;
                c6 = c5;
                c7 = c6;
                c8 = c7;
                break;
            case 22:
                char c31 = cArr[i + 20];
                c2 = cArr[i + 21];
                c = c31;
                c3 = '0';
                c4 = c3;
                c5 = c4;
                c6 = c5;
                c7 = c6;
                c8 = c7;
                break;
            case 23:
                char c32 = cArr[i + 20];
                c2 = cArr[i + 21];
                c3 = cArr[i + 22];
                c = c32;
                c4 = '0';
                c5 = c4;
                c6 = c5;
                c7 = c6;
                c8 = c7;
                break;
            case 24:
                char c33 = cArr[i + 20];
                c2 = cArr[i + 21];
                c3 = cArr[i + 22];
                c4 = cArr[i + 23];
                c = c33;
                c5 = '0';
                c6 = c5;
                c7 = c6;
                c8 = c7;
                break;
            case 25:
                char c34 = cArr[i + 20];
                c2 = cArr[i + 21];
                c3 = cArr[i + 22];
                c4 = cArr[i + 23];
                c9 = cArr[i + 24];
                c = c34;
                c6 = '0';
                c7 = '0';
                c8 = c7;
                c30 = c9;
                c5 = c8;
                break;
            case 26:
                char c35 = cArr[i + 20];
                c2 = cArr[i + 21];
                c3 = cArr[i + 22];
                c4 = cArr[i + 23];
                c9 = cArr[i + 24];
                c6 = cArr[i + 25];
                c = c35;
                c7 = '0';
                c8 = c7;
                c30 = c9;
                c5 = c8;
                break;
            case 27:
                char c36 = cArr[i + 20];
                c2 = cArr[i + 21];
                c3 = cArr[i + 22];
                c4 = cArr[i + 23];
                c9 = cArr[i + 24];
                c6 = cArr[i + 25];
                c7 = cArr[i + 26];
                c = c36;
                c8 = '0';
                c30 = c9;
                c5 = c8;
                break;
            case 28:
                char c37 = cArr[i + 20];
                c2 = cArr[i + 21];
                c3 = cArr[i + 22];
                c4 = cArr[i + 23];
                char c38 = cArr[i + 24];
                c6 = cArr[i + 25];
                c7 = cArr[i + 26];
                c8 = cArr[i + 27];
                c = c37;
                c5 = '0';
                c30 = c38;
                break;
            default:
                char c39 = cArr[i + 20];
                c2 = cArr[i + 21];
                char c40 = cArr[i + 22];
                char c41 = cArr[i + 23];
                char c42 = cArr[i + 24];
                char c43 = cArr[i + 25];
                char c44 = cArr[i + 26];
                char c45 = cArr[i + 27];
                char c46 = cArr[i + 28];
                c = c39;
                c3 = c40;
                c30 = c42;
                c4 = c41;
                c6 = c43;
                c5 = c46;
                c8 = c45;
                c7 = c44;
                break;
        }
        if (c14 == '-' && c17 == '-' && ((c20 == ' ' || c20 == 'T') && c23 == ':' && c26 == ':' && c29 == '.')) {
            return localDateTime(c10, c11, c12, c13, c15, c16, c18, c19, c21, c22, c24, c25, c27, c28, c, c2, c3, c4, c30, c6, c7, c8, c5);
        }
        return null;
    }

    public static LocalDateTime parseLocalDateTimeX(byte[] bArr, int i, int i2) {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        char c6;
        char c7;
        char c8;
        char c9;
        char c10;
        if (bArr == null || i2 == 0 || i2 < 21 || i2 > 29) {
            return null;
        }
        char c11 = (char) bArr[i];
        char c12 = (char) bArr[i + 1];
        char c13 = (char) bArr[i + 2];
        char c14 = (char) bArr[i + 3];
        char c15 = (char) bArr[i + 4];
        char c16 = (char) bArr[i + 5];
        char c17 = (char) bArr[i + 6];
        char c18 = (char) bArr[i + 7];
        char c19 = (char) bArr[i + 8];
        char c20 = (char) bArr[i + 9];
        char c21 = (char) bArr[i + 10];
        char c22 = (char) bArr[i + 11];
        char c23 = (char) bArr[i + 12];
        char c24 = (char) bArr[i + 13];
        char c25 = (char) bArr[i + 14];
        char c26 = (char) bArr[i + 15];
        char c27 = (char) bArr[i + 16];
        char c28 = (char) bArr[i + 17];
        char c29 = (char) bArr[i + 18];
        char c30 = (char) bArr[i + 19];
        switch (i2) {
            case 21:
                c = (char) bArr[i + 20];
                c2 = '0';
                c3 = '0';
                c4 = '0';
                c5 = '0';
                c6 = '0';
                c7 = '0';
                c8 = '0';
                c9 = '0';
                break;
            case 22:
                c10 = (char) bArr[i + 20];
                c4 = (char) bArr[i + 21];
                c2 = '0';
                c5 = '0';
                c6 = '0';
                c7 = c6;
                c8 = c7;
                c9 = c8;
                c = c10;
                c3 = c9;
                break;
            case 23:
                c10 = (char) bArr[i + 20];
                c4 = (char) bArr[i + 21];
                c5 = (char) bArr[i + 22];
                c2 = '0';
                c6 = '0';
                c7 = c6;
                c8 = c7;
                c9 = c8;
                c = c10;
                c3 = c9;
                break;
            case 24:
                c10 = (char) bArr[i + 20];
                c4 = (char) bArr[i + 21];
                c5 = (char) bArr[i + 22];
                c6 = (char) bArr[i + 23];
                c2 = '0';
                c7 = '0';
                c8 = c7;
                c9 = c8;
                c = c10;
                c3 = c9;
                break;
            case 25:
                c10 = (char) bArr[i + 20];
                c4 = (char) bArr[i + 21];
                c5 = (char) bArr[i + 22];
                c6 = (char) bArr[i + 23];
                c7 = (char) bArr[i + 24];
                c2 = '0';
                c8 = '0';
                c9 = c8;
                c = c10;
                c3 = c9;
                break;
            case 26:
                c10 = (char) bArr[i + 20];
                c4 = (char) bArr[i + 21];
                c5 = (char) bArr[i + 22];
                c6 = (char) bArr[i + 23];
                c7 = (char) bArr[i + 24];
                c8 = (char) bArr[i + 25];
                c2 = '0';
                c9 = '0';
                c = c10;
                c3 = c9;
                break;
            case 27:
                char c31 = (char) bArr[i + 20];
                c4 = (char) bArr[i + 21];
                c5 = (char) bArr[i + 22];
                c6 = (char) bArr[i + 23];
                c7 = (char) bArr[i + 24];
                c8 = (char) bArr[i + 25];
                char c32 = (char) bArr[i + 26];
                c2 = '0';
                c9 = '0';
                c = c31;
                c3 = c32;
                break;
            case 28:
                char c33 = (char) bArr[i + 20];
                c4 = (char) bArr[i + 21];
                c5 = (char) bArr[i + 22];
                c6 = (char) bArr[i + 23];
                c7 = (char) bArr[i + 24];
                c8 = (char) bArr[i + 25];
                char c34 = (char) bArr[i + 26];
                c2 = (char) bArr[i + 27];
                c9 = '0';
                c = c33;
                c3 = c34;
                break;
            default:
                c = (char) bArr[i + 20];
                char c35 = (char) bArr[i + 21];
                char c36 = (char) bArr[i + 22];
                char c37 = (char) bArr[i + 23];
                char c38 = (char) bArr[i + 24];
                char c39 = (char) bArr[i + 25];
                char c40 = (char) bArr[i + 26];
                char c41 = (char) bArr[i + 27];
                c9 = (char) bArr[i + 28];
                c2 = c41;
                c8 = c39;
                c6 = c37;
                c5 = c36;
                c4 = c35;
                c3 = c40;
                c7 = c38;
                break;
        }
        if (c15 == '-' && c18 == '-' && ((c21 == ' ' || c21 == 'T') && c24 == ':' && c27 == ':' && c30 == '.')) {
            return localDateTime(c11, c12, c13, c14, c16, c17, c19, c20, c22, c23, c25, c26, c28, c29, c, c4, c5, c6, c7, c8, c3, c2, c9);
        }
        return null;
    }

    public static ZonedDateTime parseZonedDateTime16(char[] cArr, int i, ZoneId zoneId) {
        if (i + 16 > cArr.length) {
            String str = new String(cArr, i, cArr.length - i);
            throw new DateTimeException("illegal input " + str, str, 0);
        }
        char c = cArr[i];
        char c2 = cArr[i + 1];
        char c3 = cArr[i + 2];
        char c4 = cArr[i + 3];
        char c5 = cArr[i + 4];
        char c6 = cArr[i + 5];
        char c7 = cArr[i + 6];
        char c8 = cArr[i + 7];
        char c9 = cArr[i + 8];
        char c10 = cArr[i + 9];
        int i2 = i + 10;
        char c11 = cArr[i2];
        char c12 = cArr[i + 13];
        if (c5 != '-' || c8 != '-' || ((c11 != '+' && c11 != '-') || c12 != ':')) {
            String str2 = new String(cArr, i, 16);
            throw new DateTimeException("illegal input " + str2, str2, 0);
        }
        if (c < '0' || c > '9' || c2 < '0' || c2 > '9' || c3 < '0' || c3 > '9' || c4 < '0' || c4 > '9') {
            String str3 = new String(cArr, i, 16);
            throw new DateTimeException("illegal input " + str3, str3, 0);
        }
        int i3 = ((c - '0') * 1000) + ((c2 - '0') * 100) + ((c3 - '0') * 10) + (c4 - '0');
        if (c6 < '0' || c6 > '9' || c7 < '0' || c7 > '9') {
            String str4 = new String(cArr, i, 16);
            throw new DateTimeException("illegal input " + str4, str4, 0);
        }
        int i4 = ((c6 - '0') * 10) + (c7 - '0');
        if (c9 < '0' || c9 > '9' || c10 < '0' || c10 > '9') {
            String str5 = new String(cArr, i, 16);
            throw new DateTimeException("illegal input " + str5, str5, 0);
        }
        return ZonedDateTime.m1934of(LocalDateTime.m1928of(LocalDate.m1925of(i3, i4, ((c9 - '0') * 10) + (c10 - '0')), LocalTime.MIN), getZoneId(new String(cArr, i2, 6), zoneId));
    }

    public static ZonedDateTime parseZonedDateTime16(byte[] bArr, int i, ZoneId zoneId) {
        if (i + 16 > bArr.length) {
            String str = new String(bArr, i, bArr.length - i);
            throw new DateTimeException("illegal input " + str, str, 0);
        }
        char c = (char) bArr[i];
        char c2 = (char) bArr[i + 1];
        char c3 = (char) bArr[i + 2];
        char c4 = (char) bArr[i + 3];
        char c5 = (char) bArr[i + 4];
        char c6 = (char) bArr[i + 5];
        char c7 = (char) bArr[i + 6];
        char c8 = (char) bArr[i + 7];
        char c9 = (char) bArr[i + 8];
        char c10 = (char) bArr[i + 9];
        int i2 = i + 10;
        char c11 = (char) bArr[i2];
        char c12 = (char) bArr[i + 13];
        if (c5 != '-' || c8 != '-' || ((c11 != '+' && c11 != '-') || c12 != ':')) {
            String str2 = new String(bArr, i, 16);
            throw new DateTimeException("illegal input " + str2, str2, 0);
        }
        if (c < '0' || c > '9' || c2 < '0' || c2 > '9' || c3 < '0' || c3 > '9' || c4 < '0' || c4 > '9') {
            String str3 = new String(bArr, i, 16);
            throw new DateTimeException("illegal input " + str3, str3, 0);
        }
        int i3 = ((c - '0') * 1000) + ((c2 - '0') * 100) + ((c3 - '0') * 10) + (c4 - '0');
        if (c6 < '0' || c6 > '9' || c7 < '0' || c7 > '9') {
            String str4 = new String(bArr, i, 16);
            throw new DateTimeException("illegal input " + str4, str4, 0);
        }
        int i4 = ((c6 - '0') * 10) + (c7 - '0');
        if (c9 < '0' || c9 > '9' || c10 < '0' || c10 > '9') {
            String str5 = new String(bArr, i, 16);
            throw new DateTimeException("illegal input " + str5, str5, 0);
        }
        return ZonedDateTime.m1934of(LocalDateTime.m1928of(LocalDate.m1925of(i3, i4, ((c9 - '0') * 10) + (c10 - '0')), LocalTime.MIN), getZoneId(new String(bArr, i2, 6), zoneId));
    }

    public static ZonedDateTime parseZonedDateTime(String str) {
        return parseZonedDateTime(str, ZoneId.DEFAULT_ZONE_ID);
    }

    public static ZonedDateTime parseZonedDateTime(String str, ZoneId zoneId) {
        if (str == null || str.length() == 0) {
            return null;
        }
        char[] charArray = str.toCharArray();
        ZonedDateTime zonedDateTime = parseZonedDateTime(charArray, 0, charArray.length, zoneId);
        if (zonedDateTime != null) {
            return zonedDateTime;
        }
        switch (str) {
            case "0":
            case "null":
            case "0000-00-00":
                return null;
            default:
                throw new DateTimeException(str, str, 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:339:0x0815, code lost:
    
        if (r5 != 'Z') goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x088d, code lost:
    
        if (r9 != 'Z') goto L378;
     */
    /* JADX WARN: Code restructure failed: missing block: B:403:0x090a, code lost:
    
        if (r12 != 'Z') goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:435:0x0989, code lost:
    
        if (r4 != 'Z') goto L419;
     */
    /* JADX WARN: Code restructure failed: missing block: B:503:0x0ab7, code lost:
    
        if (r4 != 'Z') goto L487;
     */
    /* JADX WARN: Code restructure failed: missing block: B:594:0x0c98, code lost:
    
        if (r9 != 'Z') goto L578;
     */
    /* JADX WARN: Removed duplicated region for block: B:191:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x061a  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x07d1  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x07d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:321:0x07e3  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x081d  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0820  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0865  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0899  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x089c  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x08e0  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x0918  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x091b  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x095f  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0997  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x099a  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x09df  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x0a8d  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0ac5  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0ac8  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x0b6f  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0be1  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x0c5c  */
    /* JADX WARN: Removed duplicated region for block: B:571:0x0c63 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:577:0x0c70  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x0ca4  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x0ca7  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x0cdc  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x0d21  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x0d2f  */
    /* JADX WARN: Removed duplicated region for block: B:616:0x0d39 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:618:0x0d3b  */
    /* JADX WARN: Removed duplicated region for block: B:648:0x0db4  */
    /* JADX WARN: Removed duplicated region for block: B:650:0x0db7  */
    /* JADX WARN: Removed duplicated region for block: B:653:0x0dbe  */
    /* JADX WARN: Removed duplicated region for block: B:724:0x0e64  */
    /* JADX WARN: Removed duplicated region for block: B:729:0x0e7a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ZonedDateTime parseZonedDateTime(byte[] bArr, int i, int i2, ZoneId zoneId) {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        char c6;
        char c7;
        char c8;
        char c9;
        char c10;
        int i3;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        char c16;
        char c17;
        char c18;
        char c19;
        char c20;
        char c21;
        char c22;
        char c23;
        char c24;
        char c25;
        char c26;
        char c27;
        char c28;
        char c29;
        char c30;
        char c31;
        char c32;
        char c33;
        char c34;
        byte[] bArr2;
        boolean z;
        int i4;
        char c35;
        char c36;
        char c37;
        char c38;
        char c39;
        char c40;
        int i5;
        boolean z2;
        char c41;
        char c42;
        char c43;
        char c44;
        char c45;
        char c46;
        char c47;
        char c48;
        char c49;
        char c50;
        char c51;
        char c52;
        char c53;
        char c54;
        char c55;
        char c56;
        char c57;
        char c58;
        char c59;
        char c60;
        char c61;
        char c62;
        char c63;
        char c64;
        int i6;
        boolean z3;
        char c65;
        char c66;
        char c67;
        char c68;
        char c69;
        char c70;
        char c71;
        char c72;
        char c73;
        int i7;
        char c74;
        char c75;
        char c76;
        char c77;
        char c78;
        char c79;
        char c80;
        char c81;
        char c82;
        char c83;
        char c84;
        char c85;
        char c86;
        char c87;
        char c88;
        char c89;
        char c90;
        boolean z4;
        char c91;
        char c92;
        char c93;
        char c94;
        char c95;
        char c96;
        char c97;
        char c98;
        char c99;
        LocalDateTime localDateTime;
        ZoneId zoneId2;
        String str;
        ZoneId zoneId3;
        ZoneId zoneIdM1932of;
        if (bArr == null || i2 == 0) {
            return null;
        }
        if (i2 == 16) {
            return parseZonedDateTime16(bArr, i, zoneId);
        }
        if (i2 < 19) {
            return null;
        }
        char c100 = (char) bArr[i];
        char c101 = (char) bArr[i + 1];
        char c102 = (char) bArr[i + 2];
        byte b = bArr[i + 3];
        char c103 = (char) b;
        char c104 = (char) bArr[i + 4];
        char c105 = (char) bArr[i + 5];
        char c106 = (char) bArr[i + 6];
        char c107 = (char) bArr[i + 7];
        char c108 = (char) bArr[i + 8];
        char c109 = (char) bArr[i + 9];
        char c110 = (char) bArr[i + 10];
        char c111 = (char) bArr[i + 11];
        char c112 = (char) bArr[i + 12];
        char c113 = (char) bArr[i + 13];
        char c114 = (char) bArr[i + 14];
        char c115 = (char) bArr[i + 15];
        char c116 = (char) bArr[i + 16];
        char c117 = (char) bArr[i + 17];
        char c118 = (char) bArr[i + 18];
        char c119 = i2 == 19 ? ' ' : (char) bArr[i + 19];
        boolean z5 = false;
        switch (i2) {
            case 19:
            case 20:
                c = 0;
                c2 = 0;
                c3 = '0';
                c4 = '0';
                c5 = '0';
                c6 = '0';
                c7 = '0';
                c8 = '0';
                c9 = '0';
                c10 = '0';
                break;
            case 21:
                c = (char) bArr[i + 20];
                c2 = 0;
                c3 = '0';
                c4 = '0';
                c5 = '0';
                c6 = '0';
                c7 = '0';
                c8 = '0';
                c9 = '0';
                c10 = '0';
                break;
            case 22:
                char c120 = (char) bArr[i + 20];
                c4 = (char) bArr[i + 21];
                c2 = 0;
                c3 = '0';
                c5 = '0';
                c6 = '0';
                c7 = '0';
                c8 = '0';
                c9 = '0';
                c10 = '0';
                c = c120;
                break;
            case 23:
                char c121 = (char) bArr[i + 20];
                char c122 = (char) bArr[i + 21];
                c3 = (char) bArr[i + 22];
                c2 = 0;
                c5 = '0';
                c6 = '0';
                c7 = '0';
                c8 = '0';
                c9 = '0';
                c10 = '0';
                c = c121;
                c4 = c122;
                break;
            case 24:
                char c123 = (char) bArr[i + 20];
                char c124 = (char) bArr[i + 21];
                char c125 = (char) bArr[i + 22];
                c5 = (char) bArr[i + 23];
                c2 = 0;
                c6 = '0';
                c7 = '0';
                c8 = '0';
                c9 = '0';
                c10 = '0';
                c = c123;
                c4 = c124;
                c3 = c125;
                break;
            case 25:
                char c126 = (char) bArr[i + 20];
                char c127 = (char) bArr[i + 21];
                char c128 = (char) bArr[i + 22];
                char c129 = (char) bArr[i + 23];
                c6 = (char) bArr[i + 24];
                c2 = 0;
                c7 = '0';
                c8 = '0';
                c9 = '0';
                c10 = '0';
                c = c126;
                c4 = c127;
                c3 = c128;
                c5 = c129;
                break;
            case 26:
                char c130 = (char) bArr[i + 20];
                char c131 = (char) bArr[i + 21];
                char c132 = (char) bArr[i + 22];
                char c133 = (char) bArr[i + 23];
                char c134 = (char) bArr[i + 24];
                c7 = (char) bArr[i + 25];
                c2 = 0;
                c8 = '0';
                c9 = '0';
                c10 = '0';
                c = c130;
                c4 = c131;
                c3 = c132;
                c5 = c133;
                c6 = c134;
                break;
            case 27:
                char c135 = (char) bArr[i + 20];
                char c136 = (char) bArr[i + 21];
                char c137 = (char) bArr[i + 22];
                char c138 = (char) bArr[i + 23];
                char c139 = (char) bArr[i + 24];
                char c140 = (char) bArr[i + 25];
                c8 = (char) bArr[i + 26];
                c2 = 0;
                c9 = '0';
                c10 = '0';
                c = c135;
                c4 = c136;
                c3 = c137;
                c5 = c138;
                c6 = c139;
                c7 = c140;
                break;
            case 28:
                char c141 = (char) bArr[i + 20];
                char c142 = (char) bArr[i + 21];
                char c143 = (char) bArr[i + 22];
                char c144 = (char) bArr[i + 23];
                char c145 = (char) bArr[i + 24];
                char c146 = (char) bArr[i + 25];
                char c147 = (char) bArr[i + 26];
                c9 = (char) bArr[i + 27];
                c2 = 0;
                c10 = '0';
                c = c141;
                c4 = c142;
                c3 = c143;
                c5 = c144;
                c6 = c145;
                c7 = c146;
                c8 = c147;
                break;
            case 29:
                char c148 = (char) bArr[i + 20];
                char c149 = (char) bArr[i + 21];
                char c150 = (char) bArr[i + 22];
                char c151 = (char) bArr[i + 23];
                char c152 = (char) bArr[i + 24];
                char c153 = (char) bArr[i + 25];
                char c154 = (char) bArr[i + 26];
                char c155 = (char) bArr[i + 27];
                c10 = (char) bArr[i + 28];
                c2 = 0;
                c = c148;
                c4 = c149;
                c3 = c150;
                c5 = c151;
                c6 = c152;
                c7 = c153;
                c8 = c154;
                c9 = c155;
                break;
            default:
                char c156 = (char) bArr[i + 20];
                char c157 = (char) bArr[i + 21];
                char c158 = (char) bArr[i + 22];
                char c159 = (char) bArr[i + 23];
                char c160 = (char) bArr[i + 24];
                char c161 = (char) bArr[i + 25];
                char c162 = (char) bArr[i + 26];
                char c163 = (char) bArr[i + 27];
                char c164 = (char) bArr[i + 28];
                c2 = (char) bArr[i + 29];
                c = c156;
                c4 = c157;
                c3 = c158;
                c5 = c159;
                c6 = c160;
                c7 = c161;
                c8 = c162;
                c9 = c163;
                c10 = c164;
                break;
        }
        char c165 = c3;
        String str2 = null;
        if (c104 == '-' && c107 == '-' && ((c110 == ' ' || c110 == 'T') && c113 == ':' && c116 == ':' && (c119 == '[' || c119 == 'Z' || c119 == '+' || c119 == '-' || c119 == ' '))) {
            i4 = 19;
            bArr2 = bArr;
            c23 = c117;
            c31 = c102;
            c113 = c111;
            c29 = c105;
            c28 = c106;
            c25 = c114;
            c22 = c118;
            c27 = c108;
            c26 = c109;
            c34 = c112;
            c24 = c115;
        } else {
            if (c104 == '-' && c107 == '-' && c110 == ' ' && c111 == ' ' && c114 == ':' && c117 == ':') {
                i3 = 20;
                if (i2 == 20) {
                    bArr2 = bArr;
                    i4 = 20;
                    c24 = c116;
                    c22 = c119;
                    c31 = c102;
                    c29 = c105;
                    c28 = c106;
                    c34 = c113;
                    c23 = c118;
                    c27 = c108;
                    c26 = c109;
                    c113 = c112;
                    c25 = c115;
                }
            } else {
                i3 = 20;
            }
            if (i2 == i3 && c102 == ' ' && c106 == ' ' && c111 == ' ' && c114 == ':' && c117 == ':') {
                int iMonth = month(c103, c104, c105);
                if (iMonth > 0) {
                    c97 = (char) ((iMonth / 10) + 48);
                    c96 = (char) ((iMonth % 10) + 48);
                } else {
                    c96 = '0';
                    c97 = '0';
                }
                c28 = c96;
                c29 = c97;
                c24 = c116;
                c22 = c119;
                c33 = c107;
                c34 = c113;
                c30 = c110;
                c23 = c118;
                c32 = c108;
                c31 = c109;
                c113 = c112;
                c25 = c115;
                c27 = c100;
                c26 = c101;
                z = false;
                c21 = '0';
                c20 = '0';
                c19 = '0';
                c18 = '0';
                c17 = '0';
                c16 = '0';
                c15 = '0';
                c14 = '0';
                c13 = '0';
                i4 = 20;
            } else {
                if (c104 == '-' && c107 == '-' && ((c110 == ' ' || c110 == 'T') && c113 == ':' && c116 == ':' && c119 == '.' && (i2 == 21 || c4 == '[' || c4 == '+' || c4 == '-' || c4 == 'Z'))) {
                    bArr2 = bArr;
                    c30 = c103;
                    c23 = c117;
                    c31 = c102;
                    c113 = c111;
                    c29 = c105;
                    c28 = c106;
                    c25 = c114;
                    c22 = c118;
                    c27 = c108;
                    c26 = c109;
                    c34 = c112;
                    c24 = c115;
                    c33 = c100;
                    c32 = c101;
                    c20 = '0';
                    c19 = '0';
                    c18 = '0';
                    c17 = '0';
                    c16 = '0';
                    c15 = '0';
                    c14 = '0';
                    c13 = '0';
                    c21 = c;
                    z = c4 == '|';
                    i4 = 21;
                } else {
                    if (c104 == '-' && c107 == '-' && ((c110 == ' ' || c110 == 'T') && c113 == ':' && c116 == ':' && c119 == '.')) {
                        if (i2 != 22) {
                            c11 = c165;
                            c12 = c114;
                            if (c11 == '[' || c11 == '+' || c11 == '-' || c11 == 'Z') {
                            }
                            i4 = 22;
                        } else {
                            c11 = c165;
                            c12 = c114;
                        }
                        bArr2 = bArr;
                        c30 = c103;
                        c23 = c117;
                        c31 = c102;
                        c113 = c111;
                        c20 = c4;
                        c29 = c105;
                        c28 = c106;
                        c22 = c118;
                        c27 = c108;
                        c26 = c109;
                        c34 = c112;
                        c24 = c115;
                        c33 = c100;
                        c32 = c101;
                        c19 = '0';
                        c18 = '0';
                        c17 = '0';
                        c16 = '0';
                        c15 = '0';
                        c14 = '0';
                        c13 = '0';
                        c21 = c;
                        c25 = c12;
                        z = c11 == '|';
                        i4 = 22;
                    } else {
                        c11 = c165;
                        c12 = c114;
                    }
                    if (c104 == '-' && c107 == '-' && ((c110 == ' ' || c110 == 'T') && c113 == ':' && c116 == 'Z' && c117 == '[' && c4 == ']' && i2 == 22)) {
                        i4 = 17;
                        bArr2 = bArr;
                        c30 = c103;
                        c31 = c102;
                        c113 = c111;
                        c29 = c105;
                        c28 = c106;
                        c27 = c108;
                        c26 = c109;
                        c34 = c112;
                        c24 = c115;
                        c33 = c100;
                        c32 = c101;
                        c23 = '0';
                        c22 = '0';
                        c21 = '0';
                        c20 = '0';
                        c19 = '0';
                        c18 = '0';
                        c17 = '0';
                        c16 = '0';
                        c15 = '0';
                        c14 = '0';
                        c13 = '0';
                        z = true;
                        c25 = c12;
                    } else {
                        if (i2 == 22 && c103 == ' ') {
                            c35 = c104;
                            if (c105 == ',' && c106 == ' ' && c111 == ' ' && c113 == ':' && c116 == ':' && c119 == ' ') {
                                c37 = c;
                                if (c37 != 'A' && c37 != 'P') {
                                    i5 = 22;
                                    c38 = c107;
                                    c39 = c101;
                                    c40 = c100;
                                    if (i2 == i5 && c102 == '/' && c105 == '/' && c110 == ' ' && c113 == ':' && c116 == ':' && c119 == ' ') {
                                        if (c37 != 'A') {
                                            c93 = 'P';
                                            if (c37 == 'P') {
                                            }
                                            if (i2 != 23) {
                                                c42 = c40;
                                                c43 = c12;
                                                if (i2 == 23) {
                                                    c44 = c105;
                                                    c45 = c38;
                                                    c46 = c116;
                                                    c47 = c112;
                                                    if (i2 == 24) {
                                                    }
                                                }
                                            }
                                        } else {
                                            c93 = 'P';
                                        }
                                        c41 = c119;
                                        if (c4 == 'M') {
                                            z2 = c37 == c93;
                                            c27 = c103;
                                            c113 = c111;
                                            c33 = c106;
                                            c28 = c39;
                                            c22 = c118;
                                            c31 = c108;
                                            c30 = c109;
                                            c34 = c112;
                                            c24 = c115;
                                            c32 = c38;
                                            c29 = c40;
                                            z = false;
                                            c21 = '0';
                                            c20 = '0';
                                            c19 = '0';
                                            c18 = '0';
                                            c17 = '0';
                                            c16 = '0';
                                            c15 = '0';
                                            c14 = '0';
                                            c13 = '0';
                                            c25 = c12;
                                            c26 = c35;
                                            bArr2 = bArr;
                                            z5 = z2;
                                            c23 = c117;
                                            i4 = 22;
                                        }
                                        if (i2 != 23) {
                                        }
                                    } else {
                                        c41 = c119;
                                        if (i2 != 23 && c103 == ' ' && c105 == ',' && c106 == ' ' && c111 == ' ') {
                                            c43 = c12;
                                            if (c43 == ':' && c117 == ':' && c37 == ' ' && ((c4 == 'A' || c4 == 'P') && c11 == 'M')) {
                                                int iMonth2 = month(c40, c39, c102);
                                                if (iMonth2 > 0) {
                                                    c92 = (char) ((iMonth2 % 10) + 48);
                                                    c91 = (char) ((iMonth2 / 10) + 48);
                                                } else {
                                                    c91 = '0';
                                                    c92 = '0';
                                                }
                                                z4 = c4 == 'P';
                                                bArr2 = bArr;
                                                c24 = c116;
                                                c29 = c91;
                                                c28 = c92;
                                                c34 = c113;
                                                c30 = c110;
                                                c32 = c108;
                                                c31 = c109;
                                                c113 = c112;
                                                c25 = c115;
                                                c33 = c38;
                                                z = false;
                                                c27 = '0';
                                                c21 = '0';
                                                c20 = '0';
                                                c19 = '0';
                                                c18 = '0';
                                                c17 = '0';
                                                c16 = '0';
                                                c15 = '0';
                                                c14 = '0';
                                                c13 = '0';
                                                c22 = c41;
                                                c26 = c35;
                                                z5 = z4;
                                                c23 = c118;
                                                i4 = 23;
                                            } else {
                                                c42 = c40;
                                            }
                                        } else {
                                            c42 = c40;
                                            c43 = c12;
                                        }
                                        if (i2 == 23 || c103 != ' ') {
                                            c44 = c105;
                                        } else {
                                            c44 = c105;
                                            if (c106 == ',') {
                                                c45 = c38;
                                                c46 = c116;
                                                c47 = c112;
                                                if (c45 == ' ' && c47 == ' ' && c43 == ':' && c117 == ':' && c37 == ' ' && ((c4 == 'A' || c4 == 'P') && c11 == 'M')) {
                                                    int iMonth3 = month(c42, c39, c102);
                                                    if (iMonth3 > 0) {
                                                        c90 = (char) ((iMonth3 % 10) + 48);
                                                        c89 = (char) ((iMonth3 / 10) + 48);
                                                    } else {
                                                        c89 = '0';
                                                        c90 = '0';
                                                    }
                                                    z4 = c4 == 'P';
                                                    bArr2 = bArr;
                                                    c29 = c89;
                                                    c28 = c90;
                                                    c34 = c113;
                                                    c31 = c110;
                                                    c33 = c108;
                                                    c32 = c109;
                                                    c25 = c115;
                                                    c24 = c46;
                                                    c30 = c111;
                                                    z = false;
                                                    c113 = '0';
                                                    c21 = '0';
                                                    c20 = '0';
                                                    c19 = '0';
                                                    c18 = '0';
                                                    c17 = '0';
                                                    c16 = '0';
                                                    c15 = '0';
                                                    c14 = '0';
                                                    c13 = '0';
                                                    c22 = c41;
                                                    c26 = c44;
                                                    c27 = c35;
                                                    z5 = z4;
                                                    c23 = c118;
                                                    i4 = 23;
                                                }
                                            }
                                            if (i2 == 24 && c103 == ' ') {
                                                c21 = c37;
                                                if (c106 == ',' && c45 == ' ' && c47 == ' ') {
                                                    c48 = c115;
                                                    c49 = c47;
                                                    c50 = c118;
                                                    if (c48 == ':' && c50 == ':' && c4 == ' ') {
                                                        if (c11 == 'A' || c11 == 'P') {
                                                            c51 = c43;
                                                            c52 = c5;
                                                            if (c52 == 'M') {
                                                                int iMonth4 = month(c42, c39, c102);
                                                                if (iMonth4 > 0) {
                                                                    c87 = (char) ((iMonth4 / 10) + 48);
                                                                    c88 = (char) ((iMonth4 % 10) + 48);
                                                                } else {
                                                                    c87 = '0';
                                                                    c88 = '0';
                                                                }
                                                                bArr2 = bArr;
                                                                c29 = c87;
                                                                c24 = c117;
                                                                c28 = c88;
                                                                c31 = c110;
                                                                c34 = c51;
                                                                c33 = c108;
                                                                c32 = c109;
                                                                c25 = c46;
                                                                c30 = c111;
                                                                z = false;
                                                                c20 = '0';
                                                                c19 = '0';
                                                                c18 = '0';
                                                                c17 = '0';
                                                                c16 = '0';
                                                                c15 = '0';
                                                                c14 = '0';
                                                                c13 = '0';
                                                                c26 = c44;
                                                                c27 = c35;
                                                                c22 = c21;
                                                                z5 = c11 == 'P';
                                                                c21 = '0';
                                                                c23 = c41;
                                                                i4 = 24;
                                                            }
                                                        } else {
                                                            c51 = c43;
                                                            c52 = c5;
                                                            c54 = c35;
                                                            c53 = c11;
                                                            if (c54 == '-' && c45 == '-' && ((c110 == ' ' || c110 == 'T') && c113 == ':')) {
                                                                c55 = c102;
                                                                c56 = c46;
                                                                c58 = c42;
                                                                if (c56 == ':') {
                                                                    c57 = c41;
                                                                    if (c57 == '.') {
                                                                        if (i2 == 23 || c52 == '[') {
                                                                            c86 = '|';
                                                                            c30 = c103;
                                                                            c22 = c50;
                                                                            c23 = c117;
                                                                            c20 = c4;
                                                                            c28 = c106;
                                                                            c24 = c48;
                                                                            c27 = c108;
                                                                            c26 = c109;
                                                                            c34 = c49;
                                                                            c33 = c58;
                                                                            c113 = c111;
                                                                            c18 = '0';
                                                                            c17 = '0';
                                                                            c16 = '0';
                                                                            c15 = '0';
                                                                            c14 = '0';
                                                                            c13 = '0';
                                                                            c29 = c44;
                                                                            c19 = c53;
                                                                            c31 = c55;
                                                                            z = c52 == c86;
                                                                            c32 = c39;
                                                                            c25 = c51;
                                                                            i4 = 23;
                                                                        } else if (c52 != '|') {
                                                                            if (c52 != '+') {
                                                                                if (c52 != '-') {
                                                                                }
                                                                            }
                                                                            c86 = '|';
                                                                            c30 = c103;
                                                                            c22 = c50;
                                                                            c23 = c117;
                                                                            c20 = c4;
                                                                            c28 = c106;
                                                                            c24 = c48;
                                                                            c27 = c108;
                                                                            c26 = c109;
                                                                            c34 = c49;
                                                                            c33 = c58;
                                                                            c113 = c111;
                                                                            c18 = '0';
                                                                            c17 = '0';
                                                                            c16 = '0';
                                                                            c15 = '0';
                                                                            c14 = '0';
                                                                            c13 = '0';
                                                                            c29 = c44;
                                                                            c19 = c53;
                                                                            c31 = c55;
                                                                            z = c52 == c86;
                                                                            c32 = c39;
                                                                            c25 = c51;
                                                                            i4 = 23;
                                                                        } else {
                                                                            c86 = '|';
                                                                            c30 = c103;
                                                                            c22 = c50;
                                                                            c23 = c117;
                                                                            c20 = c4;
                                                                            c28 = c106;
                                                                            c24 = c48;
                                                                            c27 = c108;
                                                                            c26 = c109;
                                                                            c34 = c49;
                                                                            c33 = c58;
                                                                            c113 = c111;
                                                                            c18 = '0';
                                                                            c17 = '0';
                                                                            c16 = '0';
                                                                            c15 = '0';
                                                                            c14 = '0';
                                                                            c13 = '0';
                                                                            c29 = c44;
                                                                            c19 = c53;
                                                                            c31 = c55;
                                                                            z = c52 == c86;
                                                                            c32 = c39;
                                                                            c25 = c51;
                                                                            i4 = 23;
                                                                        }
                                                                    }
                                                                } else {
                                                                    c57 = c41;
                                                                }
                                                            } else {
                                                                c55 = c102;
                                                                c56 = c46;
                                                                c57 = c41;
                                                                c58 = c42;
                                                            }
                                                            if (c54 != '-' && c45 == '-' && ((c110 == ' ' || c110 == 'T') && c113 == ':' && c56 == ':' && c57 == '.')) {
                                                                c59 = c39;
                                                                if (i2 != 24) {
                                                                    c60 = c6;
                                                                    if (c60 != '[') {
                                                                        if (c60 == '|') {
                                                                            c85 = '|';
                                                                            bArr2 = bArr;
                                                                            c30 = c103;
                                                                            c22 = c50;
                                                                            c23 = c117;
                                                                            c18 = c52;
                                                                            c20 = c4;
                                                                            c28 = c106;
                                                                            c24 = c48;
                                                                            c27 = c108;
                                                                            c26 = c109;
                                                                            c34 = c49;
                                                                            c33 = c58;
                                                                            c113 = c111;
                                                                            c17 = '0';
                                                                            c16 = '0';
                                                                            c15 = '0';
                                                                            c14 = '0';
                                                                            c13 = '0';
                                                                            c29 = c44;
                                                                            c19 = c53;
                                                                            c31 = c55;
                                                                            z = c60 != c85;
                                                                            c25 = c51;
                                                                            c32 = c59;
                                                                            i4 = 24;
                                                                        } else if (c60 != '+') {
                                                                            if (c60 != '-') {
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    c60 = c6;
                                                                }
                                                                c85 = '|';
                                                                bArr2 = bArr;
                                                                c30 = c103;
                                                                c22 = c50;
                                                                c23 = c117;
                                                                c18 = c52;
                                                                c20 = c4;
                                                                c28 = c106;
                                                                c24 = c48;
                                                                c27 = c108;
                                                                c26 = c109;
                                                                c34 = c49;
                                                                c33 = c58;
                                                                c113 = c111;
                                                                c17 = '0';
                                                                c16 = '0';
                                                                c15 = '0';
                                                                c14 = '0';
                                                                c13 = '0';
                                                                c29 = c44;
                                                                c19 = c53;
                                                                c31 = c55;
                                                                z = c60 != c85;
                                                                c25 = c51;
                                                                c32 = c59;
                                                                i4 = 24;
                                                            } else {
                                                                c59 = c39;
                                                                c60 = c6;
                                                            }
                                                            if (c54 != '-' && c45 == '-' && ((c110 == ' ' || c110 == 'T') && c113 == ':' && c56 == ':' && c57 == '.')) {
                                                                if (i2 != 25) {
                                                                    c61 = c7;
                                                                    c62 = c117;
                                                                    if (c61 != '[') {
                                                                        if (c61 == '|') {
                                                                            c84 = '|';
                                                                            boolean z6 = c61 != c84;
                                                                            bArr2 = bArr;
                                                                            c22 = c50;
                                                                            c18 = c52;
                                                                            c20 = c4;
                                                                            c17 = c60;
                                                                            c28 = c106;
                                                                            c24 = c48;
                                                                            c27 = c108;
                                                                            c26 = c109;
                                                                            c34 = c49;
                                                                            c33 = c58;
                                                                            c113 = c111;
                                                                            c16 = '0';
                                                                            c15 = '0';
                                                                            c14 = '0';
                                                                            c13 = '0';
                                                                            c29 = c44;
                                                                            c19 = c53;
                                                                            c23 = c62;
                                                                            c31 = c55;
                                                                            c30 = c103;
                                                                            c25 = c51;
                                                                            c32 = c59;
                                                                            z = z6;
                                                                            i4 = 25;
                                                                        } else if (c61 != '+') {
                                                                            if (c61 != '-') {
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    c61 = c7;
                                                                    c62 = c117;
                                                                }
                                                                c84 = '|';
                                                                if (c61 != c84) {
                                                                }
                                                                bArr2 = bArr;
                                                                c22 = c50;
                                                                c18 = c52;
                                                                c20 = c4;
                                                                c17 = c60;
                                                                c28 = c106;
                                                                c24 = c48;
                                                                c27 = c108;
                                                                c26 = c109;
                                                                c34 = c49;
                                                                c33 = c58;
                                                                c113 = c111;
                                                                c16 = '0';
                                                                c15 = '0';
                                                                c14 = '0';
                                                                c13 = '0';
                                                                c29 = c44;
                                                                c19 = c53;
                                                                c23 = c62;
                                                                c31 = c55;
                                                                c30 = c103;
                                                                c25 = c51;
                                                                c32 = c59;
                                                                z = z6;
                                                                i4 = 25;
                                                            } else {
                                                                c61 = c7;
                                                                c62 = c117;
                                                            }
                                                            if (c54 != '-' && c45 == '-' && ((c110 == ' ' || c110 == 'T') && c113 == ':' && c56 == ':' && c57 == '.')) {
                                                                if (i2 != 26) {
                                                                    c63 = c8;
                                                                    c64 = c61;
                                                                    if (c63 != '[') {
                                                                        if (c63 == '|') {
                                                                            c83 = '|';
                                                                            z3 = c63 != c83;
                                                                            i6 = 26;
                                                                            bArr2 = bArr;
                                                                            c22 = c50;
                                                                            c18 = c52;
                                                                            c20 = c4;
                                                                            c17 = c60;
                                                                            c28 = c106;
                                                                            c24 = c48;
                                                                            c27 = c108;
                                                                            c26 = c109;
                                                                            c34 = c49;
                                                                            c33 = c58;
                                                                            c113 = c111;
                                                                            c15 = '0';
                                                                            c14 = '0';
                                                                            c13 = '0';
                                                                            c19 = c53;
                                                                            c23 = c62;
                                                                            c16 = c64;
                                                                            c31 = c55;
                                                                            c30 = c103;
                                                                            c25 = c51;
                                                                            c32 = c59;
                                                                            c29 = c44;
                                                                            z = z3;
                                                                            i4 = i6;
                                                                        } else if (c63 != '+') {
                                                                            if (c63 != '-') {
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    c63 = c8;
                                                                    c64 = c61;
                                                                }
                                                                c83 = '|';
                                                                if (c63 != c83) {
                                                                }
                                                                i6 = 26;
                                                                bArr2 = bArr;
                                                                c22 = c50;
                                                                c18 = c52;
                                                                c20 = c4;
                                                                c17 = c60;
                                                                c28 = c106;
                                                                c24 = c48;
                                                                c27 = c108;
                                                                c26 = c109;
                                                                c34 = c49;
                                                                c33 = c58;
                                                                c113 = c111;
                                                                c15 = '0';
                                                                c14 = '0';
                                                                c13 = '0';
                                                                c19 = c53;
                                                                c23 = c62;
                                                                c16 = c64;
                                                                c31 = c55;
                                                                c30 = c103;
                                                                c25 = c51;
                                                                c32 = c59;
                                                                c29 = c44;
                                                                z = z3;
                                                                i4 = i6;
                                                            } else {
                                                                c63 = c8;
                                                                c64 = c61;
                                                            }
                                                            if (c54 != '-' && c45 == '-' && ((c110 == ' ' || c110 == 'T') && c113 == ':' && c56 == ':' && c57 == '.')) {
                                                                if (i2 != 27) {
                                                                    c65 = c9;
                                                                    c66 = c63;
                                                                    if (c65 == '[' || c65 == '|' || c65 == '+' || c65 == '-' || c65 == 'Z') {
                                                                    }
                                                                    c32 = c59;
                                                                } else {
                                                                    c65 = c9;
                                                                    c66 = c63;
                                                                }
                                                                if (c52 == ' ') {
                                                                    bArr2 = bArr;
                                                                    c22 = c50;
                                                                    c20 = c4;
                                                                    c28 = c106;
                                                                    c24 = c48;
                                                                    c27 = c108;
                                                                    c26 = c109;
                                                                    c34 = c49;
                                                                    c33 = c58;
                                                                    c113 = c111;
                                                                    c18 = '0';
                                                                    c17 = '0';
                                                                    c16 = '0';
                                                                    c15 = '0';
                                                                    c14 = '0';
                                                                    c13 = '0';
                                                                    c29 = c44;
                                                                    c19 = c53;
                                                                    c23 = c62;
                                                                    c31 = c55;
                                                                    i4 = 23;
                                                                    c30 = c103;
                                                                    c25 = c51;
                                                                    z = false;
                                                                    c32 = c59;
                                                                } else {
                                                                    z3 = c65 == '|';
                                                                    i6 = 27;
                                                                    bArr2 = bArr;
                                                                    c22 = c50;
                                                                    c18 = c52;
                                                                    c20 = c4;
                                                                    c17 = c60;
                                                                    c24 = c48;
                                                                    c27 = c108;
                                                                    c26 = c109;
                                                                    c34 = c49;
                                                                    c33 = c58;
                                                                    c113 = c111;
                                                                    c14 = '0';
                                                                    c13 = '0';
                                                                    c19 = c53;
                                                                    c23 = c62;
                                                                    c16 = c64;
                                                                    c15 = c66;
                                                                    c31 = c55;
                                                                    c30 = c103;
                                                                    c28 = c106;
                                                                    c25 = c51;
                                                                    c32 = c59;
                                                                    c29 = c44;
                                                                    z = z3;
                                                                    i4 = i6;
                                                                }
                                                            } else {
                                                                c65 = c9;
                                                                c66 = c63;
                                                            }
                                                            if (c54 != '-' && c45 == '-' && ((c110 == ' ' || c110 == 'T') && c113 == ':' && c56 == ':' && c57 == '.')) {
                                                                if (i2 != 28) {
                                                                    c67 = c10;
                                                                    c68 = c65;
                                                                    if (c67 != '[') {
                                                                        if (c67 == '|') {
                                                                            c82 = '|';
                                                                            bArr2 = bArr;
                                                                            c22 = c50;
                                                                            c18 = c52;
                                                                            c20 = c4;
                                                                            c17 = c60;
                                                                            c24 = c48;
                                                                            c26 = c109;
                                                                            c34 = c49;
                                                                            c33 = c58;
                                                                            c113 = c111;
                                                                            c13 = '0';
                                                                            c19 = c53;
                                                                            c23 = c62;
                                                                            c16 = c64;
                                                                            c15 = c66;
                                                                            c14 = c68;
                                                                            c31 = c55;
                                                                            c30 = c103;
                                                                            c28 = c106;
                                                                            c25 = c51;
                                                                            c27 = c108;
                                                                            c32 = c59;
                                                                            c29 = c44;
                                                                            z = c67 != c82;
                                                                            i4 = 28;
                                                                        } else if (c67 != '+') {
                                                                            if (c67 != '-') {
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    c67 = c10;
                                                                    c68 = c65;
                                                                }
                                                                c82 = '|';
                                                                bArr2 = bArr;
                                                                c22 = c50;
                                                                c18 = c52;
                                                                c20 = c4;
                                                                c17 = c60;
                                                                c24 = c48;
                                                                c26 = c109;
                                                                c34 = c49;
                                                                c33 = c58;
                                                                c113 = c111;
                                                                c13 = '0';
                                                                c19 = c53;
                                                                c23 = c62;
                                                                c16 = c64;
                                                                c15 = c66;
                                                                c14 = c68;
                                                                c31 = c55;
                                                                c30 = c103;
                                                                c28 = c106;
                                                                c25 = c51;
                                                                c27 = c108;
                                                                c32 = c59;
                                                                c29 = c44;
                                                                z = c67 != c82;
                                                                i4 = 28;
                                                            } else {
                                                                c67 = c10;
                                                                c68 = c65;
                                                            }
                                                            if (i2 != 28 && c103 == ' ' && c45 == ' ' && c110 == ' ' && c113 == ':' && c56 == ':' && c57 == ' ' && c52 == ' ') {
                                                                int iMonth5 = month(c54, c44, c106);
                                                                if (iMonth5 > 0) {
                                                                    c81 = (char) ((iMonth5 % 10) + 48);
                                                                    c80 = (char) ((iMonth5 / 10) + 48);
                                                                } else {
                                                                    c80 = '0';
                                                                    c81 = '0';
                                                                }
                                                                str2 = new String(bArr, i + 20, 3);
                                                                c22 = c50;
                                                                i4 = 19;
                                                                bArr2 = bArr;
                                                                c33 = c60;
                                                                c24 = c48;
                                                                c25 = c51;
                                                                c26 = c109;
                                                                c34 = c49;
                                                                c113 = c111;
                                                                z = false;
                                                                c21 = '0';
                                                                c20 = '0';
                                                                c19 = '0';
                                                                c18 = '0';
                                                                c17 = '0';
                                                                c16 = '0';
                                                                c15 = '0';
                                                                c14 = '0';
                                                                c13 = '0';
                                                                c23 = c62;
                                                                c32 = c64;
                                                                c31 = c66;
                                                                c30 = c68;
                                                                c29 = c80;
                                                                c28 = c81;
                                                                c27 = c108;
                                                            } else {
                                                                bArr2 = bArr;
                                                                c22 = c52;
                                                                char c166 = c53;
                                                                char c167 = c21;
                                                                char c168 = c67;
                                                                if (i2 != 28 && c103 == ',' && c54 == ' ' && c106 == ' ' && c110 == ' ' && c48 == ' ' && c50 == ':' && c4 == ':' && c60 == ' ') {
                                                                    int iMonth6 = month(c45, c108, c109);
                                                                    if (iMonth6 > 0) {
                                                                        char c169 = (char) ((iMonth6 / 10) + 48);
                                                                        c78 = (char) ((iMonth6 % 10) + 48);
                                                                        c79 = c169;
                                                                    } else {
                                                                        c78 = '0';
                                                                        c79 = '0';
                                                                    }
                                                                    c25 = c57;
                                                                    c28 = c78;
                                                                    c29 = c79;
                                                                    c23 = c166;
                                                                    c31 = c113;
                                                                    c32 = c49;
                                                                    c33 = c111;
                                                                    c27 = '0';
                                                                    c21 = '0';
                                                                    c19 = '0';
                                                                    c18 = '0';
                                                                    c17 = '0';
                                                                    c16 = '0';
                                                                    c15 = '0';
                                                                    c14 = '0';
                                                                    c13 = '0';
                                                                    z = true;
                                                                    c26 = c44;
                                                                    c34 = c62;
                                                                    c24 = c167;
                                                                    i4 = 24;
                                                                    c113 = c56;
                                                                    c30 = c51;
                                                                } else {
                                                                    char c170 = c50;
                                                                    char c171 = c60;
                                                                    if (i2 != 29 && c103 == ',' && c54 == ' ' && c45 == ' ') {
                                                                        c69 = c103;
                                                                        c70 = c111;
                                                                        if (c70 == ' ' && c56 == ' ' && c57 == ':' && c166 == ':') {
                                                                            c71 = c4;
                                                                            c72 = c64;
                                                                            if (c72 == ' ') {
                                                                                int iMonth7 = month(c108, c109, c110);
                                                                                if (iMonth7 > 0) {
                                                                                    c77 = (char) ((iMonth7 % 10) + 48);
                                                                                    c76 = (char) ((iMonth7 / 10) + 48);
                                                                                } else {
                                                                                    c76 = '0';
                                                                                    c77 = '0';
                                                                                }
                                                                                c29 = c76;
                                                                                c28 = c77;
                                                                                c26 = c106;
                                                                                c32 = c113;
                                                                                c31 = c51;
                                                                                c33 = c49;
                                                                                c24 = c71;
                                                                                c21 = '0';
                                                                                c19 = '0';
                                                                                c18 = '0';
                                                                                c17 = '0';
                                                                                c16 = '0';
                                                                                c15 = '0';
                                                                                c14 = '0';
                                                                                c13 = '0';
                                                                                z = true;
                                                                                c27 = c44;
                                                                                c113 = c62;
                                                                                c23 = c22;
                                                                                c25 = c167;
                                                                                i4 = 25;
                                                                                c30 = c48;
                                                                                c34 = c170;
                                                                                c22 = c171;
                                                                            }
                                                                        }
                                                                        if (c54 == '-' && c45 == '-' && ((c110 == ' ' || c110 == 'T') && c113 == ':' && c56 == ':' && c57 == '.')) {
                                                                            if (i2 != 29) {
                                                                                c73 = c54;
                                                                                c74 = c2;
                                                                                if (c74 != '[') {
                                                                                    if (c74 == '|') {
                                                                                        c75 = '|';
                                                                                        c113 = c70;
                                                                                        c26 = c109;
                                                                                        c19 = c166;
                                                                                        c16 = c72;
                                                                                        c24 = c48;
                                                                                        c17 = c171;
                                                                                        c34 = c49;
                                                                                        c33 = c58;
                                                                                        c29 = c44;
                                                                                        c13 = c168;
                                                                                        c23 = c62;
                                                                                        c15 = c66;
                                                                                        c14 = c68;
                                                                                        c31 = c55;
                                                                                        c18 = c22;
                                                                                        c21 = c167;
                                                                                        z = c74 != c75;
                                                                                        c27 = c108;
                                                                                        i4 = 29;
                                                                                        c28 = c106;
                                                                                        c25 = c51;
                                                                                        c22 = c170;
                                                                                        c30 = c69;
                                                                                        c20 = c71;
                                                                                        c32 = c59;
                                                                                    } else if (c74 != '+') {
                                                                                        if (c74 != '-') {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                c74 = c2;
                                                                            }
                                                                            c75 = '|';
                                                                            c113 = c70;
                                                                            c26 = c109;
                                                                            c19 = c166;
                                                                            c16 = c72;
                                                                            c24 = c48;
                                                                            c17 = c171;
                                                                            c34 = c49;
                                                                            c33 = c58;
                                                                            c29 = c44;
                                                                            c13 = c168;
                                                                            c23 = c62;
                                                                            c15 = c66;
                                                                            c14 = c68;
                                                                            c31 = c55;
                                                                            c18 = c22;
                                                                            c21 = c167;
                                                                            z = c74 != c75;
                                                                            c27 = c108;
                                                                            i4 = 29;
                                                                            c28 = c106;
                                                                            c25 = c51;
                                                                            c22 = c170;
                                                                            c30 = c69;
                                                                            c20 = c71;
                                                                            c32 = c59;
                                                                        } else {
                                                                            c73 = c54;
                                                                        }
                                                                        if (i2 != 22) {
                                                                            char c172 = c62;
                                                                            if (c172 == '+' || c172 == '-') {
                                                                                i4 = 17;
                                                                                c24 = c70;
                                                                                c19 = c56;
                                                                                c26 = c45;
                                                                                c27 = c106;
                                                                                c22 = c113;
                                                                                c20 = c48;
                                                                                c21 = c51;
                                                                                c30 = c69;
                                                                                c33 = c58;
                                                                                z = false;
                                                                                c18 = '0';
                                                                                c17 = '0';
                                                                                c16 = '0';
                                                                                c15 = '0';
                                                                                c14 = '0';
                                                                                c13 = '0';
                                                                                c32 = c59;
                                                                                c28 = c44;
                                                                                c31 = c55;
                                                                                c29 = c73;
                                                                                c34 = c109;
                                                                                c113 = c108;
                                                                                c25 = c110;
                                                                                c23 = c49;
                                                                            } else {
                                                                                i7 = i;
                                                                                c62 = c172;
                                                                            }
                                                                        } else {
                                                                            i7 = i;
                                                                        }
                                                                        if ((i2 != 32 && c106 == ',' && c45 == ' ' && c110 == '-' && c51 == '-' && c57 == ' ' && c166 == ':' && c72 == ':' && bArr2[i7 + 28] == 32) || ((i2 == 33 && c45 == ',' && c108 == ' ' && c70 == '-' && c48 == '-' && c167 == ' ' && c22 == ':' && c66 == ':' && bArr2[i7 + 29] == 32) || ((i2 == 34 && c108 == ',' && c109 == ' ' && c49 == '-' && c56 == '-' && c71 == ' ' && c171 == ':' && c68 == ':' && bArr2[i7 + 30] == 32) || (i2 == 35 && c109 == ',' && c110 == ' ' && c113 == '-' && c62 == '-' && c166 == ' ' && c72 == ':' && c168 == ':' && bArr2[i7 + 31] == 32)))) {
                                                                            return parseZonedDateTimeCookie(new String(bArr2, i7, i2));
                                                                        }
                                                                        if (i2 == 34) {
                                                                            DateTimeFormatter dateTimeFormatterOfPattern = DATE_TIME_FORMATTER_34;
                                                                            if (dateTimeFormatterOfPattern == null) {
                                                                                dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("EEE MMM dd HH:mm:ss O yyyy");
                                                                                DATE_TIME_FORMATTER_34 = dateTimeFormatterOfPattern;
                                                                            }
                                                                            return dateTimeFormatterOfPattern.parseZonedDateTime(new String(bArr2, i7, i2));
                                                                        }
                                                                        if (i2 != 31 || b != 44) {
                                                                            return null;
                                                                        }
                                                                        DateTimeFormatter dateTimeFormatterOfPattern2 = DATE_TIME_FORMATTER_RFC_2822;
                                                                        if (dateTimeFormatterOfPattern2 == null) {
                                                                            dateTimeFormatterOfPattern2 = DateTimeFormatter.ofPattern("EEE, dd MMM yyyy HH:mm:ss Z");
                                                                            DATE_TIME_FORMATTER_RFC_2822 = dateTimeFormatterOfPattern2;
                                                                        }
                                                                        return dateTimeFormatterOfPattern2.parseZonedDateTime(new String(bArr2, i7, i2));
                                                                    }
                                                                    c69 = c103;
                                                                    c70 = c111;
                                                                    c71 = c4;
                                                                    c72 = c64;
                                                                    if (c54 == '-') {
                                                                        c73 = c54;
                                                                        if (i2 != 22) {
                                                                        }
                                                                        if (i2 != 32) {
                                                                            if (i2 == 34) {
                                                                            }
                                                                        } else if (i2 == 34) {
                                                                        }
                                                                        return parseZonedDateTimeCookie(new String(bArr2, i7, i2));
                                                                    }
                                                                }
                                                                c20 = c13;
                                                            }
                                                        }
                                                    }
                                                    c53 = c11;
                                                    c54 = c35;
                                                    if (c54 == '-') {
                                                        c55 = c102;
                                                        c56 = c46;
                                                        c57 = c41;
                                                        c58 = c42;
                                                        if (c54 != '-') {
                                                            c59 = c39;
                                                            c60 = c6;
                                                            if (c54 != '-') {
                                                                c61 = c7;
                                                                c62 = c117;
                                                                if (c54 != '-') {
                                                                    c63 = c8;
                                                                    c64 = c61;
                                                                    if (c54 != '-') {
                                                                        c65 = c9;
                                                                        c66 = c63;
                                                                        if (c54 != '-') {
                                                                            c67 = c10;
                                                                            c68 = c65;
                                                                            if (i2 != 28) {
                                                                                bArr2 = bArr;
                                                                                c22 = c52;
                                                                                char c1662 = c53;
                                                                                char c1672 = c21;
                                                                                char c1682 = c67;
                                                                                if (i2 != 28) {
                                                                                    char c1702 = c50;
                                                                                    char c1712 = c60;
                                                                                    if (i2 != 29) {
                                                                                        c69 = c103;
                                                                                        c70 = c111;
                                                                                        c71 = c4;
                                                                                        c72 = c64;
                                                                                        if (c54 == '-') {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                c51 = c43;
                                                c52 = c5;
                                                c53 = c11;
                                                c54 = c35;
                                                if (c54 == '-') {
                                                }
                                            } else {
                                                c21 = c37;
                                            }
                                            c48 = c115;
                                            c49 = c47;
                                            c50 = c118;
                                            c51 = c43;
                                            c52 = c5;
                                            c53 = c11;
                                            c54 = c35;
                                            if (c54 == '-') {
                                            }
                                        }
                                        c45 = c38;
                                        c46 = c116;
                                        c47 = c112;
                                        if (i2 == 24) {
                                            c21 = c37;
                                            c48 = c115;
                                            c49 = c47;
                                            c50 = c118;
                                            c51 = c43;
                                            c52 = c5;
                                            c53 = c11;
                                            c54 = c35;
                                            if (c54 == '-') {
                                            }
                                        }
                                    }
                                } else if (c4 == 'M') {
                                    int iMonth8 = month(c100, c101, c102);
                                    if (iMonth8 > 0) {
                                        c94 = (char) ((iMonth8 / 10) + 48);
                                        c95 = (char) ((iMonth8 % 10) + 48);
                                    } else {
                                        c94 = '0';
                                        c95 = '0';
                                    }
                                    z2 = c37 == 'P';
                                    bArr2 = bArr;
                                    c29 = c94;
                                    c28 = c95;
                                    c30 = c110;
                                    c22 = c118;
                                    c32 = c108;
                                    c31 = c109;
                                    c34 = c112;
                                    c24 = c115;
                                    c33 = c107;
                                    z = false;
                                    c113 = '0';
                                    c27 = '0';
                                    c21 = '0';
                                    c20 = '0';
                                    c19 = '0';
                                    c18 = '0';
                                    c17 = '0';
                                    c16 = '0';
                                    c15 = '0';
                                    c14 = '0';
                                    c13 = '0';
                                    c25 = c12;
                                    c26 = c35;
                                    z5 = z2;
                                    c23 = c117;
                                    i4 = 22;
                                } else {
                                    c36 = c100;
                                }
                            }
                            c38 = c107;
                            c39 = c101;
                            c40 = c36;
                            i5 = 22;
                            if (i2 == i5) {
                                c41 = c119;
                                if (i2 != 23) {
                                }
                            }
                        } else {
                            c35 = c104;
                        }
                        c36 = c100;
                        c37 = c;
                        c38 = c107;
                        c39 = c101;
                        c40 = c36;
                        i5 = 22;
                        if (i2 == i5) {
                        }
                    }
                }
                if (z5) {
                    int iHourAfterNoon = hourAfterNoon(c113, c34);
                    c99 = (char) ((short) iHourAfterNoon);
                    c98 = (char) (iHourAfterNoon >> 16);
                } else {
                    c98 = c113;
                    c99 = c34;
                }
                localDateTime = localDateTime(c33, c32, c31, c30, c29, c28, c27, c26, c98, c99, c25, c24, c23, c22, c21, c20, c19, c18, c17, c16, c15, c14, c13);
                if (localDateTime == null) {
                    return null;
                }
                if (z) {
                    String str3 = new String(bArr2, i4, i2 - i4);
                    if (str3.equals(AtomString.ATOM_EXT_UTC) || str3.equals("[UTC]")) {
                        zoneIdM1932of = ZoneId.UTC;
                    } else {
                        zoneIdM1932of = ZoneId.m1932of(TimeZone.getTimeZone(str3));
                    }
                } else {
                    if (i4 == i2) {
                        zoneId2 = zoneId;
                        zoneId3 = zoneId2;
                    } else {
                        int i8 = i + i4;
                        char c173 = (char) bArr2[i8];
                        if (c173 == 'Z') {
                            zoneIdM1932of = ZoneId.UTC;
                        } else if (str2 != null) {
                            zoneId2 = zoneId;
                            str = str2;
                            zoneId3 = getZoneId(str, zoneId2);
                        } else {
                            if (c173 == '+' || c173 == '-') {
                                str = new String(bArr2, i8, i2 - i4);
                            } else if (c173 == ' ') {
                                str = new String(bArr2, i8 + 1, (i2 - i4) - 1);
                            } else {
                                if (i4 < i2) {
                                    str = new String(bArr2, i8 + 1, (i2 - i4) - 2);
                                }
                                zoneId2 = zoneId;
                                str = str2;
                                zoneId3 = getZoneId(str, zoneId2);
                            }
                            zoneId2 = zoneId;
                            zoneId3 = getZoneId(str, zoneId2);
                        }
                    }
                    if (zoneId3 != null) {
                        zoneId2 = zoneId3;
                    }
                    if (zoneId2 == null) {
                        zoneId2 = ZoneId.DEFAULT_ZONE_ID;
                    }
                    return ZonedDateTime.ofLocal(localDateTime, zoneId2);
                }
                zoneId3 = zoneIdM1932of;
                zoneId2 = zoneId;
                if (zoneId3 != null) {
                }
                if (zoneId2 == null) {
                }
                return ZonedDateTime.ofLocal(localDateTime, zoneId2);
            }
            bArr2 = bArr;
            if (z5) {
            }
            localDateTime = localDateTime(c33, c32, c31, c30, c29, c28, c27, c26, c98, c99, c25, c24, c23, c22, c21, c20, c19, c18, c17, c16, c15, c14, c13);
            if (localDateTime == null) {
            }
        }
        c33 = c100;
        c32 = c101;
        c30 = c103;
        z = false;
        c21 = '0';
        c20 = '0';
        c19 = '0';
        c18 = '0';
        c17 = '0';
        c16 = '0';
        c15 = '0';
        c14 = '0';
        c13 = '0';
        if (z5) {
        }
        localDateTime = localDateTime(c33, c32, c31, c30, c29, c28, c27, c26, c98, c99, c25, c24, c23, c22, c21, c20, c19, c18, c17, c16, c15, c14, c13);
        if (localDateTime == null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:336:0x07a5, code lost:
    
        if (r6 != 'Z') goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x0820, code lost:
    
        if (r12 != 'Z') goto L375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x08a0, code lost:
    
        if (r4 != 'Z') goto L384;
     */
    /* JADX WARN: Code restructure failed: missing block: B:433:0x0920, code lost:
    
        if (r1 != 'Z') goto L417;
     */
    /* JADX WARN: Code restructure failed: missing block: B:499:0x0a35, code lost:
    
        if (r1 != 'Z') goto L483;
     */
    /* JADX WARN: Code restructure failed: missing block: B:591:0x0c25, code lost:
    
        if (r12 != 'Z') goto L575;
     */
    /* JADX WARN: Removed duplicated region for block: B:190:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x06b9  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x06c0  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0766 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0773  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x07ad  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x07b0  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x07f8  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x082a  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x082d  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0876  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x08ac  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x08af  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x08f6  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x092c  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x092f  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x096b  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0a0b  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0a41  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0a44  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0ae5  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x0afe  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x0b63  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x0be9  */
    /* JADX WARN: Removed duplicated region for block: B:568:0x0bf0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:574:0x0bfd  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x0c2f  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x0c32  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x0c66  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x0cac  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x0cba  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x0cc4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:614:0x0cc6  */
    /* JADX WARN: Removed duplicated region for block: B:644:0x0d3b  */
    /* JADX WARN: Removed duplicated region for block: B:646:0x0d3e  */
    /* JADX WARN: Removed duplicated region for block: B:720:0x0de7  */
    /* JADX WARN: Removed duplicated region for block: B:726:0x0e21  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ZonedDateTime parseZonedDateTime(char[] cArr, int i, int i2, ZoneId zoneId) {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        char c6;
        char c7;
        char c8;
        char c9;
        char c10;
        int i3;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        char c16;
        char c17;
        char c18;
        char c19;
        char c20;
        char c21;
        char c22;
        char c23;
        char c24;
        char c25;
        char c26;
        char c27;
        char c28;
        char c29;
        char c30;
        char c31;
        char c32;
        char c33;
        boolean z;
        char c34;
        boolean z2;
        char[] cArr2;
        int i4;
        char c35;
        char c36;
        char c37;
        char c38;
        char c39;
        char c40;
        char c41;
        int i5;
        char c42;
        char c43;
        char c44;
        char c45;
        char c46;
        char c47;
        char c48;
        char c49;
        char c50;
        char c51;
        char c52;
        char c53;
        char c54;
        char c55;
        char c56;
        char c57;
        char c58;
        char c59;
        char c60;
        char c61;
        char c62;
        char c63;
        char c64;
        char c65;
        char c66;
        char c67;
        char c68;
        char c69;
        char c70;
        char c71;
        char c72;
        char c73;
        char c74;
        char c75;
        char c76;
        char c77;
        char c78;
        char c79;
        char c80;
        char c81;
        char c82;
        char c83;
        char c84;
        char c85;
        char c86;
        char c87;
        char c88;
        char c89;
        char c90;
        char c91;
        char c92;
        char c93;
        char c94;
        char c95;
        char c96;
        char c97;
        char c98;
        char c99;
        char c100;
        char c101;
        char c102;
        char c103;
        char c104;
        LocalDateTime localDateTime;
        ZoneId zoneId2;
        String str;
        ZoneId zoneId3;
        ZoneId zoneIdM1932of;
        int i6 = i;
        if (cArr == null || i2 == 0) {
            return null;
        }
        if (i2 == 16) {
            return parseZonedDateTime16(cArr, i6, zoneId);
        }
        if (i2 < 19) {
            String str2 = new String(cArr, i6, cArr.length - i6);
            throw new DateTimeException("illegal input " + str2, str2, 0);
        }
        char c105 = cArr[i6];
        char c106 = cArr[i6 + 1];
        char c107 = cArr[i6 + 2];
        char c108 = cArr[i6 + 3];
        char c109 = cArr[i6 + 4];
        char c110 = cArr[i6 + 5];
        char c111 = cArr[i6 + 6];
        char c112 = cArr[i6 + 7];
        char c113 = cArr[i6 + 8];
        char c114 = cArr[i6 + 9];
        char c115 = cArr[i6 + 10];
        char c116 = cArr[i6 + 11];
        char c117 = cArr[i6 + 12];
        char c118 = cArr[i6 + 13];
        char c119 = cArr[i6 + 14];
        char c120 = cArr[i6 + 15];
        char c121 = cArr[i6 + 16];
        char c122 = cArr[i6 + 17];
        char c123 = cArr[i6 + 18];
        char c124 = i2 == 19 ? ' ' : cArr[i6 + 19];
        switch (i2) {
            case 19:
            case 20:
                c = '0';
                c2 = '0';
                c3 = '0';
                c4 = '0';
                c5 = '0';
                c6 = '0';
                c7 = '0';
                c8 = '0';
                c9 = 0;
                c10 = 0;
                break;
            case 21:
                c = '0';
                c2 = '0';
                c3 = '0';
                c4 = '0';
                c5 = '0';
                c6 = '0';
                c7 = '0';
                c8 = '0';
                c9 = cArr[i6 + 20];
                c10 = 0;
                break;
            case 22:
                c2 = '0';
                c3 = '0';
                c4 = '0';
                c5 = '0';
                c6 = '0';
                c7 = '0';
                c8 = '0';
                c9 = cArr[i6 + 20];
                c = cArr[i6 + 21];
                c10 = 0;
                break;
            case 23:
                c3 = '0';
                c4 = '0';
                c5 = '0';
                c6 = '0';
                c7 = '0';
                c8 = '0';
                c9 = cArr[i6 + 20];
                c = cArr[i6 + 21];
                c2 = cArr[i6 + 22];
                c10 = 0;
                break;
            case 24:
                c4 = '0';
                c5 = '0';
                c6 = '0';
                c7 = '0';
                c8 = '0';
                c9 = cArr[i6 + 20];
                c = cArr[i6 + 21];
                c2 = cArr[i6 + 22];
                c3 = cArr[i6 + 23];
                c10 = 0;
                break;
            case 25:
                char c125 = cArr[i6 + 20];
                c5 = '0';
                c6 = '0';
                c7 = '0';
                c8 = '0';
                c9 = c125;
                c = cArr[i6 + 21];
                c2 = cArr[i6 + 22];
                c3 = cArr[i6 + 23];
                c4 = cArr[i6 + 24];
                c10 = 0;
                break;
            case 26:
                char c126 = cArr[i6 + 20];
                char c127 = cArr[i6 + 21];
                c6 = '0';
                c7 = '0';
                c8 = '0';
                c9 = c126;
                c = c127;
                c2 = cArr[i6 + 22];
                c3 = cArr[i6 + 23];
                c4 = cArr[i6 + 24];
                c5 = cArr[i6 + 25];
                c10 = 0;
                break;
            case 27:
                char c128 = cArr[i6 + 20];
                char c129 = cArr[i6 + 21];
                char c130 = cArr[i6 + 22];
                c7 = '0';
                c8 = '0';
                c9 = c128;
                c = c129;
                c2 = c130;
                c3 = cArr[i6 + 23];
                c4 = cArr[i6 + 24];
                c5 = cArr[i6 + 25];
                c6 = cArr[i6 + 26];
                c10 = 0;
                break;
            case 28:
                char c131 = cArr[i6 + 20];
                char c132 = cArr[i6 + 21];
                char c133 = cArr[i6 + 22];
                char c134 = cArr[i6 + 23];
                c8 = '0';
                c9 = c131;
                c = c132;
                c2 = c133;
                c3 = c134;
                c4 = cArr[i6 + 24];
                c5 = cArr[i6 + 25];
                c6 = cArr[i6 + 26];
                c7 = cArr[i6 + 27];
                c10 = 0;
                break;
            case 29:
                char c135 = cArr[i6 + 20];
                char c136 = cArr[i6 + 21];
                char c137 = cArr[i6 + 22];
                char c138 = cArr[i6 + 23];
                char c139 = cArr[i6 + 24];
                c9 = c135;
                c = c136;
                c2 = c137;
                c3 = c138;
                c4 = c139;
                c5 = cArr[i6 + 25];
                c6 = cArr[i6 + 26];
                c7 = cArr[i6 + 27];
                c8 = cArr[i6 + 28];
                c10 = 0;
                break;
            default:
                char c140 = cArr[i6 + 20];
                char c141 = cArr[i6 + 21];
                char c142 = cArr[i6 + 22];
                char c143 = cArr[i6 + 23];
                char c144 = cArr[i6 + 24];
                char c145 = cArr[i6 + 25];
                c9 = c140;
                c = c141;
                c2 = c142;
                c3 = c143;
                c4 = c144;
                c5 = c145;
                c6 = cArr[i6 + 26];
                c7 = cArr[i6 + 27];
                c8 = cArr[i6 + 28];
                c10 = cArr[i6 + 29];
                break;
        }
        String str3 = null;
        if (c109 == '-' && c112 == '-' && ((c115 == ' ' || c115 == 'T') && c118 == ':' && c121 == ':' && (c124 == '[' || c124 == 'Z' || c124 == '+' || c124 == '-' || c124 == ' '))) {
            i4 = 19;
            c24 = c122;
            c118 = c116;
            c31 = c107;
            c35 = c110;
            c29 = c111;
            c26 = c119;
            c23 = c123;
            c28 = c113;
            c27 = c114;
            c34 = c117;
            c25 = c120;
            c33 = c105;
            c32 = c106;
            c30 = c108;
            c22 = '0';
            c21 = '0';
            c20 = '0';
            c19 = '0';
            c18 = '0';
            c17 = '0';
            c16 = '0';
            c15 = '0';
            c14 = '0';
            z = false;
            z2 = false;
        } else {
            if (c109 == '-' && c112 == '-' && c115 == ' ' && c116 == ' ' && c119 == ':' && c122 == ':') {
                i3 = 20;
                if (i2 == 20) {
                    z2 = false;
                    cArr2 = cArr;
                    c25 = c121;
                    c23 = c124;
                    c31 = c107;
                    i4 = 20;
                    c35 = c110;
                    c29 = c111;
                    c34 = c118;
                    c24 = c123;
                    c28 = c113;
                    c27 = c114;
                    c118 = c117;
                    c26 = c120;
                    c33 = c105;
                    c32 = c106;
                    c30 = c108;
                    c22 = '0';
                    c21 = '0';
                    c20 = '0';
                    c19 = '0';
                    c18 = '0';
                    c17 = '0';
                    c16 = '0';
                    c15 = '0';
                    c14 = '0';
                    z = false;
                }
                if (z2) {
                    int iHourAfterNoon = hourAfterNoon(c118, c34);
                    c104 = (char) ((short) iHourAfterNoon);
                    c103 = (char) (iHourAfterNoon >> 16);
                } else {
                    c103 = c118;
                    c104 = c34;
                }
                localDateTime = localDateTime(c33, c32, c31, c30, c35, c29, c28, c27, c103, c104, c26, c25, c24, c23, c22, c21, c20, c19, c18, c17, c16, c15, c14);
                if (localDateTime == null) {
                    return null;
                }
                if (z) {
                    String str4 = new String(cArr2, i4, i2 - i4);
                    if (str4.equals(AtomString.ATOM_EXT_UTC) || str4.equals("[UTC]")) {
                        zoneIdM1932of = ZoneId.UTC;
                    } else {
                        zoneIdM1932of = ZoneId.m1932of(TimeZone.getTimeZone(str4));
                    }
                } else {
                    if (i4 == i2) {
                        zoneId2 = zoneId;
                        zoneId3 = zoneId2;
                    } else {
                        int i7 = i6 + i4;
                        char c146 = cArr2[i7];
                        if (c146 == 'Z') {
                            zoneIdM1932of = ZoneId.UTC;
                        } else if (str3 != null) {
                            zoneId2 = zoneId;
                            str = str3;
                            zoneId3 = getZoneId(str, zoneId2);
                        } else {
                            if (c146 == '+' || c146 == '-') {
                                str = new String(cArr2, i7, i2 - i4);
                            } else if (c146 == ' ') {
                                str = new String(cArr2, i7 + 1, (i2 - i4) - 1);
                            } else {
                                if (i4 < i2) {
                                    str = new String(cArr2, i7 + 1, (i2 - i4) - 2);
                                }
                                zoneId2 = zoneId;
                                str = str3;
                                zoneId3 = getZoneId(str, zoneId2);
                            }
                            zoneId2 = zoneId;
                            zoneId3 = getZoneId(str, zoneId2);
                        }
                    }
                    if (zoneId3 != null) {
                        zoneId2 = zoneId3;
                    }
                    if (zoneId2 == null) {
                        zoneId2 = ZoneId.DEFAULT_ZONE_ID;
                    }
                    return ZonedDateTime.ofLocal(localDateTime, zoneId2);
                }
                zoneId3 = zoneIdM1932of;
                zoneId2 = zoneId;
                if (zoneId3 != null) {
                }
                if (zoneId2 == null) {
                }
                return ZonedDateTime.ofLocal(localDateTime, zoneId2);
            }
            i3 = 20;
            if (i2 == i3 && c107 == ' ' && c111 == ' ' && c116 == ' ' && c119 == ':' && c122 == ':') {
                int iMonth = month(c108, c109, c110);
                if (iMonth > 0) {
                    c102 = (char) ((iMonth / 10) + 48);
                    c101 = (char) ((iMonth % 10) + 48);
                } else {
                    c101 = '0';
                    c102 = '0';
                }
                z2 = false;
                c29 = c101;
                c25 = c121;
                c35 = c102;
                c23 = c124;
                c33 = c112;
                c34 = c118;
                c30 = c115;
                c24 = c123;
                c32 = c113;
                c31 = c114;
                c118 = c117;
                c26 = c120;
                c28 = c105;
                c27 = c106;
                c22 = '0';
                c21 = '0';
                c20 = '0';
                c19 = '0';
                c18 = '0';
                c17 = '0';
                c16 = '0';
                c15 = '0';
                c14 = '0';
                i4 = 20;
                z = false;
            } else {
                if (c109 == '-' && c112 == '-' && ((c115 == ' ' || c115 == 'T') && c118 == ':' && c121 == ':' && c124 == '.')) {
                    if (i2 != 21) {
                        c11 = c;
                        if (c11 == '[' || c11 == '+' || c11 == '-' || c11 == 'Z') {
                        }
                        if (z2) {
                        }
                        localDateTime = localDateTime(c33, c32, c31, c30, c35, c29, c28, c27, c103, c104, c26, c25, c24, c23, c22, c21, c20, c19, c18, c17, c16, c15, c14);
                        if (localDateTime == null) {
                        }
                    } else {
                        c11 = c;
                    }
                    i6 = i;
                    z = c11 == '|';
                    c24 = c122;
                    c118 = c116;
                    c30 = c108;
                    c35 = c110;
                    c29 = c111;
                    c26 = c119;
                    c23 = c123;
                    c28 = c113;
                    c27 = c114;
                    c34 = c117;
                    c25 = c120;
                    c33 = c105;
                    c32 = c106;
                    c21 = '0';
                    c20 = '0';
                    c19 = '0';
                    c18 = '0';
                    c17 = '0';
                    c16 = '0';
                    c15 = '0';
                    c14 = '0';
                    c22 = c9;
                    i4 = 21;
                    z2 = false;
                    cArr2 = cArr;
                    c31 = c107;
                    if (z2) {
                    }
                    localDateTime = localDateTime(c33, c32, c31, c30, c35, c29, c28, c27, c103, c104, c26, c25, c24, c23, c22, c21, c20, c19, c18, c17, c16, c15, c14);
                    if (localDateTime == null) {
                    }
                } else {
                    c11 = c;
                }
                if (c109 == '-' && c112 == '-' && ((c115 == ' ' || c115 == 'T') && c118 == ':' && c121 == ':' && c124 == '.')) {
                    if (i2 != 22) {
                        c12 = c2;
                        c13 = c119;
                        if (c12 == '[' || c12 == '+' || c12 == '-' || c12 == 'Z') {
                        }
                        c35 = c110;
                        if (z2) {
                        }
                        localDateTime = localDateTime(c33, c32, c31, c30, c35, c29, c28, c27, c103, c104, c26, c25, c24, c23, c22, c21, c20, c19, c18, c17, c16, c15, c14);
                        if (localDateTime == null) {
                        }
                    } else {
                        c12 = c2;
                        c13 = c119;
                    }
                    c21 = c11;
                    z = c12 == '|';
                    c24 = c122;
                    c118 = c116;
                    c30 = c108;
                    c29 = c111;
                    c23 = c123;
                    c28 = c113;
                    c27 = c114;
                    c34 = c117;
                    c25 = c120;
                    c33 = c105;
                    c32 = c106;
                    c20 = '0';
                    c19 = '0';
                    c18 = '0';
                    c17 = '0';
                    c16 = '0';
                    c15 = '0';
                    c14 = '0';
                    c22 = c9;
                    c26 = c13;
                    i4 = 22;
                    z2 = false;
                    cArr2 = cArr;
                    i6 = i;
                    c31 = c107;
                    c35 = c110;
                    if (z2) {
                    }
                    localDateTime = localDateTime(c33, c32, c31, c30, c35, c29, c28, c27, c103, c104, c26, c25, c24, c23, c22, c21, c20, c19, c18, c17, c16, c15, c14);
                    if (localDateTime == null) {
                    }
                } else {
                    c12 = c2;
                    c13 = c119;
                }
                if (c109 != '-' || c112 != '-' || ((c115 != ' ' && c115 != 'T') || c118 != ':' || c121 != 'Z' || c122 != '[' || c11 != ']' || i2 != 22)) {
                    if (i2 == 22 && c108 == ' ') {
                        c36 = c109;
                        if (c110 == ',' && c111 == ' ' && c116 == ' ' && c118 == ':' && c121 == ':' && c124 == ' ') {
                            c38 = c9;
                            if (c38 != 'A' && c38 != 'P') {
                                i5 = 22;
                                c39 = c112;
                                c40 = c106;
                                c41 = c105;
                                if (i2 == i5 && c107 == '/' && c110 == '/' && c115 == ' ' && c118 == ':' && c121 == ':' && c124 == ' ') {
                                    if (c38 != 'A') {
                                        c98 = 'P';
                                        if (c38 == 'P') {
                                        }
                                        if (i2 != 23) {
                                            c43 = c41;
                                            c44 = c13;
                                            if (i2 == 23) {
                                                c35 = c110;
                                                c45 = c39;
                                                c46 = c121;
                                                c47 = c117;
                                                if (i2 == 24) {
                                                }
                                            }
                                        }
                                    } else {
                                        c98 = 'P';
                                    }
                                    c42 = c124;
                                    if (c11 == 'M') {
                                        boolean z3 = c38 == c98;
                                        i6 = i;
                                        c24 = c122;
                                        c118 = c116;
                                        c28 = c108;
                                        c33 = c111;
                                        c29 = c40;
                                        c23 = c123;
                                        c31 = c113;
                                        c30 = c114;
                                        c34 = c117;
                                        c25 = c120;
                                        c32 = c39;
                                        c21 = '0';
                                        c20 = '0';
                                        c19 = '0';
                                        c18 = '0';
                                        c17 = '0';
                                        c16 = '0';
                                        c15 = '0';
                                        c14 = '0';
                                        c26 = c13;
                                        c27 = c36;
                                        z = false;
                                        cArr2 = cArr;
                                        z2 = z3;
                                        c35 = c41;
                                        c22 = '0';
                                        i4 = 22;
                                    } else if (i2 != 23) {
                                    }
                                } else {
                                    c42 = c124;
                                    if (i2 != 23 && c108 == ' ' && c110 == ',' && c111 == ' ' && c116 == ' ') {
                                        c44 = c13;
                                        if (c44 == ':' && c122 == ':' && c38 == ' ' && ((c11 == 'A' || c11 == 'P') && c12 == 'M')) {
                                            int iMonth2 = month(c41, c40, c107);
                                            if (iMonth2 > 0) {
                                                c96 = (char) ((iMonth2 / 10) + 48);
                                                c97 = (char) ((iMonth2 % 10) + 48);
                                            } else {
                                                c96 = '0';
                                                c97 = '0';
                                            }
                                            i6 = i;
                                            z2 = c11 == 'P';
                                            c25 = c121;
                                            c35 = c96;
                                            c29 = c97;
                                            c34 = c118;
                                            c30 = c115;
                                            c24 = c123;
                                            c32 = c113;
                                            c118 = c117;
                                            c26 = c120;
                                            c33 = c39;
                                            c28 = '0';
                                            c21 = '0';
                                            c20 = '0';
                                            c19 = '0';
                                            c18 = '0';
                                            c17 = '0';
                                            c16 = '0';
                                            c15 = '0';
                                            c14 = '0';
                                            c23 = c42;
                                            c27 = c36;
                                            i4 = 23;
                                            z = false;
                                            cArr2 = cArr;
                                            c31 = c114;
                                            c22 = '0';
                                        } else {
                                            c43 = c41;
                                        }
                                    } else {
                                        c43 = c41;
                                        c44 = c13;
                                    }
                                    if (i2 == 23 || c108 != ' ') {
                                        c35 = c110;
                                    } else {
                                        c35 = c110;
                                        if (c111 == ',') {
                                            c45 = c39;
                                            c46 = c121;
                                            c47 = c117;
                                            if (c45 == ' ' && c47 == ' ' && c44 == ':' && c122 == ':' && c38 == ' ' && ((c11 == 'A' || c11 == 'P') && c12 == 'M')) {
                                                int iMonth3 = month(c43, c40, c107);
                                                if (iMonth3 > 0) {
                                                    c95 = (char) ((iMonth3 % 10) + 48);
                                                    c94 = (char) ((iMonth3 / 10) + 48);
                                                } else {
                                                    c94 = '0';
                                                    c95 = '0';
                                                }
                                                i6 = i;
                                                z2 = c11 == 'P';
                                                c29 = c95;
                                                c34 = c118;
                                                c24 = c123;
                                                c33 = c113;
                                                c32 = c114;
                                                c26 = c120;
                                                c25 = c46;
                                                c30 = c116;
                                                c118 = '0';
                                                c21 = '0';
                                                c20 = '0';
                                                c19 = '0';
                                                c18 = '0';
                                                c17 = '0';
                                                c16 = '0';
                                                c15 = '0';
                                                c14 = '0';
                                                c23 = c42;
                                                c27 = c35;
                                                c28 = c36;
                                                i4 = 23;
                                                z = false;
                                                c35 = c94;
                                                c31 = c115;
                                                c22 = '0';
                                            }
                                        }
                                        if (i2 == 24 && c108 == ' ') {
                                            c48 = c38;
                                            if (c111 == ',' && c45 == ' ' && c47 == ' ') {
                                                c49 = c120;
                                                c50 = c47;
                                                c51 = c123;
                                                if (c49 == ':' && c51 == ':' && c11 == ' ') {
                                                    if (c12 == 'A' || c12 == 'P') {
                                                        c52 = c44;
                                                        c53 = c3;
                                                        if (c53 == 'M') {
                                                            int iMonth4 = month(c43, c40, c107);
                                                            if (iMonth4 > 0) {
                                                                c92 = (char) ((iMonth4 / 10) + 48);
                                                                c93 = (char) ((iMonth4 % 10) + 48);
                                                            } else {
                                                                c92 = '0';
                                                                c93 = '0';
                                                            }
                                                            boolean z4 = c12 == 'P';
                                                            i6 = i;
                                                            z2 = z4;
                                                            c25 = c122;
                                                            c29 = c93;
                                                            c34 = c52;
                                                            c33 = c113;
                                                            c32 = c114;
                                                            c26 = c46;
                                                            c30 = c116;
                                                            c21 = '0';
                                                            c19 = '0';
                                                            c18 = '0';
                                                            c17 = '0';
                                                            c16 = '0';
                                                            c15 = '0';
                                                            c14 = '0';
                                                            c24 = c42;
                                                            c27 = c35;
                                                            c28 = c36;
                                                            c23 = c48;
                                                            i4 = 24;
                                                            z = false;
                                                            cArr2 = cArr;
                                                            c35 = c92;
                                                            c31 = c115;
                                                            c22 = '0';
                                                            c20 = '0';
                                                        }
                                                    } else {
                                                        c52 = c44;
                                                        c53 = c3;
                                                        c55 = c36;
                                                        c54 = c107;
                                                        if (c55 == '-' && c45 == '-' && ((c115 == ' ' || c115 == 'T') && c118 == ':')) {
                                                            c56 = c43;
                                                            c57 = c46;
                                                            c59 = c40;
                                                            if (c57 == ':') {
                                                                c58 = c42;
                                                                if (c58 == '.') {
                                                                    if (i2 == 23 || c53 == '[') {
                                                                        c91 = '|';
                                                                        c21 = c11;
                                                                        c23 = c51;
                                                                        z = c53 == c91;
                                                                        c30 = c108;
                                                                        c25 = c49;
                                                                        c26 = c52;
                                                                        c28 = c113;
                                                                        c27 = c114;
                                                                        c34 = c50;
                                                                        c32 = c59;
                                                                        c118 = c116;
                                                                        c19 = '0';
                                                                        c18 = '0';
                                                                        c17 = '0';
                                                                        c16 = '0';
                                                                        c15 = '0';
                                                                        c14 = '0';
                                                                        c31 = c54;
                                                                        c33 = c56;
                                                                        c22 = c48;
                                                                        i4 = 23;
                                                                        z2 = false;
                                                                        c20 = c12;
                                                                        c24 = c122;
                                                                        c29 = c111;
                                                                        cArr2 = cArr;
                                                                        i6 = i;
                                                                    } else if (c53 != '|') {
                                                                        if (c53 != '+') {
                                                                            if (c53 != '-') {
                                                                            }
                                                                        }
                                                                        c91 = '|';
                                                                        c21 = c11;
                                                                        c23 = c51;
                                                                        z = c53 == c91;
                                                                        c30 = c108;
                                                                        c25 = c49;
                                                                        c26 = c52;
                                                                        c28 = c113;
                                                                        c27 = c114;
                                                                        c34 = c50;
                                                                        c32 = c59;
                                                                        c118 = c116;
                                                                        c19 = '0';
                                                                        c18 = '0';
                                                                        c17 = '0';
                                                                        c16 = '0';
                                                                        c15 = '0';
                                                                        c14 = '0';
                                                                        c31 = c54;
                                                                        c33 = c56;
                                                                        c22 = c48;
                                                                        i4 = 23;
                                                                        z2 = false;
                                                                        c20 = c12;
                                                                        c24 = c122;
                                                                        c29 = c111;
                                                                        cArr2 = cArr;
                                                                        i6 = i;
                                                                    } else {
                                                                        c91 = '|';
                                                                        c21 = c11;
                                                                        c23 = c51;
                                                                        z = c53 == c91;
                                                                        c30 = c108;
                                                                        c25 = c49;
                                                                        c26 = c52;
                                                                        c28 = c113;
                                                                        c27 = c114;
                                                                        c34 = c50;
                                                                        c32 = c59;
                                                                        c118 = c116;
                                                                        c19 = '0';
                                                                        c18 = '0';
                                                                        c17 = '0';
                                                                        c16 = '0';
                                                                        c15 = '0';
                                                                        c14 = '0';
                                                                        c31 = c54;
                                                                        c33 = c56;
                                                                        c22 = c48;
                                                                        i4 = 23;
                                                                        z2 = false;
                                                                        c20 = c12;
                                                                        c24 = c122;
                                                                        c29 = c111;
                                                                        cArr2 = cArr;
                                                                        i6 = i;
                                                                    }
                                                                }
                                                            } else {
                                                                c58 = c42;
                                                            }
                                                        } else {
                                                            c56 = c43;
                                                            c57 = c46;
                                                            c58 = c42;
                                                            c59 = c40;
                                                        }
                                                        if (c55 != '-' && c45 == '-' && ((c115 == ' ' || c115 == 'T') && c118 == ':' && c57 == ':' && c58 == '.')) {
                                                            c60 = c122;
                                                            if (i2 != 24) {
                                                                c61 = c4;
                                                                if (c61 != '[') {
                                                                    c90 = '|';
                                                                    if (c61 != '|') {
                                                                        if (c61 != '+') {
                                                                            if (c61 != '-') {
                                                                            }
                                                                        }
                                                                    }
                                                                    z2 = false;
                                                                    c21 = c11;
                                                                    c23 = c51;
                                                                    z = c61 != c90;
                                                                    c19 = c53;
                                                                    c30 = c108;
                                                                    c25 = c49;
                                                                    c26 = c52;
                                                                    c28 = c113;
                                                                    c27 = c114;
                                                                    c34 = c50;
                                                                    c32 = c59;
                                                                    c118 = c116;
                                                                    c18 = '0';
                                                                    c17 = '0';
                                                                    c16 = '0';
                                                                    c15 = '0';
                                                                    c14 = '0';
                                                                    c33 = c56;
                                                                    c22 = c48;
                                                                    i4 = 24;
                                                                    cArr2 = cArr;
                                                                    c20 = c12;
                                                                    c24 = c60;
                                                                    c31 = c54;
                                                                    i6 = i;
                                                                    c29 = c111;
                                                                }
                                                            } else {
                                                                c61 = c4;
                                                            }
                                                            c90 = '|';
                                                            z2 = false;
                                                            c21 = c11;
                                                            c23 = c51;
                                                            z = c61 != c90;
                                                            c19 = c53;
                                                            c30 = c108;
                                                            c25 = c49;
                                                            c26 = c52;
                                                            c28 = c113;
                                                            c27 = c114;
                                                            c34 = c50;
                                                            c32 = c59;
                                                            c118 = c116;
                                                            c18 = '0';
                                                            c17 = '0';
                                                            c16 = '0';
                                                            c15 = '0';
                                                            c14 = '0';
                                                            c33 = c56;
                                                            c22 = c48;
                                                            i4 = 24;
                                                            cArr2 = cArr;
                                                            c20 = c12;
                                                            c24 = c60;
                                                            c31 = c54;
                                                            i6 = i;
                                                            c29 = c111;
                                                        } else {
                                                            c60 = c122;
                                                            c61 = c4;
                                                        }
                                                        if (c55 != '-' && c45 == '-' && ((c115 == ' ' || c115 == 'T') && c118 == ':' && c57 == ':' && c58 == '.')) {
                                                            if (i2 != 25) {
                                                                c62 = c5;
                                                                c63 = c12;
                                                                if (c62 != '[') {
                                                                    c89 = '|';
                                                                    if (c62 != '|') {
                                                                        if (c62 != '+') {
                                                                            if (c62 != '-') {
                                                                            }
                                                                        }
                                                                    }
                                                                    boolean z5 = c62 != c89;
                                                                    z2 = false;
                                                                    cArr2 = cArr;
                                                                    c21 = c11;
                                                                    z = z5;
                                                                    c23 = c51;
                                                                    c19 = c53;
                                                                    c30 = c108;
                                                                    c18 = c61;
                                                                    c25 = c49;
                                                                    c26 = c52;
                                                                    c28 = c113;
                                                                    c34 = c50;
                                                                    c32 = c59;
                                                                    c118 = c116;
                                                                    c17 = '0';
                                                                    c16 = '0';
                                                                    c15 = '0';
                                                                    c14 = '0';
                                                                    c33 = c56;
                                                                    c22 = c48;
                                                                    i4 = 25;
                                                                    i6 = i;
                                                                    c24 = c60;
                                                                    c31 = c54;
                                                                    c20 = c63;
                                                                    c29 = c111;
                                                                    c27 = c114;
                                                                }
                                                            } else {
                                                                c62 = c5;
                                                                c63 = c12;
                                                            }
                                                            c89 = '|';
                                                            if (c62 != c89) {
                                                            }
                                                            z2 = false;
                                                            cArr2 = cArr;
                                                            c21 = c11;
                                                            z = z5;
                                                            c23 = c51;
                                                            c19 = c53;
                                                            c30 = c108;
                                                            c18 = c61;
                                                            c25 = c49;
                                                            c26 = c52;
                                                            c28 = c113;
                                                            c34 = c50;
                                                            c32 = c59;
                                                            c118 = c116;
                                                            c17 = '0';
                                                            c16 = '0';
                                                            c15 = '0';
                                                            c14 = '0';
                                                            c33 = c56;
                                                            c22 = c48;
                                                            i4 = 25;
                                                            i6 = i;
                                                            c24 = c60;
                                                            c31 = c54;
                                                            c20 = c63;
                                                            c29 = c111;
                                                            c27 = c114;
                                                        } else {
                                                            c62 = c5;
                                                            c63 = c12;
                                                        }
                                                        if (c55 != '-' && c45 == '-' && ((c115 == ' ' || c115 == 'T') && c118 == ':' && c57 == ':' && c58 == '.')) {
                                                            if (i2 != 26) {
                                                                c64 = c6;
                                                                c65 = c62;
                                                                if (c64 != '[') {
                                                                    c88 = '|';
                                                                    if (c64 != '|') {
                                                                        if (c64 != '+') {
                                                                            if (c64 != '-') {
                                                                            }
                                                                        }
                                                                    }
                                                                    z2 = false;
                                                                    c21 = c11;
                                                                    z = c64 != c88;
                                                                    c23 = c51;
                                                                    i4 = 26;
                                                                    c19 = c53;
                                                                    c30 = c108;
                                                                    c18 = c61;
                                                                    c25 = c49;
                                                                    c26 = c52;
                                                                    c28 = c113;
                                                                    c34 = c50;
                                                                    c32 = c59;
                                                                    c118 = c116;
                                                                    c16 = '0';
                                                                    c15 = '0';
                                                                    c14 = '0';
                                                                    c17 = c65;
                                                                    c33 = c56;
                                                                    c22 = c48;
                                                                    cArr2 = cArr;
                                                                    i6 = i;
                                                                    c24 = c60;
                                                                    c31 = c54;
                                                                    c20 = c63;
                                                                    c29 = c111;
                                                                    c27 = c114;
                                                                }
                                                            } else {
                                                                c64 = c6;
                                                                c65 = c62;
                                                            }
                                                            c88 = '|';
                                                            z2 = false;
                                                            c21 = c11;
                                                            z = c64 != c88;
                                                            c23 = c51;
                                                            i4 = 26;
                                                            c19 = c53;
                                                            c30 = c108;
                                                            c18 = c61;
                                                            c25 = c49;
                                                            c26 = c52;
                                                            c28 = c113;
                                                            c34 = c50;
                                                            c32 = c59;
                                                            c118 = c116;
                                                            c16 = '0';
                                                            c15 = '0';
                                                            c14 = '0';
                                                            c17 = c65;
                                                            c33 = c56;
                                                            c22 = c48;
                                                            cArr2 = cArr;
                                                            i6 = i;
                                                            c24 = c60;
                                                            c31 = c54;
                                                            c20 = c63;
                                                            c29 = c111;
                                                            c27 = c114;
                                                        } else {
                                                            c64 = c6;
                                                            c65 = c62;
                                                        }
                                                        if (c55 != '-' && c45 == '-' && ((c115 == ' ' || c115 == 'T') && c118 == ':' && c57 == ':' && c58 == '.')) {
                                                            if (i2 != 27) {
                                                                c66 = c7;
                                                                c67 = c64;
                                                                if (c66 == '[' || c66 == '|' || c66 == '+' || c66 == '-' || c66 == 'Z') {
                                                                }
                                                                c24 = c60;
                                                                c31 = c54;
                                                                c20 = c63;
                                                                c29 = c111;
                                                                c27 = c114;
                                                            } else {
                                                                c66 = c7;
                                                                c67 = c64;
                                                            }
                                                            if (c53 == ' ') {
                                                                z2 = false;
                                                                cArr2 = cArr;
                                                                i6 = i;
                                                                c21 = c11;
                                                                c23 = c51;
                                                                c30 = c108;
                                                                c25 = c49;
                                                                c26 = c52;
                                                                c28 = c113;
                                                                c34 = c50;
                                                                c32 = c59;
                                                                c118 = c116;
                                                                c19 = '0';
                                                                c18 = '0';
                                                                c17 = '0';
                                                                c16 = '0';
                                                                c15 = '0';
                                                                c14 = '0';
                                                                c33 = c56;
                                                                c22 = c48;
                                                                i4 = 23;
                                                                z = false;
                                                                c24 = c60;
                                                                c31 = c54;
                                                                c20 = c63;
                                                                c29 = c111;
                                                                c27 = c114;
                                                            } else {
                                                                z2 = false;
                                                                c21 = c11;
                                                                z = c66 == '|';
                                                                c23 = c51;
                                                                i4 = 27;
                                                                c19 = c53;
                                                                c30 = c108;
                                                                c18 = c61;
                                                                c25 = c49;
                                                                c26 = c52;
                                                                c28 = c113;
                                                                c34 = c50;
                                                                c32 = c59;
                                                                c118 = c116;
                                                                c15 = '0';
                                                                c14 = '0';
                                                                c17 = c65;
                                                                c16 = c67;
                                                                c33 = c56;
                                                                c22 = c48;
                                                                cArr2 = cArr;
                                                                i6 = i;
                                                                c24 = c60;
                                                                c31 = c54;
                                                                c20 = c63;
                                                                c29 = c111;
                                                                c27 = c114;
                                                            }
                                                        } else {
                                                            c66 = c7;
                                                            c67 = c64;
                                                        }
                                                        if (c55 != '-' && c45 == '-' && ((c115 == ' ' || c115 == 'T') && c118 == ':' && c57 == ':' && c58 == '.')) {
                                                            if (i2 != 28) {
                                                                c68 = c8;
                                                                c69 = c66;
                                                                if (c68 != '[') {
                                                                    c87 = '|';
                                                                    if (c68 != '|') {
                                                                        if (c68 != '+') {
                                                                            if (c68 != '-') {
                                                                            }
                                                                        }
                                                                    }
                                                                    boolean z6 = c68 != c87;
                                                                    z2 = false;
                                                                    cArr2 = cArr;
                                                                    c21 = c11;
                                                                    z = z6;
                                                                    c23 = c51;
                                                                    c19 = c53;
                                                                    c30 = c108;
                                                                    c18 = c61;
                                                                    c25 = c49;
                                                                    c28 = c113;
                                                                    c34 = c50;
                                                                    c32 = c59;
                                                                    c118 = c116;
                                                                    c14 = '0';
                                                                    c17 = c65;
                                                                    c16 = c67;
                                                                    c15 = c69;
                                                                    c33 = c56;
                                                                    c22 = c48;
                                                                    i4 = 28;
                                                                    i6 = i;
                                                                    c26 = c52;
                                                                    c24 = c60;
                                                                    c31 = c54;
                                                                    c20 = c63;
                                                                    c29 = c111;
                                                                    c27 = c114;
                                                                }
                                                            } else {
                                                                c68 = c8;
                                                                c69 = c66;
                                                            }
                                                            c87 = '|';
                                                            if (c68 != c87) {
                                                            }
                                                            z2 = false;
                                                            cArr2 = cArr;
                                                            c21 = c11;
                                                            z = z6;
                                                            c23 = c51;
                                                            c19 = c53;
                                                            c30 = c108;
                                                            c18 = c61;
                                                            c25 = c49;
                                                            c28 = c113;
                                                            c34 = c50;
                                                            c32 = c59;
                                                            c118 = c116;
                                                            c14 = '0';
                                                            c17 = c65;
                                                            c16 = c67;
                                                            c15 = c69;
                                                            c33 = c56;
                                                            c22 = c48;
                                                            i4 = 28;
                                                            i6 = i;
                                                            c26 = c52;
                                                            c24 = c60;
                                                            c31 = c54;
                                                            c20 = c63;
                                                            c29 = c111;
                                                            c27 = c114;
                                                        } else {
                                                            c68 = c8;
                                                            c69 = c66;
                                                        }
                                                        if (i2 == 28 || c108 != ' ' || c45 != ' ' || c115 != ' ') {
                                                            cArr2 = cArr;
                                                            c70 = c68;
                                                            c71 = c53;
                                                            i6 = i;
                                                            if (i2 != 28 && c108 == ',' && c55 == ' ' && c111 == ' ' && c115 == ' ' && c49 == ' ' && c51 == ':' && c11 == ':' && c61 == ' ') {
                                                                int iMonth5 = month(c45, c113, c114);
                                                                if (iMonth5 > 0) {
                                                                    c83 = (char) ((iMonth5 / 10) + 48);
                                                                    c84 = (char) ((iMonth5 % 10) + 48);
                                                                } else {
                                                                    c83 = '0';
                                                                    c84 = '0';
                                                                }
                                                                c29 = c84;
                                                                c26 = c58;
                                                                c30 = c52;
                                                                c32 = c50;
                                                                c33 = c116;
                                                                c28 = '0';
                                                                c22 = '0';
                                                                c19 = '0';
                                                                c18 = '0';
                                                                c17 = '0';
                                                                c16 = '0';
                                                                c15 = '0';
                                                                c14 = '0';
                                                                z = true;
                                                                c34 = c60;
                                                                c24 = c63;
                                                                c23 = c71;
                                                                c25 = c48;
                                                                i4 = 24;
                                                                z2 = false;
                                                                c31 = c118;
                                                                c21 = '0';
                                                                c20 = '0';
                                                                c27 = c35;
                                                                c35 = c83;
                                                                c118 = c57;
                                                            } else {
                                                                char c147 = c51;
                                                                char c148 = c61;
                                                                if (i2 != 29 && c108 == ',' && c55 == ' ' && c45 == ' ') {
                                                                    c72 = c108;
                                                                    c73 = c116;
                                                                    if (c73 == ' ' && c57 == ' ' && c58 == ':') {
                                                                        c74 = c11;
                                                                        c75 = c63;
                                                                        c76 = c49;
                                                                        c77 = c65;
                                                                        if (c75 == ':' && c77 == ' ') {
                                                                            int iMonth6 = month(c113, c114, c115);
                                                                            if (iMonth6 > 0) {
                                                                                c81 = (char) ((iMonth6 / 10) + 48);
                                                                                c82 = (char) ((iMonth6 % 10) + 48);
                                                                            } else {
                                                                                c81 = '0';
                                                                                c82 = '0';
                                                                            }
                                                                            c29 = c82;
                                                                            c32 = c118;
                                                                            c34 = c147;
                                                                            c23 = c148;
                                                                            c33 = c50;
                                                                            c25 = c74;
                                                                            c22 = '0';
                                                                            c19 = '0';
                                                                            c18 = '0';
                                                                            c17 = '0';
                                                                            c16 = '0';
                                                                            c15 = '0';
                                                                            c14 = '0';
                                                                            z = true;
                                                                            c118 = c60;
                                                                            c28 = c35;
                                                                            c30 = c76;
                                                                            c24 = c71;
                                                                            c26 = c48;
                                                                            i4 = 25;
                                                                            z2 = false;
                                                                            c35 = c81;
                                                                            c27 = c111;
                                                                            c31 = c52;
                                                                            c21 = '0';
                                                                            c20 = '0';
                                                                        }
                                                                    }
                                                                    if (c55 == '-' && c45 == '-' && ((c115 == ' ' || c115 == 'T') && c118 == ':' && c57 == ':' && c58 == '.')) {
                                                                        if (i2 != 29) {
                                                                            c78 = c55;
                                                                            c79 = c10;
                                                                            if (c79 != '[') {
                                                                                c80 = '|';
                                                                                if (c79 != '|') {
                                                                                    if (c79 != '+') {
                                                                                        if (c79 != '-') {
                                                                                        }
                                                                                    }
                                                                                }
                                                                                z = c79 != c80;
                                                                                c28 = c113;
                                                                                c118 = c73;
                                                                                c17 = c77;
                                                                                c23 = c147;
                                                                                c18 = c148;
                                                                                c30 = c72;
                                                                                c34 = c50;
                                                                                c32 = c59;
                                                                                c14 = c70;
                                                                                c25 = c76;
                                                                                c16 = c67;
                                                                                c15 = c69;
                                                                                c33 = c56;
                                                                                c19 = c71;
                                                                                c22 = c48;
                                                                                z2 = false;
                                                                                c20 = c75;
                                                                                c27 = c114;
                                                                                i4 = 29;
                                                                                c26 = c52;
                                                                                c21 = c74;
                                                                                c24 = c60;
                                                                                c31 = c54;
                                                                                c29 = c111;
                                                                            }
                                                                        } else {
                                                                            c79 = c10;
                                                                        }
                                                                        c80 = '|';
                                                                        z = c79 != c80;
                                                                        c28 = c113;
                                                                        c118 = c73;
                                                                        c17 = c77;
                                                                        c23 = c147;
                                                                        c18 = c148;
                                                                        c30 = c72;
                                                                        c34 = c50;
                                                                        c32 = c59;
                                                                        c14 = c70;
                                                                        c25 = c76;
                                                                        c16 = c67;
                                                                        c15 = c69;
                                                                        c33 = c56;
                                                                        c19 = c71;
                                                                        c22 = c48;
                                                                        z2 = false;
                                                                        c20 = c75;
                                                                        c27 = c114;
                                                                        i4 = 29;
                                                                        c26 = c52;
                                                                        c21 = c74;
                                                                        c24 = c60;
                                                                        c31 = c54;
                                                                        c29 = c111;
                                                                    } else {
                                                                        c78 = c55;
                                                                    }
                                                                    if (i2 == 22) {
                                                                        char c149 = c60;
                                                                        if (c149 == '+' || c149 == '-') {
                                                                            i4 = 17;
                                                                            c34 = c114;
                                                                            c25 = c73;
                                                                            c20 = c57;
                                                                            c28 = c111;
                                                                            c23 = c118;
                                                                            c26 = c115;
                                                                            c30 = c72;
                                                                            c32 = c59;
                                                                            c19 = '0';
                                                                            c18 = '0';
                                                                            c17 = '0';
                                                                            c16 = '0';
                                                                            c15 = '0';
                                                                            c14 = '0';
                                                                            c31 = c54;
                                                                            c21 = c76;
                                                                            c33 = c56;
                                                                            z2 = false;
                                                                            z = false;
                                                                            c118 = c113;
                                                                            c27 = c45;
                                                                            c24 = c50;
                                                                            c29 = c35;
                                                                            c35 = c78;
                                                                            c22 = c52;
                                                                        } else {
                                                                            c60 = c149;
                                                                        }
                                                                    }
                                                                    char c150 = c50;
                                                                    if ((i2 != 32 && c111 == ',' && c45 == ' ' && c115 == '-' && c52 == '-' && c58 == ' ' && c75 == ':' && c77 == ':' && cArr2[i6 + 28] == ' ') || ((i2 == 33 && c45 == ',' && c113 == ' ' && c73 == '-' && c76 == '-' && c48 == ' ' && c71 == ':' && c67 == ':' && cArr2[i6 + 29] == ' ') || ((i2 == 34 && c113 == ',' && c114 == ' ' && c150 == '-' && c57 == '-' && c74 == ' ' && c148 == ':' && c69 == ':' && cArr2[i6 + 30] == ' ') || (i2 == 35 && c114 == ',' && c115 == ' ' && c118 == '-' && c60 == '-' && c75 == ' ' && c77 == ':' && c70 == ':' && cArr2[i6 + 31] == ' ')))) {
                                                                        return parseZonedDateTimeCookie(new String(cArr2, i6, i2));
                                                                    }
                                                                    if (i2 == 34) {
                                                                        String str5 = new String(cArr2, i6, i2);
                                                                        try {
                                                                            return ZonedDateTime.ofInstant(Instant.m1924of(new SimpleDateFormat("EEE MMM dd HH:mm:ss z yyyy").parse(str5)), ZoneId.DEFAULT_ZONE_ID);
                                                                        } catch (ParseException unused) {
                                                                            throw new JSONException("parse error, format EEE MMM dd HH:mm:ss z yyyy, input " + str5);
                                                                        }
                                                                    }
                                                                    if (i2 != 31 || c72 != ',') {
                                                                        return null;
                                                                    }
                                                                    DateTimeFormatter dateTimeFormatterOfPattern = DATE_TIME_FORMATTER_RFC_2822;
                                                                    if (dateTimeFormatterOfPattern == null) {
                                                                        dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("EEE, dd MMM yyyy HH:mm:ss Z");
                                                                        DATE_TIME_FORMATTER_RFC_2822 = dateTimeFormatterOfPattern;
                                                                    }
                                                                    return dateTimeFormatterOfPattern.parseZonedDateTime(new String(cArr2, i6, i2));
                                                                }
                                                                c72 = c108;
                                                                c73 = c116;
                                                                c74 = c11;
                                                                c75 = c63;
                                                                c76 = c49;
                                                                c77 = c65;
                                                                if (c55 == '-') {
                                                                    c78 = c55;
                                                                    if (i2 == 22) {
                                                                    }
                                                                    char c1502 = c50;
                                                                    if (i2 != 32) {
                                                                        if (i2 == 34) {
                                                                        }
                                                                    } else if (i2 == 34) {
                                                                    }
                                                                    return parseZonedDateTimeCookie(new String(cArr2, i6, i2));
                                                                }
                                                            }
                                                        } else if (c118 == ':' && c57 == ':') {
                                                            if (c58 == ' ' && c53 == ' ') {
                                                                int iMonth7 = month(c55, c35, c111);
                                                                if (iMonth7 > 0) {
                                                                    c86 = (char) ((iMonth7 % 10) + 48);
                                                                    c85 = (char) ((iMonth7 / 10) + 48);
                                                                } else {
                                                                    c85 = '0';
                                                                    c86 = '0';
                                                                }
                                                                i6 = i;
                                                                str3 = new String(cArr, i6 + 20, 3);
                                                                c23 = c51;
                                                                c35 = c85;
                                                                i4 = 19;
                                                                c29 = c86;
                                                                cArr2 = cArr;
                                                                c33 = c61;
                                                                c25 = c49;
                                                                c28 = c113;
                                                                c27 = c114;
                                                                c34 = c50;
                                                                c118 = c116;
                                                                c22 = '0';
                                                                c21 = '0';
                                                                c20 = '0';
                                                                c19 = '0';
                                                                c18 = '0';
                                                                c17 = '0';
                                                                c16 = '0';
                                                                c15 = '0';
                                                                c14 = '0';
                                                                c24 = c60;
                                                                c32 = c65;
                                                                c31 = c67;
                                                                c30 = c69;
                                                                z2 = false;
                                                                z = false;
                                                                c26 = c52;
                                                            }
                                                            cArr2 = cArr;
                                                            c70 = c68;
                                                            c71 = c53;
                                                            i6 = i;
                                                            if (i2 != 28) {
                                                            }
                                                        } else {
                                                            c70 = c68;
                                                            c71 = c53;
                                                            i6 = i;
                                                            cArr2 = cArr;
                                                            if (i2 != 28) {
                                                                char c1472 = c51;
                                                                char c1482 = c61;
                                                                if (i2 != 29) {
                                                                    c72 = c108;
                                                                    c73 = c116;
                                                                    c74 = c11;
                                                                    c75 = c63;
                                                                    c76 = c49;
                                                                    c77 = c65;
                                                                    if (c55 == '-') {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                c54 = c107;
                                                c55 = c36;
                                                if (c55 == '-') {
                                                    c56 = c43;
                                                    c57 = c46;
                                                    c58 = c42;
                                                    c59 = c40;
                                                    if (c55 != '-') {
                                                        c60 = c122;
                                                        c61 = c4;
                                                        if (c55 != '-') {
                                                            c62 = c5;
                                                            c63 = c12;
                                                            if (c55 != '-') {
                                                                c64 = c6;
                                                                c65 = c62;
                                                                if (c55 != '-') {
                                                                    c66 = c7;
                                                                    c67 = c64;
                                                                    if (c55 != '-') {
                                                                        c68 = c8;
                                                                        c69 = c66;
                                                                        if (i2 == 28) {
                                                                            cArr2 = cArr;
                                                                            c70 = c68;
                                                                            c71 = c53;
                                                                            i6 = i;
                                                                            if (i2 != 28) {
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            c52 = c44;
                                            c53 = c3;
                                            c54 = c107;
                                            c55 = c36;
                                            if (c55 == '-') {
                                            }
                                        } else {
                                            c48 = c38;
                                        }
                                        c49 = c120;
                                        c50 = c47;
                                        c51 = c123;
                                        c52 = c44;
                                        c53 = c3;
                                        c54 = c107;
                                        c55 = c36;
                                        if (c55 == '-') {
                                        }
                                    }
                                    c45 = c39;
                                    c46 = c121;
                                    c47 = c117;
                                    if (i2 == 24) {
                                        c48 = c38;
                                        c49 = c120;
                                        c50 = c47;
                                        c51 = c123;
                                        c52 = c44;
                                        c53 = c3;
                                        c54 = c107;
                                        c55 = c36;
                                        if (c55 == '-') {
                                        }
                                    }
                                }
                                if (z2) {
                                }
                                localDateTime = localDateTime(c33, c32, c31, c30, c35, c29, c28, c27, c103, c104, c26, c25, c24, c23, c22, c21, c20, c19, c18, c17, c16, c15, c14);
                                if (localDateTime == null) {
                                }
                            } else if (c11 == 'M') {
                                int iMonth8 = month(c105, c106, c107);
                                if (iMonth8 > 0) {
                                    c99 = (char) ((iMonth8 / 10) + 48);
                                    c100 = (char) ((iMonth8 % 10) + 48);
                                } else {
                                    c99 = '0';
                                    c100 = '0';
                                }
                                z2 = c38 == 'P';
                                c24 = c122;
                                c29 = c100;
                                c30 = c115;
                                c23 = c123;
                                c32 = c113;
                                c31 = c114;
                                c34 = c117;
                                c25 = c120;
                                c33 = c112;
                                c118 = '0';
                                c28 = '0';
                                c21 = '0';
                                c20 = '0';
                                c19 = '0';
                                c18 = '0';
                                c17 = '0';
                                c16 = '0';
                                c15 = '0';
                                c14 = '0';
                                c26 = c13;
                                c27 = c36;
                                i4 = 22;
                                z = false;
                                cArr2 = cArr;
                                c35 = c99;
                                c22 = '0';
                                i6 = i;
                                if (z2) {
                                }
                                localDateTime = localDateTime(c33, c32, c31, c30, c35, c29, c28, c27, c103, c104, c26, c25, c24, c23, c22, c21, c20, c19, c18, c17, c16, c15, c14);
                                if (localDateTime == null) {
                                }
                            } else {
                                c37 = c105;
                            }
                        }
                        c39 = c112;
                        c40 = c106;
                        c41 = c37;
                        i5 = 22;
                        if (i2 == i5) {
                            c42 = c124;
                            if (i2 != 23) {
                            }
                        }
                        if (z2) {
                        }
                        localDateTime = localDateTime(c33, c32, c31, c30, c35, c29, c28, c27, c103, c104, c26, c25, c24, c23, c22, c21, c20, c19, c18, c17, c16, c15, c14);
                        if (localDateTime == null) {
                        }
                    } else {
                        c36 = c109;
                    }
                    c37 = c105;
                    c38 = c9;
                    c39 = c112;
                    c40 = c106;
                    c41 = c37;
                    i5 = 22;
                    if (i2 == i5) {
                    }
                    if (z2) {
                    }
                    localDateTime = localDateTime(c33, c32, c31, c30, c35, c29, c28, c27, c103, c104, c26, c25, c24, c23, c22, c21, c20, c19, c18, c17, c16, c15, c14);
                    if (localDateTime == null) {
                    }
                } else {
                    i4 = 17;
                    cArr2 = cArr;
                    i6 = i;
                    c118 = c116;
                    c31 = c107;
                    c30 = c108;
                    c29 = c111;
                    c28 = c113;
                    c27 = c114;
                    c34 = c117;
                    c25 = c120;
                    c33 = c105;
                    c32 = c106;
                    c24 = '0';
                    c23 = '0';
                    c22 = '0';
                    c21 = '0';
                    c20 = '0';
                    c19 = '0';
                    c18 = '0';
                    c17 = '0';
                    c16 = '0';
                    c15 = '0';
                    c14 = '0';
                    z = true;
                    c26 = c13;
                    z2 = false;
                    c35 = c110;
                    if (z2) {
                    }
                    localDateTime = localDateTime(c33, c32, c31, c30, c35, c29, c28, c27, c103, c104, c26, c25, c24, c23, c22, c21, c20, c19, c18, c17, c16, c15, c14);
                    if (localDateTime == null) {
                    }
                }
            }
        }
        cArr2 = cArr;
        if (z2) {
        }
        localDateTime = localDateTime(c33, c32, c31, c30, c35, c29, c28, c27, c103, c104, c26, c25, c24, c23, c22, c21, c20, c19, c18, c17, c16, c15, c14);
        if (localDateTime == null) {
        }
    }

    public static ZonedDateTime parseZonedDateTimeCookie(String str) {
        if (str.endsWith(" CST")) {
            DateTimeFormatter dateTimeFormatterOfPattern = DATE_TIME_FORMATTER_COOKIE_LOCAL;
            if (dateTimeFormatterOfPattern == null) {
                dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("EEEE, dd-MMM-yyyy HH:mm:ss");
                DATE_TIME_FORMATTER_COOKIE_LOCAL = dateTimeFormatterOfPattern;
            }
            return ZonedDateTime.m1934of(dateTimeFormatterOfPattern.parseLocalDateTime(str.substring(0, str.length() - 4)), ZoneId.SHANGHAI_ZONE_ID);
        }
        DateTimeFormatter dateTimeFormatterOfPattern2 = DATE_TIME_FORMATTER_COOKIE;
        if (dateTimeFormatterOfPattern2 == null) {
            dateTimeFormatterOfPattern2 = DateTimeFormatter.ofPattern("EEEE, dd-MMM-yyyy HH:mm:ss zzz");
            DATE_TIME_FORMATTER_COOKIE = dateTimeFormatterOfPattern2;
        }
        return dateTimeFormatterOfPattern2.parseZonedDateTime(str);
    }

    public static ZoneId getZoneId(String str, ZoneId zoneId) {
        int iIndexOf;
        char cCharAt;
        if (str == null) {
            return zoneId != null ? zoneId : ZoneId.DEFAULT_ZONE_ID;
        }
        switch (str) {
            case "000":
                return ZoneId.UTC;
            case "CST":
                return ZoneId.SHANGHAI_ZONE_ID;
            case "+08:00":
                return ZoneId.OFFSET_8_ZONE_ID;
            default:
                if (str.length() > 0 && (((cCharAt = str.charAt(0)) == '+' || cCharAt == '-') && str.charAt(str.length() - 1) != ']')) {
                    return ZoneId.m1931of(str);
                }
                int iIndexOf2 = str.indexOf(91);
                if (iIndexOf2 > 0 && (iIndexOf = str.indexOf(93, iIndexOf2)) > 0) {
                    return ZoneId.m1931of(str.substring(iIndexOf2 + 1, iIndexOf));
                }
                return ZoneId.m1931of(str);
        }
    }

    public static long parseMillisYMDHMS19(String str, ZoneId zoneId) {
        int i;
        int offsetTotalSeconds;
        if (str == null) {
            return 0L;
        }
        if (str.length() != 19) {
            throw new DateTimeException("illegal input " + str, str, 0);
        }
        char cCharAt = str.charAt(0);
        char cCharAt2 = str.charAt(1);
        char cCharAt3 = str.charAt(2);
        char cCharAt4 = str.charAt(3);
        char cCharAt5 = str.charAt(4);
        char cCharAt6 = str.charAt(5);
        char cCharAt7 = str.charAt(6);
        char cCharAt8 = str.charAt(7);
        char cCharAt9 = str.charAt(8);
        char cCharAt10 = str.charAt(9);
        char cCharAt11 = str.charAt(10);
        char cCharAt12 = str.charAt(11);
        char cCharAt13 = str.charAt(12);
        char cCharAt14 = str.charAt(13);
        char cCharAt15 = str.charAt(14);
        char cCharAt16 = str.charAt(15);
        char cCharAt17 = str.charAt(16);
        char cCharAt18 = str.charAt(17);
        char cCharAt19 = str.charAt(18);
        if (cCharAt5 != '-' || cCharAt8 != '-' || cCharAt11 != ' ' || cCharAt14 != ':' || cCharAt17 != ':') {
            throw new DateTimeException("illegal input", str, 0);
        }
        if (cCharAt < '0' || cCharAt > '9' || cCharAt2 < '0' || cCharAt2 > '9' || cCharAt3 < '0' || cCharAt3 > '9' || cCharAt4 < '0' || cCharAt4 > '9') {
            throw new DateTimeException("illegal input", str, 0);
        }
        int i2 = ((cCharAt - '0') * 1000) + ((cCharAt2 - '0') * 100) + ((cCharAt3 - '0') * 10) + (cCharAt4 - '0');
        if (cCharAt6 < '0' || cCharAt6 > '9' || cCharAt7 < '0' || cCharAt7 > '9') {
            throw new DateTimeException("illegal input", str, 0);
        }
        int i3 = ((cCharAt6 - '0') * 10) + (cCharAt7 - '0');
        if ((i3 == 0 && i2 != 0) || i3 > 12) {
            throw new DateTimeException("illegal input", str, 0);
        }
        if (cCharAt9 < '0' || cCharAt9 > '9' || cCharAt10 < '0' || cCharAt10 > '9') {
            throw new DateTimeException("illegal input", str, 0);
        }
        int i4 = ((cCharAt9 - '0') * 10) + (cCharAt10 - '0');
        if (i3 != 2) {
            i = (i3 == 4 || i3 == 6 || i3 == 9 || i3 == 11) ? 30 : 31;
        } else {
            i = ((i2 & 3) != 0 || (i2 % 100 == 0 && i2 % 400 != 0)) ? 28 : 29;
        }
        if ((i4 == 0 && i2 != 0) || i4 > i) {
            throw new DateTimeException("illegal input", str, 0);
        }
        if (cCharAt12 < '0' || cCharAt12 > '9' || cCharAt13 < '0' || cCharAt13 > '9') {
            throw new DateTimeException("illegal input", str, 0);
        }
        int i5 = ((cCharAt12 - '0') * 10) + (cCharAt13 - '0');
        if (cCharAt15 < '0' || cCharAt15 > '9' || cCharAt16 < '0' || cCharAt16 > '9') {
            throw new DateTimeException("illegal input", str, 0);
        }
        int i6 = ((cCharAt15 - '0') * 10) + (cCharAt16 - '0');
        if (cCharAt18 < '0' || cCharAt18 > '9' || cCharAt19 < '0' || cCharAt19 > '9') {
            throw new DateTimeException("illegal input", str, 0);
        }
        int i7 = ((cCharAt18 - '0') * 10) + (cCharAt19 - '0');
        if (i2 == 0 && i3 == 0 && i4 == 0) {
            i2 = 1970;
            i3 = 1;
            i4 = 1;
        }
        long j = (i2 * 365) + (((i2 + 3) / 4) - ((i2 + 99) / 100)) + ((i2 + SecExceptionCode.SEC_ERROR_STA_UNKNOWN_ERROR) / 400) + (((i3 * MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DECODE_TIME) - 362) / 12) + (i4 - 1);
        if (i3 > 2) {
            j = ((i2 & 3) != 0 || (i2 % 100 == 0 && i2 % 400 != 0)) ? j - 2 : j - 1;
        }
        long j2 = ((j - 719528) * 86400) + ((long) (i5 * 3600)) + ((long) (i6 * 60)) + ((long) i7);
        ZoneId zoneId2 = zoneId == null ? ZoneId.DEFAULT_ZONE_ID : zoneId;
        if (!ZoneId.SHANGHAI_ZONE_ID.equals(zoneId2) || j2 < 684900000) {
            offsetTotalSeconds = (zoneId2 == ZoneId.UTC || AtomString.ATOM_EXT_UTC.equals(zoneId2.f4409id)) ? 0 : zoneId2.getOffsetTotalSeconds(LocalDateTime.m1928of(LocalDate.m1925of(i2, i3, i4), LocalTime.m1930of(i5, i6, i7, 0)));
        } else {
            offsetTotalSeconds = 28800;
        }
        return (j2 - ((long) offsetTotalSeconds)) * 1000;
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long parseMillis19(String str, ZoneId zoneId, DateTimeFormatPattern dateTimeFormatPattern) {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        String str2;
        int i;
        int i2;
        int offsetTotalSeconds;
        if (str == null || "null".equals(str)) {
            return 0L;
        }
        if (dateTimeFormatPattern.length != 19) {
            throw new UnsupportedOperationException();
        }
        if (str.length() != 19) {
            throw new DateTimeException("illegal input " + str, str, 0);
        }
        char cCharAt = str.charAt(0);
        char cCharAt2 = str.charAt(1);
        char cCharAt3 = str.charAt(2);
        char cCharAt4 = str.charAt(3);
        char cCharAt5 = str.charAt(4);
        char cCharAt6 = str.charAt(5);
        char cCharAt7 = str.charAt(6);
        char cCharAt8 = str.charAt(7);
        char cCharAt9 = str.charAt(8);
        char cCharAt10 = str.charAt(9);
        char cCharAt11 = str.charAt(10);
        char cCharAt12 = str.charAt(11);
        char cCharAt13 = str.charAt(12);
        char cCharAt14 = str.charAt(13);
        char cCharAt15 = str.charAt(14);
        char cCharAt16 = str.charAt(15);
        char cCharAt17 = str.charAt(16);
        char cCharAt18 = str.charAt(17);
        char cCharAt19 = str.charAt(18);
        int i3 = C34061.f4410x8a2a5bbc[dateTimeFormatPattern.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        throw new DateTimeException("illegal input", str, 0);
                    }
                    if (cCharAt3 != '.' || cCharAt6 != '.' || cCharAt11 != ' ' || cCharAt14 != ':' || cCharAt17 != ':') {
                        throw new DateTimeException("illegal input", str, 0);
                    }
                    c4 = cCharAt10;
                    c5 = cCharAt;
                    c2 = cCharAt2;
                    cCharAt6 = cCharAt4;
                    c3 = cCharAt7;
                    c = cCharAt9;
                    if (c3 >= '0') {
                        str2 = str;
                        i = 0;
                    } else {
                        if (c3 <= '9' && cCharAt8 >= '0' && cCharAt8 <= '9' && c >= '0' && c <= '9' && c4 >= '0' && c4 <= '9') {
                            int i4 = ((c3 - '0') * 1000) + ((cCharAt8 - '0') * 100) + ((c - '0') * 10) + (c4 - '0');
                            if (cCharAt6 < '0' || cCharAt6 > '9' || cCharAt5 < '0' || cCharAt5 > '9') {
                                throw new DateTimeException("illegal input", str, 0);
                            }
                            int i5 = ((cCharAt6 - '0') * 10) + (cCharAt5 - '0');
                            if ((i5 == 0 && i4 != 0) || i5 > 12) {
                                throw new DateTimeException("illegal input", str, 0);
                            }
                            if (c5 < '0' || c5 > '9' || c2 < '0' || c2 > '9') {
                                throw new DateTimeException("illegal input", str, 0);
                            }
                            int i6 = ((c5 - '0') * 10) + (c2 - '0');
                            if (i5 != 2) {
                                i2 = (i5 == 4 || i5 == 6 || i5 == 9 || i5 == 11) ? 30 : 31;
                            } else {
                                i2 = ((i4 & 3) != 0 || (i4 % 100 == 0 && i4 % 400 != 0)) ? 28 : 29;
                            }
                            if ((i6 == 0 && i4 != 0) || i6 > i2) {
                                throw new DateTimeException("illegal input", str, 0);
                            }
                            if (cCharAt12 < '0' || cCharAt12 > '9' || cCharAt13 < '0' || cCharAt13 > '9') {
                                throw new DateTimeException("illegal input", str, 0);
                            }
                            int i7 = ((cCharAt12 - '0') * 10) + (cCharAt13 - '0');
                            if (cCharAt15 < '0' || cCharAt15 > '9' || cCharAt16 < '0' || cCharAt16 > '9') {
                                throw new DateTimeException("illegal input", str, 0);
                            }
                            int i8 = ((cCharAt15 - '0') * 10) + (cCharAt16 - '0');
                            if (cCharAt18 < '0' || cCharAt18 > '9' || cCharAt19 < '0' || cCharAt19 > '9') {
                                throw new DateTimeException("illegal input", str, 0);
                            }
                            int i9 = ((cCharAt18 - '0') * 10) + (cCharAt19 - '0');
                            if (i4 == 0 && i5 == 0 && i6 == 0) {
                                i4 = 1970;
                                i6 = 1;
                                i5 = 1;
                            }
                            long j = (i4 * 365) + (((i4 + 3) / 4) - ((i4 + 99) / 100)) + ((i4 + SecExceptionCode.SEC_ERROR_STA_UNKNOWN_ERROR) / 400) + (((i5 * MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DECODE_TIME) - 362) / 12) + (i6 - 1);
                            if (i5 > 2) {
                                j = ((i4 & 3) != 0 || (i4 % 100 == 0 && i4 % 400 != 0)) ? j - 2 : j - 1;
                            }
                            long j2 = ((j - 719528) * 86400) + ((long) (i7 * 3600)) + ((long) (i8 * 60)) + ((long) i9);
                            ZoneId zoneId2 = zoneId == null ? ZoneId.DEFAULT_ZONE_ID : zoneId;
                            if (!ZoneId.SHANGHAI_ZONE_ID.equals(zoneId2) || j2 < 684900000) {
                                offsetTotalSeconds = (zoneId2 == ZoneId.UTC || AtomString.ATOM_EXT_UTC.equals(zoneId2.f4409id)) ? 0 : zoneId2.getOffsetTotalSeconds(LocalDateTime.m1928of(LocalDate.m1925of(i4, i5, i6), LocalTime.m1930of(i7, i8, i9, 0)));
                            } else {
                                offsetTotalSeconds = 28800;
                            }
                            return (j2 - ((long) offsetTotalSeconds)) * 1000;
                        }
                        i = 0;
                        str2 = str;
                    }
                    throw new DateTimeException("illegal input", str2, i);
                }
                if (cCharAt5 != '/' || cCharAt8 != '/' || cCharAt11 != ' ' || cCharAt14 != ':' || cCharAt17 != ':') {
                    throw new DateTimeException("illegal input", str, 0);
                }
            } else if (cCharAt5 != '-' || cCharAt8 != '-' || cCharAt11 != 'T' || cCharAt14 != ':' || cCharAt17 != ':') {
                throw new DateTimeException("illegal input", str, 0);
            }
        } else if (cCharAt5 != '-' || cCharAt8 != '-' || cCharAt11 != ' ' || cCharAt14 != ':' || cCharAt17 != ':') {
            throw new DateTimeException("illegal input", str, 0);
        }
        c = cCharAt3;
        c2 = cCharAt10;
        c3 = cCharAt;
        cCharAt8 = cCharAt2;
        c4 = cCharAt4;
        cCharAt5 = cCharAt7;
        c5 = cCharAt9;
        if (c3 >= '0') {
        }
        throw new DateTimeException("illegal input", str2, i);
    }

    /* JADX INFO: renamed from: com.alibaba.fastjson2.util.DateUtils$1 */
    public static /* synthetic */ class C34061 {

        /* JADX INFO: renamed from: $SwitchMap$com$alibaba$fastjson2$util$DateUtils$DateTimeFormatPattern */
        public static final /* synthetic */ int[] f4410x8a2a5bbc;

        static {
            int[] iArr = new int[DateTimeFormatPattern.values().length];
            f4410x8a2a5bbc = iArr;
            try {
                iArr[DateTimeFormatPattern.DATE_TIME_FORMAT_19_DASH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4410x8a2a5bbc[DateTimeFormatPattern.DATE_TIME_FORMAT_19_DASH_T.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4410x8a2a5bbc[DateTimeFormatPattern.DATE_TIME_FORMAT_19_SLASH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4410x8a2a5bbc[DateTimeFormatPattern.DATE_TIME_FORMAT_19_DOT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4410x8a2a5bbc[DateTimeFormatPattern.DATE_FORMAT_10_DASH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4410x8a2a5bbc[DateTimeFormatPattern.DATE_FORMAT_10_SLASH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static long parseMillis8(String str, ZoneId zoneId) {
        int i;
        int i2;
        int i3;
        int offsetTotalSeconds;
        if (str == null || "null".equals(str)) {
            return 0L;
        }
        if (str.length() != 8) {
            throw new DateTimeException("illegal input " + str, str, 0);
        }
        char cCharAt = str.charAt(0);
        char cCharAt2 = str.charAt(1);
        char cCharAt3 = str.charAt(2);
        char cCharAt4 = str.charAt(3);
        char cCharAt5 = str.charAt(4);
        char cCharAt6 = str.charAt(5);
        char cCharAt7 = str.charAt(6);
        char cCharAt8 = str.charAt(7);
        if (cCharAt < '0') {
            i = 0;
        } else {
            if (cCharAt <= '9' && cCharAt2 >= '0' && cCharAt2 <= '9' && cCharAt3 >= '0' && cCharAt3 <= '9' && cCharAt4 >= '0' && cCharAt4 <= '9') {
                int i4 = ((cCharAt - '0') * 1000) + ((cCharAt2 - '0') * 100) + ((cCharAt3 - '0') * 10) + (cCharAt4 - '0');
                if (cCharAt5 < '0' || cCharAt5 > '9' || cCharAt6 < '0' || cCharAt6 > '9') {
                    throw new DateTimeException("illegal input", str, 0);
                }
                int i5 = ((cCharAt5 - '0') * 10) + (cCharAt6 - '0');
                if ((i5 == 0 && i4 != 0) || i5 > 12) {
                    throw new DateTimeException("illegal input", str, 0);
                }
                if (cCharAt7 < '0' || cCharAt7 > '9' || cCharAt8 < '0' || cCharAt8 > '9') {
                    throw new DateTimeException("illegal input", str, 0);
                }
                int i6 = ((cCharAt7 - '0') * 10) + (cCharAt8 - '0');
                if (i5 != 2) {
                    i2 = (i5 == 4 || i5 == 6 || i5 == 9 || i5 == 11) ? 30 : 31;
                } else {
                    i2 = ((i4 & 3) != 0 || (i4 % 100 == 0 && i4 % 400 != 0)) ? 28 : 29;
                }
                if ((i6 == 0 && i4 != 0) || i6 > i2) {
                    throw new DateTimeException("illegal input", str, 0);
                }
                if (i4 == 0 && i5 == 0 && i6 == 0) {
                    i4 = 1970;
                    i3 = 1;
                    i6 = 1;
                } else {
                    i3 = i5;
                }
                long j = (i4 * 365) + (((i4 + 3) / 4) - ((i4 + 99) / 100)) + ((i4 + SecExceptionCode.SEC_ERROR_STA_UNKNOWN_ERROR) / 400) + (((i3 * MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DECODE_TIME) - 362) / 12) + (i6 - 1);
                if (i3 > 2) {
                    j = ((i4 & 3) != 0 || (i4 % 100 == 0 && i4 % 400 != 0)) ? j - 2 : j - 1;
                }
                long j2 = (j - 719528) * 86400;
                if (!zoneId.equals(ZoneId.SHANGHAI_ZONE_ID) || j2 < 684900000) {
                    offsetTotalSeconds = (zoneId == ZoneId.UTC || AtomString.ATOM_EXT_UTC.equals(zoneId.f4409id)) ? 0 : zoneId.getOffsetTotalSeconds(LocalDateTime.m1928of(LocalDate.m1925of(i4, i3, i6), LocalTime.MIN));
                } else {
                    offsetTotalSeconds = 28800;
                }
                return (j2 - ((long) offsetTotalSeconds)) * 1000;
            }
            i = 0;
        }
        throw new DateTimeException("illegal input", str, i);
    }

    public static long parseMillis10(String str, ZoneId zoneId, DateTimeFormatPattern dateTimeFormatPattern) {
        int i;
        int offsetTotalSeconds;
        if (str == null || "null".equals(str)) {
            return 0L;
        }
        if (dateTimeFormatPattern.length != 10) {
            throw new UnsupportedOperationException();
        }
        if (str.length() != 10) {
            throw new DateTimeException("illegal input " + str, str, 0);
        }
        char cCharAt = str.charAt(0);
        char cCharAt2 = str.charAt(1);
        char cCharAt3 = str.charAt(2);
        char cCharAt4 = str.charAt(3);
        char cCharAt5 = str.charAt(4);
        char cCharAt6 = str.charAt(5);
        char cCharAt7 = str.charAt(6);
        char cCharAt8 = str.charAt(7);
        char cCharAt9 = str.charAt(8);
        char cCharAt10 = str.charAt(9);
        int i2 = C34061.f4410x8a2a5bbc[dateTimeFormatPattern.ordinal()];
        if (i2 != 5) {
            if (i2 != 6) {
                throw new DateTimeException("illegal input", str, 0);
            }
            if (cCharAt5 != '/' || cCharAt8 != '/') {
                throw new DateTimeException("illegal input", str, 0);
            }
        } else if (cCharAt5 != '-' || cCharAt8 != '-') {
            throw new DateTimeException("illegal input", str, 0);
        }
        if (cCharAt < '0' || cCharAt > '9' || cCharAt2 < '0' || cCharAt2 > '9' || cCharAt3 < '0' || cCharAt3 > '9' || cCharAt4 < '0' || cCharAt4 > '9') {
            throw new DateTimeException("illegal input", str, 0);
        }
        int i3 = ((cCharAt - '0') * 1000) + ((cCharAt2 - '0') * 100) + ((cCharAt3 - '0') * 10) + (cCharAt4 - '0');
        if (cCharAt6 < '0' || cCharAt6 > '9' || cCharAt7 < '0' || cCharAt7 > '9') {
            throw new DateTimeException("illegal input", str, 0);
        }
        int i4 = ((cCharAt6 - '0') * 10) + (cCharAt7 - '0');
        if ((i4 == 0 && i3 != 0) || i4 > 12) {
            throw new DateTimeException("illegal input", str, 0);
        }
        if (cCharAt9 < '0' || cCharAt9 > '9' || cCharAt10 < '0' || cCharAt10 > '9') {
            throw new DateTimeException("illegal input", str, 0);
        }
        int i5 = ((cCharAt9 - '0') * 10) + (cCharAt10 - '0');
        if (i4 != 2) {
            i = (i4 == 4 || i4 == 6 || i4 == 9 || i4 == 11) ? 30 : 31;
        } else {
            i = ((i3 & 3) != 0 || (i3 % 100 == 0 && i3 % 400 != 0)) ? 28 : 29;
        }
        if ((i5 == 0 && i3 != 0) || i5 > i) {
            throw new DateTimeException("illegal input", str, 0);
        }
        if (i3 == 0 && i4 == 0 && i5 == 0) {
            i3 = 1970;
            i5 = 1;
            i4 = 1;
        }
        long j = (i3 * 365) + (((i3 + 3) / 4) - ((i3 + 99) / 100)) + ((i3 + SecExceptionCode.SEC_ERROR_STA_UNKNOWN_ERROR) / 400) + (((i4 * MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DECODE_TIME) - 362) / 12) + (i5 - 1);
        if (i4 > 2) {
            j = ((i3 & 3) != 0 || (i3 % 100 == 0 && i3 % 400 != 0)) ? j - 2 : j - 1;
        }
        long j2 = (j - 719528) * 86400;
        if (!zoneId.equals(ZoneId.SHANGHAI_ZONE_ID) || j2 < 684900000) {
            offsetTotalSeconds = (zoneId == ZoneId.UTC || AtomString.ATOM_EXT_UTC.equals(zoneId.f4409id)) ? 0 : zoneId.getOffsetTotalSeconds(LocalDateTime.m1928of(LocalDate.m1925of(i3, i4, i5), LocalTime.MIN));
        } else {
            offsetTotalSeconds = 28800;
        }
        return (j2 - ((long) offsetTotalSeconds)) * 1000;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00df, code lost:
    
        if (r1 == ':') goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0183 A[PHI: r15
  0x0183: PHI (r15v11 char) = (r15v10 char), (r15v10 char), (r15v10 char), (r15v18 char) binds: [B:58:0x0139, B:59:0x013b, B:60:0x013d, B:69:0x0181] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0185 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01cc A[PHI: r15
  0x01cc: PHI (r15v12 char) = (r15v11 char), (r15v11 char), (r15v11 char), (r15v15 char) binds: [B:70:0x0183, B:71:0x0185, B:72:0x0187, B:81:0x01ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ce A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long parseMillis19(String str, ZoneId zoneId) {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        char c6;
        char c7;
        char c8;
        char c9;
        char c10;
        int i;
        int i2;
        int i3;
        int offsetTotalSeconds;
        str.getClass();
        if (str.length() != 19) {
            throw new DateTimeException("illegal input " + str, str, 0);
        }
        char cCharAt = str.charAt(0);
        char cCharAt2 = str.charAt(1);
        char cCharAt3 = str.charAt(2);
        char cCharAt4 = str.charAt(3);
        char cCharAt5 = str.charAt(4);
        char cCharAt6 = str.charAt(5);
        char cCharAt7 = str.charAt(6);
        char cCharAt8 = str.charAt(7);
        char cCharAt9 = str.charAt(8);
        char cCharAt10 = str.charAt(9);
        char cCharAt11 = str.charAt(10);
        char cCharAt12 = str.charAt(11);
        char cCharAt13 = str.charAt(12);
        char cCharAt14 = str.charAt(13);
        char cCharAt15 = str.charAt(14);
        char cCharAt16 = str.charAt(15);
        char cCharAt17 = str.charAt(16);
        char cCharAt18 = str.charAt(17);
        char cCharAt19 = str.charAt(18);
        if (cCharAt5 == '-' && cCharAt8 == '-' && ((cCharAt11 == ' ' || cCharAt11 == 'T') && cCharAt14 == ':' && cCharAt17 == ':')) {
            cCharAt8 = cCharAt2;
            c8 = cCharAt12;
            c7 = cCharAt3;
            cCharAt11 = cCharAt4;
            cCharAt2 = cCharAt10;
            c5 = cCharAt13;
            c6 = cCharAt;
            c2 = '0';
            c4 = cCharAt18;
            c10 = cCharAt15;
            c3 = cCharAt16;
            c9 = cCharAt9;
        } else {
            char c11 = DXTemplateNamePathUtil.DIR;
            if (cCharAt5 == '/' && cCharAt8 == '/') {
                if ((cCharAt11 != ' ' && cCharAt11 != 'T') || cCharAt14 != ':' || cCharAt17 != ':') {
                    c11 = DXTemplateNamePathUtil.DIR;
                }
                cCharAt8 = cCharAt2;
                c8 = cCharAt12;
                c7 = cCharAt3;
                cCharAt11 = cCharAt4;
                cCharAt2 = cCharAt10;
                c5 = cCharAt13;
                c6 = cCharAt;
                c2 = '0';
                c4 = cCharAt18;
                c10 = cCharAt15;
                c3 = cCharAt16;
                c9 = cCharAt9;
            }
            if (cCharAt3 == c11 && cCharAt6 == c11 && cCharAt11 == ' ' && cCharAt14 == ':' && cCharAt17 == ':') {
                c4 = cCharAt18;
                c8 = cCharAt12;
                cCharAt6 = cCharAt4;
                c6 = cCharAt7;
                cCharAt11 = cCharAt10;
                c5 = cCharAt13;
                c9 = cCharAt;
                c2 = '0';
                c10 = cCharAt15;
                cCharAt7 = cCharAt5;
                c3 = cCharAt16;
                c7 = cCharAt9;
            } else if (cCharAt3 == '.' && cCharAt6 == '.') {
                c = ' ';
                if (cCharAt11 == ' ') {
                    if (cCharAt14 == ':') {
                    }
                    c = ' ';
                }
                if (cCharAt2 == c) {
                    if (cCharAt14 == ':') {
                    }
                    c = ' ';
                }
                if (cCharAt3 != c) {
                    if (cCharAt3 == c) {
                    }
                }
            } else {
                c = ' ';
                if (cCharAt2 == c && cCharAt6 == c && cCharAt11 == c) {
                    if (cCharAt14 == ':' || cCharAt17 != ':') {
                        c = ' ';
                    } else {
                        int iMonth = month(cCharAt3, cCharAt4, cCharAt5);
                        if (iMonth > 0) {
                            cCharAt5 = (char) ((iMonth % 10) + 48);
                            c4 = cCharAt18;
                            c8 = cCharAt12;
                            cCharAt6 = (char) ((iMonth / 10) + 48);
                            c6 = cCharAt7;
                            cCharAt11 = cCharAt10;
                            c5 = cCharAt13;
                            cCharAt2 = cCharAt;
                            c9 = '0';
                            c2 = '0';
                            c10 = cCharAt15;
                            cCharAt7 = cCharAt5;
                            c3 = cCharAt16;
                            c7 = cCharAt9;
                        } else {
                            throw new DateTimeException("illegal input " + str, str, 0);
                        }
                    }
                }
                if (cCharAt3 != c && cCharAt7 == c && cCharAt12 == c) {
                    if (cCharAt14 == ':' && cCharAt17 == ':') {
                        int iMonth2 = month(cCharAt4, cCharAt5, cCharAt6);
                        if (iMonth2 > 0) {
                            c4 = cCharAt18;
                            cCharAt6 = (char) ((iMonth2 / 10) + 48);
                            cCharAt7 = (char) ((iMonth2 % 10) + 48);
                            c6 = cCharAt8;
                            c7 = cCharAt10;
                            c5 = cCharAt13;
                            c9 = cCharAt;
                            cCharAt8 = cCharAt9;
                            c2 = '0';
                            c8 = '0';
                            c10 = cCharAt15;
                            c3 = cCharAt16;
                        } else {
                            throw new DateTimeException("illegal input " + str, str, 0);
                        }
                    } else {
                        c = ' ';
                        if (cCharAt3 == c) {
                            if (cCharAt3 != c) {
                            }
                            throw new DateTimeException("illegal input " + str, str, 0);
                        }
                    }
                } else if (cCharAt3 == c && cCharAt7 == c && cCharAt12 == c) {
                    if (cCharAt15 == ':' && cCharAt17 == ':') {
                        int iMonth3 = month(cCharAt4, cCharAt5, cCharAt6);
                        if (iMonth3 > 0) {
                            c4 = cCharAt18;
                            cCharAt6 = (char) ((iMonth3 / 10) + 48);
                            c5 = cCharAt14;
                            cCharAt7 = (char) ((iMonth3 % 10) + 48);
                            c6 = cCharAt8;
                            c7 = cCharAt10;
                            c8 = cCharAt13;
                            c9 = cCharAt;
                            c3 = cCharAt16;
                            cCharAt8 = cCharAt9;
                            c2 = '0';
                            c10 = '0';
                        } else {
                            throw new DateTimeException("illegal input " + str, str, 0);
                        }
                    } else {
                        c = ' ';
                        if (cCharAt3 != c) {
                        }
                        throw new DateTimeException("illegal input " + str, str, 0);
                    }
                } else if (cCharAt3 != c && cCharAt7 == c && cCharAt12 == c && cCharAt15 == ':' && cCharAt18 == ':') {
                    int iMonth4 = month(cCharAt4, cCharAt5, cCharAt6);
                    if (iMonth4 > 0) {
                        c2 = '0';
                        c3 = cCharAt17;
                        c4 = '0';
                        cCharAt6 = (char) ((iMonth4 / 10) + 48);
                        c5 = cCharAt14;
                        cCharAt7 = (char) ((iMonth4 % 10) + 48);
                        c6 = cCharAt8;
                        c7 = cCharAt10;
                        c8 = cCharAt13;
                        c9 = cCharAt;
                        c10 = cCharAt16;
                        cCharAt8 = cCharAt9;
                    } else {
                        throw new DateTimeException("illegal input " + str, str, 0);
                    }
                } else {
                    throw new DateTimeException("illegal input " + str, str, 0);
                }
            }
        }
        if (c6 < c2 || c6 > '9' || cCharAt8 < c2 || cCharAt8 > '9' || c7 < c2 || c7 > '9' || cCharAt11 < c2 || cCharAt11 > '9') {
            String str2 = str;
            throw new DateTimeException("illegal input " + str2, str2, 0);
        }
        int i4 = ((c6 - c2) * 1000) + ((cCharAt8 - c2) * 100) + ((c7 - c2) * 10) + (cCharAt11 - c2);
        if (cCharAt6 < c2 || cCharAt6 > '9' || cCharAt7 < c2 || cCharAt7 > '9') {
            throw new DateTimeException("illegal input " + str, str, 0);
        }
        int i5 = ((cCharAt6 - c2) * 10) + (cCharAt7 - c2);
        if ((i5 == 0 && i4 != 0) || i5 > 12) {
            throw new DateTimeException("illegal input " + str, str, 0);
        }
        if (c9 < c2 || c9 > '9' || cCharAt2 < c2 || cCharAt2 > '9') {
            throw new DateTimeException("illegal input " + str, str, 0);
        }
        int i6 = ((c9 - c2) * 10) + (cCharAt2 - c2);
        if (i5 != 2) {
            i = (i5 == 4 || i5 == 6 || i5 == 9 || i5 == 11) ? 30 : 31;
        } else {
            i = ((i4 & 3) != 0 || (i4 % 100 == 0 && i4 % 400 != 0)) ? 28 : 29;
        }
        if ((i6 == 0 && i4 != 0) || i6 > i) {
            throw new DateTimeException("illegal input " + str, str, 0);
        }
        if (c8 < '0' || c8 > '9' || c5 < '0' || c5 > '9') {
            throw new DateTimeException("illegal input " + str, str, 0);
        }
        int i7 = ((c8 - '0') * 10) + (c5 - '0');
        if (c10 < '0' || c10 > '9' || c3 < '0' || c3 > '9') {
            throw new DateTimeException("illegal input " + str, str, 0);
        }
        int i8 = ((c10 - '0') * 10) + (c3 - '0');
        if (c4 < '0' || c4 > '9' || cCharAt19 < '0' || cCharAt19 > '9') {
            throw new DateTimeException("illegal input " + str, str, 0);
        }
        int i9 = ((c4 - '0') * 10) + (cCharAt19 - '0');
        if (i4 == 0 && i5 == 0 && i6 == 0) {
            i4 = 1970;
            i2 = 1;
            i3 = 1;
        } else {
            i2 = i6;
            i3 = i5;
        }
        long j = (i4 * 365) + (((i4 + 3) / 4) - ((i4 + 99) / 100)) + ((i4 + SecExceptionCode.SEC_ERROR_STA_UNKNOWN_ERROR) / 400) + (((i3 * MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DECODE_TIME) - 362) / 12) + (i2 - 1);
        if (i3 > 2) {
            j = ((i4 & 3) != 0 || (i4 % 100 == 0 && i4 % 400 != 0)) ? j - 2 : j - 1;
        }
        long j2 = ((j - 719528) * 86400) + ((long) (i7 * 3600)) + ((long) (i8 * 60)) + ((long) i9);
        ZoneId zoneId2 = zoneId == null ? ZoneId.DEFAULT_ZONE_ID : zoneId;
        if (!ZoneId.SHANGHAI_ZONE_ID.equals(zoneId2) || j2 < 684900000) {
            offsetTotalSeconds = (zoneId2 == ZoneId.UTC || AtomString.ATOM_EXT_UTC.equals(zoneId2.f4409id)) ? 0 : zoneId2.getOffsetTotalSeconds(LocalDateTime.m1928of(LocalDate.m1925of(i4, i3, i2), LocalTime.m1930of(i7, i8, i9, 0)));
        } else {
            offsetTotalSeconds = 28800;
        }
        return (j2 - ((long) offsetTotalSeconds)) * 1000;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d7, code lost:
    
        if (r10 == ':') goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0147 A[PHI: r11
  0x0147: PHI (r11v11 char) = (r11v10 char), (r11v10 char), (r11v10 char), (r11v24 char) binds: [B:43:0x00f3, B:44:0x00f5, B:45:0x00f7, B:55:0x0145] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0149 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x019a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01eb A[PHI: r11
  0x01eb: PHI (r11v13 char) = (r11v12 char), (r11v12 char), (r11v12 char), (r11v17 char) binds: [B:68:0x0198, B:69:0x019a, B:70:0x019c, B:80:0x01e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ed A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long parseMillis19(byte[] bArr, int i, ZoneId zoneId) {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        char c6;
        char c7;
        char c8;
        char c9;
        char c10;
        char c11;
        String str;
        char c12;
        char c13;
        int i2;
        int offsetTotalSeconds;
        bArr.getClass();
        char c14 = (char) bArr[i];
        char c15 = (char) bArr[i + 1];
        char c16 = (char) bArr[i + 2];
        char c17 = (char) bArr[i + 3];
        char c18 = (char) bArr[i + 4];
        char c19 = (char) bArr[i + 5];
        char c20 = (char) bArr[i + 6];
        char c21 = (char) bArr[i + 7];
        char c22 = (char) bArr[i + 8];
        char c23 = (char) bArr[i + 9];
        char c24 = (char) bArr[i + 10];
        char c25 = (char) bArr[i + 11];
        char c26 = (char) bArr[i + 12];
        char c27 = (char) bArr[i + 13];
        char c28 = (char) bArr[i + 14];
        char c29 = (char) bArr[i + 15];
        char c30 = (char) bArr[i + 16];
        char c31 = (char) bArr[i + 17];
        char c32 = (char) bArr[i + 18];
        if (c18 == '-' && c21 == '-' && ((c24 == ' ' || c24 == 'T') && c27 == ':' && c30 == ':')) {
            c11 = c28;
            c21 = c15;
            c24 = c17;
            c9 = c20;
            c13 = c25;
            c5 = c14;
            c10 = c22;
            c6 = c29;
            c4 = c31;
            c2 = '0';
            c3 = c19;
            str = "illegal input ";
            c12 = c26;
            c7 = c16;
            c8 = c23;
        } else {
            char c33 = DXTemplateNamePathUtil.DIR;
            if (c18 == '/' && c21 == '/') {
                if ((c24 != ' ' && c24 != 'T') || c27 != ':' || c30 != ':') {
                    c33 = DXTemplateNamePathUtil.DIR;
                }
                c11 = c28;
                c21 = c15;
                c24 = c17;
                c9 = c20;
                c13 = c25;
                c5 = c14;
                c10 = c22;
                c6 = c29;
                c4 = c31;
                c2 = '0';
                c3 = c19;
                str = "illegal input ";
                c12 = c26;
                c7 = c16;
                c8 = c23;
            }
            if (c16 == c33 && c19 == c33 && c24 == ' ' && c27 == ':' && c30 == ':') {
                c8 = c15;
                c9 = c18;
                c13 = c25;
                c10 = c14;
                c7 = c22;
                c6 = c29;
                c24 = c23;
                c4 = c31;
                c11 = c28;
                c5 = c20;
                str = "illegal input ";
                c12 = c26;
                c3 = c17;
                c2 = '0';
            } else if (c16 == '.' && c19 == '.') {
                c = ' ';
                if (c24 == ' ') {
                    if (c27 == ':') {
                    }
                    c = ' ';
                }
                if (c15 == c) {
                    if (c16 == c) {
                    }
                    if (c16 == c) {
                    }
                }
            } else {
                c = ' ';
                if (c15 == c || c19 != c || c24 != c) {
                    if (c16 == c && c20 == c && c25 == c) {
                        if (c27 == ':' || c30 != ':') {
                            c = ' ';
                        } else {
                            int iMonth = month(c17, c18, c19);
                            if (iMonth > 0) {
                                char c34 = (char) ((iMonth / 10) + 48);
                                char c35 = (char) ((iMonth % 10) + 48);
                                c8 = c15;
                                c3 = c34;
                                c9 = c35;
                                c10 = c14;
                                c6 = c29;
                                c7 = c23;
                                c4 = c31;
                                c2 = '0';
                                c13 = '0';
                                c11 = c28;
                                c5 = c21;
                                str = "illegal input ";
                                c21 = c22;
                                c12 = c26;
                            } else {
                                String str2 = new String(bArr, i, 19);
                                throw new DateTimeException("illegal input " + str2, str2, 0);
                            }
                        }
                    }
                    if (c16 == c && c20 == c && c25 == c) {
                        if (c28 == ':' && c30 == ':') {
                            int iMonth2 = month(c17, c18, c19);
                            if (iMonth2 > 0) {
                                c3 = (char) ((iMonth2 / 10) + 48);
                                c9 = (char) ((iMonth2 % 10) + 48);
                                c5 = c21;
                                c21 = c22;
                                c6 = c29;
                                c7 = c23;
                                c4 = c31;
                                c2 = '0';
                                c11 = '0';
                                c8 = c15;
                                c10 = c14;
                                str = "illegal input ";
                                c12 = c27;
                                c13 = c26;
                            } else {
                                String str3 = new String(bArr, i, 19);
                                throw new DateTimeException("illegal input " + str3, str3, 0);
                            }
                        } else {
                            c = ' ';
                            if (c16 != c) {
                            }
                            String str4 = new String(bArr, i, 19);
                            throw new DateTimeException("illegal input " + str4, str4, 0);
                        }
                    } else if (c16 != c && c20 == c && c25 == c && c28 == ':' && c31 == ':') {
                        int iMonth3 = month(c17, c18, c19);
                        if (iMonth3 > 0) {
                            c2 = '0';
                            char c36 = (char) ((iMonth3 % 10) + 48);
                            c3 = (char) ((iMonth3 / 10) + 48);
                            c4 = '0';
                            c5 = c21;
                            c6 = c30;
                            c21 = c22;
                            c7 = c23;
                            c8 = c15;
                            c9 = c36;
                            c10 = c14;
                            c11 = c29;
                            str = "illegal input ";
                            c12 = c27;
                            c13 = c26;
                        } else {
                            String str5 = new String(bArr, i, 19);
                            throw new DateTimeException("illegal input " + str5, str5, 0);
                        }
                    } else {
                        String str42 = new String(bArr, i, 19);
                        throw new DateTimeException("illegal input " + str42, str42, 0);
                    }
                } else if (c27 == ':' && c30 == ':') {
                    int iMonth4 = month(c16, c17, c18);
                    if (iMonth4 > 0) {
                        char c37 = (char) ((iMonth4 / 10) + 48);
                        c9 = (char) ((iMonth4 % 10) + 48);
                        c13 = c25;
                        c7 = c22;
                        c6 = c29;
                        c24 = c23;
                        c4 = c31;
                        c10 = '0';
                        c2 = '0';
                        c11 = c28;
                        c5 = c20;
                        c3 = c37;
                        c8 = c14;
                        str = "illegal input ";
                        c12 = c26;
                    } else {
                        String str6 = new String(bArr, i, 19);
                        throw new DateTimeException("illegal input " + str6, str6, 0);
                    }
                } else {
                    c = ' ';
                    if (c16 == c) {
                        if (c27 == ':') {
                        }
                        c = ' ';
                    }
                    if (c16 == c) {
                        if (c16 != c) {
                        }
                        String str422 = new String(bArr, i, 19);
                        throw new DateTimeException("illegal input " + str422, str422, 0);
                    }
                }
            }
        }
        if (c5 < c2 || c5 > '9' || c21 < c2 || c21 > '9' || c7 < c2 || c7 > '9' || c24 < c2 || c24 > '9') {
            byte[] bArr2 = bArr;
            String str7 = str;
            String str8 = new String(bArr2, i, 19);
            throw new DateTimeException(str7 + str8, str8, 0);
        }
        int i3 = ((c5 - c2) * 1000) + ((c21 - c2) * 100) + ((c7 - c2) * 10) + (c24 - c2);
        if (c3 < c2 || c3 > '9' || c9 < c2 || c9 > '9') {
            String str9 = new String(bArr, i, 19);
            throw new DateTimeException(str + str9, str9, 0);
        }
        int i4 = ((c3 - c2) * 10) + (c9 - c2);
        if ((i4 == 0 && i3 != 0) || i4 > 12) {
            String str10 = str;
            String str11 = new String(bArr, i, 19);
            throw new DateTimeException(str10 + str11, str11, 0);
        }
        if (c10 < c2 || c10 > '9' || c8 < c2 || c8 > '9') {
            String str12 = new String(bArr, i, 19);
            throw new DateTimeException(str + str12, str12, 0);
        }
        int i5 = ((c10 - c2) * 10) + (c8 - c2);
        if (i4 != 2) {
            i2 = (i4 == 4 || i4 == 6 || i4 == 9 || i4 == 11) ? 30 : 31;
        } else {
            i2 = ((i3 & 3) != 0 || (i3 % 100 == 0 && i3 % 400 != 0)) ? 28 : 29;
        }
        if ((i5 == 0 && i3 != 0) || i5 > i2) {
            String str13 = str;
            String str14 = new String(bArr, i, 19);
            throw new DateTimeException(str13 + str14, str14, 0);
        }
        if (c13 < '0' || c13 > '9' || c12 < '0' || c12 > '9') {
            String str15 = new String(bArr, i, 19);
            throw new DateTimeException(str + str15, str15, 0);
        }
        int i6 = ((c13 - '0') * 10) + (c12 - '0');
        if (c11 < '0' || c11 > '9' || c6 < '0' || c6 > '9') {
            String str16 = new String(bArr, i, 19);
            throw new DateTimeException(str + str16, str16, 0);
        }
        int i7 = ((c11 - '0') * 10) + (c6 - '0');
        if (c4 < '0' || c4 > '9' || c32 < '0' || c32 > '9') {
            String str17 = new String(bArr, i, 19);
            throw new DateTimeException(str + str17, str17, 0);
        }
        int i8 = ((c4 - '0') * 10) + (c32 - '0');
        if (i3 == 0 && i4 == 0 && i5 == 0) {
            i4 = 1;
            i3 = 1970;
            i5 = 1;
        }
        long j = (i3 * 365) + (((i3 + 3) / 4) - ((i3 + 99) / 100)) + ((i3 + SecExceptionCode.SEC_ERROR_STA_UNKNOWN_ERROR) / 400) + (((i4 * MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DECODE_TIME) - 362) / 12) + (i5 - 1);
        if (i4 > 2) {
            j = ((i3 & 3) != 0 || (i3 % 100 == 0 && i3 % 400 != 0)) ? j - 2 : j - 1;
        }
        long j2 = ((j - 719528) * 86400) + ((long) (i6 * 3600)) + ((long) (i7 * 60)) + ((long) i8);
        ZoneId zoneId2 = zoneId == null ? ZoneId.DEFAULT_ZONE_ID : zoneId;
        if (!ZoneId.SHANGHAI_ZONE_ID.equals(zoneId2) || j2 < 684900000) {
            offsetTotalSeconds = (zoneId2 == ZoneId.UTC || AtomString.ATOM_EXT_UTC.equals(zoneId2.f4409id)) ? 0 : zoneId2.getOffsetTotalSeconds(LocalDateTime.m1928of(LocalDate.m1925of(i3, i4, i5), LocalTime.m1930of(i6, i7, i8, 0)));
        } else {
            offsetTotalSeconds = 28800;
        }
        return (j2 - ((long) offsetTotalSeconds)) * 1000;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c5, code lost:
    
        if (r10 == ':') goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0129 A[PHI: r11
  0x0129: PHI (r11v9 char) = (r11v8 char), (r11v8 char), (r11v8 char), (r11v20 char) binds: [B:46:0x00db, B:47:0x00dd, B:48:0x00df, B:57:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0179 A[PHI: r11
  0x0179: PHI (r11v10 char) = (r11v9 char), (r11v9 char), (r11v9 char), (r11v17 char) binds: [B:58:0x0129, B:59:0x012b, B:60:0x012d, B:69:0x0177] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ca A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long parseMillis19(char[] cArr, int i, ZoneId zoneId) {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        char c6;
        char c7;
        char c8;
        char c9;
        char c10;
        char c11;
        int i2;
        int i3;
        int shanghaiZoneOffsetTotalSeconds;
        cArr.getClass();
        char c12 = cArr[i];
        char c13 = cArr[i + 1];
        char c14 = cArr[i + 2];
        char c15 = cArr[i + 3];
        char c16 = cArr[i + 4];
        char c17 = cArr[i + 5];
        char c18 = cArr[i + 6];
        char c19 = cArr[i + 7];
        char c20 = cArr[i + 8];
        char c21 = cArr[i + 9];
        char c22 = cArr[i + 10];
        char c23 = cArr[i + 11];
        char c24 = cArr[i + 12];
        char c25 = cArr[i + 13];
        char c26 = cArr[i + 14];
        char c27 = cArr[i + 15];
        char c28 = cArr[i + 16];
        char c29 = cArr[i + 17];
        char c30 = cArr[i + 18];
        if (c16 == '-' && c19 == '-' && ((c22 == ' ' || c22 == 'T') && c25 == ':' && c28 == ':')) {
            c11 = c26;
            c19 = c13;
            c22 = c15;
            c10 = c18;
            c5 = c12;
            c8 = c20;
            c25 = c24;
            c4 = c29;
            c2 = '0';
            c3 = c17;
            c6 = c14;
            c7 = c21;
            c9 = c27;
        } else {
            char c31 = DXTemplateNamePathUtil.DIR;
            if (c16 == '/' && c19 == '/') {
                if ((c22 != ' ' && c22 != 'T') || c25 != ':' || c28 != ':') {
                    c31 = DXTemplateNamePathUtil.DIR;
                }
                c11 = c26;
                c19 = c13;
                c22 = c15;
                c10 = c18;
                c5 = c12;
                c8 = c20;
                c25 = c24;
                c4 = c29;
                c2 = '0';
                c3 = c17;
                c6 = c14;
                c7 = c21;
                c9 = c27;
            }
            if (c14 == c31 && c17 == c31 && c22 == ' ' && c25 == ':' && c28 == ':') {
                c7 = c13;
                c10 = c16;
                c8 = c12;
                c6 = c20;
                c22 = c21;
                c25 = c24;
                c4 = c29;
                c11 = c26;
                c5 = c18;
                c3 = c15;
                c2 = '0';
                c9 = c27;
            } else if (c14 == '.' && c17 == '.') {
                c = ' ';
                if (c22 == ' ') {
                    if (c25 == ':') {
                    }
                    c = ' ';
                }
                if (c13 != c) {
                    if (c14 != c) {
                    }
                }
            } else {
                c = ' ';
                if (c13 != c && c17 == c && c22 == c) {
                    if (c25 == ':' && c28 == ':') {
                        int iMonth = month(c14, c15, c16);
                        if (iMonth > 0) {
                            char c32 = (char) ((iMonth / 10) + 48);
                            c10 = (char) ((iMonth % 10) + 48);
                            c6 = c20;
                            c22 = c21;
                            c25 = c24;
                            c4 = c29;
                            c8 = '0';
                            c2 = '0';
                            c11 = c26;
                            c5 = c18;
                            c3 = c32;
                            c7 = c12;
                            c9 = c27;
                        } else {
                            String str = new String(cArr, i, 19);
                            throw new DateTimeException("illegal input " + str, str, 0);
                        }
                    } else {
                        c = ' ';
                        if (c14 != c) {
                            if (c14 == c) {
                            }
                            if (c14 != c) {
                            }
                            String str2 = new String(cArr, i, 19);
                            throw new DateTimeException("illegal input " + str2, str2, 0);
                        }
                    }
                } else if (c14 != c || c18 != c || c23 != c) {
                    if (c14 == c && c18 == c && c23 == c) {
                        if (c26 == ':' || c28 != ':') {
                            c = ' ';
                        } else {
                            int iMonth2 = month(c15, c16, c17);
                            if (iMonth2 > 0) {
                                c3 = (char) ((iMonth2 / 10) + 48);
                                c10 = (char) ((iMonth2 % 10) + 48);
                                c5 = c19;
                                c19 = c20;
                                c6 = c21;
                                c23 = c24;
                                c4 = c29;
                                c2 = '0';
                                c11 = '0';
                                c7 = c13;
                                c8 = c12;
                                c9 = c27;
                            } else {
                                String str3 = new String(cArr, i, 19);
                                throw new DateTimeException("illegal input " + str3, str3, 0);
                            }
                        }
                    }
                    if (c14 != c && c18 == c && c23 == c && c26 == ':' && c29 == ':') {
                        int iMonth3 = month(c15, c16, c17);
                        if (iMonth3 > 0) {
                            c2 = '0';
                            char c33 = (char) ((iMonth3 % 10) + 48);
                            c3 = (char) ((iMonth3 / 10) + 48);
                            c4 = '0';
                            c5 = c19;
                            c19 = c20;
                            c6 = c21;
                            c23 = c24;
                            c7 = c13;
                            c8 = c12;
                            c9 = c28;
                            c10 = c33;
                            c11 = c27;
                        } else {
                            String str4 = new String(cArr, i, 19);
                            throw new DateTimeException("illegal input " + str4, str4, 0);
                        }
                    } else {
                        String str22 = new String(cArr, i, 19);
                        throw new DateTimeException("illegal input " + str22, str22, 0);
                    }
                } else if (c25 == ':' && c28 == ':') {
                    int iMonth4 = month(c15, c16, c17);
                    if (iMonth4 > 0) {
                        char c34 = (char) ((iMonth4 / 10) + 48);
                        char c35 = (char) ((iMonth4 % 10) + 48);
                        c7 = c13;
                        c3 = c34;
                        c10 = c35;
                        c8 = c12;
                        c6 = c21;
                        c25 = c24;
                        c4 = c29;
                        c2 = '0';
                        c23 = '0';
                        c11 = c26;
                        c5 = c19;
                        c19 = c20;
                        c9 = c27;
                    } else {
                        String str5 = new String(cArr, i, 19);
                        throw new DateTimeException("illegal input " + str5, str5, 0);
                    }
                } else {
                    c = ' ';
                    if (c14 == c) {
                        if (c26 == ':') {
                        }
                        c = ' ';
                    }
                    if (c14 != c) {
                    }
                    String str222 = new String(cArr, i, 19);
                    throw new DateTimeException("illegal input " + str222, str222, 0);
                }
            }
        }
        char c36 = c9;
        if (c5 < c2 || c5 > '9' || c19 < c2 || c19 > '9' || c6 < c2 || c6 > '9' || c22 < c2 || c22 > '9') {
            char[] cArr2 = cArr;
            String str6 = new String(cArr2, i, 19);
            throw new DateTimeException("illegal input " + str6, str6, 0);
        }
        int i4 = ((c5 - c2) * 1000) + ((c19 - c2) * 100) + ((c6 - c2) * 10) + (c22 - c2);
        if (c3 < c2 || c3 > '9' || c10 < c2 || c10 > '9') {
            String str7 = new String(cArr, i, 19);
            throw new DateTimeException("illegal input " + str7, str7, 0);
        }
        int i5 = ((c3 - c2) * 10) + (c10 - c2);
        if ((i5 == 0 && i4 != 0) || i5 > 12) {
            String str8 = new String(cArr, i, 19);
            throw new DateTimeException("illegal input " + str8, str8, 0);
        }
        if (c8 < c2 || c8 > '9' || c7 < c2 || c7 > '9') {
            String str9 = new String(cArr, i, 19);
            throw new DateTimeException("illegal input " + str9, str9, 0);
        }
        int i6 = ((c8 - c2) * 10) + (c7 - c2);
        if (i5 != 2) {
            i2 = (i5 == 4 || i5 == 6 || i5 == 9 || i5 == 11) ? 30 : 31;
        } else {
            i2 = ((i4 & 3) != 0 || (i4 % 100 == 0 && i4 % 400 != 0)) ? 28 : 29;
        }
        if ((i6 == 0 && i4 != 0) || i6 > i2) {
            String str10 = new String(cArr, i, 19);
            throw new DateTimeException("illegal input " + str10, str10, 0);
        }
        if (c23 < '0' || c23 > '9' || c25 < '0' || c25 > '9') {
            String str11 = new String(cArr, i, 19);
            throw new DateTimeException("illegal input " + str11, str11, 0);
        }
        int i7 = ((c23 - '0') * 10) + (c25 - '0');
        if (c11 < '0' || c11 > '9' || c36 < '0' || c36 > '9') {
            String str12 = new String(cArr, i, 19);
            throw new DateTimeException("illegal input " + str12, str12, 0);
        }
        int i8 = ((c11 - '0') * 10) + (c36 - '0');
        if (c4 < '0' || c4 > '9' || c30 < '0' || c30 > '9') {
            String str13 = new String(cArr, i, 19);
            throw new DateTimeException("illegal input " + str13, str13, 0);
        }
        int i9 = ((c4 - '0') * 10) + (c30 - '0');
        if (i4 == 0 && i5 == 0 && i6 == 0) {
            i4 = 1970;
            i5 = 1;
            i3 = 1;
        } else {
            i3 = i6;
        }
        long j = (i4 * 365) + (((i4 + 3) / 4) - ((i4 + 99) / 100)) + ((i4 + SecExceptionCode.SEC_ERROR_STA_UNKNOWN_ERROR) / 400) + (((i5 * MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DECODE_TIME) - 362) / 12) + (i3 - 1);
        if (i5 > 2) {
            j = ((i4 & 3) != 0 || (i4 % 100 == 0 && i4 % 400 != 0)) ? j - 2 : j - 1;
        }
        long j2 = ((j - 719528) * 86400) + ((long) (i7 * 3600)) + ((long) (i8 * 60)) + ((long) i9);
        ZoneId zoneId2 = zoneId == null ? ZoneId.DEFAULT_ZONE_ID : zoneId;
        if (ZoneId.SHANGHAI_ZONE_ID.equals(zoneId2)) {
            shanghaiZoneOffsetTotalSeconds = j2 >= 684900000 ? 28800 : getShanghaiZoneOffsetTotalSeconds(j2);
        } else {
            if (!AtomString.ATOM_EXT_UTC.equals(zoneId2.f4409id)) {
                Calendar calendar = Calendar.getInstance(zoneId2.timeZone);
                calendar.set(i4, i5 - 1, i3, i7, i8, i9);
                calendar.set(14, 0);
                return calendar.getTimeInMillis();
            }
            shanghaiZoneOffsetTotalSeconds = 0;
        }
        return (j2 - ((long) shanghaiZoneOffsetTotalSeconds)) * 1000;
    }

    public static LocalDateTime localDateTime(char c, char c2, char c3, char c4, char c5, char c6, char c7, char c8, char c9, char c10, char c11, char c12, char c13, char c14) {
        if (c < '0' || c > '9' || c2 < '0' || c2 > '9' || c3 < '0' || c3 > '9' || c4 < '0' || c4 > '9') {
            return null;
        }
        int i = ((c - '0') * 1000) + ((c2 - '0') * 100) + ((c3 - '0') * 10) + (c4 - '0');
        if (c5 < '0' || c5 > '9' || c6 < '0' || c6 > '9') {
            return null;
        }
        int i2 = ((c5 - '0') * 10) + (c6 - '0');
        if (c7 < '0' || c7 > '9' || c8 < '0' || c8 > '9') {
            return null;
        }
        int i3 = ((c7 - '0') * 10) + (c8 - '0');
        if (c9 < '0' || c9 > '9' || c10 < '0' || c10 > '9') {
            return null;
        }
        int i4 = ((c9 - '0') * 10) + (c10 - '0');
        if (c11 < '0' || c11 > '9' || c12 < '0' || c12 > '9') {
            return null;
        }
        int i5 = ((c11 - '0') * 10) + (c12 - '0');
        if (c13 < '0' || c13 > '9' || c14 < '0' || c14 > '9') {
            return null;
        }
        int i6 = ((c13 - '0') * 10) + (c14 - '0');
        if (!(i == 0 && i2 == 0 && i3 == 0 && i4 == 0 && i5 == 0 && i6 == 0) && i4 <= 24 && i5 <= 60 && i6 <= 60) {
            return LocalDateTime.m1927of(i, i2, i3, i4, i5, i6, 0);
        }
        return null;
    }

    public static LocalDateTime localDateTime(char c, char c2, char c3, char c4, char c5, char c6, char c7, char c8, char c9, char c10, char c11, char c12, char c13, char c14, char c15, char c16, char c17, char c18, char c19, char c20, char c21, char c22, char c23) {
        if (c >= '0' && c <= '9' && c2 >= '0' && c2 <= '9' && c3 >= '0' && c3 <= '9' && c4 >= '0' && c4 <= '9') {
            int i = ((c - '0') * 1000) + ((c2 - '0') * 100) + ((c3 - '0') * 10) + (c4 - '0');
            if (c5 >= '0' && c5 <= '9' && c6 >= '0' && c6 <= '9') {
                int i2 = ((c5 - '0') * 10) + (c6 - '0');
                if (c7 >= '0' && c7 <= '9' && c8 >= '0' && c8 <= '9') {
                    int i3 = ((c7 - '0') * 10) + (c8 - '0');
                    if (c9 >= '0' && c9 <= '9' && c10 >= '0' && c10 <= '9') {
                        int i4 = ((c9 - '0') * 10) + (c10 - '0');
                        if (c11 >= '0' && c11 <= '9' && c12 >= '0' && c12 <= '9') {
                            int i5 = ((c11 - '0') * 10) + (c12 - '0');
                            if (c13 >= '0' && c13 <= '9' && c14 >= '0' && c14 <= '9') {
                                int i6 = ((c13 - '0') * 10) + (c14 - '0');
                                if (c15 >= '0' && c15 <= '9' && c16 >= '0' && c16 <= '9' && c17 >= '0' && c17 <= '9' && c18 >= '0' && c18 <= '9' && c19 >= '0' && c19 <= '9' && c20 >= '0' && c20 <= '9' && c21 >= '0' && c21 <= '9' && c22 >= '0' && c22 <= '9' && c23 >= '0' && c23 <= '9') {
                                    return LocalDateTime.m1927of(i, i2, i3, i4, i5, i6, (c23 - '0') + ((c15 - '0') * 100000000) + ((c16 - '0') * 10000000) + ((c17 - '0') * 1000000) + ((c18 - '0') * 100000) + ((c19 - '0') * 10000) + ((c20 - '0') * 1000) + ((c21 - '0') * 100) + ((c22 - '0') * 10));
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static long millis(LocalDateTime localDateTime, ZoneId zoneId) {
        LocalDate localDate = localDateTime.date;
        int i = localDate.year;
        short s = localDate.monthValue;
        short s2 = localDate.dayOfMonth;
        LocalTime localTime = localDateTime.time;
        return millis(zoneId, i, s, s2, localTime.hour, localTime.minute, localTime.second, localTime.nano);
    }

    public static long millis(ZoneId zoneId, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int shanghaiZoneOffsetTotalSeconds;
        ZoneId zoneId2 = zoneId == null ? ZoneId.DEFAULT_ZONE_ID : zoneId;
        long j = (i * 365) + (((i + 3) / 4) - ((i + 99) / 100)) + ((i + SecExceptionCode.SEC_ERROR_STA_UNKNOWN_ERROR) / 400) + (((i2 * MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DECODE_TIME) - 362) / 12) + (i3 - 1);
        if (i2 > 2) {
            j = ((i & 3) != 0 || (i % 100 == 0 && i % 400 != 0)) ? j - 2 : j - 1;
        }
        long j2 = ((j - 719528) * 86400) + ((long) (i4 * 3600)) + ((long) (i5 * 60)) + ((long) i6);
        if (ZoneId.SHANGHAI_ZONE_ID.equals(zoneId2)) {
            shanghaiZoneOffsetTotalSeconds = j2 >= 684900000 ? 28800 : getShanghaiZoneOffsetTotalSeconds(j2);
        } else {
            if (zoneId2 != ZoneId.UTC && !AtomString.ATOM_EXT_UTC.equals(zoneId2.f4409id)) {
                Calendar calendar = Calendar.getInstance(zoneId2.timeZone);
                calendar.set(i, i2 - 1, i3, i4, i5, i6);
                calendar.set(14, i7 / 1000000);
                return calendar.getTimeInMillis();
            }
            shanghaiZoneOffsetTotalSeconds = 0;
        }
        long j3 = (j2 - ((long) shanghaiZoneOffsetTotalSeconds)) * 1000;
        return i7 != 0 ? j3 + ((long) (i7 / 1000000)) : j3;
    }

    public static long utcSeconds(int i, int i2, int i3, int i4, int i5, int i6) {
        long j = (i * 365) + (((i + 3) / 4) - ((i + 99) / 100)) + ((i + SecExceptionCode.SEC_ERROR_STA_UNKNOWN_ERROR) / 400) + (((i2 * MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DECODE_TIME) - 362) / 12) + (i3 - 1);
        if (i2 > 2) {
            j = ((i & 3) != 0 || (i % 100 == 0 && i % 400 != 0)) ? j - 2 : j - 1;
        }
        return ((j - 719528) * 86400) + ((long) (i4 * 3600)) + ((long) (i5 * 60)) + ((long) i6);
    }

    public static String formatYMDHMS19(Date date, ZoneId zoneId) {
        long j;
        if (date == null) {
            return null;
        }
        long time = date.getTime();
        ZoneId zoneId2 = zoneId == null ? ZoneId.DEFAULT_ZONE_ID : zoneId;
        long jFloorDiv = IOUtils.floorDiv(time, 1000L);
        long offsetTotalSeconds = jFloorDiv + ((long) ((!ZoneId.SHANGHAI_ZONE_ID.equals(zoneId2) || jFloorDiv <= 684900000) ? zoneId2.getOffsetTotalSeconds(Instant.ofEpochMilli(time)) : 28800));
        long jFloorDiv2 = IOUtils.floorDiv(offsetTotalSeconds, 86400L);
        int iFloorMod = (int) IOUtils.floorMod(offsetTotalSeconds, 86400L);
        long j2 = 719468 + jFloorDiv2;
        if (j2 < 0) {
            long j3 = ((jFloorDiv2 + 719469) / 146097) - 1;
            j = j3 * 400;
            j2 += (-j3) * 146097;
        } else {
            j = 0;
        }
        long j4 = ((j2 * 400) + 591) / 146097;
        long j5 = j2 - ((((j4 * 365) + (j4 / 4)) - (j4 / 100)) + (j4 / 400));
        if (j5 < 0) {
            j4--;
            j5 = j2 - ((((365 * j4) + (j4 / 4)) - (j4 / 100)) + (j4 / 400));
        }
        int i = (int) j5;
        int i2 = ((i * 5) + 2) / 153;
        int i3 = ((i2 + 2) % 12) + 1;
        int i4 = (i - (((i2 * 306) + 5) / 10)) + 1;
        long j6 = j4 + j + ((long) (i2 / 10));
        if (j6 < -999999999 || j6 > 999999999) {
            throw new JSONException("Invalid year " + j6);
        }
        int i5 = (int) j6;
        long j7 = iFloorMod;
        if (j7 < 0 || j7 > 86399) {
            throw new JSONException("Invalid secondOfDay " + j7);
        }
        int i6 = (int) (j7 / 3600);
        long j8 = j7 - ((long) (i6 * 3600));
        int i7 = (int) (j8 / 60);
        int i8 = (int) (j8 - ((long) (i7 * 60)));
        return new String(new char[]{(char) ((i5 / 1000) + 48), (char) (((i5 / 100) % 10) + 48), (char) (((i5 / 10) % 10) + 48), (char) ((i5 % 10) + 48), '-', (char) ((i3 / 10) + 48), (char) ((i3 % 10) + 48), '-', (char) ((i4 / 10) + 48), (char) ((i4 % 10) + 48), ' ', (char) ((i6 / 10) + 48), (char) ((i6 % 10) + 48), ':', (char) ((i7 / 10) + 48), (char) ((i7 % 10) + 48), ':', (char) ((i8 / 10) + 48), (char) ((i8 % 10) + 48)});
    }

    public static String formatHMS6(LocalTime localTime) {
        if (localTime == null) {
            return null;
        }
        int[] iArr = IOUtils.DIGITS_K;
        int i = iArr[localTime.hour];
        int i2 = iArr[localTime.minute];
        int i3 = iArr[localTime.second];
        return new String(new char[]{(char) ((byte) (i >> 8)), (char) ((byte) i), (char) ((byte) (i2 >> 8)), (char) ((byte) i2), (char) ((byte) (i3 >> 8)), (char) ((byte) i3)});
    }

    public static String formatHMS8(LocalTime localTime) {
        if (localTime == null) {
            return null;
        }
        int[] iArr = IOUtils.DIGITS_K;
        int i = iArr[localTime.hour];
        int i2 = iArr[localTime.minute];
        int i3 = iArr[localTime.second];
        return new String(new char[]{(char) ((byte) (i >> 8)), (char) ((byte) i), ':', (char) ((byte) (i2 >> 8)), (char) ((byte) i2), ':', (char) ((byte) (i3 >> 8)), (char) ((byte) i3)});
    }

    public static String formatYMD9(int i, int i2, int i3) {
        char[] cArr = new char[10];
        int i4 = i / 1000;
        int[] iArr = IOUtils.DIGITS_K;
        int i5 = iArr[i - (i4 * 1000)];
        cArr[0] = (char) ((byte) (i4 + 48));
        cArr[1] = (char) ((byte) (i5 >> 16));
        cArr[2] = (char) ((byte) (i5 >> 8));
        cArr[3] = (char) ((byte) i5);
        cArr[4] = '-';
        int i6 = 7;
        if (i2 < 10) {
            cArr[5] = (char) (i2 + 48);
            cArr[6] = '-';
        } else {
            int i7 = iArr[i2];
            cArr[5] = (char) ((byte) (i7 >> 8));
            cArr[6] = (char) ((byte) i7);
            cArr[7] = '-';
            i6 = 8;
        }
        int i8 = iArr[i3];
        cArr[i6] = (char) ((byte) (i8 >> 8));
        cArr[i6 + 1] = (char) ((byte) i8);
        return new String(cArr, 0, i6 + 2);
    }

    public static String formatYMD10(LocalDate localDate) {
        if (localDate == null) {
            return null;
        }
        int i = localDate.year;
        short s = localDate.monthValue;
        short s2 = localDate.dayOfMonth;
        return new String(new char[]{(char) ((i / 1000) + 48), (char) (((i / 100) % 10) + 48), (char) (((i / 10) % 10) + 48), (char) ((i % 10) + 48), '-', (char) ((s / 10) + 48), (char) ((s % 10) + 48), '-', (char) ((s2 / 10) + 48), (char) ((s2 % 10) + 48)});
    }

    public static String formatYMD10(long j, ZoneId zoneId) {
        int offsetTotalSeconds;
        long j2;
        String str;
        ZoneId zoneId2 = zoneId == null ? ZoneId.DEFAULT_ZONE_ID : zoneId;
        long jFloorDiv = IOUtils.floorDiv(j, 1000L);
        if (ZoneId.SHANGHAI_ZONE_ID.equals(zoneId2)) {
            offsetTotalSeconds = getShanghaiZoneOffsetTotalSeconds(jFloorDiv);
        } else {
            offsetTotalSeconds = zoneId2.getOffsetTotalSeconds(Instant.ofEpochMilli(j));
        }
        long jFloorDiv2 = IOUtils.floorDiv(jFloorDiv + ((long) offsetTotalSeconds), 86400L);
        int i = (int) ((jFloorDiv2 - ((long) LOCAL_EPOCH_DAY)) + 128);
        String[] strArr = CacheDate10.CACHE;
        if (i >= 0 && i < strArr.length && (str = strArr[i]) != null) {
            return str;
        }
        long j3 = 719468 + jFloorDiv2;
        if (j3 < 0) {
            long j4 = ((jFloorDiv2 + 719469) / 146097) - 1;
            j2 = j4 * 400;
            j3 += (-j4) * 146097;
        } else {
            j2 = 0;
        }
        long j5 = ((j3 * 400) + 591) / 146097;
        long j6 = j3 - ((((j5 * 365) + (j5 / 4)) - (j5 / 100)) + (j5 / 400));
        if (j6 < 0) {
            j5--;
            j6 = j3 - ((((365 * j5) + (j5 / 4)) - (j5 / 100)) + (j5 / 400));
        }
        int i2 = (int) j6;
        int i3 = ((i2 * 5) + 2) / 153;
        int i4 = ((i3 + 2) % 12) + 1;
        int i5 = (i2 - (((i3 * 306) + 5) / 10)) + 1;
        long j7 = j5 + j2 + ((long) (i3 / 10));
        if (j7 < -999999999 || j7 > 999999999) {
            throw new DateTimeException("Invalid year " + j7);
        }
        int i6 = (int) j7;
        String str2 = new String(new char[]{(char) ((i6 / 1000) + 48), (char) (((i6 / 100) % 10) + 48), (char) (((i6 / 10) % 10) + 48), (char) ((i6 % 10) + 48), '-', (char) ((i4 / 10) + 48), (char) ((i4 % 10) + 48), '-', (char) ((i5 / 10) + 48), (char) ((i5 % 10) + 48)});
        if (i >= 0 && i < strArr.length) {
            strArr[i] = str2;
        }
        return str2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String formatYMD11(int i, int i2, int i3) {
        char[] cArr = new char[11];
        int i4 = i / 1000;
        int[] iArr = IOUtils.DIGITS_K;
        int i5 = iArr[i - (i4 * 1000)];
        cArr[0] = (char) ((byte) (i4 + 48));
        cArr[1] = (char) ((byte) (i5 >> 16));
        cArr[2] = (char) ((byte) (i5 >> 8));
        cArr[3] = (char) ((byte) i5);
        cArr[4] = '-';
        char c = 'r';
        char c2 = 'M';
        char c3 = 'p';
        switch (i2) {
            case 1:
                c = 'n';
                c3 = 'a';
                c2 = 'J';
                cArr[5] = c2;
                cArr[6] = c3;
                cArr[7] = c;
                cArr[8] = '-';
                int i6 = iArr[i3];
                cArr[9] = (char) ((byte) (i6 >> 8));
                cArr[10] = (char) ((byte) i6);
                return new String(cArr);
            case 2:
                c2 = 'F';
                c = 'b';
                c3 = 'e';
                cArr[5] = c2;
                cArr[6] = c3;
                cArr[7] = c;
                cArr[8] = '-';
                int i62 = iArr[i3];
                cArr[9] = (char) ((byte) (i62 >> 8));
                cArr[10] = (char) ((byte) i62);
                return new String(cArr);
            case 3:
                c3 = 'a';
                cArr[5] = c2;
                cArr[6] = c3;
                cArr[7] = c;
                cArr[8] = '-';
                int i622 = iArr[i3];
                cArr[9] = (char) ((byte) (i622 >> 8));
                cArr[10] = (char) ((byte) i622);
                return new String(cArr);
            case 4:
                c2 = 'A';
                cArr[5] = c2;
                cArr[6] = c3;
                cArr[7] = c;
                cArr[8] = '-';
                int i6222 = iArr[i3];
                cArr[9] = (char) ((byte) (i6222 >> 8));
                cArr[10] = (char) ((byte) i6222);
                return new String(cArr);
            case 5:
                c = 'y';
                c3 = 'a';
                cArr[5] = c2;
                cArr[6] = c3;
                cArr[7] = c;
                cArr[8] = '-';
                int i62222 = iArr[i3];
                cArr[9] = (char) ((byte) (i62222 >> 8));
                cArr[10] = (char) ((byte) i62222);
                return new String(cArr);
            case 6:
                c = 'n';
                c2 = 'J';
                c3 = 'u';
                cArr[5] = c2;
                cArr[6] = c3;
                cArr[7] = c;
                cArr[8] = '-';
                int i622222 = iArr[i3];
                cArr[9] = (char) ((byte) (i622222 >> 8));
                cArr[10] = (char) ((byte) i622222);
                return new String(cArr);
            case 7:
                c = 'l';
                c2 = 'J';
                c3 = 'u';
                cArr[5] = c2;
                cArr[6] = c3;
                cArr[7] = c;
                cArr[8] = '-';
                int i6222222 = iArr[i3];
                cArr[9] = (char) ((byte) (i6222222 >> 8));
                cArr[10] = (char) ((byte) i6222222);
                return new String(cArr);
            case 8:
                c = 'g';
                c2 = 'A';
                c3 = 'u';
                cArr[5] = c2;
                cArr[6] = c3;
                cArr[7] = c;
                cArr[8] = '-';
                int i62222222 = iArr[i3];
                cArr[9] = (char) ((byte) (i62222222 >> 8));
                cArr[10] = (char) ((byte) i62222222);
                return new String(cArr);
            case 9:
                c2 = 'S';
                c = 'p';
                c3 = 'e';
                cArr[5] = c2;
                cArr[6] = c3;
                cArr[7] = c;
                cArr[8] = '-';
                int i622222222 = iArr[i3];
                cArr[9] = (char) ((byte) (i622222222 >> 8));
                cArr[10] = (char) ((byte) i622222222);
                return new String(cArr);
            case 10:
                c2 = 'O';
                c = 't';
                c3 = 'c';
                cArr[5] = c2;
                cArr[6] = c3;
                cArr[7] = c;
                cArr[8] = '-';
                int i6222222222 = iArr[i3];
                cArr[9] = (char) ((byte) (i6222222222 >> 8));
                cArr[10] = (char) ((byte) i6222222222);
                return new String(cArr);
            case 11:
                c2 = 'N';
                c3 = 'o';
                c = 'v';
                cArr[5] = c2;
                cArr[6] = c3;
                cArr[7] = c;
                cArr[8] = '-';
                int i62222222222 = iArr[i3];
                cArr[9] = (char) ((byte) (i62222222222 >> 8));
                cArr[10] = (char) ((byte) i62222222222);
                return new String(cArr);
            case 12:
                c2 = 'D';
                c = 'c';
                c3 = 'e';
                cArr[5] = c2;
                cArr[6] = c3;
                cArr[7] = c;
                cArr[8] = '-';
                int i622222222222 = iArr[i3];
                cArr[9] = (char) ((byte) (i622222222222 >> 8));
                cArr[10] = (char) ((byte) i622222222222);
                return new String(cArr);
            default:
                throw new JSONException("illegal month " + i2);
        }
    }

    public static String formatYMDHMS19(LocalDateTime localDateTime) {
        if (localDateTime == null) {
            return null;
        }
        LocalDate localDate = localDateTime.date;
        int i = localDate.year;
        short s = localDate.monthValue;
        short s2 = localDate.dayOfMonth;
        LocalTime localTime = localDateTime.time;
        return format(i, s, s2, localTime.hour, localTime.minute, localTime.second, DateTimeFormatPattern.DATE_TIME_FORMAT_19_DASH);
    }

    public static String formatYMDHMS29(LocalDateTime localDateTime) {
        if (localDateTime == null) {
            return null;
        }
        LocalDate localDate = localDateTime.date;
        int i = localDate.year;
        short s = localDate.monthValue;
        short s2 = localDate.dayOfMonth;
        LocalTime localTime = localDateTime.time;
        byte b = localTime.hour;
        byte b2 = localTime.minute;
        byte b3 = localTime.second;
        int i2 = localTime.nano;
        char c = (char) ((b2 / 10) + 48);
        char c2 = (char) ((b2 % 10) + 48);
        char c3 = (char) ((b3 / 10) + 48);
        char c4 = (char) ((b3 % 10) + 48);
        int i3 = i2 / 1000;
        int i4 = i3 / 1000;
        int i5 = i2 - (i3 * 1000);
        int[] iArr = IOUtils.DIGITS_K;
        int i6 = iArr[i4];
        char c5 = (char) ((byte) (i6 >> 16));
        char c6 = (char) ((byte) (i6 >> 8));
        int i7 = iArr[i3 - (i4 * 1000)];
        char c7 = (char) ((byte) (i7 >> 16));
        char c8 = (char) ((byte) (i7 >> 8));
        int i8 = iArr[i5];
        return new String(new char[]{(char) ((i / 1000) + 48), (char) (((i / 100) % 10) + 48), (char) (((i / 10) % 10) + 48), (char) ((i % 10) + 48), '-', (char) ((s / 10) + 48), (char) ((s % 10) + 48), '-', (char) ((s2 / 10) + 48), (char) ((s2 % 10) + 48), ' ', (char) ((b / 10) + 48), (char) ((b % 10) + 48), ':', c, c2, ':', c3, c4, '.', c5, c6, (char) ((byte) i6), c7, c8, (char) ((byte) i7), (char) ((byte) (i8 >> 16)), (char) ((byte) (i8 >> 8)), (char) ((byte) i8)});
    }

    public static String format(LocalDateTime localDateTime, String str) {
        int i;
        short s;
        short s2;
        if (localDateTime == null) {
            return null;
        }
        LocalDate localDate = localDateTime.date;
        i = localDate.year;
        s = localDate.monthValue;
        s2 = localDate.dayOfMonth;
        str.hashCode();
        switch (str) {
            case "yyyy-MMM-dd":
                return formatYMD11(i, s, s2);
            case "yyyy-MM-dd":
                return format(i, s, s2, DateTimeFormatPattern.DATE_FORMAT_10_DASH);
            case "yyyy/MM/dd":
                return format(i, s, s2, DateTimeFormatPattern.DATE_FORMAT_10_SLASH);
            case "yyyy-M-dd":
                return formatYMD9(i, s, s2);
            case "yyyy-MM-dd HH:mm:ss":
                LocalTime localTime = localDateTime.time;
                return format(i, s, s2, localTime.hour, localTime.minute, localTime.second, DateTimeFormatPattern.DATE_TIME_FORMAT_19_DASH);
            case "yyyy-MM-dd'T'HH:mm:ss":
            case "yyyy-MM-ddTHH:mm:ss":
                LocalTime localTime2 = localDateTime.time;
                return format(i, s, s2, localTime2.hour, localTime2.minute, localTime2.second, DateTimeFormatPattern.DATE_TIME_FORMAT_19_DASH_T);
            case "dd.MM.yyyy":
                return format(i, s, s2, DateTimeFormatPattern.DATE_FORMAT_10_DOT);
            default:
                return DateTimeFormatter.ofPattern(str).format(localDateTime);
        }
    }

    public static String format(int i, int i2, int i3, DateTimeFormatPattern dateTimeFormatPattern) {
        int i4 = (i / 1000) + 48;
        int i5 = ((i / 100) % 10) + 48;
        int i6 = ((i / 10) % 10) + 48;
        int i7 = (i % 10) + 48;
        int i8 = (i2 / 10) + 48;
        int i9 = (i2 % 10) + 48;
        int i10 = (i3 / 10) + 48;
        int i11 = (i3 % 10) + 48;
        char[] cArr = new char[10];
        if (dateTimeFormatPattern == DateTimeFormatPattern.DATE_FORMAT_10_DOT) {
            cArr[0] = (char) i10;
            cArr[1] = (char) i11;
            cArr[2] = '.';
            cArr[3] = (char) i8;
            cArr[4] = (char) i9;
            cArr[5] = '.';
            cArr[6] = (char) i4;
            cArr[7] = (char) i5;
            cArr[8] = (char) i6;
            cArr[9] = (char) i7;
        } else {
            char c = dateTimeFormatPattern == DateTimeFormatPattern.DATE_FORMAT_10_DASH ? '-' : DXTemplateNamePathUtil.DIR;
            cArr[0] = (char) i4;
            cArr[1] = (char) i5;
            cArr[2] = (char) i6;
            cArr[3] = (char) i7;
            cArr[4] = c;
            cArr[5] = (char) i8;
            cArr[6] = (char) i9;
            cArr[7] = c;
            cArr[8] = (char) i10;
            cArr[9] = (char) i11;
        }
        return new String(cArr);
    }

    public static String format(int i, int i2, int i3, int i4, int i5, int i6, DateTimeFormatPattern dateTimeFormatPattern) {
        int i7 = (i / 1000) + 48;
        int i8 = ((i / 100) % 10) + 48;
        int i9 = ((i / 10) % 10) + 48;
        int i10 = (i % 10) + 48;
        int i11 = (i2 / 10) + 48;
        int i12 = (i2 % 10) + 48;
        int i13 = (i3 / 10) + 48;
        int i14 = (i3 % 10) + 48;
        int i15 = (i4 / 10) + 48;
        int i16 = (i4 % 10) + 48;
        int i17 = (i5 / 10) + 48;
        int i18 = (i5 % 10) + 48;
        int i19 = (i6 / 10) + 48;
        int i20 = (i6 % 10) + 48;
        char[] cArr = new char[19];
        if (dateTimeFormatPattern == DateTimeFormatPattern.DATE_TIME_FORMAT_19_DOT) {
            cArr[0] = (char) i13;
            cArr[1] = (char) i14;
            cArr[2] = '.';
            cArr[3] = (char) i11;
            cArr[4] = (char) i12;
            cArr[5] = '.';
            cArr[6] = (char) i7;
            cArr[7] = (char) i8;
            cArr[8] = (char) i9;
            cArr[9] = (char) i10;
            cArr[10] = ' ';
        } else {
            char c = dateTimeFormatPattern != DateTimeFormatPattern.DATE_TIME_FORMAT_19_DASH ? 'T' : ' ';
            char c2 = dateTimeFormatPattern == DateTimeFormatPattern.DATE_TIME_FORMAT_19_SLASH ? DXTemplateNamePathUtil.DIR : '-';
            cArr[0] = (char) i7;
            cArr[1] = (char) i8;
            cArr[2] = (char) i9;
            cArr[3] = (char) i10;
            cArr[4] = c2;
            cArr[5] = (char) i11;
            cArr[6] = (char) i12;
            cArr[7] = c2;
            cArr[8] = (char) i13;
            cArr[9] = (char) i14;
            cArr[10] = c;
        }
        cArr[11] = (char) i15;
        cArr[12] = (char) i16;
        cArr[13] = ':';
        cArr[14] = (char) i17;
        cArr[15] = (char) i18;
        cArr[16] = ':';
        cArr[17] = (char) i19;
        cArr[18] = (char) i20;
        return new String(cArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String toString(long j, boolean z, ZoneId zoneId) {
        int offsetTotalSeconds;
        long j2;
        int i;
        long jFloorDiv = IOUtils.floorDiv(j, 1000L);
        if (ZoneId.SHANGHAI_ZONE_ID.equals(zoneId)) {
            offsetTotalSeconds = getShanghaiZoneOffsetTotalSeconds(jFloorDiv);
        } else {
            offsetTotalSeconds = zoneId.getOffsetTotalSeconds(Instant.ofEpochMilli(j));
        }
        long j3 = jFloorDiv + ((long) offsetTotalSeconds);
        long jFloorDiv2 = IOUtils.floorDiv(j3, 86400L);
        int iFloorMod = (int) IOUtils.floorMod(j3, 86400L);
        long j4 = 719468 + jFloorDiv2;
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
        int i2 = (int) j7;
        int i3 = ((i2 * 5) + 2) / 153;
        int i4 = ((i3 + 2) % 12) + 1;
        int i5 = (i2 - (((i3 * 306) + 5) / 10)) + 1;
        long j8 = j6 + j2 + ((long) (i3 / 10));
        if (j8 < -999999999 || j8 > 999999999) {
            throw new DateTimeException("Invalid year " + j8);
        }
        int i6 = (int) j8;
        long j9 = iFloorMod;
        if (j9 < 0 || j9 > 86399) {
            throw new DateTimeException("Invalid secondOfDay " + j9);
        }
        int i7 = (int) (j9 / 3600);
        long j10 = j9 - ((long) (i7 * 3600));
        int i8 = (int) (j10 / 60);
        int i9 = (int) (j10 - ((long) (i8 * 60)));
        int iFloorMod2 = (int) IOUtils.floorMod(j, 1000L);
        if (iFloorMod2 == 0) {
            i = 0;
        } else if (iFloorMod2 >= 10) {
            if (iFloorMod2 % 100 == 0) {
                i = 2;
            } else {
                i = iFloorMod2 % 10 == 0 ? 3 : 4;
            }
        }
        int i10 = i + 19;
        int i11 = (z ? offsetTotalSeconds == 0 ? 1 : 6 : 0) + i10;
        int i12 = offsetTotalSeconds;
        int i13 = i;
        char[] cArr = new char[i11];
        cArr[0] = (char) ((i6 / 1000) + 48);
        cArr[1] = (char) (((i6 / 100) % 10) + 48);
        cArr[2] = (char) (((i6 / 10) % 10) + 48);
        cArr[3] = (char) ((i6 % 10) + 48);
        cArr[4] = '-';
        cArr[5] = (char) ((i4 / 10) + 48);
        cArr[6] = (char) ((i4 % 10) + 48);
        cArr[7] = '-';
        cArr[8] = (char) ((i5 / 10) + 48);
        cArr[9] = (char) ((i5 % 10) + 48);
        cArr[10] = ' ';
        cArr[11] = (char) ((i7 / 10) + 48);
        cArr[12] = (char) ((i7 % 10) + 48);
        cArr[13] = ':';
        cArr[14] = (char) ((i8 / 10) + 48);
        cArr[15] = (char) ((i8 % 10) + 48);
        cArr[16] = ':';
        cArr[17] = (char) ((i9 / 10) + 48);
        cArr[18] = (char) ((i9 % 10) + 48);
        if (i13 > 0) {
            cArr[19] = '.';
            for (int i14 = 20; i14 < i11; i14++) {
                cArr[i14] = '0';
            }
            if (iFloorMod2 < 10) {
                IOUtils.writeInt32(cArr, 22, iFloorMod2);
            } else if (iFloorMod2 % 100 == 0) {
                IOUtils.writeInt32(cArr, 20, iFloorMod2 / 100);
            } else if (iFloorMod2 % 10 == 0) {
                IOUtils.writeInt32(cArr, 20, iFloorMod2 / 10);
            } else {
                IOUtils.writeInt32(cArr, 20, iFloorMod2);
            }
        }
        if (z) {
            int i15 = i12 / 3600;
            if (i12 == 0) {
                cArr[i10] = 'Z';
            } else {
                int iAbs = Math.abs(i15);
                if (i15 >= 0) {
                    cArr[i10] = '+';
                } else {
                    cArr[i10] = '-';
                }
                if (iAbs < 10) {
                    cArr[i13 + 20] = '0';
                    cArr[i13 + 21] = (char) (iAbs + 48);
                } else {
                    cArr[i13 + 20] = (char) ((iAbs / 10) + 48);
                    cArr[i13 + 21] = (char) ((iAbs % 10) + 48);
                }
                cArr[i13 + 22] = ':';
                int i16 = (i12 - (i15 * 3600)) / 60;
                if (i16 < 0) {
                    i16 = -i16;
                }
                if (i16 < 10) {
                    cArr[i13 + 23] = '0';
                    cArr[i13 + 24] = (char) (i16 + 48);
                } else {
                    cArr[i13 + 23] = (char) ((i16 / 10) + 48);
                    cArr[i13 + 24] = (char) ((i16 % 10) + 48);
                }
            }
        }
        return new String(cArr);
    }

    public enum DateTimeFormatPattern {
        DATE_FORMAT_10_DASH(oOO000o.OooO00o, 10),
        DATE_FORMAT_10_SLASH("yyyy/MM/dd", 10),
        DATE_FORMAT_10_DOT("dd.MM.yyyy", 10),
        DATE_TIME_FORMAT_19_DASH("yyyy-MM-dd HH:mm:ss", 19),
        DATE_TIME_FORMAT_19_DASH_T("yyyy-MM-dd'T'HH:mm:ss", 19),
        DATE_TIME_FORMAT_19_SLASH("yyyy/MM/dd HH:mm:ss", 19),
        DATE_TIME_FORMAT_19_DOT("dd.MM.yyyy HH:mm:ss", 19);

        public final int length;
        public final String pattern;

        DateTimeFormatPattern(String str, int i) {
            this.pattern = str;
            this.length = i;
        }
    }
}
