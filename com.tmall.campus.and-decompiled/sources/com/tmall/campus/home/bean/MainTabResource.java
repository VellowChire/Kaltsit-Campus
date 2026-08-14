package com.tmall.campus.home.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MainTabResource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u0017\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\t\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/home/bean/MainTabResource;", "", "resourceFrameList", "", "Lcom/tmall/campus/home/bean/MainTabResource$MainTabData;", "(Ljava/util/List;)V", "getResourceFrameList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "MainTabData", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class MainTabResource {

    @Nullable
    private final List<MainTabData> resourceFrameList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MainTabResource copy$default(MainTabResource mainTabResource, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mainTabResource.resourceFrameList;
        }
        return mainTabResource.copy(list);
    }

    @Nullable
    public final List<MainTabData> component1() {
        return this.resourceFrameList;
    }

    @NotNull
    public final MainTabResource copy(@Nullable List<MainTabData> resourceFrameList) {
        return new MainTabResource(resourceFrameList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MainTabResource) && Intrinsics.areEqual(this.resourceFrameList, ((MainTabResource) other).resourceFrameList);
    }

    public int hashCode() {
        List<MainTabData> list = this.resourceFrameList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "MainTabResource(resourceFrameList=" + this.resourceFrameList + DinamicTokenizer.TokenRPR;
    }

    public MainTabResource(@Nullable List<MainTabData> list) {
        this.resourceFrameList = list;
    }

    @Nullable
    public final List<MainTabData> getResourceFrameList() {
        return this.resourceFrameList;
    }

    /* JADX INFO: compiled from: MainTabResource.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/home/bean/MainTabResource$MainTabData;", "", "planData", "Lcom/tmall/campus/home/bean/MainTabInfo;", "resourceFrameId", "", "(Lcom/tmall/campus/home/bean/MainTabInfo;Ljava/lang/String;)V", "getPlanData", "()Lcom/tmall/campus/home/bean/MainTabInfo;", "getResourceFrameId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class MainTabData {

        @Nullable
        private final MainTabInfo planData;

        @Nullable
        private final String resourceFrameId;

        public static /* synthetic */ MainTabData copy$default(MainTabData mainTabData, MainTabInfo mainTabInfo, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                mainTabInfo = mainTabData.planData;
            }
            if ((i & 2) != 0) {
                str = mainTabData.resourceFrameId;
            }
            return mainTabData.copy(mainTabInfo, str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MainTabInfo getPlanData() {
            return this.planData;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getResourceFrameId() {
            return this.resourceFrameId;
        }

        @NotNull
        public final MainTabData copy(@Nullable MainTabInfo planData, @Nullable String resourceFrameId) {
            return new MainTabData(planData, resourceFrameId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MainTabData)) {
                return false;
            }
            MainTabData mainTabData = (MainTabData) other;
            return Intrinsics.areEqual(this.planData, mainTabData.planData) && Intrinsics.areEqual(this.resourceFrameId, mainTabData.resourceFrameId);
        }

        public int hashCode() {
            MainTabInfo mainTabInfo = this.planData;
            int iHashCode = (mainTabInfo == null ? 0 : mainTabInfo.hashCode()) * 31;
            String str = this.resourceFrameId;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MainTabData(planData=" + this.planData + ", resourceFrameId=" + this.resourceFrameId + DinamicTokenizer.TokenRPR;
        }

        public MainTabData(@Nullable MainTabInfo mainTabInfo, @Nullable String str) {
            this.planData = mainTabInfo;
            this.resourceFrameId = str;
        }

        @Nullable
        public final MainTabInfo getPlanData() {
            return this.planData;
        }

        @Nullable
        public final String getResourceFrameId() {
            return this.resourceFrameId;
        }
    }
}
