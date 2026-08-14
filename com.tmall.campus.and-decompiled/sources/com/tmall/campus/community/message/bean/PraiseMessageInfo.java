package com.tmall.campus.community.message.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.tbabilitykit.TAKOpenUrlAbilityImpl;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PraiseMessageInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/community/message/bean/PraiseMessageInfo;", "", "user", "Lcom/tmall/campus/ui/bean/PostUserInfo;", TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_METHOD_POST, "Lcom/tmall/campus/ui/bean/PostInfo;", "comment", "Lcom/tmall/campus/community/message/bean/MyCommentInfo;", "praise", "Lcom/tmall/campus/community/message/bean/PraiseInfo;", "(Lcom/tmall/campus/ui/bean/PostUserInfo;Lcom/tmall/campus/ui/bean/PostInfo;Lcom/tmall/campus/community/message/bean/MyCommentInfo;Lcom/tmall/campus/community/message/bean/PraiseInfo;)V", "getComment", "()Lcom/tmall/campus/community/message/bean/MyCommentInfo;", "getPost", "()Lcom/tmall/campus/ui/bean/PostInfo;", "getPraise", "()Lcom/tmall/campus/community/message/bean/PraiseInfo;", "getUser", "()Lcom/tmall/campus/ui/bean/PostUserInfo;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PraiseMessageInfo {

    @Nullable
    private final MyCommentInfo comment;

    @Nullable
    private final PostInfo post;

    @Nullable
    private final PraiseInfo praise;

    @Nullable
    private final PostUserInfo user;

    public static /* synthetic */ PraiseMessageInfo copy$default(PraiseMessageInfo praiseMessageInfo, PostUserInfo postUserInfo, PostInfo postInfo, MyCommentInfo myCommentInfo, PraiseInfo praiseInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            postUserInfo = praiseMessageInfo.user;
        }
        if ((i & 2) != 0) {
            postInfo = praiseMessageInfo.post;
        }
        if ((i & 4) != 0) {
            myCommentInfo = praiseMessageInfo.comment;
        }
        if ((i & 8) != 0) {
            praiseInfo = praiseMessageInfo.praise;
        }
        return praiseMessageInfo.copy(postUserInfo, postInfo, myCommentInfo, praiseInfo);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PostUserInfo getUser() {
        return this.user;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PostInfo getPost() {
        return this.post;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MyCommentInfo getComment() {
        return this.comment;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PraiseInfo getPraise() {
        return this.praise;
    }

    @NotNull
    public final PraiseMessageInfo copy(@Nullable PostUserInfo user, @Nullable PostInfo post, @Nullable MyCommentInfo comment, @Nullable PraiseInfo praise) {
        return new PraiseMessageInfo(user, post, comment, praise);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PraiseMessageInfo)) {
            return false;
        }
        PraiseMessageInfo praiseMessageInfo = (PraiseMessageInfo) other;
        return Intrinsics.areEqual(this.user, praiseMessageInfo.user) && Intrinsics.areEqual(this.post, praiseMessageInfo.post) && Intrinsics.areEqual(this.comment, praiseMessageInfo.comment) && Intrinsics.areEqual(this.praise, praiseMessageInfo.praise);
    }

    public int hashCode() {
        PostUserInfo postUserInfo = this.user;
        int iHashCode = (postUserInfo == null ? 0 : postUserInfo.hashCode()) * 31;
        PostInfo postInfo = this.post;
        int iHashCode2 = (iHashCode + (postInfo == null ? 0 : postInfo.hashCode())) * 31;
        MyCommentInfo myCommentInfo = this.comment;
        int iHashCode3 = (iHashCode2 + (myCommentInfo == null ? 0 : myCommentInfo.hashCode())) * 31;
        PraiseInfo praiseInfo = this.praise;
        return iHashCode3 + (praiseInfo != null ? praiseInfo.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PraiseMessageInfo(user=" + this.user + ", post=" + this.post + ", comment=" + this.comment + ", praise=" + this.praise + DinamicTokenizer.TokenRPR;
    }

    public PraiseMessageInfo(@Nullable PostUserInfo postUserInfo, @Nullable PostInfo postInfo, @Nullable MyCommentInfo myCommentInfo, @Nullable PraiseInfo praiseInfo) {
        this.user = postUserInfo;
        this.post = postInfo;
        this.comment = myCommentInfo;
        this.praise = praiseInfo;
    }

    @Nullable
    public final PostUserInfo getUser() {
        return this.user;
    }

    @Nullable
    public final PostInfo getPost() {
        return this.post;
    }

    @Nullable
    public final MyCommentInfo getComment() {
        return this.comment;
    }

    @Nullable
    public final PraiseInfo getPraise() {
        return this.praise;
    }
}
