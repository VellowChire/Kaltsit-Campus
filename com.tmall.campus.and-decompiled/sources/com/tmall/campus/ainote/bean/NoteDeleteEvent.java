package com.tmall.campus.ainote.bean;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NoteDeleteEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/ainote/bean/NoteDeleteEvent;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "noteId", "J", "getNoteId", "()J", "audioDurationMs", "getAudioDurationMs", "<init>", "(JJ)V", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final /* data */ class NoteDeleteEvent {
    public final long audioDurationMs;
    public final long noteId;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoteDeleteEvent)) {
            return false;
        }
        NoteDeleteEvent noteDeleteEvent = (NoteDeleteEvent) other;
        return this.noteId == noteDeleteEvent.noteId && this.audioDurationMs == noteDeleteEvent.audioDurationMs;
    }

    public int hashCode() {
        return (Long.hashCode(this.noteId) * 31) + Long.hashCode(this.audioDurationMs);
    }

    @NotNull
    public String toString() {
        return "NoteDeleteEvent(noteId=" + this.noteId + ", audioDurationMs=" + this.audioDurationMs + DinamicTokenizer.TokenRPR;
    }

    public NoteDeleteEvent(long j, long j2) {
        this.noteId = j;
        this.audioDurationMs = j2;
    }

    public /* synthetic */ NoteDeleteEvent(long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? 0L : j2);
    }

    public final long getAudioDurationMs() {
        return this.audioDurationMs;
    }

    public final long getNoteId() {
        return this.noteId;
    }
}
