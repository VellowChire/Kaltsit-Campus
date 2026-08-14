package com.tmall.campus.ainote.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SummarizationResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/ainote/bean/SummarizationResponse;", "", "taskId", "", "summarization", "Lcom/tmall/campus/ainote/bean/Summarization;", "(Ljava/lang/String;Lcom/tmall/campus/ainote/bean/Summarization;)V", "getSummarization", "()Lcom/tmall/campus/ainote/bean/Summarization;", "getTaskId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class SummarizationResponse {

    @Nullable
    private final Summarization summarization;

    @Nullable
    private final String taskId;

    public static /* synthetic */ SummarizationResponse copy$default(SummarizationResponse summarizationResponse, String str, Summarization summarization, int i, Object obj) {
        if ((i & 1) != 0) {
            str = summarizationResponse.taskId;
        }
        if ((i & 2) != 0) {
            summarization = summarizationResponse.summarization;
        }
        return summarizationResponse.copy(str, summarization);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Summarization getSummarization() {
        return this.summarization;
    }

    @NotNull
    public final SummarizationResponse copy(@JSONField(name = "TaskId") @Nullable String taskId, @JSONField(name = "Summarization") @Nullable Summarization summarization) {
        return new SummarizationResponse(taskId, summarization);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SummarizationResponse)) {
            return false;
        }
        SummarizationResponse summarizationResponse = (SummarizationResponse) other;
        return Intrinsics.areEqual(this.taskId, summarizationResponse.taskId) && Intrinsics.areEqual(this.summarization, summarizationResponse.summarization);
    }

    public int hashCode() {
        String str = this.taskId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Summarization summarization = this.summarization;
        return iHashCode + (summarization != null ? summarization.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SummarizationResponse(taskId=" + this.taskId + ", summarization=" + this.summarization + DinamicTokenizer.TokenRPR;
    }

    public SummarizationResponse(@JSONField(name = "TaskId") @Nullable String str, @JSONField(name = "Summarization") @Nullable Summarization summarization) {
        this.taskId = str;
        this.summarization = summarization;
    }

    @Nullable
    public final String getTaskId() {
        return this.taskId;
    }

    @Nullable
    public final Summarization getSummarization() {
        return this.summarization;
    }
}
