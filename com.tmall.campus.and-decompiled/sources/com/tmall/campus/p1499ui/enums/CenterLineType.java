package com.tmall.campus.p1499ui.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CenterLineType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/ui/enums/CenterLineType;", "", "(Ljava/lang/String;I)V", "RECYCLER_VIEW", "SCREEN", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CenterLineType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CenterLineType[] $VALUES;
    public static final CenterLineType RECYCLER_VIEW = new CenterLineType("RECYCLER_VIEW", 0);
    public static final CenterLineType SCREEN = new CenterLineType("SCREEN", 1);

    private static final /* synthetic */ CenterLineType[] $values() {
        return new CenterLineType[]{RECYCLER_VIEW, SCREEN};
    }

    @NotNull
    public static EnumEntries<CenterLineType> getEntries() {
        return $ENTRIES;
    }

    public static CenterLineType valueOf(String str) {
        return (CenterLineType) Enum.valueOf(CenterLineType.class, str);
    }

    public static CenterLineType[] values() {
        return (CenterLineType[]) $VALUES.clone();
    }

    private CenterLineType(String str, int i) {
    }

    static {
        CenterLineType[] centerLineTypeArr$values = $values();
        $VALUES = centerLineTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(centerLineTypeArr$values);
    }
}
