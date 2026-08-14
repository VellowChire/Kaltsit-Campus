package com.tmall.campus.ainote;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.qrcode.result.Result;
import com.tmall.campus.ainote.bean.NoteTransTask;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AINoteViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/ainote/CreateTaskResult;", "", "()V", "Failed", "StreamingExist", Result.MSG_SUCCESS, "Lcom/tmall/campus/ainote/CreateTaskResult$Failed;", "Lcom/tmall/campus/ainote/CreateTaskResult$StreamingExist;", "Lcom/tmall/campus/ainote/CreateTaskResult$Success;", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public abstract class CreateTaskResult {
    public /* synthetic */ CreateTaskResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: AINoteViewModel.kt */
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/ainote/CreateTaskResult$Success;", "Lcom/tmall/campus/ainote/CreateTaskResult;", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/tmall/campus/ainote/bean/NoteTransTask;", "task", "Lcom/tmall/campus/ainote/bean/NoteTransTask;", "getTask", "()Lcom/tmall/campus/ainote/bean/NoteTransTask;", "<init>", "(Lcom/tmall/campus/ainote/bean/NoteTransTask;)V", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final /* data */ class Success extends CreateTaskResult {

        @NotNull
        public final NoteTransTask task;

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.task, ((Success) other).task);
        }

        public int hashCode() {
            return this.task.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(task=" + this.task + DinamicTokenizer.TokenRPR;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull NoteTransTask task) {
            super(null);
            Intrinsics.checkNotNullParameter(task, "task");
            this.task = task;
        }

        @NotNull
        public final NoteTransTask getTask() {
            return this.task;
        }
    }

    public CreateTaskResult() {
    }

    /* JADX INFO: compiled from: AINoteViewModel.kt */
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/ainote/CreateTaskResult$StreamingExist;", "Lcom/tmall/campus/ainote/CreateTaskResult;", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "existingNoteId", "J", "getExistingNoteId", "()J", "<init>", "(J)V", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final /* data */ class StreamingExist extends CreateTaskResult {
        public final long existingNoteId;

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StreamingExist) && this.existingNoteId == ((StreamingExist) other).existingNoteId;
        }

        public int hashCode() {
            return Long.hashCode(this.existingNoteId);
        }

        @NotNull
        public String toString() {
            return "StreamingExist(existingNoteId=" + this.existingNoteId + DinamicTokenizer.TokenRPR;
        }

        public StreamingExist(long j) {
            super(null);
            this.existingNoteId = j;
        }

        public final long getExistingNoteId() {
            return this.existingNoteId;
        }
    }

    /* JADX INFO: compiled from: AINoteViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m86443d2 = {"Lcom/tmall/campus/ainote/CreateTaskResult$Failed;", "Lcom/tmall/campus/ainote/CreateTaskResult;", "()V", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Failed extends CreateTaskResult {

        @NotNull
        public static final Failed INSTANCE = new Failed();

        public Failed() {
            super(null);
        }
    }
}
