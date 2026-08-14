package com.tmall.campus.p1499ui.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NormalBannerResourceCode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/NormalBannerResourceCode;", "", "moduleName", "", "normalBannerCode", "Lcom/tmall/campus/ui/bean/NormalBannerResourceCode$NormalBannerCode;", "(Ljava/lang/String;Lcom/tmall/campus/ui/bean/NormalBannerResourceCode$NormalBannerCode;)V", "getModuleName", "()Ljava/lang/String;", "getNormalBannerCode", "()Lcom/tmall/campus/ui/bean/NormalBannerResourceCode$NormalBannerCode;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "NormalBannerCode", "NormalBannerInfo", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class NormalBannerResourceCode {

    @Nullable
    private final String moduleName;

    @Nullable
    private final NormalBannerCode normalBannerCode;

    public static /* synthetic */ NormalBannerResourceCode copy$default(NormalBannerResourceCode normalBannerResourceCode, String str, NormalBannerCode normalBannerCode, int i, Object obj) {
        if ((i & 1) != 0) {
            str = normalBannerResourceCode.moduleName;
        }
        if ((i & 2) != 0) {
            normalBannerCode = normalBannerResourceCode.normalBannerCode;
        }
        return normalBannerResourceCode.copy(str, normalBannerCode);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModuleName() {
        return this.moduleName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final NormalBannerCode getNormalBannerCode() {
        return this.normalBannerCode;
    }

    @NotNull
    public final NormalBannerResourceCode copy(@Nullable String moduleName, @JSONField(name = "normal-banner-code") @Nullable NormalBannerCode normalBannerCode) {
        return new NormalBannerResourceCode(moduleName, normalBannerCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NormalBannerResourceCode)) {
            return false;
        }
        NormalBannerResourceCode normalBannerResourceCode = (NormalBannerResourceCode) other;
        return Intrinsics.areEqual(this.moduleName, normalBannerResourceCode.moduleName) && Intrinsics.areEqual(this.normalBannerCode, normalBannerResourceCode.normalBannerCode);
    }

    public int hashCode() {
        String str = this.moduleName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        NormalBannerCode normalBannerCode = this.normalBannerCode;
        return iHashCode + (normalBannerCode != null ? normalBannerCode.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NormalBannerResourceCode(moduleName=" + this.moduleName + ", normalBannerCode=" + this.normalBannerCode + DinamicTokenizer.TokenRPR;
    }

    public NormalBannerResourceCode(@Nullable String str, @JSONField(name = "normal-banner-code") @Nullable NormalBannerCode normalBannerCode) {
        this.moduleName = str;
        this.normalBannerCode = normalBannerCode;
    }

    @Nullable
    public final String getModuleName() {
        return this.moduleName;
    }

    @Nullable
    public final NormalBannerCode getNormalBannerCode() {
        return this.normalBannerCode;
    }

    /* JADX INFO: compiled from: NormalBannerResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/NormalBannerResourceCode$NormalBannerCode;", "", "data", "", "Lcom/tmall/campus/ui/bean/NormalBannerResourceCode$NormalBannerInfo;", "resName", "", "(Ljava/util/List;Ljava/lang/String;)V", "getData", "()Ljava/util/List;", "getResName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class NormalBannerCode {

        @Nullable
        private final List<NormalBannerInfo> data;

        @Nullable
        private final String resName;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NormalBannerCode copy$default(NormalBannerCode normalBannerCode, List list, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = normalBannerCode.data;
            }
            if ((i & 2) != 0) {
                str = normalBannerCode.resName;
            }
            return normalBannerCode.copy(list, str);
        }

        @Nullable
        public final List<NormalBannerInfo> component1() {
            return this.data;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getResName() {
            return this.resName;
        }

        @NotNull
        public final NormalBannerCode copy(@Nullable List<NormalBannerInfo> data, @Nullable String resName) {
            return new NormalBannerCode(data, resName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NormalBannerCode)) {
                return false;
            }
            NormalBannerCode normalBannerCode = (NormalBannerCode) other;
            return Intrinsics.areEqual(this.data, normalBannerCode.data) && Intrinsics.areEqual(this.resName, normalBannerCode.resName);
        }

        public int hashCode() {
            List<NormalBannerInfo> list = this.data;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            String str = this.resName;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NormalBannerCode(data=" + this.data + ", resName=" + this.resName + DinamicTokenizer.TokenRPR;
        }

        public NormalBannerCode(@Nullable List<NormalBannerInfo> list, @Nullable String str) {
            this.data = list;
            this.resName = str;
        }

        @Nullable
        public final List<NormalBannerInfo> getData() {
            return this.data;
        }

        @Nullable
        public final String getResName() {
            return this.resName;
        }
    }

    /* JADX INFO: compiled from: NormalBannerResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006$"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/NormalBannerResourceCode$NormalBannerInfo;", "", "adIdentifier", "", "backgroundUrl", "color", "jumpUrl", "foregroundUrl", "miaozhenStatistics", "miaozhenActivityId", "miaozhenSpid", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdIdentifier", "()Ljava/lang/String;", "getBackgroundUrl", "getColor", "getForegroundUrl", "getJumpUrl", "getMiaozhenActivityId", "getMiaozhenSpid", "getMiaozhenStatistics", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class NormalBannerInfo {

        @Nullable
        private final String adIdentifier;

        @Nullable
        private final String backgroundUrl;

        @Nullable
        private final String color;

        @Nullable
        private final String foregroundUrl;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final String miaozhenActivityId;

        @Nullable
        private final String miaozhenSpid;

        @Nullable
        private final String miaozhenStatistics;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAdIdentifier() {
            return this.adIdentifier;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBackgroundUrl() {
            return this.backgroundUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getColor() {
            return this.color;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getForegroundUrl() {
            return this.foregroundUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getMiaozhenStatistics() {
            return this.miaozhenStatistics;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getMiaozhenActivityId() {
            return this.miaozhenActivityId;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getMiaozhenSpid() {
            return this.miaozhenSpid;
        }

        @NotNull
        public final NormalBannerInfo copy(@Nullable String adIdentifier, @Nullable String backgroundUrl, @Nullable String color, @Nullable String jumpUrl, @Nullable String foregroundUrl, @Nullable String miaozhenStatistics, @Nullable String miaozhenActivityId, @Nullable String miaozhenSpid) {
            return new NormalBannerInfo(adIdentifier, backgroundUrl, color, jumpUrl, foregroundUrl, miaozhenStatistics, miaozhenActivityId, miaozhenSpid);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NormalBannerInfo)) {
                return false;
            }
            NormalBannerInfo normalBannerInfo = (NormalBannerInfo) other;
            return Intrinsics.areEqual(this.adIdentifier, normalBannerInfo.adIdentifier) && Intrinsics.areEqual(this.backgroundUrl, normalBannerInfo.backgroundUrl) && Intrinsics.areEqual(this.color, normalBannerInfo.color) && Intrinsics.areEqual(this.jumpUrl, normalBannerInfo.jumpUrl) && Intrinsics.areEqual(this.foregroundUrl, normalBannerInfo.foregroundUrl) && Intrinsics.areEqual(this.miaozhenStatistics, normalBannerInfo.miaozhenStatistics) && Intrinsics.areEqual(this.miaozhenActivityId, normalBannerInfo.miaozhenActivityId) && Intrinsics.areEqual(this.miaozhenSpid, normalBannerInfo.miaozhenSpid);
        }

        public int hashCode() {
            String str = this.adIdentifier;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.backgroundUrl;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.color;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.jumpUrl;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.foregroundUrl;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.miaozhenStatistics;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.miaozhenActivityId;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.miaozhenSpid;
            return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NormalBannerInfo(adIdentifier=" + this.adIdentifier + ", backgroundUrl=" + this.backgroundUrl + ", color=" + this.color + ", jumpUrl=" + this.jumpUrl + ", foregroundUrl=" + this.foregroundUrl + ", miaozhenStatistics=" + this.miaozhenStatistics + ", miaozhenActivityId=" + this.miaozhenActivityId + ", miaozhenSpid=" + this.miaozhenSpid + DinamicTokenizer.TokenRPR;
        }

        public NormalBannerInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
            this.adIdentifier = str;
            this.backgroundUrl = str2;
            this.color = str3;
            this.jumpUrl = str4;
            this.foregroundUrl = str5;
            this.miaozhenStatistics = str6;
            this.miaozhenActivityId = str7;
            this.miaozhenSpid = str8;
        }

        @Nullable
        public final String getAdIdentifier() {
            return this.adIdentifier;
        }

        @Nullable
        public final String getBackgroundUrl() {
            return this.backgroundUrl;
        }

        @Nullable
        public final String getColor() {
            return this.color;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final String getForegroundUrl() {
            return this.foregroundUrl;
        }

        @Nullable
        public final String getMiaozhenStatistics() {
            return this.miaozhenStatistics;
        }

        @Nullable
        public final String getMiaozhenActivityId() {
            return this.miaozhenActivityId;
        }

        @Nullable
        public final String getMiaozhenSpid() {
            return this.miaozhenSpid;
        }
    }
}
