package com.tmall.campus.profile.p1496ui.paidvip;

import com.tmall.campus.profile.R$drawable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DailyCouponTheme.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BG\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\rj\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/paidvip/DailyCouponTheme;", "", "cardBackgroundRes", "", "titleColor", "couponItemBackgroundRes", "couponNameColor", "couponCountColor", "couponNameColor1", "couponCountColor1", "titleIconRes", "(Ljava/lang/String;IIIIIIIII)V", "getCardBackgroundRes", "()I", "getCouponCountColor", "getCouponCountColor1", "getCouponItemBackgroundRes", "getCouponNameColor", "getCouponNameColor1", "getTitleColor", "getTitleIconRes", "UNAUTHED", "AUTHED", "VIP", "SVIP", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class DailyCouponTheme {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DailyCouponTheme[] $VALUES;
    private final int cardBackgroundRes;
    private final int couponCountColor;
    private final int couponCountColor1;
    private final int couponItemBackgroundRes;
    private final int couponNameColor;
    private final int couponNameColor1;
    private final int titleColor;
    private final int titleIconRes;
    public static final DailyCouponTheme UNAUTHED = new DailyCouponTheme("UNAUTHED", 0, R$drawable.bg_paid_vip_card_unauthed, -10720372, R$drawable.bg_daily_coupon_item_default, -9876181, -4289457, -10656630, -6710887, R$drawable.ic_daily_coupon_unauth);
    public static final DailyCouponTheme AUTHED = new DailyCouponTheme("AUTHED", 1, R$drawable.bg_paid_vip_card_authed, -8108205, R$drawable.bg_daily_coupon_item_default, -9876181, -4289457, -9094327, -6710887, R$drawable.ic_daily_coupon_auth);
    public static final DailyCouponTheme VIP = new DailyCouponTheme("VIP", 2, R$drawable.bg_paid_vip_card_vip, -9011, R$drawable.bg_daily_coupon_item_vip, -9876181, -4289457, -4390, -1493172225, R$drawable.ic_daily_coupon_vip);
    public static final DailyCouponTheme SVIP = new DailyCouponTheme("SVIP", 3, R$drawable.bg_paid_vip_card_svip, -8199, R$drawable.bg_daily_coupon_item_svip, -12371080, -8095033, -1844481, -1493172225, R$drawable.ic_daily_coupon_svip);

    private static final /* synthetic */ DailyCouponTheme[] $values() {
        return new DailyCouponTheme[]{UNAUTHED, AUTHED, VIP, SVIP};
    }

    @NotNull
    public static EnumEntries<DailyCouponTheme> getEntries() {
        return $ENTRIES;
    }

    public static DailyCouponTheme valueOf(String str) {
        return (DailyCouponTheme) Enum.valueOf(DailyCouponTheme.class, str);
    }

    public static DailyCouponTheme[] values() {
        return (DailyCouponTheme[]) $VALUES.clone();
    }

    private DailyCouponTheme(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.cardBackgroundRes = i2;
        this.titleColor = i3;
        this.couponItemBackgroundRes = i4;
        this.couponNameColor = i5;
        this.couponCountColor = i6;
        this.couponNameColor1 = i7;
        this.couponCountColor1 = i8;
        this.titleIconRes = i9;
    }

    public final int getCardBackgroundRes() {
        return this.cardBackgroundRes;
    }

    public final int getTitleColor() {
        return this.titleColor;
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

    public final int getTitleIconRes() {
        return this.titleIconRes;
    }

    static {
        DailyCouponTheme[] dailyCouponThemeArr$values = $values();
        $VALUES = dailyCouponThemeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(dailyCouponThemeArr$values);
    }
}
