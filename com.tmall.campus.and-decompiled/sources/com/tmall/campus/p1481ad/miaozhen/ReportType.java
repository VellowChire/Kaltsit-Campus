package com.tmall.campus.p1481ad.miaozhen;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ReportType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/ad/miaozhen/ReportType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "EXPOSURE", "CLICK", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ReportType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ReportType[] $VALUES;

    @NotNull
    private final String type;
    public static final ReportType EXPOSURE = new ReportType("EXPOSURE", 0, "exposure");
    public static final ReportType CLICK = new ReportType("CLICK", 1, "click");

    private static final /* synthetic */ ReportType[] $values() {
        return new ReportType[]{EXPOSURE, CLICK};
    }

    @NotNull
    public static EnumEntries<ReportType> getEntries() {
        return $ENTRIES;
    }

    public static ReportType valueOf(String str) {
        return (ReportType) Enum.valueOf(ReportType.class, str);
    }

    public static ReportType[] values() {
        return (ReportType[]) $VALUES.clone();
    }

    private ReportType(String str, int i, String str2) {
        this.type = str2;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    static {
        ReportType[] reportTypeArr$values = $values();
        $VALUES = reportTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(reportTypeArr$values);
    }
}
