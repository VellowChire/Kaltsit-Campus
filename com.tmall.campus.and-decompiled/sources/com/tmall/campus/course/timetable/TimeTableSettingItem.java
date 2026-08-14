package com.tmall.campus.course.timetable;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TimeTableSettingItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableSettingItem;", "", "()V", "ScheduleItem", "SectionCountItem", "SettingItem", "SettingType", "SpacerItem", "Lcom/tmall/campus/course/timetable/TimeTableSettingItem$ScheduleItem;", "Lcom/tmall/campus/course/timetable/TimeTableSettingItem$SectionCountItem;", "Lcom/tmall/campus/course/timetable/TimeTableSettingItem$SettingItem;", "Lcom/tmall/campus/course/timetable/TimeTableSettingItem$SpacerItem;", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public abstract class TimeTableSettingItem {
    public /* synthetic */ TimeTableSettingItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public TimeTableSettingItem() {
    }

    /* JADX INFO: compiled from: TimeTableSettingItem.kt */
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000e\u001a\u0004\b\u0011\u0010\u0004R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableSettingItem$SettingItem;", "Lcom/tmall/campus/course/timetable/TimeTableSettingItem;", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "getTitle", "value", "getValue", "Lcom/tmall/campus/course/timetable/TimeTableSettingItem$SettingType;", "type", "Lcom/tmall/campus/course/timetable/TimeTableSettingItem$SettingType;", "getType", "()Lcom/tmall/campus/course/timetable/TimeTableSettingItem$SettingType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/course/timetable/TimeTableSettingItem$SettingType;)V", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final /* data */ class SettingItem extends TimeTableSettingItem {

        @NotNull
        public final String title;

        @NotNull
        public final SettingType type;

        @NotNull
        public final String value;

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SettingItem)) {
                return false;
            }
            SettingItem settingItem = (SettingItem) other;
            return Intrinsics.areEqual(this.title, settingItem.title) && Intrinsics.areEqual(this.value, settingItem.value) && this.type == settingItem.type;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.value.hashCode()) * 31) + this.type.hashCode();
        }

        @NotNull
        public String toString() {
            return "SettingItem(title=" + this.title + ", value=" + this.value + ", type=" + this.type + DinamicTokenizer.TokenRPR;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final SettingType getType() {
            return this.type;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SettingItem(@NotNull String title, @NotNull String value, @NotNull SettingType type) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(type, "type");
            this.title = title;
            this.value = value;
            this.type = type;
        }
    }

    /* JADX INFO: compiled from: TimeTableSettingItem.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u0017\u0010\u0010\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0013\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0014\u0010\u0007R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0004¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableSettingItem$SectionCountItem;", "Lcom/tmall/campus/course/timetable/TimeTableSettingItem;", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "getTitle", RemoteMessageConst.Notification.ICON, "I", "getIcon", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "getCount", TypedValues.CycleType.S_WAVE_PERIOD, "getPeriod", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final /* data */ class SectionCountItem extends TimeTableSettingItem {
        public final int count;
        public final int icon;

        @NotNull
        public final String period;

        @NotNull
        public final String title;

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SectionCountItem)) {
                return false;
            }
            SectionCountItem sectionCountItem = (SectionCountItem) other;
            return Intrinsics.areEqual(this.title, sectionCountItem.title) && this.icon == sectionCountItem.icon && this.count == sectionCountItem.count && Intrinsics.areEqual(this.period, sectionCountItem.period);
        }

        public int hashCode() {
            return (((((this.title.hashCode() * 31) + Integer.hashCode(this.icon)) * 31) + Integer.hashCode(this.count)) * 31) + this.period.hashCode();
        }

        @NotNull
        public String toString() {
            return "SectionCountItem(title=" + this.title + ", icon=" + this.icon + ", count=" + this.count + ", period=" + this.period + DinamicTokenizer.TokenRPR;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public final int getIcon() {
            return this.icon;
        }

        public final int getCount() {
            return this.count;
        }

        @NotNull
        public final String getPeriod() {
            return this.period;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SectionCountItem(@NotNull String title, int i, int i2, @NotNull String period) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(period, "period");
            this.title = title;
            this.icon = i;
            this.count = i2;
            this.period = period;
        }
    }

    /* JADX INFO: compiled from: TimeTableSettingItem.kt */
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0004R\u0017\u0010\u0015\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableSettingItem$ScheduleItem;", "Lcom/tmall/campus/course/timetable/TimeTableSettingItem;", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/tmall/campus/course/timetable/CourseTimeTableItem;", "courseItem", "Lcom/tmall/campus/course/timetable/CourseTimeTableItem;", "getCourseItem", "()Lcom/tmall/campus/course/timetable/CourseTimeTableItem;", TypedValues.CycleType.S_WAVE_PERIOD, "Ljava/lang/String;", "getPeriod", "position", "I", "getPosition", "<init>", "(Lcom/tmall/campus/course/timetable/CourseTimeTableItem;Ljava/lang/String;I)V", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final /* data */ class ScheduleItem extends TimeTableSettingItem {

        @NotNull
        public final CourseTimeTableItem courseItem;

        @NotNull
        public final String period;
        public final int position;

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScheduleItem)) {
                return false;
            }
            ScheduleItem scheduleItem = (ScheduleItem) other;
            return Intrinsics.areEqual(this.courseItem, scheduleItem.courseItem) && Intrinsics.areEqual(this.period, scheduleItem.period) && this.position == scheduleItem.position;
        }

        public int hashCode() {
            return (((this.courseItem.hashCode() * 31) + this.period.hashCode()) * 31) + Integer.hashCode(this.position);
        }

        @NotNull
        public String toString() {
            return "ScheduleItem(courseItem=" + this.courseItem + ", period=" + this.period + ", position=" + this.position + DinamicTokenizer.TokenRPR;
        }

        @NotNull
        public final CourseTimeTableItem getCourseItem() {
            return this.courseItem;
        }

        @NotNull
        public final String getPeriod() {
            return this.period;
        }

        public final int getPosition() {
            return this.position;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScheduleItem(@NotNull CourseTimeTableItem courseItem, @NotNull String period, int i) {
            super(null);
            Intrinsics.checkNotNullParameter(courseItem, "courseItem");
            Intrinsics.checkNotNullParameter(period, "period");
            this.courseItem = courseItem;
            this.period = period;
            this.position = i;
        }
    }

    /* JADX INFO: compiled from: TimeTableSettingItem.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableSettingItem$SpacerItem;", "Lcom/tmall/campus/course/timetable/TimeTableSettingItem;", "()V", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class SpacerItem extends TimeTableSettingItem {

        @NotNull
        public static final SpacerItem INSTANCE = new SpacerItem();

        public SpacerItem() {
            super(null);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TimeTableSettingItem.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableSettingItem$SettingType;", "", "(Ljava/lang/String;I)V", "CLASS_DURATION", "BREAK_DURATION", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class SettingType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SettingType[] $VALUES;
        public static final SettingType CLASS_DURATION = new SettingType("CLASS_DURATION", 0);
        public static final SettingType BREAK_DURATION = new SettingType("BREAK_DURATION", 1);

        private static final /* synthetic */ SettingType[] $values() {
            return new SettingType[]{CLASS_DURATION, BREAK_DURATION};
        }

        @NotNull
        public static EnumEntries<SettingType> getEntries() {
            return $ENTRIES;
        }

        public static SettingType valueOf(String str) {
            return (SettingType) Enum.valueOf(SettingType.class, str);
        }

        public static SettingType[] values() {
            return (SettingType[]) $VALUES.clone();
        }

        private SettingType(String str, int i) {
        }

        static {
            SettingType[] settingTypeArr$values = $values();
            $VALUES = settingTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(settingTypeArr$values);
        }
    }
}
