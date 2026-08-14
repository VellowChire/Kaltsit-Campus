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
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/ainote/bean/AudioInfo;", "", "duration", "", "(Ljava/lang/Long;)V", "getDuration", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "copy", "(Ljava/lang/Long;)Lcom/tmall/campus/ainote/bean/AudioInfo;", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AudioInfo {

    @Nullable
    private final Long duration;

    public static /* synthetic */ AudioInfo copy$default(AudioInfo audioInfo, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            l = audioInfo.duration;
        }
        return audioInfo.copy(l);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getDuration() {
        return this.duration;
    }

    @NotNull
    public final AudioInfo copy(@JSONField(name = "Duration") @Nullable Long duration) {
        return new AudioInfo(duration);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AudioInfo) && Intrinsics.areEqual(this.duration, ((AudioInfo) other).duration);
    }

    public int hashCode() {
        Long l = this.duration;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    @NotNull
    public String toString() {
        return "AudioInfo(duration=" + this.duration + DinamicTokenizer.TokenRPR;
    }

    public AudioInfo(@JSONField(name = "Duration") @Nullable Long l) {
        this.duration = l;
    }

    @Nullable
    public final Long getDuration() {
        return this.duration;
    }
}
