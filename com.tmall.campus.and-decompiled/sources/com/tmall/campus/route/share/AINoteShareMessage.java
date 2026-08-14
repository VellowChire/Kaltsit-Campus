package com.tmall.campus.route.share;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CustomShareMessage.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\rJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jz\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012¨\u0006+"}, m86443d2 = {"Lcom/tmall/campus/route/share/AINoteShareMessage;", "", "noteId", "", "title", "", "summary", "groupName", "audioDurationMs", "sourceNickname", "sourceAvatar", "color", "jumpUrl", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAudioDurationMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getColor", "()Ljava/lang/String;", "getGroupName", "getJumpUrl", "getNoteId", "getSourceAvatar", "getSourceNickname", "getSummary", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/route/share/AINoteShareMessage;", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_route_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AINoteShareMessage {

    @Nullable
    private final Long audioDurationMs;

    @Nullable
    private final String color;

    @Nullable
    private final String groupName;

    @Nullable
    private final String jumpUrl;

    @Nullable
    private final Long noteId;

    @Nullable
    private final String sourceAvatar;

    @Nullable
    private final String sourceNickname;

    @Nullable
    private final String summary;

    @Nullable
    private final String title;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getNoteId() {
        return this.noteId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGroupName() {
        return this.groupName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getAudioDurationMs() {
        return this.audioDurationMs;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSourceNickname() {
        return this.sourceNickname;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSourceAvatar() {
        return this.sourceAvatar;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @NotNull
    public final AINoteShareMessage copy(@Nullable Long noteId, @Nullable String title, @Nullable String summary, @Nullable String groupName, @Nullable Long audioDurationMs, @Nullable String sourceNickname, @Nullable String sourceAvatar, @Nullable String color, @Nullable String jumpUrl) {
        return new AINoteShareMessage(noteId, title, summary, groupName, audioDurationMs, sourceNickname, sourceAvatar, color, jumpUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AINoteShareMessage)) {
            return false;
        }
        AINoteShareMessage aINoteShareMessage = (AINoteShareMessage) other;
        return Intrinsics.areEqual(this.noteId, aINoteShareMessage.noteId) && Intrinsics.areEqual(this.title, aINoteShareMessage.title) && Intrinsics.areEqual(this.summary, aINoteShareMessage.summary) && Intrinsics.areEqual(this.groupName, aINoteShareMessage.groupName) && Intrinsics.areEqual(this.audioDurationMs, aINoteShareMessage.audioDurationMs) && Intrinsics.areEqual(this.sourceNickname, aINoteShareMessage.sourceNickname) && Intrinsics.areEqual(this.sourceAvatar, aINoteShareMessage.sourceAvatar) && Intrinsics.areEqual(this.color, aINoteShareMessage.color) && Intrinsics.areEqual(this.jumpUrl, aINoteShareMessage.jumpUrl);
    }

    public int hashCode() {
        Long l = this.noteId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.summary;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.groupName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l2 = this.audioDurationMs;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str4 = this.sourceNickname;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.sourceAvatar;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.color;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.jumpUrl;
        return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AINoteShareMessage(noteId=" + this.noteId + ", title=" + this.title + ", summary=" + this.summary + ", groupName=" + this.groupName + ", audioDurationMs=" + this.audioDurationMs + ", sourceNickname=" + this.sourceNickname + ", sourceAvatar=" + this.sourceAvatar + ", color=" + this.color + ", jumpUrl=" + this.jumpUrl + DinamicTokenizer.TokenRPR;
    }

    public AINoteShareMessage(@Nullable Long l, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Long l2, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this.noteId = l;
        this.title = str;
        this.summary = str2;
        this.groupName = str3;
        this.audioDurationMs = l2;
        this.sourceNickname = str4;
        this.sourceAvatar = str5;
        this.color = str6;
        this.jumpUrl = str7;
    }

    @Nullable
    public final Long getNoteId() {
        return this.noteId;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getSummary() {
        return this.summary;
    }

    @Nullable
    public final String getGroupName() {
        return this.groupName;
    }

    @Nullable
    public final Long getAudioDurationMs() {
        return this.audioDurationMs;
    }

    @Nullable
    public final String getSourceNickname() {
        return this.sourceNickname;
    }

    @Nullable
    public final String getSourceAvatar() {
        return this.sourceAvatar;
    }

    @Nullable
    public final String getColor() {
        return this.color;
    }

    @Nullable
    public final String getJumpUrl() {
        return this.jumpUrl;
    }
}
