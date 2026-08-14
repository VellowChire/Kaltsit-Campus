package com.tmall.campus.profile.p1496ui.paidvip;

import com.tmall.campus.profile.R$drawable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ExclusiveTheme.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B?\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fj\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/paidvip/ExclusiveTheme;", "", "cardBackgroundRes", "", "titleIconRes", "privilegeItemBackgroundRes", "privilegeNameColor", "privilegeDescColor", "privilegeNameColor1", "privilegeDescColor1", "(Ljava/lang/String;IIIIIIII)V", "getCardBackgroundRes", "()I", "getPrivilegeDescColor", "getPrivilegeDescColor1", "getPrivilegeItemBackgroundRes", "getPrivilegeNameColor", "getPrivilegeNameColor1", "getTitleIconRes", "UNAUTHED", "AUTHED", "SVIP", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ExclusiveTheme {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ExclusiveTheme[] $VALUES;
    private final int cardBackgroundRes;
    private final int privilegeDescColor;
    private final int privilegeDescColor1;
    private final int privilegeItemBackgroundRes;
    private final int privilegeNameColor;
    private final int privilegeNameColor1;
    private final int titleIconRes;
    public static final ExclusiveTheme UNAUTHED = new ExclusiveTheme("UNAUTHED", 0, R$drawable.bg_paid_vip_card_unauthed, R$drawable.ic_exclusive_auth, R$drawable.bg_exclusive_item_default, -9876181, -4289457, -10656630, -6710887);
    public static final ExclusiveTheme AUTHED = new ExclusiveTheme("AUTHED", 1, R$drawable.bg_paid_vip_card_authed, R$drawable.ic_exclusive_auth, R$drawable.bg_exclusive_item_default, -9876181, -4289457, -9094327, -6710887);
    public static final ExclusiveTheme SVIP = new ExclusiveTheme("SVIP", 2, R$drawable.bg_paid_vip_card_svip, R$drawable.ic_exclusive_svip, R$drawable.bg_exclusive_item_svip, -12371080, -8095033, -1844481, -1493172225);

    private static final /* synthetic */ ExclusiveTheme[] $values() {
        return new ExclusiveTheme[]{UNAUTHED, AUTHED, SVIP};
    }

    @NotNull
    public static EnumEntries<ExclusiveTheme> getEntries() {
        return $ENTRIES;
    }

    public static ExclusiveTheme valueOf(String str) {
        return (ExclusiveTheme) Enum.valueOf(ExclusiveTheme.class, str);
    }

    public static ExclusiveTheme[] values() {
        return (ExclusiveTheme[]) $VALUES.clone();
    }

    private ExclusiveTheme(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.cardBackgroundRes = i2;
        this.titleIconRes = i3;
        this.privilegeItemBackgroundRes = i4;
        this.privilegeNameColor = i5;
        this.privilegeDescColor = i6;
        this.privilegeNameColor1 = i7;
        this.privilegeDescColor1 = i8;
    }

    public final int getCardBackgroundRes() {
        return this.cardBackgroundRes;
    }

    public final int getTitleIconRes() {
        return this.titleIconRes;
    }

    public final int getPrivilegeItemBackgroundRes() {
        return this.privilegeItemBackgroundRes;
    }

    public final int getPrivilegeNameColor() {
        return this.privilegeNameColor;
    }

    public final int getPrivilegeDescColor() {
        return this.privilegeDescColor;
    }

    public final int getPrivilegeNameColor1() {
        return this.privilegeNameColor1;
    }

    public final int getPrivilegeDescColor1() {
        return this.privilegeDescColor1;
    }

    static {
        ExclusiveTheme[] exclusiveThemeArr$values = $values();
        $VALUES = exclusiveThemeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(exclusiveThemeArr$values);
    }
}
