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
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013J>\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/community/topic/bean/VoteRankItem;", "Ljava/io/Serializable;", "rank", "", "voteNum", "user", "Lcom/tmall/campus/community/topic/bean/VoteRankUser;", "voted", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Lcom/tmall/campus/community/topic/bean/VoteRankUser;Ljava/lang/Boolean;)V", "getRank", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUser", "()Lcom/tmall/campus/community/topic/bean/VoteRankUser;", "getVoteNum", "setVoteNum", "(Ljava/lang/Integer;)V", "getVoted", "()Ljava/lang/Boolean;", "setVoted", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Lcom/tmall/campus/community/topic/bean/VoteRankUser;Ljava/lang/Boolean;)Lcom/tmall/campus/community/topic/bean/VoteRankItem;", "equals", "other", "", "hashCode", AtomString.ATOM_toString, "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class VoteRankItem implements Serializable {

    @Nullable
    private final Integer rank;

    @Nullable
    private final VoteRankUser user;

    @Nullable
    private Integer voteNum;

    @Nullable
    private Boolean voted;

    public static /* synthetic */ VoteRankItem copy$default(VoteRankItem voteRankItem, Integer num, Integer num2, VoteRankUser voteRankUser, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            num = voteRankItem.rank;
        }
        if ((i & 2) != 0) {
            num2 = voteRankItem.voteNum;
        }
        if ((i & 4) != 0) {
            voteRankUser = voteRankItem.user;
        }
        if ((i & 8) != 0) {
            bool = voteRankItem.voted;
        }
        return voteRankItem.copy(num, num2, voteRankUser, bool);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getRank() {
        return this.rank;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getVoteNum() {
        return this.voteNum;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final VoteRankUser getUser() {
        return this.user;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getVoted() {
        return this.voted;
    }

    @NotNull
    public final VoteRankItem copy(@Nullable Integer rank, @Nullable Integer voteNum, @Nullable VoteRankUser user, @Nullable Boolean voted) {
        return new VoteRankItem(rank, voteNum, user, voted);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoteRankItem)) {
            return false;
        }
        VoteRankItem voteRankItem = (VoteRankItem) other;
        return Intrinsics.areEqual(this.rank, voteRankItem.rank) && Intrinsics.areEqual(this.voteNum, voteRankItem.voteNum) && Intrinsics.areEqual(this.user, voteRankItem.user) && Intrinsics.areEqual(this.voted, voteRankItem.voted);
    }

    public int hashCode() {
        Integer num = this.rank;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.voteNum;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        VoteRankUser voteRankUser = this.user;
        int iHashCode3 = (iHashCode2 + (voteRankUser == null ? 0 : voteRankUser.hashCode())) * 31;
        Boolean bool = this.voted;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VoteRankItem(rank=" + this.rank + ", voteNum=" + this.voteNum + ", user=" + this.user + ", voted=" + this.voted + DinamicTokenizer.TokenRPR;
    }

    public VoteRankItem(@Nullable Integer num, @Nullable Integer num2, @Nullable VoteRankUser voteRankUser, @Nullable Boolean bool) {
        this.rank = num;
        this.voteNum = num2;
        this.user = voteRankUser;
        this.voted = bool;
    }

    @Nullable
    public final Integer getRank() {
        return this.rank;
    }

    @Nullable
    public final Integer getVoteNum() {
        return this.voteNum;
    }

    public final void setVoteNum(@Nullable Integer num) {
        this.voteNum = num;
    }

    @Nullable
    public final VoteRankUser getUser() {
        return this.user;
    }

    @Nullable
    public final Boolean getVoted() {
        return this.voted;
    }

    public final void setVoted(@Nullable Boolean bool) {
        this.voted = bool;
    }
}
