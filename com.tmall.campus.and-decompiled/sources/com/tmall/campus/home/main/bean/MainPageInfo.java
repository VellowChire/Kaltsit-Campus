package com.tmall.campus.home.main.bean;

import androidx.annotation.Keep;
import com.ali.user.open.core.util.ParamsConstants;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.commodity.bean.CommodityOperationResourceCode;
import com.tmall.campus.home.commodity.bean.RecommendCommodityResourceCode;
import com.tmall.campus.home.seckill.bean.SeckillResourceCode;
import com.tmall.campus.home.store.StoreOperateResourceCode;
import com.tmall.campus.p1499ui.bean.BannerResourceCode;
import com.tmall.campus.p1499ui.bean.MemberGuideResourceCode;
import com.tmall.campus.p1499ui.bean.NormalBannerResourceCode;
import com.tmall.campus.p1499ui.bean.QuickLinkResourceCode;
import com.tmall.campus.p1499ui.bean.WaistCincherResourceCode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MainPageInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/MainPageInfo;", "", "resultValue", "Lcom/tmall/campus/home/main/bean/MainPageInfo$MainPageData;", ParamsConstants.Key.PARAM_TRACE_ID, "", "(Lcom/tmall/campus/home/main/bean/MainPageInfo$MainPageData;Ljava/lang/String;)V", "getResultValue", "()Lcom/tmall/campus/home/main/bean/MainPageInfo$MainPageData;", "getTraceId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "MainPageContent", "MainPageData", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class MainPageInfo {

    @Nullable
    private final MainPageData resultValue;

    @Nullable
    private final String traceId;

    public static /* synthetic */ MainPageInfo copy$default(MainPageInfo mainPageInfo, MainPageData mainPageData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            mainPageData = mainPageInfo.resultValue;
        }
        if ((i & 2) != 0) {
            str = mainPageInfo.traceId;
        }
        return mainPageInfo.copy(mainPageData, str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MainPageData getResultValue() {
        return this.resultValue;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTraceId() {
        return this.traceId;
    }

    @NotNull
    public final MainPageInfo copy(@Nullable MainPageData resultValue, @Nullable String traceId) {
        return new MainPageInfo(resultValue, traceId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MainPageInfo)) {
            return false;
        }
        MainPageInfo mainPageInfo = (MainPageInfo) other;
        return Intrinsics.areEqual(this.resultValue, mainPageInfo.resultValue) && Intrinsics.areEqual(this.traceId, mainPageInfo.traceId);
    }

    public int hashCode() {
        MainPageData mainPageData = this.resultValue;
        int iHashCode = (mainPageData == null ? 0 : mainPageData.hashCode()) * 31;
        String str = this.traceId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MainPageInfo(resultValue=" + this.resultValue + ", traceId=" + this.traceId + DinamicTokenizer.TokenRPR;
    }

    public MainPageInfo(@Nullable MainPageData mainPageData, @Nullable String str) {
        this.resultValue = mainPageData;
        this.traceId = str;
    }

    @Nullable
    public final MainPageData getResultValue() {
        return this.resultValue;
    }

    @Nullable
    public final String getTraceId() {
        return this.traceId;
    }

    /* JADX INFO: compiled from: MainPageInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/MainPageInfo$MainPageData;", "", "data", "Lcom/tmall/campus/home/main/bean/MainPageInfo$MainPageContent;", "allModules", "", "", "loadModules", "(Lcom/tmall/campus/home/main/bean/MainPageInfo$MainPageContent;Ljava/util/List;Ljava/util/List;)V", "getAllModules", "()Ljava/util/List;", "getData", "()Lcom/tmall/campus/home/main/bean/MainPageInfo$MainPageContent;", "getLoadModules", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class MainPageData {

        @Nullable
        private final List<String> allModules;

        @Nullable
        private final MainPageContent data;

        @Nullable
        private final List<String> loadModules;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MainPageData copy$default(MainPageData mainPageData, MainPageContent mainPageContent, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                mainPageContent = mainPageData.data;
            }
            if ((i & 2) != 0) {
                list = mainPageData.allModules;
            }
            if ((i & 4) != 0) {
                list2 = mainPageData.loadModules;
            }
            return mainPageData.copy(mainPageContent, list, list2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MainPageContent getData() {
            return this.data;
        }

        @Nullable
        public final List<String> component2() {
            return this.allModules;
        }

        @Nullable
        public final List<String> component3() {
            return this.loadModules;
        }

        @NotNull
        public final MainPageData copy(@Nullable MainPageContent data, @Nullable List<String> allModules, @Nullable List<String> loadModules) {
            return new MainPageData(data, allModules, loadModules);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MainPageData)) {
                return false;
            }
            MainPageData mainPageData = (MainPageData) other;
            return Intrinsics.areEqual(this.data, mainPageData.data) && Intrinsics.areEqual(this.allModules, mainPageData.allModules) && Intrinsics.areEqual(this.loadModules, mainPageData.loadModules);
        }

        public int hashCode() {
            MainPageContent mainPageContent = this.data;
            int iHashCode = (mainPageContent == null ? 0 : mainPageContent.hashCode()) * 31;
            List<String> list = this.allModules;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<String> list2 = this.loadModules;
            return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MainPageData(data=" + this.data + ", allModules=" + this.allModules + ", loadModules=" + this.loadModules + DinamicTokenizer.TokenRPR;
        }

        public MainPageData(@Nullable MainPageContent mainPageContent, @Nullable List<String> list, @Nullable List<String> list2) {
            this.data = mainPageContent;
            this.allModules = list;
            this.loadModules = list2;
        }

        @Nullable
        public final MainPageContent getData() {
            return this.data;
        }

        @Nullable
        public final List<String> getAllModules() {
            return this.allModules;
        }

        @Nullable
        public final List<String> getLoadModules() {
            return this.loadModules;
        }
    }

    /* JADX INFO: compiled from: MainPageInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B¹\u0001\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0001\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0001\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\u0002\u0010 J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u001fHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0013HÆ\u0003J½\u0001\u0010N\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÆ\u0001J\u0013\u0010O\u001a\u00020P2\b\u0010Q\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010R\u001a\u00020SHÖ\u0001J\t\u0010T\u001a\u00020UHÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>¨\u0006V"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/MainPageInfo$MainPageContent;", "", "memberGuideResourceCode", "Lcom/tmall/campus/ui/bean/MemberGuideResourceCode;", "bannerResourceCode", "Lcom/tmall/campus/ui/bean/BannerResourceCode;", "waistCincherResourceCode", "Lcom/tmall/campus/ui/bean/WaistCincherResourceCode;", "quickLinkResourceCode", "Lcom/tmall/campus/ui/bean/QuickLinkResourceCode;", "normalBannerResourceCode", "Lcom/tmall/campus/ui/bean/NormalBannerResourceCode;", "membershipBenefitsResourceCode", "Lcom/tmall/campus/home/main/bean/MemberBenefitsResourceCode;", "storeOperateResourceCode", "Lcom/tmall/campus/home/store/StoreOperateResourceCode;", "commodityOperationResourceCode", "Lcom/tmall/campus/home/commodity/bean/CommodityOperationResourceCode;", "recommendCommodityResourceCode", "Lcom/tmall/campus/home/commodity/bean/RecommendCommodityResourceCode;", "feedChannelResourceCode", "Lcom/tmall/campus/home/main/bean/FeedsChannelResourceCode;", "newUserEqualityEntranceCode", "Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCode;", "memberCodeInfo", "Lcom/tmall/campus/home/main/bean/MemberCodeInfo;", "secKillResourceCode", "Lcom/tmall/campus/home/seckill/bean/SeckillResourceCode;", "grandPromotionInfo", "Lcom/tmall/campus/home/main/bean/GrandPromotionInfo;", "newUserEqualityEntranceCodeSecond", "Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCodeSecond;", "(Lcom/tmall/campus/ui/bean/MemberGuideResourceCode;Lcom/tmall/campus/ui/bean/BannerResourceCode;Lcom/tmall/campus/ui/bean/WaistCincherResourceCode;Lcom/tmall/campus/ui/bean/QuickLinkResourceCode;Lcom/tmall/campus/ui/bean/NormalBannerResourceCode;Lcom/tmall/campus/home/main/bean/MemberBenefitsResourceCode;Lcom/tmall/campus/home/store/StoreOperateResourceCode;Lcom/tmall/campus/home/commodity/bean/CommodityOperationResourceCode;Lcom/tmall/campus/home/commodity/bean/RecommendCommodityResourceCode;Lcom/tmall/campus/home/main/bean/FeedsChannelResourceCode;Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCode;Lcom/tmall/campus/home/main/bean/MemberCodeInfo;Lcom/tmall/campus/home/seckill/bean/SeckillResourceCode;Lcom/tmall/campus/home/main/bean/GrandPromotionInfo;Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCodeSecond;)V", "getBannerResourceCode", "()Lcom/tmall/campus/ui/bean/BannerResourceCode;", "getCommodityOperationResourceCode", "()Lcom/tmall/campus/home/commodity/bean/CommodityOperationResourceCode;", "getFeedChannelResourceCode", "()Lcom/tmall/campus/home/main/bean/FeedsChannelResourceCode;", "getGrandPromotionInfo", "()Lcom/tmall/campus/home/main/bean/GrandPromotionInfo;", "getMemberCodeInfo", "()Lcom/tmall/campus/home/main/bean/MemberCodeInfo;", "getMemberGuideResourceCode", "()Lcom/tmall/campus/ui/bean/MemberGuideResourceCode;", "getMembershipBenefitsResourceCode", "()Lcom/tmall/campus/home/main/bean/MemberBenefitsResourceCode;", "getNewUserEqualityEntranceCode", "()Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCode;", "getNewUserEqualityEntranceCodeSecond", "()Lcom/tmall/campus/home/main/bean/NewUserEqualityEntranceCodeSecond;", "getNormalBannerResourceCode", "()Lcom/tmall/campus/ui/bean/NormalBannerResourceCode;", "getQuickLinkResourceCode", "()Lcom/tmall/campus/ui/bean/QuickLinkResourceCode;", "getRecommendCommodityResourceCode", "()Lcom/tmall/campus/home/commodity/bean/RecommendCommodityResourceCode;", "getSecKillResourceCode", "()Lcom/tmall/campus/home/seckill/bean/SeckillResourceCode;", "getStoreOperateResourceCode", "()Lcom/tmall/campus/home/store/StoreOperateResourceCode;", "getWaistCincherResourceCode", "()Lcom/tmall/campus/ui/bean/WaistCincherResourceCode;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class MainPageContent {

        @Nullable
        private final BannerResourceCode bannerResourceCode;

        @Nullable
        private final CommodityOperationResourceCode commodityOperationResourceCode;

        @Nullable
        private final FeedsChannelResourceCode feedChannelResourceCode;

        @Nullable
        private final GrandPromotionInfo grandPromotionInfo;

        @Nullable
        private final MemberCodeInfo memberCodeInfo;

        @Nullable
        private final MemberGuideResourceCode memberGuideResourceCode;

        @Nullable
        private final MemberBenefitsResourceCode membershipBenefitsResourceCode;

        @Nullable
        private final NewUserEqualityEntranceCode newUserEqualityEntranceCode;

        @Nullable
        private final NewUserEqualityEntranceCodeSecond newUserEqualityEntranceCodeSecond;

        @Nullable
        private final NormalBannerResourceCode normalBannerResourceCode;

        @Nullable
        private final QuickLinkResourceCode quickLinkResourceCode;

        @Nullable
        private final RecommendCommodityResourceCode recommendCommodityResourceCode;

        @Nullable
        private final SeckillResourceCode secKillResourceCode;

        @Nullable
        private final StoreOperateResourceCode storeOperateResourceCode;

        @Nullable
        private final WaistCincherResourceCode waistCincherResourceCode;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MemberGuideResourceCode getMemberGuideResourceCode() {
            return this.memberGuideResourceCode;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final FeedsChannelResourceCode getFeedChannelResourceCode() {
            return this.feedChannelResourceCode;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final NewUserEqualityEntranceCode getNewUserEqualityEntranceCode() {
            return this.newUserEqualityEntranceCode;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final MemberCodeInfo getMemberCodeInfo() {
            return this.memberCodeInfo;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final SeckillResourceCode getSecKillResourceCode() {
            return this.secKillResourceCode;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final GrandPromotionInfo getGrandPromotionInfo() {
            return this.grandPromotionInfo;
        }

        @Nullable
        /* JADX INFO: renamed from: component15, reason: from getter */
        public final NewUserEqualityEntranceCodeSecond getNewUserEqualityEntranceCodeSecond() {
            return this.newUserEqualityEntranceCodeSecond;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final BannerResourceCode getBannerResourceCode() {
            return this.bannerResourceCode;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final WaistCincherResourceCode getWaistCincherResourceCode() {
            return this.waistCincherResourceCode;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final QuickLinkResourceCode getQuickLinkResourceCode() {
            return this.quickLinkResourceCode;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final NormalBannerResourceCode getNormalBannerResourceCode() {
            return this.normalBannerResourceCode;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final MemberBenefitsResourceCode getMembershipBenefitsResourceCode() {
            return this.membershipBenefitsResourceCode;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final StoreOperateResourceCode getStoreOperateResourceCode() {
            return this.storeOperateResourceCode;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final CommodityOperationResourceCode getCommodityOperationResourceCode() {
            return this.commodityOperationResourceCode;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final RecommendCommodityResourceCode getRecommendCommodityResourceCode() {
            return this.recommendCommodityResourceCode;
        }

        @NotNull
        public final MainPageContent copy(@JSONField(name = "member-guide-resource-code") @Nullable MemberGuideResourceCode memberGuideResourceCode, @JSONField(name = "banner-resource-code") @Nullable BannerResourceCode bannerResourceCode, @JSONField(name = "waist-cincher-resource-code") @Nullable WaistCincherResourceCode waistCincherResourceCode, @JSONField(name = "quick-link-resource-code") @Nullable QuickLinkResourceCode quickLinkResourceCode, @JSONField(name = "normal-banner-resource-code") @Nullable NormalBannerResourceCode normalBannerResourceCode, @JSONField(name = "membership-benefits-resource-code") @Nullable MemberBenefitsResourceCode membershipBenefitsResourceCode, @JSONField(name = "store-benefit") @Nullable StoreOperateResourceCode storeOperateResourceCode, @JSONField(name = "commodity-operation-resource-code") @Nullable CommodityOperationResourceCode commodityOperationResourceCode, @JSONField(name = "item-recommend") @Nullable RecommendCommodityResourceCode recommendCommodityResourceCode, @JSONField(name = "feeds-channel-code") @Nullable FeedsChannelResourceCode feedChannelResourceCode, @JSONField(name = "new-user-equity-entrance-code") @Nullable NewUserEqualityEntranceCode newUserEqualityEntranceCode, @JSONField(name = "member-code") @Nullable MemberCodeInfo memberCodeInfo, @JSONField(name = "seckill-banner-block") @Nullable SeckillResourceCode secKillResourceCode, @JSONField(name = "grand-promotion") @Nullable GrandPromotionInfo grandPromotionInfo, @JSONField(name = "new-user-equity-entrance-code-second") @Nullable NewUserEqualityEntranceCodeSecond newUserEqualityEntranceCodeSecond) {
            return new MainPageContent(memberGuideResourceCode, bannerResourceCode, waistCincherResourceCode, quickLinkResourceCode, normalBannerResourceCode, membershipBenefitsResourceCode, storeOperateResourceCode, commodityOperationResourceCode, recommendCommodityResourceCode, feedChannelResourceCode, newUserEqualityEntranceCode, memberCodeInfo, secKillResourceCode, grandPromotionInfo, newUserEqualityEntranceCodeSecond);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MainPageContent)) {
                return false;
            }
            MainPageContent mainPageContent = (MainPageContent) other;
            return Intrinsics.areEqual(this.memberGuideResourceCode, mainPageContent.memberGuideResourceCode) && Intrinsics.areEqual(this.bannerResourceCode, mainPageContent.bannerResourceCode) && Intrinsics.areEqual(this.waistCincherResourceCode, mainPageContent.waistCincherResourceCode) && Intrinsics.areEqual(this.quickLinkResourceCode, mainPageContent.quickLinkResourceCode) && Intrinsics.areEqual(this.normalBannerResourceCode, mainPageContent.normalBannerResourceCode) && Intrinsics.areEqual(this.membershipBenefitsResourceCode, mainPageContent.membershipBenefitsResourceCode) && Intrinsics.areEqual(this.storeOperateResourceCode, mainPageContent.storeOperateResourceCode) && Intrinsics.areEqual(this.commodityOperationResourceCode, mainPageContent.commodityOperationResourceCode) && Intrinsics.areEqual(this.recommendCommodityResourceCode, mainPageContent.recommendCommodityResourceCode) && Intrinsics.areEqual(this.feedChannelResourceCode, mainPageContent.feedChannelResourceCode) && Intrinsics.areEqual(this.newUserEqualityEntranceCode, mainPageContent.newUserEqualityEntranceCode) && Intrinsics.areEqual(this.memberCodeInfo, mainPageContent.memberCodeInfo) && Intrinsics.areEqual(this.secKillResourceCode, mainPageContent.secKillResourceCode) && Intrinsics.areEqual(this.grandPromotionInfo, mainPageContent.grandPromotionInfo) && Intrinsics.areEqual(this.newUserEqualityEntranceCodeSecond, mainPageContent.newUserEqualityEntranceCodeSecond);
        }

        public int hashCode() {
            MemberGuideResourceCode memberGuideResourceCode = this.memberGuideResourceCode;
            int iHashCode = (memberGuideResourceCode == null ? 0 : memberGuideResourceCode.hashCode()) * 31;
            BannerResourceCode bannerResourceCode = this.bannerResourceCode;
            int iHashCode2 = (iHashCode + (bannerResourceCode == null ? 0 : bannerResourceCode.hashCode())) * 31;
            WaistCincherResourceCode waistCincherResourceCode = this.waistCincherResourceCode;
            int iHashCode3 = (iHashCode2 + (waistCincherResourceCode == null ? 0 : waistCincherResourceCode.hashCode())) * 31;
            QuickLinkResourceCode quickLinkResourceCode = this.quickLinkResourceCode;
            int iHashCode4 = (iHashCode3 + (quickLinkResourceCode == null ? 0 : quickLinkResourceCode.hashCode())) * 31;
            NormalBannerResourceCode normalBannerResourceCode = this.normalBannerResourceCode;
            int iHashCode5 = (iHashCode4 + (normalBannerResourceCode == null ? 0 : normalBannerResourceCode.hashCode())) * 31;
            MemberBenefitsResourceCode memberBenefitsResourceCode = this.membershipBenefitsResourceCode;
            int iHashCode6 = (iHashCode5 + (memberBenefitsResourceCode == null ? 0 : memberBenefitsResourceCode.hashCode())) * 31;
            StoreOperateResourceCode storeOperateResourceCode = this.storeOperateResourceCode;
            int iHashCode7 = (iHashCode6 + (storeOperateResourceCode == null ? 0 : storeOperateResourceCode.hashCode())) * 31;
            CommodityOperationResourceCode commodityOperationResourceCode = this.commodityOperationResourceCode;
            int iHashCode8 = (iHashCode7 + (commodityOperationResourceCode == null ? 0 : commodityOperationResourceCode.hashCode())) * 31;
            RecommendCommodityResourceCode recommendCommodityResourceCode = this.recommendCommodityResourceCode;
            int iHashCode9 = (iHashCode8 + (recommendCommodityResourceCode == null ? 0 : recommendCommodityResourceCode.hashCode())) * 31;
            FeedsChannelResourceCode feedsChannelResourceCode = this.feedChannelResourceCode;
            int iHashCode10 = (iHashCode9 + (feedsChannelResourceCode == null ? 0 : feedsChannelResourceCode.hashCode())) * 31;
            NewUserEqualityEntranceCode newUserEqualityEntranceCode = this.newUserEqualityEntranceCode;
            int iHashCode11 = (iHashCode10 + (newUserEqualityEntranceCode == null ? 0 : newUserEqualityEntranceCode.hashCode())) * 31;
            MemberCodeInfo memberCodeInfo = this.memberCodeInfo;
            int iHashCode12 = (iHashCode11 + (memberCodeInfo == null ? 0 : memberCodeInfo.hashCode())) * 31;
            SeckillResourceCode seckillResourceCode = this.secKillResourceCode;
            int iHashCode13 = (iHashCode12 + (seckillResourceCode == null ? 0 : seckillResourceCode.hashCode())) * 31;
            GrandPromotionInfo grandPromotionInfo = this.grandPromotionInfo;
            int iHashCode14 = (iHashCode13 + (grandPromotionInfo == null ? 0 : grandPromotionInfo.hashCode())) * 31;
            NewUserEqualityEntranceCodeSecond newUserEqualityEntranceCodeSecond = this.newUserEqualityEntranceCodeSecond;
            return iHashCode14 + (newUserEqualityEntranceCodeSecond != null ? newUserEqualityEntranceCodeSecond.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MainPageContent(memberGuideResourceCode=" + this.memberGuideResourceCode + ", bannerResourceCode=" + this.bannerResourceCode + ", waistCincherResourceCode=" + this.waistCincherResourceCode + ", quickLinkResourceCode=" + this.quickLinkResourceCode + ", normalBannerResourceCode=" + this.normalBannerResourceCode + ", membershipBenefitsResourceCode=" + this.membershipBenefitsResourceCode + ", storeOperateResourceCode=" + this.storeOperateResourceCode + ", commodityOperationResourceCode=" + this.commodityOperationResourceCode + ", recommendCommodityResourceCode=" + this.recommendCommodityResourceCode + ", feedChannelResourceCode=" + this.feedChannelResourceCode + ", newUserEqualityEntranceCode=" + this.newUserEqualityEntranceCode + ", memberCodeInfo=" + this.memberCodeInfo + ", secKillResourceCode=" + this.secKillResourceCode + ", grandPromotionInfo=" + this.grandPromotionInfo + ", newUserEqualityEntranceCodeSecond=" + this.newUserEqualityEntranceCodeSecond + DinamicTokenizer.TokenRPR;
        }

        public MainPageContent(@JSONField(name = "member-guide-resource-code") @Nullable MemberGuideResourceCode memberGuideResourceCode, @JSONField(name = "banner-resource-code") @Nullable BannerResourceCode bannerResourceCode, @JSONField(name = "waist-cincher-resource-code") @Nullable WaistCincherResourceCode waistCincherResourceCode, @JSONField(name = "quick-link-resource-code") @Nullable QuickLinkResourceCode quickLinkResourceCode, @JSONField(name = "normal-banner-resource-code") @Nullable NormalBannerResourceCode normalBannerResourceCode, @JSONField(name = "membership-benefits-resource-code") @Nullable MemberBenefitsResourceCode memberBenefitsResourceCode, @JSONField(name = "store-benefit") @Nullable StoreOperateResourceCode storeOperateResourceCode, @JSONField(name = "commodity-operation-resource-code") @Nullable CommodityOperationResourceCode commodityOperationResourceCode, @JSONField(name = "item-recommend") @Nullable RecommendCommodityResourceCode recommendCommodityResourceCode, @JSONField(name = "feeds-channel-code") @Nullable FeedsChannelResourceCode feedsChannelResourceCode, @JSONField(name = "new-user-equity-entrance-code") @Nullable NewUserEqualityEntranceCode newUserEqualityEntranceCode, @JSONField(name = "member-code") @Nullable MemberCodeInfo memberCodeInfo, @JSONField(name = "seckill-banner-block") @Nullable SeckillResourceCode seckillResourceCode, @JSONField(name = "grand-promotion") @Nullable GrandPromotionInfo grandPromotionInfo, @JSONField(name = "new-user-equity-entrance-code-second") @Nullable NewUserEqualityEntranceCodeSecond newUserEqualityEntranceCodeSecond) {
            this.memberGuideResourceCode = memberGuideResourceCode;
            this.bannerResourceCode = bannerResourceCode;
            this.waistCincherResourceCode = waistCincherResourceCode;
            this.quickLinkResourceCode = quickLinkResourceCode;
            this.normalBannerResourceCode = normalBannerResourceCode;
            this.membershipBenefitsResourceCode = memberBenefitsResourceCode;
            this.storeOperateResourceCode = storeOperateResourceCode;
            this.commodityOperationResourceCode = commodityOperationResourceCode;
            this.recommendCommodityResourceCode = recommendCommodityResourceCode;
            this.feedChannelResourceCode = feedsChannelResourceCode;
            this.newUserEqualityEntranceCode = newUserEqualityEntranceCode;
            this.memberCodeInfo = memberCodeInfo;
            this.secKillResourceCode = seckillResourceCode;
            this.grandPromotionInfo = grandPromotionInfo;
            this.newUserEqualityEntranceCodeSecond = newUserEqualityEntranceCodeSecond;
        }

        @Nullable
        public final MemberGuideResourceCode getMemberGuideResourceCode() {
            return this.memberGuideResourceCode;
        }

        @Nullable
        public final BannerResourceCode getBannerResourceCode() {
            return this.bannerResourceCode;
        }

        @Nullable
        public final WaistCincherResourceCode getWaistCincherResourceCode() {
            return this.waistCincherResourceCode;
        }

        @Nullable
        public final QuickLinkResourceCode getQuickLinkResourceCode() {
            return this.quickLinkResourceCode;
        }

        @Nullable
        public final NormalBannerResourceCode getNormalBannerResourceCode() {
            return this.normalBannerResourceCode;
        }

        @Nullable
        public final MemberBenefitsResourceCode getMembershipBenefitsResourceCode() {
            return this.membershipBenefitsResourceCode;
        }

        @Nullable
        public final StoreOperateResourceCode getStoreOperateResourceCode() {
            return this.storeOperateResourceCode;
        }

        @Nullable
        public final CommodityOperationResourceCode getCommodityOperationResourceCode() {
            return this.commodityOperationResourceCode;
        }

        @Nullable
        public final RecommendCommodityResourceCode getRecommendCommodityResourceCode() {
            return this.recommendCommodityResourceCode;
        }

        @Nullable
        public final FeedsChannelResourceCode getFeedChannelResourceCode() {
            return this.feedChannelResourceCode;
        }

        @Nullable
        public final NewUserEqualityEntranceCode getNewUserEqualityEntranceCode() {
            return this.newUserEqualityEntranceCode;
        }

        @Nullable
        public final MemberCodeInfo getMemberCodeInfo() {
            return this.memberCodeInfo;
        }

        @Nullable
        public final SeckillResourceCode getSecKillResourceCode() {
            return this.secKillResourceCode;
        }

        @Nullable
        public final GrandPromotionInfo getGrandPromotionInfo() {
            return this.grandPromotionInfo;
        }

        @Nullable
        public final NewUserEqualityEntranceCodeSecond getNewUserEqualityEntranceCodeSecond() {
            return this.newUserEqualityEntranceCodeSecond;
        }
    }
}
