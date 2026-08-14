package com.tmall.campus.p1481ad.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AdProgramType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/ad/enums/AdProgramType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "BANNER", "INLIST", "INSERT", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AdProgramType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdProgramType[] $VALUES;
    public static final AdProgramType BANNER = new AdProgramType("BANNER", 0, "banner");
    public static final AdProgramType INLIST = new AdProgramType("INLIST", 1, "inlist");
    public static final AdProgramType INSERT = new AdProgramType("INSERT", 2, "insert");

    @NotNull
    private final String type;

    private static final /* synthetic */ AdProgramType[] $values() {
        return new AdProgramType[]{BANNER, INLIST, INSERT};
    }

    @NotNull
    public static EnumEntries<AdProgramType> getEntries() {
        return $ENTRIES;
    }

    public static AdProgramType valueOf(String str) {
        return (AdProgramType) Enum.valueOf(AdProgramType.class, str);
    }

    public static AdProgramType[] values() {
        return (AdProgramType[]) $VALUES.clone();
    }

    private AdProgramType(String str, int i, String str2) {
        this.type = str2;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    static {
        AdProgramType[] adProgramTypeArr$values = $values();
        $VALUES = adProgramTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(adProgramTypeArr$values);
    }
}
