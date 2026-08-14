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

/* JADX INFO: compiled from: SummarizationResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0001\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\u0010\b\u0001\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0003JK\u0010\u0016\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/ainote/bean/Summarization;", "", "paragraphSummary", "", "conversationalSummary", "", "Lcom/tmall/campus/ainote/bean/ConversationalSummaryItem;", "questionsAnsweringSummary", "Lcom/tmall/campus/ainote/bean/QASummaryItem;", "mindMapSummary", "Lcom/tmall/campus/ainote/bean/MindMapNode;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getConversationalSummary", "()Ljava/util/List;", "getMindMapSummary", "getParagraphSummary", "()Ljava/lang/String;", "getQuestionsAnsweringSummary", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class Summarization {

    @Nullable
    private final List<ConversationalSummaryItem> conversationalSummary;

    @Nullable
    private final List<MindMapNode> mindMapSummary;

    @Nullable
    private final String paragraphSummary;

    @Nullable
    private final List<QASummaryItem> questionsAnsweringSummary;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Summarization copy$default(Summarization summarization, String str, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = summarization.paragraphSummary;
        }
        if ((i & 2) != 0) {
            list = summarization.conversationalSummary;
        }
        if ((i & 4) != 0) {
            list2 = summarization.questionsAnsweringSummary;
        }
        if ((i & 8) != 0) {
            list3 = summarization.mindMapSummary;
        }
        return summarization.copy(str, list, list2, list3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParagraphSummary() {
        return this.paragraphSummary;
    }

    @Nullable
    public final List<ConversationalSummaryItem> component2() {
        return this.conversationalSummary;
    }

    @Nullable
    public final List<QASummaryItem> component3() {
        return this.questionsAnsweringSummary;
    }

    @Nullable
    public final List<MindMapNode> component4() {
        return this.mindMapSummary;
    }

    @NotNull
    public final Summarization copy(@JSONField(name = "ParagraphSummary") @Nullable String paragraphSummary, @JSONField(name = "ConversationalSummary") @Nullable List<ConversationalSummaryItem> conversationalSummary, @JSONField(name = "QuestionsAnsweringSummary") @Nullable List<QASummaryItem> questionsAnsweringSummary, @JSONField(name = "MindMapSummary") @Nullable List<MindMapNode> mindMapSummary) {
        return new Summarization(paragraphSummary, conversationalSummary, questionsAnsweringSummary, mindMapSummary);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Summarization)) {
            return false;
        }
        Summarization summarization = (Summarization) other;
        return Intrinsics.areEqual(this.paragraphSummary, summarization.paragraphSummary) && Intrinsics.areEqual(this.conversationalSummary, summarization.conversationalSummary) && Intrinsics.areEqual(this.questionsAnsweringSummary, summarization.questionsAnsweringSummary) && Intrinsics.areEqual(this.mindMapSummary, summarization.mindMapSummary);
    }

    public int hashCode() {
        String str = this.paragraphSummary;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ConversationalSummaryItem> list = this.conversationalSummary;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<QASummaryItem> list2 = this.questionsAnsweringSummary;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<MindMapNode> list3 = this.mindMapSummary;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Summarization(paragraphSummary=" + this.paragraphSummary + ", conversationalSummary=" + this.conversationalSummary + ", questionsAnsweringSummary=" + this.questionsAnsweringSummary + ", mindMapSummary=" + this.mindMapSummary + DinamicTokenizer.TokenRPR;
    }

    public Summarization(@JSONField(name = "ParagraphSummary") @Nullable String str, @JSONField(name = "ConversationalSummary") @Nullable List<ConversationalSummaryItem> list, @JSONField(name = "QuestionsAnsweringSummary") @Nullable List<QASummaryItem> list2, @JSONField(name = "MindMapSummary") @Nullable List<MindMapNode> list3) {
        this.paragraphSummary = str;
        this.conversationalSummary = list;
        this.questionsAnsweringSummary = list2;
        this.mindMapSummary = list3;
    }

    @Nullable
    public final String getParagraphSummary() {
        return this.paragraphSummary;
    }

    @Nullable
    public final List<ConversationalSummaryItem> getConversationalSummary() {
        return this.conversationalSummary;
    }

    @Nullable
    public final List<QASummaryItem> getQuestionsAnsweringSummary() {
        return this.questionsAnsweringSummary;
    }

    @Nullable
    public final List<MindMapNode> getMindMapSummary() {
        return this.mindMapSummary;
    }
}
