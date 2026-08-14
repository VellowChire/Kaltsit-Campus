package com.tmall.campus.p1481ad.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AdLoadingType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/ad/enums/AdLoadingType;", "", "source", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getSource", "()Ljava/lang/String;", "FLOWER_TASK_CENTER", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AdLoadingType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdLoadingType[] $VALUES;
    public static final AdLoadingType FLOWER_TASK_CENTER = new AdLoadingType("FLOWER_TASK_CENTER", 0, "flowerTaskCenter");

    @NotNull
    private final String source;

    private static final /* synthetic */ AdLoadingType[] $values() {
        return new AdLoadingType[]{FLOWER_TASK_CENTER};
    }

    @NotNull
    public static EnumEntries<AdLoadingType> getEntries() {
        return $ENTRIES;
    }

    public static AdLoadingType valueOf(String str) {
        return (AdLoadingType) Enum.valueOf(AdLoadingType.class, str);
    }

    public static AdLoadingType[] values() {
        return (AdLoadingType[]) $VALUES.clone();
    }

    private AdLoadingType(String str, int i, String str2) {
        this.source = str2;
    }

    @NotNull
    public final String getSource() {
        return this.source;
    }

    static {
        AdLoadingType[] adLoadingTypeArr$values = $values();
        $VALUES = adLoadingTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(adLoadingTypeArr$values);
    }
}
