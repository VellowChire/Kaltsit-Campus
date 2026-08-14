package com.tmall.campus.community.topic.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: VotePostType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/community/topic/bean/VotePostType;", "", "(Ljava/lang/String;I)V", "VOTE", "DISCUSS", "SEARCH", "RANK", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class VotePostType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VotePostType[] $VALUES;
    public static final VotePostType VOTE = new VotePostType("VOTE", 0);
    public static final VotePostType DISCUSS = new VotePostType("DISCUSS", 1);
    public static final VotePostType SEARCH = new VotePostType("SEARCH", 2);
    public static final VotePostType RANK = new VotePostType("RANK", 3);

    private static final /* synthetic */ VotePostType[] $values() {
        return new VotePostType[]{VOTE, DISCUSS, SEARCH, RANK};
    }

    @NotNull
    public static EnumEntries<VotePostType> getEntries() {
        return $ENTRIES;
    }

    public static VotePostType valueOf(String str) {
        return (VotePostType) Enum.valueOf(VotePostType.class, str);
    }

    public static VotePostType[] values() {
        return (VotePostType[]) $VALUES.clone();
    }

    private VotePostType(String str, int i) {
    }

    static {
        VotePostType[] votePostTypeArr$values = $values();
        $VALUES = votePostTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(votePostTypeArr$values);
    }
}
