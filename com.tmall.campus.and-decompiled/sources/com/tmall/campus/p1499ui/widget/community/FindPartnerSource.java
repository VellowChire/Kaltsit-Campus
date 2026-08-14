package com.tmall.campus.p1499ui.widget.community;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: FindPartnerSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/community/FindPartnerSource;", "", "(Ljava/lang/String;I)V", "HOME_PAGE_TAB", "PERSONAL_PAGE", "POST_DETAIL", "TOPIC_DETAIL", "MEDIA_PREVIEW", "MEDIA_PREVIEW_DETAIL", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class FindPartnerSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FindPartnerSource[] $VALUES;
    public static final FindPartnerSource HOME_PAGE_TAB = new FindPartnerSource("HOME_PAGE_TAB", 0);
    public static final FindPartnerSource PERSONAL_PAGE = new FindPartnerSource("PERSONAL_PAGE", 1);
    public static final FindPartnerSource POST_DETAIL = new FindPartnerSource("POST_DETAIL", 2);
    public static final FindPartnerSource TOPIC_DETAIL = new FindPartnerSource("TOPIC_DETAIL", 3);
    public static final FindPartnerSource MEDIA_PREVIEW = new FindPartnerSource("MEDIA_PREVIEW", 4);
    public static final FindPartnerSource MEDIA_PREVIEW_DETAIL = new FindPartnerSource("MEDIA_PREVIEW_DETAIL", 5);

    private static final /* synthetic */ FindPartnerSource[] $values() {
        return new FindPartnerSource[]{HOME_PAGE_TAB, PERSONAL_PAGE, POST_DETAIL, TOPIC_DETAIL, MEDIA_PREVIEW, MEDIA_PREVIEW_DETAIL};
    }

    @NotNull
    public static EnumEntries<FindPartnerSource> getEntries() {
        return $ENTRIES;
    }

    public static FindPartnerSource valueOf(String str) {
        return (FindPartnerSource) Enum.valueOf(FindPartnerSource.class, str);
    }

    public static FindPartnerSource[] values() {
        return (FindPartnerSource[]) $VALUES.clone();
    }

    private FindPartnerSource(String str, int i) {
    }

    static {
        FindPartnerSource[] findPartnerSourceArr$values = $values();
        $VALUES = findPartnerSourceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(findPartnerSourceArr$values);
    }
}
