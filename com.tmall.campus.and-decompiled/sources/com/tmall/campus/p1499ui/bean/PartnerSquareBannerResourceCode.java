package com.tmall.campus.p1499ui.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PartnerSquareBannerResourceCode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0011\u0012\u0013B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PartnerSquareBannerResourceCode;", "", "resourceFrameList", "", "Lcom/tmall/campus/ui/bean/PartnerSquareBannerResourceCode$PartnerSquareBannerFrame;", "(Ljava/util/List;)V", "getResourceFrameList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "BannerInfo", "PartnerSquareBanner", "PartnerSquareBannerFrame", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PartnerSquareBannerResourceCode {

    @Nullable
    private final List<PartnerSquareBannerFrame> resourceFrameList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PartnerSquareBannerResourceCode copy$default(PartnerSquareBannerResourceCode partnerSquareBannerResourceCode, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = partnerSquareBannerResourceCode.resourceFrameList;
        }
        return partnerSquareBannerResourceCode.copy(list);
    }

    @Nullable
    public final List<PartnerSquareBannerFrame> component1() {
        return this.resourceFrameList;
    }

    @NotNull
    public final PartnerSquareBannerResourceCode copy(@Nullable List<PartnerSquareBannerFrame> resourceFrameList) {
        return new PartnerSquareBannerResourceCode(resourceFrameList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PartnerSquareBannerResourceCode) && Intrinsics.areEqual(this.resourceFrameList, ((PartnerSquareBannerResourceCode) other).resourceFrameList);
    }

    public int hashCode() {
        List<PartnerSquareBannerFrame> list = this.resourceFrameList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "PartnerSquareBannerResourceCode(resourceFrameList=" + this.resourceFrameList + DinamicTokenizer.TokenRPR;
    }

    public PartnerSquareBannerResourceCode(@Nullable List<PartnerSquareBannerFrame> list) {
        this.resourceFrameList = list;
    }

    @Nullable
    public final List<PartnerSquareBannerFrame> getResourceFrameList() {
        return this.resourceFrameList;
    }

    /* JADX INFO: compiled from: PartnerSquareBannerResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PartnerSquareBannerResourceCode$PartnerSquareBannerFrame;", "", "planData", "Lcom/tmall/campus/ui/bean/PartnerSquareBannerResourceCode$PartnerSquareBanner;", "resourceFrameId", "", "(Lcom/tmall/campus/ui/bean/PartnerSquareBannerResourceCode$PartnerSquareBanner;Ljava/lang/String;)V", "getPlanData", "()Lcom/tmall/campus/ui/bean/PartnerSquareBannerResourceCode$PartnerSquareBanner;", "getResourceFrameId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class PartnerSquareBannerFrame {

        @NotNull
        private final PartnerSquareBanner planData;

        @Nullable
        private final String resourceFrameId;

        public static /* synthetic */ PartnerSquareBannerFrame copy$default(PartnerSquareBannerFrame partnerSquareBannerFrame, PartnerSquareBanner partnerSquareBanner, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                partnerSquareBanner = partnerSquareBannerFrame.planData;
            }
            if ((i & 2) != 0) {
                str = partnerSquareBannerFrame.resourceFrameId;
            }
            return partnerSquareBannerFrame.copy(partnerSquareBanner, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PartnerSquareBanner getPlanData() {
            return this.planData;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getResourceFrameId() {
            return this.resourceFrameId;
        }

        @NotNull
        public final PartnerSquareBannerFrame copy(@NotNull PartnerSquareBanner planData, @Nullable String resourceFrameId) {
            Intrinsics.checkNotNullParameter(planData, "planData");
            return new PartnerSquareBannerFrame(planData, resourceFrameId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PartnerSquareBannerFrame)) {
                return false;
            }
            PartnerSquareBannerFrame partnerSquareBannerFrame = (PartnerSquareBannerFrame) other;
            return Intrinsics.areEqual(this.planData, partnerSquareBannerFrame.planData) && Intrinsics.areEqual(this.resourceFrameId, partnerSquareBannerFrame.resourceFrameId);
        }

        public int hashCode() {
            int iHashCode = this.planData.hashCode() * 31;
            String str = this.resourceFrameId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "PartnerSquareBannerFrame(planData=" + this.planData + ", resourceFrameId=" + this.resourceFrameId + DinamicTokenizer.TokenRPR;
        }

        public PartnerSquareBannerFrame(@NotNull PartnerSquareBanner planData, @Nullable String str) {
            Intrinsics.checkNotNullParameter(planData, "planData");
            this.planData = planData;
            this.resourceFrameId = str;
        }

        @NotNull
        public final PartnerSquareBanner getPlanData() {
            return this.planData;
        }

        @Nullable
        public final String getResourceFrameId() {
            return this.resourceFrameId;
        }
    }

    /* JADX INFO: compiled from: PartnerSquareBannerResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\t\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PartnerSquareBannerResourceCode$PartnerSquareBanner;", "", "banner", "", "Lcom/tmall/campus/ui/bean/PartnerSquareBannerResourceCode$BannerInfo;", "(Ljava/util/List;)V", "getBanner", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class PartnerSquareBanner {

        @Nullable
        private final List<BannerInfo> banner;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PartnerSquareBanner copy$default(PartnerSquareBanner partnerSquareBanner, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = partnerSquareBanner.banner;
            }
            return partnerSquareBanner.copy(list);
        }

        @Nullable
        public final List<BannerInfo> component1() {
            return this.banner;
        }

        @NotNull
        public final PartnerSquareBanner copy(@Nullable List<BannerInfo> banner) {
            return new PartnerSquareBanner(banner);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PartnerSquareBanner) && Intrinsics.areEqual(this.banner, ((PartnerSquareBanner) other).banner);
        }

        public int hashCode() {
            List<BannerInfo> list = this.banner;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "PartnerSquareBanner(banner=" + this.banner + DinamicTokenizer.TokenRPR;
        }

        public PartnerSquareBanner(@Nullable List<BannerInfo> list) {
            this.banner = list;
        }

        @Nullable
        public final List<BannerInfo> getBanner() {
            return this.banner;
        }
    }

    /* JADX INFO: compiled from: PartnerSquareBannerResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/PartnerSquareBannerResourceCode$BannerInfo;", "", "picUrl", "", "jumpUrl", "(Ljava/lang/String;Ljava/lang/String;)V", "getJumpUrl", "()Ljava/lang/String;", "getPicUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class BannerInfo {

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final String picUrl;

        public static /* synthetic */ BannerInfo copy$default(BannerInfo bannerInfo, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bannerInfo.picUrl;
            }
            if ((i & 2) != 0) {
                str2 = bannerInfo.jumpUrl;
            }
            return bannerInfo.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPicUrl() {
            return this.picUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @NotNull
        public final BannerInfo copy(@Nullable String picUrl, @Nullable String jumpUrl) {
            return new BannerInfo(picUrl, jumpUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BannerInfo)) {
                return false;
            }
            BannerInfo bannerInfo = (BannerInfo) other;
            return Intrinsics.areEqual(this.picUrl, bannerInfo.picUrl) && Intrinsics.areEqual(this.jumpUrl, bannerInfo.jumpUrl);
        }

        public int hashCode() {
            String str = this.picUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.jumpUrl;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BannerInfo(picUrl=" + this.picUrl + ", jumpUrl=" + this.jumpUrl + DinamicTokenizer.TokenRPR;
        }

        public BannerInfo(@Nullable String str, @Nullable String str2) {
            this.picUrl = str;
            this.jumpUrl = str2;
        }

        @Nullable
        public final String getPicUrl() {
            return this.picUrl;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }
    }
}
