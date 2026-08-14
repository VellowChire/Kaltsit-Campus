package com.tmall.campus.community.post.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.topic.bean.HotTopic;
import com.tmall.campus.p1499ui.bean.FindPartnerResourceCode;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TopicResourceCode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001 B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J3\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/TopicResourceCode;", "Ljava/io/Serializable;", "topic", "Lcom/tmall/campus/community/topic/bean/HotTopic;", "postTabVO", "Lcom/tmall/campus/ui/bean/FindPartnerResourceCode;", "actStageList", "", "Lcom/tmall/campus/community/post/bean/TopicResourceCode$ActStage;", "(Lcom/tmall/campus/community/topic/bean/HotTopic;Lcom/tmall/campus/ui/bean/FindPartnerResourceCode;Ljava/util/List;)V", "getActStageList", "()Ljava/util/List;", "getPostTabVO", "()Lcom/tmall/campus/ui/bean/FindPartnerResourceCode;", "setPostTabVO", "(Lcom/tmall/campus/ui/bean/FindPartnerResourceCode;)V", "getTopic", "()Lcom/tmall/campus/community/topic/bean/HotTopic;", "setTopic", "(Lcom/tmall/campus/community/topic/bean/HotTopic;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", AtomString.ATOM_toString, "", "ActStage", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class TopicResourceCode implements Serializable {

    @Nullable
    private final List<ActStage> actStageList;

    @Nullable
    private FindPartnerResourceCode postTabVO;

    @Nullable
    private HotTopic topic;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TopicResourceCode copy$default(TopicResourceCode topicResourceCode, HotTopic hotTopic, FindPartnerResourceCode findPartnerResourceCode, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            hotTopic = topicResourceCode.topic;
        }
        if ((i & 2) != 0) {
            findPartnerResourceCode = topicResourceCode.postTabVO;
        }
        if ((i & 4) != 0) {
            list = topicResourceCode.actStageList;
        }
        return topicResourceCode.copy(hotTopic, findPartnerResourceCode, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HotTopic getTopic() {
        return this.topic;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FindPartnerResourceCode getPostTabVO() {
        return this.postTabVO;
    }

    @Nullable
    public final List<ActStage> component3() {
        return this.actStageList;
    }

    @NotNull
    public final TopicResourceCode copy(@Nullable HotTopic topic, @Nullable FindPartnerResourceCode postTabVO, @Nullable List<ActStage> actStageList) {
        return new TopicResourceCode(topic, postTabVO, actStageList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TopicResourceCode)) {
            return false;
        }
        TopicResourceCode topicResourceCode = (TopicResourceCode) other;
        return Intrinsics.areEqual(this.topic, topicResourceCode.topic) && Intrinsics.areEqual(this.postTabVO, topicResourceCode.postTabVO) && Intrinsics.areEqual(this.actStageList, topicResourceCode.actStageList);
    }

    public int hashCode() {
        HotTopic hotTopic = this.topic;
        int iHashCode = (hotTopic == null ? 0 : hotTopic.hashCode()) * 31;
        FindPartnerResourceCode findPartnerResourceCode = this.postTabVO;
        int iHashCode2 = (iHashCode + (findPartnerResourceCode == null ? 0 : findPartnerResourceCode.hashCode())) * 31;
        List<ActStage> list = this.actStageList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TopicResourceCode(topic=" + this.topic + ", postTabVO=" + this.postTabVO + ", actStageList=" + this.actStageList + DinamicTokenizer.TokenRPR;
    }

    public TopicResourceCode(@Nullable HotTopic hotTopic, @Nullable FindPartnerResourceCode findPartnerResourceCode, @Nullable List<ActStage> list) {
        this.topic = hotTopic;
        this.postTabVO = findPartnerResourceCode;
        this.actStageList = list;
    }

    @Nullable
    public final HotTopic getTopic() {
        return this.topic;
    }

    public final void setTopic(@Nullable HotTopic hotTopic) {
        this.topic = hotTopic;
    }

    @Nullable
    public final FindPartnerResourceCode getPostTabVO() {
        return this.postTabVO;
    }

    public final void setPostTabVO(@Nullable FindPartnerResourceCode findPartnerResourceCode) {
        this.postTabVO = findPartnerResourceCode;
    }

    @Nullable
    public final List<ActStage> getActStageList() {
        return this.actStageList;
    }

    /* JADX INFO: compiled from: TopicResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\bV\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010!J\u0010\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010E\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010G\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010H\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010(J\u000b\u0010I\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010J\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010K\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010L\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010-J\u0010\u0010M\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010-J\u0010\u0010N\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010-J\u0010\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010P\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010-J\u0010\u0010Q\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010-J\u0010\u0010R\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010V\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010Z\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010-J\u0010\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010\\\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010(J\u000b\u0010]\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#JÒ\u0002\u0010_\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010`J\u0013\u0010a\u001a\u00020\u00032\b\u0010b\u001a\u0004\u0018\u00010cHÖ\u0003J\t\u0010d\u001a\u00020\fHÖ\u0001J\t\u0010e\u001a\u00020\u0007HÖ\u0001R\u0015\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010$\u001a\u0004\b%\u0010#R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010$\u001a\u0004\b&\u0010#R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0015\u0010\u001a\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010.\u001a\u0004\b,\u0010-R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010)\u001a\u0004\b/\u0010(R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010$\u001a\u0004\b0\u0010#R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010$\u001a\u0004\b1\u0010#R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010$\u001a\u0004\b2\u0010#R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010)\u001a\u0004\b3\u0010(R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010)\u001a\u0004\b4\u0010(R\u0015\u0010\u001b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010)\u001a\u0004\b5\u0010(R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010$\u001a\u0004\b6\u0010#R\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010$\u001a\u0004\b7\u0010#R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010.\u001a\u0004\b8\u0010-R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010.\u001a\u0004\b9\u0010-R\u0013\u0010 \u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b:\u0010+R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b;\u0010+R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010)\u001a\u0004\b<\u0010(R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b=\u0010+R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b>\u0010+R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b?\u0010+R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010)\u001a\u0004\b@\u0010(R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010.\u001a\u0004\bA\u0010-R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010.\u001a\u0004\bB\u0010-R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010.\u001a\u0004\bC\u0010-¨\u0006f"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/TopicResourceCode$ActStage;", "Ljava/io/Serializable;", AtomString.ATOM_EXT_current, "", "ifLogin", "mergeVoteAndDiscuss", "topicId", "", "voteId", "", "inVote", "stageIdx", "", "stageName", "showRank", "stageTime", "pointPurchaseLimit", "totalTicketLeft", "pointTicketBoughtNum", "cycleType", "cycleTicketLeft", "globalTicketLeft", "signUpBeginTime", "signUpEndTime", "voteBeginTime", "voteEndTime", "cycleVoteLimit", "selectNum", "beforeVoteBegin", "afterVoteEnd", "showSignUp", "signUpText", "signUpStatus", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getAfterVoteEnd", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getBeforeVoteBegin", "getCurrent", "getCycleTicketLeft", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCycleType", "()Ljava/lang/String;", "getCycleVoteLimit", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getGlobalTicketLeft", "getIfLogin", "getInVote", "getMergeVoteAndDiscuss", "getPointPurchaseLimit", "getPointTicketBoughtNum", "getSelectNum", "getShowRank", "getShowSignUp", "getSignUpBeginTime", "getSignUpEndTime", "getSignUpStatus", "getSignUpText", "getStageIdx", "getStageName", "getStageTime", "getTopicId", "getTotalTicketLeft", "getVoteBeginTime", "getVoteEndTime", "getVoteId", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/community/post/bean/TopicResourceCode$ActStage;", "equals", "other", "", "hashCode", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ActStage implements Serializable {

        @Nullable
        private final Boolean afterVoteEnd;

        @Nullable
        private final Boolean beforeVoteBegin;

        @Nullable
        private final Boolean current;

        @Nullable
        private final Integer cycleTicketLeft;

        @Nullable
        private final String cycleType;

        @Nullable
        private final Long cycleVoteLimit;

        @Nullable
        private final Integer globalTicketLeft;

        @Nullable
        private final Boolean ifLogin;

        @Nullable
        private final Boolean inVote;

        @Nullable
        private final Boolean mergeVoteAndDiscuss;

        @Nullable
        private final Integer pointPurchaseLimit;

        @Nullable
        private final Integer pointTicketBoughtNum;

        @Nullable
        private final Integer selectNum;

        @Nullable
        private final Boolean showRank;

        @Nullable
        private final Boolean showSignUp;

        @Nullable
        private final Long signUpBeginTime;

        @Nullable
        private final Long signUpEndTime;

        @Nullable
        private final String signUpStatus;

        @Nullable
        private final String signUpText;

        @Nullable
        private final Integer stageIdx;

        @Nullable
        private final String stageName;

        @Nullable
        private final String stageTime;

        @Nullable
        private final String topicId;

        @Nullable
        private final Integer totalTicketLeft;

        @Nullable
        private final Long voteBeginTime;

        @Nullable
        private final Long voteEndTime;

        @Nullable
        private final Long voteId;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getCurrent() {
            return this.current;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getStageTime() {
            return this.stageTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Integer getPointPurchaseLimit() {
            return this.pointPurchaseLimit;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final Integer getTotalTicketLeft() {
            return this.totalTicketLeft;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final Integer getPointTicketBoughtNum() {
            return this.pointTicketBoughtNum;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getCycleType() {
            return this.cycleType;
        }

        @Nullable
        /* JADX INFO: renamed from: component15, reason: from getter */
        public final Integer getCycleTicketLeft() {
            return this.cycleTicketLeft;
        }

        @Nullable
        /* JADX INFO: renamed from: component16, reason: from getter */
        public final Integer getGlobalTicketLeft() {
            return this.globalTicketLeft;
        }

        @Nullable
        /* JADX INFO: renamed from: component17, reason: from getter */
        public final Long getSignUpBeginTime() {
            return this.signUpBeginTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component18, reason: from getter */
        public final Long getSignUpEndTime() {
            return this.signUpEndTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component19, reason: from getter */
        public final Long getVoteBeginTime() {
            return this.voteBeginTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Boolean getIfLogin() {
            return this.ifLogin;
        }

        @Nullable
        /* JADX INFO: renamed from: component20, reason: from getter */
        public final Long getVoteEndTime() {
            return this.voteEndTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component21, reason: from getter */
        public final Long getCycleVoteLimit() {
            return this.cycleVoteLimit;
        }

        @Nullable
        /* JADX INFO: renamed from: component22, reason: from getter */
        public final Integer getSelectNum() {
            return this.selectNum;
        }

        @Nullable
        /* JADX INFO: renamed from: component23, reason: from getter */
        public final Boolean getBeforeVoteBegin() {
            return this.beforeVoteBegin;
        }

        @Nullable
        /* JADX INFO: renamed from: component24, reason: from getter */
        public final Boolean getAfterVoteEnd() {
            return this.afterVoteEnd;
        }

        @Nullable
        /* JADX INFO: renamed from: component25, reason: from getter */
        public final Boolean getShowSignUp() {
            return this.showSignUp;
        }

        @Nullable
        /* JADX INFO: renamed from: component26, reason: from getter */
        public final String getSignUpText() {
            return this.signUpText;
        }

        @Nullable
        /* JADX INFO: renamed from: component27, reason: from getter */
        public final String getSignUpStatus() {
            return this.signUpStatus;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Boolean getMergeVoteAndDiscuss() {
            return this.mergeVoteAndDiscuss;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTopicId() {
            return this.topicId;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Long getVoteId() {
            return this.voteId;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Boolean getInVote() {
            return this.inVote;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Integer getStageIdx() {
            return this.stageIdx;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getStageName() {
            return this.stageName;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final Boolean getShowRank() {
            return this.showRank;
        }

        @NotNull
        public final ActStage copy(@Nullable Boolean current, @Nullable Boolean ifLogin, @Nullable Boolean mergeVoteAndDiscuss, @Nullable String topicId, @Nullable Long voteId, @Nullable Boolean inVote, @Nullable Integer stageIdx, @Nullable String stageName, @Nullable Boolean showRank, @Nullable String stageTime, @Nullable Integer pointPurchaseLimit, @Nullable Integer totalTicketLeft, @Nullable Integer pointTicketBoughtNum, @Nullable String cycleType, @Nullable Integer cycleTicketLeft, @Nullable Integer globalTicketLeft, @Nullable Long signUpBeginTime, @Nullable Long signUpEndTime, @Nullable Long voteBeginTime, @Nullable Long voteEndTime, @Nullable Long cycleVoteLimit, @Nullable Integer selectNum, @Nullable Boolean beforeVoteBegin, @Nullable Boolean afterVoteEnd, @Nullable Boolean showSignUp, @Nullable String signUpText, @Nullable String signUpStatus) {
            return new ActStage(current, ifLogin, mergeVoteAndDiscuss, topicId, voteId, inVote, stageIdx, stageName, showRank, stageTime, pointPurchaseLimit, totalTicketLeft, pointTicketBoughtNum, cycleType, cycleTicketLeft, globalTicketLeft, signUpBeginTime, signUpEndTime, voteBeginTime, voteEndTime, cycleVoteLimit, selectNum, beforeVoteBegin, afterVoteEnd, showSignUp, signUpText, signUpStatus);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActStage)) {
                return false;
            }
            ActStage actStage = (ActStage) other;
            return Intrinsics.areEqual(this.current, actStage.current) && Intrinsics.areEqual(this.ifLogin, actStage.ifLogin) && Intrinsics.areEqual(this.mergeVoteAndDiscuss, actStage.mergeVoteAndDiscuss) && Intrinsics.areEqual(this.topicId, actStage.topicId) && Intrinsics.areEqual(this.voteId, actStage.voteId) && Intrinsics.areEqual(this.inVote, actStage.inVote) && Intrinsics.areEqual(this.stageIdx, actStage.stageIdx) && Intrinsics.areEqual(this.stageName, actStage.stageName) && Intrinsics.areEqual(this.showRank, actStage.showRank) && Intrinsics.areEqual(this.stageTime, actStage.stageTime) && Intrinsics.areEqual(this.pointPurchaseLimit, actStage.pointPurchaseLimit) && Intrinsics.areEqual(this.totalTicketLeft, actStage.totalTicketLeft) && Intrinsics.areEqual(this.pointTicketBoughtNum, actStage.pointTicketBoughtNum) && Intrinsics.areEqual(this.cycleType, actStage.cycleType) && Intrinsics.areEqual(this.cycleTicketLeft, actStage.cycleTicketLeft) && Intrinsics.areEqual(this.globalTicketLeft, actStage.globalTicketLeft) && Intrinsics.areEqual(this.signUpBeginTime, actStage.signUpBeginTime) && Intrinsics.areEqual(this.signUpEndTime, actStage.signUpEndTime) && Intrinsics.areEqual(this.voteBeginTime, actStage.voteBeginTime) && Intrinsics.areEqual(this.voteEndTime, actStage.voteEndTime) && Intrinsics.areEqual(this.cycleVoteLimit, actStage.cycleVoteLimit) && Intrinsics.areEqual(this.selectNum, actStage.selectNum) && Intrinsics.areEqual(this.beforeVoteBegin, actStage.beforeVoteBegin) && Intrinsics.areEqual(this.afterVoteEnd, actStage.afterVoteEnd) && Intrinsics.areEqual(this.showSignUp, actStage.showSignUp) && Intrinsics.areEqual(this.signUpText, actStage.signUpText) && Intrinsics.areEqual(this.signUpStatus, actStage.signUpStatus);
        }

        public int hashCode() {
            Boolean bool = this.current;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Boolean bool2 = this.ifLogin;
            int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            Boolean bool3 = this.mergeVoteAndDiscuss;
            int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
            String str = this.topicId;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            Long l = this.voteId;
            int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
            Boolean bool4 = this.inVote;
            int iHashCode6 = (iHashCode5 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
            Integer num = this.stageIdx;
            int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
            String str2 = this.stageName;
            int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Boolean bool5 = this.showRank;
            int iHashCode9 = (iHashCode8 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
            String str3 = this.stageTime;
            int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num2 = this.pointPurchaseLimit;
            int iHashCode11 = (iHashCode10 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.totalTicketLeft;
            int iHashCode12 = (iHashCode11 + (num3 == null ? 0 : num3.hashCode())) * 31;
            Integer num4 = this.pointTicketBoughtNum;
            int iHashCode13 = (iHashCode12 + (num4 == null ? 0 : num4.hashCode())) * 31;
            String str4 = this.cycleType;
            int iHashCode14 = (iHashCode13 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Integer num5 = this.cycleTicketLeft;
            int iHashCode15 = (iHashCode14 + (num5 == null ? 0 : num5.hashCode())) * 31;
            Integer num6 = this.globalTicketLeft;
            int iHashCode16 = (iHashCode15 + (num6 == null ? 0 : num6.hashCode())) * 31;
            Long l2 = this.signUpBeginTime;
            int iHashCode17 = (iHashCode16 + (l2 == null ? 0 : l2.hashCode())) * 31;
            Long l3 = this.signUpEndTime;
            int iHashCode18 = (iHashCode17 + (l3 == null ? 0 : l3.hashCode())) * 31;
            Long l4 = this.voteBeginTime;
            int iHashCode19 = (iHashCode18 + (l4 == null ? 0 : l4.hashCode())) * 31;
            Long l5 = this.voteEndTime;
            int iHashCode20 = (iHashCode19 + (l5 == null ? 0 : l5.hashCode())) * 31;
            Long l6 = this.cycleVoteLimit;
            int iHashCode21 = (iHashCode20 + (l6 == null ? 0 : l6.hashCode())) * 31;
            Integer num7 = this.selectNum;
            int iHashCode22 = (iHashCode21 + (num7 == null ? 0 : num7.hashCode())) * 31;
            Boolean bool6 = this.beforeVoteBegin;
            int iHashCode23 = (iHashCode22 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
            Boolean bool7 = this.afterVoteEnd;
            int iHashCode24 = (iHashCode23 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
            Boolean bool8 = this.showSignUp;
            int iHashCode25 = (iHashCode24 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
            String str5 = this.signUpText;
            int iHashCode26 = (iHashCode25 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.signUpStatus;
            return iHashCode26 + (str6 != null ? str6.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ActStage(current=" + this.current + ", ifLogin=" + this.ifLogin + ", mergeVoteAndDiscuss=" + this.mergeVoteAndDiscuss + ", topicId=" + this.topicId + ", voteId=" + this.voteId + ", inVote=" + this.inVote + ", stageIdx=" + this.stageIdx + ", stageName=" + this.stageName + ", showRank=" + this.showRank + ", stageTime=" + this.stageTime + ", pointPurchaseLimit=" + this.pointPurchaseLimit + ", totalTicketLeft=" + this.totalTicketLeft + ", pointTicketBoughtNum=" + this.pointTicketBoughtNum + ", cycleType=" + this.cycleType + ", cycleTicketLeft=" + this.cycleTicketLeft + ", globalTicketLeft=" + this.globalTicketLeft + ", signUpBeginTime=" + this.signUpBeginTime + ", signUpEndTime=" + this.signUpEndTime + ", voteBeginTime=" + this.voteBeginTime + ", voteEndTime=" + this.voteEndTime + ", cycleVoteLimit=" + this.cycleVoteLimit + ", selectNum=" + this.selectNum + ", beforeVoteBegin=" + this.beforeVoteBegin + ", afterVoteEnd=" + this.afterVoteEnd + ", showSignUp=" + this.showSignUp + ", signUpText=" + this.signUpText + ", signUpStatus=" + this.signUpStatus + DinamicTokenizer.TokenRPR;
        }

        public ActStage(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable String str, @Nullable Long l, @Nullable Boolean bool4, @Nullable Integer num, @Nullable String str2, @Nullable Boolean bool5, @Nullable String str3, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable String str4, @Nullable Integer num5, @Nullable Integer num6, @Nullable Long l2, @Nullable Long l3, @Nullable Long l4, @Nullable Long l5, @Nullable Long l6, @Nullable Integer num7, @Nullable Boolean bool6, @Nullable Boolean bool7, @Nullable Boolean bool8, @Nullable String str5, @Nullable String str6) {
            this.current = bool;
            this.ifLogin = bool2;
            this.mergeVoteAndDiscuss = bool3;
            this.topicId = str;
            this.voteId = l;
            this.inVote = bool4;
            this.stageIdx = num;
            this.stageName = str2;
            this.showRank = bool5;
            this.stageTime = str3;
            this.pointPurchaseLimit = num2;
            this.totalTicketLeft = num3;
            this.pointTicketBoughtNum = num4;
            this.cycleType = str4;
            this.cycleTicketLeft = num5;
            this.globalTicketLeft = num6;
            this.signUpBeginTime = l2;
            this.signUpEndTime = l3;
            this.voteBeginTime = l4;
            this.voteEndTime = l5;
            this.cycleVoteLimit = l6;
            this.selectNum = num7;
            this.beforeVoteBegin = bool6;
            this.afterVoteEnd = bool7;
            this.showSignUp = bool8;
            this.signUpText = str5;
            this.signUpStatus = str6;
        }

        @Nullable
        public final Boolean getCurrent() {
            return this.current;
        }

        @Nullable
        public final Boolean getIfLogin() {
            return this.ifLogin;
        }

        @Nullable
        public final Boolean getMergeVoteAndDiscuss() {
            return this.mergeVoteAndDiscuss;
        }

        @Nullable
        public final String getTopicId() {
            return this.topicId;
        }

        @Nullable
        public final Long getVoteId() {
            return this.voteId;
        }

        @Nullable
        public final Boolean getInVote() {
            return this.inVote;
        }

        @Nullable
        public final Integer getStageIdx() {
            return this.stageIdx;
        }

        @Nullable
        public final String getStageName() {
            return this.stageName;
        }

        @Nullable
        public final Boolean getShowRank() {
            return this.showRank;
        }

        @Nullable
        public final String getStageTime() {
            return this.stageTime;
        }

        @Nullable
        public final Integer getPointPurchaseLimit() {
            return this.pointPurchaseLimit;
        }

        @Nullable
        public final Integer getTotalTicketLeft() {
            return this.totalTicketLeft;
        }

        @Nullable
        public final Integer getPointTicketBoughtNum() {
            return this.pointTicketBoughtNum;
        }

        @Nullable
        public final String getCycleType() {
            return this.cycleType;
        }

        @Nullable
        public final Integer getCycleTicketLeft() {
            return this.cycleTicketLeft;
        }

        @Nullable
        public final Integer getGlobalTicketLeft() {
            return this.globalTicketLeft;
        }

        @Nullable
        public final Long getSignUpBeginTime() {
            return this.signUpBeginTime;
        }

        @Nullable
        public final Long getSignUpEndTime() {
            return this.signUpEndTime;
        }

        @Nullable
        public final Long getVoteBeginTime() {
            return this.voteBeginTime;
        }

        @Nullable
        public final Long getVoteEndTime() {
            return this.voteEndTime;
        }

        @Nullable
        public final Long getCycleVoteLimit() {
            return this.cycleVoteLimit;
        }

        @Nullable
        public final Integer getSelectNum() {
            return this.selectNum;
        }

        @Nullable
        public final Boolean getBeforeVoteBegin() {
            return this.beforeVoteBegin;
        }

        @Nullable
        public final Boolean getAfterVoteEnd() {
            return this.afterVoteEnd;
        }

        @Nullable
        public final Boolean getShowSignUp() {
            return this.showSignUp;
        }

        @Nullable
        public final String getSignUpText() {
            return this.signUpText;
        }

        @Nullable
        public final String getSignUpStatus() {
            return this.signUpStatus;
        }
    }
}
