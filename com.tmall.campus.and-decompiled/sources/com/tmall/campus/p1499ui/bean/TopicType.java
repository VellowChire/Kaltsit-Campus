package com.tmall.campus.p1499ui.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TopicType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/TopicType;", "", "(Ljava/lang/String;I)V", "POST_VOTE", "NORMAL", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class TopicType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TopicType[] $VALUES;
    public static final TopicType POST_VOTE = new TopicType("POST_VOTE", 0);
    public static final TopicType NORMAL = new TopicType("NORMAL", 1);

    private static final /* synthetic */ TopicType[] $values() {
        return new TopicType[]{POST_VOTE, NORMAL};
    }

    @NotNull
    public static EnumEntries<TopicType> getEntries() {
        return $ENTRIES;
    }

    public static TopicType valueOf(String str) {
        return (TopicType) Enum.valueOf(TopicType.class, str);
    }

    public static TopicType[] values() {
        return (TopicType[]) $VALUES.clone();
    }

    private TopicType(String str, int i) {
    }

    static {
        TopicType[] topicTypeArr$values = $values();
        $VALUES = topicTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(topicTypeArr$values);
    }
}
