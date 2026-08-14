package com.tmall.campus.p1481ad.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdCategory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/ad/bean/AdCategory;", "", "operateData", "Lcom/tmall/campus/ad/bean/AdCategory$AdNodeData;", "programData", "type", "", "(Lcom/tmall/campus/ad/bean/AdCategory$AdNodeData;Lcom/tmall/campus/ad/bean/AdCategory$AdNodeData;Ljava/lang/String;)V", "getOperateData", "()Lcom/tmall/campus/ad/bean/AdCategory$AdNodeData;", "getProgramData", "getType", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "AdNodeData", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AdCategory {

    @Nullable
    private final AdNodeData operateData;

    @Nullable
    private final AdNodeData programData;

    @Nullable
    private final String type;

    public static /* synthetic */ AdCategory copy$default(AdCategory adCategory, AdNodeData adNodeData, AdNodeData adNodeData2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            adNodeData = adCategory.operateData;
        }
        if ((i & 2) != 0) {
            adNodeData2 = adCategory.programData;
        }
        if ((i & 4) != 0) {
            str = adCategory.type;
        }
        return adCategory.copy(adNodeData, adNodeData2, str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AdNodeData getOperateData() {
        return this.operateData;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AdNodeData getProgramData() {
        return this.programData;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final AdCategory copy(@Nullable AdNodeData operateData, @Nullable AdNodeData programData, @Nullable String type) {
        return new AdCategory(operateData, programData, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdCategory)) {
            return false;
        }
        AdCategory adCategory = (AdCategory) other;
        return Intrinsics.areEqual(this.operateData, adCategory.operateData) && Intrinsics.areEqual(this.programData, adCategory.programData) && Intrinsics.areEqual(this.type, adCategory.type);
    }

    public int hashCode() {
        AdNodeData adNodeData = this.operateData;
        int iHashCode = (adNodeData == null ? 0 : adNodeData.hashCode()) * 31;
        AdNodeData adNodeData2 = this.programData;
        int iHashCode2 = (iHashCode + (adNodeData2 == null ? 0 : adNodeData2.hashCode())) * 31;
        String str = this.type;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdCategory(operateData=" + this.operateData + ", programData=" + this.programData + ", type=" + this.type + DinamicTokenizer.TokenRPR;
    }

    public AdCategory(@Nullable AdNodeData adNodeData, @Nullable AdNodeData adNodeData2, @Nullable String str) {
        this.operateData = adNodeData;
        this.programData = adNodeData2;
        this.type = str;
    }

    @Nullable
    public final AdNodeData getOperateData() {
        return this.operateData;
    }

    @Nullable
    public final AdNodeData getProgramData() {
        return this.programData;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: compiled from: AdCategory.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/ad/bean/AdCategory$AdNodeData;", "", "nodeId", "", "index", "", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNodeId", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/tmall/campus/ad/bean/AdCategory$AdNodeData;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class AdNodeData {

        @Nullable
        private final Integer index;

        @Nullable
        private final String nodeId;

        public static /* synthetic */ AdNodeData copy$default(AdNodeData adNodeData, String str, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                str = adNodeData.nodeId;
            }
            if ((i & 2) != 0) {
                num = adNodeData.index;
            }
            return adNodeData.copy(str, num);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNodeId() {
            return this.nodeId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getIndex() {
            return this.index;
        }

        @NotNull
        public final AdNodeData copy(@Nullable String nodeId, @Nullable Integer index) {
            return new AdNodeData(nodeId, index);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdNodeData)) {
                return false;
            }
            AdNodeData adNodeData = (AdNodeData) other;
            return Intrinsics.areEqual(this.nodeId, adNodeData.nodeId) && Intrinsics.areEqual(this.index, adNodeData.index);
        }

        public int hashCode() {
            String str = this.nodeId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.index;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AdNodeData(nodeId=" + this.nodeId + ", index=" + this.index + DinamicTokenizer.TokenRPR;
        }

        public AdNodeData(@Nullable String str, @Nullable Integer num) {
            this.nodeId = str;
            this.index = num;
        }

        @Nullable
        public final String getNodeId() {
            return this.nodeId;
        }

        @Nullable
        public final Integer getIndex() {
            return this.index;
        }
    }
}
