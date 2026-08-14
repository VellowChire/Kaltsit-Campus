package com.tmall.campus.community.post.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.post.PublishType;
import com.tmall.campus.p1499ui.bean.PostInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PublishResultEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J5\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\tHÖ\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/PublishResultEvent;", "", "publishType", "Lcom/tmall/campus/community/post/PublishType;", "publishProcess", "Lcom/tmall/campus/community/post/bean/PublishProcess;", "postInfo", "Lcom/tmall/campus/ui/bean/PostInfo;", "errorTip", "", "(Lcom/tmall/campus/community/post/PublishType;Lcom/tmall/campus/community/post/bean/PublishProcess;Lcom/tmall/campus/ui/bean/PostInfo;Ljava/lang/String;)V", "getErrorTip", "()Ljava/lang/String;", "getPostInfo", "()Lcom/tmall/campus/ui/bean/PostInfo;", "getPublishProcess", "()Lcom/tmall/campus/community/post/bean/PublishProcess;", "getPublishType", "()Lcom/tmall/campus/community/post/PublishType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PublishResultEvent {

    @Nullable
    private final String errorTip;

    @Nullable
    private final PostInfo postInfo;

    @NotNull
    private final PublishProcess publishProcess;

    @NotNull
    private final PublishType publishType;

    public static /* synthetic */ PublishResultEvent copy$default(PublishResultEvent publishResultEvent, PublishType publishType, PublishProcess publishProcess, PostInfo postInfo, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            publishType = publishResultEvent.publishType;
        }
        if ((i & 2) != 0) {
            publishProcess = publishResultEvent.publishProcess;
        }
        if ((i & 4) != 0) {
            postInfo = publishResultEvent.postInfo;
        }
        if ((i & 8) != 0) {
            str = publishResultEvent.errorTip;
        }
        return publishResultEvent.copy(publishType, publishProcess, postInfo, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PublishType getPublishType() {
        return this.publishType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PublishProcess getPublishProcess() {
        return this.publishProcess;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PostInfo getPostInfo() {
        return this.postInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getErrorTip() {
        return this.errorTip;
    }

    @NotNull
    public final PublishResultEvent copy(@NotNull PublishType publishType, @NotNull PublishProcess publishProcess, @Nullable PostInfo postInfo, @Nullable String errorTip) {
        Intrinsics.checkNotNullParameter(publishType, "publishType");
        Intrinsics.checkNotNullParameter(publishProcess, "publishProcess");
        return new PublishResultEvent(publishType, publishProcess, postInfo, errorTip);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PublishResultEvent)) {
            return false;
        }
        PublishResultEvent publishResultEvent = (PublishResultEvent) other;
        return this.publishType == publishResultEvent.publishType && this.publishProcess == publishResultEvent.publishProcess && Intrinsics.areEqual(this.postInfo, publishResultEvent.postInfo) && Intrinsics.areEqual(this.errorTip, publishResultEvent.errorTip);
    }

    public int hashCode() {
        int iHashCode = ((this.publishType.hashCode() * 31) + this.publishProcess.hashCode()) * 31;
        PostInfo postInfo = this.postInfo;
        int iHashCode2 = (iHashCode + (postInfo == null ? 0 : postInfo.hashCode())) * 31;
        String str = this.errorTip;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PublishResultEvent(publishType=" + this.publishType + ", publishProcess=" + this.publishProcess + ", postInfo=" + this.postInfo + ", errorTip=" + this.errorTip + DinamicTokenizer.TokenRPR;
    }

    public PublishResultEvent(@NotNull PublishType publishType, @NotNull PublishProcess publishProcess, @Nullable PostInfo postInfo, @Nullable String str) {
        Intrinsics.checkNotNullParameter(publishType, "publishType");
        Intrinsics.checkNotNullParameter(publishProcess, "publishProcess");
        this.publishType = publishType;
        this.publishProcess = publishProcess;
        this.postInfo = postInfo;
        this.errorTip = str;
    }

    public /* synthetic */ PublishResultEvent(PublishType publishType, PublishProcess publishProcess, PostInfo postInfo, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(publishType, publishProcess, (i & 4) != 0 ? null : postInfo, (i & 8) != 0 ? null : str);
    }

    @NotNull
    public final PublishType getPublishType() {
        return this.publishType;
    }

    @NotNull
    public final PublishProcess getPublishProcess() {
        return this.publishProcess;
    }

    @Nullable
    public final PostInfo getPostInfo() {
        return this.postInfo;
    }

    @Nullable
    public final String getErrorTip() {
        return this.errorTip;
    }
}
