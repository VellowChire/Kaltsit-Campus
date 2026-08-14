package com.tmall.campus.profile.p1496ui.paidvip;

import com.tmall.campus.profile.R$drawable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: OtherBenefitsTheme.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B/\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/paidvip/OtherBenefitsTheme;", "", "cardBackgroundRes", "", "titleColor", "titleIconRes", "benefitItemBackgroundRes", "benefitNameColor", "(Ljava/lang/String;IIIIII)V", "getBenefitItemBackgroundRes", "()I", "getBenefitNameColor", "getCardBackgroundRes", "getTitleColor", "getTitleIconRes", "UNAUTHED", "AUTHED", "VIP", "SVIP", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class OtherBenefitsTheme {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OtherBenefitsTheme[] $VALUES;
    private final int benefitItemBackgroundRes;
    private final int benefitNameColor;
    private final int cardBackgroundRes;
    private final int titleColor;
    private final int titleIconRes;
    public static final OtherBenefitsTheme UNAUTHED = new OtherBenefitsTheme("UNAUTHED", 0, R$drawable.bg_paid_vip_card_unauthed, -10720372, R$drawable.ic_other_benefits_unauth, R$drawable.bg_other_benefit_item_unauthed, -10656630);
    public static final OtherBenefitsTheme AUTHED = new OtherBenefitsTheme("AUTHED", 1, R$drawable.bg_paid_vip_card_authed, -8108205, R$drawable.ic_other_benefits_auth, R$drawable.bg_other_benefit_item_authed, -9094327);
    public static final OtherBenefitsTheme VIP = new OtherBenefitsTheme("VIP", 2, R$drawable.bg_paid_vip_card_vip, -9011, R$drawable.ic_other_benefits_vip, R$drawable.bg_other_benefit_item_vip, -4390);
    public static final OtherBenefitsTheme SVIP = new OtherBenefitsTheme("SVIP", 3, R$drawable.bg_paid_vip_card_svip, -8199, R$drawable.ic_other_benefits_svip, R$drawable.bg_other_benefit_item_svip, -1844481);

    private static final /* synthetic */ OtherBenefitsTheme[] $values() {
        return new OtherBenefitsTheme[]{UNAUTHED, AUTHED, VIP, SVIP};
    }

    @NotNull
    public static EnumEntries<OtherBenefitsTheme> getEntries() {
        return $ENTRIES;
    }

    public static OtherBenefitsTheme valueOf(String str) {
        return (OtherBenefitsTheme) Enum.valueOf(OtherBenefitsTheme.class, str);
    }

    public static OtherBenefitsTheme[] values() {
        return (OtherBenefitsTheme[]) $VALUES.clone();
    }

    private OtherBenefitsTheme(String str, int i, int i2, int i3, int i4, int i5, int i6) {
        this.cardBackgroundRes = i2;
        this.titleColor = i3;
        this.titleIconRes = i4;
        this.benefitItemBackgroundRes = i5;
        this.benefitNameColor = i6;
    }

    public final int getCardBackgroundRes() {
        return this.cardBackgroundRes;
    }

    public final int getTitleColor() {
        return this.titleColor;
    }

    public final int getTitleIconRes() {
        return this.titleIconRes;
    }

    public final int getBenefitItemBackgroundRes() {
        return this.benefitItemBackgroundRes;
    }

    public final int getBenefitNameColor() {
        return this.benefitNameColor;
    }

    static {
        OtherBenefitsTheme[] otherBenefitsThemeArr$values = $values();
        $VALUES = otherBenefitsThemeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(otherBenefitsThemeArr$values);
    }
}
