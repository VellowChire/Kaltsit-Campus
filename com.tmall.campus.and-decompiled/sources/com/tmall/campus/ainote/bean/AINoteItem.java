package com.tmall.campus.ainote.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AINoteItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b@\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\u0002\u0010!J\u0010\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010C\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010/J\u000b\u0010D\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010N\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010Q\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010R\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010S\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0002\u0010+J\u000b\u0010T\u001a\u0004\u0018\u00010 HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0006HÆ\u0003JÆ\u0002\u0010\\\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 HÆ\u0001¢\u0006\u0002\u0010]J\t\u0010^\u001a\u00020\u000eHÖ\u0001J\u0013\u0010_\u001a\u00020\u001c2\b\u0010`\u001a\u0004\u0018\u00010aHÖ\u0003J\t\u0010b\u001a\u00020\u000eHÖ\u0001J\t\u0010c\u001a\u00020\u0006HÖ\u0001J\u0019\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020g2\u0006\u0010h\u001a\u00020\u000eHÖ\u0001R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0015\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b-\u0010(R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u00100\u001a\u0004\b.\u0010/R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b1\u0010(R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b2\u0010(R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b3\u0010(R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b4\u0010(R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010$\u001a\u0004\b5\u0010#R\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u001c¢\u0006\n\n\u0002\u0010,\u001a\u0004\b\u001e\u0010+R\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\n\n\u0002\u0010,\u001a\u0004\b\u001b\u0010+R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b6\u0010(R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010$\u001a\u0004\b7\u0010#R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b8\u0010(R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b9\u0010(R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b:\u0010(R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b;\u0010(R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b<\u0010(R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b=\u0010(R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b>\u0010(R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b?\u0010(R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b@\u0010(R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\bA\u0010(¨\u0006i"}, m86443d2 = {"Lcom/tmall/campus/ainote/bean/AINoteItem;", "Landroid/os/Parcelable;", "id", "", "noteId", "title", "", "summary", "groupName", "audioDurationMs", "status", "color", AtomString.ATOM_EXT_background, "createType", "", "noteAttr", "sourceNickname", "sourceAvatar", "sourceHavanaIdEncrypted", "gmtCreate", "startedAt", "endedAt", "outputMp3Path", "transcriptionUrl", "autoChaptersUrl", "summarizationUrl", "customPromptUrl", "isFavorited", "", "collected", "isAuthor", "author", "Lcom/tmall/campus/ainote/bean/Author;", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/tmall/campus/ainote/bean/Author;)V", "getAudioDurationMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAuthor", "()Lcom/tmall/campus/ainote/bean/Author;", "getAutoChaptersUrl", "()Ljava/lang/String;", "getBackground", "getCollected", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getColor", "getCreateType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCustomPromptUrl", "getEndedAt", "getGmtCreate", "getGroupName", "getId", "getNoteAttr", "getNoteId", "getOutputMp3Path", "getSourceAvatar", "getSourceHavanaIdEncrypted", "getSourceNickname", "getStartedAt", "getStatus", "getSummarizationUrl", "getSummary", "getTitle", "getTranscriptionUrl", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/tmall/campus/ainote/bean/Author;)Lcom/tmall/campus/ainote/bean/AINoteItem;", "describeContents", "equals", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AINoteItem implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AINoteItem> CREATOR = new Creator();

    @Nullable
    private final Long audioDurationMs;

    @Nullable
    private final Author author;

    @Nullable
    private final String autoChaptersUrl;

    @Nullable
    private final String background;

    @Nullable
    private final Boolean collected;

    @Nullable
    private final String color;

    @Nullable
    private final Integer createType;

    @Nullable
    private final String customPromptUrl;

    @Nullable
    private final String endedAt;

    @Nullable
    private final String gmtCreate;

    @Nullable
    private final String groupName;

    @Nullable
    private final Long id;

    @Nullable
    private final Boolean isAuthor;

    @Nullable
    private final Boolean isFavorited;

    @Nullable
    private final String noteAttr;

    @Nullable
    private final Long noteId;

    @Nullable
    private final String outputMp3Path;

    @Nullable
    private final String sourceAvatar;

    @Nullable
    private final String sourceHavanaIdEncrypted;

    @Nullable
    private final String sourceNickname;

    @Nullable
    private final String startedAt;

    @Nullable
    private final String status;

    @Nullable
    private final String summarizationUrl;

    @Nullable
    private final String summary;

    @Nullable
    private final String title;

    @Nullable
    private final String transcriptionUrl;

    /* JADX INFO: compiled from: AINoteItem.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<AINoteItem> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final AINoteItem createFromParcel(@NotNull Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Long lValueOf = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            Long lValueOf2 = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            Long lValueOf3 = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            String string14 = parcel.readString();
            String string15 = parcel.readString();
            String string16 = parcel.readString();
            String string17 = parcel.readString();
            String string18 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new AINoteItem(lValueOf, lValueOf2, string, string2, string3, lValueOf3, string4, string5, string6, numValueOf, string7, string8, string9, string10, string11, string12, string13, string14, string15, string16, string17, string18, boolValueOf, boolValueOf2, boolValueOf3, parcel.readInt() != 0 ? Author.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final AINoteItem[] newArray(int i) {
            return new AINoteItem[i];
        }
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getCreateType() {
        return this.createType;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getNoteAttr() {
        return this.noteAttr;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSourceNickname() {
        return this.sourceNickname;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSourceAvatar() {
        return this.sourceAvatar;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSourceHavanaIdEncrypted() {
        return this.sourceHavanaIdEncrypted;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getGmtCreate() {
        return this.gmtCreate;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getStartedAt() {
        return this.startedAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getEndedAt() {
        return this.endedAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getOutputMp3Path() {
        return this.outputMp3Path;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getTranscriptionUrl() {
        return this.transcriptionUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getNoteId() {
        return this.noteId;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getAutoChaptersUrl() {
        return this.autoChaptersUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getSummarizationUrl() {
        return this.summarizationUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getCustomPromptUrl() {
        return this.customPromptUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Boolean getIsFavorited() {
        return this.isFavorited;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Boolean getCollected() {
        return this.collected;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Boolean getIsAuthor() {
        return this.isAuthor;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Author getAuthor() {
        return this.author;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGroupName() {
        return this.groupName;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getAudioDurationMs() {
        return this.audioDurationMs;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBackground() {
        return this.background;
    }

    @NotNull
    public final AINoteItem copy(@Nullable Long id, @Nullable Long noteId, @Nullable String title, @Nullable String summary, @Nullable String groupName, @Nullable Long audioDurationMs, @Nullable String status, @Nullable String color, @Nullable String background, @Nullable Integer createType, @Nullable String noteAttr, @Nullable String sourceNickname, @Nullable String sourceAvatar, @Nullable String sourceHavanaIdEncrypted, @Nullable String gmtCreate, @Nullable String startedAt, @Nullable String endedAt, @Nullable String outputMp3Path, @Nullable String transcriptionUrl, @Nullable String autoChaptersUrl, @Nullable String summarizationUrl, @Nullable String customPromptUrl, @Nullable Boolean isFavorited, @Nullable Boolean collected, @Nullable Boolean isAuthor, @Nullable Author author) {
        return new AINoteItem(id, noteId, title, summary, groupName, audioDurationMs, status, color, background, createType, noteAttr, sourceNickname, sourceAvatar, sourceHavanaIdEncrypted, gmtCreate, startedAt, endedAt, outputMp3Path, transcriptionUrl, autoChaptersUrl, summarizationUrl, customPromptUrl, isFavorited, collected, isAuthor, author);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AINoteItem)) {
            return false;
        }
        AINoteItem aINoteItem = (AINoteItem) other;
        return Intrinsics.areEqual(this.id, aINoteItem.id) && Intrinsics.areEqual(this.noteId, aINoteItem.noteId) && Intrinsics.areEqual(this.title, aINoteItem.title) && Intrinsics.areEqual(this.summary, aINoteItem.summary) && Intrinsics.areEqual(this.groupName, aINoteItem.groupName) && Intrinsics.areEqual(this.audioDurationMs, aINoteItem.audioDurationMs) && Intrinsics.areEqual(this.status, aINoteItem.status) && Intrinsics.areEqual(this.color, aINoteItem.color) && Intrinsics.areEqual(this.background, aINoteItem.background) && Intrinsics.areEqual(this.createType, aINoteItem.createType) && Intrinsics.areEqual(this.noteAttr, aINoteItem.noteAttr) && Intrinsics.areEqual(this.sourceNickname, aINoteItem.sourceNickname) && Intrinsics.areEqual(this.sourceAvatar, aINoteItem.sourceAvatar) && Intrinsics.areEqual(this.sourceHavanaIdEncrypted, aINoteItem.sourceHavanaIdEncrypted) && Intrinsics.areEqual(this.gmtCreate, aINoteItem.gmtCreate) && Intrinsics.areEqual(this.startedAt, aINoteItem.startedAt) && Intrinsics.areEqual(this.endedAt, aINoteItem.endedAt) && Intrinsics.areEqual(this.outputMp3Path, aINoteItem.outputMp3Path) && Intrinsics.areEqual(this.transcriptionUrl, aINoteItem.transcriptionUrl) && Intrinsics.areEqual(this.autoChaptersUrl, aINoteItem.autoChaptersUrl) && Intrinsics.areEqual(this.summarizationUrl, aINoteItem.summarizationUrl) && Intrinsics.areEqual(this.customPromptUrl, aINoteItem.customPromptUrl) && Intrinsics.areEqual(this.isFavorited, aINoteItem.isFavorited) && Intrinsics.areEqual(this.collected, aINoteItem.collected) && Intrinsics.areEqual(this.isAuthor, aINoteItem.isAuthor) && Intrinsics.areEqual(this.author, aINoteItem.author);
    }

    public int hashCode() {
        Long l = this.id;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.noteId;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.title;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.summary;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.groupName;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l3 = this.audioDurationMs;
        int iHashCode6 = (iHashCode5 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str4 = this.status;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.color;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.background;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.createType;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        String str7 = this.noteAttr;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.sourceNickname;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.sourceAvatar;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.sourceHavanaIdEncrypted;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.gmtCreate;
        int iHashCode15 = (iHashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.startedAt;
        int iHashCode16 = (iHashCode15 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.endedAt;
        int iHashCode17 = (iHashCode16 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.outputMp3Path;
        int iHashCode18 = (iHashCode17 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.transcriptionUrl;
        int iHashCode19 = (iHashCode18 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.autoChaptersUrl;
        int iHashCode20 = (iHashCode19 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.summarizationUrl;
        int iHashCode21 = (iHashCode20 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.customPromptUrl;
        int iHashCode22 = (iHashCode21 + (str18 == null ? 0 : str18.hashCode())) * 31;
        Boolean bool = this.isFavorited;
        int iHashCode23 = (iHashCode22 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.collected;
        int iHashCode24 = (iHashCode23 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isAuthor;
        int iHashCode25 = (iHashCode24 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Author author = this.author;
        return iHashCode25 + (author != null ? author.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AINoteItem(id=" + this.id + ", noteId=" + this.noteId + ", title=" + this.title + ", summary=" + this.summary + ", groupName=" + this.groupName + ", audioDurationMs=" + this.audioDurationMs + ", status=" + this.status + ", color=" + this.color + ", background=" + this.background + ", createType=" + this.createType + ", noteAttr=" + this.noteAttr + ", sourceNickname=" + this.sourceNickname + ", sourceAvatar=" + this.sourceAvatar + ", sourceHavanaIdEncrypted=" + this.sourceHavanaIdEncrypted + ", gmtCreate=" + this.gmtCreate + ", startedAt=" + this.startedAt + ", endedAt=" + this.endedAt + ", outputMp3Path=" + this.outputMp3Path + ", transcriptionUrl=" + this.transcriptionUrl + ", autoChaptersUrl=" + this.autoChaptersUrl + ", summarizationUrl=" + this.summarizationUrl + ", customPromptUrl=" + this.customPromptUrl + ", isFavorited=" + this.isFavorited + ", collected=" + this.collected + ", isAuthor=" + this.isAuthor + ", author=" + this.author + DinamicTokenizer.TokenRPR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        Long l = this.id;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
        Long l2 = this.noteId;
        if (l2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l2.longValue());
        }
        parcel.writeString(this.title);
        parcel.writeString(this.summary);
        parcel.writeString(this.groupName);
        Long l3 = this.audioDurationMs;
        if (l3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l3.longValue());
        }
        parcel.writeString(this.status);
        parcel.writeString(this.color);
        parcel.writeString(this.background);
        Integer num = this.createType;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.noteAttr);
        parcel.writeString(this.sourceNickname);
        parcel.writeString(this.sourceAvatar);
        parcel.writeString(this.sourceHavanaIdEncrypted);
        parcel.writeString(this.gmtCreate);
        parcel.writeString(this.startedAt);
        parcel.writeString(this.endedAt);
        parcel.writeString(this.outputMp3Path);
        parcel.writeString(this.transcriptionUrl);
        parcel.writeString(this.autoChaptersUrl);
        parcel.writeString(this.summarizationUrl);
        parcel.writeString(this.customPromptUrl);
        Boolean bool = this.isFavorited;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.collected;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.isAuthor;
        if (bool3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Author author = this.author;
        if (author == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            author.writeToParcel(parcel, flags);
        }
    }

    public AINoteItem(@Nullable Long l, @Nullable Long l2, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Long l3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Integer num, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Author author) {
        this.id = l;
        this.noteId = l2;
        this.title = str;
        this.summary = str2;
        this.groupName = str3;
        this.audioDurationMs = l3;
        this.status = str4;
        this.color = str5;
        this.background = str6;
        this.createType = num;
        this.noteAttr = str7;
        this.sourceNickname = str8;
        this.sourceAvatar = str9;
        this.sourceHavanaIdEncrypted = str10;
        this.gmtCreate = str11;
        this.startedAt = str12;
        this.endedAt = str13;
        this.outputMp3Path = str14;
        this.transcriptionUrl = str15;
        this.autoChaptersUrl = str16;
        this.summarizationUrl = str17;
        this.customPromptUrl = str18;
        this.isFavorited = bool;
        this.collected = bool2;
        this.isAuthor = bool3;
        this.author = author;
    }

    @Nullable
    public final Long getId() {
        return this.id;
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
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    public final String getColor() {
        return this.color;
    }

    @Nullable
    public final String getBackground() {
        return this.background;
    }

    @Nullable
    public final Integer getCreateType() {
        return this.createType;
    }

    @Nullable
    public final String getNoteAttr() {
        return this.noteAttr;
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
    public final String getSourceHavanaIdEncrypted() {
        return this.sourceHavanaIdEncrypted;
    }

    @Nullable
    public final String getGmtCreate() {
        return this.gmtCreate;
    }

    @Nullable
    public final String getStartedAt() {
        return this.startedAt;
    }

    @Nullable
    public final String getEndedAt() {
        return this.endedAt;
    }

    @Nullable
    public final String getOutputMp3Path() {
        return this.outputMp3Path;
    }

    @Nullable
    public final String getTranscriptionUrl() {
        return this.transcriptionUrl;
    }

    @Nullable
    public final String getAutoChaptersUrl() {
        return this.autoChaptersUrl;
    }

    @Nullable
    public final String getSummarizationUrl() {
        return this.summarizationUrl;
    }

    @Nullable
    public final String getCustomPromptUrl() {
        return this.customPromptUrl;
    }

    @Nullable
    public final Boolean isFavorited() {
        return this.isFavorited;
    }

    @Nullable
    public final Boolean getCollected() {
        return this.collected;
    }

    @Nullable
    public final Boolean isAuthor() {
        return this.isAuthor;
    }

    @Nullable
    public final Author getAuthor() {
        return this.author;
    }
}
