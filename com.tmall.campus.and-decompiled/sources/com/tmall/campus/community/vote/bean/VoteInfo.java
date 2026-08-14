package com.tmall.campus.community.vote.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VoteInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J-\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0017HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0017HÖ\u0001R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/community/vote/bean/VoteInfo;", "Landroid/os/Parcelable;", "voteTitle", "", "voteTimeLimit", "voteOptions", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getVoteOptions", "()Ljava/util/List;", "setVoteOptions", "(Ljava/util/List;)V", "getVoteTimeLimit", "()Ljava/lang/String;", "setVoteTimeLimit", "(Ljava/lang/String;)V", "getVoteTitle", "setVoteTitle", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class VoteInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<VoteInfo> CREATOR = new Creator();

    @NotNull
    private List<String> voteOptions;

    @NotNull
    private String voteTimeLimit;

    @NotNull
    private String voteTitle;

    /* JADX INFO: compiled from: VoteInfo.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<VoteInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final VoteInfo createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VoteInfo(parcel.readString(), parcel.readString(), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final VoteInfo[] newArray(int i) {
            return new VoteInfo[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VoteInfo copy$default(VoteInfo voteInfo, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = voteInfo.voteTitle;
        }
        if ((i & 2) != 0) {
            str2 = voteInfo.voteTimeLimit;
        }
        if ((i & 4) != 0) {
            list = voteInfo.voteOptions;
        }
        return voteInfo.copy(str, str2, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVoteTitle() {
        return this.voteTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVoteTimeLimit() {
        return this.voteTimeLimit;
    }

    @NotNull
    public final List<String> component3() {
        return this.voteOptions;
    }

    @NotNull
    public final VoteInfo copy(@NotNull String voteTitle, @NotNull String voteTimeLimit, @NotNull List<String> voteOptions) {
        Intrinsics.checkNotNullParameter(voteTitle, "voteTitle");
        Intrinsics.checkNotNullParameter(voteTimeLimit, "voteTimeLimit");
        Intrinsics.checkNotNullParameter(voteOptions, "voteOptions");
        return new VoteInfo(voteTitle, voteTimeLimit, voteOptions);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoteInfo)) {
            return false;
        }
        VoteInfo voteInfo = (VoteInfo) other;
        return Intrinsics.areEqual(this.voteTitle, voteInfo.voteTitle) && Intrinsics.areEqual(this.voteTimeLimit, voteInfo.voteTimeLimit) && Intrinsics.areEqual(this.voteOptions, voteInfo.voteOptions);
    }

    public int hashCode() {
        return (((this.voteTitle.hashCode() * 31) + this.voteTimeLimit.hashCode()) * 31) + this.voteOptions.hashCode();
    }

    @NotNull
    public String toString() {
        return "VoteInfo(voteTitle=" + this.voteTitle + ", voteTimeLimit=" + this.voteTimeLimit + ", voteOptions=" + this.voteOptions + DinamicTokenizer.TokenRPR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.voteTitle);
        parcel.writeString(this.voteTimeLimit);
        parcel.writeStringList(this.voteOptions);
    }

    public VoteInfo(@NotNull String voteTitle, @NotNull String voteTimeLimit, @NotNull List<String> voteOptions) {
        Intrinsics.checkNotNullParameter(voteTitle, "voteTitle");
        Intrinsics.checkNotNullParameter(voteTimeLimit, "voteTimeLimit");
        Intrinsics.checkNotNullParameter(voteOptions, "voteOptions");
        this.voteTitle = voteTitle;
        this.voteTimeLimit = voteTimeLimit;
        this.voteOptions = voteOptions;
    }

    @NotNull
    public final String getVoteTitle() {
        return this.voteTitle;
    }

    public final void setVoteTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.voteTitle = str;
    }

    @NotNull
    public final String getVoteTimeLimit() {
        return this.voteTimeLimit;
    }

    public final void setVoteTimeLimit(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.voteTimeLimit = str;
    }

    @NotNull
    public final List<String> getVoteOptions() {
        return this.voteOptions;
    }

    public final void setVoteOptions(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.voteOptions = list;
    }
}
