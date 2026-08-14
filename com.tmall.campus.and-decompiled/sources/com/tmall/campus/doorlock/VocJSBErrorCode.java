package com.tmall.campus.doorlock;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: VocJSBErrorCode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/doorlock/VocJSBErrorCode;", "", "(Ljava/lang/String;I)V", "DEVICE_NOT_FOUND", "CONNECT_TIMEOUT", "CONNECT_FAILED", "UNLOCK_FAILED", "ACTIVATE_FAILED", "RESET_FAILED", "BATTERY_FAILED", "DISCONNECT_FAILED", "TASK_ABORTED", "biz_voclock_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class VocJSBErrorCode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VocJSBErrorCode[] $VALUES;
    public static final VocJSBErrorCode DEVICE_NOT_FOUND = new VocJSBErrorCode("DEVICE_NOT_FOUND", 0);
    public static final VocJSBErrorCode CONNECT_TIMEOUT = new VocJSBErrorCode("CONNECT_TIMEOUT", 1);
    public static final VocJSBErrorCode CONNECT_FAILED = new VocJSBErrorCode("CONNECT_FAILED", 2);
    public static final VocJSBErrorCode UNLOCK_FAILED = new VocJSBErrorCode("UNLOCK_FAILED", 3);
    public static final VocJSBErrorCode ACTIVATE_FAILED = new VocJSBErrorCode("ACTIVATE_FAILED", 4);
    public static final VocJSBErrorCode RESET_FAILED = new VocJSBErrorCode("RESET_FAILED", 5);
    public static final VocJSBErrorCode BATTERY_FAILED = new VocJSBErrorCode("BATTERY_FAILED", 6);
    public static final VocJSBErrorCode DISCONNECT_FAILED = new VocJSBErrorCode("DISCONNECT_FAILED", 7);
    public static final VocJSBErrorCode TASK_ABORTED = new VocJSBErrorCode("TASK_ABORTED", 8);

    private static final /* synthetic */ VocJSBErrorCode[] $values() {
        return new VocJSBErrorCode[]{DEVICE_NOT_FOUND, CONNECT_TIMEOUT, CONNECT_FAILED, UNLOCK_FAILED, ACTIVATE_FAILED, RESET_FAILED, BATTERY_FAILED, DISCONNECT_FAILED, TASK_ABORTED};
    }

    @NotNull
    public static EnumEntries<VocJSBErrorCode> getEntries() {
        return $ENTRIES;
    }

    public static VocJSBErrorCode valueOf(String str) {
        return (VocJSBErrorCode) Enum.valueOf(VocJSBErrorCode.class, str);
    }

    public static VocJSBErrorCode[] values() {
        return (VocJSBErrorCode[]) $VALUES.clone();
    }

    private VocJSBErrorCode(String str, int i) {
    }

    static {
        VocJSBErrorCode[] vocJSBErrorCodeArr$values = $values();
        $VALUES = vocJSBErrorCodeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(vocJSBErrorCodeArr$values);
    }
}
