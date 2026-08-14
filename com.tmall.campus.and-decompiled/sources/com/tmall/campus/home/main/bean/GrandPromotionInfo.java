package com.tmall.campus.home.main.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GrandPromotionInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u0014\u0015\u0016\u0017\u0018B\u001b\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/GrandPromotionInfo;", "", "grandPromotionDetail", "Lcom/tmall/campus/home/main/bean/GrandPromotionInfo$GrandPromotionDetail;", "moduleName", "", "(Lcom/tmall/campus/home/main/bean/GrandPromotionInfo$GrandPromotionDetail;Ljava/lang/String;)V", "getGrandPromotionDetail", "()Lcom/tmall/campus/home/main/bean/GrandPromotionInfo$GrandPromotionDetail;", "getModuleName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "Data", "GrandPromotion", "GrandPromotionDetail", "MainArea", "SubArea", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class GrandPromotionInfo {

    @Nullable
    private final GrandPromotionDetail grandPromotionDetail;

    @Nullable
    private final String moduleName;

    public static /* synthetic */ GrandPromotionInfo copy$default(GrandPromotionInfo grandPromotionInfo, GrandPromotionDetail grandPromotionDetail, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            grandPromotionDetail = grandPromotionInfo.grandPromotionDetail;
        }
        if ((i & 2) != 0) {
            str = grandPromotionInfo.moduleName;
        }
        return grandPromotionInfo.copy(grandPromotionDetail, str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GrandPromotionDetail getGrandPromotionDetail() {
        return this.grandPromotionDetail;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModuleName() {
        return this.moduleName;
    }

    @NotNull
    public final GrandPromotionInfo copy(@JSONField(name = "grand-promotion-detail") @Nullable GrandPromotionDetail grandPromotionDetail, @Nullable String moduleName) {
        return new GrandPromotionInfo(grandPromotionDetail, moduleName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrandPromotionInfo)) {
            return false;
        }
        GrandPromotionInfo grandPromotionInfo = (GrandPromotionInfo) other;
        return Intrinsics.areEqual(this.grandPromotionDetail, grandPromotionInfo.grandPromotionDetail) && Intrinsics.areEqual(this.moduleName, grandPromotionInfo.moduleName);
    }

    public int hashCode() {
        GrandPromotionDetail grandPromotionDetail = this.grandPromotionDetail;
        int iHashCode = (grandPromotionDetail == null ? 0 : grandPromotionDetail.hashCode()) * 31;
        String str = this.moduleName;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GrandPromotionInfo(grandPromotionDetail=" + this.grandPromotionDetail + ", moduleName=" + this.moduleName + DinamicTokenizer.TokenRPR;
    }

    public GrandPromotionInfo(@JSONField(name = "grand-promotion-detail") @Nullable GrandPromotionDetail grandPromotionDetail, @Nullable String str) {
        this.grandPromotionDetail = grandPromotionDetail;
        this.moduleName = str;
    }

    @Nullable
    public final GrandPromotionDetail getGrandPromotionDetail() {
        return this.grandPromotionDetail;
    }

    @Nullable
    public final String getModuleName() {
        return this.moduleName;
    }

    /* JADX INFO: compiled from: GrandPromotionInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/GrandPromotionInfo$GrandPromotionDetail;", "", "data", "Lcom/tmall/campus/home/main/bean/GrandPromotionInfo$Data;", "(Lcom/tmall/campus/home/main/bean/GrandPromotionInfo$Data;)V", "getData", "()Lcom/tmall/campus/home/main/bean/GrandPromotionInfo$Data;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class GrandPromotionDetail {

        @Nullable
        private final Data data;

        public static /* synthetic */ GrandPromotionDetail copy$default(GrandPromotionDetail grandPromotionDetail, Data data, int i, Object obj) {
            if ((i & 1) != 0) {
                data = grandPromotionDetail.data;
            }
            return grandPromotionDetail.copy(data);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Data getData() {
            return this.data;
        }

        @NotNull
        public final GrandPromotionDetail copy(@Nullable Data data) {
            return new GrandPromotionDetail(data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GrandPromotionDetail) && Intrinsics.areEqual(this.data, ((GrandPromotionDetail) other).data);
        }

        public int hashCode() {
            Data data = this.data;
            if (data == null) {
                return 0;
            }
            return data.hashCode();
        }

        @NotNull
        public String toString() {
            return "GrandPromotionDetail(data=" + this.data + DinamicTokenizer.TokenRPR;
        }

        public GrandPromotionDetail(@Nullable Data data) {
            this.data = data;
        }

        @Nullable
        public final Data getData() {
            return this.data;
        }
    }

    /* JADX INFO: compiled from: GrandPromotionInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/GrandPromotionInfo$Data;", "", "grandPromotion", "Lcom/tmall/campus/home/main/bean/GrandPromotionInfo$GrandPromotion;", "(Lcom/tmall/campus/home/main/bean/GrandPromotionInfo$GrandPromotion;)V", "getGrandPromotion", "()Lcom/tmall/campus/home/main/bean/GrandPromotionInfo$GrandPromotion;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class Data {

        @Nullable
        private final GrandPromotion grandPromotion;

        public static /* synthetic */ Data copy$default(Data data, GrandPromotion grandPromotion, int i, Object obj) {
            if ((i & 1) != 0) {
                grandPromotion = data.grandPromotion;
            }
            return data.copy(grandPromotion);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GrandPromotion getGrandPromotion() {
            return this.grandPromotion;
        }

        @NotNull
        public final Data copy(@Nullable GrandPromotion grandPromotion) {
            return new Data(grandPromotion);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.areEqual(this.grandPromotion, ((Data) other).grandPromotion);
        }

        public int hashCode() {
            GrandPromotion grandPromotion = this.grandPromotion;
            if (grandPromotion == null) {
                return 0;
            }
            return grandPromotion.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(grandPromotion=" + this.grandPromotion + DinamicTokenizer.TokenRPR;
        }

        public Data(@Nullable GrandPromotion grandPromotion) {
            this.grandPromotion = grandPromotion;
        }

        @Nullable
        public final GrandPromotion getGrandPromotion() {
            return this.grandPromotion;
        }
    }

    /* JADX INFO: compiled from: GrandPromotionInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/GrandPromotionInfo$GrandPromotion;", "", "mainArea", "Lcom/tmall/campus/home/main/bean/GrandPromotionInfo$MainArea;", "subArea", "Lcom/tmall/campus/home/main/bean/GrandPromotionInfo$SubArea;", "(Lcom/tmall/campus/home/main/bean/GrandPromotionInfo$MainArea;Lcom/tmall/campus/home/main/bean/GrandPromotionInfo$SubArea;)V", "getMainArea", "()Lcom/tmall/campus/home/main/bean/GrandPromotionInfo$MainArea;", "getSubArea", "()Lcom/tmall/campus/home/main/bean/GrandPromotionInfo$SubArea;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class GrandPromotion {

        @Nullable
        private final MainArea mainArea;

        @Nullable
        private final SubArea subArea;

        public static /* synthetic */ GrandPromotion copy$default(GrandPromotion grandPromotion, MainArea mainArea, SubArea subArea, int i, Object obj) {
            if ((i & 1) != 0) {
                mainArea = grandPromotion.mainArea;
            }
            if ((i & 2) != 0) {
                subArea = grandPromotion.subArea;
            }
            return grandPromotion.copy(mainArea, subArea);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MainArea getMainArea() {
            return this.mainArea;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final SubArea getSubArea() {
            return this.subArea;
        }

        @NotNull
        public final GrandPromotion copy(@Nullable MainArea mainArea, @Nullable SubArea subArea) {
            return new GrandPromotion(mainArea, subArea);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GrandPromotion)) {
                return false;
            }
            GrandPromotion grandPromotion = (GrandPromotion) other;
            return Intrinsics.areEqual(this.mainArea, grandPromotion.mainArea) && Intrinsics.areEqual(this.subArea, grandPromotion.subArea);
        }

        public int hashCode() {
            MainArea mainArea = this.mainArea;
            int iHashCode = (mainArea == null ? 0 : mainArea.hashCode()) * 31;
            SubArea subArea = this.subArea;
            return iHashCode + (subArea != null ? subArea.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "GrandPromotion(mainArea=" + this.mainArea + ", subArea=" + this.subArea + DinamicTokenizer.TokenRPR;
        }

        public GrandPromotion(@Nullable MainArea mainArea, @Nullable SubArea subArea) {
            this.mainArea = mainArea;
            this.subArea = subArea;
        }

        @Nullable
        public final MainArea getMainArea() {
            return this.mainArea;
        }

        @Nullable
        public final SubArea getSubArea() {
            return this.subArea;
        }
    }

    /* JADX INFO: compiled from: GrandPromotionInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/GrandPromotionInfo$MainArea;", "", "leftLinkUrl", "", "midLinkUrl", "picUrl", "rightLinkUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLeftLinkUrl", "()Ljava/lang/String;", "getMidLinkUrl", "getPicUrl", "getRightLinkUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class MainArea {

        @Nullable
        private final String leftLinkUrl;

        @Nullable
        private final String midLinkUrl;

        @Nullable
        private final String picUrl;

        @Nullable
        private final String rightLinkUrl;

        public static /* synthetic */ MainArea copy$default(MainArea mainArea, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mainArea.leftLinkUrl;
            }
            if ((i & 2) != 0) {
                str2 = mainArea.midLinkUrl;
            }
            if ((i & 4) != 0) {
                str3 = mainArea.picUrl;
            }
            if ((i & 8) != 0) {
                str4 = mainArea.rightLinkUrl;
            }
            return mainArea.copy(str, str2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLeftLinkUrl() {
            return this.leftLinkUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMidLinkUrl() {
            return this.midLinkUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPicUrl() {
            return this.picUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getRightLinkUrl() {
            return this.rightLinkUrl;
        }

        @NotNull
        public final MainArea copy(@Nullable String leftLinkUrl, @Nullable String midLinkUrl, @Nullable String picUrl, @Nullable String rightLinkUrl) {
            return new MainArea(leftLinkUrl, midLinkUrl, picUrl, rightLinkUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MainArea)) {
                return false;
            }
            MainArea mainArea = (MainArea) other;
            return Intrinsics.areEqual(this.leftLinkUrl, mainArea.leftLinkUrl) && Intrinsics.areEqual(this.midLinkUrl, mainArea.midLinkUrl) && Intrinsics.areEqual(this.picUrl, mainArea.picUrl) && Intrinsics.areEqual(this.rightLinkUrl, mainArea.rightLinkUrl);
        }

        public int hashCode() {
            String str = this.leftLinkUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.midLinkUrl;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.picUrl;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.rightLinkUrl;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MainArea(leftLinkUrl=" + this.leftLinkUrl + ", midLinkUrl=" + this.midLinkUrl + ", picUrl=" + this.picUrl + ", rightLinkUrl=" + this.rightLinkUrl + DinamicTokenizer.TokenRPR;
        }

        public MainArea(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.leftLinkUrl = str;
            this.midLinkUrl = str2;
            this.picUrl = str3;
            this.rightLinkUrl = str4;
        }

        @Nullable
        public final String getLeftLinkUrl() {
            return this.leftLinkUrl;
        }

        @Nullable
        public final String getMidLinkUrl() {
            return this.midLinkUrl;
        }

        @Nullable
        public final String getPicUrl() {
            return this.picUrl;
        }

        @Nullable
        public final String getRightLinkUrl() {
            return this.rightLinkUrl;
        }
    }

    /* JADX INFO: compiled from: GrandPromotionInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/GrandPromotionInfo$SubArea;", "", "linkUrl", "", "picUrl", "(Ljava/lang/String;Ljava/lang/String;)V", "getLinkUrl", "()Ljava/lang/String;", "getPicUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class SubArea {

        @Nullable
        private final String linkUrl;

        @Nullable
        private final String picUrl;

        public static /* synthetic */ SubArea copy$default(SubArea subArea, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = subArea.linkUrl;
            }
            if ((i & 2) != 0) {
                str2 = subArea.picUrl;
            }
            return subArea.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLinkUrl() {
            return this.linkUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPicUrl() {
            return this.picUrl;
        }

        @NotNull
        public final SubArea copy(@Nullable String linkUrl, @Nullable String picUrl) {
            return new SubArea(linkUrl, picUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SubArea)) {
                return false;
            }
            SubArea subArea = (SubArea) other;
            return Intrinsics.areEqual(this.linkUrl, subArea.linkUrl) && Intrinsics.areEqual(this.picUrl, subArea.picUrl);
        }

        public int hashCode() {
            String str = this.linkUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.picUrl;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SubArea(linkUrl=" + this.linkUrl + ", picUrl=" + this.picUrl + DinamicTokenizer.TokenRPR;
        }

        public SubArea(@Nullable String str, @Nullable String str2) {
            this.linkUrl = str;
            this.picUrl = str2;
        }

        @Nullable
        public final String getLinkUrl() {
            return this.linkUrl;
        }

        @Nullable
        public final String getPicUrl() {
            return this.picUrl;
        }
    }
}
