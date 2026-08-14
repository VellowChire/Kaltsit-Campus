package com.tmall.campus.p1499ui.widget.banner.indicator;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: IndicatorType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/banner/indicator/IndicatorType;", "", "(Ljava/lang/String;I)V", "CIRCLE", "RECTANGLE", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class IndicatorType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ IndicatorType[] $VALUES;
    public static final IndicatorType CIRCLE = new IndicatorType("CIRCLE", 0);
    public static final IndicatorType RECTANGLE = new IndicatorType("RECTANGLE", 1);

    private static final /* synthetic */ IndicatorType[] $values() {
        return new IndicatorType[]{CIRCLE, RECTANGLE};
    }

    @NotNull
    public static EnumEntries<IndicatorType> getEntries() {
        return $ENTRIES;
    }

    public static IndicatorType valueOf(String str) {
        return (IndicatorType) Enum.valueOf(IndicatorType.class, str);
    }

    public static IndicatorType[] values() {
        return (IndicatorType[]) $VALUES.clone();
    }

    private IndicatorType(String str, int i) {
    }

    static {
        IndicatorType[] indicatorTypeArr$values = $values();
        $VALUES = indicatorTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(indicatorTypeArr$values);
    }
}
