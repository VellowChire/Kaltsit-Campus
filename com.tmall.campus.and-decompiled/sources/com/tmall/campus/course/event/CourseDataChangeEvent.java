package com.tmall.campus.course.event;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.course.home.CourseInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseDataChangeEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001dB7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J=\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/course/event/CourseDataChangeEvent;", "", "action", "Lcom/tmall/campus/course/event/CourseDataChangeEvent$CourseAction;", "courseList", "", "Lcom/tmall/campus/course/home/CourseInfo;", "courseId", "", "message", "(Lcom/tmall/campus/course/event/CourseDataChangeEvent$CourseAction;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getAction", "()Lcom/tmall/campus/course/event/CourseDataChangeEvent$CourseAction;", "getCourseId", "()Ljava/lang/String;", "getCourseList", "()Ljava/util/List;", "getMessage", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "CourseAction", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CourseDataChangeEvent {

    @NotNull
    private final CourseAction action;

    @Nullable
    private final String courseId;

    @Nullable
    private final List<CourseInfo> courseList;

    @Nullable
    private final String message;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CourseDataChangeEvent copy$default(CourseDataChangeEvent courseDataChangeEvent, CourseAction courseAction, List list, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            courseAction = courseDataChangeEvent.action;
        }
        if ((i & 2) != 0) {
            list = courseDataChangeEvent.courseList;
        }
        if ((i & 4) != 0) {
            str = courseDataChangeEvent.courseId;
        }
        if ((i & 8) != 0) {
            str2 = courseDataChangeEvent.message;
        }
        return courseDataChangeEvent.copy(courseAction, list, str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CourseAction getAction() {
        return this.action;
    }

    @Nullable
    public final List<CourseInfo> component2() {
        return this.courseList;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCourseId() {
        return this.courseId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final CourseDataChangeEvent copy(@NotNull CourseAction action, @Nullable List<CourseInfo> courseList, @Nullable String courseId, @Nullable String message) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new CourseDataChangeEvent(action, courseList, courseId, message);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CourseDataChangeEvent)) {
            return false;
        }
        CourseDataChangeEvent courseDataChangeEvent = (CourseDataChangeEvent) other;
        return this.action == courseDataChangeEvent.action && Intrinsics.areEqual(this.courseList, courseDataChangeEvent.courseList) && Intrinsics.areEqual(this.courseId, courseDataChangeEvent.courseId) && Intrinsics.areEqual(this.message, courseDataChangeEvent.message);
    }

    public int hashCode() {
        int iHashCode = this.action.hashCode() * 31;
        List<CourseInfo> list = this.courseList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.courseId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.message;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CourseDataChangeEvent(action=" + this.action + ", courseList=" + this.courseList + ", courseId=" + this.courseId + ", message=" + this.message + DinamicTokenizer.TokenRPR;
    }

    public CourseDataChangeEvent(@NotNull CourseAction action, @Nullable List<CourseInfo> list, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.action = action;
        this.courseList = list;
        this.courseId = str;
        this.message = str2;
    }

    public /* synthetic */ CourseDataChangeEvent(CourseAction courseAction, List list, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(courseAction, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2);
    }

    @NotNull
    public final CourseAction getAction() {
        return this.action;
    }

    @Nullable
    public final List<CourseInfo> getCourseList() {
        return this.courseList;
    }

    @Nullable
    public final String getCourseId() {
        return this.courseId;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: CourseDataChangeEvent.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/course/event/CourseDataChangeEvent$CourseAction;", "", "(Ljava/lang/String;I)V", "CREATE", "UPDATE", "DELETE", "REFRESH", "AI_IMPORT", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class CourseAction {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CourseAction[] $VALUES;
        public static final CourseAction CREATE = new CourseAction("CREATE", 0);
        public static final CourseAction UPDATE = new CourseAction("UPDATE", 1);
        public static final CourseAction DELETE = new CourseAction("DELETE", 2);
        public static final CourseAction REFRESH = new CourseAction("REFRESH", 3);
        public static final CourseAction AI_IMPORT = new CourseAction("AI_IMPORT", 4);

        private static final /* synthetic */ CourseAction[] $values() {
            return new CourseAction[]{CREATE, UPDATE, DELETE, REFRESH, AI_IMPORT};
        }

        @NotNull
        public static EnumEntries<CourseAction> getEntries() {
            return $ENTRIES;
        }

        public static CourseAction valueOf(String str) {
            return (CourseAction) Enum.valueOf(CourseAction.class, str);
        }

        public static CourseAction[] values() {
            return (CourseAction[]) $VALUES.clone();
        }

        private CourseAction(String str, int i) {
        }

        static {
            CourseAction[] courseActionArr$values = $values();
            $VALUES = courseActionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(courseActionArr$values);
        }
    }
}
