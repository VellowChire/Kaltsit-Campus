package com.tmall.campus.community.message.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommentWrapperInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J?\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/community/message/bean/MyCommentInfo;", "", "id", "", "content", "commentTime", "mentionList", "", "Lcom/tmall/campus/community/message/bean/CommentMentionInfo;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getCommentTime", "()Ljava/lang/String;", "getContent", "getId", "getMentionList", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class MyCommentInfo {

    @Nullable
    private final String commentTime;

    @Nullable
    private final String content;

    @Nullable
    private final String id;

    @Nullable
    private final List<CommentMentionInfo> mentionList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MyCommentInfo copy$default(MyCommentInfo myCommentInfo, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = myCommentInfo.id;
        }
        if ((i & 2) != 0) {
            str2 = myCommentInfo.content;
        }
        if ((i & 4) != 0) {
            str3 = myCommentInfo.commentTime;
        }
        if ((i & 8) != 0) {
            list = myCommentInfo.mentionList;
        }
        return myCommentInfo.copy(str, str2, str3, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCommentTime() {
        return this.commentTime;
    }

    @Nullable
    public final List<CommentMentionInfo> component4() {
        return this.mentionList;
    }

    @NotNull
    public final MyCommentInfo copy(@Nullable String id, @Nullable String content, @Nullable String commentTime, @Nullable List<CommentMentionInfo> mentionList) {
        return new MyCommentInfo(id, content, commentTime, mentionList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyCommentInfo)) {
            return false;
        }
        MyCommentInfo myCommentInfo = (MyCommentInfo) other;
        return Intrinsics.areEqual(this.id, myCommentInfo.id) && Intrinsics.areEqual(this.content, myCommentInfo.content) && Intrinsics.areEqual(this.commentTime, myCommentInfo.commentTime) && Intrinsics.areEqual(this.mentionList, myCommentInfo.mentionList);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.content;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.commentTime;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<CommentMentionInfo> list = this.mentionList;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MyCommentInfo(id=" + this.id + ", content=" + this.content + ", commentTime=" + this.commentTime + ", mentionList=" + this.mentionList + DinamicTokenizer.TokenRPR;
    }

    public MyCommentInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<CommentMentionInfo> list) {
        this.id = str;
        this.content = str2;
        this.commentTime = str3;
        this.mentionList = list;
    }

    public /* synthetic */ MyCommentInfo(String str, String str2, String str3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : list);
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final String getCommentTime() {
        return this.commentTime;
    }

    @Nullable
    public final List<CommentMentionInfo> getMentionList() {
        return this.mentionList;
    }
}
