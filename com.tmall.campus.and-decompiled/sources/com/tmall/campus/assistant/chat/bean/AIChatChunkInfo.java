package com.tmall.campus.assistant.chat.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.assistant.session.bean.AICardDataComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIChatChunkInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b\u0012\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b¢\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bHÆ\u0003J\u0013\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\bHÆ\u0003JO\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b2\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u001b\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0011¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/bean/AIChatChunkInfo;", "", "isSuccess", "", "content", "", "done", "cards", "", "Lcom/tmall/campus/assistant/session/bean/AICardDataComponent;", "followUpQuestions", "(ZLjava/lang/String;ZLjava/util/List;Ljava/util/List;)V", "getCards", "()Ljava/util/List;", "getContent", "()Ljava/lang/String;", "getDone", "()Z", "getFollowUpQuestions", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AIChatChunkInfo {

    @Nullable
    private final List<AICardDataComponent> cards;

    @NotNull
    private final String content;
    private final boolean done;

    @Nullable
    private final List<String> followUpQuestions;
    private final boolean isSuccess;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AIChatChunkInfo copy$default(AIChatChunkInfo aIChatChunkInfo, boolean z, String str, boolean z2, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = aIChatChunkInfo.isSuccess;
        }
        if ((i & 2) != 0) {
            str = aIChatChunkInfo.content;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            z2 = aIChatChunkInfo.done;
        }
        boolean z3 = z2;
        if ((i & 8) != 0) {
            list = aIChatChunkInfo.cards;
        }
        List list3 = list;
        if ((i & 16) != 0) {
            list2 = aIChatChunkInfo.followUpQuestions;
        }
        return aIChatChunkInfo.copy(z, str2, z3, list3, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSuccess() {
        return this.isSuccess;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getDone() {
        return this.done;
    }

    @Nullable
    public final List<AICardDataComponent> component4() {
        return this.cards;
    }

    @Nullable
    public final List<String> component5() {
        return this.followUpQuestions;
    }

    @NotNull
    public final AIChatChunkInfo copy(boolean isSuccess, @NotNull String content, boolean done, @Nullable List<AICardDataComponent> cards, @Nullable List<String> followUpQuestions) {
        Intrinsics.checkNotNullParameter(content, "content");
        return new AIChatChunkInfo(isSuccess, content, done, cards, followUpQuestions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AIChatChunkInfo)) {
            return false;
        }
        AIChatChunkInfo aIChatChunkInfo = (AIChatChunkInfo) other;
        return this.isSuccess == aIChatChunkInfo.isSuccess && Intrinsics.areEqual(this.content, aIChatChunkInfo.content) && this.done == aIChatChunkInfo.done && Intrinsics.areEqual(this.cards, aIChatChunkInfo.cards) && Intrinsics.areEqual(this.followUpQuestions, aIChatChunkInfo.followUpQuestions);
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.isSuccess) * 31) + this.content.hashCode()) * 31) + Boolean.hashCode(this.done)) * 31;
        List<AICardDataComponent> list = this.cards;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.followUpQuestions;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AIChatChunkInfo(isSuccess=" + this.isSuccess + ", content=" + this.content + ", done=" + this.done + ", cards=" + this.cards + ", followUpQuestions=" + this.followUpQuestions + DinamicTokenizer.TokenRPR;
    }

    public AIChatChunkInfo(boolean z, @NotNull String content, boolean z2, @Nullable List<AICardDataComponent> list, @Nullable List<String> list2) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.isSuccess = z;
        this.content = content;
        this.done = z2;
        this.cards = list;
        this.followUpQuestions = list2;
    }

    public /* synthetic */ AIChatChunkInfo(boolean z, String str, boolean z2, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, z2, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : list2);
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public final boolean getDone() {
        return this.done;
    }

    @Nullable
    public final List<AICardDataComponent> getCards() {
        return this.cards;
    }

    @Nullable
    public final List<String> getFollowUpQuestions() {
        return this.followUpQuestions;
    }
}
