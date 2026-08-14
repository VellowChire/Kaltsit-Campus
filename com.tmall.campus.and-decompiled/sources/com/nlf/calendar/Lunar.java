package com.nlf.calendar;

import com.nlf.calendar.util.LunarUtil;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class Lunar {
    public static final String[] JIE_QI = {"冬至", "小寒", "大寒", "立春", "雨水", "惊蛰", "春分", "清明", "谷雨", "立夏", "小满", "芒种", "夏至", "小暑", "大暑", "立秋", "处暑", "白露", "秋分", "寒露", "霜降", "立冬", "小雪", "大雪"};
    public static final String[] JIE_QI_IN_USE = {"DA_XUE", "冬至", "小寒", "大寒", "立春", "雨水", "惊蛰", "春分", "清明", "谷雨", "立夏", "小满", "芒种", "夏至", "小暑", "大暑", "立秋", "处暑", "白露", "秋分", "寒露", "霜降", "立冬", "小雪", "大雪", "DONG_ZHI", "XIAO_HAN", "DA_HAN", "LI_CHUN", "YU_SHUI", "JING_ZHE"};
    public int day;
    public int dayGanIndex;
    public int dayGanIndexExact;
    public int dayGanIndexExact2;
    public int dayZhiIndex;
    public int dayZhiIndexExact;
    public int dayZhiIndexExact2;
    public final int hour;
    public final Map<String, Solar> jieQi;
    public final int minute;
    public int month;
    public int monthGanIndex;
    public int monthGanIndexExact;
    public int monthZhiIndex;
    public int monthZhiIndexExact;
    public final int second;
    public final Solar solar;
    public int timeGanIndex;
    public int timeZhiIndex;
    public int weekIndex;
    public int year;
    public int yearGanIndex;
    public int yearGanIndexByLiChun;
    public int yearGanIndexExact;
    public int yearZhiIndex;
    public int yearZhiIndexByLiChun;
    public int yearZhiIndexExact;

    public Lunar() {
        this(new Date());
    }

    public Lunar(Solar solar) {
        this.jieQi = new LinkedHashMap();
        LunarYear lunarYearFromYear = LunarYear.fromYear(solar.getYear());
        Iterator<LunarMonth> it = lunarYearFromYear.getMonths().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            LunarMonth next = it.next();
            int iSubtract = solar.subtract(Solar.fromJulianDay(next.getFirstJulianDay()));
            if (iSubtract < next.getDayCount()) {
                this.year = next.getYear();
                this.month = next.getMonth();
                this.day = iSubtract + 1;
                break;
            }
        }
        this.hour = solar.getHour();
        this.minute = solar.getMinute();
        this.second = solar.getSecond();
        this.solar = solar;
        compute(lunarYearFromYear);
    }

    public Lunar(Date date) {
        this(Solar.fromDate(date));
    }

    public final void computeJieQi(LunarYear lunarYear) {
        List<Double> jieQiJulianDays = lunarYear.getJieQiJulianDays();
        int length = JIE_QI_IN_USE.length;
        for (int i = 0; i < length; i++) {
            this.jieQi.put(JIE_QI_IN_USE[i], Solar.fromJulianDay(jieQiJulianDays.get(i).doubleValue()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void computeYear() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.year - 4;
        int i6 = i5 % 10;
        this.yearGanIndex = i6;
        int i7 = i5 % 12;
        this.yearZhiIndex = i7;
        if (i6 < 0) {
            this.yearGanIndex = i6 + 10;
        }
        if (i7 < 0) {
            this.yearZhiIndex = i7 + 12;
        }
        int i8 = this.yearGanIndex;
        int i9 = this.yearZhiIndex;
        int year = this.solar.getYear();
        String ymd = this.solar.toYmd();
        String ymdHms = this.solar.toYmdHms();
        Solar solar = this.jieQi.get("立春");
        if (solar.getYear() != year) {
            solar = this.jieQi.get("LI_CHUN");
        }
        String ymd2 = solar.toYmd();
        String ymdHms2 = solar.toYmdHms();
        int i10 = this.year;
        if (i10 == year) {
            if (ymd.compareTo(ymd2) < 0) {
                i4 = i8 - 1;
                i2 = i9 - 1;
            } else {
                i4 = i8;
                i2 = i9;
            }
            if (ymdHms.compareTo(ymdHms2) < 0) {
                i8--;
                i9--;
            }
        } else if (i10 < year) {
            if (ymd.compareTo(ymd2) >= 0) {
                i4 = i8 + 1;
                i2 = i9 + 1;
            } else {
                i4 = i8;
                i2 = i9;
            }
            if (ymdHms.compareTo(ymdHms2) >= 0) {
                i8++;
                i9++;
            }
        } else {
            i = i9;
            i2 = i;
            i3 = i8;
            if (i8 < 0) {
                i8 += 10;
            }
            this.yearGanIndexByLiChun = i8 % 10;
            if (i2 < 0) {
                i2 += 12;
            }
            this.yearZhiIndexByLiChun = i2 % 12;
            if (i3 < 0) {
                i3 += 10;
            }
            this.yearGanIndexExact = i3 % 10;
            if (i < 0) {
                i += 12;
            }
            this.yearZhiIndexExact = i % 12;
        }
        int i11 = i9;
        i3 = i8;
        i8 = i4;
        i = i11;
        if (i8 < 0) {
        }
        this.yearGanIndexByLiChun = i8 % 10;
        if (i2 < 0) {
        }
        this.yearZhiIndexByLiChun = i2 % 12;
        if (i3 < 0) {
        }
        this.yearGanIndexExact = i3 % 10;
        if (i < 0) {
        }
        this.yearZhiIndexExact = i % 12;
    }

    public final void computeMonth() {
        String ymd = this.solar.toYmd();
        String ymdHms = this.solar.toYmdHms();
        int length = JIE_QI_IN_USE.length;
        Solar solar = null;
        int i = -3;
        Solar solar2 = null;
        int i2 = -3;
        int i3 = 0;
        while (i3 < length) {
            Solar solar3 = this.jieQi.get(JIE_QI_IN_USE[i3]);
            if (ymd.compareTo(solar2 == null ? ymd : solar2.toYmd()) >= 0 && ymd.compareTo(solar3.toYmd()) < 0) {
                break;
            }
            i2++;
            i3 += 2;
            solar2 = solar3;
        }
        this.monthGanIndex = ((i2 < 0 ? i2 + 10 : i2) + (((((this.yearGanIndexByLiChun + (i2 < 0 ? 1 : 0)) % 5) + 1) * 2) % 10)) % 10;
        if (i2 < 0) {
            i2 += 12;
        }
        this.monthZhiIndex = (i2 + 2) % 12;
        int i4 = 0;
        while (i4 < length) {
            Solar solar4 = this.jieQi.get(JIE_QI_IN_USE[i4]);
            if (ymdHms.compareTo(solar == null ? ymdHms : solar.toYmdHms()) >= 0 && ymdHms.compareTo(solar4.toYmdHms()) < 0) {
                break;
            }
            i++;
            i4 += 2;
            solar = solar4;
        }
        this.monthGanIndexExact = ((i < 0 ? i + 10 : i) + (((((this.yearGanIndexExact + (i < 0 ? 1 : 0)) % 5) + 1) * 2) % 10)) % 10;
        if (i < 0) {
            i += 12;
        }
        this.monthZhiIndexExact = (i + 2) % 12;
    }

    public final void computeDay() {
        int julianDay = ((int) Solar.fromYmdHms(this.solar.getYear(), this.solar.getMonth(), this.solar.getDay(), 12, 0, 0).getJulianDay()) - 11;
        int i = julianDay % 10;
        this.dayGanIndex = i;
        int i2 = julianDay % 12;
        this.dayZhiIndex = i2;
        this.dayGanIndexExact2 = i;
        this.dayZhiIndexExact2 = i2;
        StringBuilder sb = new StringBuilder();
        sb.append(this.hour < 10 ? "0" : "");
        sb.append(this.hour);
        sb.append(SymbolExpUtil.SYMBOL_COLON);
        sb.append(this.minute < 10 ? "0" : "");
        sb.append(this.minute);
        String string = sb.toString();
        if (string.compareTo("23:00") >= 0 && string.compareTo("23:59") <= 0) {
            int i3 = i + 1;
            i = i3 >= 10 ? i - 9 : i3;
            int i4 = i2 + 1;
            i2 = i4 >= 12 ? i2 - 11 : i4;
        }
        this.dayGanIndexExact = i;
        this.dayZhiIndexExact = i2;
    }

    public final void computeTime() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.hour < 10 ? "0" : "");
        sb.append(this.hour);
        sb.append(SymbolExpUtil.SYMBOL_COLON);
        sb.append(this.minute < 10 ? "0" : "");
        sb.append(this.minute);
        int timeZhiIndex = LunarUtil.getTimeZhiIndex(sb.toString());
        this.timeZhiIndex = timeZhiIndex;
        this.timeGanIndex = (((this.dayGanIndexExact % 5) * 2) + timeZhiIndex) % 10;
    }

    public final void computeWeek() {
        this.weekIndex = this.solar.getWeek();
    }

    public final void compute(LunarYear lunarYear) {
        computeJieQi(lunarYear);
        computeYear();
        computeMonth();
        computeDay();
        computeTime();
        computeWeek();
    }

    public String getYearGan() {
        return LunarUtil.GAN[this.yearGanIndex + 1];
    }

    public String getYearZhi() {
        return LunarUtil.ZHI[this.yearZhiIndex + 1];
    }

    public String getYearInGanZhi() {
        return getYearGan() + getYearZhi();
    }

    public String getYearInChinese() {
        String str = this.year + "";
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            sb.append(LunarUtil.NUMBER[str.charAt(i) - '0']);
        }
        return sb.toString();
    }

    public String getMonthInChinese() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.month < 0 ? "闰" : "");
        sb.append(LunarUtil.MONTH[Math.abs(this.month)]);
        return sb.toString();
    }

    public String getDayInChinese() {
        return LunarUtil.DAY[this.day];
    }

    public String toString() {
        return getYearInChinese() + "年" + getMonthInChinese() + "月" + getDayInChinese();
    }
}
