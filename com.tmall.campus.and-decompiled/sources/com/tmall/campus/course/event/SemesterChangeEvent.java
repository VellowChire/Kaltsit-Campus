package com.tmall.campus.course.event;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.course.semester.bean.SemesterInfo;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SemesterChangeEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0019B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/course/event/SemesterChangeEvent;", "", "action", "Lcom/tmall/campus/course/event/SemesterChangeEvent$SemesterAction;", "semesterInfo", "Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "message", "", "(Lcom/tmall/campus/course/event/SemesterChangeEvent$SemesterAction;Lcom/tmall/campus/course/semester/bean/SemesterInfo;Ljava/lang/String;)V", "getAction", "()Lcom/tmall/campus/course/event/SemesterChangeEvent$SemesterAction;", "getMessage", "()Ljava/lang/String;", "getSemesterInfo", "()Lcom/tmall/campus/course/semester/bean/SemesterInfo;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "SemesterAction", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class SemesterChangeEvent {

    @NotNull
    private final SemesterAction action;

    @Nullable
    private final String message;

    @Nullable
    private final SemesterInfo semesterInfo;

    public static /* synthetic */ SemesterChangeEvent copy$default(SemesterChangeEvent semesterChangeEvent, SemesterAction semesterAction, SemesterInfo semesterInfo, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            semesterAction = semesterChangeEvent.action;
        }
        if ((i & 2) != 0) {
            semesterInfo = semesterChangeEvent.semesterInfo;
        }
        if ((i & 4) != 0) {
            str = semesterChangeEvent.message;
        }
        return semesterChangeEvent.copy(semesterAction, semesterInfo, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SemesterAction getAction() {
        return this.action;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SemesterInfo getSemesterInfo() {
        return this.semesterInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final SemesterChangeEvent copy(@NotNull SemesterAction action, @Nullable SemesterInfo semesterInfo, @Nullable String message) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new SemesterChangeEvent(action, semesterInfo, message);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SemesterChangeEvent)) {
            return false;
        }
        SemesterChangeEvent semesterChangeEvent = (SemesterChangeEvent) other;
        return this.action == semesterChangeEvent.action && Intrinsics.areEqual(this.semesterInfo, semesterChangeEvent.semesterInfo) && Intrinsics.areEqual(this.message, semesterChangeEvent.message);
    }

    public int hashCode() {
        int iHashCode = this.action.hashCode() * 31;
        SemesterInfo semesterInfo = this.semesterInfo;
        int iHashCode2 = (iHashCode + (semesterInfo == null ? 0 : semesterInfo.hashCode())) * 31;
        String str = this.message;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SemesterChangeEvent(action=" + this.action + ", semesterInfo=" + this.semesterInfo + ", message=" + this.message + DinamicTokenizer.TokenRPR;
    }

    public SemesterChangeEvent(@NotNull SemesterAction action, @Nullable SemesterInfo semesterInfo, @Nullable String str) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.action = action;
        this.semesterInfo = semesterInfo;
        this.message = str;
    }

    public /* synthetic */ SemesterChangeEvent(SemesterAction semesterAction, SemesterInfo semesterInfo, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(semesterAction, (i & 2) != 0 ? null : semesterInfo, (i & 4) != 0 ? null : str);
    }

    @NotNull
    public final SemesterAction getAction() {
        return this.action;
    }

    @Nullable
    public final SemesterInfo getSemesterInfo() {
        return this.semesterInfo;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: SemesterChangeEvent.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/course/event/SemesterChangeEvent$SemesterAction;", "", "(Ljava/lang/String;I)V", "UPDATE", "SWITCH", "REFRESH", "CLEAR", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class SemesterAction {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SemesterAction[] $VALUES;
        public static final SemesterAction UPDATE = new SemesterAction("UPDATE", 0);
        public static final SemesterAction SWITCH = new SemesterAction("SWITCH", 1);
        public static final SemesterAction REFRESH = new SemesterAction("REFRESH", 2);
        public static final SemesterAction CLEAR = new SemesterAction("CLEAR", 3);

        private static final /* synthetic */ SemesterAction[] $values() {
            return new SemesterAction[]{UPDATE, SWITCH, REFRESH, CLEAR};
        }

        @NotNull
        public static EnumEntries<SemesterAction> getEntries() {
            return $ENTRIES;
        }

        public static SemesterAction valueOf(String str) {
            return (SemesterAction) Enum.valueOf(SemesterAction.class, str);
        }

        public static SemesterAction[] values() {
            return (SemesterAction[]) $VALUES.clone();
        }

        private SemesterAction(String str, int i) {
        }

        static {
            SemesterAction[] semesterActionArr$values = $values();
            $VALUES = semesterActionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(semesterActionArr$values);
        }
    }
}
