package com.tmall.campus.community.topic.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VoteRankResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/community/topic/bean/VoteRankUser;", "Ljava/io/Serializable;", "campusNickName", "", "id", "avatarUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAvatarUrl", "()Ljava/lang/String;", "getCampusNickName", "getId", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class VoteRankUser implements Serializable {

    @Nullable
    private final String avatarUrl;

    @Nullable
    private final String campusNickName;

    @Nullable
    private final String id;

    public static /* synthetic */ VoteRankUser copy$default(VoteRankUser voteRankUser, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = voteRankUser.campusNickName;
        }
        if ((i & 2) != 0) {
            str2 = voteRankUser.id;
        }
        if ((i & 4) != 0) {
            str3 = voteRankUser.avatarUrl;
        }
        return voteRankUser.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCampusNickName() {
        return this.campusNickName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    @NotNull
    public final VoteRankUser copy(@Nullable String campusNickName, @Nullable String id, @Nullable String avatarUrl) {
        return new VoteRankUser(campusNickName, id, avatarUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoteRankUser)) {
            return false;
        }
        VoteRankUser voteRankUser = (VoteRankUser) other;
        return Intrinsics.areEqual(this.campusNickName, voteRankUser.campusNickName) && Intrinsics.areEqual(this.id, voteRankUser.id) && Intrinsics.areEqual(this.avatarUrl, voteRankUser.avatarUrl);
    }

    public int hashCode() {
        String str = this.campusNickName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.id;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.avatarUrl;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VoteRankUser(campusNickName=" + this.campusNickName + ", id=" + this.id + ", avatarUrl=" + this.avatarUrl + DinamicTokenizer.TokenRPR;
    }

    public VoteRankUser(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.campusNickName = str;
        this.id = str2;
        this.avatarUrl = str3;
    }

    @Nullable
    public final String getCampusNickName() {
        return this.campusNickName;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }
}
