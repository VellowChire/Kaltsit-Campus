package com.tmall.campus.community;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PostTabType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/community/PostTabType;", "", "type", "", "(Ljava/lang/String;II)V", "getType", "()I", "FOLLOW_TAB", "FIND_TAB", "SAME_CITY", "SAME_CAMPUS", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PostTabType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PostTabType[] $VALUES;
    private final int type;
    public static final PostTabType FOLLOW_TAB = new PostTabType("FOLLOW_TAB", 0, 1);
    public static final PostTabType FIND_TAB = new PostTabType("FIND_TAB", 1, 2);
    public static final PostTabType SAME_CITY = new PostTabType("SAME_CITY", 2, 3);
    public static final PostTabType SAME_CAMPUS = new PostTabType("SAME_CAMPUS", 3, 4);

    private static final /* synthetic */ PostTabType[] $values() {
        return new PostTabType[]{FOLLOW_TAB, FIND_TAB, SAME_CITY, SAME_CAMPUS};
    }

    @NotNull
    public static EnumEntries<PostTabType> getEntries() {
        return $ENTRIES;
    }

    public static PostTabType valueOf(String str) {
        return (PostTabType) Enum.valueOf(PostTabType.class, str);
    }

    public static PostTabType[] values() {
        return (PostTabType[]) $VALUES.clone();
    }

    private PostTabType(String str, int i, int i2) {
        this.type = i2;
    }

    public final int getType() {
        return this.type;
    }

    static {
        PostTabType[] postTabTypeArr$values = $values();
        $VALUES = postTabTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(postTabTypeArr$values);
    }
}
