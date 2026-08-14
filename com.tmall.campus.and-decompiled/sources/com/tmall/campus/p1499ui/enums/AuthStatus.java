package com.tmall.campus.p1499ui.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AuthStatus.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/ui/enums/AuthStatus;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NOT_AUTHENTICATE", "UNDER_REVIEW", "AUTHENTICATED", "AUTHENTICATE_FAILED", "AUTH_EXPIRE", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AuthStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AuthStatus[] $VALUES;

    @NotNull
    private final String value;
    public static final AuthStatus NOT_AUTHENTICATE = new AuthStatus("NOT_AUTHENTICATE", 0, "authNever");
    public static final AuthStatus UNDER_REVIEW = new AuthStatus("UNDER_REVIEW", 1, "authIn");
    public static final AuthStatus AUTHENTICATED = new AuthStatus("AUTHENTICATED", 2, "authSuccess");
    public static final AuthStatus AUTHENTICATE_FAILED = new AuthStatus("AUTHENTICATE_FAILED", 3, "authFail");
    public static final AuthStatus AUTH_EXPIRE = new AuthStatus("AUTH_EXPIRE", 4, "authExpire");

    private static final /* synthetic */ AuthStatus[] $values() {
        return new AuthStatus[]{NOT_AUTHENTICATE, UNDER_REVIEW, AUTHENTICATED, AUTHENTICATE_FAILED, AUTH_EXPIRE};
    }

    @NotNull
    public static EnumEntries<AuthStatus> getEntries() {
        return $ENTRIES;
    }

    public static AuthStatus valueOf(String str) {
        return (AuthStatus) Enum.valueOf(AuthStatus.class, str);
    }

    public static AuthStatus[] values() {
        return (AuthStatus[]) $VALUES.clone();
    }

    private AuthStatus(String str, int i, String str2) {
        this.value = str2;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    static {
        AuthStatus[] authStatusArr$values = $values();
        $VALUES = authStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(authStatusArr$values);
    }
}
