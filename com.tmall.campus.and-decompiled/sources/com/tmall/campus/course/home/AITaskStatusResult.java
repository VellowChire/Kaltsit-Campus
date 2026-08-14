package com.tmall.campus.course.home;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.course.semester.SemesterInfoManager;
import com.tmall.campus.course.semester.bean.SemesterInfo;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AITaskStatusResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001b\u001cB5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003JC\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\f¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/course/home/AITaskStatusResult;", "", "isPop", "", "popMsg", "", "taskStatus", "taskId", "semesterId", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()Z", "getPopMsg", "()Ljava/lang/String;", "getSemesterId", "getTaskId", "getTaskStatus", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "AITaskStatus", "Companion", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AITaskStatusResult {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final boolean isPop;

    @Nullable
    private final String popMsg;

    @Nullable
    private final String semesterId;

    @Nullable
    private final String taskId;

    @Nullable
    private final String taskStatus;

    public static /* synthetic */ AITaskStatusResult copy$default(AITaskStatusResult aITaskStatusResult, boolean z, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            z = aITaskStatusResult.isPop;
        }
        if ((i & 2) != 0) {
            str = aITaskStatusResult.popMsg;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            str2 = aITaskStatusResult.taskStatus;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            str3 = aITaskStatusResult.taskId;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            str4 = aITaskStatusResult.semesterId;
        }
        return aITaskStatusResult.copy(z, str5, str6, str7, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsPop() {
        return this.isPop;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPopMsg() {
        return this.popMsg;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTaskStatus() {
        return this.taskStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSemesterId() {
        return this.semesterId;
    }

    @NotNull
    public final AITaskStatusResult copy(boolean isPop, @Nullable String popMsg, @Nullable String taskStatus, @Nullable String taskId, @Nullable String semesterId) {
        return new AITaskStatusResult(isPop, popMsg, taskStatus, taskId, semesterId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AITaskStatusResult)) {
            return false;
        }
        AITaskStatusResult aITaskStatusResult = (AITaskStatusResult) other;
        return this.isPop == aITaskStatusResult.isPop && Intrinsics.areEqual(this.popMsg, aITaskStatusResult.popMsg) && Intrinsics.areEqual(this.taskStatus, aITaskStatusResult.taskStatus) && Intrinsics.areEqual(this.taskId, aITaskStatusResult.taskId) && Intrinsics.areEqual(this.semesterId, aITaskStatusResult.semesterId);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isPop) * 31;
        String str = this.popMsg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.taskStatus;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.taskId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.semesterId;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AITaskStatusResult(isPop=" + this.isPop + ", popMsg=" + this.popMsg + ", taskStatus=" + this.taskStatus + ", taskId=" + this.taskId + ", semesterId=" + this.semesterId + DinamicTokenizer.TokenRPR;
    }

    public AITaskStatusResult(boolean z, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.isPop = z;
        this.popMsg = str;
        this.taskStatus = str2;
        this.taskId = str3;
        this.semesterId = str4;
    }

    public final boolean isPop() {
        return this.isPop;
    }

    @Nullable
    public final String getPopMsg() {
        return this.popMsg;
    }

    @Nullable
    public final String getTaskStatus() {
        return this.taskStatus;
    }

    @Nullable
    public final String getTaskId() {
        return this.taskId;
    }

    @Nullable
    public final String getSemesterId() {
        return this.semesterId;
    }

    /* JADX INFO: compiled from: AITaskStatusResult.kt */
    @Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/course/home/AITaskStatusResult$Companion;", "", "()V", "failed", "Lcom/tmall/campus/course/home/AITaskStatusResult;", "processing", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final AITaskStatusResult processing() {
            String code = AITaskStatus.PROCESSING.getCode();
            SemesterInfo currentSemesterInfo = SemesterInfoManager.INSTANCE.getCurrentSemesterInfo();
            return new AITaskStatusResult(true, "课表智能识别中...预计需要30-60秒时间\n去别的地方逛逛，稍候再来吧~", code, null, currentSemesterInfo != null ? currentSemesterInfo.getId() : null);
        }

        @NotNull
        public final AITaskStatusResult failed() {
            String code = AITaskStatus.FAILED.getCode();
            SemesterInfo currentSemesterInfo = SemesterInfoManager.INSTANCE.getCurrentSemesterInfo();
            return new AITaskStatusResult(true, "导入失败", code, null, currentSemesterInfo != null ? currentSemesterInfo.getId() : null);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: AITaskStatusResult.kt */
    @Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/course/home/AITaskStatusResult$AITaskStatus;", "", "code", "", "description", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getDescription", "INIT", "PROCESSING", "SUCCESS", "FAILED", "Companion", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class AITaskStatus {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AITaskStatus[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;

        @NotNull
        private final String code;

        @NotNull
        private final String description;
        public static final AITaskStatus INIT = new AITaskStatus("INIT", 0, "INIT", "初始化");
        public static final AITaskStatus PROCESSING = new AITaskStatus("PROCESSING", 1, "PROCESSING", "进行中");
        public static final AITaskStatus SUCCESS = new AITaskStatus("SUCCESS", 2, "SUCCESS", "任务成功");
        public static final AITaskStatus FAILED = new AITaskStatus("FAILED", 3, "FAILED", "任务失败");

        private static final /* synthetic */ AITaskStatus[] $values() {
            return new AITaskStatus[]{INIT, PROCESSING, SUCCESS, FAILED};
        }

        @NotNull
        public static EnumEntries<AITaskStatus> getEntries() {
            return $ENTRIES;
        }

        public static AITaskStatus valueOf(String str) {
            return (AITaskStatus) Enum.valueOf(AITaskStatus.class, str);
        }

        public static AITaskStatus[] values() {
            return (AITaskStatus[]) $VALUES.clone();
        }

        private AITaskStatus(String str, int i, String str2, String str3) {
            this.code = str2;
            this.description = str3;
        }

        @NotNull
        public final String getCode() {
            return this.code;
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        static {
            AITaskStatus[] aITaskStatusArr$values = $values();
            $VALUES = aITaskStatusArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(aITaskStatusArr$values);
            INSTANCE = new Companion(null);
        }

        /* JADX INFO: compiled from: AITaskStatusResult.kt */
        @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/course/home/AITaskStatusResult$AITaskStatus$Companion;", "", "()V", "fromCode", "Lcom/tmall/campus/course/home/AITaskStatusResult$AITaskStatus;", "code", "", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
        @SourceDebugExtension({"SMAP\nAITaskStatusResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AITaskStatusResult.kt\ncom/tmall/campus/course/home/AITaskStatusResult$AITaskStatus$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n1#2:83\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public Companion() {
            }

            @Nullable
            public final AITaskStatus fromCode(@NotNull String code) {
                Intrinsics.checkNotNullParameter(code, "code");
                for (AITaskStatus aITaskStatus : AITaskStatus.values()) {
                    if (Intrinsics.areEqual(aITaskStatus.getCode(), code)) {
                        return aITaskStatus;
                    }
                }
                return null;
            }
        }
    }
}
