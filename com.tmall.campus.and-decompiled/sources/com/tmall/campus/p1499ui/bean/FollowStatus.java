package com.tmall.campus.p1499ui.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: FollowStatus.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/FollowStatus;", "", "status", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "UNKNOWN", "FOLLOWED", "UNFOLLOW", "FANS_FOLLOWED", "ALL_FOLLOWED", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class FollowStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FollowStatus[] $VALUES;

    @NotNull
    private final String status;
    public static final FollowStatus UNKNOWN = new FollowStatus("UNKNOWN", 0, "UNKNOWN");
    public static final FollowStatus FOLLOWED = new FollowStatus("FOLLOWED", 1, "FOLLOWED");
    public static final FollowStatus UNFOLLOW = new FollowStatus("UNFOLLOW", 2, "UNFOLLOW");
    public static final FollowStatus FANS_FOLLOWED = new FollowStatus("FANS_FOLLOWED", 3, "FANS_FOLLOWED");
    public static final FollowStatus ALL_FOLLOWED = new FollowStatus("ALL_FOLLOWED", 4, "ALL_FOLLOWED");

    private static final /* synthetic */ FollowStatus[] $values() {
        return new FollowStatus[]{UNKNOWN, FOLLOWED, UNFOLLOW, FANS_FOLLOWED, ALL_FOLLOWED};
    }

    @NotNull
    public static EnumEntries<FollowStatus> getEntries() {
        return $ENTRIES;
    }

    public static FollowStatus valueOf(String str) {
        return (FollowStatus) Enum.valueOf(FollowStatus.class, str);
    }

    public static FollowStatus[] values() {
        return (FollowStatus[]) $VALUES.clone();
    }

    private FollowStatus(String str, int i, String str2) {
        this.status = str2;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    static {
        FollowStatus[] followStatusArr$values = $values();
        $VALUES = followStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(followStatusArr$values);
    }
}
