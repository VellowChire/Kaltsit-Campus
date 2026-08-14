package com.tmall.campus.home.commodity.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CommodityType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/bean/CommodityType;", "", "type", "", "(Ljava/lang/String;II)V", "getType", "()I", "CONFIGURATION", "COMMODITY", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CommodityType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CommodityType[] $VALUES;
    private final int type;
    public static final CommodityType CONFIGURATION = new CommodityType("CONFIGURATION", 0, 0);
    public static final CommodityType COMMODITY = new CommodityType("COMMODITY", 1, 1);

    private static final /* synthetic */ CommodityType[] $values() {
        return new CommodityType[]{CONFIGURATION, COMMODITY};
    }

    @NotNull
    public static EnumEntries<CommodityType> getEntries() {
        return $ENTRIES;
    }

    public static CommodityType valueOf(String str) {
        return (CommodityType) Enum.valueOf(CommodityType.class, str);
    }

    public static CommodityType[] values() {
        return (CommodityType[]) $VALUES.clone();
    }

    private CommodityType(String str, int i, int i2) {
        this.type = i2;
    }

    public final int getType() {
        return this.type;
    }

    static {
        CommodityType[] commodityTypeArr$values = $values();
        $VALUES = commodityTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(commodityTypeArr$values);
    }
}
