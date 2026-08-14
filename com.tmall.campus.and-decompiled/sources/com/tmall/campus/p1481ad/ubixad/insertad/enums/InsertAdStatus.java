package com.tmall.campus.p1481ad.ubixad.insertad.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: InsertAdStatus.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/ad/ubixad/insertad/enums/InsertAdStatus;", "", "(Ljava/lang/String;I)V", "CLICK", "DISMISS", "EXPOSURE", "LOADSUCCESS", "ERROR", "SHOWERROR", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class InsertAdStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InsertAdStatus[] $VALUES;
    public static final InsertAdStatus CLICK = new InsertAdStatus("CLICK", 0);
    public static final InsertAdStatus DISMISS = new InsertAdStatus("DISMISS", 1);
    public static final InsertAdStatus EXPOSURE = new InsertAdStatus("EXPOSURE", 2);
    public static final InsertAdStatus LOADSUCCESS = new InsertAdStatus("LOADSUCCESS", 3);
    public static final InsertAdStatus ERROR = new InsertAdStatus("ERROR", 4);
    public static final InsertAdStatus SHOWERROR = new InsertAdStatus("SHOWERROR", 5);

    private static final /* synthetic */ InsertAdStatus[] $values() {
        return new InsertAdStatus[]{CLICK, DISMISS, EXPOSURE, LOADSUCCESS, ERROR, SHOWERROR};
    }

    @NotNull
    public static EnumEntries<InsertAdStatus> getEntries() {
        return $ENTRIES;
    }

    public static InsertAdStatus valueOf(String str) {
        return (InsertAdStatus) Enum.valueOf(InsertAdStatus.class, str);
    }

    public static InsertAdStatus[] values() {
        return (InsertAdStatus[]) $VALUES.clone();
    }

    private InsertAdStatus(String str, int i) {
    }

    static {
        InsertAdStatus[] insertAdStatusArr$values = $values();
        $VALUES = insertAdStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(insertAdStatusArr$values);
    }
}
