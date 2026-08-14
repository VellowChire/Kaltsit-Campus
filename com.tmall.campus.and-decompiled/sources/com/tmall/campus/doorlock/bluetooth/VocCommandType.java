package com.tmall.campus.doorlock.bluetooth;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: VocCommandType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/doorlock/bluetooth/VocCommandType;", "", "sigh", "", "commandHex", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getCommandHex", "()Ljava/lang/String;", "getSigh", "REQUEST_RANDOM_NUMBER", "ENCRYPTED_LINK_ESTABLISH", "BATTERY_LEVEL", "UNLOCK", "GENERATE_KEY", "ACTIVATE", "RESET", "DISCONNECT_FOR_RECONNECT", "RECONNECT", "DISCONNECT", "UNLOCK_FINISH", "ACTIVATE_FINISH", "RESET_FINISH", "BATTERY_FINISH", "biz_voclock_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class VocCommandType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VocCommandType[] $VALUES;

    @NotNull
    private final String commandHex;

    @NotNull
    private final String sigh;
    public static final VocCommandType REQUEST_RANDOM_NUMBER = new VocCommandType("REQUEST_RANDOM_NUMBER", 0, "0D", "55AAFF0D00000B");
    public static final VocCommandType ENCRYPTED_LINK_ESTABLISH = new VocCommandType("ENCRYPTED_LINK_ESTABLISH", 1, AgooConstants.ACK_FLAG_NULL, "55AAFF13000011");
    public static final VocCommandType BATTERY_LEVEL = new VocCommandType("BATTERY_LEVEL", 2, HiAnalyticsConstant.KeyAndValue.NUMBER_01, "55AAFF010000FF");
    public static final VocCommandType UNLOCK = new VocCommandType("UNLOCK", 3, "0B", "");
    public static final VocCommandType GENERATE_KEY = new VocCommandType("GENERATE_KEY", 4, "0E", "");
    public static final VocCommandType ACTIVATE = new VocCommandType("ACTIVATE", 5, "06", "");
    public static final VocCommandType RESET = new VocCommandType("RESET", 6, "0C", "55AAFF0C00000A");
    public static final VocCommandType DISCONNECT_FOR_RECONNECT = new VocCommandType("DISCONNECT_FOR_RECONNECT", 7, "", "");
    public static final VocCommandType RECONNECT = new VocCommandType("RECONNECT", 8, "", "");
    public static final VocCommandType DISCONNECT = new VocCommandType("DISCONNECT", 9, "", "");
    public static final VocCommandType UNLOCK_FINISH = new VocCommandType("UNLOCK_FINISH", 10, "", "");
    public static final VocCommandType ACTIVATE_FINISH = new VocCommandType("ACTIVATE_FINISH", 11, "", "");
    public static final VocCommandType RESET_FINISH = new VocCommandType("RESET_FINISH", 12, "", "");
    public static final VocCommandType BATTERY_FINISH = new VocCommandType("BATTERY_FINISH", 13, "", "");

    private static final /* synthetic */ VocCommandType[] $values() {
        return new VocCommandType[]{REQUEST_RANDOM_NUMBER, ENCRYPTED_LINK_ESTABLISH, BATTERY_LEVEL, UNLOCK, GENERATE_KEY, ACTIVATE, RESET, DISCONNECT_FOR_RECONNECT, RECONNECT, DISCONNECT, UNLOCK_FINISH, ACTIVATE_FINISH, RESET_FINISH, BATTERY_FINISH};
    }

    @NotNull
    public static EnumEntries<VocCommandType> getEntries() {
        return $ENTRIES;
    }

    public static VocCommandType valueOf(String str) {
        return (VocCommandType) Enum.valueOf(VocCommandType.class, str);
    }

    public static VocCommandType[] values() {
        return (VocCommandType[]) $VALUES.clone();
    }

    private VocCommandType(String str, int i, String str2, String str3) {
        this.sigh = str2;
        this.commandHex = str3;
    }

    @NotNull
    public final String getCommandHex() {
        return this.commandHex;
    }

    @NotNull
    public final String getSigh() {
        return this.sigh;
    }

    static {
        VocCommandType[] vocCommandTypeArr$values = $values();
        $VALUES = vocCommandTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(vocCommandTypeArr$values);
    }
}
