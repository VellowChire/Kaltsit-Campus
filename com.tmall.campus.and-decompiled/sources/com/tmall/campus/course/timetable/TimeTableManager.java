package com.tmall.campus.course.timetable;

import com.alibaba.fastjson.JSON;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.qrcode.result.Result;
import com.tmall.campus.course.R$string;
import com.tmall.campus.p1499ui.util.Resource;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TimeTableManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0002J:\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\bJ8\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bJ@\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bJ\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J.\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableManager;", "", "()V", "checkTimeConflictWithNextPeriod", "", "currentPeriod", "Lcom/tmall/campus/course/timetable/TimeTableConstants$PeriodType;", "newCourseCount", "", "classDuration", "breakDuration", "morningCount", "afternoonCount", "createScheduleForPeriod", "", "Lcom/tmall/campus/course/timetable/CourseTimeTableItem;", "periodType", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "startSection", "generateTimeTableJson", "", "morningList", "afternoonList", "eveningList", "getNextPeriodStartTime", "validateTimeTableConfig", "Lcom/tmall/campus/course/timetable/TimeTableManager$ValidationResult;", "eveningCount", "ValidationResult", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class TimeTableManager {

    /* JADX INFO: compiled from: TimeTableManager.kt */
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

    @NotNull
    public final List<CourseTimeTableItem> createScheduleForPeriod(@NotNull TimeTableConstants$PeriodType periodType, int count, int startSection, int classDuration, int breakDuration) {
        Intrinsics.checkNotNullParameter(periodType, "periodType");
        int i = WhenMappings.$EnumSwitchMapping$0[periodType.ordinal()];
        if (i == 1) {
            return CourseTimeTableItem.INSTANCE.createMorningSchedule(count, classDuration, breakDuration);
        }
        if (i == 2) {
            return CourseTimeTableItem.INSTANCE.createAfternoonSchedule(count, startSection, classDuration, breakDuration);
        }
        if (i == 3) {
            return CourseTimeTableItem.INSTANCE.createEveningSchedule(count, startSection, classDuration, breakDuration);
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final ValidationResult validateTimeTableConfig(int morningCount, int afternoonCount, int eveningCount, int classDuration, int breakDuration) {
        if (morningCount + afternoonCount + eveningCount > 14) {
            return new ValidationResult.Error(Resource.getString(R$string.max_class_count_per_day));
        }
        if (morningCount > 10) {
            return new ValidationResult.Error(Resource.getString(R$string.morning_class_count_max_format, "10"));
        }
        if (afternoonCount > 10) {
            return new ValidationResult.Error(Resource.getString(R$string.afternoon_class_count_max_format, "10"));
        }
        if (eveningCount > 10) {
            return new ValidationResult.Error(Resource.getString(R$string.evening_class_count_max_format, "10"));
        }
        if (classDuration < 10) {
            return new ValidationResult.Error(Resource.getString(R$string.class_duration_minimum_format, "10"));
        }
        if (breakDuration < 0) {
            return new ValidationResult.Error(Resource.getString(R$string.break_duration_negative));
        }
        return ValidationResult.Success.INSTANCE;
    }

    public final boolean checkTimeConflictWithNextPeriod(@NotNull TimeTableConstants$PeriodType currentPeriod, int newCourseCount, int classDuration, int breakDuration, int morningCount, int afternoonCount) {
        Intrinsics.checkNotNullParameter(currentPeriod, "currentPeriod");
        String nextPeriodStartTime = getNextPeriodStartTime(currentPeriod);
        if (nextPeriodStartTime == null) {
            return false;
        }
        TimeTableUtils timeTableUtils = TimeTableUtils.INSTANCE;
        int iTimeToMinutes = timeTableUtils.timeToMinutes(nextPeriodStartTime);
        CourseTimeTableItem courseTimeTableItem = (CourseTimeTableItem) CollectionsKt___CollectionsKt.lastOrNull((List) createScheduleForPeriod(currentPeriod, newCourseCount, timeTableUtils.calculateStartSection(currentPeriod, morningCount, afternoonCount), classDuration, breakDuration));
        return courseTimeTableItem != null && timeTableUtils.timeToMinutes(courseTimeTableItem.getEndTime()) > iTimeToMinutes;
    }

    public final String getNextPeriodStartTime(TimeTableConstants$PeriodType currentPeriod) {
        int i = WhenMappings.$EnumSwitchMapping$0[currentPeriod.ordinal()];
        if (i == 1) {
            return TimeTableUtils.INSTANCE.getPeriodStartTime(TimeTableConstants$PeriodType.AFTERNOON);
        }
        if (i == 2) {
            return TimeTableUtils.INSTANCE.getPeriodStartTime(TimeTableConstants$PeriodType.EVENING);
        }
        if (i == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final String generateTimeTableJson(@NotNull List<CourseTimeTableItem> morningList, @NotNull List<CourseTimeTableItem> afternoonList, @NotNull List<CourseTimeTableItem> eveningList, int classDuration, int breakDuration) {
        Intrinsics.checkNotNullParameter(morningList, "morningList");
        Intrinsics.checkNotNullParameter(afternoonList, "afternoonList");
        Intrinsics.checkNotNullParameter(eveningList, "eveningList");
        String jSONString = JSON.toJSONString(new CourseTimeTableWrapper(morningList, afternoonList, eveningList, Integer.valueOf(classDuration), Integer.valueOf(breakDuration)));
        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
        return jSONString;
    }

    /* JADX INFO: compiled from: TimeTableManager.kt */
    @Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableManager$ValidationResult;", "", "()V", AtomString.ATOM_Error, Result.MSG_SUCCESS, "Lcom/tmall/campus/course/timetable/TimeTableManager$ValidationResult$Error;", "Lcom/tmall/campus/course/timetable/TimeTableManager$ValidationResult$Success;", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static abstract class ValidationResult {
        public /* synthetic */ ValidationResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: TimeTableManager.kt */
        @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableManager$ValidationResult$Success;", "Lcom/tmall/campus/course/timetable/TimeTableManager$ValidationResult;", "()V", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final class Success extends ValidationResult {

            @NotNull
            public static final Success INSTANCE = new Success();

            public Success() {
                super(null);
            }
        }

        public ValidationResult() {
        }

        /* JADX INFO: compiled from: TimeTableManager.kt */
        @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableManager$ValidationResult$Error;", "Lcom/tmall/campus/course/timetable/TimeTableManager$ValidationResult;", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "message", "Ljava/lang/String;", "getMessage", "<init>", "(Ljava/lang/String;)V", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
        public static final /* data */ class Error extends ValidationResult {

            @NotNull
            public final String message;

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.areEqual(this.message, ((Error) other).message);
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(message=" + this.message + DinamicTokenizer.TokenRPR;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }
        }
    }
}
