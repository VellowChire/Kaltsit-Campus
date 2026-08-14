package com.tmall.campus.p1499ui.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MemberGuideResourceCode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B\u001b\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/MemberGuideResourceCode;", "", "memberGuideCode", "Lcom/tmall/campus/ui/bean/MemberGuideResourceCode$MemberGuideCode;", "moduleName", "", "(Lcom/tmall/campus/ui/bean/MemberGuideResourceCode$MemberGuideCode;Ljava/lang/String;)V", "getMemberGuideCode", "()Lcom/tmall/campus/ui/bean/MemberGuideResourceCode$MemberGuideCode;", "getModuleName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "GuideData", "MemberGuideCode", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class MemberGuideResourceCode {

    @Nullable
    private final MemberGuideCode memberGuideCode;

    @Nullable
    private final String moduleName;

    public static /* synthetic */ MemberGuideResourceCode copy$default(MemberGuideResourceCode memberGuideResourceCode, MemberGuideCode memberGuideCode, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            memberGuideCode = memberGuideResourceCode.memberGuideCode;
        }
        if ((i & 2) != 0) {
            str = memberGuideResourceCode.moduleName;
        }
        return memberGuideResourceCode.copy(memberGuideCode, str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MemberGuideCode getMemberGuideCode() {
        return this.memberGuideCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModuleName() {
        return this.moduleName;
    }

    @NotNull
    public final MemberGuideResourceCode copy(@JSONField(name = "member-guide-code") @Nullable MemberGuideCode memberGuideCode, @Nullable String moduleName) {
        return new MemberGuideResourceCode(memberGuideCode, moduleName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemberGuideResourceCode)) {
            return false;
        }
        MemberGuideResourceCode memberGuideResourceCode = (MemberGuideResourceCode) other;
        return Intrinsics.areEqual(this.memberGuideCode, memberGuideResourceCode.memberGuideCode) && Intrinsics.areEqual(this.moduleName, memberGuideResourceCode.moduleName);
    }

    public int hashCode() {
        MemberGuideCode memberGuideCode = this.memberGuideCode;
        int iHashCode = (memberGuideCode == null ? 0 : memberGuideCode.hashCode()) * 31;
        String str = this.moduleName;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MemberGuideResourceCode(memberGuideCode=" + this.memberGuideCode + ", moduleName=" + this.moduleName + DinamicTokenizer.TokenRPR;
    }

    public MemberGuideResourceCode(@JSONField(name = "member-guide-code") @Nullable MemberGuideCode memberGuideCode, @Nullable String str) {
        this.memberGuideCode = memberGuideCode;
        this.moduleName = str;
    }

    @Nullable
    public final MemberGuideCode getMemberGuideCode() {
        return this.memberGuideCode;
    }

    @Nullable
    public final String getModuleName() {
        return this.moduleName;
    }

    /* JADX INFO: compiled from: MemberGuideResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/MemberGuideResourceCode$MemberGuideCode;", "", "data", "Lcom/tmall/campus/ui/bean/MemberGuideResourceCode$GuideData;", "resName", "", "(Lcom/tmall/campus/ui/bean/MemberGuideResourceCode$GuideData;Ljava/lang/String;)V", "getData", "()Lcom/tmall/campus/ui/bean/MemberGuideResourceCode$GuideData;", "getResName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class MemberGuideCode {

        @Nullable
        private final GuideData data;

        @Nullable
        private final String resName;

        public static /* synthetic */ MemberGuideCode copy$default(MemberGuideCode memberGuideCode, GuideData guideData, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                guideData = memberGuideCode.data;
            }
            if ((i & 2) != 0) {
                str = memberGuideCode.resName;
            }
            return memberGuideCode.copy(guideData, str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GuideData getData() {
            return this.data;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getResName() {
            return this.resName;
        }

        @NotNull
        public final MemberGuideCode copy(@Nullable GuideData data, @Nullable String resName) {
            return new MemberGuideCode(data, resName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MemberGuideCode)) {
                return false;
            }
            MemberGuideCode memberGuideCode = (MemberGuideCode) other;
            return Intrinsics.areEqual(this.data, memberGuideCode.data) && Intrinsics.areEqual(this.resName, memberGuideCode.resName);
        }

        public int hashCode() {
            GuideData guideData = this.data;
            int iHashCode = (guideData == null ? 0 : guideData.hashCode()) * 31;
            String str = this.resName;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MemberGuideCode(data=" + this.data + ", resName=" + this.resName + DinamicTokenizer.TokenRPR;
        }

        public MemberGuideCode(@Nullable GuideData guideData, @Nullable String str) {
            this.data = guideData;
            this.resName = str;
        }

        @Nullable
        public final GuideData getData() {
            return this.data;
        }

        @Nullable
        public final String getResName() {
            return this.resName;
        }
    }

    /* JADX INFO: compiled from: MemberGuideResourceCode.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/MemberGuideResourceCode$GuideData;", "", "width", "", "iconUrl", "jumpUrl", "height", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHeight", "()Ljava/lang/String;", "getIconUrl", "getJumpUrl", "getWidth", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class GuideData {

        @Nullable
        private final String height;

        @Nullable
        private final String iconUrl;

        @Nullable
        private final String jumpUrl;

        @Nullable
        private final String width;

        public static /* synthetic */ GuideData copy$default(GuideData guideData, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = guideData.width;
            }
            if ((i & 2) != 0) {
                str2 = guideData.iconUrl;
            }
            if ((i & 4) != 0) {
                str3 = guideData.jumpUrl;
            }
            if ((i & 8) != 0) {
                str4 = guideData.height;
            }
            return guideData.copy(str, str2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getWidth() {
            return this.width;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getIconUrl() {
            return this.iconUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getHeight() {
            return this.height;
        }

        @NotNull
        public final GuideData copy(@Nullable String width, @Nullable String iconUrl, @Nullable String jumpUrl, @Nullable String height) {
            return new GuideData(width, iconUrl, jumpUrl, height);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GuideData)) {
                return false;
            }
            GuideData guideData = (GuideData) other;
            return Intrinsics.areEqual(this.width, guideData.width) && Intrinsics.areEqual(this.iconUrl, guideData.iconUrl) && Intrinsics.areEqual(this.jumpUrl, guideData.jumpUrl) && Intrinsics.areEqual(this.height, guideData.height);
        }

        public int hashCode() {
            String str = this.width;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.iconUrl;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.jumpUrl;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.height;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "GuideData(width=" + this.width + ", iconUrl=" + this.iconUrl + ", jumpUrl=" + this.jumpUrl + ", height=" + this.height + DinamicTokenizer.TokenRPR;
        }

        public GuideData(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.width = str;
            this.iconUrl = str2;
            this.jumpUrl = str3;
            this.height = str4;
        }

        @Nullable
        public final String getWidth() {
            return this.width;
        }

        @Nullable
        public final String getIconUrl() {
            return this.iconUrl;
        }

        @Nullable
        public final String getJumpUrl() {
            return this.jumpUrl;
        }

        @Nullable
        public final String getHeight() {
            return this.height;
        }
    }
}
