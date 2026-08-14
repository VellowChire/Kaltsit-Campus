package com.tmall.campus.map.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DirectionType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/map/bean/DirectionType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "DRIVE", "WALK", "BICYCLE", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class DirectionType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DirectionType[] $VALUES;

    @NotNull
    private final String value;
    public static final DirectionType DRIVE = new DirectionType("DRIVE", 0, "driving");
    public static final DirectionType WALK = new DirectionType("WALK", 1, "walking");
    public static final DirectionType BICYCLE = new DirectionType("BICYCLE", 2, "bicycling");

    private static final /* synthetic */ DirectionType[] $values() {
        return new DirectionType[]{DRIVE, WALK, BICYCLE};
    }

    @NotNull
    public static EnumEntries<DirectionType> getEntries() {
        return $ENTRIES;
    }

    public static DirectionType valueOf(String str) {
        return (DirectionType) Enum.valueOf(DirectionType.class, str);
    }

    public static DirectionType[] values() {
        return (DirectionType[]) $VALUES.clone();
    }

    private DirectionType(String str, int i, String str2) {
        this.value = str2;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    static {
        DirectionType[] directionTypeArr$values = $values();
        $VALUES = directionTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(directionTypeArr$values);
    }
}
