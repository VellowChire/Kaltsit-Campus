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
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0001\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0016\b\u0001\u0010\u0007\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0005\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0017\u0010\u0011\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0005\u0018\u00010\u0005HÆ\u0003J?\u0010\u0012\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0016\b\u0003\u0010\u0007\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0005\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0007\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0005\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/ainote/bean/Transcription;", "", "audioInfo", "Lcom/tmall/campus/ainote/bean/AudioInfo;", "paragraphs", "", "Lcom/tmall/campus/ainote/bean/TranscriptParagraph;", "audioSegments", "", "(Lcom/tmall/campus/ainote/bean/AudioInfo;Ljava/util/List;Ljava/util/List;)V", "getAudioInfo", "()Lcom/tmall/campus/ainote/bean/AudioInfo;", "getAudioSegments", "()Ljava/util/List;", "getParagraphs", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class Transcription {

    @Nullable
    private final AudioInfo audioInfo;

    @Nullable
    private final List<List<Long>> audioSegments;

    @Nullable
    private final List<TranscriptParagraph> paragraphs;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Transcription copy$default(Transcription transcription, AudioInfo audioInfo, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            audioInfo = transcription.audioInfo;
        }
        if ((i & 2) != 0) {
            list = transcription.paragraphs;
        }
        if ((i & 4) != 0) {
            list2 = transcription.audioSegments;
        }
        return transcription.copy(audioInfo, list, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AudioInfo getAudioInfo() {
        return this.audioInfo;
    }

    @Nullable
    public final List<TranscriptParagraph> component2() {
        return this.paragraphs;
    }

    @Nullable
    public final List<List<Long>> component3() {
        return this.audioSegments;
    }

    @NotNull
    public final Transcription copy(@JSONField(name = "AudioInfo") @Nullable AudioInfo audioInfo, @JSONField(name = "Paragraphs") @Nullable List<TranscriptParagraph> paragraphs, @JSONField(name = "AudioSegments") @Nullable List<? extends List<Long>> audioSegments) {
        return new Transcription(audioInfo, paragraphs, audioSegments);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Transcription)) {
            return false;
        }
        Transcription transcription = (Transcription) other;
        return Intrinsics.areEqual(this.audioInfo, transcription.audioInfo) && Intrinsics.areEqual(this.paragraphs, transcription.paragraphs) && Intrinsics.areEqual(this.audioSegments, transcription.audioSegments);
    }

    public int hashCode() {
        AudioInfo audioInfo = this.audioInfo;
        int iHashCode = (audioInfo == null ? 0 : audioInfo.hashCode()) * 31;
        List<TranscriptParagraph> list = this.paragraphs;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<List<Long>> list2 = this.audioSegments;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Transcription(audioInfo=" + this.audioInfo + ", paragraphs=" + this.paragraphs + ", audioSegments=" + this.audioSegments + DinamicTokenizer.TokenRPR;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Transcription(@JSONField(name = "AudioInfo") @Nullable AudioInfo audioInfo, @JSONField(name = "Paragraphs") @Nullable List<TranscriptParagraph> list, @JSONField(name = "AudioSegments") @Nullable List<? extends List<Long>> list2) {
        this.audioInfo = audioInfo;
        this.paragraphs = list;
        this.audioSegments = list2;
    }

    @Nullable
    public final AudioInfo getAudioInfo() {
        return this.audioInfo;
    }

    @Nullable
    public final List<TranscriptParagraph> getParagraphs() {
        return this.paragraphs;
    }

    @Nullable
    public final List<List<Long>> getAudioSegments() {
        return this.audioSegments;
    }
}
