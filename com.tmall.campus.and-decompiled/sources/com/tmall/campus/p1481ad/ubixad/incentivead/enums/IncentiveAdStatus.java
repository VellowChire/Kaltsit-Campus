package com.tmall.campus.p1481ad.ubixad.incentivead.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: IncentiveAdStatus.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/ad/ubixad/incentivead/enums/IncentiveAdStatus;", "", "(Ljava/lang/String;I)V", "CLICK", "DISMISS", "SHOW", "VIDEOPLAYSTART", "VIDEOPLAYCOMPLETE", "REWARDVERIFY", "VIDEOSKIP", "VIDEOPLAYERROR", "LOADSUCCESS", "ERROR", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class IncentiveAdStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ IncentiveAdStatus[] $VALUES;
    public static final IncentiveAdStatus CLICK = new IncentiveAdStatus("CLICK", 0);
    public static final IncentiveAdStatus DISMISS = new IncentiveAdStatus("DISMISS", 1);
    public static final IncentiveAdStatus SHOW = new IncentiveAdStatus("SHOW", 2);
    public static final IncentiveAdStatus VIDEOPLAYSTART = new IncentiveAdStatus("VIDEOPLAYSTART", 3);
    public static final IncentiveAdStatus VIDEOPLAYCOMPLETE = new IncentiveAdStatus("VIDEOPLAYCOMPLETE", 4);
    public static final IncentiveAdStatus REWARDVERIFY = new IncentiveAdStatus("REWARDVERIFY", 5);
    public static final IncentiveAdStatus VIDEOSKIP = new IncentiveAdStatus("VIDEOSKIP", 6);
    public static final IncentiveAdStatus VIDEOPLAYERROR = new IncentiveAdStatus("VIDEOPLAYERROR", 7);
    public static final IncentiveAdStatus LOADSUCCESS = new IncentiveAdStatus("LOADSUCCESS", 8);
    public static final IncentiveAdStatus ERROR = new IncentiveAdStatus("ERROR", 9);

    private static final /* synthetic */ IncentiveAdStatus[] $values() {
        return new IncentiveAdStatus[]{CLICK, DISMISS, SHOW, VIDEOPLAYSTART, VIDEOPLAYCOMPLETE, REWARDVERIFY, VIDEOSKIP, VIDEOPLAYERROR, LOADSUCCESS, ERROR};
    }

    @NotNull
    public static EnumEntries<IncentiveAdStatus> getEntries() {
        return $ENTRIES;
    }

    public static IncentiveAdStatus valueOf(String str) {
        return (IncentiveAdStatus) Enum.valueOf(IncentiveAdStatus.class, str);
    }

    public static IncentiveAdStatus[] values() {
        return (IncentiveAdStatus[]) $VALUES.clone();
    }

    private IncentiveAdStatus(String str, int i) {
    }

    static {
        IncentiveAdStatus[] incentiveAdStatusArr$values = $values();
        $VALUES = incentiveAdStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(incentiveAdStatusArr$values);
    }
}
