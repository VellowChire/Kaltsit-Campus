package com.tmall.campus.community.post;

import com.tmall.campus.community.R$string;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PublishTitleTab.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/community/post/PublishTitleTab;", "", "tabName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getTabName", "()Ljava/lang/String;", "POST_UPDATES", "FIND_SENSE", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PublishTitleTab {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PublishTitleTab[] $VALUES;

    @NotNull
    private final String tabName;
    public static final PublishTitleTab POST_UPDATES = new PublishTitleTab("POST_UPDATES", 0, Resource.getString(R$string.title_post_updates));
    public static final PublishTitleTab FIND_SENSE = new PublishTitleTab("FIND_SENSE", 1, Resource.getString(R$string.title_find_inspiration));

    private static final /* synthetic */ PublishTitleTab[] $values() {
        return new PublishTitleTab[]{POST_UPDATES, FIND_SENSE};
    }

    @NotNull
    public static EnumEntries<PublishTitleTab> getEntries() {
        return $ENTRIES;
    }

    public static PublishTitleTab valueOf(String str) {
        return (PublishTitleTab) Enum.valueOf(PublishTitleTab.class, str);
    }

    public static PublishTitleTab[] values() {
        return (PublishTitleTab[]) $VALUES.clone();
    }

    private PublishTitleTab(String str, int i, String str2) {
        this.tabName = str2;
    }

    @NotNull
    public final String getTabName() {
        return this.tabName;
    }

    static {
        PublishTitleTab[] publishTitleTabArr$values = $values();
        $VALUES = publishTitleTabArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(publishTitleTabArr$values);
    }
}
