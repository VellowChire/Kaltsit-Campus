package com.tmall.campus.p1499ui.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QuickLinkResourceCode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0014\u0015\u0016B\u001b\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/QuickLinkResourceCode;", "", "quickLinkCode", "Lcom/tmall/campus/ui/bean/QuickLinkResourceCode$QuickLinkCode;", "moduleName", "", "(Lcom/tmall/campus/ui/bean/QuickLinkResourceCode$QuickLinkCode;Ljava/lang/String;)V", "getModuleName", "()Ljava/lang/String;", "getQuickLinkCode", "()Lcom/tmall/campus/ui/bean/QuickLinkResourceCode$QuickLinkCode;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "QuickLinkCode", "QuickLinkInfo", "QuickLinkList", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class QuickLinkResourceCode {

    @Nullable
    private final String moduleName;

    @Nullable
    private final QuickLinkCode quickLinkCode;

    public static /* synthetic */ QuickLinkResourceCode copy$default(QuickLinkResourceCode quickLinkResourceCode, QuickLinkCode quickLinkCode, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            quickLinkCode = quickLinkResourceCode.quickLinkCode;
        }
        if ((i & 2) != 0) {
            str = quickLinkResourceCode.moduleName;
        }
        return quickLinkResourceCode.copy(quickLinkCode, str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QuickLinkCode getQuickLinkCode() {
        return this.quickLinkCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModuleName() {
        return this.moduleName;
    }

    @NotNull
    public final QuickLinkResourceCode copy(@JSONField(name = "quick-link-resource") @Nullable QuickLinkCode quickLinkCode, @Nullable String moduleName) {
        return new QuickLinkResourceCode(quickLinkCode, moduleName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickLinkResourceCode)) {
            return false;
        }
        QuickLinkResourceCode quickLinkResourceCode = (QuickLinkResourceCode) other;
        return Intrinsics.areEqual(this.quickLinkCode, quickLinkResourceCode.quickLinkCode) && Intrinsics.areEqual(this.moduleName, quickLinkResourceCode.moduleName);
    }

    public int hashCode() {
        QuickLinkCode quickLinkCode = this.quickLinkCode;
        int iHashCode = (quickLinkCode == null ? 0 : quickLinkCode.hashCode()) * 31;
        String str = this.moduleName;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "QuickLinkResourceCode(quickLinkCode=" + this.quickLinkCode + ", moduleName=" + this.moduleName + DinamicTokenizer.TokenRPR;
    }

    public QuickLinkResourceCode(@JSONField(name = "quick-link-resource") @Nullable QuickLinkCode quickLinkCode, @Nullable String str) {
        this.quickLinkCode = quickLinkCode;
        this.moduleName = str;
    }

    @Nullable
    public final QuickLinkCode getQuickLinkCode() {
        return this.quickLinkCode;
    }

    @Nullable
    public final String getModuleName() {
        return this.moduleName;
    }

    /* JADX INFO: compiled from: QuickLinkResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/QuickLinkResourceCode$QuickLinkCode;", "", "data", "", "Lcom/tmall/campus/ui/bean/QuickLinkResourceCode$QuickLinkList;", "resName", "", "(Ljava/util/List;Ljava/lang/String;)V", "getData", "()Ljava/util/List;", "getResName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class QuickLinkCode {

        @Nullable
        private final List<QuickLinkList> data;

        @Nullable
        private final String resName;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ QuickLinkCode copy$default(QuickLinkCode quickLinkCode, List list, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = quickLinkCode.data;
            }
            if ((i & 2) != 0) {
                str = quickLinkCode.resName;
            }
            return quickLinkCode.copy(list, str);
        }

        @Nullable
        public final List<QuickLinkList> component1() {
            return this.data;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getResName() {
            return this.resName;
        }

        @NotNull
        public final QuickLinkCode copy(@Nullable List<QuickLinkList> data, @Nullable String resName) {
            return new QuickLinkCode(data, resName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QuickLinkCode)) {
                return false;
            }
            QuickLinkCode quickLinkCode = (QuickLinkCode) other;
            return Intrinsics.areEqual(this.data, quickLinkCode.data) && Intrinsics.areEqual(this.resName, quickLinkCode.resName);
        }

        public int hashCode() {
            List<QuickLinkList> list = this.data;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            String str = this.resName;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "QuickLinkCode(data=" + this.data + ", resName=" + this.resName + DinamicTokenizer.TokenRPR;
        }

        public QuickLinkCode(@Nullable List<QuickLinkList> list, @Nullable String str) {
            this.data = list;
            this.resName = str;
        }

        @Nullable
        public final List<QuickLinkList> getData() {
            return this.data;
        }

        @Nullable
        public final String getResName() {
            return this.resName;
        }
    }

    /* JADX INFO: compiled from: QuickLinkResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\b\u0001\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/QuickLinkResourceCode$QuickLinkList;", "", "quickInfoList", "", "Lcom/tmall/campus/ui/bean/QuickLinkResourceCode$QuickLinkInfo;", "(Ljava/util/List;)V", "getQuickInfoList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class QuickLinkList {

        @Nullable
        private final List<QuickLinkInfo> quickInfoList;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ QuickLinkList copy$default(QuickLinkList quickLinkList, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = quickLinkList.quickInfoList;
            }
            return quickLinkList.copy(list);
        }

        @Nullable
        public final List<QuickLinkInfo> component1() {
            return this.quickInfoList;
        }

        @NotNull
        public final QuickLinkList copy(@JSONField(name = "quickLinkRecall") @Nullable List<QuickLinkInfo> quickInfoList) {
            return new QuickLinkList(quickInfoList);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof QuickLinkList) && Intrinsics.areEqual(this.quickInfoList, ((QuickLinkList) other).quickInfoList);
        }

        public int hashCode() {
            List<QuickLinkInfo> list = this.quickInfoList;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "QuickLinkList(quickInfoList=" + this.quickInfoList + DinamicTokenizer.TokenRPR;
        }

        public QuickLinkList(@JSONField(name = "quickLinkRecall") @Nullable List<QuickLinkInfo> list) {
            this.quickInfoList = list;
        }

        @Nullable
        public final List<QuickLinkInfo> getQuickInfoList() {
            return this.quickInfoList;
        }
    }

    /* JADX INFO: compiled from: QuickLinkResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\rJJ\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\bHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000b¨\u0006 "}, m86443d2 = {"Lcom/tmall/campus/ui/bean/QuickLinkResourceCode$QuickLinkInfo;", "", RemoteMessageConst.Notification.ICON, "", RemoteMessageConst.Notification.PRIORITY, "title", "jumpUrl", "index", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getIcon", "()Ljava/lang/String;", "getIndex", "()Ljava/lang/Integer;", "setIndex", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getJumpUrl", "getPriority", "getTitle", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tmall/campus/ui/bean/QuickLinkResourceCode$QuickLinkInfo;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class QuickLinkInfo {

        @Nullable
        private final String icon;

        @Nullable
        private Integer index;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final String priority;

        @Nullable
        private final String title;

        public static /* synthetic */ QuickLinkInfo copy$default(QuickLinkInfo quickLinkInfo, String str, String str2, String str3, String str4, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                str = quickLinkInfo.icon;
            }
            if ((i & 2) != 0) {
                str2 = quickLinkInfo.priority;
            }
            String str5 = str2;
            if ((i & 4) != 0) {
                str3 = quickLinkInfo.title;
            }
            String str6 = str3;
            if ((i & 8) != 0) {
                str4 = quickLinkInfo.jumpUrl;
            }
            String str7 = str4;
            if ((i & 16) != 0) {
                num = quickLinkInfo.index;
            }
            return quickLinkInfo.copy(str, str5, str6, str7, num);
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
        public final Integer getIndex() {
            return this.index;
        }

        @NotNull
        public final QuickLinkInfo copy(@Nullable String icon, @Nullable String priority, @Nullable String title, @Nullable String jumpUrl, @Nullable Integer index) {
            return new QuickLinkInfo(icon, priority, title, jumpUrl, index);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QuickLinkInfo)) {
                return false;
            }
            QuickLinkInfo quickLinkInfo = (QuickLinkInfo) other;
            return Intrinsics.areEqual(this.icon, quickLinkInfo.icon) && Intrinsics.areEqual(this.priority, quickLinkInfo.priority) && Intrinsics.areEqual(this.title, quickLinkInfo.title) && Intrinsics.areEqual(this.jumpUrl, quickLinkInfo.jumpUrl) && Intrinsics.areEqual(this.index, quickLinkInfo.index);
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
            Integer num = this.index;
            return iHashCode4 + (num != null ? num.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "QuickLinkInfo(icon=" + this.icon + ", priority=" + this.priority + ", title=" + this.title + ", jumpUrl=" + this.jumpUrl + ", index=" + this.index + DinamicTokenizer.TokenRPR;
        }

        public QuickLinkInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Integer num) {
            this.icon = str;
            this.priority = str2;
            this.title = str3;
            this.jumpUrl = str4;
            this.index = num;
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
        public final Integer getIndex() {
            return this.index;
        }

        public final void setIndex(@Nullable Integer num) {
            this.index = num;
        }
    }
}
