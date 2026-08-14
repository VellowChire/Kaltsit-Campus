package com.tmall.campus.ainote.detail;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.ainote.bean.TranscriptWord;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TranscriptItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u000f\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/ainote/detail/TranscriptSubSegment;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "text", "Ljava/lang/String;", "getText", "", "startMs", "J", "getStartMs", "()J", "endMs", "getEndMs", "", "Lcom/tmall/campus/ainote/bean/TranscriptWord;", "words", "Ljava/util/List;", "getWords", "()Ljava/util/List;", "<init>", "(Ljava/lang/String;JJLjava/util/List;)V", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final /* data */ class TranscriptSubSegment {
    public final long endMs;
    public final long startMs;

    @NotNull
    public final String text;

    @NotNull
    public final List<TranscriptWord> words;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranscriptSubSegment)) {
            return false;
        }
        TranscriptSubSegment transcriptSubSegment = (TranscriptSubSegment) other;
        return Intrinsics.areEqual(this.text, transcriptSubSegment.text) && this.startMs == transcriptSubSegment.startMs && this.endMs == transcriptSubSegment.endMs && Intrinsics.areEqual(this.words, transcriptSubSegment.words);
    }

    public int hashCode() {
        return (((((this.text.hashCode() * 31) + Long.hashCode(this.startMs)) * 31) + Long.hashCode(this.endMs)) * 31) + this.words.hashCode();
    }

    @NotNull
    public String toString() {
        return "TranscriptSubSegment(text=" + this.text + ", startMs=" + this.startMs + ", endMs=" + this.endMs + ", words=" + this.words + DinamicTokenizer.TokenRPR;
    }

    public TranscriptSubSegment(@NotNull String text, long j, long j2, @NotNull List<TranscriptWord> words) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(words, "words");
        this.text = text;
        this.startMs = j;
        this.endMs = j2;
        this.words = words;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final long getStartMs() {
        return this.startMs;
    }

    public final long getEndMs() {
        return this.endMs;
    }

    @NotNull
    public final List<TranscriptWord> getWords() {
        return this.words;
    }
}
