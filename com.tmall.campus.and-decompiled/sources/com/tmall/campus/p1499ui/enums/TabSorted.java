package com.tmall.campus.p1499ui.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TabSorted.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/ui/enums/TabSorted;", "", "sorted", "", "(Ljava/lang/String;II)V", "getSorted", "()I", "HOME", "MALL", "COMMUNITY", "FLOWER", "PROFILE", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class TabSorted {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TabSorted[] $VALUES;
    private final int sorted;
    public static final TabSorted HOME = new TabSorted("HOME", 0, 0);
    public static final TabSorted MALL = new TabSorted("MALL", 1, 1);
    public static final TabSorted COMMUNITY = new TabSorted("COMMUNITY", 2, 2);
    public static final TabSorted FLOWER = new TabSorted("FLOWER", 3, 3);
    public static final TabSorted PROFILE = new TabSorted("PROFILE", 4, 4);

    private static final /* synthetic */ TabSorted[] $values() {
        return new TabSorted[]{HOME, MALL, COMMUNITY, FLOWER, PROFILE};
    }

    @NotNull
    public static EnumEntries<TabSorted> getEntries() {
        return $ENTRIES;
    }

    public static TabSorted valueOf(String str) {
        return (TabSorted) Enum.valueOf(TabSorted.class, str);
    }

    public static TabSorted[] values() {
        return (TabSorted[]) $VALUES.clone();
    }

    private TabSorted(String str, int i, int i2) {
        this.sorted = i2;
    }

    public final int getSorted() {
        return this.sorted;
    }

    static {
        TabSorted[] tabSortedArr$values = $values();
        $VALUES = tabSortedArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(tabSortedArr$values);
    }
}
