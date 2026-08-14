package com.tmall.campus.community.topic.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VoteOptionBestResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/community/topic/bean/VoteOptionBestResponse;", "", "postId", "", "(Ljava/lang/Long;)V", "getPostId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "copy", "(Ljava/lang/Long;)Lcom/tmall/campus/community/topic/bean/VoteOptionBestResponse;", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class VoteOptionBestResponse {

    @Nullable
    private final Long postId;

    public static /* synthetic */ VoteOptionBestResponse copy$default(VoteOptionBestResponse voteOptionBestResponse, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            l = voteOptionBestResponse.postId;
        }
        return voteOptionBestResponse.copy(l);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getPostId() {
        return this.postId;
    }

    @NotNull
    public final VoteOptionBestResponse copy(@Nullable Long postId) {
        return new VoteOptionBestResponse(postId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof VoteOptionBestResponse) && Intrinsics.areEqual(this.postId, ((VoteOptionBestResponse) other).postId);
    }

    public int hashCode() {
        Long l = this.postId;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    @NotNull
    public String toString() {
        return "VoteOptionBestResponse(postId=" + this.postId + DinamicTokenizer.TokenRPR;
    }

    public VoteOptionBestResponse(@Nullable Long l) {
        this.postId = l;
    }

    @Nullable
    public final Long getPostId() {
        return this.postId;
    }
}
