package com.tmall.campus.messager.service.api;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: WashDeviceType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/messager/service/api/WashDeviceType;", "", "(Ljava/lang/String;I)V", "WASHING_MACHINE", "DRINKING_MACHINE", "DRY_MACHINE", "HAIR_DRIER_MACHINE", "BATHING_MACHINE", "SHOE_CLEAN_MACHINE", "FLUID_DISPENSER", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class WashDeviceType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WashDeviceType[] $VALUES;
    public static final WashDeviceType WASHING_MACHINE = new WashDeviceType("WASHING_MACHINE", 0);
    public static final WashDeviceType DRINKING_MACHINE = new WashDeviceType("DRINKING_MACHINE", 1);
    public static final WashDeviceType DRY_MACHINE = new WashDeviceType("DRY_MACHINE", 2);
    public static final WashDeviceType HAIR_DRIER_MACHINE = new WashDeviceType("HAIR_DRIER_MACHINE", 3);
    public static final WashDeviceType BATHING_MACHINE = new WashDeviceType("BATHING_MACHINE", 4);
    public static final WashDeviceType SHOE_CLEAN_MACHINE = new WashDeviceType("SHOE_CLEAN_MACHINE", 5);
    public static final WashDeviceType FLUID_DISPENSER = new WashDeviceType("FLUID_DISPENSER", 6);

    private static final /* synthetic */ WashDeviceType[] $values() {
        return new WashDeviceType[]{WASHING_MACHINE, DRINKING_MACHINE, DRY_MACHINE, HAIR_DRIER_MACHINE, BATHING_MACHINE, SHOE_CLEAN_MACHINE, FLUID_DISPENSER};
    }

    @NotNull
    public static EnumEntries<WashDeviceType> getEntries() {
        return $ENTRIES;
    }

    public static WashDeviceType valueOf(String str) {
        return (WashDeviceType) Enum.valueOf(WashDeviceType.class, str);
    }

    public static WashDeviceType[] values() {
        return (WashDeviceType[]) $VALUES.clone();
    }

    private WashDeviceType(String str, int i) {
    }

    static {
        WashDeviceType[] washDeviceTypeArr$values = $values();
        $VALUES = washDeviceTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(washDeviceTypeArr$values);
    }
}
