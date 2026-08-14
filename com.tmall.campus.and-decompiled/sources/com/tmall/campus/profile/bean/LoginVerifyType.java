package com.tmall.campus.profile.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: LoginVerifyType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/LoginVerifyType;", "", "(Ljava/lang/String;I)V", "BLOCK", "CHAT", "USER_REPORT", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class LoginVerifyType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LoginVerifyType[] $VALUES;
    public static final LoginVerifyType BLOCK = new LoginVerifyType("BLOCK", 0);
    public static final LoginVerifyType CHAT = new LoginVerifyType("CHAT", 1);
    public static final LoginVerifyType USER_REPORT = new LoginVerifyType("USER_REPORT", 2);

    private static final /* synthetic */ LoginVerifyType[] $values() {
        return new LoginVerifyType[]{BLOCK, CHAT, USER_REPORT};
    }

    @NotNull
    public static EnumEntries<LoginVerifyType> getEntries() {
        return $ENTRIES;
    }

    public static LoginVerifyType valueOf(String str) {
        return (LoginVerifyType) Enum.valueOf(LoginVerifyType.class, str);
    }

    public static LoginVerifyType[] values() {
        return (LoginVerifyType[]) $VALUES.clone();
    }

    private LoginVerifyType(String str, int i) {
    }

    static {
        LoginVerifyType[] loginVerifyTypeArr$values = $values();
        $VALUES = loginVerifyTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(loginVerifyTypeArr$values);
    }
}
