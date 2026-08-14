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
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003JE\u0010\u0014\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/ainote/bean/QASummaryItem;", "", "question", "", "sentenceIdsOfQuestion", "", "", "answer", "sentenceIdsOfAnswer", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getAnswer", "()Ljava/lang/String;", "getQuestion", "getSentenceIdsOfAnswer", "()Ljava/util/List;", "getSentenceIdsOfQuestion", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class QASummaryItem {

    @Nullable
    private final String answer;

    @Nullable
    private final String question;

    @Nullable
    private final List<Long> sentenceIdsOfAnswer;

    @Nullable
    private final List<Long> sentenceIdsOfQuestion;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QASummaryItem copy$default(QASummaryItem qASummaryItem, String str, List list, String str2, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qASummaryItem.question;
        }
        if ((i & 2) != 0) {
            list = qASummaryItem.sentenceIdsOfQuestion;
        }
        if ((i & 4) != 0) {
            str2 = qASummaryItem.answer;
        }
        if ((i & 8) != 0) {
            list2 = qASummaryItem.sentenceIdsOfAnswer;
        }
        return qASummaryItem.copy(str, list, str2, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuestion() {
        return this.question;
    }

    @Nullable
    public final List<Long> component2() {
        return this.sentenceIdsOfQuestion;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAnswer() {
        return this.answer;
    }

    @Nullable
    public final List<Long> component4() {
        return this.sentenceIdsOfAnswer;
    }

    @NotNull
    public final QASummaryItem copy(@JSONField(name = "Question") @Nullable String question, @JSONField(name = "SentenceIdsOfQuestion") @Nullable List<Long> sentenceIdsOfQuestion, @JSONField(name = "Answer") @Nullable String answer, @JSONField(name = "SentenceIdsOfAnswer") @Nullable List<Long> sentenceIdsOfAnswer) {
        return new QASummaryItem(question, sentenceIdsOfQuestion, answer, sentenceIdsOfAnswer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QASummaryItem)) {
            return false;
        }
        QASummaryItem qASummaryItem = (QASummaryItem) other;
        return Intrinsics.areEqual(this.question, qASummaryItem.question) && Intrinsics.areEqual(this.sentenceIdsOfQuestion, qASummaryItem.sentenceIdsOfQuestion) && Intrinsics.areEqual(this.answer, qASummaryItem.answer) && Intrinsics.areEqual(this.sentenceIdsOfAnswer, qASummaryItem.sentenceIdsOfAnswer);
    }

    public int hashCode() {
        String str = this.question;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Long> list = this.sentenceIdsOfQuestion;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.answer;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Long> list2 = this.sentenceIdsOfAnswer;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "QASummaryItem(question=" + this.question + ", sentenceIdsOfQuestion=" + this.sentenceIdsOfQuestion + ", answer=" + this.answer + ", sentenceIdsOfAnswer=" + this.sentenceIdsOfAnswer + DinamicTokenizer.TokenRPR;
    }

    public QASummaryItem(@JSONField(name = "Question") @Nullable String str, @JSONField(name = "SentenceIdsOfQuestion") @Nullable List<Long> list, @JSONField(name = "Answer") @Nullable String str2, @JSONField(name = "SentenceIdsOfAnswer") @Nullable List<Long> list2) {
        this.question = str;
        this.sentenceIdsOfQuestion = list;
        this.answer = str2;
        this.sentenceIdsOfAnswer = list2;
    }

    @Nullable
    public final String getQuestion() {
        return this.question;
    }

    @Nullable
    public final List<Long> getSentenceIdsOfQuestion() {
        return this.sentenceIdsOfQuestion;
    }

    @Nullable
    public final String getAnswer() {
        return this.answer;
    }

    @Nullable
    public final List<Long> getSentenceIdsOfAnswer() {
        return this.sentenceIdsOfAnswer;
    }
}
