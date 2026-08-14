package com.tmall.campus.ainote.audio;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TranscriptSegment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/ainote/audio/TranscriptSegment;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "id", "Ljava/lang/String;", "getId", "text", "getText", "", "timestampMs", "J", "getTimestampMs", "()J", "isFinal", "Z", "()Z", "<init>", "(Ljava/lang/String;Ljava/lang/String;JZ)V", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final /* data */ class TranscriptSegment {

    @NotNull
    public final String id;
    public final boolean isFinal;

    @NotNull
    public final String text;
    public final long timestampMs;

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranscriptSegment)) {
            return false;
        }
        TranscriptSegment transcriptSegment = (TranscriptSegment) other;
        return Intrinsics.areEqual(this.id, transcriptSegment.id) && Intrinsics.areEqual(this.text, transcriptSegment.text) && this.timestampMs == transcriptSegment.timestampMs && this.isFinal == transcriptSegment.isFinal;
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.text.hashCode()) * 31) + Long.hashCode(this.timestampMs)) * 31) + Boolean.hashCode(this.isFinal);
    }

    @NotNull
    public String toString() {
        return "TranscriptSegment(id=" + this.id + ", text=" + this.text + ", timestampMs=" + this.timestampMs + ", isFinal=" + this.isFinal + DinamicTokenizer.TokenRPR;
    }

    public TranscriptSegment(@NotNull String id, @NotNull String text, long j, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        this.id = id;
        this.text = text;
        this.timestampMs = j;
        this.isFinal = z;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final long getTimestampMs() {
        return this.timestampMs;
    }

    /* JADX INFO: renamed from: isFinal, reason: from getter */
    public final boolean getIsFinal() {
        return this.isFinal;
    }
}
