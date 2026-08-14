package com.tmall.campus.community.community.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CommunityTabType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/community/community/bean/CommunityTabType;", "", "(Ljava/lang/String;I)V", "PARTNER_SQUARE", "HOT_TOPIC", "WEB", "TOPIC_DETAIL", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CommunityTabType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CommunityTabType[] $VALUES;
    public static final CommunityTabType PARTNER_SQUARE = new CommunityTabType("PARTNER_SQUARE", 0);
    public static final CommunityTabType HOT_TOPIC = new CommunityTabType("HOT_TOPIC", 1);
    public static final CommunityTabType WEB = new CommunityTabType("WEB", 2);
    public static final CommunityTabType TOPIC_DETAIL = new CommunityTabType("TOPIC_DETAIL", 3);

    private static final /* synthetic */ CommunityTabType[] $values() {
        return new CommunityTabType[]{PARTNER_SQUARE, HOT_TOPIC, WEB, TOPIC_DETAIL};
    }

    @NotNull
    public static EnumEntries<CommunityTabType> getEntries() {
        return $ENTRIES;
    }

    public static CommunityTabType valueOf(String str) {
        return (CommunityTabType) Enum.valueOf(CommunityTabType.class, str);
    }

    public static CommunityTabType[] values() {
        return (CommunityTabType[]) $VALUES.clone();
    }

    private CommunityTabType(String str, int i) {
    }

    static {
        CommunityTabType[] communityTabTypeArr$values = $values();
        $VALUES = communityTabTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(communityTabTypeArr$values);
    }
}
