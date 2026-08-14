package com.tmall.campus.p1481ad.takuad.incentivead.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TakuIncentiveAdStatus.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/ad/takuad/incentivead/enums/TakuIncentiveAdStatus;", "", "(Ljava/lang/String;I)V", "LOADSUCCESS", "LOADFAILED", "VIDEOPLAYSTART", "VIDEOPLAYEND", "VIDEOPLAYFAILED", "REWARD", "CLICK", "CLOSE", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class TakuIncentiveAdStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TakuIncentiveAdStatus[] $VALUES;
    public static final TakuIncentiveAdStatus LOADSUCCESS = new TakuIncentiveAdStatus("LOADSUCCESS", 0);
    public static final TakuIncentiveAdStatus LOADFAILED = new TakuIncentiveAdStatus("LOADFAILED", 1);
    public static final TakuIncentiveAdStatus VIDEOPLAYSTART = new TakuIncentiveAdStatus("VIDEOPLAYSTART", 2);
    public static final TakuIncentiveAdStatus VIDEOPLAYEND = new TakuIncentiveAdStatus("VIDEOPLAYEND", 3);
    public static final TakuIncentiveAdStatus VIDEOPLAYFAILED = new TakuIncentiveAdStatus("VIDEOPLAYFAILED", 4);
    public static final TakuIncentiveAdStatus REWARD = new TakuIncentiveAdStatus("REWARD", 5);
    public static final TakuIncentiveAdStatus CLICK = new TakuIncentiveAdStatus("CLICK", 6);
    public static final TakuIncentiveAdStatus CLOSE = new TakuIncentiveAdStatus("CLOSE", 7);

    private static final /* synthetic */ TakuIncentiveAdStatus[] $values() {
        return new TakuIncentiveAdStatus[]{LOADSUCCESS, LOADFAILED, VIDEOPLAYSTART, VIDEOPLAYEND, VIDEOPLAYFAILED, REWARD, CLICK, CLOSE};
    }

    @NotNull
    public static EnumEntries<TakuIncentiveAdStatus> getEntries() {
        return $ENTRIES;
    }

    public static TakuIncentiveAdStatus valueOf(String str) {
        return (TakuIncentiveAdStatus) Enum.valueOf(TakuIncentiveAdStatus.class, str);
    }

    public static TakuIncentiveAdStatus[] values() {
        return (TakuIncentiveAdStatus[]) $VALUES.clone();
    }

    private TakuIncentiveAdStatus(String str, int i) {
    }

    static {
        TakuIncentiveAdStatus[] takuIncentiveAdStatusArr$values = $values();
        $VALUES = takuIncentiveAdStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(takuIncentiveAdStatusArr$values);
    }
}
