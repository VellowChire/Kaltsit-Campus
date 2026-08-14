package com.tmall.campus.ainote.audio;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TranscriptSegment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0004¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/ainote/audio/PendingEndTask;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "noteId", "J", "getNoteId", "()J", "audioDurationMs", "getAudioDurationMs", "groupName", "Ljava/lang/String;", "getGroupName", "<init>", "(JJLjava/lang/String;)V", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final /* data */ class PendingEndTask {
    public final long audioDurationMs;

    @Nullable
    public final String groupName;
    public final long noteId;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingEndTask)) {
            return false;
        }
        PendingEndTask pendingEndTask = (PendingEndTask) other;
        return this.noteId == pendingEndTask.noteId && this.audioDurationMs == pendingEndTask.audioDurationMs && Intrinsics.areEqual(this.groupName, pendingEndTask.groupName);
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.noteId) * 31) + Long.hashCode(this.audioDurationMs)) * 31;
        String str = this.groupName;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "PendingEndTask(noteId=" + this.noteId + ", audioDurationMs=" + this.audioDurationMs + ", groupName=" + this.groupName + DinamicTokenizer.TokenRPR;
    }

    public PendingEndTask(long j, long j2, @Nullable String str) {
        this.noteId = j;
        this.audioDurationMs = j2;
        this.groupName = str;
    }

    public final long getNoteId() {
        return this.noteId;
    }

    public final long getAudioDurationMs() {
        return this.audioDurationMs;
    }

    @Nullable
    public final String getGroupName() {
        return this.groupName;
    }
}
