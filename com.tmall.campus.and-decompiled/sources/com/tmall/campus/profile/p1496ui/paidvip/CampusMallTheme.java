package com.tmall.campus.profile.p1496ui.paidvip;

import com.tmall.campus.profile.R$drawable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CampusMallTheme.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BO\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000ej\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/paidvip/CampusMallTheme;", "", "cardBackgroundRes", "", "mallOffRes", "titleColor", "titleIconRes", "couponItemBackgroundRes", "couponNameColor", "couponCountColor", "couponNameColor1", "couponCountColor1", "(Ljava/lang/String;IIIIIIIIII)V", "getCardBackgroundRes", "()I", "getCouponCountColor", "getCouponCountColor1", "getCouponItemBackgroundRes", "getCouponNameColor", "getCouponNameColor1", "getMallOffRes", "getTitleColor", "getTitleIconRes", "UNAUTHED", "AUTHED", "VIP", "SVIP", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CampusMallTheme {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CampusMallTheme[] $VALUES;
    private final int cardBackgroundRes;
    private final int couponCountColor;
    private final int couponCountColor1;
    private final int couponItemBackgroundRes;
    private final int couponNameColor;
    private final int couponNameColor1;
    private final int mallOffRes;
    private final int titleColor;
    private final int titleIconRes;
    public static final CampusMallTheme UNAUTHED = new CampusMallTheme("UNAUTHED", 0, R$drawable.bg_paid_vip_card_unauthed, R$drawable.ic_mall_off_auth, -10720372, R$drawable.ic_campus_mall_unauth, R$drawable.bg_daily_coupon_item_default, -9876181, -4289457, -10656630, -6710887);
    public static final CampusMallTheme AUTHED = new CampusMallTheme("AUTHED", 1, R$drawable.bg_paid_vip_card_authed, R$drawable.ic_mall_off_auth, -8108205, R$drawable.ic_campus_mall_auth, R$drawable.bg_daily_coupon_item_default, -9876181, -4289457, -9094327, -6710887);
    public static final CampusMallTheme VIP = new CampusMallTheme("VIP", 2, R$drawable.bg_paid_vip_card_vip, R$drawable.ic_mall_off_vip, -9011, R$drawable.ic_campus_mall_vip, R$drawable.bg_daily_coupon_item_vip, -9876181, -4289457, -4390, -1493172225);
    public static final CampusMallTheme SVIP = new CampusMallTheme("SVIP", 3, R$drawable.bg_paid_vip_card_svip, R$drawable.ic_mall_off_svip, -8199, R$drawable.ic_campus_mall_svip, R$drawable.bg_daily_coupon_item_svip, -12371080, -8095033, -1844481, -1493172225);

    private static final /* synthetic */ CampusMallTheme[] $values() {
        return new CampusMallTheme[]{UNAUTHED, AUTHED, VIP, SVIP};
    }

    @NotNull
    public static EnumEntries<CampusMallTheme> getEntries() {
        return $ENTRIES;
    }

    public static CampusMallTheme valueOf(String str) {
        return (CampusMallTheme) Enum.valueOf(CampusMallTheme.class, str);
    }

    public static CampusMallTheme[] values() {
        return (CampusMallTheme[]) $VALUES.clone();
    }

    private CampusMallTheme(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.cardBackgroundRes = i2;
        this.mallOffRes = i3;
        this.titleColor = i4;
        this.titleIconRes = i5;
        this.couponItemBackgroundRes = i6;
        this.couponNameColor = i7;
        this.couponCountColor = i8;
        this.couponNameColor1 = i9;
        this.couponCountColor1 = i10;
    }

    public final int getCardBackgroundRes() {
        return this.cardBackgroundRes;
    }

    public final int getMallOffRes() {
        return this.mallOffRes;
    }

    public final int getTitleColor() {
        return this.titleColor;
    }

    public final int getTitleIconRes() {
        return this.titleIconRes;
    }

    public final int getCouponItemBackgroundRes() {
        return this.couponItemBackgroundRes;
    }

    public final int getCouponNameColor() {
        return this.couponNameColor;
    }

    public final int getCouponCountColor() {
        return this.couponCountColor;
    }

    public final int getCouponNameColor1() {
        return this.couponNameColor1;
    }

    public final int getCouponCountColor1() {
        return this.couponCountColor1;
    }

    static {
        CampusMallTheme[] campusMallThemeArr$values = $values();
        $VALUES = campusMallThemeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(campusMallThemeArr$values);
    }
}
