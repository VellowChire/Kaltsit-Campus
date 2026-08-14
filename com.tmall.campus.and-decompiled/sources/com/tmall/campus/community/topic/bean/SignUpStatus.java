package com.tmall.campus.community.topic.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SignUpStatus.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/community/topic/bean/SignUpStatus;", "", "(Ljava/lang/String;I)V", "JOIN", "PENDING", "REJOIN", "DONE", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SignUpStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SignUpStatus[] $VALUES;
    public static final SignUpStatus JOIN = new SignUpStatus("JOIN", 0);
    public static final SignUpStatus PENDING = new SignUpStatus("PENDING", 1);
    public static final SignUpStatus REJOIN = new SignUpStatus("REJOIN", 2);
    public static final SignUpStatus DONE = new SignUpStatus("DONE", 3);

    private static final /* synthetic */ SignUpStatus[] $values() {
        return new SignUpStatus[]{JOIN, PENDING, REJOIN, DONE};
    }

    @NotNull
    public static EnumEntries<SignUpStatus> getEntries() {
        return $ENTRIES;
    }

    public static SignUpStatus valueOf(String str) {
        return (SignUpStatus) Enum.valueOf(SignUpStatus.class, str);
    }

    public static SignUpStatus[] values() {
        return (SignUpStatus[]) $VALUES.clone();
    }

    private SignUpStatus(String str, int i) {
    }

    static {
        SignUpStatus[] signUpStatusArr$values = $values();
        $VALUES = signUpStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(signUpStatusArr$values);
    }
}
