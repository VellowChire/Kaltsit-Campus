package com.tmall.campus.ainote.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TranscriptResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003JJ\u0010\u0017\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\bHÖ\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/ainote/bean/TranscriptWord;", "", "id", "", "sentenceId", "start", "end", "text", "", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "getEnd", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getId", "getSentenceId", "getStart", "getText", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lcom/tmall/campus/ainote/bean/TranscriptWord;", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class TranscriptWord {

    @Nullable
    private final Long end;

    @Nullable
    private final Long id;

    @Nullable
    private final Long sentenceId;

    @Nullable
    private final Long start;

    @Nullable
    private final String text;

    public static /* synthetic */ TranscriptWord copy$default(TranscriptWord transcriptWord, Long l, Long l2, Long l3, Long l4, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            l = transcriptWord.id;
        }
        if ((i & 2) != 0) {
            l2 = transcriptWord.sentenceId;
        }
        Long l5 = l2;
        if ((i & 4) != 0) {
            l3 = transcriptWord.start;
        }
        Long l6 = l3;
        if ((i & 8) != 0) {
            l4 = transcriptWord.end;
        }
        Long l7 = l4;
        if ((i & 16) != 0) {
            str = transcriptWord.text;
        }
        return transcriptWord.copy(l, l5, l6, l7, str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getSentenceId() {
        return this.sentenceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getStart() {
        return this.start;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getEnd() {
        return this.end;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final TranscriptWord copy(@JSONField(name = "Id") @Nullable Long id, @JSONField(name = "SentenceId") @Nullable Long sentenceId, @JSONField(name = "Start") @Nullable Long start, @JSONField(name = "End") @Nullable Long end, @JSONField(name = "Text") @Nullable String text) {
        return new TranscriptWord(id, sentenceId, start, end, text);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranscriptWord)) {
            return false;
        }
        TranscriptWord transcriptWord = (TranscriptWord) other;
        return Intrinsics.areEqual(this.id, transcriptWord.id) && Intrinsics.areEqual(this.sentenceId, transcriptWord.sentenceId) && Intrinsics.areEqual(this.start, transcriptWord.start) && Intrinsics.areEqual(this.end, transcriptWord.end) && Intrinsics.areEqual(this.text, transcriptWord.text);
    }

    public int hashCode() {
        Long l = this.id;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.sentenceId;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.start;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.end;
        int iHashCode4 = (iHashCode3 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str = this.text;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TranscriptWord(id=" + this.id + ", sentenceId=" + this.sentenceId + ", start=" + this.start + ", end=" + this.end + ", text=" + this.text + DinamicTokenizer.TokenRPR;
    }

    public TranscriptWord(@JSONField(name = "Id") @Nullable Long l, @JSONField(name = "SentenceId") @Nullable Long l2, @JSONField(name = "Start") @Nullable Long l3, @JSONField(name = "End") @Nullable Long l4, @JSONField(name = "Text") @Nullable String str) {
        this.id = l;
        this.sentenceId = l2;
        this.start = l3;
        this.end = l4;
        this.text = str;
    }

    @Nullable
    public final Long getId() {
        return this.id;
    }

    @Nullable
    public final Long getSentenceId() {
        return this.sentenceId;
    }

    @Nullable
    public final Long getStart() {
        return this.start;
    }

    @Nullable
    public final Long getEnd() {
        return this.end;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }
}
