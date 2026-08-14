package com.tmall.campus.course.timetable;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TimeTableConstants.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B!\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fj\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m86443d2 = {"com/tmall/campus/course/timetable/TimeTableConstants$PeriodType", "", "Lcom/tmall/campus/course/timetable/TimeTableConstants$PeriodType;", "", "displayName", "Ljava/lang/String;", "getDisplayName", "()Ljava/lang/String;", "", "startHour", "I", "getStartHour", "()I", "startMinute", "getStartMinute", "<init>", "(Ljava/lang/String;ILjava/lang/String;II)V", "Companion", "MORNING", "AFTERNOON", "EVENING", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class TimeTableConstants$PeriodType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TimeTableConstants$PeriodType[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private final String displayName;
    private final int startHour;
    private final int startMinute;
    public static final TimeTableConstants$PeriodType MORNING = new TimeTableConstants$PeriodType("MORNING", 0, "上午", 8, 0);
    public static final TimeTableConstants$PeriodType AFTERNOON = new TimeTableConstants$PeriodType("AFTERNOON", 1, "下午", 13, 30);
    public static final TimeTableConstants$PeriodType EVENING = new TimeTableConstants$PeriodType("EVENING", 2, "晚上", 19, 25);

    private static final /* synthetic */ TimeTableConstants$PeriodType[] $values() {
        return new TimeTableConstants$PeriodType[]{MORNING, AFTERNOON, EVENING};
    }

    @NotNull
    public static EnumEntries<TimeTableConstants$PeriodType> getEntries() {
        return $ENTRIES;
    }

    public static TimeTableConstants$PeriodType valueOf(String str) {
        return (TimeTableConstants$PeriodType) Enum.valueOf(TimeTableConstants$PeriodType.class, str);
    }

    public static TimeTableConstants$PeriodType[] values() {
        return (TimeTableConstants$PeriodType[]) $VALUES.clone();
    }

    private TimeTableConstants$PeriodType(String str, int i, String str2, int i2, int i3) {
        this.displayName = str2;
        this.startHour = i2;
        this.startMinute = i3;
    }

    @NotNull
    public final String getDisplayName() {
        return this.displayName;
    }

    public final int getStartHour() {
        return this.startHour;
    }

    public final int getStartMinute() {
        return this.startMinute;
    }

    static {
        TimeTableConstants$PeriodType[] timeTableConstants$PeriodTypeArr$values = $values();
        $VALUES = timeTableConstants$PeriodTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(timeTableConstants$PeriodTypeArr$values);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: compiled from: TimeTableConstants.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/course/timetable/TimeTableConstants$PeriodType$Companion;", "", "()V", "fromDisplayName", "Lcom/tmall/campus/course/timetable/TimeTableConstants$PeriodType;", "name", "", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nTimeTableConstants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeTableConstants.kt\ncom/tmall/campus/course/timetable/TimeTableConstants$PeriodType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,44:1\n1#2:45\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @Nullable
        public final TimeTableConstants$PeriodType fromDisplayName(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            for (TimeTableConstants$PeriodType timeTableConstants$PeriodType : TimeTableConstants$PeriodType.values()) {
                if (Intrinsics.areEqual(timeTableConstants$PeriodType.getDisplayName(), name)) {
                    return timeTableConstants$PeriodType;
                }
            }
            return null;
        }
    }
}
