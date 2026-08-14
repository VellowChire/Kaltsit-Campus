package com.tmall.campus.p1499ui.task;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TaskTriggerResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/ui/task/TaskTriggerResult;", "", "triggerResult", "", "sendAward", "nextSendAwardGap", "amount", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAmount", "()Ljava/lang/String;", "getNextSendAwardGap", "getSendAward", "getTriggerResult", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class TaskTriggerResult {

    @Nullable
    private final String amount;

    @Nullable
    private final String nextSendAwardGap;

    @Nullable
    private final String sendAward;

    @Nullable
    private final String triggerResult;

    public static /* synthetic */ TaskTriggerResult copy$default(TaskTriggerResult taskTriggerResult, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = taskTriggerResult.triggerResult;
        }
        if ((i & 2) != 0) {
            str2 = taskTriggerResult.sendAward;
        }
        if ((i & 4) != 0) {
            str3 = taskTriggerResult.nextSendAwardGap;
        }
        if ((i & 8) != 0) {
            str4 = taskTriggerResult.amount;
        }
        return taskTriggerResult.copy(str, str2, str3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTriggerResult() {
        return this.triggerResult;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSendAward() {
        return this.sendAward;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNextSendAwardGap() {
        return this.nextSendAwardGap;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    @NotNull
    public final TaskTriggerResult copy(@Nullable String triggerResult, @Nullable String sendAward, @Nullable String nextSendAwardGap, @Nullable String amount) {
        return new TaskTriggerResult(triggerResult, sendAward, nextSendAwardGap, amount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskTriggerResult)) {
            return false;
        }
        TaskTriggerResult taskTriggerResult = (TaskTriggerResult) other;
        return Intrinsics.areEqual(this.triggerResult, taskTriggerResult.triggerResult) && Intrinsics.areEqual(this.sendAward, taskTriggerResult.sendAward) && Intrinsics.areEqual(this.nextSendAwardGap, taskTriggerResult.nextSendAwardGap) && Intrinsics.areEqual(this.amount, taskTriggerResult.amount);
    }

    public int hashCode() {
        String str = this.triggerResult;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sendAward;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nextSendAwardGap;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.amount;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TaskTriggerResult(triggerResult=" + this.triggerResult + ", sendAward=" + this.sendAward + ", nextSendAwardGap=" + this.nextSendAwardGap + ", amount=" + this.amount + DinamicTokenizer.TokenRPR;
    }

    public TaskTriggerResult(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.triggerResult = str;
        this.sendAward = str2;
        this.nextSendAwardGap = str3;
        this.amount = str4;
    }

    @Nullable
    public final String getTriggerResult() {
        return this.triggerResult;
    }

    @Nullable
    public final String getSendAward() {
        return this.sendAward;
    }

    @Nullable
    public final String getNextSendAwardGap() {
        return this.nextSendAwardGap;
    }

    @Nullable
    public final String getAmount() {
        return this.amount;
    }
}
