package com.tmall.campus.community.post.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AIType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/community/post/enums/AIType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "AI_PHOTO", "AI_WRITE", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AIType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AIType[] $VALUES;
    public static final AIType AI_PHOTO = new AIType("AI_PHOTO", 0, "AI_PHOTO");
    public static final AIType AI_WRITE = new AIType("AI_WRITE", 1, "AI_WRITE");

    @NotNull
    private final String type;

    private static final /* synthetic */ AIType[] $values() {
        return new AIType[]{AI_PHOTO, AI_WRITE};
    }

    @NotNull
    public static EnumEntries<AIType> getEntries() {
        return $ENTRIES;
    }

    public static AIType valueOf(String str) {
        return (AIType) Enum.valueOf(AIType.class, str);
    }

    public static AIType[] values() {
        return (AIType[]) $VALUES.clone();
    }

    private AIType(String str, int i, String str2) {
        this.type = str2;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    static {
        AIType[] aITypeArr$values = $values();
        $VALUES = aITypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(aITypeArr$values);
    }
}
