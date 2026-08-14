package com.tmall.campus.map.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MarkerType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/map/bean/MarkerType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "VEHICLE", "PARKING", "NO_STOPPING", "START", "END", "SCOOTER", "NO_RUNNING", "BICYCLE", "CABINET", "CHANGE_CAR_PARKING", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MarkerType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MarkerType[] $VALUES;

    @NotNull
    private final String value;
    public static final MarkerType VEHICLE = new MarkerType("VEHICLE", 0, "VEHICLE");
    public static final MarkerType PARKING = new MarkerType("PARKING", 1, "PARKING");
    public static final MarkerType NO_STOPPING = new MarkerType("NO_STOPPING", 2, "NO_STOPPING");
    public static final MarkerType START = new MarkerType("START", 3, "START");
    public static final MarkerType END = new MarkerType("END", 4, "END");
    public static final MarkerType SCOOTER = new MarkerType("SCOOTER", 5, "SCOOTER");
    public static final MarkerType NO_RUNNING = new MarkerType("NO_RUNNING", 6, "NO_RUNNING");
    public static final MarkerType BICYCLE = new MarkerType("BICYCLE", 7, "BICYCLE");
    public static final MarkerType CABINET = new MarkerType("CABINET", 8, "CABINET");
    public static final MarkerType CHANGE_CAR_PARKING = new MarkerType("CHANGE_CAR_PARKING", 9, "CHANGE_CAR_PARKING");

    private static final /* synthetic */ MarkerType[] $values() {
        return new MarkerType[]{VEHICLE, PARKING, NO_STOPPING, START, END, SCOOTER, NO_RUNNING, BICYCLE, CABINET, CHANGE_CAR_PARKING};
    }

    @NotNull
    public static EnumEntries<MarkerType> getEntries() {
        return $ENTRIES;
    }

    public static MarkerType valueOf(String str) {
        return (MarkerType) Enum.valueOf(MarkerType.class, str);
    }

    public static MarkerType[] values() {
        return (MarkerType[]) $VALUES.clone();
    }

    private MarkerType(String str, int i, String str2) {
        this.value = str2;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    static {
        MarkerType[] markerTypeArr$values = $values();
        $VALUES = markerTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(markerTypeArr$values);
    }
}
