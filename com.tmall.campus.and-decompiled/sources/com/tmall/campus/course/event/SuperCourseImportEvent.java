package com.tmall.campus.course.event;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SuperCourseImportEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/course/event/SuperCourseImportEvent;", "", "action", "Lcom/tmall/campus/course/event/SuperCourseImportEvent$ImportAction;", "message", "", "(Lcom/tmall/campus/course/event/SuperCourseImportEvent$ImportAction;Ljava/lang/String;)V", "getAction", "()Lcom/tmall/campus/course/event/SuperCourseImportEvent$ImportAction;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "ImportAction", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class SuperCourseImportEvent {

    @NotNull
    private final ImportAction action;

    @Nullable
    private final String message;

    public static /* synthetic */ SuperCourseImportEvent copy$default(SuperCourseImportEvent superCourseImportEvent, ImportAction importAction, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            importAction = superCourseImportEvent.action;
        }
        if ((i & 2) != 0) {
            str = superCourseImportEvent.message;
        }
        return superCourseImportEvent.copy(importAction, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ImportAction getAction() {
        return this.action;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final SuperCourseImportEvent copy(@NotNull ImportAction action, @Nullable String message) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new SuperCourseImportEvent(action, message);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuperCourseImportEvent)) {
            return false;
        }
        SuperCourseImportEvent superCourseImportEvent = (SuperCourseImportEvent) other;
        return this.action == superCourseImportEvent.action && Intrinsics.areEqual(this.message, superCourseImportEvent.message);
    }

    public int hashCode() {
        int iHashCode = this.action.hashCode() * 31;
        String str = this.message;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "SuperCourseImportEvent(action=" + this.action + ", message=" + this.message + DinamicTokenizer.TokenRPR;
    }

    public SuperCourseImportEvent(@NotNull ImportAction action, @Nullable String str) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.action = action;
        this.message = str;
    }

    public /* synthetic */ SuperCourseImportEvent(ImportAction importAction, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(importAction, (i & 2) != 0 ? null : str);
    }

    @NotNull
    public final ImportAction getAction() {
        return this.action;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: SuperCourseImportEvent.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, m86443d2 = {"Lcom/tmall/campus/course/event/SuperCourseImportEvent$ImportAction;", "", "(Ljava/lang/String;I)V", "PHOTO_IMPORT", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class ImportAction {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ImportAction[] $VALUES;
        public static final ImportAction PHOTO_IMPORT = new ImportAction("PHOTO_IMPORT", 0);

        private static final /* synthetic */ ImportAction[] $values() {
            return new ImportAction[]{PHOTO_IMPORT};
        }

        @NotNull
        public static EnumEntries<ImportAction> getEntries() {
            return $ENTRIES;
        }

        public static ImportAction valueOf(String str) {
            return (ImportAction) Enum.valueOf(ImportAction.class, str);
        }

        public static ImportAction[] values() {
            return (ImportAction[]) $VALUES.clone();
        }

        private ImportAction(String str, int i) {
        }

        static {
            ImportAction[] importActionArr$values = $values();
            $VALUES = importActionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(importActionArr$values);
        }
    }
}
