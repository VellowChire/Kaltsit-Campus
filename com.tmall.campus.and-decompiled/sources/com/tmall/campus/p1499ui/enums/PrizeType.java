package com.tmall.campus.p1499ui.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PrizeType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/ui/enums/PrizeType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "LAFITE_COUPON", "SELLER_COUPON", "ELECT_BIKE_CARD", "WEI_DIAN_COUPON", "SCOOTER_BIKE_CARD", "PLATFORM_WASH_COUPON", "BICYCLE_CARD", "CHARITY_GOODS", "VIRTUAL_GOODS", "EC_LATOUR", "ENERGY_CARD", "NOT_AWARD", "POINT", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PrizeType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PrizeType[] $VALUES;

    @NotNull
    private final String value;
    public static final PrizeType LAFITE_COUPON = new PrizeType("LAFITE_COUPON", 0, "lafite_coupon");
    public static final PrizeType SELLER_COUPON = new PrizeType("SELLER_COUPON", 1, "seller_coupon");
    public static final PrizeType ELECT_BIKE_CARD = new PrizeType("ELECT_BIKE_CARD", 2, "elect_bike_card");
    public static final PrizeType WEI_DIAN_COUPON = new PrizeType("WEI_DIAN_COUPON", 3, "wei_dian_coupon");
    public static final PrizeType SCOOTER_BIKE_CARD = new PrizeType("SCOOTER_BIKE_CARD", 4, "scooter_bike_card");
    public static final PrizeType PLATFORM_WASH_COUPON = new PrizeType("PLATFORM_WASH_COUPON", 5, "platform_wash_coupon");
    public static final PrizeType BICYCLE_CARD = new PrizeType("BICYCLE_CARD", 6, "bicycle_card");
    public static final PrizeType CHARITY_GOODS = new PrizeType("CHARITY_GOODS", 7, "charity_goods");
    public static final PrizeType VIRTUAL_GOODS = new PrizeType("VIRTUAL_GOODS", 8, "virtual_goods");
    public static final PrizeType EC_LATOUR = new PrizeType("EC_LATOUR", 9, "ec_latour");
    public static final PrizeType ENERGY_CARD = new PrizeType("ENERGY_CARD", 10, "energy_card");
    public static final PrizeType NOT_AWARD = new PrizeType("NOT_AWARD", 11, "not_award");
    public static final PrizeType POINT = new PrizeType("POINT", 12, "point");

    private static final /* synthetic */ PrizeType[] $values() {
        return new PrizeType[]{LAFITE_COUPON, SELLER_COUPON, ELECT_BIKE_CARD, WEI_DIAN_COUPON, SCOOTER_BIKE_CARD, PLATFORM_WASH_COUPON, BICYCLE_CARD, CHARITY_GOODS, VIRTUAL_GOODS, EC_LATOUR, ENERGY_CARD, NOT_AWARD, POINT};
    }

    @NotNull
    public static EnumEntries<PrizeType> getEntries() {
        return $ENTRIES;
    }

    public static PrizeType valueOf(String str) {
        return (PrizeType) Enum.valueOf(PrizeType.class, str);
    }

    public static PrizeType[] values() {
        return (PrizeType[]) $VALUES.clone();
    }

    private PrizeType(String str, int i, String str2) {
        this.value = str2;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    static {
        PrizeType[] prizeTypeArr$values = $values();
        $VALUES = prizeTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(prizeTypeArr$values);
    }
}
