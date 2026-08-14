package com.tmall.campus.community.post.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.photoselector.MediaFile;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TradePostDraft.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u0018Jt\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015¨\u0006)"}, m86443d2 = {"Lcom/tmall/campus/community/post/bean/TradePostDraft;", "", "goodsTitle", "", "goodsContent", "topicList", "", "Lcom/tmall/campus/community/post/bean/SelectedTopic;", "mediaFiles", "Lcom/tmall/campus/photoselector/MediaFile;", "paidFiles", "", "flowerNum", "sameSchool", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;)V", "getFlowerNum", "()Ljava/lang/String;", "getGoodsContent", "getGoodsTitle", "getMediaFiles", "()Ljava/util/List;", "getPaidFiles", "getSameSchool", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTopicList", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/tmall/campus/community/post/bean/TradePostDraft;", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class TradePostDraft {

    @Nullable
    private final String flowerNum;

    @Nullable
    private final String goodsContent;

    @Nullable
    private final String goodsTitle;

    @Nullable
    private final List<MediaFile> mediaFiles;

    @Nullable
    private final List<String> paidFiles;

    @Nullable
    private final Boolean sameSchool;

    @Nullable
    private final List<SelectedTopic> topicList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TradePostDraft copy$default(TradePostDraft tradePostDraft, String str, String str2, List list, List list2, List list3, String str3, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tradePostDraft.goodsTitle;
        }
        if ((i & 2) != 0) {
            str2 = tradePostDraft.goodsContent;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            list = tradePostDraft.topicList;
        }
        List list4 = list;
        if ((i & 8) != 0) {
            list2 = tradePostDraft.mediaFiles;
        }
        List list5 = list2;
        if ((i & 16) != 0) {
            list3 = tradePostDraft.paidFiles;
        }
        List list6 = list3;
        if ((i & 32) != 0) {
            str3 = tradePostDraft.flowerNum;
        }
        String str5 = str3;
        if ((i & 64) != 0) {
            bool = tradePostDraft.sameSchool;
        }
        return tradePostDraft.copy(str, str4, list4, list5, list6, str5, bool);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGoodsTitle() {
        return this.goodsTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGoodsContent() {
        return this.goodsContent;
    }

    @Nullable
    public final List<SelectedTopic> component3() {
        return this.topicList;
    }

    @Nullable
    public final List<MediaFile> component4() {
        return this.mediaFiles;
    }

    @Nullable
    public final List<String> component5() {
        return this.paidFiles;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFlowerNum() {
        return this.flowerNum;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getSameSchool() {
        return this.sameSchool;
    }

    @NotNull
    public final TradePostDraft copy(@Nullable String goodsTitle, @Nullable String goodsContent, @Nullable List<SelectedTopic> topicList, @Nullable List<MediaFile> mediaFiles, @Nullable List<String> paidFiles, @Nullable String flowerNum, @Nullable Boolean sameSchool) {
        return new TradePostDraft(goodsTitle, goodsContent, topicList, mediaFiles, paidFiles, flowerNum, sameSchool);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradePostDraft)) {
            return false;
        }
        TradePostDraft tradePostDraft = (TradePostDraft) other;
        return Intrinsics.areEqual(this.goodsTitle, tradePostDraft.goodsTitle) && Intrinsics.areEqual(this.goodsContent, tradePostDraft.goodsContent) && Intrinsics.areEqual(this.topicList, tradePostDraft.topicList) && Intrinsics.areEqual(this.mediaFiles, tradePostDraft.mediaFiles) && Intrinsics.areEqual(this.paidFiles, tradePostDraft.paidFiles) && Intrinsics.areEqual(this.flowerNum, tradePostDraft.flowerNum) && Intrinsics.areEqual(this.sameSchool, tradePostDraft.sameSchool);
    }

    public int hashCode() {
        String str = this.goodsTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.goodsContent;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<SelectedTopic> list = this.topicList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<MediaFile> list2 = this.mediaFiles;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.paidFiles;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str3 = this.flowerNum;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.sameSchool;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TradePostDraft(goodsTitle=" + this.goodsTitle + ", goodsContent=" + this.goodsContent + ", topicList=" + this.topicList + ", mediaFiles=" + this.mediaFiles + ", paidFiles=" + this.paidFiles + ", flowerNum=" + this.flowerNum + ", sameSchool=" + this.sameSchool + DinamicTokenizer.TokenRPR;
    }

    public TradePostDraft(@Nullable String str, @Nullable String str2, @Nullable List<SelectedTopic> list, @Nullable List<MediaFile> list2, @Nullable List<String> list3, @Nullable String str3, @Nullable Boolean bool) {
        this.goodsTitle = str;
        this.goodsContent = str2;
        this.topicList = list;
        this.mediaFiles = list2;
        this.paidFiles = list3;
        this.flowerNum = str3;
        this.sameSchool = bool;
    }

    @Nullable
    public final String getGoodsTitle() {
        return this.goodsTitle;
    }

    @Nullable
    public final String getGoodsContent() {
        return this.goodsContent;
    }

    @Nullable
    public final List<SelectedTopic> getTopicList() {
        return this.topicList;
    }

    @Nullable
    public final List<MediaFile> getMediaFiles() {
        return this.mediaFiles;
    }

    @Nullable
    public final List<String> getPaidFiles() {
        return this.paidFiles;
    }

    @Nullable
    public final String getFlowerNum() {
        return this.flowerNum;
    }

    @Nullable
    public final Boolean getSameSchool() {
        return this.sameSchool;
    }
}
