package com.tmall.campus.ainote.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AutoChaptersResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/ainote/bean/AutoChaptersResponse;", "", "taskId", "", "autoChapters", "", "Lcom/tmall/campus/ainote/bean/ChapterItem;", "(Ljava/lang/String;Ljava/util/List;)V", "getAutoChapters", "()Ljava/util/List;", "getTaskId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AutoChaptersResponse {

    @Nullable
    private final List<ChapterItem> autoChapters;

    @Nullable
    private final String taskId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AutoChaptersResponse copy$default(AutoChaptersResponse autoChaptersResponse, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = autoChaptersResponse.taskId;
        }
        if ((i & 2) != 0) {
            list = autoChaptersResponse.autoChapters;
        }
        return autoChaptersResponse.copy(str, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    @Nullable
    public final List<ChapterItem> component2() {
        return this.autoChapters;
    }

    @NotNull
    public final AutoChaptersResponse copy(@JSONField(name = "TaskId") @Nullable String taskId, @JSONField(name = "AutoChapters") @Nullable List<ChapterItem> autoChapters) {
        return new AutoChaptersResponse(taskId, autoChapters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoChaptersResponse)) {
            return false;
        }
        AutoChaptersResponse autoChaptersResponse = (AutoChaptersResponse) other;
        return Intrinsics.areEqual(this.taskId, autoChaptersResponse.taskId) && Intrinsics.areEqual(this.autoChapters, autoChaptersResponse.autoChapters);
    }

    public int hashCode() {
        String str = this.taskId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ChapterItem> list = this.autoChapters;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AutoChaptersResponse(taskId=" + this.taskId + ", autoChapters=" + this.autoChapters + DinamicTokenizer.TokenRPR;
    }

    public AutoChaptersResponse(@JSONField(name = "TaskId") @Nullable String str, @JSONField(name = "AutoChapters") @Nullable List<ChapterItem> list) {
        this.taskId = str;
        this.autoChapters = list;
    }

    @Nullable
    public final String getTaskId() {
        return this.taskId;
    }

    @Nullable
    public final List<ChapterItem> getAutoChapters() {
        return this.autoChapters;
    }
}
