package com.tmall.campus.profile.p1496ui;

import com.tmall.campus.profile.R$drawable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ProfileMemberType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BO\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000ej\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/ProfileMemberType;", "", "nicknameColor", "", "numberColor", "labelColor", "capsuleBackgroundRes", "capsuleTextColor", "campusNameColor", "profileArrowRes", "authArrowRes", "avatarBorderColor", "(Ljava/lang/String;IIIIIIIIII)V", "getAuthArrowRes", "()I", "getAvatarBorderColor", "getCampusNameColor", "getCapsuleBackgroundRes", "getCapsuleTextColor", "getLabelColor", "getNicknameColor", "getNumberColor", "getProfileArrowRes", "NONE", "VIP", "SVIP", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ProfileMemberType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ProfileMemberType[] $VALUES;
    private final int authArrowRes;
    private final int avatarBorderColor;
    private final int campusNameColor;
    private final int capsuleBackgroundRes;
    private final int capsuleTextColor;
    private final int labelColor;
    private final int nicknameColor;
    private final int numberColor;
    private final int profileArrowRes;
    public static final ProfileMemberType NONE = new ProfileMemberType("NONE", 0, -13155491, -13155491, -10066330, R$drawable.bg_auth_capsule_default, -1, -10066330, R$drawable.ic_round_right_arrow_dark, com.tmall.campus.p1499ui.R$drawable.ic_right_arrow, -1);
    public static final ProfileMemberType VIP = new ProfileMemberType("VIP", 1, -799042, -1, -2130706433, R$drawable.bg_auth_capsule_vip, -5935016, -855638017, R$drawable.ic_round_right_arrow_white, R$drawable.ic_auth_arrow_vip, -799042);
    public static final ProfileMemberType SVIP = new ProfileMemberType("SVIP", 2, -8199, -1, -2130706433, R$drawable.bg_auth_capsule_svip, -11386489, -855638017, R$drawable.ic_round_right_arrow_white, R$drawable.ic_auth_arrow_svip, -8199);

    private static final /* synthetic */ ProfileMemberType[] $values() {
        return new ProfileMemberType[]{NONE, VIP, SVIP};
    }

    @NotNull
    public static EnumEntries<ProfileMemberType> getEntries() {
        return $ENTRIES;
    }

    public static ProfileMemberType valueOf(String str) {
        return (ProfileMemberType) Enum.valueOf(ProfileMemberType.class, str);
    }

    public static ProfileMemberType[] values() {
        return (ProfileMemberType[]) $VALUES.clone();
    }

    private ProfileMemberType(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.nicknameColor = i2;
        this.numberColor = i3;
        this.labelColor = i4;
        this.capsuleBackgroundRes = i5;
        this.capsuleTextColor = i6;
        this.campusNameColor = i7;
        this.profileArrowRes = i8;
        this.authArrowRes = i9;
        this.avatarBorderColor = i10;
    }

    public final int getNicknameColor() {
        return this.nicknameColor;
    }

    public final int getNumberColor() {
        return this.numberColor;
    }

    public final int getLabelColor() {
        return this.labelColor;
    }

    public final int getCapsuleBackgroundRes() {
        return this.capsuleBackgroundRes;
    }

    public final int getCapsuleTextColor() {
        return this.capsuleTextColor;
    }

    public final int getCampusNameColor() {
        return this.campusNameColor;
    }

    public final int getProfileArrowRes() {
        return this.profileArrowRes;
    }

    public final int getAuthArrowRes() {
        return this.authArrowRes;
    }

    public final int getAvatarBorderColor() {
        return this.avatarBorderColor;
    }

    static {
        ProfileMemberType[] profileMemberTypeArr$values = $values();
        $VALUES = profileMemberTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(profileMemberTypeArr$values);
    }
}
