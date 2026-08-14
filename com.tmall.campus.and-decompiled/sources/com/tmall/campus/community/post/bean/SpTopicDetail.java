package com.tmall.campus.community.post.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SpTopicBeans.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001b\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/SpTopicDetail;", "", "topic", "Lcom/tmall/campus/community/post/bean/SpTopicInfo;", "actStageList", "", "Lcom/tmall/campus/community/post/bean/ActStageInfo;", "(Lcom/tmall/campus/community/post/bean/SpTopicInfo;Ljava/util/List;)V", "getActStageList", "()Ljava/util/List;", "getTopic", "()Lcom/tmall/campus/community/post/bean/SpTopicInfo;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class SpTopicDetail {

    @Nullable
    private final List<ActStageInfo> actStageList;

    @Nullable
    private final SpTopicInfo topic;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SpTopicDetail copy$default(SpTopicDetail spTopicDetail, SpTopicInfo spTopicInfo, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            spTopicInfo = spTopicDetail.topic;
        }
        if ((i & 2) != 0) {
            list = spTopicDetail.actStageList;
        }
        return spTopicDetail.copy(spTopicInfo, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SpTopicInfo getTopic() {
        return this.topic;
    }

    @Nullable
    public final List<ActStageInfo> component2() {
        return this.actStageList;
    }

    @NotNull
    public final SpTopicDetail copy(@Nullable SpTopicInfo topic, @Nullable List<ActStageInfo> actStageList) {
        return new SpTopicDetail(topic, actStageList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpTopicDetail)) {
            return false;
        }
        SpTopicDetail spTopicDetail = (SpTopicDetail) other;
        return Intrinsics.areEqual(this.topic, spTopicDetail.topic) && Intrinsics.areEqual(this.actStageList, spTopicDetail.actStageList);
    }

    public int hashCode() {
        SpTopicInfo spTopicInfo = this.topic;
        int iHashCode = (spTopicInfo == null ? 0 : spTopicInfo.hashCode()) * 31;
        List<ActStageInfo> list = this.actStageList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SpTopicDetail(topic=" + this.topic + ", actStageList=" + this.actStageList + DinamicTokenizer.TokenRPR;
    }

    public SpTopicDetail(@Nullable SpTopicInfo spTopicInfo, @Nullable List<ActStageInfo> list) {
        this.topic = spTopicInfo;
        this.actStageList = list;
    }

    @Nullable
    public final SpTopicInfo getTopic() {
        return this.topic;
    }

    @Nullable
    public final List<ActStageInfo> getActStageList() {
        return this.actStageList;
    }
}
