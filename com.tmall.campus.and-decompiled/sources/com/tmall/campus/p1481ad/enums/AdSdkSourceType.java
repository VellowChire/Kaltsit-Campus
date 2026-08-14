package com.tmall.campus.p1481ad.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AdSdkSourceType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/ad/enums/AdSdkSourceType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "UBIX", "TAKU", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AdSdkSourceType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdSdkSourceType[] $VALUES;

    @NotNull
    private final String value;
    public static final AdSdkSourceType UBIX = new AdSdkSourceType("UBIX", 0, "ubix");
    public static final AdSdkSourceType TAKU = new AdSdkSourceType("TAKU", 1, "taku");

    private static final /* synthetic */ AdSdkSourceType[] $values() {
        return new AdSdkSourceType[]{UBIX, TAKU};
    }

    @NotNull
    public static EnumEntries<AdSdkSourceType> getEntries() {
        return $ENTRIES;
    }

    public static AdSdkSourceType valueOf(String str) {
        return (AdSdkSourceType) Enum.valueOf(AdSdkSourceType.class, str);
    }

    public static AdSdkSourceType[] values() {
        return (AdSdkSourceType[]) $VALUES.clone();
    }

    private AdSdkSourceType(String str, int i, String str2) {
        this.value = str2;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    static {
        AdSdkSourceType[] adSdkSourceTypeArr$values = $values();
        $VALUES = adSdkSourceTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(adSdkSourceTypeArr$values);
    }
}
