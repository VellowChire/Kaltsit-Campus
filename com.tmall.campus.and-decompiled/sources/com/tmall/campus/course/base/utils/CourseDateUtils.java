package com.tmall.campus.course.base.utils;

import com.taobao.android.weex_framework.common.MUSConstants;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CourseDateUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001c\u001a\n \u001b*\u0004\u0018\u00010\u001a0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, m86443d2 = {"Lcom/tmall/campus/course/base/utils/CourseDateUtils;", "", "", "startDateString", "", "weekNumber", "", "", "getWeekTimestampsByNumber", "(Ljava/lang/String;I)Ljava/util/List;", "getCurrentWeekNumber", "(Ljava/lang/String;)I", "timestamp1", "timestamp2", "", "isSameDay", "(JJ)Z", "currentDate", "selectedDate", "format", "calculateWeekNumber", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I", "Ljava/time/LocalDate;", MUSConstants.DATE, "getMondayOfWeek", "(Ljava/time/LocalDate;)Ljava/time/LocalDate;", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "dateFormatter", "Ljava/time/format/DateTimeFormatter;", "<init>", "()V", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CourseDateUtils {

    @NotNull
    public static final CourseDateUtils INSTANCE = new CourseDateUtils();
    public static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy.M.d");

    @NotNull
    public final List<Long> getWeekTimestampsByNumber(@NotNull String startDateString, int weekNumber) {
        Intrinsics.checkNotNullParameter(startDateString, "startDateString");
        if (weekNumber < 0) {
            System.out.println((Object) "周号不能为负数。");
            return CollectionsKt__CollectionsKt.emptyList();
        }
        try {
            LocalDate localDate = LocalDate.parse(startDateString, dateFormatter);
            Intrinsics.checkNotNull(localDate);
            LocalDate localDatePlusWeeks = getMondayOfWeek(localDate).plusWeeks(weekNumber == 0 ? -1L : ((long) weekNumber) - 1);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < 7; i++) {
                arrayList.add(Long.valueOf(localDatePlusWeeks.plusDays(i).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()));
            }
            return arrayList;
        } catch (Exception e) {
            System.out.println((Object) "日期解析失败，请检查起始日期格式是否为'yyyy.M.d'。");
            e.printStackTrace();
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    public final int getCurrentWeekNumber(@NotNull String startDateString) {
        Intrinsics.checkNotNullParameter(startDateString, "startDateString");
        try {
            String str = new SimpleDateFormat("yyyy.M.d", Locale.CHINESE).format(new Date());
            Intrinsics.checkNotNull(str);
            return calculateWeekNumber$default(this, str, startDateString, null, 4, null);
        } catch (Exception e) {
            System.out.println((Object) ("计算当前周数时发生异常: " + e.getMessage()));
            e.printStackTrace();
            return -1;
        }
    }

    public final LocalDate getMondayOfWeek(LocalDate date) {
        while (date.getDayOfWeek() != DayOfWeek.MONDAY) {
            date = date.minusDays(1L);
            Intrinsics.checkNotNullExpressionValue(date, "minusDays(...)");
        }
        return date;
    }

    public final boolean isSameDay(long timestamp1, long timestamp2) {
        return Intrinsics.areEqual(Instant.ofEpochMilli(timestamp1).atZone(ZoneId.systemDefault()).toLocalDate(), Instant.ofEpochMilli(timestamp2).atZone(ZoneId.systemDefault()).toLocalDate());
    }

    public static /* synthetic */ int calculateWeekNumber$default(CourseDateUtils courseDateUtils, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "yyyy.M.d";
        }
        return courseDateUtils.calculateWeekNumber(str, str2, str3);
    }

    public final int calculateWeekNumber(@NotNull String currentDate, @NotNull String selectedDate, @NotNull String format) {
        Intrinsics.checkNotNullParameter(currentDate, "currentDate");
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        Intrinsics.checkNotNullParameter(format, "format");
        try {
            DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(format);
            LocalDate localDate = LocalDate.parse(currentDate, dateTimeFormatterOfPattern);
            LocalDate localDate2 = LocalDate.parse(selectedDate, dateTimeFormatterOfPattern);
            Intrinsics.checkNotNull(localDate);
            LocalDate mondayOfWeek = getMondayOfWeek(localDate);
            Intrinsics.checkNotNull(localDate2);
            return (int) (ChronoUnit.WEEKS.between(getMondayOfWeek(localDate2), mondayOfWeek) + 1);
        } catch (Exception e) {
            System.out.println((Object) ("计算周数时发生异常: " + e.getMessage()));
            return -1;
        }
    }
}
