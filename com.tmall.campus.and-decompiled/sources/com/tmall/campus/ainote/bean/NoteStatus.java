package com.tmall.campus.ainote.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AINoteItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/ainote/bean/NoteStatus;", "", "(Ljava/lang/String;I)V", "DONE", "STREAMING", "ANALYZING", "FAILED", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class NoteStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NoteStatus[] $VALUES;
    public static final NoteStatus DONE = new NoteStatus("DONE", 0);
    public static final NoteStatus STREAMING = new NoteStatus("STREAMING", 1);
    public static final NoteStatus ANALYZING = new NoteStatus("ANALYZING", 2);
    public static final NoteStatus FAILED = new NoteStatus("FAILED", 3);

    private static final /* synthetic */ NoteStatus[] $values() {
        return new NoteStatus[]{DONE, STREAMING, ANALYZING, FAILED};
    }

    @NotNull
    public static EnumEntries<NoteStatus> getEntries() {
        return $ENTRIES;
    }

    public static NoteStatus valueOf(String str) {
        return (NoteStatus) Enum.valueOf(NoteStatus.class, str);
    }

    public static NoteStatus[] values() {
        return (NoteStatus[]) $VALUES.clone();
    }

    private NoteStatus(String str, int i) {
    }

    static {
        NoteStatus[] noteStatusArr$values = $values();
        $VALUES = noteStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(noteStatusArr$values);
    }
}
