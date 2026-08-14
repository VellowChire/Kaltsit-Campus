package com.tmall.campus.community.post;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PublishType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/community/post/PublishType;", "", "(Ljava/lang/String;I)V", "CUSTOM_POST", "SYSTEM_POST", "AI_POST", "SECOND_HAND_TRADE", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PublishType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PublishType[] $VALUES;
    public static final PublishType CUSTOM_POST = new PublishType("CUSTOM_POST", 0);
    public static final PublishType SYSTEM_POST = new PublishType("SYSTEM_POST", 1);
    public static final PublishType AI_POST = new PublishType("AI_POST", 2);
    public static final PublishType SECOND_HAND_TRADE = new PublishType("SECOND_HAND_TRADE", 3);

    private static final /* synthetic */ PublishType[] $values() {
        return new PublishType[]{CUSTOM_POST, SYSTEM_POST, AI_POST, SECOND_HAND_TRADE};
    }

    @NotNull
    public static EnumEntries<PublishType> getEntries() {
        return $ENTRIES;
    }

    public static PublishType valueOf(String str) {
        return (PublishType) Enum.valueOf(PublishType.class, str);
    }

    public static PublishType[] values() {
        return (PublishType[]) $VALUES.clone();
    }

    private PublishType(String str, int i) {
    }

    static {
        PublishType[] publishTypeArr$values = $values();
        $VALUES = publishTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(publishTypeArr$values);
    }
}
