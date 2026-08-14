package com.tmall.campus.launcher.provider;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GrandPromotionData.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0015\u0016B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/launcher/provider/GrandPromotionData;", "", "memberCode", "Lcom/tmall/campus/launcher/provider/GrandPromotionData$MemberCode;", "scan", "Lcom/tmall/campus/launcher/provider/GrandPromotionData$Scan;", "(Lcom/tmall/campus/launcher/provider/GrandPromotionData$MemberCode;Lcom/tmall/campus/launcher/provider/GrandPromotionData$Scan;)V", "getMemberCode", "()Lcom/tmall/campus/launcher/provider/GrandPromotionData$MemberCode;", "getScan", "()Lcom/tmall/campus/launcher/provider/GrandPromotionData$Scan;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "MemberCode", "Scan", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class GrandPromotionData {

    @Nullable
    private final MemberCode memberCode;

    @Nullable
    private final Scan scan;

    public static /* synthetic */ GrandPromotionData copy$default(GrandPromotionData grandPromotionData, MemberCode memberCode, Scan scan, int i, Object obj) {
        if ((i & 1) != 0) {
            memberCode = grandPromotionData.memberCode;
        }
        if ((i & 2) != 0) {
            scan = grandPromotionData.scan;
        }
        return grandPromotionData.copy(memberCode, scan);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MemberCode getMemberCode() {
        return this.memberCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Scan getScan() {
        return this.scan;
    }

    @NotNull
    public final GrandPromotionData copy(@Nullable MemberCode memberCode, @Nullable Scan scan) {
        return new GrandPromotionData(memberCode, scan);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrandPromotionData)) {
            return false;
        }
        GrandPromotionData grandPromotionData = (GrandPromotionData) other;
        return Intrinsics.areEqual(this.memberCode, grandPromotionData.memberCode) && Intrinsics.areEqual(this.scan, grandPromotionData.scan);
    }

    public int hashCode() {
        MemberCode memberCode = this.memberCode;
        int iHashCode = (memberCode == null ? 0 : memberCode.hashCode()) * 31;
        Scan scan = this.scan;
        return iHashCode + (scan != null ? scan.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GrandPromotionData(memberCode=" + this.memberCode + ", scan=" + this.scan + DinamicTokenizer.TokenRPR;
    }

    public GrandPromotionData(@Nullable MemberCode memberCode, @Nullable Scan scan) {
        this.memberCode = memberCode;
        this.scan = scan;
    }

    @Nullable
    public final MemberCode getMemberCode() {
        return this.memberCode;
    }

    @Nullable
    public final Scan getScan() {
        return this.scan;
    }

    /* JADX INFO: compiled from: GrandPromotionData.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/launcher/provider/GrandPromotionData$MemberCode;", "", "picUrl", "", "(Ljava/lang/String;)V", "getPicUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class MemberCode {

        @Nullable
        private final String picUrl;

        public static /* synthetic */ MemberCode copy$default(MemberCode memberCode, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = memberCode.picUrl;
            }
            return memberCode.copy(str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPicUrl() {
            return this.picUrl;
        }

        @NotNull
        public final MemberCode copy(@Nullable String picUrl) {
            return new MemberCode(picUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MemberCode) && Intrinsics.areEqual(this.picUrl, ((MemberCode) other).picUrl);
        }

        public int hashCode() {
            String str = this.picUrl;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "MemberCode(picUrl=" + this.picUrl + DinamicTokenizer.TokenRPR;
        }

        public MemberCode(@Nullable String str) {
            this.picUrl = str;
        }

        @Nullable
        public final String getPicUrl() {
            return this.picUrl;
        }
    }

    /* JADX INFO: compiled from: GrandPromotionData.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/launcher/provider/GrandPromotionData$Scan;", "", "linkUrl", "", "picUrl", "(Ljava/lang/String;Ljava/lang/String;)V", "getLinkUrl", "()Ljava/lang/String;", "getPicUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class Scan {

        @Nullable
        private final String linkUrl;

        @Nullable
        private final String picUrl;

        public static /* synthetic */ Scan copy$default(Scan scan, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = scan.linkUrl;
            }
            if ((i & 2) != 0) {
                str2 = scan.picUrl;
            }
            return scan.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLinkUrl() {
            return this.linkUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPicUrl() {
            return this.picUrl;
        }

        @NotNull
        public final Scan copy(@Nullable String linkUrl, @Nullable String picUrl) {
            return new Scan(linkUrl, picUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Scan)) {
                return false;
            }
            Scan scan = (Scan) other;
            return Intrinsics.areEqual(this.linkUrl, scan.linkUrl) && Intrinsics.areEqual(this.picUrl, scan.picUrl);
        }

        public int hashCode() {
            String str = this.linkUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.picUrl;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Scan(linkUrl=" + this.linkUrl + ", picUrl=" + this.picUrl + DinamicTokenizer.TokenRPR;
        }

        public Scan(@Nullable String str, @Nullable String str2) {
            this.linkUrl = str;
            this.picUrl = str2;
        }

        @Nullable
        public final String getLinkUrl() {
            return this.linkUrl;
        }

        @Nullable
        public final String getPicUrl() {
            return this.picUrl;
        }
    }
}
