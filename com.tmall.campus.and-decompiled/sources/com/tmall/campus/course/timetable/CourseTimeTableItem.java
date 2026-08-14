package com.tmall.campus.course.timetable;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseTimeTableItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\u0019\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/CourseTimeTableItem;", "Landroid/os/Parcelable;", "sectionNO", "", "startTime", "", "endTime", "(ILjava/lang/String;Ljava/lang/String;)V", "getEndTime", "()Ljava/lang/String;", "getSectionNO", "()I", "getStartTime", "component1", "component2", "component3", "copy", "describeContents", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CourseTimeTableItem implements Parcelable {

    @NotNull
    private final String endTime;
    private final int sectionNO;

    @NotNull
    private final String startTime;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<CourseTimeTableItem> CREATOR = new Creator();

    /* JADX INFO: compiled from: CourseTimeTableItem.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<CourseTimeTableItem> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final CourseTimeTableItem createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CourseTimeTableItem(parcel.readInt(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final CourseTimeTableItem[] newArray(int i) {
            return new CourseTimeTableItem[i];
        }
    }

    public static /* synthetic */ CourseTimeTableItem copy$default(CourseTimeTableItem courseTimeTableItem, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = courseTimeTableItem.sectionNO;
        }
        if ((i2 & 2) != 0) {
            str = courseTimeTableItem.startTime;
        }
        if ((i2 & 4) != 0) {
            str2 = courseTimeTableItem.endTime;
        }
        return courseTimeTableItem.copy(i, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSectionNO() {
        return this.sectionNO;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStartTime() {
        return this.startTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final CourseTimeTableItem copy(int sectionNO, @NotNull String startTime, @NotNull String endTime) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        return new CourseTimeTableItem(sectionNO, startTime, endTime);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CourseTimeTableItem)) {
            return false;
        }
        CourseTimeTableItem courseTimeTableItem = (CourseTimeTableItem) other;
        return this.sectionNO == courseTimeTableItem.sectionNO && Intrinsics.areEqual(this.startTime, courseTimeTableItem.startTime) && Intrinsics.areEqual(this.endTime, courseTimeTableItem.endTime);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.sectionNO) * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "CourseTimeTableItem(sectionNO=" + this.sectionNO + ", startTime=" + this.startTime + ", endTime=" + this.endTime + DinamicTokenizer.TokenRPR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeInt(this.sectionNO);
        parcel.writeString(this.startTime);
        parcel.writeString(this.endTime);
    }

    public CourseTimeTableItem(int i, @NotNull String startTime, @NotNull String endTime) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        this.sectionNO = i;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public final int getSectionNO() {
        return this.sectionNO;
    }

    @NotNull
    public final String getStartTime() {
        return this.startTime;
    }

    @NotNull
    public final String getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: compiled from: CourseTimeTableItem.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J2\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007J2\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007J(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007J6\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/CourseTimeTableItem$Companion;", "", "()V", "createAfternoonSchedule", "", "Lcom/tmall/campus/course/timetable/CourseTimeTableItem;", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "", "startSection", "classDuration", "breakDuration", "createEveningSchedule", "createMorningSchedule", "createScheduleForPeriod", "periodType", "Lcom/tmall/campus/course/timetable/TimeTableConstants$PeriodType;", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nCourseTimeTableItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CourseTimeTableItem.kt\ncom/tmall/campus/course/timetable/CourseTimeTableItem$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1549#2:107\n1620#2,3:108\n*S KotlinDebug\n*F\n+ 1 CourseTimeTableItem.kt\ncom/tmall/campus/course/timetable/CourseTimeTableItem$Companion\n*L\n87#1:107\n87#1:108,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final List<CourseTimeTableItem> createMorningSchedule(int count, int classDuration, int breakDuration) {
            return createScheduleForPeriod(TimeTableConstants$PeriodType.MORNING, count, 1, classDuration, breakDuration);
        }

        @NotNull
        public final List<CourseTimeTableItem> createAfternoonSchedule(int count, int startSection, int classDuration, int breakDuration) {
            return createScheduleForPeriod(TimeTableConstants$PeriodType.AFTERNOON, count, startSection, classDuration, breakDuration);
        }

        @NotNull
        public final List<CourseTimeTableItem> createEveningSchedule(int count, int startSection, int classDuration, int breakDuration) {
            return createScheduleForPeriod(TimeTableConstants$PeriodType.EVENING, count, startSection, classDuration, breakDuration);
        }

        public final List<CourseTimeTableItem> createScheduleForPeriod(TimeTableConstants$PeriodType periodType, int count, int startSection, int classDuration, int breakDuration) {
            if (count <= 0) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            String periodStartTime = TimeTableUtils.INSTANCE.getPeriodStartTime(periodType);
            IntRange intRangeUntil = RangesKt___RangesKt.until(0, count);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                TimeTableUtils timeTableUtils = TimeTableUtils.INSTANCE;
                String strCalculateEndTime = timeTableUtils.calculateEndTime(periodStartTime, classDuration);
                CourseTimeTableItem courseTimeTableItem = new CourseTimeTableItem(startSection + iNextInt, periodStartTime, strCalculateEndTime);
                if (iNextInt < count - 1) {
                    periodStartTime = timeTableUtils.calculateNextStartTime(strCalculateEndTime, breakDuration);
                }
                arrayList.add(courseTimeTableItem);
            }
            return arrayList;
        }
    }
}
