package com.tmall.campus.receiveshare.api;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PrintBean.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/receiveshare/api/OssTokenData;", "", "dir", "", "expire", "host", "ossAccessKeyId", "policy", ProtocolConst.KEY_SIGNATURE, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDir", "()Ljava/lang/String;", "getExpire", "getHost", "getOssAccessKeyId", "getPolicy", "getSignature", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_receiveshare_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class OssTokenData {

    @Nullable
    private final String dir;

    @Nullable
    private final String expire;

    @Nullable
    private final String host;

    @Nullable
    private final String ossAccessKeyId;

    @Nullable
    private final String policy;

    @Nullable
    private final String signature;

    public static /* synthetic */ OssTokenData copy$default(OssTokenData ossTokenData, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ossTokenData.dir;
        }
        if ((i & 2) != 0) {
            str2 = ossTokenData.expire;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = ossTokenData.host;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = ossTokenData.ossAccessKeyId;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = ossTokenData.policy;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = ossTokenData.signature;
        }
        return ossTokenData.copy(str, str7, str8, str9, str10, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDir() {
        return this.dir;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExpire() {
        return this.expire;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOssAccessKeyId() {
        return this.ossAccessKeyId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPolicy() {
        return this.policy;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSignature() {
        return this.signature;
    }

    @NotNull
    public final OssTokenData copy(@Nullable String dir, @Nullable String expire, @Nullable String host, @Nullable String ossAccessKeyId, @Nullable String policy, @Nullable String signature) {
        return new OssTokenData(dir, expire, host, ossAccessKeyId, policy, signature);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OssTokenData)) {
            return false;
        }
        OssTokenData ossTokenData = (OssTokenData) other;
        return Intrinsics.areEqual(this.dir, ossTokenData.dir) && Intrinsics.areEqual(this.expire, ossTokenData.expire) && Intrinsics.areEqual(this.host, ossTokenData.host) && Intrinsics.areEqual(this.ossAccessKeyId, ossTokenData.ossAccessKeyId) && Intrinsics.areEqual(this.policy, ossTokenData.policy) && Intrinsics.areEqual(this.signature, ossTokenData.signature);
    }

    public int hashCode() {
        String str = this.dir;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.expire;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.host;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ossAccessKeyId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.policy;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.signature;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OssTokenData(dir=" + this.dir + ", expire=" + this.expire + ", host=" + this.host + ", ossAccessKeyId=" + this.ossAccessKeyId + ", policy=" + this.policy + ", signature=" + this.signature + DinamicTokenizer.TokenRPR;
    }

    public OssTokenData(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this.dir = str;
        this.expire = str2;
        this.host = str3;
        this.ossAccessKeyId = str4;
        this.policy = str5;
        this.signature = str6;
    }

    @Nullable
    public final String getDir() {
        return this.dir;
    }

    @Nullable
    public final String getExpire() {
        return this.expire;
    }

    @Nullable
    public final String getHost() {
        return this.host;
    }

    @Nullable
    public final String getOssAccessKeyId() {
        return this.ossAccessKeyId;
    }

    @Nullable
    public final String getPolicy() {
        return this.policy;
    }

    @Nullable
    public final String getSignature() {
        return this.signature;
    }
}
