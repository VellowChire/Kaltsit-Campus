package com.tmall.campus.course.timetable;

import com.anythink.core.common.p119f.C4576a;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TimeTableUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001$B\t\b\u0002¢\u0006\u0004\b\"\u0010#J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0016J\u0015\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010 \u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001e\u001a\u00020\u00042\b\b\u0002\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b \u0010!¨\u0006%"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableUtils;", "", "", "timeStr", "", "timeToMinutes", "(Ljava/lang/String;)I", "minutes", "minutesToTime", "(I)Ljava/lang/String;", C4576a.a.f12000l, "minute", "formatTime", "(II)Ljava/lang/String;", "startTime", "endTime", "minDurationMinutes", "Lcom/tmall/campus/course/timetable/TimeTableUtils$TimeValidationResult;", "validateTimeRange", "(Ljava/lang/String;Ljava/lang/String;I)Lcom/tmall/campus/course/timetable/TimeTableUtils$TimeValidationResult;", "durationMinutes", "calculateEndTime", "(Ljava/lang/String;I)Ljava/lang/String;", "currentEndTime", "breakMinutes", "calculateNextStartTime", "Lcom/tmall/campus/course/timetable/TimeTableConstants$PeriodType;", "periodType", "getPeriodStartTime", "(Lcom/tmall/campus/course/timetable/TimeTableConstants$PeriodType;)Ljava/lang/String;", "morningCount", "afternoonCount", "calculateStartSection", "(Lcom/tmall/campus/course/timetable/TimeTableConstants$PeriodType;II)I", "<init>", "()V", "TimeValidationResult", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class TimeTableUtils {

    @NotNull
    public static final TimeTableUtils INSTANCE = new TimeTableUtils();

    /* JADX INFO: compiled from: TimeTableUtils.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TimeTableConstants$PeriodType.values().length];
            try {
                iArr[TimeTableConstants$PeriodType.MORNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimeTableConstants$PeriodType.AFTERNOON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TimeTableConstants$PeriodType.EVENING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final int timeToMinutes(@NotNull String timeStr) {
        Integer intOrNull;
        Integer intOrNull2;
        Intrinsics.checkNotNullParameter(timeStr, "timeStr");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) timeStr, new String[]{SymbolExpUtil.SYMBOL_COLON}, false, 0, 6, (Object) null);
        int iIntValue = 0;
        String str = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0);
        int iIntValue2 = (str == null || (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null) ? 0 : intOrNull2.intValue();
        String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1);
        if (str2 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
            iIntValue = intOrNull.intValue();
        }
        return (iIntValue2 * 60) + iIntValue;
    }

    @NotNull
    public final String minutesToTime(int minutes) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(minutes / 60), Integer.valueOf(minutes % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public final String formatTime(int hour, int minute) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(hour), Integer.valueOf(minute)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static /* synthetic */ TimeValidationResult validateTimeRange$default(TimeTableUtils timeTableUtils, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 10;
        }
        return timeTableUtils.validateTimeRange(str, str2, i);
    }

    @NotNull
    public final TimeValidationResult validateTimeRange(@NotNull String startTime, @NotNull String endTime, int minDurationMinutes) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        int iTimeToMinutes = timeToMinutes(startTime);
        int iTimeToMinutes2 = timeToMinutes(endTime);
        if (iTimeToMinutes2 <= iTimeToMinutes) {
            return TimeValidationResult.END_TIME_NOT_LATER;
        }
        if (iTimeToMinutes2 - iTimeToMinutes < minDurationMinutes) {
            return TimeValidationResult.DURATION_TOO_SHORT;
        }
        return TimeValidationResult.VALID;
    }

    @NotNull
    public final String calculateEndTime(@NotNull String startTime, int durationMinutes) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        return minutesToTime(timeToMinutes(startTime) + durationMinutes);
    }

    @NotNull
    public final String calculateNextStartTime(@NotNull String currentEndTime, int breakMinutes) {
        Intrinsics.checkNotNullParameter(currentEndTime, "currentEndTime");
        return minutesToTime(timeToMinutes(currentEndTime) + breakMinutes);
    }

    @NotNull
    public final String getPeriodStartTime(@NotNull TimeTableConstants$PeriodType periodType) {
        Intrinsics.checkNotNullParameter(periodType, "periodType");
        return formatTime(periodType.getStartHour(), periodType.getStartMinute());
    }

    public final int calculateStartSection(@NotNull TimeTableConstants$PeriodType periodType, int morningCount, int afternoonCount) {
        Intrinsics.checkNotNullParameter(periodType, "periodType");
        int i = WhenMappings.$EnumSwitchMapping$0[periodType.ordinal()];
        if (i == 1) {
            return 1;
        }
        if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            morningCount += afternoonCount;
        }
        return 1 + morningCount;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TimeTableUtils.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableUtils$TimeValidationResult;", "", "(Ljava/lang/String;I)V", "VALID", "END_TIME_NOT_LATER", "DURATION_TOO_SHORT", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class TimeValidationResult {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TimeValidationResult[] $VALUES;
        public static final TimeValidationResult VALID = new TimeValidationResult("VALID", 0);
        public static final TimeValidationResult END_TIME_NOT_LATER = new TimeValidationResult("END_TIME_NOT_LATER", 1);
        public static final TimeValidationResult DURATION_TOO_SHORT = new TimeValidationResult("DURATION_TOO_SHORT", 2);

        private static final /* synthetic */ TimeValidationResult[] $values() {
            return new TimeValidationResult[]{VALID, END_TIME_NOT_LATER, DURATION_TOO_SHORT};
        }

        @NotNull
        public static EnumEntries<TimeValidationResult> getEntries() {
            return $ENTRIES;
        }

        public static TimeValidationResult valueOf(String str) {
            return (TimeValidationResult) Enum.valueOf(TimeValidationResult.class, str);
        }

        public static TimeValidationResult[] values() {
            return (TimeValidationResult[]) $VALUES.clone();
        }

        private TimeValidationResult(String str, int i) {
        }

        static {
            TimeValidationResult[] timeValidationResultArr$values = $values();
            $VALUES = timeValidationResultArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(timeValidationResultArr$values);
        }
    }
}
