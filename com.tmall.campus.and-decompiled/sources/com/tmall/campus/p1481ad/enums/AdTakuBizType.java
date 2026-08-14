package com.tmall.campus.p1481ad.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AdTakuBizType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/ad/enums/AdTakuBizType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "ZM", "VOC", "CAMPUS", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AdTakuBizType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdTakuBizType[] $VALUES;

    @NotNull
    private final String type;

    /* JADX INFO: renamed from: ZM */
    public static final AdTakuBizType f71399ZM = new AdTakuBizType("ZM", 0, "zhangmen");
    public static final AdTakuBizType VOC = new AdTakuBizType("VOC", 1, "voc");
    public static final AdTakuBizType CAMPUS = new AdTakuBizType("CAMPUS", 2, "campus");

    private static final /* synthetic */ AdTakuBizType[] $values() {
        return new AdTakuBizType[]{f71399ZM, VOC, CAMPUS};
    }

    @NotNull
    public static EnumEntries<AdTakuBizType> getEntries() {
        return $ENTRIES;
    }

    public static AdTakuBizType valueOf(String str) {
        return (AdTakuBizType) Enum.valueOf(AdTakuBizType.class, str);
    }

    public static AdTakuBizType[] values() {
        return (AdTakuBizType[]) $VALUES.clone();
    }

    private AdTakuBizType(String str, int i, String str2) {
        this.type = str2;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    static {
        AdTakuBizType[] adTakuBizTypeArr$values = $values();
        $VALUES = adTakuBizTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(adTakuBizTypeArr$values);
    }
}
