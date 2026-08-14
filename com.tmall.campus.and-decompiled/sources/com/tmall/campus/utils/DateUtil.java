package com.tmall.campus.utils;

import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DateUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b!\u0010\"J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/utils/DateUtil;", "", "", "getCurrentTime", "()Ljava/lang/String;", "Ljava/util/Date;", MUSConstants.DATE, "", "showHistoryTimeDetails", "getTimeFormatText", "(Ljava/util/Date;Z)Ljava/lang/String;", "", "timeStamp", "format", "convertTimeWithFormat", "(JLjava/lang/String;)Ljava/lang/String;", "isThisYear", "(J)Z", "isYesterday", "", LiveConfigKey.ORIGIN, "formatZero", "(I)Ljava/lang/String;", "week", "weekToCN", "isInLast7Days", "(Ljava/util/Date;)Z", "Ljava/text/SimpleDateFormat;", "formatter$delegate", "Lkotlin/Lazy;", "getFormatter", "()Ljava/text/SimpleDateFormat;", "formatter", "<init>", "()V", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class DateUtil {

    @NotNull
    public static final DateUtil INSTANCE = new DateUtil();

    /* JADX INFO: renamed from: formatter$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy formatter = LazyKt__LazyJVMKt.lazy(new Function0<SimpleDateFormat>() { // from class: com.tmall.campus.utils.DateUtil$formatter$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SimpleDateFormat invoke() {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        }
    });

    public final SimpleDateFormat getFormatter() {
        return (SimpleDateFormat) formatter.getValue();
    }

    @NotNull
    public final String getCurrentTime() {
        String str = getFormatter().format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static /* synthetic */ String getTimeFormatText$default(DateUtil dateUtil, Date date, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return dateUtil.getTimeFormatText(date, z);
    }

    @Nullable
    public final String getTimeFormatText(@Nullable Date date, boolean showHistoryTimeDetails) {
        String str;
        if (date == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(6);
        int i2 = calendar.get(1);
        calendar.setTime(date);
        int i3 = calendar.get(1);
        int i4 = calendar.get(6);
        int i5 = calendar.get(12);
        StringBuilder sb = new StringBuilder();
        sb.append(calendar.get(11));
        sb.append(':');
        String string = sb.toString();
        if (i5 < 10) {
            str = string + '0' + i5;
        } else {
            str = string + i5;
        }
        int i6 = calendar.get(7);
        if (i == i4) {
            return str;
        }
        String str2 = "";
        if (isInLast7Days(date)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("星期");
            sb2.append(weekToCN(i6));
            if (showHistoryTimeDetails) {
                str2 = ' ' + str;
            }
            sb2.append(str2);
            return sb2.toString();
        }
        if (i - i4 > 1 && i2 == i3) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(formatZero(calendar.get(2) + 1));
            sb3.append('-');
            sb3.append(formatZero(calendar.get(5)));
            if (showHistoryTimeDetails) {
                str2 = ' ' + str;
            }
            sb3.append(str2);
            return sb3.toString();
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append(i3);
        sb4.append(' ');
        sb4.append(formatZero(calendar.get(2) + 1));
        sb4.append('-');
        sb4.append(formatZero(calendar.get(5)));
        if (showHistoryTimeDetails) {
            str2 = ' ' + str;
        }
        sb4.append(str2);
        return sb4.toString();
    }

    public final String formatZero(int origin) {
        if (origin < 10) {
            StringBuilder sb = new StringBuilder();
            sb.append('0');
            sb.append(origin);
            return sb.toString();
        }
        return String.valueOf(origin);
    }

    public final String weekToCN(int week) {
        switch (week) {
            case 1:
                return "日";
            case 2:
                return "一";
            case 3:
                return "二";
            case 4:
                return "三";
            case 5:
                return "四";
            case 6:
                return "五";
            case 7:
                return "六";
            default:
                return String.valueOf(week);
        }
    }

    public final boolean isInLast7Days(Date date) {
        LocalDate localDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        LocalDate localDateMinusDays = localDateNow.minusDays(7L);
        Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
        return (!localDate.isBefore(localDateMinusDays) && localDate.isBefore(localDateNow)) || localDate.isEqual(localDateNow);
    }

    @NotNull
    public final String convertTimeWithFormat(long timeStamp, @NotNull String format) {
        Intrinsics.checkNotNullParameter(format, "format");
        String str = LocalDateTime.ofInstant(Instant.ofEpochMilli(timeStamp), ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern(format));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final boolean isThisYear(long timeStamp) {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        calendar.setTime(new Date(timeStamp));
        return i == calendar.get(1);
    }

    public final boolean isYesterday(long timeStamp) {
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(timeStamp), ZoneId.systemDefault());
        return localDateTimeOfInstant.toLocalDate().isEqual(LocalDate.now().minusDays(1L));
    }
}
