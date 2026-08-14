package com.tmall.campus.p1481ad.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AdShowType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/ad/enums/AdShowType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "OPERATE", "PROGRAM", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AdShowType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdShowType[] $VALUES;
    public static final AdShowType OPERATE = new AdShowType("OPERATE", 0, "operate");
    public static final AdShowType PROGRAM = new AdShowType("PROGRAM", 1, "program");

    @NotNull
    private final String type;

    private static final /* synthetic */ AdShowType[] $values() {
        return new AdShowType[]{OPERATE, PROGRAM};
    }

    @NotNull
    public static EnumEntries<AdShowType> getEntries() {
        return $ENTRIES;
    }

    public static AdShowType valueOf(String str) {
        return (AdShowType) Enum.valueOf(AdShowType.class, str);
    }

    public static AdShowType[] values() {
        return (AdShowType[]) $VALUES.clone();
    }

    private AdShowType(String str, int i, String str2) {
        this.type = str2;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    static {
        AdShowType[] adShowTypeArr$values = $values();
        $VALUES = adShowTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(adShowTypeArr$values);
    }
}
