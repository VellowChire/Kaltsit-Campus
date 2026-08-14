package com.tmall.campus.apicenter.bean;

import com.baidu.mobads.sdk.internal.C5750cb;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ErrorCode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/apicenter/bean/ErrorCode;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "setValue", "(Ljava/lang/String;)V", C5750cb.f21390k, "TIMEOUT", "NO_NETWORK", "EMPTY_DATA", "UNKNOWN", "campus_apicenter_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ErrorCode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ErrorCode[] $VALUES;

    @Nullable
    private String value;

    /* JADX INFO: renamed from: OK */
    public static final ErrorCode f71445OK = new ErrorCode(C5750cb.f21390k, 0, "SUCCESS");
    public static final ErrorCode TIMEOUT = new ErrorCode("TIMEOUT", 1, "TIMEOUT");
    public static final ErrorCode NO_NETWORK = new ErrorCode("NO_NETWORK", 2, "NO_NETWORK");
    public static final ErrorCode EMPTY_DATA = new ErrorCode("EMPTY_DATA", 3, "EMPTY_DATA");
    public static final ErrorCode UNKNOWN = new ErrorCode("UNKNOWN", 4, null);

    private static final /* synthetic */ ErrorCode[] $values() {
        return new ErrorCode[]{f71445OK, TIMEOUT, NO_NETWORK, EMPTY_DATA, UNKNOWN};
    }

    @NotNull
    public static EnumEntries<ErrorCode> getEntries() {
        return $ENTRIES;
    }

    public static ErrorCode valueOf(String str) {
        return (ErrorCode) Enum.valueOf(ErrorCode.class, str);
    }

    public static ErrorCode[] values() {
        return (ErrorCode[]) $VALUES.clone();
    }

    private ErrorCode(String str, int i, String str2) {
        this.value = str2;
    }

    @Nullable
    public final String getValue() {
        return this.value;
    }

    public final void setValue(@Nullable String str) {
        this.value = str;
    }

    static {
        ErrorCode[] errorCodeArr$values = $values();
        $VALUES = errorCodeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(errorCodeArr$values);
    }
}
