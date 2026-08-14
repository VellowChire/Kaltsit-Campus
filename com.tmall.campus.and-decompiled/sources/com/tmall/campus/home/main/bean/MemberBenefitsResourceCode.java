package com.tmall.campus.home.main.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MemberBenefitsResourceCode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0017\u0018\u0019B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/MemberBenefitsResourceCode;", "", "moduleName", "", "memberBenefitsCode", "Lcom/tmall/campus/home/main/bean/MemberBenefitsResourceCode$MemberBenefitsCode;", "newMemberBenefitsCode", "(Ljava/lang/String;Lcom/tmall/campus/home/main/bean/MemberBenefitsResourceCode$MemberBenefitsCode;Lcom/tmall/campus/home/main/bean/MemberBenefitsResourceCode$MemberBenefitsCode;)V", "getMemberBenefitsCode", "()Lcom/tmall/campus/home/main/bean/MemberBenefitsResourceCode$MemberBenefitsCode;", "getModuleName", "()Ljava/lang/String;", "getNewMemberBenefitsCode", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "MemberBenefitsCode", "MemberBenefitsInfo", "MemberBenefitsList", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class MemberBenefitsResourceCode {

    @Nullable
    private final MemberBenefitsCode memberBenefitsCode;

    @Nullable
    private final String moduleName;

    @Nullable
    private final MemberBenefitsCode newMemberBenefitsCode;

    public static /* synthetic */ MemberBenefitsResourceCode copy$default(MemberBenefitsResourceCode memberBenefitsResourceCode, String str, MemberBenefitsCode memberBenefitsCode, MemberBenefitsCode memberBenefitsCode2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = memberBenefitsResourceCode.moduleName;
        }
        if ((i & 2) != 0) {
            memberBenefitsCode = memberBenefitsResourceCode.memberBenefitsCode;
        }
        if ((i & 4) != 0) {
            memberBenefitsCode2 = memberBenefitsResourceCode.newMemberBenefitsCode;
        }
        return memberBenefitsResourceCode.copy(str, memberBenefitsCode, memberBenefitsCode2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModuleName() {
        return this.moduleName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MemberBenefitsCode getMemberBenefitsCode() {
        return this.memberBenefitsCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MemberBenefitsCode getNewMemberBenefitsCode() {
        return this.newMemberBenefitsCode;
    }

    @NotNull
    public final MemberBenefitsResourceCode copy(@Nullable String moduleName, @JSONField(name = "membership-benefits-code") @Nullable MemberBenefitsCode memberBenefitsCode, @JSONField(name = "new-membership-benefits-code") @Nullable MemberBenefitsCode newMemberBenefitsCode) {
        return new MemberBenefitsResourceCode(moduleName, memberBenefitsCode, newMemberBenefitsCode);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemberBenefitsResourceCode)) {
            return false;
        }
        MemberBenefitsResourceCode memberBenefitsResourceCode = (MemberBenefitsResourceCode) other;
        return Intrinsics.areEqual(this.moduleName, memberBenefitsResourceCode.moduleName) && Intrinsics.areEqual(this.memberBenefitsCode, memberBenefitsResourceCode.memberBenefitsCode) && Intrinsics.areEqual(this.newMemberBenefitsCode, memberBenefitsResourceCode.newMemberBenefitsCode);
    }

    public int hashCode() {
        String str = this.moduleName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        MemberBenefitsCode memberBenefitsCode = this.memberBenefitsCode;
        int iHashCode2 = (iHashCode + (memberBenefitsCode == null ? 0 : memberBenefitsCode.hashCode())) * 31;
        MemberBenefitsCode memberBenefitsCode2 = this.newMemberBenefitsCode;
        return iHashCode2 + (memberBenefitsCode2 != null ? memberBenefitsCode2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MemberBenefitsResourceCode(moduleName=" + this.moduleName + ", memberBenefitsCode=" + this.memberBenefitsCode + ", newMemberBenefitsCode=" + this.newMemberBenefitsCode + DinamicTokenizer.TokenRPR;
    }

    public MemberBenefitsResourceCode(@Nullable String str, @JSONField(name = "membership-benefits-code") @Nullable MemberBenefitsCode memberBenefitsCode, @JSONField(name = "new-membership-benefits-code") @Nullable MemberBenefitsCode memberBenefitsCode2) {
        this.moduleName = str;
        this.memberBenefitsCode = memberBenefitsCode;
        this.newMemberBenefitsCode = memberBenefitsCode2;
    }

    @Nullable
    public final String getModuleName() {
        return this.moduleName;
    }

    @Nullable
    public final MemberBenefitsCode getMemberBenefitsCode() {
        return this.memberBenefitsCode;
    }

    @Nullable
    public final MemberBenefitsCode getNewMemberBenefitsCode() {
        return this.newMemberBenefitsCode;
    }

    /* JADX INFO: compiled from: MemberBenefitsResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/MemberBenefitsResourceCode$MemberBenefitsCode;", "", "data", "Lcom/tmall/campus/home/main/bean/MemberBenefitsResourceCode$MemberBenefitsList;", "resName", "", "(Lcom/tmall/campus/home/main/bean/MemberBenefitsResourceCode$MemberBenefitsList;Ljava/lang/String;)V", "getData", "()Lcom/tmall/campus/home/main/bean/MemberBenefitsResourceCode$MemberBenefitsList;", "getResName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class MemberBenefitsCode {

        @Nullable
        private final MemberBenefitsList data;

        @Nullable
        private final String resName;

        public static /* synthetic */ MemberBenefitsCode copy$default(MemberBenefitsCode memberBenefitsCode, MemberBenefitsList memberBenefitsList, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                memberBenefitsList = memberBenefitsCode.data;
            }
            if ((i & 2) != 0) {
                str = memberBenefitsCode.resName;
            }
            return memberBenefitsCode.copy(memberBenefitsList, str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MemberBenefitsList getData() {
            return this.data;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getResName() {
            return this.resName;
        }

        @NotNull
        public final MemberBenefitsCode copy(@Nullable MemberBenefitsList data, @Nullable String resName) {
            return new MemberBenefitsCode(data, resName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MemberBenefitsCode)) {
                return false;
            }
            MemberBenefitsCode memberBenefitsCode = (MemberBenefitsCode) other;
            return Intrinsics.areEqual(this.data, memberBenefitsCode.data) && Intrinsics.areEqual(this.resName, memberBenefitsCode.resName);
        }

        public int hashCode() {
            MemberBenefitsList memberBenefitsList = this.data;
            int iHashCode = (memberBenefitsList == null ? 0 : memberBenefitsList.hashCode()) * 31;
            String str = this.resName;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MemberBenefitsCode(data=" + this.data + ", resName=" + this.resName + DinamicTokenizer.TokenRPR;
        }

        public MemberBenefitsCode(@Nullable MemberBenefitsList memberBenefitsList, @Nullable String str) {
            this.data = memberBenefitsList;
            this.resName = str;
        }

        @Nullable
        public final MemberBenefitsList getData() {
            return this.data;
        }

        @Nullable
        public final String getResName() {
            return this.resName;
        }
    }

    /* JADX INFO: compiled from: MemberBenefitsResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/MemberBenefitsResourceCode$MemberBenefitsList;", "", "data", "", "Lcom/tmall/campus/home/main/bean/MemberBenefitsResourceCode$MemberBenefitsInfo;", "jumpUrl", "", "(Ljava/util/List;Ljava/lang/String;)V", "getData", "()Ljava/util/List;", "getJumpUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class MemberBenefitsList {

        @Nullable
        private final List<MemberBenefitsInfo> data;

        @Nullable
        private final String jumpUrl;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MemberBenefitsList copy$default(MemberBenefitsList memberBenefitsList, List list, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = memberBenefitsList.data;
            }
            if ((i & 2) != 0) {
                str = memberBenefitsList.jumpUrl;
            }
            return memberBenefitsList.copy(list, str);
        }

        @Nullable
        public final List<MemberBenefitsInfo> component1() {
            return this.data;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @NotNull
        public final MemberBenefitsList copy(@Nullable List<MemberBenefitsInfo> data, @Nullable String jumpUrl) {
            return new MemberBenefitsList(data, jumpUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MemberBenefitsList)) {
                return false;
            }
            MemberBenefitsList memberBenefitsList = (MemberBenefitsList) other;
            return Intrinsics.areEqual(this.data, memberBenefitsList.data) && Intrinsics.areEqual(this.jumpUrl, memberBenefitsList.jumpUrl);
        }

        public int hashCode() {
            List<MemberBenefitsInfo> list = this.data;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            String str = this.jumpUrl;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MemberBenefitsList(data=" + this.data + ", jumpUrl=" + this.jumpUrl + DinamicTokenizer.TokenRPR;
        }

        public MemberBenefitsList(@Nullable List<MemberBenefitsInfo> list, @Nullable String str) {
            this.data = list;
            this.jumpUrl = str;
        }

        @Nullable
        public final List<MemberBenefitsInfo> getData() {
            return this.data;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }
    }

    /* JADX INFO: compiled from: MemberBenefitsResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/MemberBenefitsResourceCode$MemberBenefitsInfo;", "", "coverUrl", "", "jumpUrl", "(Ljava/lang/String;Ljava/lang/String;)V", "getCoverUrl", "()Ljava/lang/String;", "getJumpUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class MemberBenefitsInfo {

        @Nullable
        private final String coverUrl;

        @Nullable
        private final String jumpUrl;

        public static /* synthetic */ MemberBenefitsInfo copy$default(MemberBenefitsInfo memberBenefitsInfo, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = memberBenefitsInfo.coverUrl;
            }
            if ((i & 2) != 0) {
                str2 = memberBenefitsInfo.jumpUrl;
            }
            return memberBenefitsInfo.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCoverUrl() {
            return this.coverUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @NotNull
        public final MemberBenefitsInfo copy(@Nullable String coverUrl, @Nullable String jumpUrl) {
            return new MemberBenefitsInfo(coverUrl, jumpUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MemberBenefitsInfo)) {
                return false;
            }
            MemberBenefitsInfo memberBenefitsInfo = (MemberBenefitsInfo) other;
            return Intrinsics.areEqual(this.coverUrl, memberBenefitsInfo.coverUrl) && Intrinsics.areEqual(this.jumpUrl, memberBenefitsInfo.jumpUrl);
        }

        public int hashCode() {
            String str = this.coverUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.jumpUrl;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MemberBenefitsInfo(coverUrl=" + this.coverUrl + ", jumpUrl=" + this.jumpUrl + DinamicTokenizer.TokenRPR;
        }

        public MemberBenefitsInfo(@Nullable String str, @Nullable String str2) {
            this.coverUrl = str;
            this.jumpUrl = str2;
        }

        @Nullable
        public final String getCoverUrl() {
            return this.coverUrl;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }
    }
}
