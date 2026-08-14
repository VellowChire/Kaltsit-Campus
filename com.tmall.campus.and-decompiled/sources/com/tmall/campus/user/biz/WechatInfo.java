package com.tmall.campus.user.biz;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WechatInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/user/biz/WechatInfo;", "", "unionId", "", "openAppList", "", "Lcom/tmall/campus/user/biz/WechatInfo$OpenAppInfo;", "(Ljava/lang/String;Ljava/util/List;)V", "getOpenAppList", "()Ljava/util/List;", "getUnionId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "OpenAppInfo", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class WechatInfo {

    @Nullable
    private final List<OpenAppInfo> openAppList;

    @Nullable
    private final String unionId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WechatInfo copy$default(WechatInfo wechatInfo, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wechatInfo.unionId;
        }
        if ((i & 2) != 0) {
            list = wechatInfo.openAppList;
        }
        return wechatInfo.copy(str, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUnionId() {
        return this.unionId;
    }

    @Nullable
    public final List<OpenAppInfo> component2() {
        return this.openAppList;
    }

    @NotNull
    public final WechatInfo copy(@Nullable String unionId, @Nullable List<OpenAppInfo> openAppList) {
        return new WechatInfo(unionId, openAppList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WechatInfo)) {
            return false;
        }
        WechatInfo wechatInfo = (WechatInfo) other;
        return Intrinsics.areEqual(this.unionId, wechatInfo.unionId) && Intrinsics.areEqual(this.openAppList, wechatInfo.openAppList);
    }

    public int hashCode() {
        String str = this.unionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<OpenAppInfo> list = this.openAppList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WechatInfo(unionId=" + this.unionId + ", openAppList=" + this.openAppList + DinamicTokenizer.TokenRPR;
    }

    public WechatInfo(@Nullable String str, @Nullable List<OpenAppInfo> list) {
        this.unionId = str;
        this.openAppList = list;
    }

    @Nullable
    public final String getUnionId() {
        return this.unionId;
    }

    @Nullable
    public final List<OpenAppInfo> getOpenAppList() {
        return this.openAppList;
    }

    /* JADX INFO: compiled from: WechatInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/user/biz/WechatInfo$OpenAppInfo;", "", "appId", "", "openId", "(Ljava/lang/String;Ljava/lang/String;)V", "getAppId", "()Ljava/lang/String;", "getOpenId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class OpenAppInfo {

        @Nullable
        private final String appId;

        @Nullable
        private final String openId;

        public static /* synthetic */ OpenAppInfo copy$default(OpenAppInfo openAppInfo, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = openAppInfo.appId;
            }
            if ((i & 2) != 0) {
                str2 = openAppInfo.openId;
            }
            return openAppInfo.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAppId() {
            return this.appId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOpenId() {
            return this.openId;
        }

        @NotNull
        public final OpenAppInfo copy(@Nullable String appId, @Nullable String openId) {
            return new OpenAppInfo(appId, openId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenAppInfo)) {
                return false;
            }
            OpenAppInfo openAppInfo = (OpenAppInfo) other;
            return Intrinsics.areEqual(this.appId, openAppInfo.appId) && Intrinsics.areEqual(this.openId, openAppInfo.openId);
        }

        public int hashCode() {
            String str = this.appId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.openId;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OpenAppInfo(appId=" + this.appId + ", openId=" + this.openId + DinamicTokenizer.TokenRPR;
        }

        public OpenAppInfo(@Nullable String str, @Nullable String str2) {
            this.appId = str;
            this.openId = str2;
        }

        @Nullable
        public final String getAppId() {
            return this.appId;
        }

        @Nullable
        public final String getOpenId() {
            return this.openId;
        }
    }
}
