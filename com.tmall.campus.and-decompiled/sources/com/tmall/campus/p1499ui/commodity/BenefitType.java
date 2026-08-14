package com.tmall.campus.p1499ui.commodity;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: BenefitType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/ui/commodity/BenefitType;", "", "(Ljava/lang/String;I)V", "POINT_GIFT", "EDUCATION_DISCOUNT", "STUDENT_EXCLUSIVE", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class BenefitType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BenefitType[] $VALUES;
    public static final BenefitType POINT_GIFT = new BenefitType("POINT_GIFT", 0);
    public static final BenefitType EDUCATION_DISCOUNT = new BenefitType("EDUCATION_DISCOUNT", 1);
    public static final BenefitType STUDENT_EXCLUSIVE = new BenefitType("STUDENT_EXCLUSIVE", 2);

    private static final /* synthetic */ BenefitType[] $values() {
        return new BenefitType[]{POINT_GIFT, EDUCATION_DISCOUNT, STUDENT_EXCLUSIVE};
    }

    @NotNull
    public static EnumEntries<BenefitType> getEntries() {
        return $ENTRIES;
    }

    public static BenefitType valueOf(String str) {
        return (BenefitType) Enum.valueOf(BenefitType.class, str);
    }

    public static BenefitType[] values() {
        return (BenefitType[]) $VALUES.clone();
    }

    private BenefitType(String str, int i) {
    }

    static {
        BenefitType[] benefitTypeArr$values = $values();
        $VALUES = benefitTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(benefitTypeArr$values);
    }
}
