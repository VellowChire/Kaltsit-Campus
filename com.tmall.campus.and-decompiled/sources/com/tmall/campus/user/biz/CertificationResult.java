package com.tmall.campus.user.biz;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CertificationResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001dB-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J>\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000f\u0010\n¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/user/biz/CertificationResult;", "Ljava/io/Serializable;", "bootstrapAuthentication", "", "studentAuthPass", "taobaoAuthPass", "certificationInfo", "Lcom/tmall/campus/user/biz/CertificationResult$CertificationCampus;", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/tmall/campus/user/biz/CertificationResult$CertificationCampus;)V", "getBootstrapAuthentication", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCertificationInfo", "()Lcom/tmall/campus/user/biz/CertificationResult$CertificationCampus;", "getStudentAuthPass", "getTaobaoAuthPass", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/tmall/campus/user/biz/CertificationResult$CertificationCampus;)Lcom/tmall/campus/user/biz/CertificationResult;", "equals", "other", "", "hashCode", "", AtomString.ATOM_toString, "", "CertificationCampus", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CertificationResult implements Serializable {

    @Nullable
    private final Boolean bootstrapAuthentication;

    @Nullable
    private final CertificationCampus certificationInfo;

    @Nullable
    private final Boolean studentAuthPass;

    @Nullable
    private final Boolean taobaoAuthPass;

    public static /* synthetic */ CertificationResult copy$default(CertificationResult certificationResult, Boolean bool, Boolean bool2, Boolean bool3, CertificationCampus certificationCampus, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = certificationResult.bootstrapAuthentication;
        }
        if ((i & 2) != 0) {
            bool2 = certificationResult.studentAuthPass;
        }
        if ((i & 4) != 0) {
            bool3 = certificationResult.taobaoAuthPass;
        }
        if ((i & 8) != 0) {
            certificationCampus = certificationResult.certificationInfo;
        }
        return certificationResult.copy(bool, bool2, bool3, certificationCampus);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getBootstrapAuthentication() {
        return this.bootstrapAuthentication;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getStudentAuthPass() {
        return this.studentAuthPass;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getTaobaoAuthPass() {
        return this.taobaoAuthPass;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CertificationCampus getCertificationInfo() {
        return this.certificationInfo;
    }

    @NotNull
    public final CertificationResult copy(@Nullable Boolean bootstrapAuthentication, @Nullable Boolean studentAuthPass, @Nullable Boolean taobaoAuthPass, @Nullable CertificationCampus certificationInfo) {
        return new CertificationResult(bootstrapAuthentication, studentAuthPass, taobaoAuthPass, certificationInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CertificationResult)) {
            return false;
        }
        CertificationResult certificationResult = (CertificationResult) other;
        return Intrinsics.areEqual(this.bootstrapAuthentication, certificationResult.bootstrapAuthentication) && Intrinsics.areEqual(this.studentAuthPass, certificationResult.studentAuthPass) && Intrinsics.areEqual(this.taobaoAuthPass, certificationResult.taobaoAuthPass) && Intrinsics.areEqual(this.certificationInfo, certificationResult.certificationInfo);
    }

    public int hashCode() {
        Boolean bool = this.bootstrapAuthentication;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.studentAuthPass;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.taobaoAuthPass;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        CertificationCampus certificationCampus = this.certificationInfo;
        return iHashCode3 + (certificationCampus != null ? certificationCampus.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CertificationResult(bootstrapAuthentication=" + this.bootstrapAuthentication + ", studentAuthPass=" + this.studentAuthPass + ", taobaoAuthPass=" + this.taobaoAuthPass + ", certificationInfo=" + this.certificationInfo + DinamicTokenizer.TokenRPR;
    }

    public CertificationResult(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable CertificationCampus certificationCampus) {
        this.bootstrapAuthentication = bool;
        this.studentAuthPass = bool2;
        this.taobaoAuthPass = bool3;
        this.certificationInfo = certificationCampus;
    }

    @Nullable
    public final Boolean getBootstrapAuthentication() {
        return this.bootstrapAuthentication;
    }

    @Nullable
    public final Boolean getStudentAuthPass() {
        return this.studentAuthPass;
    }

    @Nullable
    public final Boolean getTaobaoAuthPass() {
        return this.taobaoAuthPass;
    }

    @Nullable
    public final CertificationCampus getCertificationInfo() {
        return this.certificationInfo;
    }

    /* JADX INFO: compiled from: CertificationResult.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/user/biz/CertificationResult$CertificationCampus;", "Ljava/io/Serializable;", "campusId", "", "campusName", "", "(Ljava/lang/Integer;Ljava/lang/String;)V", "getCampusId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCampusName", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/tmall/campus/user/biz/CertificationResult$CertificationCampus;", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CertificationCampus implements Serializable {

        @Nullable
        private final Integer campusId;

        @Nullable
        private final String campusName;

        public static /* synthetic */ CertificationCampus copy$default(CertificationCampus certificationCampus, Integer num, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                num = certificationCampus.campusId;
            }
            if ((i & 2) != 0) {
                str = certificationCampus.campusName;
            }
            return certificationCampus.copy(num, str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getCampusId() {
            return this.campusId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCampusName() {
            return this.campusName;
        }

        @NotNull
        public final CertificationCampus copy(@Nullable Integer campusId, @Nullable String campusName) {
            return new CertificationCampus(campusId, campusName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CertificationCampus)) {
                return false;
            }
            CertificationCampus certificationCampus = (CertificationCampus) other;
            return Intrinsics.areEqual(this.campusId, certificationCampus.campusId) && Intrinsics.areEqual(this.campusName, certificationCampus.campusName);
        }

        public int hashCode() {
            Integer num = this.campusId;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.campusName;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CertificationCampus(campusId=" + this.campusId + ", campusName=" + this.campusName + DinamicTokenizer.TokenRPR;
        }

        public CertificationCampus(@Nullable Integer num, @Nullable String str) {
            this.campusId = num;
            this.campusName = str;
        }

        @Nullable
        public final Integer getCampusId() {
            return this.campusId;
        }

        @Nullable
        public final String getCampusName() {
            return this.campusName;
        }
    }
}
