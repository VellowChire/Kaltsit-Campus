package com.tmall.campus.map.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CauseByType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/map/bean/CauseByType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "DRAG", "SCALE", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CauseByType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CauseByType[] $VALUES;
    public static final CauseByType DRAG = new CauseByType("DRAG", 0, "drag");
    public static final CauseByType SCALE = new CauseByType("SCALE", 1, "scale");

    @NotNull
    private final String value;

    private static final /* synthetic */ CauseByType[] $values() {
        return new CauseByType[]{DRAG, SCALE};
    }

    @NotNull
    public static EnumEntries<CauseByType> getEntries() {
        return $ENTRIES;
    }

    public static CauseByType valueOf(String str) {
        return (CauseByType) Enum.valueOf(CauseByType.class, str);
    }

    public static CauseByType[] values() {
        return (CauseByType[]) $VALUES.clone();
    }

    private CauseByType(String str, int i, String str2) {
        this.value = str2;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    static {
        CauseByType[] causeByTypeArr$values = $values();
        $VALUES = causeByTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(causeByTypeArr$values);
    }
}
