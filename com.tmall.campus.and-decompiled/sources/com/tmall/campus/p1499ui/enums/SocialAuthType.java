package com.tmall.campus.p1499ui.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SocialAuthType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/ui/enums/SocialAuthType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "OFFICIAL_ACCOUNT", "STAR_ACCOUNT", "FAVORITE_ACCOUNT", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SocialAuthType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SocialAuthType[] $VALUES;

    @NotNull
    private final String value;
    public static final SocialAuthType OFFICIAL_ACCOUNT = new SocialAuthType("OFFICIAL_ACCOUNT", 0, "OFFICIAL_ACCOUNT");
    public static final SocialAuthType STAR_ACCOUNT = new SocialAuthType("STAR_ACCOUNT", 1, "STAR_ACCOUNT");
    public static final SocialAuthType FAVORITE_ACCOUNT = new SocialAuthType("FAVORITE_ACCOUNT", 2, "FAVORITE_ACCOUNT");

    private static final /* synthetic */ SocialAuthType[] $values() {
        return new SocialAuthType[]{OFFICIAL_ACCOUNT, STAR_ACCOUNT, FAVORITE_ACCOUNT};
    }

    @NotNull
    public static EnumEntries<SocialAuthType> getEntries() {
        return $ENTRIES;
    }

    public static SocialAuthType valueOf(String str) {
        return (SocialAuthType) Enum.valueOf(SocialAuthType.class, str);
    }

    public static SocialAuthType[] values() {
        return (SocialAuthType[]) $VALUES.clone();
    }

    private SocialAuthType(String str, int i, String str2) {
        this.value = str2;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    static {
        SocialAuthType[] socialAuthTypeArr$values = $values();
        $VALUES = socialAuthTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(socialAuthTypeArr$values);
    }
}
