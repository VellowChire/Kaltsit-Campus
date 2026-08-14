package com.tmall.campus.home.main.bean;

import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QuickLinkDetail.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/QuickLinkDetail;", "", "quickLinkCategoryList", "", "Lcom/tmall/campus/home/main/bean/QuickLinkDetail$QuickLinkCategory;", "(Ljava/util/List;)V", "getQuickLinkCategoryList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "QuickLinkCategory", "QuickLinkDetailInfo", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class QuickLinkDetail {

    @Nullable
    private final List<QuickLinkCategory> quickLinkCategoryList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuickLinkDetail copy$default(QuickLinkDetail quickLinkDetail, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = quickLinkDetail.quickLinkCategoryList;
        }
        return quickLinkDetail.copy(list);
    }

    @Nullable
    public final List<QuickLinkCategory> component1() {
        return this.quickLinkCategoryList;
    }

    @NotNull
    public final QuickLinkDetail copy(@Nullable List<QuickLinkCategory> quickLinkCategoryList) {
        return new QuickLinkDetail(quickLinkCategoryList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof QuickLinkDetail) && Intrinsics.areEqual(this.quickLinkCategoryList, ((QuickLinkDetail) other).quickLinkCategoryList);
    }

    public int hashCode() {
        List<QuickLinkCategory> list = this.quickLinkCategoryList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "QuickLinkDetail(quickLinkCategoryList=" + this.quickLinkCategoryList + DinamicTokenizer.TokenRPR;
    }

    public QuickLinkDetail(@Nullable List<QuickLinkCategory> list) {
        this.quickLinkCategoryList = list;
    }

    @Nullable
    public final List<QuickLinkCategory> getQuickLinkCategoryList() {
        return this.quickLinkCategoryList;
    }

    /* JADX INFO: compiled from: QuickLinkDetail.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/QuickLinkDetail$QuickLinkCategory;", "", "categoryName", "", "quickLinkList", "", "Lcom/tmall/campus/home/main/bean/QuickLinkDetail$QuickLinkDetailInfo;", "(Ljava/lang/String;Ljava/util/List;)V", "getCategoryName", "()Ljava/lang/String;", "getQuickLinkList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class QuickLinkCategory {

        @Nullable
        private final String categoryName;

        @Nullable
        private final List<QuickLinkDetailInfo> quickLinkList;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ QuickLinkCategory copy$default(QuickLinkCategory quickLinkCategory, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = quickLinkCategory.categoryName;
            }
            if ((i & 2) != 0) {
                list = quickLinkCategory.quickLinkList;
            }
            return quickLinkCategory.copy(str, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCategoryName() {
            return this.categoryName;
        }

        @Nullable
        public final List<QuickLinkDetailInfo> component2() {
            return this.quickLinkList;
        }

        @NotNull
        public final QuickLinkCategory copy(@Nullable String categoryName, @Nullable List<QuickLinkDetailInfo> quickLinkList) {
            return new QuickLinkCategory(categoryName, quickLinkList);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QuickLinkCategory)) {
                return false;
            }
            QuickLinkCategory quickLinkCategory = (QuickLinkCategory) other;
            return Intrinsics.areEqual(this.categoryName, quickLinkCategory.categoryName) && Intrinsics.areEqual(this.quickLinkList, quickLinkCategory.quickLinkList);
        }

        public int hashCode() {
            String str = this.categoryName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<QuickLinkDetailInfo> list = this.quickLinkList;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "QuickLinkCategory(categoryName=" + this.categoryName + ", quickLinkList=" + this.quickLinkList + DinamicTokenizer.TokenRPR;
        }

        public QuickLinkCategory(@Nullable String str, @Nullable List<QuickLinkDetailInfo> list) {
            this.categoryName = str;
            this.quickLinkList = list;
        }

        @Nullable
        public final String getCategoryName() {
            return this.categoryName;
        }

        @Nullable
        public final List<QuickLinkDetailInfo> getQuickLinkList() {
            return this.quickLinkList;
        }
    }

    /* JADX INFO: compiled from: QuickLinkDetail.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0014JV\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\tHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/QuickLinkDetail$QuickLinkDetailInfo;", "", RemoteMessageConst.Notification.ICON, "", RemoteMessageConst.Notification.PRIORITY, "title", "jumpUrl", "tag", "type", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getIcon", "()Ljava/lang/String;", "getJumpUrl", "getPriority", "getTag", "setTag", "(Ljava/lang/String;)V", "getTitle", "getType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tmall/campus/home/main/bean/QuickLinkDetail$QuickLinkDetailInfo;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class QuickLinkDetailInfo {

        @Nullable
        private final String icon;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final String priority;

        @Nullable
        private String tag;

        @Nullable
        private final String title;

        @Nullable
        private final Integer type;

        public static /* synthetic */ QuickLinkDetailInfo copy$default(QuickLinkDetailInfo quickLinkDetailInfo, String str, String str2, String str3, String str4, String str5, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                str = quickLinkDetailInfo.icon;
            }
            if ((i & 2) != 0) {
                str2 = quickLinkDetailInfo.priority;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = quickLinkDetailInfo.title;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = quickLinkDetailInfo.jumpUrl;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = quickLinkDetailInfo.tag;
            }
            String str9 = str5;
            if ((i & 32) != 0) {
                num = quickLinkDetailInfo.type;
            }
            return quickLinkDetailInfo.copy(str, str6, str7, str8, str9, num);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPriority() {
            return this.priority;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Integer getType() {
            return this.type;
        }

        @NotNull
        public final QuickLinkDetailInfo copy(@Nullable String icon, @Nullable String priority, @Nullable String title, @Nullable String jumpUrl, @Nullable String tag, @Nullable Integer type) {
            return new QuickLinkDetailInfo(icon, priority, title, jumpUrl, tag, type);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QuickLinkDetailInfo)) {
                return false;
            }
            QuickLinkDetailInfo quickLinkDetailInfo = (QuickLinkDetailInfo) other;
            return Intrinsics.areEqual(this.icon, quickLinkDetailInfo.icon) && Intrinsics.areEqual(this.priority, quickLinkDetailInfo.priority) && Intrinsics.areEqual(this.title, quickLinkDetailInfo.title) && Intrinsics.areEqual(this.jumpUrl, quickLinkDetailInfo.jumpUrl) && Intrinsics.areEqual(this.tag, quickLinkDetailInfo.tag) && Intrinsics.areEqual(this.type, quickLinkDetailInfo.type);
        }

        public int hashCode() {
            String str = this.icon;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.priority;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.title;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.jumpUrl;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.tag;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Integer num = this.type;
            return iHashCode5 + (num != null ? num.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "QuickLinkDetailInfo(icon=" + this.icon + ", priority=" + this.priority + ", title=" + this.title + ", jumpUrl=" + this.jumpUrl + ", tag=" + this.tag + ", type=" + this.type + DinamicTokenizer.TokenRPR;
        }

        public QuickLinkDetailInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Integer num) {
            this.icon = str;
            this.priority = str2;
            this.title = str3;
            this.jumpUrl = str4;
            this.tag = str5;
            this.type = num;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getPriority() {
            return this.priority;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final String getTag() {
            return this.tag;
        }

        public final void setTag(@Nullable String str) {
            this.tag = str;
        }

        @Nullable
        public final Integer getType() {
            return this.type;
        }
    }
}
