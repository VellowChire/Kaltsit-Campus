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

/* JADX INFO: compiled from: TranscriptResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/ainote/bean/TranscriptParagraph;", "", "paragraphId", "", "speakerId", "words", "", "Lcom/tmall/campus/ainote/bean/TranscriptWord;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getParagraphId", "()Ljava/lang/String;", "getSpeakerId", "getWords", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class TranscriptParagraph {

    @Nullable
    private final String paragraphId;

    @Nullable
    private final String speakerId;

    @Nullable
    private final List<TranscriptWord> words;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TranscriptParagraph copy$default(TranscriptParagraph transcriptParagraph, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = transcriptParagraph.paragraphId;
        }
        if ((i & 2) != 0) {
            str2 = transcriptParagraph.speakerId;
        }
        if ((i & 4) != 0) {
            list = transcriptParagraph.words;
        }
        return transcriptParagraph.copy(str, str2, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParagraphId() {
        return this.paragraphId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSpeakerId() {
        return this.speakerId;
    }

    @Nullable
    public final List<TranscriptWord> component3() {
        return this.words;
    }

    @NotNull
    public final TranscriptParagraph copy(@JSONField(name = "ParagraphId") @Nullable String paragraphId, @JSONField(name = "SpeakerId") @Nullable String speakerId, @JSONField(name = "Words") @Nullable List<TranscriptWord> words) {
        return new TranscriptParagraph(paragraphId, speakerId, words);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranscriptParagraph)) {
            return false;
        }
        TranscriptParagraph transcriptParagraph = (TranscriptParagraph) other;
        return Intrinsics.areEqual(this.paragraphId, transcriptParagraph.paragraphId) && Intrinsics.areEqual(this.speakerId, transcriptParagraph.speakerId) && Intrinsics.areEqual(this.words, transcriptParagraph.words);
    }

    public int hashCode() {
        String str = this.paragraphId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.speakerId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<TranscriptWord> list = this.words;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TranscriptParagraph(paragraphId=" + this.paragraphId + ", speakerId=" + this.speakerId + ", words=" + this.words + DinamicTokenizer.TokenRPR;
    }

    public TranscriptParagraph(@JSONField(name = "ParagraphId") @Nullable String str, @JSONField(name = "SpeakerId") @Nullable String str2, @JSONField(name = "Words") @Nullable List<TranscriptWord> list) {
        this.paragraphId = str;
        this.speakerId = str2;
        this.words = list;
    }

    @Nullable
    public final String getParagraphId() {
        return this.paragraphId;
    }

    @Nullable
    public final String getSpeakerId() {
        return this.speakerId;
    }

    @Nullable
    public final List<TranscriptWord> getWords() {
        return this.words;
    }
}
