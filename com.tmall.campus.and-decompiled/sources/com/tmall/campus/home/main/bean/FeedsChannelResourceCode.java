package com.tmall.campus.home.main.bean;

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

/* JADX INFO: compiled from: FeedsChannelResourceCode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/FeedsChannelResourceCode;", "", "moduleName", "", "feedsChannelCode", "Lcom/tmall/campus/home/main/bean/FeedsChannelResourceCode$FeedsChannelCode;", "(Ljava/lang/String;Lcom/tmall/campus/home/main/bean/FeedsChannelResourceCode$FeedsChannelCode;)V", "getFeedsChannelCode", "()Lcom/tmall/campus/home/main/bean/FeedsChannelResourceCode$FeedsChannelCode;", "getModuleName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "FeedsChannel", "FeedsChannelCode", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class FeedsChannelResourceCode {

    @Nullable
    private final FeedsChannelCode feedsChannelCode;

    @Nullable
    private final String moduleName;

    public static /* synthetic */ FeedsChannelResourceCode copy$default(FeedsChannelResourceCode feedsChannelResourceCode, String str, FeedsChannelCode feedsChannelCode, int i, Object obj) {
        if ((i & 1) != 0) {
            str = feedsChannelResourceCode.moduleName;
        }
        if ((i & 2) != 0) {
            feedsChannelCode = feedsChannelResourceCode.feedsChannelCode;
        }
        return feedsChannelResourceCode.copy(str, feedsChannelCode);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModuleName() {
        return this.moduleName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FeedsChannelCode getFeedsChannelCode() {
        return this.feedsChannelCode;
    }

    @NotNull
    public final FeedsChannelResourceCode copy(@Nullable String moduleName, @JSONField(name = "feeds-channel") @Nullable FeedsChannelCode feedsChannelCode) {
        return new FeedsChannelResourceCode(moduleName, feedsChannelCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedsChannelResourceCode)) {
            return false;
        }
        FeedsChannelResourceCode feedsChannelResourceCode = (FeedsChannelResourceCode) other;
        return Intrinsics.areEqual(this.moduleName, feedsChannelResourceCode.moduleName) && Intrinsics.areEqual(this.feedsChannelCode, feedsChannelResourceCode.feedsChannelCode);
    }

    public int hashCode() {
        String str = this.moduleName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        FeedsChannelCode feedsChannelCode = this.feedsChannelCode;
        return iHashCode + (feedsChannelCode != null ? feedsChannelCode.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FeedsChannelResourceCode(moduleName=" + this.moduleName + ", feedsChannelCode=" + this.feedsChannelCode + DinamicTokenizer.TokenRPR;
    }

    public FeedsChannelResourceCode(@Nullable String str, @JSONField(name = "feeds-channel") @Nullable FeedsChannelCode feedsChannelCode) {
        this.moduleName = str;
        this.feedsChannelCode = feedsChannelCode;
    }

    @Nullable
    public final String getModuleName() {
        return this.moduleName;
    }

    @Nullable
    public final FeedsChannelCode getFeedsChannelCode() {
        return this.feedsChannelCode;
    }

    /* JADX INFO: compiled from: FeedsChannelResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\t\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/FeedsChannelResourceCode$FeedsChannelCode;", "", "data", "", "Lcom/tmall/campus/home/main/bean/FeedsChannelResourceCode$FeedsChannel;", "(Ljava/util/List;)V", "getData", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class FeedsChannelCode {

        @Nullable
        private final List<FeedsChannel> data;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FeedsChannelCode copy$default(FeedsChannelCode feedsChannelCode, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = feedsChannelCode.data;
            }
            return feedsChannelCode.copy(list);
        }

        @Nullable
        public final List<FeedsChannel> component1() {
            return this.data;
        }

        @NotNull
        public final FeedsChannelCode copy(@Nullable List<FeedsChannel> data) {
            return new FeedsChannelCode(data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FeedsChannelCode) && Intrinsics.areEqual(this.data, ((FeedsChannelCode) other).data);
        }

        public int hashCode() {
            List<FeedsChannel> list = this.data;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "FeedsChannelCode(data=" + this.data + DinamicTokenizer.TokenRPR;
        }

        public FeedsChannelCode(@Nullable List<FeedsChannel> list) {
            this.data = list;
        }

        @Nullable
        public final List<FeedsChannel> getData() {
            return this.data;
        }
    }

    /* JADX INFO: compiled from: FeedsChannelResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/FeedsChannelResourceCode$FeedsChannel;", "", "channelType", "", "title", RemoteMessageConst.Notification.ICON, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getChannelType", "()Ljava/lang/String;", "getIcon", "getTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class FeedsChannel {

        @Nullable
        private final String channelType;

        @Nullable
        private final String icon;

        @Nullable
        private final String title;

        public static /* synthetic */ FeedsChannel copy$default(FeedsChannel feedsChannel, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = feedsChannel.channelType;
            }
            if ((i & 2) != 0) {
                str2 = feedsChannel.title;
            }
            if ((i & 4) != 0) {
                str3 = feedsChannel.icon;
            }
            return feedsChannel.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getChannelType() {
            return this.channelType;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @NotNull
        public final FeedsChannel copy(@Nullable String channelType, @Nullable String title, @Nullable String icon) {
            return new FeedsChannel(channelType, title, icon);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FeedsChannel)) {
                return false;
            }
            FeedsChannel feedsChannel = (FeedsChannel) other;
            return Intrinsics.areEqual(this.channelType, feedsChannel.channelType) && Intrinsics.areEqual(this.title, feedsChannel.title) && Intrinsics.areEqual(this.icon, feedsChannel.icon);
        }

        public int hashCode() {
            String str = this.channelType;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.title;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.icon;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FeedsChannel(channelType=" + this.channelType + ", title=" + this.title + ", icon=" + this.icon + DinamicTokenizer.TokenRPR;
        }

        public FeedsChannel(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.channelType = str;
            this.title = str2;
            this.icon = str3;
        }

        @Nullable
        public final String getChannelType() {
            return this.channelType;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }
    }
}
