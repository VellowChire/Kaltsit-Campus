package com.tmall.campus.community.community.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommunityTabResourceCode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0015\u0016\u0017B!\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode;", "", "resourceFrameList", "", "Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$ResourceFrame;", "resourceId", "", "(Ljava/util/List;Ljava/lang/String;)V", "getResourceFrameList", "()Ljava/util/List;", "getResourceId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "CommunityTabInfo", "CommunityTabs", "ResourceFrame", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CommunityTabResourceCode {

    @Nullable
    private final List<ResourceFrame> resourceFrameList;

    @Nullable
    private final String resourceId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CommunityTabResourceCode copy$default(CommunityTabResourceCode communityTabResourceCode, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = communityTabResourceCode.resourceFrameList;
        }
        if ((i & 2) != 0) {
            str = communityTabResourceCode.resourceId;
        }
        return communityTabResourceCode.copy(list, str);
    }

    @Nullable
    public final List<ResourceFrame> component1() {
        return this.resourceFrameList;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResourceId() {
        return this.resourceId;
    }

    @NotNull
    public final CommunityTabResourceCode copy(@Nullable List<ResourceFrame> resourceFrameList, @Nullable String resourceId) {
        return new CommunityTabResourceCode(resourceFrameList, resourceId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommunityTabResourceCode)) {
            return false;
        }
        CommunityTabResourceCode communityTabResourceCode = (CommunityTabResourceCode) other;
        return Intrinsics.areEqual(this.resourceFrameList, communityTabResourceCode.resourceFrameList) && Intrinsics.areEqual(this.resourceId, communityTabResourceCode.resourceId);
    }

    public int hashCode() {
        List<ResourceFrame> list = this.resourceFrameList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.resourceId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CommunityTabResourceCode(resourceFrameList=" + this.resourceFrameList + ", resourceId=" + this.resourceId + DinamicTokenizer.TokenRPR;
    }

    public CommunityTabResourceCode(@Nullable List<ResourceFrame> list, @Nullable String str) {
        this.resourceFrameList = list;
        this.resourceId = str;
    }

    @Nullable
    public final List<ResourceFrame> getResourceFrameList() {
        return this.resourceFrameList;
    }

    @Nullable
    public final String getResourceId() {
        return this.resourceId;
    }

    /* JADX INFO: compiled from: CommunityTabResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$ResourceFrame;", "", "planData", "Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabs;", "(Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabs;)V", "getPlanData", "()Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabs;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ResourceFrame {

        @NotNull
        private final CommunityTabs planData;

        public static /* synthetic */ ResourceFrame copy$default(ResourceFrame resourceFrame, CommunityTabs communityTabs, int i, Object obj) {
            if ((i & 1) != 0) {
                communityTabs = resourceFrame.planData;
            }
            return resourceFrame.copy(communityTabs);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CommunityTabs getPlanData() {
            return this.planData;
        }

        @NotNull
        public final ResourceFrame copy(@NotNull CommunityTabs planData) {
            Intrinsics.checkNotNullParameter(planData, "planData");
            return new ResourceFrame(planData);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ResourceFrame) && Intrinsics.areEqual(this.planData, ((ResourceFrame) other).planData);
        }

        public int hashCode() {
            return this.planData.hashCode();
        }

        @NotNull
        public String toString() {
            return "ResourceFrame(planData=" + this.planData + DinamicTokenizer.TokenRPR;
        }

        public ResourceFrame(@NotNull CommunityTabs planData) {
            Intrinsics.checkNotNullParameter(planData, "planData");
            this.planData = planData;
        }

        @NotNull
        public final CommunityTabs getPlanData() {
            return this.planData;
        }
    }

    /* JADX INFO: compiled from: CommunityTabResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\t\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabs;", "", "communityTabs", "", "Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabInfo;", "(Ljava/util/List;)V", "getCommunityTabs", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CommunityTabs {

        @Nullable
        private final List<CommunityTabInfo> communityTabs;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CommunityTabs copy$default(CommunityTabs communityTabs, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = communityTabs.communityTabs;
            }
            return communityTabs.copy(list);
        }

        @Nullable
        public final List<CommunityTabInfo> component1() {
            return this.communityTabs;
        }

        @NotNull
        public final CommunityTabs copy(@Nullable List<CommunityTabInfo> communityTabs) {
            return new CommunityTabs(communityTabs);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CommunityTabs) && Intrinsics.areEqual(this.communityTabs, ((CommunityTabs) other).communityTabs);
        }

        public int hashCode() {
            List<CommunityTabInfo> list = this.communityTabs;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "CommunityTabs(communityTabs=" + this.communityTabs + DinamicTokenizer.TokenRPR;
        }

        public CommunityTabs(@Nullable List<CommunityTabInfo> list) {
            this.communityTabs = list;
        }

        @Nullable
        public final List<CommunityTabInfo> getCommunityTabs() {
            return this.communityTabs;
        }
    }

    /* JADX INFO: compiled from: CommunityTabResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001:\u0002/0BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u0010'\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jl\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020\n2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\bHÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001f¨\u00061"}, m86443d2 = {"Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabInfo;", "", "tabName", "", "tabKey", "tabLogo", "tabType", "logoResourceId", "", "whiteMode", "", "topUIParams", "Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabInfo$TopUiParams;", "extra", "Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabInfo$TabExtraInfo;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabInfo$TopUiParams;Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabInfo$TabExtraInfo;)V", "getExtra", "()Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabInfo$TabExtraInfo;", "getLogoResourceId", "()Ljava/lang/Integer;", "setLogoResourceId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTabKey", "()Ljava/lang/String;", "getTabLogo", "getTabName", "getTabType", "getTopUIParams", "()Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabInfo$TopUiParams;", "getWhiteMode", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabInfo$TopUiParams;Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabInfo$TabExtraInfo;)Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabInfo;", "equals", "other", "hashCode", AtomString.ATOM_toString, "TabExtraInfo", "TopUiParams", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CommunityTabInfo {

        @Nullable
        private final TabExtraInfo extra;

        @Nullable
        private Integer logoResourceId;

        @Nullable
        private final String tabKey;

        @Nullable
        private final String tabLogo;

        @Nullable
        private final String tabName;

        @NotNull
        private final String tabType;

        @Nullable
        private final TopUiParams topUIParams;

        @Nullable
        private final Boolean whiteMode;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTabName() {
            return this.tabName;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTabKey() {
            return this.tabKey;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTabLogo() {
            return this.tabLogo;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTabType() {
            return this.tabType;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Integer getLogoResourceId() {
            return this.logoResourceId;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Boolean getWhiteMode() {
            return this.whiteMode;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final TopUiParams getTopUIParams() {
            return this.topUIParams;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final TabExtraInfo getExtra() {
            return this.extra;
        }

        @NotNull
        public final CommunityTabInfo copy(@Nullable String tabName, @Nullable String tabKey, @Nullable String tabLogo, @NotNull String tabType, @Nullable Integer logoResourceId, @Nullable Boolean whiteMode, @Nullable TopUiParams topUIParams, @Nullable TabExtraInfo extra) {
            Intrinsics.checkNotNullParameter(tabType, "tabType");
            return new CommunityTabInfo(tabName, tabKey, tabLogo, tabType, logoResourceId, whiteMode, topUIParams, extra);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CommunityTabInfo)) {
                return false;
            }
            CommunityTabInfo communityTabInfo = (CommunityTabInfo) other;
            return Intrinsics.areEqual(this.tabName, communityTabInfo.tabName) && Intrinsics.areEqual(this.tabKey, communityTabInfo.tabKey) && Intrinsics.areEqual(this.tabLogo, communityTabInfo.tabLogo) && Intrinsics.areEqual(this.tabType, communityTabInfo.tabType) && Intrinsics.areEqual(this.logoResourceId, communityTabInfo.logoResourceId) && Intrinsics.areEqual(this.whiteMode, communityTabInfo.whiteMode) && Intrinsics.areEqual(this.topUIParams, communityTabInfo.topUIParams) && Intrinsics.areEqual(this.extra, communityTabInfo.extra);
        }

        public int hashCode() {
            String str = this.tabName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.tabKey;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.tabLogo;
            int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.tabType.hashCode()) * 31;
            Integer num = this.logoResourceId;
            int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            Boolean bool = this.whiteMode;
            int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
            TopUiParams topUiParams = this.topUIParams;
            int iHashCode6 = (iHashCode5 + (topUiParams == null ? 0 : topUiParams.hashCode())) * 31;
            TabExtraInfo tabExtraInfo = this.extra;
            return iHashCode6 + (tabExtraInfo != null ? tabExtraInfo.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CommunityTabInfo(tabName=" + this.tabName + ", tabKey=" + this.tabKey + ", tabLogo=" + this.tabLogo + ", tabType=" + this.tabType + ", logoResourceId=" + this.logoResourceId + ", whiteMode=" + this.whiteMode + ", topUIParams=" + this.topUIParams + ", extra=" + this.extra + DinamicTokenizer.TokenRPR;
        }

        public CommunityTabInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull String tabType, @Nullable Integer num, @Nullable Boolean bool, @Nullable TopUiParams topUiParams, @Nullable TabExtraInfo tabExtraInfo) {
            Intrinsics.checkNotNullParameter(tabType, "tabType");
            this.tabName = str;
            this.tabKey = str2;
            this.tabLogo = str3;
            this.tabType = tabType;
            this.logoResourceId = num;
            this.whiteMode = bool;
            this.topUIParams = topUiParams;
            this.extra = tabExtraInfo;
        }

        @Nullable
        public final String getTabName() {
            return this.tabName;
        }

        @Nullable
        public final String getTabKey() {
            return this.tabKey;
        }

        @Nullable
        public final String getTabLogo() {
            return this.tabLogo;
        }

        @NotNull
        public final String getTabType() {
            return this.tabType;
        }

        @Nullable
        public final Integer getLogoResourceId() {
            return this.logoResourceId;
        }

        public final void setLogoResourceId(@Nullable Integer num) {
            this.logoResourceId = num;
        }

        @Nullable
        public final Boolean getWhiteMode() {
            return this.whiteMode;
        }

        @Nullable
        public final TopUiParams getTopUIParams() {
            return this.topUIParams;
        }

        @Nullable
        public final TabExtraInfo getExtra() {
            return this.extra;
        }

        /* JADX INFO: compiled from: CommunityTabResourceCode.kt */
        @Keep
        @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabInfo$TabExtraInfo;", "", "linkUrl", "", "topicId", "(Ljava/lang/String;Ljava/lang/String;)V", "getLinkUrl", "()Ljava/lang/String;", "getTopicId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final /* data */ class TabExtraInfo {

            @Nullable
            private final String linkUrl;

            @Nullable
            private final String topicId;

            public static /* synthetic */ TabExtraInfo copy$default(TabExtraInfo tabExtraInfo, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = tabExtraInfo.linkUrl;
                }
                if ((i & 2) != 0) {
                    str2 = tabExtraInfo.topicId;
                }
                return tabExtraInfo.copy(str, str2);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getLinkUrl() {
                return this.linkUrl;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getTopicId() {
                return this.topicId;
            }

            @NotNull
            public final TabExtraInfo copy(@Nullable String linkUrl, @Nullable String topicId) {
                return new TabExtraInfo(linkUrl, topicId);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TabExtraInfo)) {
                    return false;
                }
                TabExtraInfo tabExtraInfo = (TabExtraInfo) other;
                return Intrinsics.areEqual(this.linkUrl, tabExtraInfo.linkUrl) && Intrinsics.areEqual(this.topicId, tabExtraInfo.topicId);
            }

            public int hashCode() {
                String str = this.linkUrl;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.topicId;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "TabExtraInfo(linkUrl=" + this.linkUrl + ", topicId=" + this.topicId + DinamicTokenizer.TokenRPR;
            }

            public TabExtraInfo(@Nullable String str, @Nullable String str2) {
                this.linkUrl = str;
                this.topicId = str2;
            }

            @Nullable
            public final String getLinkUrl() {
                return this.linkUrl;
            }

            @Nullable
            public final String getTopicId() {
                return this.topicId;
            }
        }

        /* JADX INFO: compiled from: CommunityTabResourceCode.kt */
        @Keep
        @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J2\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\t¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabInfo$TopUiParams;", "", "backGroundUrl", "", "backGroundResourceId", "", "backGroundColor", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getBackGroundColor", "()Ljava/lang/String;", "getBackGroundResourceId", "()Ljava/lang/Integer;", "setBackGroundResourceId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getBackGroundUrl", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/tmall/campus/community/community/bean/CommunityTabResourceCode$CommunityTabInfo$TopUiParams;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final /* data */ class TopUiParams {

            @Nullable
            private final String backGroundColor;

            @Nullable
            private Integer backGroundResourceId;

            @Nullable
            private final String backGroundUrl;

            public static /* synthetic */ TopUiParams copy$default(TopUiParams topUiParams, String str, Integer num, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = topUiParams.backGroundUrl;
                }
                if ((i & 2) != 0) {
                    num = topUiParams.backGroundResourceId;
                }
                if ((i & 4) != 0) {
                    str2 = topUiParams.backGroundColor;
                }
                return topUiParams.copy(str, num, str2);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getBackGroundUrl() {
                return this.backGroundUrl;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Integer getBackGroundResourceId() {
                return this.backGroundResourceId;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getBackGroundColor() {
                return this.backGroundColor;
            }

            @NotNull
            public final TopUiParams copy(@Nullable String backGroundUrl, @Nullable Integer backGroundResourceId, @Nullable String backGroundColor) {
                return new TopUiParams(backGroundUrl, backGroundResourceId, backGroundColor);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TopUiParams)) {
                    return false;
                }
                TopUiParams topUiParams = (TopUiParams) other;
                return Intrinsics.areEqual(this.backGroundUrl, topUiParams.backGroundUrl) && Intrinsics.areEqual(this.backGroundResourceId, topUiParams.backGroundResourceId) && Intrinsics.areEqual(this.backGroundColor, topUiParams.backGroundColor);
            }

            public int hashCode() {
                String str = this.backGroundUrl;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                Integer num = this.backGroundResourceId;
                int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
                String str2 = this.backGroundColor;
                return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "TopUiParams(backGroundUrl=" + this.backGroundUrl + ", backGroundResourceId=" + this.backGroundResourceId + ", backGroundColor=" + this.backGroundColor + DinamicTokenizer.TokenRPR;
            }

            public TopUiParams(@Nullable String str, @Nullable Integer num, @Nullable String str2) {
                this.backGroundUrl = str;
                this.backGroundResourceId = num;
                this.backGroundColor = str2;
            }

            @Nullable
            public final String getBackGroundUrl() {
                return this.backGroundUrl;
            }

            @Nullable
            public final Integer getBackGroundResourceId() {
                return this.backGroundResourceId;
            }

            public final void setBackGroundResourceId(@Nullable Integer num) {
                this.backGroundResourceId = num;
            }

            @Nullable
            public final String getBackGroundColor() {
                return this.backGroundColor;
            }
        }
    }
}
