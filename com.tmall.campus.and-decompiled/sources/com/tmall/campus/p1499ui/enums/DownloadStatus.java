package com.tmall.campus.p1499ui.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DownloadStatus.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/ui/enums/DownloadStatus;", "", "(Ljava/lang/String;I)V", "START", "PROGRESS", "SUCCESS", "ERROR", "BUSY", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class DownloadStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DownloadStatus[] $VALUES;
    public static final DownloadStatus START = new DownloadStatus("START", 0);
    public static final DownloadStatus PROGRESS = new DownloadStatus("PROGRESS", 1);
    public static final DownloadStatus SUCCESS = new DownloadStatus("SUCCESS", 2);
    public static final DownloadStatus ERROR = new DownloadStatus("ERROR", 3);
    public static final DownloadStatus BUSY = new DownloadStatus("BUSY", 4);

    private static final /* synthetic */ DownloadStatus[] $values() {
        return new DownloadStatus[]{START, PROGRESS, SUCCESS, ERROR, BUSY};
    }

    @NotNull
    public static EnumEntries<DownloadStatus> getEntries() {
        return $ENTRIES;
    }

    public static DownloadStatus valueOf(String str) {
        return (DownloadStatus) Enum.valueOf(DownloadStatus.class, str);
    }

    public static DownloadStatus[] values() {
        return (DownloadStatus[]) $VALUES.clone();
    }

    private DownloadStatus(String str, int i) {
    }

    static {
        DownloadStatus[] downloadStatusArr$values = $values();
        $VALUES = downloadStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(downloadStatusArr$values);
    }
}
