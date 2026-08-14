package com.tmall.campus.home.commodity.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RecommendCommodityResourceCode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0014\u0015\u0016B\u001b\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/bean/RecommendCommodityResourceCode;", "", "recommendCommodityCode", "Lcom/tmall/campus/home/commodity/bean/RecommendCommodityResourceCode$RecommendCommodityCode;", "moduleName", "", "(Lcom/tmall/campus/home/commodity/bean/RecommendCommodityResourceCode$RecommendCommodityCode;Ljava/lang/String;)V", "getModuleName", "()Ljava/lang/String;", "getRecommendCommodityCode", "()Lcom/tmall/campus/home/commodity/bean/RecommendCommodityResourceCode$RecommendCommodityCode;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "AppItemRecommendRecallResDTO", "CommodityList", "RecommendCommodityCode", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class RecommendCommodityResourceCode {

    @Nullable
    private final String moduleName;

    @Nullable
    private final RecommendCommodityCode recommendCommodityCode;

    public static /* synthetic */ RecommendCommodityResourceCode copy$default(RecommendCommodityResourceCode recommendCommodityResourceCode, RecommendCommodityCode recommendCommodityCode, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            recommendCommodityCode = recommendCommodityResourceCode.recommendCommodityCode;
        }
        if ((i & 2) != 0) {
            str = recommendCommodityResourceCode.moduleName;
        }
        return recommendCommodityResourceCode.copy(recommendCommodityCode, str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RecommendCommodityCode getRecommendCommodityCode() {
        return this.recommendCommodityCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModuleName() {
        return this.moduleName;
    }

    @NotNull
    public final RecommendCommodityResourceCode copy(@JSONField(name = "item-recommend") @Nullable RecommendCommodityCode recommendCommodityCode, @Nullable String moduleName) {
        return new RecommendCommodityResourceCode(recommendCommodityCode, moduleName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendCommodityResourceCode)) {
            return false;
        }
        RecommendCommodityResourceCode recommendCommodityResourceCode = (RecommendCommodityResourceCode) other;
        return Intrinsics.areEqual(this.recommendCommodityCode, recommendCommodityResourceCode.recommendCommodityCode) && Intrinsics.areEqual(this.moduleName, recommendCommodityResourceCode.moduleName);
    }

    public int hashCode() {
        RecommendCommodityCode recommendCommodityCode = this.recommendCommodityCode;
        int iHashCode = (recommendCommodityCode == null ? 0 : recommendCommodityCode.hashCode()) * 31;
        String str = this.moduleName;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RecommendCommodityResourceCode(recommendCommodityCode=" + this.recommendCommodityCode + ", moduleName=" + this.moduleName + DinamicTokenizer.TokenRPR;
    }

    public RecommendCommodityResourceCode(@JSONField(name = "item-recommend") @Nullable RecommendCommodityCode recommendCommodityCode, @Nullable String str) {
        this.recommendCommodityCode = recommendCommodityCode;
        this.moduleName = str;
    }

    @Nullable
    public final RecommendCommodityCode getRecommendCommodityCode() {
        return this.recommendCommodityCode;
    }

    @Nullable
    public final String getModuleName() {
        return this.moduleName;
    }

    /* JADX INFO: compiled from: RecommendCommodityResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/bean/RecommendCommodityResourceCode$RecommendCommodityCode;", "", "data", "", "Lcom/tmall/campus/home/commodity/bean/RecommendCommodityResourceCode$CommodityList;", "resName", "", "(Ljava/util/List;Ljava/lang/String;)V", "getData", "()Ljava/util/List;", "getResName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class RecommendCommodityCode {

        @Nullable
        private final List<CommodityList> data;

        @Nullable
        private final String resName;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RecommendCommodityCode copy$default(RecommendCommodityCode recommendCommodityCode, List list, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = recommendCommodityCode.data;
            }
            if ((i & 2) != 0) {
                str = recommendCommodityCode.resName;
            }
            return recommendCommodityCode.copy(list, str);
        }

        @Nullable
        public final List<CommodityList> component1() {
            return this.data;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getResName() {
            return this.resName;
        }

        @NotNull
        public final RecommendCommodityCode copy(@Nullable List<CommodityList> data, @Nullable String resName) {
            return new RecommendCommodityCode(data, resName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RecommendCommodityCode)) {
                return false;
            }
            RecommendCommodityCode recommendCommodityCode = (RecommendCommodityCode) other;
            return Intrinsics.areEqual(this.data, recommendCommodityCode.data) && Intrinsics.areEqual(this.resName, recommendCommodityCode.resName);
        }

        public int hashCode() {
            List<CommodityList> list = this.data;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            String str = this.resName;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RecommendCommodityCode(data=" + this.data + ", resName=" + this.resName + DinamicTokenizer.TokenRPR;
        }

        public RecommendCommodityCode(@Nullable List<CommodityList> list, @Nullable String str) {
            this.data = list;
            this.resName = str;
        }

        @Nullable
        public final List<CommodityList> getData() {
            return this.data;
        }

        @Nullable
        public final String getResName() {
            return this.resName;
        }
    }

    /* JADX INFO: compiled from: RecommendCommodityResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/bean/RecommendCommodityResourceCode$CommodityList;", "", "appItemRecommendRecallResDTO", "Lcom/tmall/campus/home/commodity/bean/RecommendCommodityResourceCode$AppItemRecommendRecallResDTO;", "searchBoxJumpUrl", "", "(Lcom/tmall/campus/home/commodity/bean/RecommendCommodityResourceCode$AppItemRecommendRecallResDTO;Ljava/lang/String;)V", "getAppItemRecommendRecallResDTO", "()Lcom/tmall/campus/home/commodity/bean/RecommendCommodityResourceCode$AppItemRecommendRecallResDTO;", "getSearchBoxJumpUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CommodityList {

        @Nullable
        private final AppItemRecommendRecallResDTO appItemRecommendRecallResDTO;

        @Nullable
        private final String searchBoxJumpUrl;

        public static /* synthetic */ CommodityList copy$default(CommodityList commodityList, AppItemRecommendRecallResDTO appItemRecommendRecallResDTO, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                appItemRecommendRecallResDTO = commodityList.appItemRecommendRecallResDTO;
            }
            if ((i & 2) != 0) {
                str = commodityList.searchBoxJumpUrl;
            }
            return commodityList.copy(appItemRecommendRecallResDTO, str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AppItemRecommendRecallResDTO getAppItemRecommendRecallResDTO() {
            return this.appItemRecommendRecallResDTO;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSearchBoxJumpUrl() {
            return this.searchBoxJumpUrl;
        }

        @NotNull
        public final CommodityList copy(@Nullable AppItemRecommendRecallResDTO appItemRecommendRecallResDTO, @Nullable String searchBoxJumpUrl) {
            return new CommodityList(appItemRecommendRecallResDTO, searchBoxJumpUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CommodityList)) {
                return false;
            }
            CommodityList commodityList = (CommodityList) other;
            return Intrinsics.areEqual(this.appItemRecommendRecallResDTO, commodityList.appItemRecommendRecallResDTO) && Intrinsics.areEqual(this.searchBoxJumpUrl, commodityList.searchBoxJumpUrl);
        }

        public int hashCode() {
            AppItemRecommendRecallResDTO appItemRecommendRecallResDTO = this.appItemRecommendRecallResDTO;
            int iHashCode = (appItemRecommendRecallResDTO == null ? 0 : appItemRecommendRecallResDTO.hashCode()) * 31;
            String str = this.searchBoxJumpUrl;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CommodityList(appItemRecommendRecallResDTO=" + this.appItemRecommendRecallResDTO + ", searchBoxJumpUrl=" + this.searchBoxJumpUrl + DinamicTokenizer.TokenRPR;
        }

        public CommodityList(@Nullable AppItemRecommendRecallResDTO appItemRecommendRecallResDTO, @Nullable String str) {
            this.appItemRecommendRecallResDTO = appItemRecommendRecallResDTO;
            this.searchBoxJumpUrl = str;
        }

        @Nullable
        public final AppItemRecommendRecallResDTO getAppItemRecommendRecallResDTO() {
            return this.appItemRecommendRecallResDTO;
        }

        @Nullable
        public final String getSearchBoxJumpUrl() {
            return this.searchBoxJumpUrl;
        }
    }

    /* JADX INFO: compiled from: RecommendCommodityResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003JD\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\bHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/bean/RecommendCommodityResourceCode$AppItemRecommendRecallResDTO;", "", "hasNextPage", "", "itemRecommendRecallDTOList", "", "Lcom/tmall/campus/home/commodity/bean/CommodityInfo;", "pageNum", "", "pageSize", "(Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getHasNextPage", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getItemRecommendRecallDTOList", "()Ljava/util/List;", "getPageNum", "()Ljava/lang/String;", "getPageSize", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/home/commodity/bean/RecommendCommodityResourceCode$AppItemRecommendRecallResDTO;", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class AppItemRecommendRecallResDTO {

        @Nullable
        private final Boolean hasNextPage;

        @Nullable
        private final List<CommodityInfo> itemRecommendRecallDTOList;

        @Nullable
        private final String pageNum;

        @Nullable
        private final String pageSize;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AppItemRecommendRecallResDTO copy$default(AppItemRecommendRecallResDTO appItemRecommendRecallResDTO, Boolean bool, List list, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = appItemRecommendRecallResDTO.hasNextPage;
            }
            if ((i & 2) != 0) {
                list = appItemRecommendRecallResDTO.itemRecommendRecallDTOList;
            }
            if ((i & 4) != 0) {
                str = appItemRecommendRecallResDTO.pageNum;
            }
            if ((i & 8) != 0) {
                str2 = appItemRecommendRecallResDTO.pageSize;
            }
            return appItemRecommendRecallResDTO.copy(bool, list, str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getHasNextPage() {
            return this.hasNextPage;
        }

        @Nullable
        public final List<CommodityInfo> component2() {
            return this.itemRecommendRecallDTOList;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPageNum() {
            return this.pageNum;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPageSize() {
            return this.pageSize;
        }

        @NotNull
        public final AppItemRecommendRecallResDTO copy(@Nullable Boolean hasNextPage, @Nullable List<CommodityInfo> itemRecommendRecallDTOList, @Nullable String pageNum, @Nullable String pageSize) {
            return new AppItemRecommendRecallResDTO(hasNextPage, itemRecommendRecallDTOList, pageNum, pageSize);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppItemRecommendRecallResDTO)) {
                return false;
            }
            AppItemRecommendRecallResDTO appItemRecommendRecallResDTO = (AppItemRecommendRecallResDTO) other;
            return Intrinsics.areEqual(this.hasNextPage, appItemRecommendRecallResDTO.hasNextPage) && Intrinsics.areEqual(this.itemRecommendRecallDTOList, appItemRecommendRecallResDTO.itemRecommendRecallDTOList) && Intrinsics.areEqual(this.pageNum, appItemRecommendRecallResDTO.pageNum) && Intrinsics.areEqual(this.pageSize, appItemRecommendRecallResDTO.pageSize);
        }

        public int hashCode() {
            Boolean bool = this.hasNextPage;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            List<CommodityInfo> list = this.itemRecommendRecallDTOList;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            String str = this.pageNum;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.pageSize;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AppItemRecommendRecallResDTO(hasNextPage=" + this.hasNextPage + ", itemRecommendRecallDTOList=" + this.itemRecommendRecallDTOList + ", pageNum=" + this.pageNum + ", pageSize=" + this.pageSize + DinamicTokenizer.TokenRPR;
        }

        public AppItemRecommendRecallResDTO(@Nullable Boolean bool, @Nullable List<CommodityInfo> list, @Nullable String str, @Nullable String str2) {
            this.hasNextPage = bool;
            this.itemRecommendRecallDTOList = list;
            this.pageNum = str;
            this.pageSize = str2;
        }

        @Nullable
        public final Boolean getHasNextPage() {
            return this.hasNextPage;
        }

        @Nullable
        public final List<CommodityInfo> getItemRecommendRecallDTOList() {
            return this.itemRecommendRecallDTOList;
        }

        @Nullable
        public final String getPageNum() {
            return this.pageNum;
        }

        @Nullable
        public final String getPageSize() {
            return this.pageSize;
        }
    }
}
