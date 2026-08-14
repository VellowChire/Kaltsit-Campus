package com.tmall.campus.assistant.session.apiservice;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AISessionInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JV\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001bJ\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u001dHÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\u0019\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001dHÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\f¨\u0006)"}, m86443d2 = {"Lcom/tmall/campus/assistant/session/apiservice/AISessionInfo;", "Landroid/os/Parcelable;", ChannelProtocol.SessionId, "", "title", "lastMessagePreview", "lastMessageTime", "lastMessageTimestamp", "", "status", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "getLastMessagePreview", "()Ljava/lang/String;", "getLastMessageTime", "getLastMessageTimestamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getSessionId", "getStatus", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)Lcom/tmall/campus/assistant/session/apiservice/AISessionInfo;", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AISessionInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AISessionInfo> CREATOR = new Creator();

    @Nullable
    private final String lastMessagePreview;

    @Nullable
    private final String lastMessageTime;

    @Nullable
    private final Long lastMessageTimestamp;

    @Nullable
    private final String sessionId;

    @Nullable
    private final String status;

    @Nullable
    private final String title;

    /* JADX INFO: compiled from: AISessionInfo.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<AISessionInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final AISessionInfo createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AISessionInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final AISessionInfo[] newArray(int i) {
            return new AISessionInfo[i];
        }
    }

    public static /* synthetic */ AISessionInfo copy$default(AISessionInfo aISessionInfo, String str, String str2, String str3, String str4, Long l, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aISessionInfo.sessionId;
        }
        if ((i & 2) != 0) {
            str2 = aISessionInfo.title;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = aISessionInfo.lastMessagePreview;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = aISessionInfo.lastMessageTime;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            l = aISessionInfo.lastMessageTimestamp;
        }
        Long l2 = l;
        if ((i & 32) != 0) {
            str5 = aISessionInfo.status;
        }
        return aISessionInfo.copy(str, str6, str7, str8, l2, str5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLastMessagePreview() {
        return this.lastMessagePreview;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLastMessageTime() {
        return this.lastMessageTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getLastMessageTimestamp() {
        return this.lastMessageTimestamp;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final AISessionInfo copy(@Nullable String sessionId, @Nullable String title, @Nullable String lastMessagePreview, @Nullable String lastMessageTime, @Nullable Long lastMessageTimestamp, @Nullable String status) {
        return new AISessionInfo(sessionId, title, lastMessagePreview, lastMessageTime, lastMessageTimestamp, status);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AISessionInfo)) {
            return false;
        }
        AISessionInfo aISessionInfo = (AISessionInfo) other;
        return Intrinsics.areEqual(this.sessionId, aISessionInfo.sessionId) && Intrinsics.areEqual(this.title, aISessionInfo.title) && Intrinsics.areEqual(this.lastMessagePreview, aISessionInfo.lastMessagePreview) && Intrinsics.areEqual(this.lastMessageTime, aISessionInfo.lastMessageTime) && Intrinsics.areEqual(this.lastMessageTimestamp, aISessionInfo.lastMessageTimestamp) && Intrinsics.areEqual(this.status, aISessionInfo.status);
    }

    public int hashCode() {
        String str = this.sessionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lastMessagePreview;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lastMessageTime;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.lastMessageTimestamp;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        String str5 = this.status;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AISessionInfo(sessionId=" + this.sessionId + ", title=" + this.title + ", lastMessagePreview=" + this.lastMessagePreview + ", lastMessageTime=" + this.lastMessageTime + ", lastMessageTimestamp=" + this.lastMessageTimestamp + ", status=" + this.status + DinamicTokenizer.TokenRPR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.sessionId);
        parcel.writeString(this.title);
        parcel.writeString(this.lastMessagePreview);
        parcel.writeString(this.lastMessageTime);
        Long l = this.lastMessageTimestamp;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
        parcel.writeString(this.status);
    }

    public AISessionInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Long l, @Nullable String str5) {
        this.sessionId = str;
        this.title = str2;
        this.lastMessagePreview = str3;
        this.lastMessageTime = str4;
        this.lastMessageTimestamp = l;
        this.status = str5;
    }

    @Nullable
    public final String getSessionId() {
        return this.sessionId;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getLastMessagePreview() {
        return this.lastMessagePreview;
    }

    @Nullable
    public final String getLastMessageTime() {
        return this.lastMessageTime;
    }

    @Nullable
    public final Long getLastMessageTimestamp() {
        return this.lastMessageTimestamp;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }
}
