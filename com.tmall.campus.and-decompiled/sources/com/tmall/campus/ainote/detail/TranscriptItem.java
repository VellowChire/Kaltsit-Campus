package com.tmall.campus.ainote.detail;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TranscriptItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\b\b\u0002\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u0004R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001c\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/ainote/detail/TranscriptItem;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "speakerName", "Ljava/lang/String;", "getSpeakerName", "", "timestampMs", "J", "getTimestampMs", "()J", "text", "getText", "", "Lcom/tmall/campus/ainote/detail/TranscriptSubSegment;", "segments", "Ljava/util/List;", "getSegments", "()Ljava/util/List;", "isPlaying", "Z", "()Z", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/util/List;Z)V", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final /* data */ class TranscriptItem {
    public final boolean isPlaying;

    @NotNull
    public final List<TranscriptSubSegment> segments;

    @NotNull
    public final String speakerName;

    @NotNull
    public final String text;
    public final long timestampMs;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranscriptItem)) {
            return false;
        }
        TranscriptItem transcriptItem = (TranscriptItem) other;
        return Intrinsics.areEqual(this.speakerName, transcriptItem.speakerName) && this.timestampMs == transcriptItem.timestampMs && Intrinsics.areEqual(this.text, transcriptItem.text) && Intrinsics.areEqual(this.segments, transcriptItem.segments) && this.isPlaying == transcriptItem.isPlaying;
    }

    public int hashCode() {
        return (((((((this.speakerName.hashCode() * 31) + Long.hashCode(this.timestampMs)) * 31) + this.text.hashCode()) * 31) + this.segments.hashCode()) * 31) + Boolean.hashCode(this.isPlaying);
    }

    @NotNull
    public String toString() {
        return "TranscriptItem(speakerName=" + this.speakerName + ", timestampMs=" + this.timestampMs + ", text=" + this.text + ", segments=" + this.segments + ", isPlaying=" + this.isPlaying + DinamicTokenizer.TokenRPR;
    }

    public TranscriptItem(@NotNull String speakerName, long j, @NotNull String text, @NotNull List<TranscriptSubSegment> segments, boolean z) {
        Intrinsics.checkNotNullParameter(speakerName, "speakerName");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(segments, "segments");
        this.speakerName = speakerName;
        this.timestampMs = j;
        this.text = text;
        this.segments = segments;
        this.isPlaying = z;
    }

    @NotNull
    public final String getSpeakerName() {
        return this.speakerName;
    }

    public final long getTimestampMs() {
        return this.timestampMs;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public /* synthetic */ TranscriptItem(String str, long j, String str2, List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, str2, (i & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i & 16) != 0 ? false : z);
    }

    @NotNull
    public final List<TranscriptSubSegment> getSegments() {
        return this.segments;
    }
}
