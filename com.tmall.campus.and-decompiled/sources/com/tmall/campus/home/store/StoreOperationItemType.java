package com.tmall.campus.home.store;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: StoreOperationItemType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/home/store/StoreOperationItemType;", "", "(Ljava/lang/String;I)V", "MEMBERSHIP_PRICE_GOODS", "SPECIAL_OFFER_GOODS", "FULL_REDUCTION_GOODS", "SAVE_MONEY_COUPON_BAG", "COUPON_CENTER", "GROUP_BUYING_COUPON", "TO_STORE", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class StoreOperationItemType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StoreOperationItemType[] $VALUES;
    public static final StoreOperationItemType MEMBERSHIP_PRICE_GOODS = new StoreOperationItemType("MEMBERSHIP_PRICE_GOODS", 0);
    public static final StoreOperationItemType SPECIAL_OFFER_GOODS = new StoreOperationItemType("SPECIAL_OFFER_GOODS", 1);
    public static final StoreOperationItemType FULL_REDUCTION_GOODS = new StoreOperationItemType("FULL_REDUCTION_GOODS", 2);
    public static final StoreOperationItemType SAVE_MONEY_COUPON_BAG = new StoreOperationItemType("SAVE_MONEY_COUPON_BAG", 3);
    public static final StoreOperationItemType COUPON_CENTER = new StoreOperationItemType("COUPON_CENTER", 4);
    public static final StoreOperationItemType GROUP_BUYING_COUPON = new StoreOperationItemType("GROUP_BUYING_COUPON", 5);
    public static final StoreOperationItemType TO_STORE = new StoreOperationItemType("TO_STORE", 6);

    private static final /* synthetic */ StoreOperationItemType[] $values() {
        return new StoreOperationItemType[]{MEMBERSHIP_PRICE_GOODS, SPECIAL_OFFER_GOODS, FULL_REDUCTION_GOODS, SAVE_MONEY_COUPON_BAG, COUPON_CENTER, GROUP_BUYING_COUPON, TO_STORE};
    }

    @NotNull
    public static EnumEntries<StoreOperationItemType> getEntries() {
        return $ENTRIES;
    }

    public static StoreOperationItemType valueOf(String str) {
        return (StoreOperationItemType) Enum.valueOf(StoreOperationItemType.class, str);
    }

    public static StoreOperationItemType[] values() {
        return (StoreOperationItemType[]) $VALUES.clone();
    }

    private StoreOperationItemType(String str, int i) {
    }

    static {
        StoreOperationItemType[] storeOperationItemTypeArr$values = $values();
        $VALUES = storeOperationItemTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(storeOperationItemTypeArr$values);
    }
}
