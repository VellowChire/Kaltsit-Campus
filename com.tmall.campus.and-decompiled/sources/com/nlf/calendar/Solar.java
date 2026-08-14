package com.nlf.calendar;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.nlf.calendar.util.SolarUtil;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes6.dex */
public class Solar {
    public static final TimeZone TIME_ZONE = TimeZone.getTimeZone("GMT+8");
    public final int day;
    public final int hour;
    public final int minute;
    public final int month;
    public final int second;
    public final int year;

    public Solar() {
        this(new Date());
    }

    public Solar(int i, int i2, int i3, int i4, int i5, int i6) {
        if (1582 == i && 10 == i2 && i3 > 4 && i3 < 15) {
            throw new IllegalArgumentException(String.format("wrong solar year %d month %d day %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)));
        }
        if (i2 < 1 || i2 > 12) {
            throw new IllegalArgumentException(String.format("wrong month %d", Integer.valueOf(i2)));
        }
        if (i3 < 1) {
            throw new IllegalArgumentException(String.format("wrong day %d", Integer.valueOf(i3)));
        }
        int daysOfMonth = SolarUtil.getDaysOfMonth(i, i2);
        if (i3 > daysOfMonth) {
            throw new IllegalArgumentException(String.format("only %d days in solar year %d month %d", Integer.valueOf(daysOfMonth), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        if (i4 < 0 || i4 > 23) {
            throw new IllegalArgumentException(String.format("wrong hour %d", Integer.valueOf(i4)));
        }
        if (i5 < 0 || i5 > 59) {
            throw new IllegalArgumentException(String.format("wrong minute %d", Integer.valueOf(i5)));
        }
        if (i6 < 0 || i6 > 59) {
            throw new IllegalArgumentException(String.format("wrong second %d", Integer.valueOf(i6)));
        }
        this.year = i;
        this.month = i2;
        this.day = i3;
        this.hour = i4;
        this.minute = i5;
        this.second = i6;
    }

    public Solar(Date date) {
        Calendar calendar = Calendar.getInstance(TIME_ZONE);
        calendar.setTime(date);
        calendar.set(14, 0);
        this.year = calendar.get(1);
        this.month = calendar.get(2) + 1;
        this.day = calendar.get(5);
        this.hour = calendar.get(11);
        this.minute = calendar.get(12);
        this.second = calendar.get(13);
    }

    public Solar(double d) {
        int i;
        int i2;
        double d2 = d + 0.5d;
        int i3 = (int) d2;
        double d3 = i3;
        double d4 = d2 - d3;
        if (i3 >= 2299161) {
            int i4 = (int) ((d3 - 1867216.25d) / 36524.25d);
            i3 += (i4 + 1) - ((int) ((((double) i4) * 1.0d) / 4.0d));
        }
        int i5 = i3 + 1524;
        int i6 = (int) ((((double) i5) - 122.1d) / 365.25d);
        int i7 = i5 - ((int) (((double) i6) * 365.25d));
        int i8 = (int) ((((double) i7) * 1.0d) / 30.601d);
        int i9 = i7 - ((int) (((double) i8) * 30.601d));
        if (i8 > 13) {
            i = i8 - 13;
            i2 = i6 - 4715;
        } else {
            i = i8 - 1;
            i2 = i6 - 4716;
        }
        double d5 = d4 * 24.0d;
        int i10 = (int) d5;
        double d6 = (d5 - ((double) i10)) * 60.0d;
        int i11 = (int) d6;
        int iRound = (int) Math.round((d6 - ((double) i11)) * 60.0d);
        if (iRound > 59) {
            iRound -= 60;
            i11++;
        }
        if (i11 > 59) {
            i11 -= 60;
            i10++;
        }
        if (i10 > 23) {
            i10 -= 24;
            i9++;
        }
        this.year = i2;
        this.month = i;
        this.day = i9;
        this.hour = i10;
        this.minute = i11;
        this.second = iRound;
    }

    public static Solar fromDate(Date date) {
        return new Solar(date);
    }

    public static Solar fromJulianDay(double d) {
        return new Solar(d);
    }

    public static Solar fromYmdHms(int i, int i2, int i3, int i4, int i5, int i6) {
        return new Solar(i, i2, i3, i4, i5, i6);
    }

    public int getWeek() {
        return (((int) (getJulianDay() + 0.5d)) + 7000001) % 7;
    }

    public int getYear() {
        return this.year;
    }

    public int getMonth() {
        return this.month;
    }

    public int getDay() {
        return this.day;
    }

    public int getHour() {
        return this.hour;
    }

    public int getMinute() {
        return this.minute;
    }

    public int getSecond() {
        return this.second;
    }

    public double getJulianDay() {
        int i = this.year;
        int i2 = this.month;
        double d = ((double) this.day) + ((((((((double) this.second) * 1.0d) / 60.0d) + ((double) this.minute)) / 60.0d) + ((double) this.hour)) / 24.0d);
        int i3 = 0;
        boolean z = ((i * MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODE_MULTI_SEI) + (i2 * 31)) + ((int) d) >= 588829;
        if (i2 <= 2) {
            i2 += 12;
            i--;
        }
        if (z) {
            int i4 = (int) ((((double) i) * 1.0d) / 100.0d);
            i3 = (2 - i4) + ((int) ((((double) i4) * 1.0d) / 4.0d));
        }
        return ((((double) (((int) (((double) (i + 4716)) * 365.25d)) + ((int) (((double) (i2 + 1)) * 30.6001d)))) + d) + ((double) i3)) - 1524.5d;
    }

    public String toString() {
        return toYmd();
    }

    public String toYmd() {
        return String.format("%04d-%02d-%02d", Integer.valueOf(this.year), Integer.valueOf(this.month), Integer.valueOf(this.day));
    }

    public String toYmdHms() {
        return toYmd() + TextNode.PADDING_TEXT + String.format("%02d:%02d:%02d", Integer.valueOf(this.hour), Integer.valueOf(this.minute), Integer.valueOf(this.second));
    }

    public int subtract(Solar solar) {
        return SolarUtil.getDaysBetween(solar.getYear(), solar.getMonth(), solar.getDay(), this.year, this.month, this.day);
    }
}
