package com.tmall.campus.course.timetable;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.course.R$string;
import com.tmall.campus.course.edit.CourseApiService;
import com.tmall.campus.course.timetable.TimeTableManager;
import com.tmall.campus.course.timetable.TimeTableUtils;
import com.tmall.campus.p1499ui.util.Resource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TimeTableSettingViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001SB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010'\u001a\u00020(H\u0002J\u000e\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020+J\b\u0010,\u001a\u00020(H\u0002J\b\u0010-\u001a\u00020(H\u0002JD\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010*\u001a\u00020+H\u0002J6\u00102\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010*\u001a\u00020+2\u0006\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0002J\b\u00105\u001a\u00020\u0018H\u0002J\b\u00106\u001a\u00020\u001eH\u0002J\b\u00107\u001a\u00020(H\u0002J\u000e\u00108\u001a\u00020(2\u0006\u0010*\u001a\u00020+J\b\u00109\u001a\u00020(H\u0002J\b\u0010:\u001a\u00020(H\u0002J\u0006\u0010;\u001a\u00020\u001eJ\u000e\u0010<\u001a\u00020(2\u0006\u0010=\u001a\u00020>J\b\u0010?\u001a\u00020(H\u0002J\b\u0010@\u001a\u00020(H\u0002J\u0006\u0010A\u001a\u00020(J\b\u0010B\u001a\u00020(H\u0002J\u000e\u0010C\u001a\u00020(2\u0006\u0010D\u001a\u00020\u0005J\u000e\u0010E\u001a\u00020(2\u0006\u0010D\u001a\u00020\u0005J \u0010F\u001a\u00020(2\u0006\u0010*\u001a\u00020+2\u0006\u0010G\u001a\u00020\u00052\u0006\u0010H\u001a\u00020\nH\u0002JD\u0010I\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010*\u001a\u00020+2\u0006\u0010J\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J.\u0010K\u001a\u00020(2\u0006\u0010L\u001a\u00020\n2\u0006\u0010M\u001a\u00020#2\u0006\u0010N\u001a\u00020#2\u0006\u0010O\u001a\u00020#2\u0006\u0010G\u001a\u00020\u0005J\u0018\u0010P\u001a\u00020Q2\u0006\u0010*\u001a\u00020+2\u0006\u0010R\u001a\u00020\u0005H\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0016\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0007R\u001d\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0007R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0007R\u001d\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0007R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0007R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020#0\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0007¨\u0006T"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableSettingViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "afternoonClassCount", "Landroidx/lifecycle/MutableLiveData;", "", "getAfternoonClassCount", "()Landroidx/lifecycle/MutableLiveData;", "afternoonScheduleList", "", "Lcom/tmall/campus/course/timetable/CourseTimeTableItem;", "getAfternoonScheduleList", "breakDuration", "getBreakDuration", "classDuration", "getClassDuration", "courseApiService", "Lcom/tmall/campus/course/edit/CourseApiService;", "kotlin.jvm.PlatformType", "eveningClassCount", "getEveningClassCount", "eveningScheduleList", "getEveningScheduleList", "initialSnapshot", "Lcom/tmall/campus/course/timetable/TimeTableSettingViewModel$TimeTableSnapshot;", "morningClassCount", "getMorningClassCount", "morningScheduleList", "getMorningScheduleList", "saveResult", "", "getSaveResult", "timeTableManager", "Lcom/tmall/campus/course/timetable/TimeTableManager;", "timeTableName", "", "getTimeTableName", "toastMessage", "getToastMessage", "decreaseAfternoonClassCount", "", "decreaseClassCount", "periodType", "Lcom/tmall/campus/course/timetable/TimeTableConstants$PeriodType;", "decreaseEveningClassCount", "decreaseMorningClassCount", "generateNewCoursesBasedOnPrevious", "currentList", "newItemsCount", "newStartSection", "generateScheduleList", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "startSection", "getCurrentSnapshot", "hasTimeTableChanged", "increaseAfternoonClassCount", "increaseClassCount", "increaseEveningClassCount", "increaseMorningClassCount", "isTimeTableChanged", "loadTimeTableFromData", "timeTableWrapper", "Lcom/tmall/campus/course/timetable/CourseTimeTableWrapper;", "recordInitialSnapshot", "regenerateAllScheduleLists", "saveTimeTableSettings", "updateAllScheduleLists", "updateBreakDuration", "duration", "updateClassDuration", "updateScheduleListItem", "position", "updatedItem", "updateScheduleListWithPreservedTimes", "targetCount", "updateScheduleTime", "item", "startTime", "endTime", TypedValues.CycleType.S_WAVE_PERIOD, "validateClassCountChange", "Lcom/tmall/campus/course/timetable/TimeTableManager$ValidationResult;", "newCount", "TimeTableSnapshot", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class TimeTableSettingViewModel extends ViewModel {

    @Nullable
    public TimeTableSnapshot initialSnapshot;
    public final CourseApiService courseApiService = (CourseApiService) APICenter.get().create(CourseApiService.class);

    @NotNull
    public final TimeTableManager timeTableManager = new TimeTableManager();

    @NotNull
    public final MutableLiveData<String> timeTableName = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<Integer> classDuration = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<Integer> breakDuration = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<Integer> morningClassCount = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<Integer> afternoonClassCount = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<Integer> eveningClassCount = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<List<CourseTimeTableItem>> morningScheduleList = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<List<CourseTimeTableItem>> afternoonScheduleList = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<List<CourseTimeTableItem>> eveningScheduleList = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<String> toastMessage = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<Boolean> saveResult = new MutableLiveData<>();

    /* JADX INFO: compiled from: TimeTableSettingViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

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
            int[] iArr2 = new int[TimeTableUtils.TimeValidationResult.values().length];
            try {
                iArr2[TimeTableUtils.TimeValidationResult.END_TIME_NOT_LATER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[TimeTableUtils.TimeValidationResult.DURATION_TOO_SHORT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @NotNull
    public final MutableLiveData<String> getTimeTableName() {
        return this.timeTableName;
    }

    @NotNull
    public final MutableLiveData<Integer> getClassDuration() {
        return this.classDuration;
    }

    @NotNull
    public final MutableLiveData<Integer> getBreakDuration() {
        return this.breakDuration;
    }

    @NotNull
    public final MutableLiveData<Integer> getMorningClassCount() {
        return this.morningClassCount;
    }

    @NotNull
    public final MutableLiveData<Integer> getAfternoonClassCount() {
        return this.afternoonClassCount;
    }

    @NotNull
    public final MutableLiveData<Integer> getEveningClassCount() {
        return this.eveningClassCount;
    }

    @NotNull
    public final MutableLiveData<List<CourseTimeTableItem>> getMorningScheduleList() {
        return this.morningScheduleList;
    }

    @NotNull
    public final MutableLiveData<List<CourseTimeTableItem>> getAfternoonScheduleList() {
        return this.afternoonScheduleList;
    }

    @NotNull
    public final MutableLiveData<List<CourseTimeTableItem>> getEveningScheduleList() {
        return this.eveningScheduleList;
    }

    @NotNull
    public final MutableLiveData<String> getToastMessage() {
        return this.toastMessage;
    }

    @NotNull
    public final MutableLiveData<Boolean> getSaveResult() {
        return this.saveResult;
    }

    /* JADX INFO: compiled from: TimeTableSettingViewModel.kt */
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b!\u0010\"J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0007R\u0017\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0007R\u0017\u0010\u0011\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0013\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0007R\u0017\u0010\u0015\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0007R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableSettingViewModel$TimeTableSnapshot;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "classDuration", "I", "getClassDuration", "breakDuration", "getBreakDuration", "morningClassCount", "getMorningClassCount", "afternoonClassCount", "getAfternoonClassCount", "eveningClassCount", "getEveningClassCount", "", "Lcom/tmall/campus/course/timetable/CourseTimeTableItem;", "morningScheduleList", "Ljava/util/List;", "getMorningScheduleList", "()Ljava/util/List;", "afternoonScheduleList", "getAfternoonScheduleList", "eveningScheduleList", "getEveningScheduleList", "<init>", "(IIIIILjava/util/List;Ljava/util/List;Ljava/util/List;)V", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final /* data */ class TimeTableSnapshot {
        public final int afternoonClassCount;

        @NotNull
        public final List<CourseTimeTableItem> afternoonScheduleList;
        public final int breakDuration;
        public final int classDuration;
        public final int eveningClassCount;

        @NotNull
        public final List<CourseTimeTableItem> eveningScheduleList;
        public final int morningClassCount;

        @NotNull
        public final List<CourseTimeTableItem> morningScheduleList;

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimeTableSnapshot)) {
                return false;
            }
            TimeTableSnapshot timeTableSnapshot = (TimeTableSnapshot) other;
            return this.classDuration == timeTableSnapshot.classDuration && this.breakDuration == timeTableSnapshot.breakDuration && this.morningClassCount == timeTableSnapshot.morningClassCount && this.afternoonClassCount == timeTableSnapshot.afternoonClassCount && this.eveningClassCount == timeTableSnapshot.eveningClassCount && Intrinsics.areEqual(this.morningScheduleList, timeTableSnapshot.morningScheduleList) && Intrinsics.areEqual(this.afternoonScheduleList, timeTableSnapshot.afternoonScheduleList) && Intrinsics.areEqual(this.eveningScheduleList, timeTableSnapshot.eveningScheduleList);
        }

        public int hashCode() {
            return (((((((((((((Integer.hashCode(this.classDuration) * 31) + Integer.hashCode(this.breakDuration)) * 31) + Integer.hashCode(this.morningClassCount)) * 31) + Integer.hashCode(this.afternoonClassCount)) * 31) + Integer.hashCode(this.eveningClassCount)) * 31) + this.morningScheduleList.hashCode()) * 31) + this.afternoonScheduleList.hashCode()) * 31) + this.eveningScheduleList.hashCode();
        }

        @NotNull
        public String toString() {
            return "TimeTableSnapshot(classDuration=" + this.classDuration + ", breakDuration=" + this.breakDuration + ", morningClassCount=" + this.morningClassCount + ", afternoonClassCount=" + this.afternoonClassCount + ", eveningClassCount=" + this.eveningClassCount + ", morningScheduleList=" + this.morningScheduleList + ", afternoonScheduleList=" + this.afternoonScheduleList + ", eveningScheduleList=" + this.eveningScheduleList + DinamicTokenizer.TokenRPR;
        }

        public TimeTableSnapshot(int i, int i2, int i3, int i4, int i5, @NotNull List<CourseTimeTableItem> morningScheduleList, @NotNull List<CourseTimeTableItem> afternoonScheduleList, @NotNull List<CourseTimeTableItem> eveningScheduleList) {
            Intrinsics.checkNotNullParameter(morningScheduleList, "morningScheduleList");
            Intrinsics.checkNotNullParameter(afternoonScheduleList, "afternoonScheduleList");
            Intrinsics.checkNotNullParameter(eveningScheduleList, "eveningScheduleList");
            this.classDuration = i;
            this.breakDuration = i2;
            this.morningClassCount = i3;
            this.afternoonClassCount = i4;
            this.eveningClassCount = i5;
            this.morningScheduleList = morningScheduleList;
            this.afternoonScheduleList = afternoonScheduleList;
            this.eveningScheduleList = eveningScheduleList;
        }
    }

    public final void loadTimeTableFromData(@NotNull CourseTimeTableWrapper timeTableWrapper) {
        Intrinsics.checkNotNullParameter(timeTableWrapper, "timeTableWrapper");
        try {
            MutableLiveData<Integer> mutableLiveData = this.classDuration;
            int sectionDuration = timeTableWrapper.getSectionDuration();
            if (sectionDuration == null) {
                sectionDuration = 45;
            }
            mutableLiveData.setValue(sectionDuration);
            MutableLiveData<Integer> mutableLiveData2 = this.breakDuration;
            int breakDuration = timeTableWrapper.getBreakDuration();
            if (breakDuration == null) {
                breakDuration = 15;
            }
            mutableLiveData2.setValue(breakDuration);
            MutableLiveData<Integer> mutableLiveData3 = this.morningClassCount;
            List<CourseTimeTableItem> morningList = timeTableWrapper.getMorningList();
            mutableLiveData3.setValue(morningList != null ? Integer.valueOf(morningList.size()) : 0);
            MutableLiveData<Integer> mutableLiveData4 = this.afternoonClassCount;
            List<CourseTimeTableItem> afternoonList = timeTableWrapper.getAfternoonList();
            mutableLiveData4.setValue(afternoonList != null ? Integer.valueOf(afternoonList.size()) : 0);
            MutableLiveData<Integer> mutableLiveData5 = this.eveningClassCount;
            List<CourseTimeTableItem> eveningList = timeTableWrapper.getEveningList();
            mutableLiveData5.setValue(eveningList != null ? Integer.valueOf(eveningList.size()) : 0);
            MutableLiveData<List<CourseTimeTableItem>> mutableLiveData6 = this.morningScheduleList;
            List<CourseTimeTableItem> morningList2 = timeTableWrapper.getMorningList();
            if (morningList2 == null) {
                morningList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            mutableLiveData6.setValue(morningList2);
            MutableLiveData<List<CourseTimeTableItem>> mutableLiveData7 = this.afternoonScheduleList;
            List<CourseTimeTableItem> afternoonList2 = timeTableWrapper.getAfternoonList();
            if (afternoonList2 == null) {
                afternoonList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            mutableLiveData7.setValue(afternoonList2);
            MutableLiveData<List<CourseTimeTableItem>> mutableLiveData8 = this.eveningScheduleList;
            List<CourseTimeTableItem> eveningList2 = timeTableWrapper.getEveningList();
            if (eveningList2 == null) {
                eveningList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            mutableLiveData8.setValue(eveningList2);
            recordInitialSnapshot();
        } catch (Exception unused) {
            this.toastMessage.setValue(Resource.getString(R$string.load_time_table_data_failed));
        }
    }

    public final void recordInitialSnapshot() {
        List listEmptyList;
        List listEmptyList2;
        List listEmptyList3;
        Integer value = this.classDuration.getValue();
        if (value == null) {
            value = 45;
        }
        int iIntValue = value.intValue();
        Integer value2 = this.breakDuration.getValue();
        if (value2 == null) {
            value2 = 15;
        }
        int iIntValue2 = value2.intValue();
        Integer value3 = this.morningClassCount.getValue();
        if (value3 == null) {
            value3 = 0;
        }
        int iIntValue3 = value3.intValue();
        Integer value4 = this.afternoonClassCount.getValue();
        if (value4 == null) {
            value4 = 0;
        }
        int iIntValue4 = value4.intValue();
        Integer value5 = this.eveningClassCount.getValue();
        if (value5 == null) {
            value5 = 0;
        }
        int iIntValue5 = value5.intValue();
        List<CourseTimeTableItem> value6 = this.morningScheduleList.getValue();
        if (value6 == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(value6)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List list = listEmptyList;
        List<CourseTimeTableItem> value7 = this.afternoonScheduleList.getValue();
        if (value7 == null || (listEmptyList2 = CollectionsKt___CollectionsKt.toList(value7)) == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        List list2 = listEmptyList2;
        List<CourseTimeTableItem> value8 = this.eveningScheduleList.getValue();
        if (value8 == null || (listEmptyList3 = CollectionsKt___CollectionsKt.toList(value8)) == null) {
            listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
        }
        this.initialSnapshot = new TimeTableSnapshot(iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5, list, list2, listEmptyList3);
    }

    public final boolean hasTimeTableChanged() {
        return !Intrinsics.areEqual(this.initialSnapshot, getCurrentSnapshot());
    }

    public final TimeTableSnapshot getCurrentSnapshot() {
        List listEmptyList;
        List listEmptyList2;
        List listEmptyList3;
        Integer value = this.classDuration.getValue();
        if (value == null) {
            value = 45;
        }
        int iIntValue = value.intValue();
        Integer value2 = this.breakDuration.getValue();
        if (value2 == null) {
            value2 = 15;
        }
        int iIntValue2 = value2.intValue();
        Integer value3 = this.morningClassCount.getValue();
        if (value3 == null) {
            value3 = 0;
        }
        int iIntValue3 = value3.intValue();
        Integer value4 = this.afternoonClassCount.getValue();
        if (value4 == null) {
            value4 = 0;
        }
        int iIntValue4 = value4.intValue();
        Integer value5 = this.eveningClassCount.getValue();
        if (value5 == null) {
            value5 = 0;
        }
        int iIntValue5 = value5.intValue();
        List<CourseTimeTableItem> value6 = this.morningScheduleList.getValue();
        if (value6 == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(value6)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List list = listEmptyList;
        List<CourseTimeTableItem> value7 = this.afternoonScheduleList.getValue();
        if (value7 == null || (listEmptyList2 = CollectionsKt___CollectionsKt.toList(value7)) == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        List list2 = listEmptyList2;
        List<CourseTimeTableItem> value8 = this.eveningScheduleList.getValue();
        if (value8 == null || (listEmptyList3 = CollectionsKt___CollectionsKt.toList(value8)) == null) {
            listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
        }
        return new TimeTableSnapshot(iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5, list, list2, listEmptyList3);
    }

    public final boolean isTimeTableChanged() {
        return hasTimeTableChanged();
    }

    public final void updateClassDuration(int duration) {
        if (duration > 0) {
            this.classDuration.setValue(Integer.valueOf(duration));
            regenerateAllScheduleLists();
        }
    }

    public final void updateBreakDuration(int duration) {
        if (duration > 0) {
            this.breakDuration.setValue(Integer.valueOf(duration));
            regenerateAllScheduleLists();
        }
    }

    public final void increaseClassCount(@NotNull TimeTableConstants$PeriodType periodType) {
        Intrinsics.checkNotNullParameter(periodType, "periodType");
        int i = WhenMappings.$EnumSwitchMapping$0[periodType.ordinal()];
        if (i == 1) {
            increaseMorningClassCount();
        } else if (i == 2) {
            increaseAfternoonClassCount();
        } else {
            if (i != 3) {
                return;
            }
            increaseEveningClassCount();
        }
    }

    public final void decreaseClassCount(@NotNull TimeTableConstants$PeriodType periodType) {
        Intrinsics.checkNotNullParameter(periodType, "periodType");
        int i = WhenMappings.$EnumSwitchMapping$0[periodType.ordinal()];
        if (i == 1) {
            decreaseMorningClassCount();
        } else if (i == 2) {
            decreaseAfternoonClassCount();
        } else {
            if (i != 3) {
                return;
            }
            decreaseEveningClassCount();
        }
    }

    public final void increaseMorningClassCount() {
        Integer value = this.morningClassCount.getValue();
        if (value == null) {
            value = 0;
        }
        int iIntValue = value.intValue() + 1;
        TimeTableManager.ValidationResult validationResultValidateClassCountChange = validateClassCountChange(TimeTableConstants$PeriodType.MORNING, iIntValue);
        if (validationResultValidateClassCountChange instanceof TimeTableManager.ValidationResult.Error) {
            this.toastMessage.setValue(((TimeTableManager.ValidationResult.Error) validationResultValidateClassCountChange).getMessage());
        } else {
            this.morningClassCount.setValue(Integer.valueOf(iIntValue));
            updateAllScheduleLists();
        }
    }

    public final void increaseAfternoonClassCount() {
        Integer value = this.afternoonClassCount.getValue();
        if (value == null) {
            value = 0;
        }
        int iIntValue = value.intValue() + 1;
        TimeTableManager.ValidationResult validationResultValidateClassCountChange = validateClassCountChange(TimeTableConstants$PeriodType.AFTERNOON, iIntValue);
        if (validationResultValidateClassCountChange instanceof TimeTableManager.ValidationResult.Error) {
            this.toastMessage.setValue(((TimeTableManager.ValidationResult.Error) validationResultValidateClassCountChange).getMessage());
        } else {
            this.afternoonClassCount.setValue(Integer.valueOf(iIntValue));
            updateAllScheduleLists();
        }
    }

    public final void increaseEveningClassCount() {
        Integer value = this.eveningClassCount.getValue();
        if (value == null) {
            value = 0;
        }
        int iIntValue = value.intValue() + 1;
        TimeTableManager.ValidationResult validationResultValidateClassCountChange = validateClassCountChange(TimeTableConstants$PeriodType.EVENING, iIntValue);
        if (validationResultValidateClassCountChange instanceof TimeTableManager.ValidationResult.Error) {
            this.toastMessage.setValue(((TimeTableManager.ValidationResult.Error) validationResultValidateClassCountChange).getMessage());
        } else {
            this.eveningClassCount.setValue(Integer.valueOf(iIntValue));
            updateAllScheduleLists();
        }
    }

    public final void decreaseMorningClassCount() {
        Integer value = this.morningClassCount.getValue();
        if (value == null) {
            value = 0;
        }
        int iIntValue = value.intValue();
        if (iIntValue > 0) {
            this.morningClassCount.setValue(Integer.valueOf(iIntValue - 1));
            updateAllScheduleLists();
        }
    }

    public final void decreaseAfternoonClassCount() {
        Integer value = this.afternoonClassCount.getValue();
        if (value == null) {
            value = 0;
        }
        int iIntValue = value.intValue();
        if (iIntValue > 0) {
            this.afternoonClassCount.setValue(Integer.valueOf(iIntValue - 1));
            updateAllScheduleLists();
        }
    }

    public final void decreaseEveningClassCount() {
        Integer value = this.eveningClassCount.getValue();
        if (value == null) {
            value = 0;
        }
        int iIntValue = value.intValue();
        if (iIntValue > 0) {
            this.eveningClassCount.setValue(Integer.valueOf(iIntValue - 1));
            updateAllScheduleLists();
        }
    }

    public final TimeTableManager.ValidationResult validateClassCountChange(TimeTableConstants$PeriodType periodType, int newCount) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        if (periodType == TimeTableConstants$PeriodType.MORNING) {
            iIntValue = newCount;
        } else {
            Integer value = this.morningClassCount.getValue();
            if (value == null) {
                value = num;
            }
            iIntValue = value.intValue();
        }
        if (periodType == TimeTableConstants$PeriodType.AFTERNOON) {
            iIntValue2 = newCount;
        } else {
            Integer value2 = this.afternoonClassCount.getValue();
            if (value2 == null) {
                value2 = num;
            }
            iIntValue2 = value2.intValue();
        }
        if (periodType == TimeTableConstants$PeriodType.EVENING) {
            iIntValue3 = newCount;
        } else {
            Integer value3 = this.eveningClassCount.getValue();
            iIntValue3 = (value3 != null ? value3 : 0).intValue();
        }
        Integer value4 = this.classDuration.getValue();
        if (value4 == null) {
            value4 = 45;
        }
        int iIntValue4 = value4.intValue();
        Integer value5 = this.breakDuration.getValue();
        if (value5 == null) {
            value5 = 15;
        }
        int iIntValue5 = value5.intValue();
        TimeTableManager.ValidationResult validationResultValidateTimeTableConfig = this.timeTableManager.validateTimeTableConfig(iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5);
        if (validationResultValidateTimeTableConfig instanceof TimeTableManager.ValidationResult.Error) {
            return validationResultValidateTimeTableConfig;
        }
        if (this.timeTableManager.checkTimeConflictWithNextPeriod(periodType, newCount, iIntValue4, iIntValue5, iIntValue, iIntValue2)) {
            return new TimeTableManager.ValidationResult.Error(Resource.getString(R$string.course_time_conflict_with_next_period));
        }
        return TimeTableManager.ValidationResult.Success.INSTANCE;
    }

    public final void updateAllScheduleLists() {
        Integer value = this.classDuration.getValue();
        if (value == null) {
            value = 45;
        }
        int iIntValue = value.intValue();
        Integer value2 = this.breakDuration.getValue();
        if (value2 == null) {
            value2 = 15;
        }
        int iIntValue2 = value2.intValue();
        Integer value3 = this.morningClassCount.getValue();
        if (value3 == null) {
            value3 = 0;
        }
        int iIntValue3 = value3.intValue();
        Integer value4 = this.afternoonClassCount.getValue();
        if (value4 == null) {
            value4 = 0;
        }
        int iIntValue4 = value4.intValue();
        Integer value5 = this.eveningClassCount.getValue();
        if (value5 == null) {
            value5 = 0;
        }
        int iIntValue5 = value5.intValue();
        MutableLiveData<List<CourseTimeTableItem>> mutableLiveData = this.morningScheduleList;
        TimeTableConstants$PeriodType timeTableConstants$PeriodType = TimeTableConstants$PeriodType.MORNING;
        List<CourseTimeTableItem> value6 = mutableLiveData.getValue();
        if (value6 == null) {
            value6 = CollectionsKt__CollectionsKt.emptyList();
        }
        mutableLiveData.setValue(updateScheduleListWithPreservedTimes(timeTableConstants$PeriodType, iIntValue3, 1, iIntValue, iIntValue2, value6));
        int i = iIntValue3 + 1;
        MutableLiveData<List<CourseTimeTableItem>> mutableLiveData2 = this.afternoonScheduleList;
        TimeTableConstants$PeriodType timeTableConstants$PeriodType2 = TimeTableConstants$PeriodType.AFTERNOON;
        List<CourseTimeTableItem> value7 = mutableLiveData2.getValue();
        if (value7 == null) {
            value7 = CollectionsKt__CollectionsKt.emptyList();
        }
        mutableLiveData2.setValue(updateScheduleListWithPreservedTimes(timeTableConstants$PeriodType2, iIntValue4, i, iIntValue, iIntValue2, value7));
        int i2 = iIntValue3 + iIntValue4 + 1;
        MutableLiveData<List<CourseTimeTableItem>> mutableLiveData3 = this.eveningScheduleList;
        TimeTableConstants$PeriodType timeTableConstants$PeriodType3 = TimeTableConstants$PeriodType.EVENING;
        List<CourseTimeTableItem> value8 = mutableLiveData3.getValue();
        if (value8 == null) {
            value8 = CollectionsKt__CollectionsKt.emptyList();
        }
        mutableLiveData3.setValue(updateScheduleListWithPreservedTimes(timeTableConstants$PeriodType3, iIntValue5, i2, iIntValue, iIntValue2, value8));
    }

    public final List<CourseTimeTableItem> updateScheduleListWithPreservedTimes(TimeTableConstants$PeriodType periodType, int targetCount, int startSection, int classDuration, int breakDuration, List<CourseTimeTableItem> currentList) {
        if (targetCount <= 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int iMin = Math.min(targetCount, currentList.size());
        for (int i = 0; i < iMin; i++) {
            arrayList.add(CourseTimeTableItem.copy$default(currentList.get(i), startSection + i, null, null, 6, null));
        }
        if (targetCount > currentList.size()) {
            arrayList.addAll(generateNewCoursesBasedOnPrevious(currentList, targetCount - currentList.size(), startSection + currentList.size(), classDuration, breakDuration, periodType));
        }
        return arrayList;
    }

    public final List<CourseTimeTableItem> generateNewCoursesBasedOnPrevious(List<CourseTimeTableItem> currentList, int newItemsCount, int newStartSection, int classDuration, int breakDuration, TimeTableConstants$PeriodType periodType) {
        String periodStartTime;
        ArrayList arrayList = new ArrayList();
        if (!currentList.isEmpty()) {
            CourseTimeTableItem courseTimeTableItem = (CourseTimeTableItem) CollectionsKt___CollectionsKt.last((List) currentList);
            TimeTableUtils timeTableUtils = TimeTableUtils.INSTANCE;
            periodStartTime = timeTableUtils.minutesToTime(timeTableUtils.timeToMinutes(courseTimeTableItem.getEndTime()) + breakDuration);
        } else {
            periodStartTime = TimeTableUtils.INSTANCE.getPeriodStartTime(periodType);
        }
        for (int i = 0; i < newItemsCount; i++) {
            TimeTableUtils timeTableUtils2 = TimeTableUtils.INSTANCE;
            String strCalculateEndTime = timeTableUtils2.calculateEndTime(periodStartTime, classDuration);
            arrayList.add(new CourseTimeTableItem(newStartSection + i, periodStartTime, strCalculateEndTime));
            if (i < newItemsCount - 1) {
                periodStartTime = timeTableUtils2.minutesToTime(timeTableUtils2.timeToMinutes(strCalculateEndTime) + breakDuration);
            }
        }
        return arrayList;
    }

    public final void updateScheduleTime(@NotNull CourseTimeTableItem item, @NotNull String startTime, @NotNull String endTime, @NotNull String period, int position) {
        String string;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(period, "period");
        TimeTableUtils.TimeValidationResult timeValidationResultValidateTimeRange$default = TimeTableUtils.validateTimeRange$default(TimeTableUtils.INSTANCE, startTime, endTime, 0, 4, null);
        if (timeValidationResultValidateTimeRange$default != TimeTableUtils.TimeValidationResult.VALID) {
            int i = WhenMappings.$EnumSwitchMapping$1[timeValidationResultValidateTimeRange$default.ordinal()];
            if (i == 1) {
                string = Resource.getString(R$string.end_time_must_be_later);
            } else if (i == 2) {
                string = Resource.getString(R$string.class_duration_minimum_format, "10");
            } else {
                string = Resource.getString(R$string.time_setting_unreasonable);
            }
            this.toastMessage.setValue(string);
            return;
        }
        CourseTimeTableItem courseTimeTableItemCopy$default = CourseTimeTableItem.copy$default(item, 0, startTime, endTime, 1, null);
        TimeTableConstants$PeriodType timeTableConstants$PeriodTypeFromDisplayName = TimeTableConstants$PeriodType.INSTANCE.fromDisplayName(period);
        if (timeTableConstants$PeriodTypeFromDisplayName != null) {
            updateScheduleListItem(timeTableConstants$PeriodTypeFromDisplayName, position, courseTimeTableItemCopy$default);
            this.toastMessage.setValue(Resource.getString(R$string.course_time_updated_format, String.valueOf(item.getSectionNO()), startTime, endTime));
        }
    }

    public final void updateScheduleListItem(TimeTableConstants$PeriodType periodType, int position, CourseTimeTableItem updatedItem) {
        List<CourseTimeTableItem> arrayList;
        List<CourseTimeTableItem> arrayList2;
        List<CourseTimeTableItem> arrayList3;
        int i = WhenMappings.$EnumSwitchMapping$0[periodType.ordinal()];
        if (i == 1) {
            List<CourseTimeTableItem> value = this.morningScheduleList.getValue();
            if (value == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) value)) == null) {
                arrayList = new ArrayList<>();
            }
            if (position < arrayList.size()) {
                arrayList.set(position, updatedItem);
                this.morningScheduleList.setValue(arrayList);
                return;
            }
            return;
        }
        if (i == 2) {
            List<CourseTimeTableItem> value2 = this.afternoonScheduleList.getValue();
            if (value2 == null || (arrayList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) value2)) == null) {
                arrayList2 = new ArrayList<>();
            }
            if (position < arrayList2.size()) {
                arrayList2.set(position, updatedItem);
                this.afternoonScheduleList.setValue(arrayList2);
                return;
            }
            return;
        }
        if (i != 3) {
            return;
        }
        List<CourseTimeTableItem> value3 = this.eveningScheduleList.getValue();
        if (value3 == null || (arrayList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) value3)) == null) {
            arrayList3 = new ArrayList<>();
        }
        if (position < arrayList3.size()) {
            arrayList3.set(position, updatedItem);
            this.eveningScheduleList.setValue(arrayList3);
        }
    }

    public final void regenerateAllScheduleLists() {
        Integer value = this.classDuration.getValue();
        if (value == null) {
            value = 45;
        }
        int iIntValue = value.intValue();
        Integer value2 = this.breakDuration.getValue();
        if (value2 == null) {
            value2 = 15;
        }
        int iIntValue2 = value2.intValue();
        Integer value3 = this.morningClassCount.getValue();
        if (value3 == null) {
            value3 = 0;
        }
        int iIntValue3 = value3.intValue();
        Integer value4 = this.afternoonClassCount.getValue();
        if (value4 == null) {
            value4 = 0;
        }
        int iIntValue4 = value4.intValue();
        Integer value5 = this.eveningClassCount.getValue();
        if (value5 == null) {
            value5 = 0;
        }
        int iIntValue5 = value5.intValue();
        this.morningScheduleList.setValue(generateScheduleList(TimeTableConstants$PeriodType.MORNING, iIntValue3, 1, iIntValue, iIntValue2));
        this.afternoonScheduleList.setValue(generateScheduleList(TimeTableConstants$PeriodType.AFTERNOON, iIntValue4, iIntValue3 + 1, iIntValue, iIntValue2));
        this.eveningScheduleList.setValue(generateScheduleList(TimeTableConstants$PeriodType.EVENING, iIntValue5, iIntValue3 + iIntValue4 + 1, iIntValue, iIntValue2));
    }

    public final List<CourseTimeTableItem> generateScheduleList(TimeTableConstants$PeriodType periodType, int count, int startSection, int classDuration, int breakDuration) {
        if (count <= 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        String periodStartTime = TimeTableUtils.INSTANCE.getPeriodStartTime(periodType);
        for (int i = 0; i < count; i++) {
            TimeTableUtils timeTableUtils = TimeTableUtils.INSTANCE;
            String strCalculateEndTime = timeTableUtils.calculateEndTime(periodStartTime, classDuration);
            arrayList.add(new CourseTimeTableItem(startSection + i, periodStartTime, strCalculateEndTime));
            if (i < count - 1) {
                periodStartTime = timeTableUtils.minutesToTime(timeTableUtils.timeToMinutes(strCalculateEndTime) + breakDuration);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: com.tmall.campus.course.timetable.TimeTableSettingViewModel$saveTimeTableSettings$1 */
    /* JADX INFO: compiled from: TimeTableSettingViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.course.timetable.TimeTableSettingViewModel$saveTimeTableSettings$1", m86453f = "TimeTableSettingViewModel.kt", m86454i = {}, m86455l = {583}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C221951 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C221951(Continuation<? super C221951> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return TimeTableSettingViewModel.this.new C221951(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C221951) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String string;
            CourseApiService.TimeTableSetResult timeTableSetResult;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (TimeTableSettingViewModel.this.hasTimeTableChanged()) {
                        TimeTableManager timeTableManager = TimeTableSettingViewModel.this.timeTableManager;
                        List<CourseTimeTableItem> value = TimeTableSettingViewModel.this.getMorningScheduleList().getValue();
                        if (value == null) {
                            value = CollectionsKt__CollectionsKt.emptyList();
                        }
                        List<CourseTimeTableItem> list = value;
                        List<CourseTimeTableItem> value2 = TimeTableSettingViewModel.this.getAfternoonScheduleList().getValue();
                        if (value2 == null) {
                            value2 = CollectionsKt__CollectionsKt.emptyList();
                        }
                        List<CourseTimeTableItem> list2 = value2;
                        List<CourseTimeTableItem> value3 = TimeTableSettingViewModel.this.getEveningScheduleList().getValue();
                        if (value3 == null) {
                            value3 = CollectionsKt__CollectionsKt.emptyList();
                        }
                        List<CourseTimeTableItem> list3 = value3;
                        Integer value4 = TimeTableSettingViewModel.this.getClassDuration().getValue();
                        if (value4 == null) {
                            value4 = Boxing.boxInt(45);
                        }
                        int iIntValue = value4.intValue();
                        Integer value5 = TimeTableSettingViewModel.this.getBreakDuration().getValue();
                        if (value5 == null) {
                            value5 = Boxing.boxInt(15);
                        }
                        String strGenerateTimeTableJson = timeTableManager.generateTimeTableJson(list, list2, list3, iIntValue, value5.intValue());
                        CoroutineDispatcher io2 = Dispatchers.getIO();
                        TimeTableSettingViewModel$saveTimeTableSettings$1$response$1 timeTableSettingViewModel$saveTimeTableSettings$1$response$1 = new TimeTableSettingViewModel$saveTimeTableSettings$1$response$1(TimeTableSettingViewModel.this, strGenerateTimeTableJson, null);
                        this.label = 1;
                        obj = BuildersKt.withContext(io2, timeTableSettingViewModel$saveTimeTableSettings$1$response$1, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        TimeTableSettingViewModel.this.getSaveResult().postValue(Boxing.boxBoolean(true));
                        return Unit.INSTANCE;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                BaseResponse baseResponse = (BaseResponse) obj;
                if (baseResponse != null && baseResponse.getIsSuccessful() && (timeTableSetResult = (CourseApiService.TimeTableSetResult) baseResponse.getData()) != null && timeTableSetResult.getSuccess()) {
                    LiveEventBus.send$default(LiveEventBus.INSTANCE, new TimeTableChangeEvent(Resource.getString(R$string.time_table_save_success_message)), false, false, 6, null);
                    TimeTableSettingViewModel.this.recordInitialSnapshot();
                    TimeTableSettingViewModel.this.getSaveResult().postValue(Boxing.boxBoolean(true));
                    TimeTableSettingViewModel.this.getToastMessage().postValue(Resource.getString(R$string.time_table_save_success_message));
                } else {
                    if (baseResponse == null || (string = baseResponse.getMessage()) == null) {
                        string = Resource.getString(R$string.save_time_table_failed_message);
                    }
                    TimeTableSettingViewModel.this.getSaveResult().postValue(Boxing.boxBoolean(false));
                    TimeTableSettingViewModel.this.getToastMessage().postValue(string);
                }
            } catch (Exception unused) {
                TimeTableSettingViewModel.this.getSaveResult().postValue(Boxing.boxBoolean(false));
                TimeTableSettingViewModel.this.getToastMessage().postValue(Resource.getString(R$string.save_time_table_failed_message));
            }
            return Unit.INSTANCE;
        }
    }

    public final void saveTimeTableSettings() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new C221951(null), 2, null);
    }
}
