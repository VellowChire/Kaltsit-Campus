package com.tmall.campus.p1499ui.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: RecordStatus.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/ui/enums/RecordStatus;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ISSUED", "UNISSUED", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class RecordStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RecordStatus[] $VALUES;
    public static final RecordStatus ISSUED = new RecordStatus("ISSUED", 0, "issued");
    public static final RecordStatus UNISSUED = new RecordStatus("UNISSUED", 1, "unissued");

    @NotNull
    private final String value;

    private static final /* synthetic */ RecordStatus[] $values() {
        return new RecordStatus[]{ISSUED, UNISSUED};
    }

    @NotNull
    public static EnumEntries<RecordStatus> getEntries() {
        return $ENTRIES;
    }

    public static RecordStatus valueOf(String str) {
        return (RecordStatus) Enum.valueOf(RecordStatus.class, str);
    }

    public static RecordStatus[] values() {
        return (RecordStatus[]) $VALUES.clone();
    }

    private RecordStatus(String str, int i, String str2) {
        this.value = str2;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    static {
        RecordStatus[] recordStatusArr$values = $values();
        $VALUES = recordStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(recordStatusArr$values);
    }
}
