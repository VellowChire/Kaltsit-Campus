package com.tmall.campus.ainote.audio;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TranscriptSegment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b$\u0010%Jd\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0003\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0004\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0005\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b \u0010\u001cR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b\"\u0010#¨\u0006&"}, m86443d2 = {"Lcom/tmall/campus/ainote/audio/AudioTransState;", "", "", "isRecording", "isPaused", "isStopping", "", "startTimeMs", "pausedElapsedMs", "", "groupName", "completedNoteId", "Lcom/tmall/campus/ainote/audio/PendingEndTask;", "pendingEndTask", "copy", "(ZZZJJLjava/lang/String;JLcom/tmall/campus/ainote/audio/PendingEndTask;)Lcom/tmall/campus/ainote/audio/AudioTransState;", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "()Z", "J", "getStartTimeMs", "()J", "getPausedElapsedMs", "Ljava/lang/String;", "getGroupName", "getCompletedNoteId", "Lcom/tmall/campus/ainote/audio/PendingEndTask;", "getPendingEndTask", "()Lcom/tmall/campus/ainote/audio/PendingEndTask;", "<init>", "(ZZZJJLjava/lang/String;JLcom/tmall/campus/ainote/audio/PendingEndTask;)V", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final /* data */ class AudioTransState {
    public final long completedNoteId;

    @Nullable
    public final String groupName;
    public final boolean isPaused;
    public final boolean isRecording;
    public final boolean isStopping;
    public final long pausedElapsedMs;

    @Nullable
    public final PendingEndTask pendingEndTask;
    public final long startTimeMs;

    public AudioTransState() {
        this(false, false, false, 0L, 0L, null, 0L, null, 255, null);
    }

    @NotNull
    public final AudioTransState copy(boolean isRecording, boolean isPaused, boolean isStopping, long startTimeMs, long pausedElapsedMs, @Nullable String groupName, long completedNoteId, @Nullable PendingEndTask pendingEndTask) {
        return new AudioTransState(isRecording, isPaused, isStopping, startTimeMs, pausedElapsedMs, groupName, completedNoteId, pendingEndTask);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudioTransState)) {
            return false;
        }
        AudioTransState audioTransState = (AudioTransState) other;
        return this.isRecording == audioTransState.isRecording && this.isPaused == audioTransState.isPaused && this.isStopping == audioTransState.isStopping && this.startTimeMs == audioTransState.startTimeMs && this.pausedElapsedMs == audioTransState.pausedElapsedMs && Intrinsics.areEqual(this.groupName, audioTransState.groupName) && this.completedNoteId == audioTransState.completedNoteId && Intrinsics.areEqual(this.pendingEndTask, audioTransState.pendingEndTask);
    }

    public int hashCode() {
        int iHashCode = ((((((((Boolean.hashCode(this.isRecording) * 31) + Boolean.hashCode(this.isPaused)) * 31) + Boolean.hashCode(this.isStopping)) * 31) + Long.hashCode(this.startTimeMs)) * 31) + Long.hashCode(this.pausedElapsedMs)) * 31;
        String str = this.groupName;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.completedNoteId)) * 31;
        PendingEndTask pendingEndTask = this.pendingEndTask;
        return iHashCode2 + (pendingEndTask != null ? pendingEndTask.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AudioTransState(isRecording=" + this.isRecording + ", isPaused=" + this.isPaused + ", isStopping=" + this.isStopping + ", startTimeMs=" + this.startTimeMs + ", pausedElapsedMs=" + this.pausedElapsedMs + ", groupName=" + this.groupName + ", completedNoteId=" + this.completedNoteId + ", pendingEndTask=" + this.pendingEndTask + DinamicTokenizer.TokenRPR;
    }

    public AudioTransState(boolean z, boolean z2, boolean z3, long j, long j2, @Nullable String str, long j3, @Nullable PendingEndTask pendingEndTask) {
        this.isRecording = z;
        this.isPaused = z2;
        this.isStopping = z3;
        this.startTimeMs = j;
        this.pausedElapsedMs = j2;
        this.groupName = str;
        this.completedNoteId = j3;
        this.pendingEndTask = pendingEndTask;
    }

    public /* synthetic */ AudioTransState(boolean z, boolean z2, boolean z3, long j, long j2, String str, long j3, PendingEndTask pendingEndTask, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) == 0 ? z3 : false, (i & 8) != 0 ? 0L : j, (i & 16) == 0 ? j2 : 0L, (i & 32) != 0 ? null : str, (i & 64) != 0 ? -1L : j3, (i & 128) == 0 ? pendingEndTask : null);
    }

    /* JADX INFO: renamed from: isRecording, reason: from getter */
    public final boolean getIsRecording() {
        return this.isRecording;
    }

    /* JADX INFO: renamed from: isPaused, reason: from getter */
    public final boolean getIsPaused() {
        return this.isPaused;
    }

    /* JADX INFO: renamed from: isStopping, reason: from getter */
    public final boolean getIsStopping() {
        return this.isStopping;
    }

    public final long getStartTimeMs() {
        return this.startTimeMs;
    }

    public final long getPausedElapsedMs() {
        return this.pausedElapsedMs;
    }

    @Nullable
    public final String getGroupName() {
        return this.groupName;
    }

    public final long getCompletedNoteId() {
        return this.completedNoteId;
    }

    @Nullable
    public final PendingEndTask getPendingEndTask() {
        return this.pendingEndTask;
    }
}
