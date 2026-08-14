package com.tmall.campus.profile.bean;

import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfileFrameworkInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\u0006#$%&'(BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005¢\u0006\u0002\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005HÆ\u0003JQ\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\fHÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006)"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo;", "", "module", "Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo$ModuleInfo;", "tools", "", "Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo$ToolInfo;", "banner", "Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo$BannerResource;", "memberBenefit", "Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo$MemberResource;", "moduleSorts", "", "(Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo$ModuleInfo;Ljava/util/List;Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo$BannerResource;Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo$MemberResource;Ljava/util/List;)V", "getBanner", "()Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo$BannerResource;", "getMemberBenefit", "()Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo$MemberResource;", "getModule", "()Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo$ModuleInfo;", "getModuleSorts", "()Ljava/util/List;", "getTools", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "BannerInfo", "BannerResource", "MemberBenefit", "MemberResource", "ModuleInfo", "ToolInfo", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ProfileFrameworkInfo {

    @Nullable
    private final BannerResource banner;

    @Nullable
    private final MemberResource memberBenefit;

    @Nullable
    private final ModuleInfo module;

    @Nullable
    private final List<String> moduleSorts;

    @Nullable
    private final List<ToolInfo> tools;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProfileFrameworkInfo copy$default(ProfileFrameworkInfo profileFrameworkInfo, ModuleInfo moduleInfo, List list, BannerResource bannerResource, MemberResource memberResource, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            moduleInfo = profileFrameworkInfo.module;
        }
        if ((i & 2) != 0) {
            list = profileFrameworkInfo.tools;
        }
        List list3 = list;
        if ((i & 4) != 0) {
            bannerResource = profileFrameworkInfo.banner;
        }
        BannerResource bannerResource2 = bannerResource;
        if ((i & 8) != 0) {
            memberResource = profileFrameworkInfo.memberBenefit;
        }
        MemberResource memberResource2 = memberResource;
        if ((i & 16) != 0) {
            list2 = profileFrameworkInfo.moduleSorts;
        }
        return profileFrameworkInfo.copy(moduleInfo, list3, bannerResource2, memberResource2, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ModuleInfo getModule() {
        return this.module;
    }

    @Nullable
    public final List<ToolInfo> component2() {
        return this.tools;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BannerResource getBanner() {
        return this.banner;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MemberResource getMemberBenefit() {
        return this.memberBenefit;
    }

    @Nullable
    public final List<String> component5() {
        return this.moduleSorts;
    }

    @NotNull
    public final ProfileFrameworkInfo copy(@Nullable ModuleInfo module, @Nullable List<ToolInfo> tools, @Nullable BannerResource banner, @Nullable MemberResource memberBenefit, @Nullable List<String> moduleSorts) {
        return new ProfileFrameworkInfo(module, tools, banner, memberBenefit, moduleSorts);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileFrameworkInfo)) {
            return false;
        }
        ProfileFrameworkInfo profileFrameworkInfo = (ProfileFrameworkInfo) other;
        return Intrinsics.areEqual(this.module, profileFrameworkInfo.module) && Intrinsics.areEqual(this.tools, profileFrameworkInfo.tools) && Intrinsics.areEqual(this.banner, profileFrameworkInfo.banner) && Intrinsics.areEqual(this.memberBenefit, profileFrameworkInfo.memberBenefit) && Intrinsics.areEqual(this.moduleSorts, profileFrameworkInfo.moduleSorts);
    }

    public int hashCode() {
        ModuleInfo moduleInfo = this.module;
        int iHashCode = (moduleInfo == null ? 0 : moduleInfo.hashCode()) * 31;
        List<ToolInfo> list = this.tools;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        BannerResource bannerResource = this.banner;
        int iHashCode3 = (iHashCode2 + (bannerResource == null ? 0 : bannerResource.hashCode())) * 31;
        MemberResource memberResource = this.memberBenefit;
        int iHashCode4 = (iHashCode3 + (memberResource == null ? 0 : memberResource.hashCode())) * 31;
        List<String> list2 = this.moduleSorts;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProfileFrameworkInfo(module=" + this.module + ", tools=" + this.tools + ", banner=" + this.banner + ", memberBenefit=" + this.memberBenefit + ", moduleSorts=" + this.moduleSorts + DinamicTokenizer.TokenRPR;
    }

    public ProfileFrameworkInfo(@Nullable ModuleInfo moduleInfo, @Nullable List<ToolInfo> list, @Nullable BannerResource bannerResource, @Nullable MemberResource memberResource, @Nullable List<String> list2) {
        this.module = moduleInfo;
        this.tools = list;
        this.banner = bannerResource;
        this.memberBenefit = memberResource;
        this.moduleSorts = list2;
    }

    @Nullable
    public final ModuleInfo getModule() {
        return this.module;
    }

    @Nullable
    public final List<ToolInfo> getTools() {
        return this.tools;
    }

    @Nullable
    public final BannerResource getBanner() {
        return this.banner;
    }

    @Nullable
    public final MemberResource getMemberBenefit() {
        return this.memberBenefit;
    }

    @Nullable
    public final List<String> getModuleSorts() {
        return this.moduleSorts;
    }

    /* JADX INFO: compiled from: ProfileFrameworkInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo$ModuleInfo;", "", "title", "", "functions", "", "Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo$ToolInfo;", "(Ljava/lang/String;Ljava/util/List;)V", "getFunctions", "()Ljava/util/List;", "getTitle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ModuleInfo {

        @Nullable
        private final List<ToolInfo> functions;

        @Nullable
        private final String title;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ModuleInfo copy$default(ModuleInfo moduleInfo, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = moduleInfo.title;
            }
            if ((i & 2) != 0) {
                list = moduleInfo.functions;
            }
            return moduleInfo.copy(str, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final List<ToolInfo> component2() {
            return this.functions;
        }

        @NotNull
        public final ModuleInfo copy(@Nullable String title, @Nullable List<ToolInfo> functions) {
            return new ModuleInfo(title, functions);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModuleInfo)) {
                return false;
            }
            ModuleInfo moduleInfo = (ModuleInfo) other;
            return Intrinsics.areEqual(this.title, moduleInfo.title) && Intrinsics.areEqual(this.functions, moduleInfo.functions);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<ToolInfo> list = this.functions;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ModuleInfo(title=" + this.title + ", functions=" + this.functions + DinamicTokenizer.TokenRPR;
        }

        public ModuleInfo(@Nullable String str, @Nullable List<ToolInfo> list) {
            this.title = str;
            this.functions = list;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final List<ToolInfo> getFunctions() {
            return this.functions;
        }
    }

    /* JADX INFO: compiled from: ProfileFrameworkInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\n\"\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\n¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo$ToolInfo;", "", "title", "", RemoteMessageConst.Notification.ICON, "subTitle", "jumpUrl", "badge", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBadge", "()Ljava/lang/String;", "getIcon", "setIcon", "(Ljava/lang/String;)V", "getJumpUrl", "getSubTitle", "getTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ToolInfo {

        @Nullable
        private final String badge;

        @Nullable
        private String icon;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final String subTitle;

        @Nullable
        private final String title;

        public static /* synthetic */ ToolInfo copy$default(ToolInfo toolInfo, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = toolInfo.title;
            }
            if ((i & 2) != 0) {
                str2 = toolInfo.icon;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = toolInfo.subTitle;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = toolInfo.jumpUrl;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = toolInfo.badge;
            }
            return toolInfo.copy(str, str6, str7, str8, str5);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSubTitle() {
            return this.subTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getBadge() {
            return this.badge;
        }

        @NotNull
        public final ToolInfo copy(@Nullable String title, @Nullable String icon, @Nullable String subTitle, @Nullable String jumpUrl, @Nullable String badge) {
            return new ToolInfo(title, icon, subTitle, jumpUrl, badge);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToolInfo)) {
                return false;
            }
            ToolInfo toolInfo = (ToolInfo) other;
            return Intrinsics.areEqual(this.title, toolInfo.title) && Intrinsics.areEqual(this.icon, toolInfo.icon) && Intrinsics.areEqual(this.subTitle, toolInfo.subTitle) && Intrinsics.areEqual(this.jumpUrl, toolInfo.jumpUrl) && Intrinsics.areEqual(this.badge, toolInfo.badge);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.icon;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.subTitle;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.jumpUrl;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.badge;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ToolInfo(title=" + this.title + ", icon=" + this.icon + ", subTitle=" + this.subTitle + ", jumpUrl=" + this.jumpUrl + ", badge=" + this.badge + DinamicTokenizer.TokenRPR;
        }

        public ToolInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.title = str;
            this.icon = str2;
            this.subTitle = str3;
            this.jumpUrl = str4;
            this.badge = str5;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        public final void setIcon(@Nullable String str) {
            this.icon = str;
        }

        @Nullable
        public final String getSubTitle() {
            return this.subTitle;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final String getBadge() {
            return this.badge;
        }
    }

    /* JADX INFO: compiled from: ProfileFrameworkInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J8\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo$BannerResource;", "", "carousel", "", "carouselTime", "", "list", "", "Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo$BannerInfo;", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;)V", "getCarousel", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCarouselTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getList", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/util/List;)Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo$BannerResource;", "equals", "other", "hashCode", AtomString.ATOM_toString, "", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class BannerResource {

        @Nullable
        private final Boolean carousel;

        @Nullable
        private final Integer carouselTime;

        @Nullable
        private final List<BannerInfo> list;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BannerResource copy$default(BannerResource bannerResource, Boolean bool, Integer num, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = bannerResource.carousel;
            }
            if ((i & 2) != 0) {
                num = bannerResource.carouselTime;
            }
            if ((i & 4) != 0) {
                list = bannerResource.list;
            }
            return bannerResource.copy(bool, num, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getCarousel() {
            return this.carousel;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getCarouselTime() {
            return this.carouselTime;
        }

        @Nullable
        public final List<BannerInfo> component3() {
            return this.list;
        }

        @NotNull
        public final BannerResource copy(@Nullable Boolean carousel, @Nullable Integer carouselTime, @Nullable List<BannerInfo> list) {
            return new BannerResource(carousel, carouselTime, list);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BannerResource)) {
                return false;
            }
            BannerResource bannerResource = (BannerResource) other;
            return Intrinsics.areEqual(this.carousel, bannerResource.carousel) && Intrinsics.areEqual(this.carouselTime, bannerResource.carouselTime) && Intrinsics.areEqual(this.list, bannerResource.list);
        }

        public int hashCode() {
            Boolean bool = this.carousel;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Integer num = this.carouselTime;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            List<BannerInfo> list = this.list;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BannerResource(carousel=" + this.carousel + ", carouselTime=" + this.carouselTime + ", list=" + this.list + DinamicTokenizer.TokenRPR;
        }

        public BannerResource(@Nullable Boolean bool, @Nullable Integer num, @Nullable List<BannerInfo> list) {
            this.carousel = bool;
            this.carouselTime = num;
            this.list = list;
        }

        @Nullable
        public final Boolean getCarousel() {
            return this.carousel;
        }

        @Nullable
        public final Integer getCarouselTime() {
            return this.carouselTime;
        }

        @Nullable
        public final List<BannerInfo> getList() {
            return this.list;
        }
    }

    /* JADX INFO: compiled from: ProfileFrameworkInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo$BannerInfo;", "", "imgUrl", "", "jumpUrl", "(Ljava/lang/String;Ljava/lang/String;)V", "getImgUrl", "()Ljava/lang/String;", "getJumpUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class BannerInfo {

        @Nullable
        private final String imgUrl;

        @Nullable
        private final String jumpUrl;

        public static /* synthetic */ BannerInfo copy$default(BannerInfo bannerInfo, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bannerInfo.imgUrl;
            }
            if ((i & 2) != 0) {
                str2 = bannerInfo.jumpUrl;
            }
            return bannerInfo.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getImgUrl() {
            return this.imgUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @NotNull
        public final BannerInfo copy(@Nullable String imgUrl, @Nullable String jumpUrl) {
            return new BannerInfo(imgUrl, jumpUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BannerInfo)) {
                return false;
            }
            BannerInfo bannerInfo = (BannerInfo) other;
            return Intrinsics.areEqual(this.imgUrl, bannerInfo.imgUrl) && Intrinsics.areEqual(this.jumpUrl, bannerInfo.jumpUrl);
        }

        public int hashCode() {
            String str = this.imgUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.jumpUrl;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BannerInfo(imgUrl=" + this.imgUrl + ", jumpUrl=" + this.jumpUrl + DinamicTokenizer.TokenRPR;
        }

        public BannerInfo(@Nullable String str, @Nullable String str2) {
            this.imgUrl = str;
            this.jumpUrl = str2;
        }

        @Nullable
        public final String getImgUrl() {
            return this.imgUrl;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }
    }

    /* JADX INFO: compiled from: ProfileFrameworkInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JM\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001b\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo$MemberResource;", "", "saveMoney", "", "jumpUrl", "saveMoneyJumpUrl", "functions", "", "Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo$MemberBenefit;", "studentCheckStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getFunctions", "()Ljava/util/List;", "getJumpUrl", "()Ljava/lang/String;", "getSaveMoney", "getSaveMoneyJumpUrl", "getStudentCheckStatus", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class MemberResource {

        @Nullable
        private final List<MemberBenefit> functions;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final String saveMoney;

        @Nullable
        private final String saveMoneyJumpUrl;

        @Nullable
        private final String studentCheckStatus;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MemberResource copy$default(MemberResource memberResource, String str, String str2, String str3, List list, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = memberResource.saveMoney;
            }
            if ((i & 2) != 0) {
                str2 = memberResource.jumpUrl;
            }
            String str5 = str2;
            if ((i & 4) != 0) {
                str3 = memberResource.saveMoneyJumpUrl;
            }
            String str6 = str3;
            if ((i & 8) != 0) {
                list = memberResource.functions;
            }
            List list2 = list;
            if ((i & 16) != 0) {
                str4 = memberResource.studentCheckStatus;
            }
            return memberResource.copy(str, str5, str6, list2, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSaveMoney() {
            return this.saveMoney;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSaveMoneyJumpUrl() {
            return this.saveMoneyJumpUrl;
        }

        @Nullable
        public final List<MemberBenefit> component4() {
            return this.functions;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getStudentCheckStatus() {
            return this.studentCheckStatus;
        }

        @NotNull
        public final MemberResource copy(@Nullable String saveMoney, @Nullable String jumpUrl, @Nullable String saveMoneyJumpUrl, @Nullable List<MemberBenefit> functions, @Nullable String studentCheckStatus) {
            return new MemberResource(saveMoney, jumpUrl, saveMoneyJumpUrl, functions, studentCheckStatus);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MemberResource)) {
                return false;
            }
            MemberResource memberResource = (MemberResource) other;
            return Intrinsics.areEqual(this.saveMoney, memberResource.saveMoney) && Intrinsics.areEqual(this.jumpUrl, memberResource.jumpUrl) && Intrinsics.areEqual(this.saveMoneyJumpUrl, memberResource.saveMoneyJumpUrl) && Intrinsics.areEqual(this.functions, memberResource.functions) && Intrinsics.areEqual(this.studentCheckStatus, memberResource.studentCheckStatus);
        }

        public int hashCode() {
            String str = this.saveMoney;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.jumpUrl;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.saveMoneyJumpUrl;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            List<MemberBenefit> list = this.functions;
            int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
            String str4 = this.studentCheckStatus;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MemberResource(saveMoney=" + this.saveMoney + ", jumpUrl=" + this.jumpUrl + ", saveMoneyJumpUrl=" + this.saveMoneyJumpUrl + ", functions=" + this.functions + ", studentCheckStatus=" + this.studentCheckStatus + DinamicTokenizer.TokenRPR;
        }

        public MemberResource(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<MemberBenefit> list, @Nullable String str4) {
            this.saveMoney = str;
            this.jumpUrl = str2;
            this.saveMoneyJumpUrl = str3;
            this.functions = list;
            this.studentCheckStatus = str4;
        }

        @Nullable
        public final String getSaveMoney() {
            return this.saveMoney;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final String getSaveMoneyJumpUrl() {
            return this.saveMoneyJumpUrl;
        }

        @Nullable
        public final List<MemberBenefit> getFunctions() {
            return this.functions;
        }

        @Nullable
        public final String getStudentCheckStatus() {
            return this.studentCheckStatus;
        }
    }

    /* JADX INFO: compiled from: ProfileFrameworkInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo$MemberBenefit;", "", RemoteMessageConst.Notification.ICON, "", "jumpUrl", "title", "tip", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIcon", "()Ljava/lang/String;", "getJumpUrl", "getTip", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class MemberBenefit {

        @Nullable
        private final String icon;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final String tip;

        @Nullable
        private final String title;

        public static /* synthetic */ MemberBenefit copy$default(MemberBenefit memberBenefit, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = memberBenefit.icon;
            }
            if ((i & 2) != 0) {
                str2 = memberBenefit.jumpUrl;
            }
            if ((i & 4) != 0) {
                str3 = memberBenefit.title;
            }
            if ((i & 8) != 0) {
                str4 = memberBenefit.tip;
            }
            return memberBenefit.copy(str, str2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTip() {
            return this.tip;
        }

        @NotNull
        public final MemberBenefit copy(@Nullable String icon, @Nullable String jumpUrl, @Nullable String title, @Nullable String tip) {
            return new MemberBenefit(icon, jumpUrl, title, tip);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MemberBenefit)) {
                return false;
            }
            MemberBenefit memberBenefit = (MemberBenefit) other;
            return Intrinsics.areEqual(this.icon, memberBenefit.icon) && Intrinsics.areEqual(this.jumpUrl, memberBenefit.jumpUrl) && Intrinsics.areEqual(this.title, memberBenefit.title) && Intrinsics.areEqual(this.tip, memberBenefit.tip);
        }

        public int hashCode() {
            String str = this.icon;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.jumpUrl;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.title;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.tip;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MemberBenefit(icon=" + this.icon + ", jumpUrl=" + this.jumpUrl + ", title=" + this.title + ", tip=" + this.tip + DinamicTokenizer.TokenRPR;
        }

        public MemberBenefit(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.icon = str;
            this.jumpUrl = str2;
            this.title = str3;
            this.tip = str4;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTip() {
            return this.tip;
        }
    }
}
