package com.tmall.campus.community.community.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PartnerSquareBgResourceCode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0011\u0012\u0013B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/community/community/bean/PartnerSquareBgResourceCode;", "", "resourceFrameList", "", "Lcom/tmall/campus/community/community/bean/PartnerSquareBgResourceCode$PartnerSquareBgFrame;", "(Ljava/util/List;)V", "getResourceFrameList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "BackgroundInfo", "PartnerSquareBackground", "PartnerSquareBgFrame", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PartnerSquareBgResourceCode {

    @Nullable
    private final List<PartnerSquareBgFrame> resourceFrameList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PartnerSquareBgResourceCode copy$default(PartnerSquareBgResourceCode partnerSquareBgResourceCode, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = partnerSquareBgResourceCode.resourceFrameList;
        }
        return partnerSquareBgResourceCode.copy(list);
    }

    @Nullable
    public final List<PartnerSquareBgFrame> component1() {
        return this.resourceFrameList;
    }

    @NotNull
    public final PartnerSquareBgResourceCode copy(@Nullable List<PartnerSquareBgFrame> resourceFrameList) {
        return new PartnerSquareBgResourceCode(resourceFrameList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PartnerSquareBgResourceCode) && Intrinsics.areEqual(this.resourceFrameList, ((PartnerSquareBgResourceCode) other).resourceFrameList);
    }

    public int hashCode() {
        List<PartnerSquareBgFrame> list = this.resourceFrameList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "PartnerSquareBgResourceCode(resourceFrameList=" + this.resourceFrameList + DinamicTokenizer.TokenRPR;
    }

    public PartnerSquareBgResourceCode(@Nullable List<PartnerSquareBgFrame> list) {
        this.resourceFrameList = list;
    }

    @Nullable
    public final List<PartnerSquareBgFrame> getResourceFrameList() {
        return this.resourceFrameList;
    }

    /* JADX INFO: compiled from: PartnerSquareBgResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/community/community/bean/PartnerSquareBgResourceCode$PartnerSquareBgFrame;", "", "planData", "Lcom/tmall/campus/community/community/bean/PartnerSquareBgResourceCode$PartnerSquareBackground;", "resourceFrameId", "", "(Lcom/tmall/campus/community/community/bean/PartnerSquareBgResourceCode$PartnerSquareBackground;Ljava/lang/String;)V", "getPlanData", "()Lcom/tmall/campus/community/community/bean/PartnerSquareBgResourceCode$PartnerSquareBackground;", "getResourceFrameId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class PartnerSquareBgFrame {

        @NotNull
        private final PartnerSquareBackground planData;

        @Nullable
        private final String resourceFrameId;

        public static /* synthetic */ PartnerSquareBgFrame copy$default(PartnerSquareBgFrame partnerSquareBgFrame, PartnerSquareBackground partnerSquareBackground, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                partnerSquareBackground = partnerSquareBgFrame.planData;
            }
            if ((i & 2) != 0) {
                str = partnerSquareBgFrame.resourceFrameId;
            }
            return partnerSquareBgFrame.copy(partnerSquareBackground, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PartnerSquareBackground getPlanData() {
            return this.planData;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getResourceFrameId() {
            return this.resourceFrameId;
        }

        @NotNull
        public final PartnerSquareBgFrame copy(@NotNull PartnerSquareBackground planData, @Nullable String resourceFrameId) {
            Intrinsics.checkNotNullParameter(planData, "planData");
            return new PartnerSquareBgFrame(planData, resourceFrameId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PartnerSquareBgFrame)) {
                return false;
            }
            PartnerSquareBgFrame partnerSquareBgFrame = (PartnerSquareBgFrame) other;
            return Intrinsics.areEqual(this.planData, partnerSquareBgFrame.planData) && Intrinsics.areEqual(this.resourceFrameId, partnerSquareBgFrame.resourceFrameId);
        }

        public int hashCode() {
            int iHashCode = this.planData.hashCode() * 31;
            String str = this.resourceFrameId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "PartnerSquareBgFrame(planData=" + this.planData + ", resourceFrameId=" + this.resourceFrameId + DinamicTokenizer.TokenRPR;
        }

        public PartnerSquareBgFrame(@NotNull PartnerSquareBackground planData, @Nullable String str) {
            Intrinsics.checkNotNullParameter(planData, "planData");
            this.planData = planData;
            this.resourceFrameId = str;
        }

        @NotNull
        public final PartnerSquareBackground getPlanData() {
            return this.planData;
        }

        @Nullable
        public final String getResourceFrameId() {
            return this.resourceFrameId;
        }
    }

    /* JADX INFO: compiled from: PartnerSquareBgResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\t\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/community/community/bean/PartnerSquareBgResourceCode$PartnerSquareBackground;", "", AtomString.ATOM_EXT_background, "", "Lcom/tmall/campus/community/community/bean/PartnerSquareBgResourceCode$BackgroundInfo;", "(Ljava/util/List;)V", "getBackground", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class PartnerSquareBackground {

        @Nullable
        private final List<BackgroundInfo> background;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PartnerSquareBackground copy$default(PartnerSquareBackground partnerSquareBackground, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = partnerSquareBackground.background;
            }
            return partnerSquareBackground.copy(list);
        }

        @Nullable
        public final List<BackgroundInfo> component1() {
            return this.background;
        }

        @NotNull
        public final PartnerSquareBackground copy(@Nullable List<BackgroundInfo> background) {
            return new PartnerSquareBackground(background);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PartnerSquareBackground) && Intrinsics.areEqual(this.background, ((PartnerSquareBackground) other).background);
        }

        public int hashCode() {
            List<BackgroundInfo> list = this.background;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "PartnerSquareBackground(background=" + this.background + DinamicTokenizer.TokenRPR;
        }

        public PartnerSquareBackground(@Nullable List<BackgroundInfo> list) {
            this.background = list;
        }

        @Nullable
        public final List<BackgroundInfo> getBackground() {
            return this.background;
        }
    }

    /* JADX INFO: compiled from: PartnerSquareBgResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/community/community/bean/PartnerSquareBgResourceCode$BackgroundInfo;", "", "campusList", "", "url", "(Ljava/lang/String;Ljava/lang/String;)V", "getCampusList", "()Ljava/lang/String;", "getUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class BackgroundInfo {

        @Nullable
        private final String campusList;

        @Nullable
        private final String url;

        public static /* synthetic */ BackgroundInfo copy$default(BackgroundInfo backgroundInfo, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = backgroundInfo.campusList;
            }
            if ((i & 2) != 0) {
                str2 = backgroundInfo.url;
            }
            return backgroundInfo.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCampusList() {
            return this.campusList;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final BackgroundInfo copy(@JSONField(name = "DELIVERY_AREA_GROUP_ID_LIST") @Nullable String campusList, @Nullable String url) {
            return new BackgroundInfo(campusList, url);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BackgroundInfo)) {
                return false;
            }
            BackgroundInfo backgroundInfo = (BackgroundInfo) other;
            return Intrinsics.areEqual(this.campusList, backgroundInfo.campusList) && Intrinsics.areEqual(this.url, backgroundInfo.url);
        }

        public int hashCode() {
            String str = this.campusList;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.url;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BackgroundInfo(campusList=" + this.campusList + ", url=" + this.url + DinamicTokenizer.TokenRPR;
        }

        public BackgroundInfo(@JSONField(name = "DELIVERY_AREA_GROUP_ID_LIST") @Nullable String str, @Nullable String str2) {
            this.campusList = str;
            this.url = str2;
        }

        @Nullable
        public final String getCampusList() {
            return this.campusList;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }
    }
}
