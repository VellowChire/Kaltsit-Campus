package com.tmall.campus.community.topic.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: UserRankStatus.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/community/topic/bean/UserRankStatus;", "", "(Ljava/lang/String;I)V", "NOT_PARTICIPATED", "VOTE_ACTIVE_PARTICIPATING", "VOTE_ENDED_ON_LIST", "VOTE_ENDED_NOT_ON_LIST", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class UserRankStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UserRankStatus[] $VALUES;
    public static final UserRankStatus NOT_PARTICIPATED = new UserRankStatus("NOT_PARTICIPATED", 0);
    public static final UserRankStatus VOTE_ACTIVE_PARTICIPATING = new UserRankStatus("VOTE_ACTIVE_PARTICIPATING", 1);
    public static final UserRankStatus VOTE_ENDED_ON_LIST = new UserRankStatus("VOTE_ENDED_ON_LIST", 2);
    public static final UserRankStatus VOTE_ENDED_NOT_ON_LIST = new UserRankStatus("VOTE_ENDED_NOT_ON_LIST", 3);

    private static final /* synthetic */ UserRankStatus[] $values() {
        return new UserRankStatus[]{NOT_PARTICIPATED, VOTE_ACTIVE_PARTICIPATING, VOTE_ENDED_ON_LIST, VOTE_ENDED_NOT_ON_LIST};
    }

    @NotNull
    public static EnumEntries<UserRankStatus> getEntries() {
        return $ENTRIES;
    }

    public static UserRankStatus valueOf(String str) {
        return (UserRankStatus) Enum.valueOf(UserRankStatus.class, str);
    }

    public static UserRankStatus[] values() {
        return (UserRankStatus[]) $VALUES.clone();
    }

    private UserRankStatus(String str, int i) {
    }

    static {
        UserRankStatus[] userRankStatusArr$values = $values();
        $VALUES = userRankStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(userRankStatusArr$values);
    }
}
