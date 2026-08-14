package com.tmall.campus.p1499ui.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: RecommendType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/RecommendType;", "", "(Ljava/lang/String;I)V", "GREAT_ACTIVE_STAR", "COMMON_ACTIVE_STAR", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class RecommendType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RecommendType[] $VALUES;
    public static final RecommendType GREAT_ACTIVE_STAR = new RecommendType("GREAT_ACTIVE_STAR", 0);
    public static final RecommendType COMMON_ACTIVE_STAR = new RecommendType("COMMON_ACTIVE_STAR", 1);

    private static final /* synthetic */ RecommendType[] $values() {
        return new RecommendType[]{GREAT_ACTIVE_STAR, COMMON_ACTIVE_STAR};
    }

    @NotNull
    public static EnumEntries<RecommendType> getEntries() {
        return $ENTRIES;
    }

    public static RecommendType valueOf(String str) {
        return (RecommendType) Enum.valueOf(RecommendType.class, str);
    }

    public static RecommendType[] values() {
        return (RecommendType[]) $VALUES.clone();
    }

    private RecommendType(String str, int i) {
    }

    static {
        RecommendType[] recommendTypeArr$values = $values();
        $VALUES = recommendTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(recommendTypeArr$values);
    }
}
