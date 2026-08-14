package com.tmall.campus.ainote.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SummarizationResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/ainote/bean/ConversationalSummaryItem;", "", "speakerId", "", "speakerName", "summary", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSpeakerId", "()Ljava/lang/String;", "getSpeakerName", "getSummary", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ConversationalSummaryItem {

    @Nullable
    private final String speakerId;

    @Nullable
    private final String speakerName;

    @Nullable
    private final String summary;

    public static /* synthetic */ ConversationalSummaryItem copy$default(ConversationalSummaryItem conversationalSummaryItem, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = conversationalSummaryItem.speakerId;
        }
        if ((i & 2) != 0) {
            str2 = conversationalSummaryItem.speakerName;
        }
        if ((i & 4) != 0) {
            str3 = conversationalSummaryItem.summary;
        }
        return conversationalSummaryItem.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSpeakerId() {
        return this.speakerId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSpeakerName() {
        return this.speakerName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    @NotNull
    public final ConversationalSummaryItem copy(@JSONField(name = "SpeakerId") @Nullable String speakerId, @JSONField(name = "SpeakerName") @Nullable String speakerName, @JSONField(name = "Summary") @Nullable String summary) {
        return new ConversationalSummaryItem(speakerId, speakerName, summary);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationalSummaryItem)) {
            return false;
        }
        ConversationalSummaryItem conversationalSummaryItem = (ConversationalSummaryItem) other;
        return Intrinsics.areEqual(this.speakerId, conversationalSummaryItem.speakerId) && Intrinsics.areEqual(this.speakerName, conversationalSummaryItem.speakerName) && Intrinsics.areEqual(this.summary, conversationalSummaryItem.summary);
    }

    public int hashCode() {
        String str = this.speakerId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.speakerName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.summary;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ConversationalSummaryItem(speakerId=" + this.speakerId + ", speakerName=" + this.speakerName + ", summary=" + this.summary + DinamicTokenizer.TokenRPR;
    }

    public ConversationalSummaryItem(@JSONField(name = "SpeakerId") @Nullable String str, @JSONField(name = "SpeakerName") @Nullable String str2, @JSONField(name = "Summary") @Nullable String str3) {
        this.speakerId = str;
        this.speakerName = str2;
        this.summary = str3;
    }

    @Nullable
    public final String getSpeakerId() {
        return this.speakerId;
    }

    @Nullable
    public final String getSpeakerName() {
        return this.speakerName;
    }

    @Nullable
    public final String getSummary() {
        return this.summary;
    }
}
