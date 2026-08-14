package com.tmall.campus.ainote.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NoteTransTask.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/ainote/bean/NoteTransTask;", "", "noteId", "", "taskKey", "meetingJoinUrl", "groupName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGroupName", "()Ljava/lang/String;", "getMeetingJoinUrl", "getNoteId", "getTaskKey", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class NoteTransTask {

    @Nullable
    private final String groupName;

    @Nullable
    private final String meetingJoinUrl;

    @Nullable
    private final String noteId;

    @Nullable
    private final String taskKey;

    public static /* synthetic */ NoteTransTask copy$default(NoteTransTask noteTransTask, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = noteTransTask.noteId;
        }
        if ((i & 2) != 0) {
            str2 = noteTransTask.taskKey;
        }
        if ((i & 4) != 0) {
            str3 = noteTransTask.meetingJoinUrl;
        }
        if ((i & 8) != 0) {
            str4 = noteTransTask.groupName;
        }
        return noteTransTask.copy(str, str2, str3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNoteId() {
        return this.noteId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTaskKey() {
        return this.taskKey;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMeetingJoinUrl() {
        return this.meetingJoinUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGroupName() {
        return this.groupName;
    }

    @NotNull
    public final NoteTransTask copy(@Nullable String noteId, @Nullable String taskKey, @Nullable String meetingJoinUrl, @Nullable String groupName) {
        return new NoteTransTask(noteId, taskKey, meetingJoinUrl, groupName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoteTransTask)) {
            return false;
        }
        NoteTransTask noteTransTask = (NoteTransTask) other;
        return Intrinsics.areEqual(this.noteId, noteTransTask.noteId) && Intrinsics.areEqual(this.taskKey, noteTransTask.taskKey) && Intrinsics.areEqual(this.meetingJoinUrl, noteTransTask.meetingJoinUrl) && Intrinsics.areEqual(this.groupName, noteTransTask.groupName);
    }

    public int hashCode() {
        String str = this.noteId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.taskKey;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.meetingJoinUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.groupName;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NoteTransTask(noteId=" + this.noteId + ", taskKey=" + this.taskKey + ", meetingJoinUrl=" + this.meetingJoinUrl + ", groupName=" + this.groupName + DinamicTokenizer.TokenRPR;
    }

    public NoteTransTask(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.noteId = str;
        this.taskKey = str2;
        this.meetingJoinUrl = str3;
        this.groupName = str4;
    }

    @Nullable
    public final String getNoteId() {
        return this.noteId;
    }

    @Nullable
    public final String getTaskKey() {
        return this.taskKey;
    }

    @Nullable
    public final String getMeetingJoinUrl() {
        return this.meetingJoinUrl;
    }

    @Nullable
    public final String getGroupName() {
        return this.groupName;
    }
}
