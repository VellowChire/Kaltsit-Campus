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
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0086\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\u000e2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001c¨\u0006/"}, m86443d2 = {"Lcom/tmall/campus/route/share/PostShareMessage;", "", "coverType", "", AtomString.ATOM_EXT_cover, "jumpUrl", "content", "uid", "nickname", "avatar", "postId", "postVote", "Lcom/tmall/campus/route/share/PostVote;", "voicePost", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/route/share/PostVote;Ljava/lang/Boolean;)V", "getAvatar", "()Ljava/lang/String;", "getContent", "getCover", "getCoverType", "getJumpUrl", "getNickname", "getPostId", "getPostVote", "()Lcom/tmall/campus/route/share/PostVote;", "getUid", "getVoicePost", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/route/share/PostVote;Ljava/lang/Boolean;)Lcom/tmall/campus/route/share/PostShareMessage;", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "campus_route_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PostShareMessage {

    @Nullable
    private final String avatar;

    @Nullable
    private final String content;

    @Nullable
    private final String cover;

    @Nullable
    private final String coverType;

    @Nullable
    private final String jumpUrl;

    @Nullable
    private final String nickname;

    @Nullable
    private final String postId;

    @Nullable
    private final PostVote postVote;

    @Nullable
    private final String uid;

    @Nullable
    private final Boolean voicePost;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCoverType() {
        return this.coverType;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getVoicePost() {
        return this.voicePost;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCover() {
        return this.cover;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPostId() {
        return this.postId;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final PostVote getPostVote() {
        return this.postVote;
    }

    @NotNull
    public final PostShareMessage copy(@Nullable String coverType, @Nullable String cover, @Nullable String jumpUrl, @Nullable String content, @Nullable String uid, @Nullable String nickname, @Nullable String avatar, @Nullable String postId, @Nullable PostVote postVote, @Nullable Boolean voicePost) {
        return new PostShareMessage(coverType, cover, jumpUrl, content, uid, nickname, avatar, postId, postVote, voicePost);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostShareMessage)) {
            return false;
        }
        PostShareMessage postShareMessage = (PostShareMessage) other;
        return Intrinsics.areEqual(this.coverType, postShareMessage.coverType) && Intrinsics.areEqual(this.cover, postShareMessage.cover) && Intrinsics.areEqual(this.jumpUrl, postShareMessage.jumpUrl) && Intrinsics.areEqual(this.content, postShareMessage.content) && Intrinsics.areEqual(this.uid, postShareMessage.uid) && Intrinsics.areEqual(this.nickname, postShareMessage.nickname) && Intrinsics.areEqual(this.avatar, postShareMessage.avatar) && Intrinsics.areEqual(this.postId, postShareMessage.postId) && Intrinsics.areEqual(this.postVote, postShareMessage.postVote) && Intrinsics.areEqual(this.voicePost, postShareMessage.voicePost);
    }

    public int hashCode() {
        String str = this.coverType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cover;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.jumpUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.content;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.uid;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.nickname;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.avatar;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.postId;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        PostVote postVote = this.postVote;
        int iHashCode9 = (iHashCode8 + (postVote == null ? 0 : postVote.hashCode())) * 31;
        Boolean bool = this.voicePost;
        return iHashCode9 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PostShareMessage(coverType=" + this.coverType + ", cover=" + this.cover + ", jumpUrl=" + this.jumpUrl + ", content=" + this.content + ", uid=" + this.uid + ", nickname=" + this.nickname + ", avatar=" + this.avatar + ", postId=" + this.postId + ", postVote=" + this.postVote + ", voicePost=" + this.voicePost + DinamicTokenizer.TokenRPR;
    }

    public PostShareMessage(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable PostVote postVote, @Nullable Boolean bool) {
        this.coverType = str;
        this.cover = str2;
        this.jumpUrl = str3;
        this.content = str4;
        this.uid = str5;
        this.nickname = str6;
        this.avatar = str7;
        this.postId = str8;
        this.postVote = postVote;
        this.voicePost = bool;
    }

    @Nullable
    public final String getCoverType() {
        return this.coverType;
    }

    @Nullable
    public final String getCover() {
        return this.cover;
    }

    @Nullable
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final String getUid() {
        return this.uid;
    }

    @Nullable
    public final String getNickname() {
        return this.nickname;
    }

    @Nullable
    public final String getAvatar() {
        return this.avatar;
    }

    @Nullable
    public final String getPostId() {
        return this.postId;
    }

    @Nullable
    public final PostVote getPostVote() {
        return this.postVote;
    }

    @Nullable
    public final Boolean getVoicePost() {
        return this.voicePost;
    }
}
