package com.tmall.campus.fileuploader;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: STSTokenInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/fileuploader/STSTokenInfo;", "", "bucketName", "", "durationSeconds", ProtocolConst.KEY_ENDPOINT, "securityToken", "stsAccessKeyId", "stsAccessKeySecret", "dir", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBucketName", "()Ljava/lang/String;", "getDir", "getDurationSeconds", "getEndpoint", "getSecurityToken", "getStsAccessKeyId", "getStsAccessKeySecret", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_fileuploader_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class STSTokenInfo {

    @Nullable
    private final String bucketName;

    @Nullable
    private final String dir;

    @Nullable
    private final String durationSeconds;

    @Nullable
    private final String endpoint;

    @Nullable
    private final String securityToken;

    @Nullable
    private final String stsAccessKeyId;

    @Nullable
    private final String stsAccessKeySecret;

    public static /* synthetic */ STSTokenInfo copy$default(STSTokenInfo sTSTokenInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sTSTokenInfo.bucketName;
        }
        if ((i & 2) != 0) {
            str2 = sTSTokenInfo.durationSeconds;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = sTSTokenInfo.endpoint;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            str4 = sTSTokenInfo.securityToken;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = sTSTokenInfo.stsAccessKeyId;
        }
        String str11 = str5;
        if ((i & 32) != 0) {
            str6 = sTSTokenInfo.stsAccessKeySecret;
        }
        String str12 = str6;
        if ((i & 64) != 0) {
            str7 = sTSTokenInfo.dir;
        }
        return sTSTokenInfo.copy(str, str8, str9, str10, str11, str12, str7);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBucketName() {
        return this.bucketName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDurationSeconds() {
        return this.durationSeconds;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEndpoint() {
        return this.endpoint;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSecurityToken() {
        return this.securityToken;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStsAccessKeyId() {
        return this.stsAccessKeyId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStsAccessKeySecret() {
        return this.stsAccessKeySecret;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDir() {
        return this.dir;
    }

    @NotNull
    public final STSTokenInfo copy(@Nullable String bucketName, @Nullable String durationSeconds, @Nullable String endpoint, @Nullable String securityToken, @Nullable String stsAccessKeyId, @Nullable String stsAccessKeySecret, @Nullable String dir) {
        return new STSTokenInfo(bucketName, durationSeconds, endpoint, securityToken, stsAccessKeyId, stsAccessKeySecret, dir);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof STSTokenInfo)) {
            return false;
        }
        STSTokenInfo sTSTokenInfo = (STSTokenInfo) other;
        return Intrinsics.areEqual(this.bucketName, sTSTokenInfo.bucketName) && Intrinsics.areEqual(this.durationSeconds, sTSTokenInfo.durationSeconds) && Intrinsics.areEqual(this.endpoint, sTSTokenInfo.endpoint) && Intrinsics.areEqual(this.securityToken, sTSTokenInfo.securityToken) && Intrinsics.areEqual(this.stsAccessKeyId, sTSTokenInfo.stsAccessKeyId) && Intrinsics.areEqual(this.stsAccessKeySecret, sTSTokenInfo.stsAccessKeySecret) && Intrinsics.areEqual(this.dir, sTSTokenInfo.dir);
    }

    public int hashCode() {
        String str = this.bucketName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.durationSeconds;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.endpoint;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.securityToken;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.stsAccessKeyId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.stsAccessKeySecret;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.dir;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "STSTokenInfo(bucketName=" + this.bucketName + ", durationSeconds=" + this.durationSeconds + ", endpoint=" + this.endpoint + ", securityToken=" + this.securityToken + ", stsAccessKeyId=" + this.stsAccessKeyId + ", stsAccessKeySecret=" + this.stsAccessKeySecret + ", dir=" + this.dir + DinamicTokenizer.TokenRPR;
    }

    public STSTokenInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this.bucketName = str;
        this.durationSeconds = str2;
        this.endpoint = str3;
        this.securityToken = str4;
        this.stsAccessKeyId = str5;
        this.stsAccessKeySecret = str6;
        this.dir = str7;
    }

    @Nullable
    public final String getBucketName() {
        return this.bucketName;
    }

    @Nullable
    public final String getDurationSeconds() {
        return this.durationSeconds;
    }

    @Nullable
    public final String getEndpoint() {
        return this.endpoint;
    }

    @Nullable
    public final String getSecurityToken() {
        return this.securityToken;
    }

    @Nullable
    public final String getStsAccessKeyId() {
        return this.stsAccessKeyId;
    }

    @Nullable
    public final String getStsAccessKeySecret() {
        return this.stsAccessKeySecret;
    }

    @Nullable
    public final String getDir() {
        return this.dir;
    }
}
