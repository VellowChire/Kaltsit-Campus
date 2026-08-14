package com.tmall.campus.community.portrait.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TaskProcessState.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/community/portrait/bean/TaskProcessState;", "", "(Ljava/lang/String;I)V", "WAITING_EXECUTE", "EXECUTING", "SUCCESS", "FAILED", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class TaskProcessState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TaskProcessState[] $VALUES;
    public static final TaskProcessState WAITING_EXECUTE = new TaskProcessState("WAITING_EXECUTE", 0);
    public static final TaskProcessState EXECUTING = new TaskProcessState("EXECUTING", 1);
    public static final TaskProcessState SUCCESS = new TaskProcessState("SUCCESS", 2);
    public static final TaskProcessState FAILED = new TaskProcessState("FAILED", 3);

    private static final /* synthetic */ TaskProcessState[] $values() {
        return new TaskProcessState[]{WAITING_EXECUTE, EXECUTING, SUCCESS, FAILED};
    }

    @NotNull
    public static EnumEntries<TaskProcessState> getEntries() {
        return $ENTRIES;
    }

    public static TaskProcessState valueOf(String str) {
        return (TaskProcessState) Enum.valueOf(TaskProcessState.class, str);
    }

    public static TaskProcessState[] values() {
        return (TaskProcessState[]) $VALUES.clone();
    }

    private TaskProcessState(String str, int i) {
    }

    static {
        TaskProcessState[] taskProcessStateArr$values = $values();
        $VALUES = taskProcessStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(taskProcessStateArr$values);
    }
}
