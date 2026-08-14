package com.tmall.campus.community.topic.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: VotePostViewSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/community/topic/bean/VotePostViewSource;", "", "(Ljava/lang/String;I)V", "POPUP", "FEEDS", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class VotePostViewSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VotePostViewSource[] $VALUES;
    public static final VotePostViewSource POPUP = new VotePostViewSource("POPUP", 0);
    public static final VotePostViewSource FEEDS = new VotePostViewSource("FEEDS", 1);

    private static final /* synthetic */ VotePostViewSource[] $values() {
        return new VotePostViewSource[]{POPUP, FEEDS};
    }

    @NotNull
    public static EnumEntries<VotePostViewSource> getEntries() {
        return $ENTRIES;
    }

    public static VotePostViewSource valueOf(String str) {
        return (VotePostViewSource) Enum.valueOf(VotePostViewSource.class, str);
    }

    public static VotePostViewSource[] values() {
        return (VotePostViewSource[]) $VALUES.clone();
    }

    private VotePostViewSource(String str, int i) {
    }

    static {
        VotePostViewSource[] votePostViewSourceArr$values = $values();
        $VALUES = votePostViewSourceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(votePostViewSourceArr$values);
    }
}
