package com.taobao.android.dinamicx.widget.calander;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Pair;
import com.taobao.android.dinamicx.widget.calander.Calendar;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class CalendarUtil {
    private static final long ONE_DAY = 86400000;

    @SuppressLint({"SimpleDateFormat"})
    public static int getDate(String str, Date date) {
        return Integer.parseInt(new SimpleDateFormat(str).format(date));
    }

    public static int getMonthDaysCount(int i, int i2) {
        int i3 = (i2 == 1 || i2 == 3 || i2 == 5 || i2 == 7 || i2 == 8 || i2 == 10 || i2 == 12) ? 31 : 0;
        if (i2 == 4 || i2 == 6 || i2 == 9 || i2 == 11) {
            i3 = 30;
        }
        return i2 == 2 ? isLeapYear(i) ? 29 : 28 : i3;
    }

    public static boolean isLeapYear(int i) {
        return (i % 4 == 0 && i % 100 != 0) || i % 400 == 0;
    }

    public static int getMonthViewHeight(int i, int i2, int i3, int i4) {
        java.util.Calendar.getInstance().set(i, i2 - 1, 1, 12, 0, 0);
        int monthViewStartDiff = getMonthViewStartDiff(i, i2, i4);
        int monthDaysCount = getMonthDaysCount(i, i2);
        return (((monthViewStartDiff + monthDaysCount) + getMonthEndDiff(i, i2, monthDaysCount, i4)) / 7) * i3;
    }

    public static int getMonthViewHeight(int i, int i2, int i3, int i4, int i5) {
        return i5 == 0 ? i3 * 6 : getMonthViewHeight(i, i2, i3, i4);
    }

    public static int getMonthViewStartDiff(int i, int i2, int i3) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.set(i, i2 - 1, 1, 12, 0, 0);
        int i4 = calendar.get(7);
        if (i3 == 1) {
            return i4 - 1;
        }
        if (i3 == 2) {
            if (i4 == 1) {
                return 6;
            }
            return i4 - i3;
        }
        if (i4 == 7) {
            return 0;
        }
        return i4;
    }

    public static int getMonthEndDiff(int i, int i2, int i3) {
        return getMonthEndDiff(i, i2, getMonthDaysCount(i, i2), i3);
    }

    private static int getMonthEndDiff(int i, int i2, int i3, int i4) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.set(i, i2 - 1, i3);
        int i5 = calendar.get(7);
        if (i4 == 1) {
            return 7 - i5;
        }
        if (i4 == 2) {
            if (i5 == 1) {
                return 0;
            }
            return 8 - i5;
        }
        if (i5 == 7) {
            return 6;
        }
        return 6 - i5;
    }

    public static boolean isCalendarInRange(Calendar calendar, int i, int i2, int i3, int i4, int i5, int i6) {
        if (calendar == null) {
            return false;
        }
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
        calendar2.set(i, i2 - 1, i3);
        long timeInMillis = calendar2.getTimeInMillis();
        calendar2.set(i4, i5 - 1, i6);
        long timeInMillis2 = calendar2.getTimeInMillis();
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay());
        long timeInMillis3 = calendar2.getTimeInMillis();
        return timeInMillis3 >= timeInMillis && timeInMillis3 <= timeInMillis2;
    }

    public static boolean isCalendarDisable(Calendar calendar, List<Pair<Calendar, Calendar>> list) {
        if (list == null) {
            return false;
        }
        for (Pair<Calendar, Calendar> pair : list) {
            if (calendar.compareTo((Calendar) pair.first) >= 0 && calendar.compareTo((Calendar) pair.second) <= 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean isCalendarInRange(Calendar calendar, CalendarViewDelegate calendarViewDelegate) {
        return isCalendarInRange(calendar, calendarViewDelegate.getMinYear(), calendarViewDelegate.getMinYearMonth(), calendarViewDelegate.getMinYearDay(), calendarViewDelegate.getMaxYear(), calendarViewDelegate.getMaxYearMonth(), calendarViewDelegate.getMaxYearDay()) && !isCalendarDisable(calendar, calendarViewDelegate.getDisableRanges());
    }

    public static void syncCalendarInfo(Calendar calendar, CalendarViewDelegate calendarViewDelegate) {
        HashMap<String, Calendar> calendarInfoDatesMap;
        Calendar calendar2;
        if (!isCalendarInRange(calendar, calendarViewDelegate) || (calendarInfoDatesMap = calendarViewDelegate.getCalendarInfoDatesMap()) == null) {
            return;
        }
        String dateString = calendar.getDateString();
        if (!calendarInfoDatesMap.containsKey(dateString) || (calendar2 = calendarInfoDatesMap.get(dateString)) == null) {
            return;
        }
        calendar.setBooked(calendar2.isBooked());
        calendar.setCalendarInfo(calendar2.getCalendarInfo());
    }

    public static void updateRoundRectType(Calendar calendar, Calendar calendar2) {
        boolean z = calendar != null && calendar.hasBackgroundInfo();
        boolean zHasBackgroundInfo = calendar2.hasBackgroundInfo();
        if (!z) {
            if (zHasBackgroundInfo) {
                calendar2.setRoundRectType(zHasBackgroundInfo ? Calendar.RoundRectType.ALL : Calendar.RoundRectType.NONE);
            }
        } else if (zHasBackgroundInfo) {
            if (calendar.getRoundRectType() == Calendar.RoundRectType.ALL) {
                calendar.setRoundRectType(Calendar.RoundRectType.LEFT);
            } else if (calendar.getRoundRectType() == Calendar.RoundRectType.RIGHT) {
                calendar.setRoundRectType(Calendar.RoundRectType.NONE);
            }
            calendar2.setRoundRectType(Calendar.RoundRectType.RIGHT);
        }
    }

    public static int differ(Calendar calendar, Calendar calendar2) {
        if (calendar == null) {
            return Integer.MIN_VALUE;
        }
        if (calendar2 == null) {
            return Integer.MAX_VALUE;
        }
        java.util.Calendar calendar3 = java.util.Calendar.getInstance();
        calendar3.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay(), 12, 0, 0);
        long timeInMillis = calendar3.getTimeInMillis();
        calendar3.set(calendar2.getYear(), calendar2.getMonth() - 1, calendar2.getDay(), 12, 0, 0);
        return (int) ((timeInMillis - calendar3.getTimeInMillis()) / 86400000);
    }

    public static int compareTo(int i, int i2, int i3, int i4, int i5, int i6) {
        Calendar calendar = new Calendar();
        calendar.setYear(i);
        calendar.setMonth(i2);
        calendar.setDay(i3);
        Calendar calendar2 = new Calendar();
        calendar2.setYear(i4);
        calendar2.setMonth(i5);
        calendar2.setDay(i6);
        return calendar.compareTo(calendar2);
    }

    public static boolean isDateRangesLegal(List<Pair<Calendar, Calendar>> list) {
        if (list == null) {
            return false;
        }
        for (Pair<Calendar, Calendar> pair : list) {
            if (((Calendar) pair.second).compareTo((Calendar) pair.first) < 0) {
                return false;
            }
        }
        return true;
    }

    public static List<Calendar> initCalendarForMonthView(int i, int i2, CalendarViewDelegate calendarViewDelegate) {
        int monthDaysCount;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = i2 - 1;
        java.util.Calendar.getInstance().set(i, i7, 1);
        int monthViewStartDiff = getMonthViewStartDiff(i, i2, calendarViewDelegate.getWeekStart());
        int monthDaysCount2 = getMonthDaysCount(i, i2);
        ArrayList arrayList = new ArrayList();
        int i8 = 12;
        if (i2 == 1) {
            i3 = i - 1;
            int i9 = i2 + 1;
            monthDaysCount = monthViewStartDiff == 0 ? 0 : getMonthDaysCount(i3, 12);
            i4 = i9;
            i5 = i;
        } else if (i2 == 12) {
            i5 = i + 1;
            monthDaysCount = monthViewStartDiff == 0 ? 0 : getMonthDaysCount(i, i7);
            i8 = i7;
            i4 = 1;
            i3 = i;
        } else {
            int i10 = i2 + 1;
            i8 = i7;
            monthDaysCount = monthViewStartDiff == 0 ? 0 : getMonthDaysCount(i, i7);
            i3 = i;
            i4 = i10;
            i5 = i3;
        }
        Calendar[] calendarArr = new Calendar[2];
        int i11 = 1;
        int i12 = 0;
        while (i12 < 42) {
            Calendar calendar = new Calendar();
            if (i12 < monthViewStartDiff) {
                calendar.setYear(i3);
                calendar.setMonth(i8);
                i6 = i3;
                calendar.setDay((monthDaysCount - monthViewStartDiff) + i12 + 1);
            } else {
                i6 = i3;
                if (i12 >= monthDaysCount2 + monthViewStartDiff) {
                    calendar.setYear(i5);
                    calendar.setMonth(i4);
                    calendar.setDay(i11);
                    i11++;
                } else {
                    calendar.setYear(i);
                    calendar.setMonth(i2);
                    calendar.setCurrentMonth(true);
                    calendar.setDay((i12 - monthViewStartDiff) + 1);
                }
            }
            if (calendar.equals(calendarViewDelegate.getCurrentDay())) {
                calendar.setCurrentDay(true);
            }
            syncCalendarInfo(calendar, calendarViewDelegate);
            updateRoundRectType(i12 % 7 == 0 ? null : (Calendar) arrayList.get(i12 - 1), calendar);
            arrayList.add(calendar);
            if (i12 == 0) {
                calendarArr[0] = calendar;
            } else if (i12 == 41) {
                calendarArr[1] = calendar;
            }
            i12++;
            i3 = i6;
        }
        calendarViewDelegate.putMonthViewUIRange(i, i2, calendarArr[0], calendarArr[1]);
        return arrayList;
    }

    public static Calendar getFirstCalendarFromMonthViewPager(int i, CalendarViewDelegate calendarViewDelegate) {
        Calendar calendar = new Calendar();
        calendar.setYear((((calendarViewDelegate.getMinYearMonth() + i) - 1) / 12) + calendarViewDelegate.getMinYear());
        calendar.setMonth((((i + calendarViewDelegate.getMinYearMonth()) - 1) % 12) + 1);
        if (calendarViewDelegate.getDefaultCalendarSelectDay() != 0) {
            int monthDaysCount = getMonthDaysCount(calendar.getYear(), calendar.getMonth());
            Calendar calendar2 = calendarViewDelegate.mIndexCalendar;
            if (calendar2 == null || calendar2.getDay() == 0) {
                monthDaysCount = 1;
            } else if (monthDaysCount >= calendar2.getDay()) {
                monthDaysCount = calendar2.getDay();
            }
            calendar.setDay(monthDaysCount);
        } else {
            calendar.setDay(1);
        }
        calendar.setCurrentMonth(calendar.getYear() == calendarViewDelegate.getCurrentDay().getYear() && calendar.getMonth() == calendarViewDelegate.getCurrentDay().getMonth());
        calendar.setCurrentDay(calendar.equals(calendarViewDelegate.getCurrentDay()));
        return calendar;
    }

    public static Calendar getRangeEdgeCalendar(Calendar calendar, CalendarViewDelegate calendarViewDelegate) {
        if (isCalendarInRange(calendarViewDelegate.getCurrentDay(), calendarViewDelegate) && calendarViewDelegate.getDefaultCalendarSelectDay() != 2) {
            return calendarViewDelegate.createCurrentDate();
        }
        if (isCalendarInRange(calendar, calendarViewDelegate)) {
            return calendar;
        }
        if (calendarViewDelegate.getMinRangeCalendar().isSameMonth(calendar)) {
            return calendarViewDelegate.getMinRangeCalendar();
        }
        return calendarViewDelegate.getMaxRangeCalendar();
    }

    private static boolean isMinRangeEdge(Calendar calendar, CalendarViewDelegate calendarViewDelegate) {
        java.util.Calendar calendar2 = java.util.Calendar.getInstance();
        calendar2.set(calendarViewDelegate.getMinYear(), calendarViewDelegate.getMinYearMonth() - 1, calendarViewDelegate.getMinYearDay(), 12, 0);
        long timeInMillis = calendar2.getTimeInMillis();
        calendar2.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay(), 12, 0);
        return calendar2.getTimeInMillis() < timeInMillis;
    }

    public static int dipToPx(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static String getFirstDay(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append("-");
        sb.append(i2 < 10 ? "0" : "");
        sb.append(i2);
        sb.append("-01");
        return sb.toString();
    }
}
